package com.apm.insight.p022b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import com.apm.insight.C3944i;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.apm.insight.b.j */
/* JADX INFO: loaded from: classes13.dex */
public final class C3912j {

    /* JADX INFO: renamed from: a */
    private static int f52003a = 5;

    /* JADX INFO: renamed from: b */
    private static b f52004b;

    /* JADX INFO: renamed from: c */
    private static a f52005c;

    /* JADX INFO: renamed from: d */
    private static boolean f52006d;

    /* JADX INFO: renamed from: e */
    private static Printer f52007e;

    /* JADX INFO: renamed from: com.apm.insight.b.j$a */
    /* JADX INFO: loaded from: classes9.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m44522a(long j3);
    }

    /* JADX INFO: renamed from: com.apm.insight.b.j$b */
    /* JADX INFO: loaded from: classes9.dex */
    static class b implements Printer {

        /* JADX INFO: renamed from: a */
        List<Printer> f52008a = new ArrayList();

        /* JADX INFO: renamed from: b */
        List<Printer> f52009b = new ArrayList();

        /* JADX INFO: renamed from: c */
        List<Printer> f52010c = new ArrayList();

        /* JADX INFO: renamed from: d */
        boolean f52011d = false;

        /* JADX INFO: renamed from: e */
        boolean f52012e = false;

        b() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long jCurrentTimeMillis = C3912j.f52005c != null ? System.currentTimeMillis() : 0L;
            if (str.charAt(0) == '>' && this.f52012e) {
                for (Printer printer : this.f52010c) {
                    if (!this.f52008a.contains(printer)) {
                        this.f52008a.add(printer);
                    }
                }
                this.f52010c.clear();
                this.f52012e = false;
            }
            if (this.f52008a.size() > C3912j.f52003a) {
                Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
            }
            for (Printer printer2 : this.f52008a) {
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            if (str.charAt(0) == '<' && this.f52011d) {
                for (Printer printer3 : this.f52009b) {
                    this.f52008a.remove(printer3);
                    this.f52010c.remove(printer3);
                }
                this.f52009b.clear();
                this.f52011d = false;
            }
            if (C3912j.f52005c == null || jCurrentTimeMillis <= 0) {
                return;
            }
            C3912j.f52005c.m44522a(System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44517a() {
        if (f52006d) {
            return;
        }
        f52006d = true;
        f52004b = new b();
        Printer printerM44521d = m44521d();
        f52007e = printerM44521d;
        if (printerM44521d != null) {
            f52004b.f52008a.add(printerM44521d);
        }
        if (C3944i.m44767r()) {
            Looper.getMainLooper().setMessageLogging(f52004b);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44518a(Printer printer) {
        if (printer == null || f52004b.f52010c.contains(printer)) {
            return;
        }
        f52004b.f52010c.add(printer);
        f52004b.f52012e = true;
    }

    /* JADX INFO: renamed from: d */
    private static Printer m44521d() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception unused) {
            return null;
        }
    }
}
