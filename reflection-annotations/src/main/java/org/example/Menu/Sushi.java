package org.example.Menu;

import org.example.Annotation.Food;
import org.example.Annotation.Time;
import org.example.MenuItem;

@Food(price=30)
public class Sushi implements MenuItem {
    @Time(takes=30)
    @Override
    public void prepare() {

    }

    @Override
    public void cook() {

    }

    @Time(takes=20)
    @Override
    public void send() {

    }
}
