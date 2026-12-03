package miage.TDAnnotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;
import java.lang.annotation.Documented;

enum GroupeTD {
    UN, DEUX, TROIS
}

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE, ElementType.CONSTRUCTOR, ElementType.METHOD, ElementType.FIELD })
@Documented
public @interface InfosGen {
    String nom();
    String prenom() default "";
    int seance() default 1;
    GroupeTD groupe(); // Enum pour le groupe TD
}

