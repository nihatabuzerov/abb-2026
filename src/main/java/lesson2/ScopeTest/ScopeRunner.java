package lesson2.ScopeTest;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ScopeRunner {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("lesson2.ScopeTest");

        prototypeTest p1 = context.getBean(prototypeTest.class);
        prototypeTest p2 = context.getBean(prototypeTest.class);

        singletonTest s1 = context.getBean(singletonTest.class);
        singletonTest s2 = context.getBean(singletonTest.class);

        System.out.println("Prototype:");
        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());

        System.out.println("\nSingleton:");
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());

        context.close();
    }
}
