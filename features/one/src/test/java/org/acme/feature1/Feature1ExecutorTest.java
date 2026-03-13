package org.acme.feature1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Feature1ExecutorTest {

    @Test
    public void executeTest() {
        var t = new Feature1Executor();
        assertEquals(t.execute(), 4);
    }
}