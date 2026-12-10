package com.apm.insight.p034l;

import com.apm.insight.p030h.C3941a;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.apm.insight.l.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3975j {
    /* JADX INFO: renamed from: a */
    public static void m44967a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44968a(String str, int i3) {
        C3941a.m44718a("android.os.FileUtils", "setPermissions", str, Integer.valueOf(i3), -1, -1);
    }

    /* JADX INFO: renamed from: a */
    public static void m44969a(ZipFile zipFile) {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (IOException unused) {
        }
    }
}
