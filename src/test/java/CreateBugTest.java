import org.example.Bug;
import org.example.TaskTracker;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.InputMismatchException;
import java.util.Scanner;

import static org.example.Severity.*;
import static org.example.Status.*;

public class CreateBugTest {

    @Test(groups = "positive")
    public void createBugShouldReturnBugWhenInputIsValid() {
        Scanner scanner = new Scanner("2\nstep\nactual\nexpected\n");
        Bug bug = TaskTracker.createBug(scanner, "Login bug", "Login does not work", 1, TO_DO);

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertNotNull(bug);
        softAssert.assertTrue(bug instanceof Bug);
        softAssert.assertFalse(bug.getDescription().isEmpty());
        softAssert.assertEquals(bug.getTitle(), "Login bug");
        softAssert.assertEquals(bug.getStepsToReproduce(), "step");
        softAssert.assertEquals(bug.getActualResult(), "actual");
        softAssert.assertEquals(bug.getExpectedResult(), "expected");
        softAssert.assertEquals(bug.getPriority(), 1);
        softAssert.assertEquals(bug.getStatus(), TO_DO);
        softAssert.assertEquals(bug.getSeverity(), MAJOR);

        softAssert.assertAll();
    }

    @Test(groups = "negative")
    public void createBugShouldReturnMediumWhenInputIsInvalidSeverity() {
        Scanner scanner = new Scanner("99\nstep\nactual\nexpected\n");
        Bug bug = TaskTracker.createBug(scanner, "Login bug", "Login does not work", 2, TO_DO);

        Assert.assertEquals(bug.getSeverity(), MEDIUM);
    }

    @Test(groups = "negative", expectedExceptions = InputMismatchException.class)
    public void createBugShouldThrowExceptionWhenSeverityIsText() {
        Scanner scanner = new Scanner("abc\nstep\nactual\nexpected\n");

        TaskTracker.createBug(scanner, "Login bug", "Login does not work", 2, TO_DO);
    }
}
