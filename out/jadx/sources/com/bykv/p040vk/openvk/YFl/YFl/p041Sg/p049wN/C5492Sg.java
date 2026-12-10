package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN;

import java.io.File;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.wN.Sg */
/* JADX INFO: loaded from: classes3.dex */
public class C5492Sg {
    /* JADX INFO: renamed from: a */
    public static File m55649a(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2 + ".temp");
    }

    /* JADX INFO: renamed from: b */
    public static long m55650b(String str, String str2) {
        File fileM55652d = m55652d(str, str2);
        if (fileM55652d.exists()) {
            return fileM55652d.length();
        }
        File fileM55649a = m55649a(str, str2);
        if (fileM55649a.exists()) {
            return fileM55649a.length();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public static void m55651c(RandomAccessFile randomAccessFile, byte[] bArr, int i3, int i4, String str) {
        try {
            randomAccessFile.seek(i3);
            randomAccessFile.write(bArr, 0, i4);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static File m55652d(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }
}
