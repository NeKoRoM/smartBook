package com.dynatrace.android.agent.crash;

import com.dynatrace.android.agent.conf.InstrumentationFlavor;

/* JADX INFO: loaded from: classes14.dex */
public class StacktraceProcessorFactory {
    /* JADX INFO: renamed from: a */
    public StacktraceProcessor m61310a(Throwable th, InstrumentationFlavor instrumentationFlavor) {
        String strM61311b;
        return (instrumentationFlavor != InstrumentationFlavor.XAMARIN || (strM61311b = XamarinStacktraceProcessor.m61311b(th)) == null) ? new JavaStacktraceProcessor(th, Integer.MAX_VALUE) : new SafeXamarinStacktraceProcessor(th, strM61311b, Integer.MAX_VALUE);
    }
}
