import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import org.junit.jupiter.api.BeforeAll;

class LibGDXInit {
    @BeforeAll
    static void init() {
        new HeadlessApplication(new ApplicationAdapter() {});
    }
}
