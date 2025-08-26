import java.lang.reflect.Proxy;

public class CacheUtil {
    public static <T> T Cache(T obj) {
        return CacheHandler.CreateProxy(obj);
    }
}
