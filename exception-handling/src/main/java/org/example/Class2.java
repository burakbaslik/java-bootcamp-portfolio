package org.example;

public class Class2 {
    //Bu metodu da içinde çağırdığı metod nedeniyle hata alacak
    public void callClassTwo(){
        new Class1().riskyMethod();
    }
}
