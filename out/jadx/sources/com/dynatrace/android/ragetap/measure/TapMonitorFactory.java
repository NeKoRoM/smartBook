package com.dynatrace.android.ragetap.measure;

import android.view.Window;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetrics;
import com.dynatrace.android.ragetap.detection.RageTapDetector;
import com.dynatrace.android.window.OnKeyEventListener;
import com.dynatrace.android.window.OnTouchEventListener;
import com.dynatrace.android.window.WindowListenerFactory;

/* JADX INFO: loaded from: classes6.dex */
public class TapMonitorFactory implements WindowListenerFactory {

    /* JADX INFO: renamed from: c */
    private static final String f69127c = Global.f68522a + "TapMonitorFactory";

    /* JADX INFO: renamed from: a */
    private final RageTapDetector f69128a;

    /* JADX INFO: renamed from: b */
    private final TimeLineProvider f69129b;

    public TapMonitorFactory(RageTapDetector rageTapDetector, TimeLineProvider timeLineProvider) {
        this.f69128a = rageTapDetector;
        this.f69129b = timeLineProvider;
    }

    /* JADX INFO: renamed from: c */
    private static float m61643c() {
        ScreenMetrics screenMetricsM61473j = AndroidMetrics.m61461g().m61473j();
        if (screenMetricsM61473j != null) {
            return screenMetricsM61473j.m61579b();
        }
        if (!Global.f68523b) {
            return 1.0f;
        }
        Utility.m61509r(f69127c, "Cannot determine screen density as ScreenMetrics is null");
        return 1.0f;
    }

    @Override // com.dynatrace.android.window.WindowListenerFactory
    /* JADX INFO: renamed from: a */
    public OnTouchEventListener mo61644a(Window window) {
        return new TapMonitor(this.f69128a, new MotionEventConverter(m61643c()), this.f69129b);
    }

    @Override // com.dynatrace.android.window.WindowListenerFactory
    /* JADX INFO: renamed from: b */
    public OnKeyEventListener mo61645b() {
        return null;
    }
}
