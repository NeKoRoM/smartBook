package com.apm.insight.p034l;

import android.annotation.TargetApi;
import android.os.Debug;

/* JADX INFO: renamed from: com.apm.insight.l.c */
/* JADX INFO: loaded from: classes14.dex */
public class C3968c {

    /* JADX INFO: renamed from: a */
    static final a f52242a = new b();

    /* JADX INFO: renamed from: com.apm.insight.l.c$a */
    private static class a {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        public int mo44911a(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        /* JADX INFO: renamed from: b */
        public int mo44912b(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        /* JADX INFO: renamed from: c */
        public int mo44913c(Debug.MemoryInfo memoryInfo) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.l.c$b */
    /* JADX INFO: loaded from: classes11.dex */
    @TargetApi(19)
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.apm.insight.p034l.C3968c.a
        /* JADX INFO: renamed from: a */
        public int mo44911a(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalPrivateClean();
        }

        @Override // com.apm.insight.p034l.C3968c.a
        /* JADX INFO: renamed from: b */
        public int mo44912b(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSharedClean();
        }

        @Override // com.apm.insight.p034l.C3968c.a
        /* JADX INFO: renamed from: c */
        public int mo44913c(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSwappablePss();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m44908a(Debug.MemoryInfo memoryInfo) {
        return f52242a.mo44911a(memoryInfo);
    }

    /* JADX INFO: renamed from: b */
    public static int m44909b(Debug.MemoryInfo memoryInfo) {
        return f52242a.mo44912b(memoryInfo);
    }

    /* JADX INFO: renamed from: c */
    public static int m44910c(Debug.MemoryInfo memoryInfo) {
        return f52242a.mo44913c(memoryInfo);
    }
}
