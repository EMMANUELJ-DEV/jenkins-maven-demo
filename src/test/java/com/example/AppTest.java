
package com.example;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {

    @Test
    public void addsTwoNumbers() {
        assertEquals(30, com.example.App.add(10, 20));
    }

    @Test
    public void addsNegativeNumbers() {
        assertEquals(-5, com.example.App.add(-2, -3));
    }
}
