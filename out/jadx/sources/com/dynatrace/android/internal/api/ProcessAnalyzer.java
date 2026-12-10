package com.dynatrace.android.internal.api;

import android.app.Application;
import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public class ProcessAnalyzer {
    /* JADX INFO: renamed from: a */
    String m61544a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            return (String) Class.forName("android.app.ActivityThread").getMethod("currentProcessName", null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m61545b() {
        String strM61544a = m61544a();
        if (strM61544a == null) {
            return false;
        }
        return strM61544a.contains(":dynatrace_replay_service");
    }
}
