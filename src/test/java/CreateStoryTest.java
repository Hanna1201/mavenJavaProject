import org.example.Story;
import org.example.TaskTracker;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.InputMismatchException;
import java.util.Scanner;

import static org.example.Status.*;

public class CreateStoryTest {

    @Test(groups = "positive")
    public void createStoryShouldReturnStoryWhenInputIsValid() {
        Scanner scanner = new Scanner("criteria test\n2\n");
        Story story = TaskTracker.createStory(scanner, "Login Story", "New login", 2, IN_PROGRESS);

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertNotNull(story);
        softAssert.assertTrue(story instanceof Story);
        softAssert.assertFalse(story.getDescription().isEmpty());
        softAssert.assertEquals(story.getTitle(), "Login Story");
        softAssert.assertEquals(story.getAcceptanceCriteria(), "criteria test");
        softAssert.assertEquals(story.getPriority(), 2);
        softAssert.assertEquals(story.getStatus(), IN_PROGRESS);
        softAssert.assertEquals(story.getStoryPoints(), 2);

        softAssert.assertAll();
    }

    @Test(groups = "negative")
    public void createStoryShouldReturnStoryWhenAcceptanceCriteriaIsEmpty() {
        Scanner scanner = new Scanner("\n2\n");
        Story story = TaskTracker.createStory(scanner, "Login Story", "New login", 3, DONE);

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(story.getAcceptanceCriteria().isEmpty());
        softAssert.assertEquals(story.getStoryPoints(), 2);
        softAssert.assertEquals(story.getStatus(), DONE);

        softAssert.assertAll();
    }

    @Test(groups = "negative", expectedExceptions = InputMismatchException.class)
    public void createStoryShouldThrowExceptionWhenStoryPointsIsText() {
        Scanner scanner = new Scanner("criteria test\nabc\n");

        TaskTracker.createStory(scanner, "Login Story", "New login", 2, IN_PROGRESS);
    }
}
