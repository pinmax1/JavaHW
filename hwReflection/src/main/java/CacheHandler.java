import net.sf.cglib.proxy.Enhancer;
import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.HashMap;

public class CacheHandler implements MethodInterceptor {
    private final HashMap<Method, Object> cache = new HashMap<>();
    private final Object target;
    public CacheHandler(Object target) {
        this.target = target;
    }
    @SuppressWarnings("unchecked")
    public static <T> T CreateProxy(T target) {
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(target.getClass());
        enhancer.setCallback(new CacheHandler(target));
        return (T) enhancer.create();
    }
    private boolean HasAnnotationInHierarchy(Method method, Class<? extends Annotation> annotationClass) {
        Class<?> currentClass = target.getClass();
        while (currentClass != null) {
            try {
                Method currentMethod = currentClass.getDeclaredMethod(method.getName(), method.getParameterTypes());

                if (currentMethod.isAnnotationPresent(annotationClass)) {
                    return true;
                } else {
                    for (Class<?> iface : currentClass.getInterfaces()) {
                        try {
                            Method ifaceMethod = iface.getMethod(method.getName(), method.getParameterTypes());
                            if (ifaceMethod.isAnnotationPresent(annotationClass)) {
                                return true;
                            }
                        } catch (NoSuchMethodException e) {
                        }
                    }
                    return false;
                }
            } catch (NoSuchMethodException e) {}
            currentClass = currentClass.getSuperclass();
        }
        return false;
    }

    @Override
    public Object intercept(Object obj, Method method, Object[] args, MethodProxy proxy) throws Throwable {
        if (HasAnnotationInHierarchy(method, Setter.class)) {
            cache.clear();
            return proxy.invoke(target, args);
        }

        if (HasAnnotationInHierarchy(method, Cache.class)) {

            if (cache.containsKey(method)) {
                return cache.get(method);
            }

            Object result = proxy.invoke(target, args);
            cache.put(method, result);
            return result;
        }

        return proxy.invoke(target, args);
    }
}
