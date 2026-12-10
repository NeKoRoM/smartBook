package com.apm.insight.runtime;

import android.system.Os;
import android.system.OsConstants;
import com.json.C12918ad;

/* JADX INFO: renamed from: com.apm.insight.runtime.q */
/* JADX INFO: loaded from: classes11.dex */
public class C4027q {

    /* JADX INFO: renamed from: a */
    private static long f52420a = -1;

    /* JADX INFO: renamed from: com.apm.insight.runtime.q$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static long f52421a = -1;

        /* JADX INFO: renamed from: a */
        public static long m45418a() {
            if (C4027q.f52420a == -1) {
                long unused = C4027q.f52420a = 1000 / m45421b();
            }
            return C4027q.f52420a;
        }

        /* JADX INFO: renamed from: a */
        public static long m45419a(long j3) {
            long j4 = f52421a;
            if (j4 > 0) {
                return j4;
            }
            long jSysconf = Os.sysconf(OsConstants._SC_CLK_TCK);
            if (jSysconf > 0) {
                j3 = jSysconf;
            }
            f52421a = j3;
            return j3;
        }

        /* JADX INFO: renamed from: a */
        private static long m45420a(String str, long j3) {
            try {
                int i3 = Class.forName("libcore.io.OsConstants").getField(str).getInt(null);
                Class<?> cls = Class.forName("libcore.io.Libcore");
                Class<?> cls2 = Class.forName("libcore.io.Os");
                return ((Long) cls2.getMethod("sysconf", Integer.TYPE).invoke(cls.getField(C12918ad.f95495y).get(null), Integer.valueOf(i3))).longValue();
            } catch (Throwable th) {
                th.printStackTrace();
                return j3;
            }
        }

        /* JADX INFO: renamed from: b */
        public static long m45421b() {
            return m45419a(100L);
        }
    }
}
