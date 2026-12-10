package com.dynatrace.android.window;

import android.app.Activity;
import android.app.Application;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class WindowCallbackMonitor {

    /* JADX INFO: renamed from: a */
    private ActivityWindowTracker f69140a;

    /* JADX INFO: renamed from: a */
    public void m61664a(Application application, Activity activity, List list) {
        if (list.isEmpty()) {
            return;
        }
        ActivityWindowTracker activityWindowTrackerM61661c = ActivityWindowTracker.m61661c(new WindowCallbackInstrumentation(list), activity);
        this.f69140a = activityWindowTrackerM61661c;
        application.registerActivityLifecycleCallbacks(activityWindowTrackerM61661c);
    }

    /* JADX INFO: renamed from: b */
    public void m61665b(Application application) {
        ActivityWindowTracker activityWindowTracker = this.f69140a;
        if (activityWindowTracker != null) {
            application.unregisterActivityLifecycleCallbacks(activityWindowTracker);
            this.f69140a = null;
        }
    }
}
