package org.example;

import org.example.Annotation.Food;
import org.example.Annotation.Time;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class Bean {
    String name;
    double price;
    int time;

    public Bean(String name, double price, int time) {
        this.name = name;
        this.price = price;
        this.time = time;
    }

    @Override
    public String toString() {
        return "Bean{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", time=" + time +
                '}';
    }

    public static List<Bean> generateBeans (Class<?>[] classes){
        List<Bean> beanList = new ArrayList<>();

        for(Class<?> cls : classes){
            if(cls.isAnnotationPresent(Food.class)){
                String name = cls.getSimpleName();
                double price = cls.getAnnotation(Food.class).price();
                int totalTime = 0;

                for (Method method : cls.getDeclaredMethods()) {
                    if (method.isAnnotationPresent(Time.class)) {
                        totalTime += method.getAnnotation(Time.class).takes();
                    }
                }
                Bean bean = new Bean(name, price, totalTime);
                beanList.add(bean);
            }
        }
        return beanList;
    }
}
