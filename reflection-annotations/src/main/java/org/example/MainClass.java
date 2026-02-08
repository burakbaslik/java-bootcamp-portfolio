package org.example;

import org.example.Menu.Kebab;
import org.example.Menu.Pizza;
import org.example.Menu.Sushi;

import java.util.List;

import static org.example.Bean.generateBeans;

public class MainClass {
    public static void main(String[] args) {
        Class<?>[] classes = new Class<?>[]{Pizza.class, Kebab.class, Sushi.class};
        List<Bean> beans = generateBeans(classes);
        for (Bean b : beans) {
            System.out.println(b);
        }
    }

}