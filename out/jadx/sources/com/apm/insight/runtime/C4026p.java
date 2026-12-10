package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: renamed from: com.apm.insight.runtime.p */
/* JADX INFO: loaded from: classes13.dex */
public class C4026p {

    /* JADX INFO: renamed from: a */
    private static volatile C4031u f52418a;

    /* JADX INFO: renamed from: b */
    private static volatile Handler f52419b;

    /* JADX INFO: renamed from: a */
    public static HandlerThread m45414a() {
        if (f52418a == null) {
            synchronized (C4026p.class) {
                try {
                    if (f52418a == null) {
                        f52418a = new C4031u("default_npth_thread");
                        f52418a.m45468b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f52418a.m45470c();
    }

    /* JADX INFO: renamed from: b */
    public static C4031u m45415b() {
        if (f52418a == null) {
            m45414a();
        }
        return f52418a;
    }
}
