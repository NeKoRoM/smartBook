package com.json.adqualitysdk.sdk.p209i;

import android.os.SystemClock;
import android.util.Base64;
import com.google.android.gms.drive.MetadataChangeSet;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import okio.Segment;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jp */
/* JADX INFO: loaded from: classes.dex */
public class C13255jp {

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f98930 = {142, 283, 287, 295, 280, 277, 287, 283, 288, 267, 259, 267, 276, 284, 136, 276, 271, 271, 239, 230, 269, 280, 283, 271, 229, 232, 271, 272, 275, 281, 273, 265, 275, 275, 231, 238, 277, 277, 279, 256, ')', 'R', 'I', 'Q', '\\', 'S', 'd', 'z', '{', 'v', 't', 'r', 'h', 'R', 'T', '[', 'W', ']', 'O', 'I', '+', 'P', 'N', 'N', 'J', 'H', '<', ';', 'G', 'I', ';', '3', '5', '<', 'E', 'N', 'J', 'C', 'L', '@', '8', 'B', 'B', '8', '>', 'O', 'J', 'I', 'P', 'S', 'O', 'N', 'I', 'C', '!', 'B', 137, 274, 267, 247, 240, ']', 228, 267, 267, 269, 246, 241, 261, 262, 264, 270, 270, 228, 222, 261, 262, 265, 269, 271, 272, 261, 255, 255, 'O', 157, 163, 174, 173, 171, 131, 'y', 159, 162, 164, 147, 148, 171, 169, 169, 130, 'z', 163, 164, 156, 163, 167, 164, 163, '|', '{'};

    /* JADX INFO: renamed from: ｋ */
    private static int f98931 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98932;

