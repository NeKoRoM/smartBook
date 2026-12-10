package com.mbridge.msdk.foundation.tools;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ac */
/* JADX INFO: loaded from: classes10.dex */
public class C16486ac {

    /* JADX INFO: renamed from: b */
    protected static MessageDigest f123509b;

    /* JADX INFO: renamed from: a */
    protected static char[] f123508a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: c */
    private static String f123510c = "SameFileMD5";

    static {
        f123509b = null;
        try {
            f123509b = MessageDigest.getInstance(SameMD5.TAG);
        } catch (NoSuchAlgorithmException e3) {
            System.err.println(C16486ac.class.getName() + "初始化失败，MessageDigest不支持MD5Util.");
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m112942a(File file) throws IOException {
        if (file == null || !file.exists()) {
            return "";
        }
        RandomAccessFile randomAccessFile = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                byte[] bArr = new byte[10485760];
                while (true) {
                    int i3 = randomAccessFile2.read(bArr);
                    if (i3 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i3);
                }
                byte[] bArrDigest = messageDigest.digest();
                String strM112943a = m112943a(bArrDigest, 0, bArrDigest.length);
                try {
                    randomAccessFile2.close();
                } catch (IOException e3) {
                    C16489af.m112967b(f123510c, e3.getMessage());
                }
                return strM112943a;
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                try {
                    C16489af.m112967b(f123510c, th.getMessage());
                    return "";
                } finally {
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e4) {
                            C16489af.m112967b(f123510c, e4.getMessage());
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m112943a(byte[] bArr, int i3, int i4) {
        StringBuffer stringBuffer = new StringBuffer(i4 * 2);
        int i5 = i4 + i3;
        while (i3 < i5) {
            byte b3 = bArr[i3];
            char[] cArr = f123508a;
            char c3 = cArr[(b3 & 240) >> 4];
            char c4 = cArr[b3 & Ascii.f52489SI];
            stringBuffer.append(c3);
            stringBuffer.append(c4);
            i3++;
        }
        return stringBuffer.toString();
    }
}
