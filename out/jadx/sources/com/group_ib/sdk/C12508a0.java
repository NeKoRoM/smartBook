package com.group_ib.sdk;

import android.os.Debug;
import java.nio.ByteBuffer;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.group_ib.sdk.a0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C12508a0 {

    /* JADX INFO: renamed from: a */
    public static boolean f94169a;

    /* JADX INFO: renamed from: b */
    public static final HashMap f94170b = new HashMap();

    /* JADX INFO: renamed from: c */
    public static Cipher f94171c = null;

    /* JADX INFO: renamed from: a */
    public static int m88980a(int i3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i4 = (int) (((long) i3) * (((short) ((int) ((long) 2))) == 9 ? jCurrentTimeMillis / jCurrentTimeMillis : 1L));
        if (!f94169a) {
            try {
                char[] cArr = C12548i0.f94288a;
                if (1 / i4 > 0 && C12610x.f94502x == null) {
                    try {
                        C12610x.f94502x = Debug.class.getDeclaredMethod(m88981b(0), null);
                    } catch (Exception unused) {
                    }
                }
                int i5 = HandlerC12524d1.f94212f;
                if (((Boolean) C12610x.f94502x.invoke(null, null)).booleanValue()) {
                    i4 += 100;
                }
            } catch (Exception unused2) {
            }
        }
        return i4 % C12528e0.f94223a.size();
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m88981b(int i3) {
        String str;
        byte[] bArr;
        try {
            str = (String) f94170b.get(Integer.valueOf(i3));
            if (str == null) {
                HashMap map = C12528e0.f94223a;
                ByteBuffer byteBuffer = (ByteBuffer) map.get(Integer.valueOf(m88980a(i3)));
                if (byteBuffer != null) {
                    int i4 = i3 != 0 ? ((i3 * 11) % 10) * (-1) : -7;
                    int i5 = i3 != 0 ? (i3 * 7) % i3 : -3;
                    try {
                        ByteBuffer byteBuffer2 = (ByteBuffer) map.get(Integer.valueOf(i4));
                        ByteBuffer byteBuffer3 = (ByteBuffer) map.get(Integer.valueOf(i5));
                        if (byteBuffer2 == null || byteBuffer3 == null) {
                            bArr = null;
                        } else {
                            bArr = new byte[16];
                            byte[] bArrArray = byteBuffer2.array();
                            byte[] bArrArray2 = byteBuffer3.array();
                            int length = bArrArray.length;
                            int i6 = i3 % length;
                            int length2 = bArrArray2.length;
                            int i7 = i3 % length2;
                            int i8 = 0;
                            while (i8 < 16) {
                                int i9 = i6 + 1;
                                bArr[i8] = (byte) ((bArrArray[i6 % length] ^ bArrArray2[i7]) & 255);
                                i7 -= 2;
                                if (i7 < 0) {
                                    i7 = length2 - 1;
                                }
                                i8++;
                                i6 = i9;
                            }
                        }
                        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                        if (f94171c == null) {
                            f94171c = Cipher.getInstance("AES");
                        }
                        f94171c.init(2, secretKeySpec);
                        str = new String(f94171c.doFinal(byteBuffer.array()));
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        str = null;
                    }
                    if (str != null) {
                        f94170b.put(Integer.valueOf(i3), str);
                    }
                } else {
                    str = "";
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }
}
