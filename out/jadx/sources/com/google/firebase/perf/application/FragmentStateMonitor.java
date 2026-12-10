package com.google.firebase.perf.application;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.FrameMetricsCalculator;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Clock;
import com.google.firebase.perf.util.Optional;
import com.google.firebase.perf.util.ScreenTraceUtil;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes14.dex */
public class FragmentStateMonitor extends FragmentManager.FragmentLifecycleCallbacks {

    /* JADX INFO: renamed from: f */
    private static final AndroidLogger f91413f = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    private final WeakHashMap f91414a = new WeakHashMap();

    /* JADX INFO: renamed from: b */
    private final Clock f91415b;

    /* JADX INFO: renamed from: c */
    private final TransportManager f91416c;

    /* JADX INFO: renamed from: d */
    private final AppStateMonitor f91417d;

    /* JADX INFO: renamed from: e */
    private final FrameMetricsRecorder f91418e;

    public FragmentStateMonitor(Clock clock, TransportManager transportManager, AppStateMonitor appStateMonitor, FrameMetricsRecorder frameMetricsRecorder) {
        this.f91415b = clock;
        this.f91416c = transportManager;
        this.f91417d = appStateMonitor;
        this.f91418e = frameMetricsRecorder;
    }

    /* JADX INFO: renamed from: a */
    public String m85622a(Fragment fragment) {
        return "_st_" + fragment.getClass().getSimpleName();
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentPaused(fragmentManager, fragment);
        AndroidLogger androidLogger = f91413f;
        androidLogger.m85772b("FragmentMonitor %s.onFragmentPaused ", fragment.getClass().getSimpleName());
        if (!this.f91414a.containsKey(fragment)) {
            androidLogger.m85780k("FragmentMonitor: missed a fragment trace from %s", fragment.getClass().getSimpleName());
            return;
        }
        Trace trace = (Trace) this.f91414a.get(fragment);
        this.f91414a.remove(fragment);
        Optional optionalM85628f = this.f91418e.m85628f(fragment);
        if (!optionalM85628f.m86077d()) {
            androidLogger.m85780k("onFragmentPaused: recorder failed to trace %s", fragment.getClass().getSimpleName());
        } else {
            ScreenTraceUtil.m86080a(trace, (FrameMetricsCalculator.PerfFrameMetrics) optionalM85628f.m86076c());
            trace.stop();
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentResumed(fragmentManager, fragment);
        f91413f.m85772b("FragmentMonitor %s.onFragmentResumed", fragment.getClass().getSimpleName());
        Trace trace = new Trace(m85622a(fragment), this.f91416c, this.f91415b, this.f91417d);
        trace.start();
        trace.putAttribute("Parent_fragment", fragment.getParentFragment() == null ? "No parent" : fragment.getParentFragment().getClass().getSimpleName());
        if (fragment.getActivity() != null) {
            trace.putAttribute("Hosting_activity", fragment.getActivity().getClass().getSimpleName());
        }
        this.f91414a.put(fragment, trace);
        this.f91418e.m85626d(fragment);
    }
}
