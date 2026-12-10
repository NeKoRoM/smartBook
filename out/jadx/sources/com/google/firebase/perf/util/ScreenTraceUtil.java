package com.google.firebase.perf.util;

import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.FrameMetricsCalculator;
import com.google.firebase.perf.metrics.Trace;

/* JADX INFO: loaded from: classes9.dex */
public class ScreenTraceUtil {

    /* JADX INFO: renamed from: a */
    private static final AndroidLogger f91711a = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    public static Trace m86080a(Trace trace, FrameMetricsCalculator.PerfFrameMetrics perfFrameMetrics) {
        if (perfFrameMetrics.m85821d() > 0) {
            trace.putMetric(Constants.CounterNames.FRAMES_TOTAL.toString(), perfFrameMetrics.m85821d());
        }
        if (perfFrameMetrics.m85820c() > 0) {
            trace.putMetric(Constants.CounterNames.FRAMES_SLOW.toString(), perfFrameMetrics.m85820c());
        }
        if (perfFrameMetrics.m85819b() > 0) {
            trace.putMetric(Constants.CounterNames.FRAMES_FROZEN.toString(), perfFrameMetrics.m85819b());
        }
        f91711a.m85771a("Screen trace: " + trace.getName() + " _fr_tot:" + perfFrameMetrics.m85821d() + " _fr_slo:" + perfFrameMetrics.m85820c() + " _fr_fzn:" + perfFrameMetrics.m85819b());
        return trace;
    }
}
