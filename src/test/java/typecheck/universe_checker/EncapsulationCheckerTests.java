package typecheck.universe_checker;

import org.checkerframework.framework.test.CheckerFrameworkPerDirectoryTest;
import org.junit.runners.Parameterized.Parameters;
import universe.EncapsulationChecker;

import java.io.File;
import java.util.List;

public class EncapsulationCheckerTests extends CheckerFrameworkPerDirectoryTest {
    public EncapsulationCheckerTests(List<File> testFiles) {
        super(testFiles,
            EncapsulationChecker.class,
            "",
            "-Anomsgtext",
            "-AconservativeUninferredTypeArguments",
            "-d",
            "testTmp",
            "-Alint=anyWritable");
    }

    @Parameters
    public static String[] getTestDirs() {
        return new String[] {"typecheck/encapsulation"};
    }
}
