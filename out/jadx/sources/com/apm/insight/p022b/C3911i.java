package com.apm.insight.p022b;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.apm.insight.b.i */
/* JADX INFO: loaded from: classes5.dex */
public class C3911i {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f51995a;

    /* JADX INFO: renamed from: b */
    private static Printer f51996b;

    /* JADX INFO: renamed from: d */
    private static AbstractC3907e f51998d;

    /* JADX INFO: renamed from: e */
    private static volatile a f51999e;

    /* JADX INFO: renamed from: c */
    private static final CopyOnWriteArrayList<AbstractC3907e> f51997c = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: f */
    private static volatile boolean f52000f = false;

    /* JADX INFO: renamed from: g */
    private static long f52001g = 0;

    /* JADX INFO: renamed from: h */
    private static int f52002h = 0;

    /* JADX INFO: renamed from: com.apm.insight.b.i$a */
    /* JADX INFO: loaded from: classes13.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m44516a(long j3);
    }

    /* JADX INFO: renamed from: a */
    public static void m44513a() {
        if (f51995a) {
            return;
        }
        f51995a = true;
        f51996b = new Printer() { // from class: com.apm.insight.b.i.1
            @Override // android.util.Printer
            public void println(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean z2 = false;
                if (str.charAt(0) == '>') {
                    z2 = true;
                } else if (str.charAt(0) != '<') {
                    return;
                }
                C3911i.m44515a(z2, str);
            }
        };
        C3912j.m44517a();
        C3912j.m44518a(f51996b);
    }

    /* JADX INFO: renamed from: a */
    public static void m44514a(AbstractC3907e abstractC3907e) {
        CopyOnWriteArrayList<AbstractC3907e> copyOnWriteArrayList = f51997c;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(abstractC3907e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44515a(boolean z2, String str) {
        AbstractC3907e abstractC3907e;
        AbstractC3907e abstractC3907e2;
        long jNanoTime = System.nanoTime();
        AbstractC3907e.f51927a = jNanoTime / 1000000;
        AbstractC3907e.f51928b = SystemClock.currentThreadTimeMillis();
        if (z2 && (abstractC3907e2 = f51998d) != null && abstractC3907e2.mo44472a()) {
            f51998d.mo44471a(str);
        }
        CopyOnWriteArrayList<AbstractC3907e> copyOnWriteArrayList = f51997c;
        for (int i3 = 0; i3 < copyOnWriteArrayList.size(); i3++) {
            AbstractC3907e abstractC3907e3 = copyOnWriteArrayList.get(i3);
            if (abstractC3907e3 != null && abstractC3907e3.mo44472a()) {
                boolean z3 = abstractC3907e3.f51929c;
                if (z2) {
                    if (!z3) {
                        abstractC3907e3.mo44471a(str);
                    }
                } else if (z3) {
                    abstractC3907e3.mo44473b(str);
                }
            } else if (!z2 && abstractC3907e3.f51929c) {
                abstractC3907e3.mo44473b("");
            }
        }
        if (!z2 && (abstractC3907e = f51998d) != null && abstractC3907e.mo44472a()) {
            f51998d.mo44473b("");
        }
        if (f52000f) {
            f52001g += System.nanoTime() - jNanoTime;
            int i4 = f52002h;
            f52002h = i4 + 1;
            if (i4 >= 1000) {
                if (f51999e != null) {
                    f51999e.m44516a(f52001g);
                }
                f52002h = 0;
                f52001g = 0L;
                f52000f = false;
            }
        }
    }
}
