package com.apm.insight.p034l;

import android.annotation.TargetApi;
import android.app.ActivityManager;

/* JADX INFO: renamed from: com.apm.insight.l.m */
/* JADX INFO: loaded from: classes.dex */
public class C3978m {

    /* JADX INFO: renamed from: a */
    static final a f52260a = new b();

    /* JADX INFO: renamed from: com.apm.insight.l.m$a */
    private static class a {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        public long mo44999a(ActivityManager.MemoryInfo memoryInfo) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.l.m$b */
    /* JADX INFO: loaded from: classes4.dex */
    @TargetApi(16)
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.apm.insight.p034l.C3978m.a
        /* JADX INFO: renamed from: a */
        public long mo44999a(ActivityManager.MemoryInfo memoryInfo) {
            return memoryInfo.totalMem;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m44998a(ActivityManager.MemoryInfo memoryInfo) {
        return f52260a.mo44999a(memoryInfo);
    }
}
