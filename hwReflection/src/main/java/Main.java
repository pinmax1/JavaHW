import net.sf.cglib.proxy.Enhancer;

interface Able {
    public void method();
    public void setValue();
}
class A implements Able{
    @Cache
    @Override
    public void method() {
        System.out.println("original method");
    }
    @Setter
    @Override
    public void setValue() {
        System.out.println("setter method");
    }

}


public class Main {
    public static void main(String[] args) {
        A a = CacheUtil.Cache(new A());
        a.method();
        a.method();
        a.setValue();
        a.method();
    }
}

