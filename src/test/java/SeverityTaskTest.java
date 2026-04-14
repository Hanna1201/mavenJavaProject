import org.example.Severity;
import org.example.TaskTracker;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.InputMismatchException;
import java.util.Scanner;

import static org.example.Severity.*;

public class SeverityTaskTest {

    @Test(groups = "positive")
    public void readSeverityShouldReturnBlokerWhenInputIs1() {
        Scanner scanner = new Scanner("1\n");
        Severity severity = TaskTracker.readSeverity(scanner);
        Assert.assertEquals(severity, BLOCKER);
    }

    @Test(groups = "positive")
    public void readSeverityShouldReturnMajorWhenInputIs2() {
        Scanner scanner = new Scanner("2\n");
        Severity severity = TaskTracker.readSeverity(scanner);
        Assert.assertEquals(severity, MAJOR);
    }

    @Test(groups = "positive")
    public void readSeverityShouldReturnMediumWhenInputIs3() {
        Scanner scanner = new Scanner("3\n");
        Severity severity = TaskTracker.readSeverity(scanner);
        Assert.assertEquals(severity, MEDIUM);
    }

    @Test(groups = "positive")
    public void readSeverityShouldReturnMinorWhenInputIs4() {
        Scanner scanner = new Scanner("4\n");
        Severity severity = TaskTracker.readSeverity(scanner);
        Assert.assertEquals(severity, MINOR);
    }

    @Test(groups = "negative")
    public void readSeverityShouldReturnMediumWhenInputIs4() {
        Scanner scanner = new Scanner("5\n");
        Severity severity = TaskTracker.readSeverity(scanner);
        Assert.assertEquals(severity, MEDIUM);
    }

    @Test(groups = "negative", expectedExceptions = InputMismatchException.class)
    public void readSeverityShouldReturnExceptionWhenInputIsText() {
        Scanner scanner = new Scanner("abc\n");
        TaskTracker.readSeverity(scanner);
    }

}
