package test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import beans.Car;

public class Client {
    public static void main(String[] args) {
        //String files[] = new String[]{"engine.xml","car.xml"};

        //ApplicationContext context = new ClassPathXmlApplicationContext(files);

        ApplicationContext context = new ClassPathXmlApplicationContext("car-engine.xml");

        Car c = (Car)context.getBean("c");

        c.printCarData();
    }
}
