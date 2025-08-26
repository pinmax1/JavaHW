package log.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.io.FileWriter;
import java.io.IOException;

@Component @Aspect
public class LogTransformationAspect {
    @Around("@annotation(logTransformation)")
    public Object logTransformation(ProceedingJoinPoint joinPoint, LogTransformation logTransformation) throws Throwable {
        String className = joinPoint.getTarget().getClass().getName();
        Object[] arguments = joinPoint.getArgs();
        LocalDateTime startTime = LocalDateTime.now();
        Object retVal;
        retVal = joinPoint.proceed(arguments);
        fileLog(logTransformation.logFile(), className, arguments, startTime, retVal);
        return retVal;
    }

    private void fileLog(String fileName, String className, Object[] arguments, LocalDateTime startTime, Object returnVal) {
        String log = String.format(
                "Date-Time: %s%nClass: %s%nInput: %s%nOutput: %s%n---%n",
                startTime,
                className,
                Arrays.toString(arguments),
                returnVal
        );
        try(FileWriter writer = new FileWriter(fileName, true))
        {
            writer.write(log);
        }
        catch(IOException ex){

            System.out.println("Error writing log to file: " +  ex.getMessage());
        }
    }
}
