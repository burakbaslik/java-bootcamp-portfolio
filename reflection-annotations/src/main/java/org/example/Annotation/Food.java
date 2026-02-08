package org.example.Annotation;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//Retention sayesinde anotasyonun ne zaman geçerli olacağını görebiliyoruz
//SOURCE: Sadece kaynak kodda çalışır, derlenince kaybolacaktır, override gibilerde
//Class: derlenir ancak runtimeda okunamaz
//Runtime: Çalışma zamanı boyunca erişiriz
@Retention(RetentionPolicy.RUNTIME)

//Target hangi yapılar üzerinde kullanılabileceğini belirler
//TYPE: Class, interface, enum
//METHOD: Methodlarda
//FIELD: Değişkenlerde
//PARAMETER: Merhod parametrelerinde
@Target(ElementType.TYPE)
//Kendi anotasyonunu yazmak için interface kullanırsın
public @interface Food {
    double price();
}
