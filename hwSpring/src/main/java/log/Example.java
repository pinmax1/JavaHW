package log;

import log.aop.LogTransformation;
import org.springframework.stereotype.Service;
@Service
public class Example {
    @LogTransformation(logFile = "example.txt")
    public String example(String a) {
        return a + " world!";
    }
}
