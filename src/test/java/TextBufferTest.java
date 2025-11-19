import fr.einfolearning.tp2.metiers.TextBuffer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextBufferTest {
    @Test
    public void shouldToString(){

        // Arrange
        TextBuffer textBuffer = new TextBuffer("c'est une phrase test");
        String expected_sb = "c'est une phrase test";

        //Act
        String sb = textBuffer.toString();
        //Assert
        Assertions.assertEquals(expected_sb,sb);


    }
}
