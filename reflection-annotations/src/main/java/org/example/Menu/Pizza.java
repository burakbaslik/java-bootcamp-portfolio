package org.example.Menu;

import org.example.Annotation.Food;
import org.example.Annotation.Time;
import org.example.MenuItem;

@Food(price = 22.5)
public class Pizza implements MenuItem {

    @Time(takes=10)
    @Override
    public void prepare() {

    }

    @Time(takes=20)
    @Override
    public void cook() {

    }

    @Time(takes=15)
    @Override
    public void send() {

    }
}
