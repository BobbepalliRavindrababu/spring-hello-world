package org.springframework;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ApplicationMain {
    public static void main(String[] args) {
//        HelloSpring hi=new HelloSpring();
//        hi.hello();
        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("ApplicationBeanConfig.xml");
        HelloSpring helloSpring= (HelloSpring) applicationContext.getBean("helloBean");
        helloSpring.hello();
    }
}
