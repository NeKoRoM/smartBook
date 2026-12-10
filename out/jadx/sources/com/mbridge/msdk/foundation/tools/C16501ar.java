package com.mbridge.msdk.foundation.tools;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.SecureRandom;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ar */
/* JADX INFO: loaded from: classes9.dex */
final class C16501ar {

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ar$a */
    /* JADX INFO: loaded from: classes3.dex */
    private static class a {

        /* JADX INFO: renamed from: a */
        static final char[] f123569a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

        /* JADX INFO: renamed from: b */
        static final SecureRandom f123570b = new SecureRandom();
    }

    /* JADX INFO: renamed from: a */
    static int m113102a() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            Method declaredMethod = cls.getDeclaredMethod("pageSize", null);
            declaredMethod.setAccessible(true);
            return ((Integer) declaredMethod.invoke(declaredField.get(null), null)).intValue();
        } catch (Throwable unused) {
            return 4096;
        }
    }

    /* JADX INFO: renamed from: a */
    static void m113103a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static void m113104a(File file) {
        try {
            if (file.exists()) {
                m113110d(file);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    static void m113105a(File file, byte[] bArr, int i3) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        int i4 = 0;
        while (i4 < i3) {
            try {
                int i5 = randomAccessFile.read(bArr, i4, i3 - i4);
                if (i5 < 0) {
                    break;
                } else {
                    i4 += i5;
                }
            } finally {
                m113103a(randomAccessFile);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m113106a(File file, byte[] bArr) {
        try {
            File file2 = new File(file.getParent(), file.getName() + ".tmp");
            if (!m113109c(file2)) {
                return false;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            try {
                randomAccessFile.setLength(bArr.length);
                randomAccessFile.write(bArr);
                m113103a(randomAccessFile);
                if (!file.exists() || file.delete()) {
                    return file2.renameTo(file);
                }
            } catch (Throwable th) {
                m113103a(randomAccessFile);
                throw th;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    static String m113107b() {
        byte[] bArr = new byte[16];
        a.f123570b.nextBytes(bArr);
        char[] cArr = new char[32];
        for (int i3 = 0; i3 < 16; i3++) {
            byte b3 = bArr[i3];
            int i4 = i3 << 1;
            char[] cArr2 = a.f123569a;
            cArr[i4] = cArr2[(b3 >> 4) & 15];
            cArr[i4 + 1] = cArr2[b3 & Ascii.f52489SI];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: b */
    static byte[] m113108b(File file) throws IOException {
        if (!file.isFile()) {
            return null;
        }
        long length = file.length();
        if ((length >> 32) == 0) {
            int i3 = (int) length;
            byte[] bArr = new byte[i3];
            m113105a(file, bArr, i3);
            return bArr;
        }
        throw new IllegalArgumentException("file too large, path:" + file.getPath());
    }

    /* JADX INFO: renamed from: c */
    static boolean m113109c(File file) throws IOException {
        if (file.isFile()) {
            return true;
        }
        File parentFile = file.getParentFile();
        return parentFile != null && (parentFile.isDirectory() || parentFile.mkdirs()) && file.createNewFile();
    }

    /* JADX INFO: renamed from: d */
    private static void m113110d(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m113110d(file2);
            }
        }
        file.delete();
    }
}
