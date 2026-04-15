import org.example.Status;
import org.example.TaskTracker;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.InputMismatchException;
import java.util.Scanner;

import static org.example.Status.*;

public class StatusTaskTest {

    @Test(groups = "positive")
    public void readStatusShouldReturnToDoWhenInputIs1() {
        Scanner scanner = new Scanner("1\n");
        Status status = TaskTracker.readStatus(scanner);
        Assert.assertEquals(status, TO_DO);
    }

    @Test(groups = "positive")
    public void readStatusShouldReturnInProgressWhenInputIs2() {
        Scanner scanner = new Scanner("2\n");
        Status status = TaskTracker.readStatus(scanner);
        Assert.assertEquals(status, IN_PROGRESS);
    }

    @Test(groups = "positive")
    public void readStatusShouldReturnDoneWhenInputIs3() {
        Scanner scanner = new Scanner("3\n");
        Status status = TaskTracker.readStatus(scanner);
        Assert.assertEquals(status, DONE);
    }

    @Test(groups = "negative")
    public void readStatusShouldReturnToDoWhenInputIsOther() {
        Scanner scanner = new Scanner("4\n");
        Status status = TaskTracker.readStatus(scanner);
        Assert.assertEquals(status, TO_DO);
    }

    @Test(groups = "negative", expectedExceptions = InputMismatchException.class)
    public void readStatusShouldThrowExceptionWhenInputIsText() {
        Scanner scanner = new Scanner("abc\n");
        TaskTracker.readStatus(scanner);
    }

}
