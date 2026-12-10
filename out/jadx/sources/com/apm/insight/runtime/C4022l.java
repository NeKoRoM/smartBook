package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import com.apm.insight.p022b.C3908f;
import com.apm.insight.p034l.C3981p;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.apm.insight.runtime.l */
/* JADX INFO: loaded from: classes8.dex */
public class C4022l {

    /* JADX INFO: renamed from: a */
    private static Printer f52395a;

    /* JADX INFO: renamed from: b */
    private static C4022l f52396b;

    /* JADX INFO: renamed from: f */
    private static final Printer f52397f = new Printer() { // from class: com.apm.insight.runtime.l.1
        @Override // android.util.Printer
        public void println(String str) {
            if (str == null) {
                return;
            }
            if (str.charAt(0) == '>') {
                C4022l.m45350a().m45354a(str);
            } else if (str.charAt(0) == '<') {
                C4022l.m45350a().m45355b(str);
            }
            if (C4022l.f52395a == null || C4022l.f52395a == C4022l.f52397f) {
                return;
            }
            C4022l.f52395a.println(str);
        }
    };

    /* JADX INFO: renamed from: c */
    private long f52398c = -1;

    /* JADX INFO: renamed from: d */
    private final List<Printer> f52399d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final List<Printer> f52400e = new ArrayList();

    /* JADX INFO: renamed from: g */
    private boolean f52401g = false;

    private C4022l() {
    }

    /* JADX INFO: renamed from: a */
    public static C4022l m45350a() {
        if (f52396b == null) {
            synchronized (C4022l.class) {
                try {
                    if (f52396b == null) {
                        f52396b = new C4022l();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f52396b;
    }

    /* JADX INFO: renamed from: a */
    private static void m45351a(List<? extends Printer> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Printer printer = list.get(i3);
                if (printer == null) {
                    return;
                }
                printer.println(str);
            }
        } catch (Throwable th) {
            C3981p.m45046a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    void m45354a(String str) {
        C3908f.m44474a(false);
        this.f52398c = -1L;
        try {
            m45351a(this.f52399d, str);
        } catch (Exception e3) {
            C3981p.m45046a((Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: b */
    void m45355b(String str) {
        this.f52398c = SystemClock.uptimeMillis();
        try {
            m45351a(this.f52400e, str);
        } catch (Exception e3) {
            C3981p.m45048b((Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m45356b() {
        return this.f52398c != -1 && SystemClock.uptimeMillis() - this.f52398c > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    }
}
