package Sample;

import org.testng.annotations.Test;

public class DemoTest {

    @Test
    public void case1() {
        String bro = System.getProperty("bro");
        System.out.println(bro);
    }
}
