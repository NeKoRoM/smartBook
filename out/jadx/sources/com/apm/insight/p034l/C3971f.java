package com.apm.insight.p034l;

import androidx.annotation.NonNull;
import com.apm.insight.C3944i;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.C3999a;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: renamed from: com.apm.insight.l.f */
/* JADX INFO: loaded from: classes11.dex */
public class C3971f {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static File m44924a(String str, int i3, int i4) {
        File file = new File(C3979n.m45002a(C3944i.m44756g(), str), "logcat.txt");
        if (file.exists() && file.length() > 0) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.m45115a(file.getAbsolutePath(), String.valueOf(i3), String.valueOf(i4));
        return file;
    }

    /* JADX INFO: renamed from: a */
    public static void m44925a() {
        try {
            m44924a(C3944i.m44755f(), C3944i.m44758i().getLogcatDumpCount(), C3944i.m44758i().getLogcatLevel());
            if (C3944i.m44770u()) {
                m44926b();
                m44928d();
                m44927c();
                m44929e();
            }
        } catch (Throwable unused) {
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static File m44926b() {
        File file = new File(C3979n.m45017e(C3944i.m44756g()), "maps.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.m45132f(file.getAbsolutePath());
        return file;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static File m44927c() {
        File file = new File(C3979n.m45017e(C3944i.m44756g()), "meminfo.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.m45127d(file.getAbsolutePath());
        return file;
    }

    /* JADX INFO: renamed from: d */
    public static File m44928d() {
        File file = new File(C3979n.m45017e(C3944i.m44756g()), "fds.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.m45129e(file.getAbsolutePath());
        return file;
    }

    /* JADX INFO: renamed from: e */
    public static File m44929e() {
        File file = new File(C3979n.m45017e(C3944i.m44756g()), "threads.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.m45133g(file.getAbsolutePath());
        return file;
    }

    /* JADX INFO: renamed from: f */
    public static File m44930f() throws Throwable {
        BufferedWriter bufferedWriter;
        File file = new File(C3979n.m45017e(C3944i.m44756g()), "anr_trace.txt");
        if (file.exists() || !C3999a.m45218f()) {
            return file;
        }
        File file2 = new File("/data/anr/traces.txt");
        if (!file2.exists()) {
            return file;
        }
        BufferedReader bufferedReader = null;
        try {
            file.getParentFile().mkdirs();
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file2));
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file));
                int length = 0;
                do {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        bufferedWriter.write(line);
                        bufferedWriter.write(10);
                        length += line.length();
                    } catch (IOException unused) {
                        bufferedReader = bufferedReader2;
                        C3975j.m44967a(bufferedReader);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        C3975j.m44967a(bufferedReader);
                        C3975j.m44967a(bufferedWriter);
                        throw th;
                    }
                } while (length < 1048576);
                C3975j.m44967a(bufferedReader2);
            } catch (IOException unused2) {
                bufferedWriter = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = null;
            }
        } catch (IOException unused3) {
            bufferedWriter = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter = null;
        }
        C3975j.m44967a(bufferedWriter);
        return file;
    }
}