    /* JADX INFO: renamed from: ﻐ */
    public static List m93126(List list, List list2) {
        HashSet hashSet = new HashSet(list);
        if (list2 != null) {
            int i3 = f98931 + 59;
            f98932 = i3 % 128;
            if (i3 % 2 != 0) {
                hashSet.addAll(list2);
                throw null;
            }
            hashSet.addAll(list2);
            f98932 = (f98931 + 113) % 128;
        }
        return new ArrayList(hashSet);
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93127(AbstractRunnableC13227io abstractRunnableC13227io) {
        int i3 = f98931 + 117;
        f98932 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                Executors.newSingleThreadExecutor().execute(abstractRunnableC13227io);
            } else {
                Executors.newSingleThreadExecutor().execute(abstractRunnableC13227io);
                throw null;
            }
        } catch (Throwable th) {
            C13262jw.m93190(m93130("\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000", false, new int[]{0, 14, 177, 9}).intern(), m93130("\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", true, new int[]{14, 26, 165, 0}).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static long m93128() {
        int i3 = f98931 + 31;
        f98932 = i3 % 128;
        if (i3 % 2 == 0) {
            return Calendar.getInstance().getTimeInMillis();
        }
        Calendar.getInstance().getTimeInMillis();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static long m93129() {
        int i3 = f98932 + 37;
        f98931 = i3 % 128;
        if (i3 % 2 == 0) {
            SystemClock.elapsedRealtime();
            throw null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        f98931 = (f98932 + 31) % 128;
        return jElapsedRealtime;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m93130(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (C13158g.f98230) {
            try {
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = iArr[2];
                int i6 = iArr[3];
                char[] cArr = new char[i4];
                System.arraycopy(f98930, i3, cArr, 0, i4);
                if (bArr != null) {
                    char[] cArr2 = new char[i4];
                    C13158g.f98229 = 0;
                    char c3 = 0;
                    while (true) {
                        int i7 = C13158g.f98229;
                        if (i7 >= i4) {
                            break;
                        }
                        if (bArr[i7] == 1) {
                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                        } else {
                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                        }
                        c3 = cArr2[i7];
                        C13158g.f98229 = i7 + 1;
                    }
                    cArr = cArr2;
                }
                if (i6 > 0) {
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                    int i8 = i4 - i6;
                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C13158g.f98229 = 0;
                    while (true) {
                        int i9 = C13158g.f98229;
                        if (i9 >= i4) {
                            break;
                        }
                        cArr4[i9] = cArr[(i4 - i9) - 1];
                        C13158g.f98229 = i9 + 1;
                    }
                    cArr = cArr4;
                }
                if (i5 > 0) {
                    C13158g.f98229 = 0;
                    while (true) {
                        int i10 = C13158g.f98229;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        C13158g.f98229 = i10 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static byte[] m93131(String str) {
        int length;
        byte[] bArr;
        int i3;
        int i4 = f98932 + 91;
        f98931 = i4 % 128;
        if (i4 % 2 == 0) {
            length = str.length();
            bArr = new byte[length / 3];
            i3 = 1;
        } else {
            length = str.length();
            bArr = new byte[length / 2];
            i3 = 0;
        }
        while (i3 < length) {
            f98932 = (f98931 + 11) % 128;
            bArr[i3 / 2] = (byte) ((Character.digit(str.charAt(i3), 16) << 4) + Character.digit(str.charAt(i3 + 1), 16));
            i3 += 2;
        }
        int i5 = f98932 + 37;
        f98931 = i5 % 128;
        if (i5 % 2 != 0) {
            return bArr;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static String m93132(String str, String str2, String str3, String str4) {
        CipherInputStream cipherInputStream;
        StringBuilder sb = new StringBuilder();
        try {
            byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDecode, 16, bArrDecode.length);
            try {
                try {
                    byte[] bArrM93131 = m93131(str3);
                    byte[] bArrM93132 = m93131(str4);
                    Cipher cipher = Cipher.getInstance(m93130("\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000", true, new int[]{40, 20, 16, 6}).intern());
                    cipher.init(2, SecretKeyFactory.getInstance(m93130("\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001", false, new int[]{60, 34, 0, 31}).intern(), m93130("\u0000\u0001", false, new int[]{94, 2, 0, 2}).intern()).generateSecret(new PBEKeySpec(str2.toCharArray(), bArrM93132, 1, 256)), new IvParameterSpec(bArrM93131, 0, cipher.getBlockSize()));
                    CipherInputStream cipherInputStream2 = new CipherInputStream(new ByteArrayInputStream(bArrCopyOfRange), cipher);
                    try {
                        m93130("\u0001\u0001\u0000\u0001\u0001", false, new int[]{96, 5, 190, 0}).intern();
                        byte[] bArr = new byte[Segment.SIZE];
                        f98931 = (f98932 + 123) % 128;
                        for (int i3 = cipherInputStream2.read(bArr); i3 >= 0; i3 = cipherInputStream2.read(bArr)) {
                            sb.append(new String(bArr, 0, i3, m93130("\u0001\u0001\u0000\u0001\u0001", false, new int[]{96, 5, 190, 0}).intern()));
                        }
                        cipherInputStream2.close();
                        f98931 = (f98932 + 99) % 128;
                    } catch (Throwable th) {
                        th = th;
                        cipherInputStream = cipherInputStream2;
                        try {
                            C13262jw.m93190(m93130("\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000", false, new int[]{0, 14, 177, 9}).intern(), m93130("\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001", true, new int[]{101, 23, 155, 6}).intern(), th, false);
                            if (cipherInputStream != null) {
                                cipherInputStream.close();
                            }
                            return sb.toString();
                        } catch (Throwable th2) {
                            if (cipherInputStream != null) {
                                try {
                                    cipherInputStream.close();
                                } catch (Throwable unused) {
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th3) {
                th = th3;
                cipherInputStream = null;
            }
        } catch (Throwable th4) {
            C13262jw.m93190(m93130("\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000", false, new int[]{0, 14, 177, 9}).intern(), m93130("\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000", false, new int[]{MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 27, 57, 11}).intern(), th4, false);
        }
        return sb.toString();
    }
}
