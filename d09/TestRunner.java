import java.lang.reflect.*;

public class TestRunner {
    public <T> void runTests(Class<T> testClass) throws Exception {
        Inspector<T> inspector = new Inspector<>(testClass);
        T instance = inspector.createInstance();

        for (Method method : testClass.getDeclaredMethods()) {
            Test test = method.getAnnotation(Test.class);

            if (test == null || !test.enabled()) {
                continue;
            }
            
            System.out.println(test.name());
            method.setAccessible(true);
            method.invoke(instance);
        }
    }
}
