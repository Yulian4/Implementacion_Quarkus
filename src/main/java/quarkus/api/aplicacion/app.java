package quarkus.api.aplicacion;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain
public class app {
    public static void main(String... args) {
        Quarkus.run(args);
    }
}
