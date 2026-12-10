package com.apm.insight.p034l;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.apm.insight.C3944i;
import java.io.File;

/* JADX INFO: renamed from: com.apm.insight.l.n */
/* JADX INFO: loaded from: classes4.dex */
public class C3979n {

    /* JADX INFO: renamed from: a */
    private static String f52261a;

    /* JADX INFO: renamed from: b */
    private static File f52262b;

    /* JADX INFO: renamed from: c */
    private static File f52263c;

    /* JADX INFO: renamed from: d */
    private static File f52264d;

    /* JADX INFO: renamed from: a */
    public static File m45000a() {
        File file = f52263c;
        return file == null ? m45014d(C3944i.m44756g()) : file;
    }

    /* JADX INFO: renamed from: a */
    public static File m45001a(@NonNull Context context) {
        return new File(m45031j(context), "apminsight/CrashLogJava");
    }

    /* JADX INFO: renamed from: a */
    public static File m45002a(@NonNull Context context, String str) {
        return new File(m45031j(context) + "/apminsight/CrashCommonLog/" + str);
    }

    /* JADX INFO: renamed from: a */
    public static File m45003a(File file) {
        return new File(file, "flog.txt");
    }

    /* JADX INFO: renamed from: a */
    public static File m45004a(File file, String str) {
        return new File(file, file.getName() + str);
    }

    /* JADX INFO: renamed from: a */
    public static String m45005a(String str) {
        return "dart_" + str;
    }

    /* JADX INFO: renamed from: b */
    public static File m45006b(@NonNull Context context) {
        return new File(m45031j(context), "apminsight/CrashLogSimple");
    }

    /* JADX INFO: renamed from: b */
    public static File m45007b(File file) {
        return new File(file, "tombstone.txt");
    }

    /* JADX INFO: renamed from: b */
    public static File m45008b(String str) {
        return new File(m45002a(C3944i.m44756g(), str), "fds.txt");
    }

    /* JADX INFO: renamed from: b */
    public static String m45009b() {
        return "anr_" + C3944i.m44753e();
    }

    /* JADX INFO: renamed from: c */
    public static File m45010c(@NonNull Context context) {
        return new File(m45031j(context), "apminsight/RuntimeContext");
    }

    /* JADX INFO: renamed from: c */
    public static File m45011c(File file) {
        return new File(file, "header.bin");
    }

    /* JADX INFO: renamed from: c */
    public static File m45012c(String str) {
        return new File(m45002a(C3944i.m44756g(), str), "threads.txt");
    }

    /* JADX INFO: renamed from: c */
    public static String m45013c() {
        return String.format("ensure_%s", C3944i.m44753e());
    }

    /* JADX INFO: renamed from: d */
    public static File m45014d(@NonNull Context context) {
        if (f52263c == null) {
            if (context == null) {
                context = C3944i.m44756g();
            }
            f52263c = new File(m45031j(context), "apminsight/CrashLogNative");
        }
        return f52263c;
    }

    /* JADX INFO: renamed from: d */
    public static File m45015d(File file) {
        return new File(m45002a(C3944i.m44756g(), file.getName()), "maps.txt");
    }

    /* JADX INFO: renamed from: d */
    public static File m45016d(String str) {
        return new File(m45002a(C3944i.m44756g(), str), "meminfo.txt");
    }

    /* JADX INFO: renamed from: e */
    public static File m45017e(@NonNull Context context) {
        if (f52264d == null) {
            f52264d = new File(m45031j(context) + "/apminsight/CrashCommonLog/" + C3944i.m44755f());
        }
        return f52264d;
    }

    /* JADX INFO: renamed from: e */
    public static File m45018e(File file) {
        return new File(file, "callback.json");
    }

    /* JADX INFO: renamed from: e */
    public static File m45019e(String str) {
        return new File(m45002a(C3944i.m44756g(), str), "pthreads.txt");
    }

    /* JADX INFO: renamed from: f */
    public static File m45020f(Context context) {
        return new File(m45031j(context), "apminsight/CrashCommonLog");
    }

    /* JADX INFO: renamed from: f */
    public static File m45021f(File file) {
        return new File(file, "upload.json");
    }

    /* JADX INFO: renamed from: f */
    public static File m45022f(String str) {
        return new File(m45002a(C3944i.m44756g(), str), "rountines.txt");
    }

    /* JADX INFO: renamed from: g */
    public static File m45023g(Context context) {
        return new File(m45031j(context), "apminsight/issueCrashTimes");
    }

    /* JADX INFO: renamed from: g */
    public static File m45024g(File file) {
        return new File(file, "javastack.txt");
    }

    /* JADX INFO: renamed from: g */
    public static File m45025g(String str) {
        return new File(m45002a(C3944i.m44756g(), str), "leakd_threads.txt");
    }

    /* JADX INFO: renamed from: h */
    public static File m45026h(Context context) {
        return new File(m45031j(context) + "/apminsight/issueCrashTimes/current.times");
    }

    /* JADX INFO: renamed from: h */
    public static File m45027h(File file) {
        return new File(m45002a(C3944i.m44756g(), file.getName()), "logcat.txt");
    }

    /* JADX INFO: renamed from: i */
    public static File m45028i(@NonNull Context context) {
        return new File(m45031j(context), "apminsight/alogCrash");
    }

    /* JADX INFO: renamed from: i */
    public static File m45029i(File file) {
        return new File(m45002a(C3944i.m44756g(), file.getName()), "fds.txt");
    }

    /* JADX INFO: renamed from: j */
    public static File m45030j(File file) {
        return new File(m45002a(C3944i.m44756g(), file.getName()), "threads.txt");
    }

    /* JADX INFO: renamed from: j */
    public static String m45031j(@NonNull Context context) {
        if (TextUtils.isEmpty(f52261a)) {
            try {
                f52261a = context.getFilesDir().getAbsolutePath();
            } catch (Exception e3) {
                f52261a = "/sdcard/";
                e3.printStackTrace();
            }
        }
        return f52261a;
    }

    /* JADX INFO: renamed from: k */
    public static File m45032k(File file) {
        return new File(m45002a(C3944i.m44756g(), file.getName()), "meminfo.txt");
    }

    /* JADX INFO: renamed from: l */
    public static File m45033l(File file) {
        return new File(m45002a(C3944i.m44756g(), file.getName()), "pthreads.txt");
    }

    /* JADX INFO: renamed from: m */
    public static File m45034m(File file) {
        return new File(m45002a(C3944i.m44756g(), file.getName()), "rountines.txt");
    }

    /* JADX INFO: renamed from: n */
    public static File m45035n(File file) {
        return new File(m45002a(C3944i.m44756g(), file.getName()), "leakd_threads.txt");
    }

    /* JADX INFO: renamed from: o */
    public static File m45036o(File file) {
        return new File(file, "abortmsg.txt");
    }
}
