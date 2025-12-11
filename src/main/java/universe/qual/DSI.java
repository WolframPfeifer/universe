package universe.qual;

import java.lang.annotation.*;

/**
 * This annotation is a marker for data structure instances (DSIs), for which encapsulation should
 * be checked.
 *
 * @author Wolfram Pfeifer
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface DSI {}
