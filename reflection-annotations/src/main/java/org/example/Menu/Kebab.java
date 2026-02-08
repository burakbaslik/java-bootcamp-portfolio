package org.example.Menu;

import org.example.Annotation.Food;
import org.example.Annotation.Time;
import org.example.MenuItem;

@Food(price = 12.5)
public class Kebab implements MenuItem {
    @Time(takes=15)
    @Override
    public void prepare() {

    }

    @Time(takes=12)
    @Override
    public void cook() {

    }

    @Time(takes=20)
    @Override
    public void send() {

    }
}
