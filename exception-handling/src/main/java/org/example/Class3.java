package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Class3 {
    //Logger oluşturuldu ve hataları loggera kaydetti
    private static final Logger logger = LoggerFactory.getLogger(Class3.class);

    //Metodu bu metod çağırdığı için hata aldı, catch ile yakaladı sonrasında error kaydetti
    public void callClassThree() {
        try {
            new Class2().callClassTwo();
        } catch (Exception e) {
            CustomException ce = new CustomException(
                    "Something went wrong",
                    e,
                    this.getClass().getSimpleName(),
                    "callClass2"
            );
            logger.error(ce.toString());
        }
    }
}

