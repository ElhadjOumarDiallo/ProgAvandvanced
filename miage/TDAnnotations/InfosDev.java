package miage.TDAnnotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;
import java.lang.annotation.Documented;

enum Etat {
    partielle, complete, finalise
}

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.CONSTRUCTOR, ElementType.METHOD })
@Documented
public @interface InfosDev {
    Etat etat() default Etat.partielle; // enum pour l'état de complitude et de qualité de l'implémentation
    boolean test() default false; // Etats des tests
    boolean genereAuto() default false; // Etat d'automaisation
}
