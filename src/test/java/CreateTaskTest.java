import org.example.Task;
import org.example.TaskTracker;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.InputMismatchException;
import java.util.Scanner;

import static org.example.Status.*;

public class CreateTaskTest {

    @Test(groups = "positive")
    public void createTaskShouldReturnTaskWhenInputIsValid() {
        Scanner scanner = new Scanner("60\n20.04.2026\nLogin\n");
        Task task = TaskTracker.createTask(scanner, "Login Task", "Task Login", 1, TO_DO);

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertNotNull(task);
        softAssert.assertTrue(task instanceof Task);
        softAssert.assertFalse(task.getDescription().isEmpty());
        softAssert.assertEquals(task.getTitle(), "Login Task");
        softAssert.assertEquals(task.getEstimateHours(), 60);
        softAssert.assertEquals(task.getDeadline(), "20.04.2026");
        softAssert.assertEquals(task.getComponent(), "Login");
        softAssert.assertEquals(task.getPriority(), 1);
        softAssert.assertEquals(task.getStatus(), TO_DO);

        softAssert.assertAll();
    }

    @Test(groups = "negative")
    public void createTaskShouldReturnTaskWhenComponentIsEmpty() {
        Scanner scanner = new Scanner("60\n20.04.2026\n\n");
        Task task = TaskTracker.createTask(scanner, "Login Task", "Task Login", 1, TO_DO);

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(task.getComponent().isEmpty());
        softAssert.assertEquals(task.getEstimateHours(), 60);
        softAssert.assertEquals(task.getStatus(), TO_DO);

        softAssert.assertAll();
    }

    @Test(groups = "negative", expectedExceptions = InputMismatchException.class)
    public void createTaskShouldThrowExceptionWhenEstimationIsText() {
        Scanner scanner = new Scanner("abc\n20.04.2026\nLogin\n");

        TaskTracker.createTask(scanner, "Login Task", "Task Login", 1, TO_DO);
        ;
    }
}
