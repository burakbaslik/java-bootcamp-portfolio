package org.example;

public class MainClass {
    public static void main(String[] args) {
        //Logları kaydetmek için output klasorü oluşturup altına error.log dosyası ekledim
        //logback xml sayesinde hata mesajının formatını belirleyebiliyroum
        //Bunun çağrılmasıyla başlıyor
        new Class3().callClassThree();
    }
}
