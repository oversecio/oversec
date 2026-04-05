package io.oversec.one.test;

import android.content.Context;

import androidx.test.platform.app.InstrumentationRegistry;

import junit.framework.TestCase;

public class ApplicationTest extends TestCase {

    public void testAppContextIsCorrect() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("io.oversec.one", appContext.getPackageName());
    }
}