import java.lang.reflect.*;

public class Inspector <T> {
    private Class<T> inspectedClass;

    public Inspector(Class<T> inspectedClass) {
        this.inspectedClass = inspectedClass;
    }

    public void displayInformations() {
        Method[] methods = inspectedClass.getDeclaredMethods();
        Field[] fields = inspectedClass.getDeclaredFields();

        System.out.println("Information of the \"" + inspectedClass.getName() + "\" class:");
        System.out.println("Superclass: " + inspectedClass.getSuperclass().getName());

        System.out.println(methods.length + " methods:");
        for (Method method : methods) {
            System.out.println("- " + method.getName());
        }

        System.out.println(fields.length + " fields:");
        for (Field field : fields) {
            System.out.println("- " + field.getName());
        }
    }

    public T createInstance() throws Exception {
        return inspectedClass.getDeclaredConstructor().newInstance();
    }
}
