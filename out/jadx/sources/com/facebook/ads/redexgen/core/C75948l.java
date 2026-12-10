package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;
import android.os.Build;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8l */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C75948l {
    public static String A00;
    public static EnumC8342LM A01;
    public static byte[] A02;
    public static String[] A03 = {"voSC7", "XZAhka0CvCOYv4I2O5x3YaAw3CbuYBFN", "p9gqIJ2nr", "98tXqko6jTMLdbqfVFP5nvRcnbiOcAti", "T2H4NPeAA8j3XC4jkS0zz8rIAu9TBODq", "PgqQ", "DWYdqAxgZwpx5TFll0r56voildH8EXHj", "oGCSEutn0BLuvxJJ07JBH6t"};
    public static final Map<String, Integer> A04;
    public static final AtomicInteger A05;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A03;
            if (strArr[3].charAt(19) != strArr[6].charAt(19)) {
                throw new RuntimeException();
            }
            A03[1] = "U3LMWoXZ5NcjJWeamIlVlKUbevsxyVyN";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 91);
            i6++;
        }
    }

    public static void A05() {
        A02 = new byte[]{115, 6, 1, Ascii.ETB};
    }

    static {
        A05();
        A00 = null;
        A05 = new AtomicInteger(0);
        A04 = new HashMap();
    }

    public static synchronized EnumC8342LM A00(C75317j c75317j) {
        if (A01 == null) {
            A01 = C8343LN.A00(c75317j);
        }
        return A01;
    }

    public static Integer A01(String str) {
        synchronized (A04) {
            Integer num = A04.get(str);
            if (num == null) {
                return 0;
            }
            return num;
        }
    }

    public static void A06(C75317j c75317j, String str, Map<String, String> params) {
        String strA03;
        if (A0A(c75317j)) {
            strA03 = C8305Kj.A03(str);
        } else {
            strA03 = A00;
        }
        if (strA03 != null) {
            String fingerprint = A02(1, 3, 28);
            params.put(fingerprint, strA03);
        }
    }

    public static void A07(final C75317j c75317j, boolean z2) {
        if (!A05.compareAndSet(0, 1)) {
            return;
        }
        A00(c75317j);
        try {
            final SharedPreferences sharedPreferencesA00 = AbstractC8279KJ.A00(c75317j);
            final C75728O c75728o = new C75728O(c75317j);
            final String str = Build.FINGERPRINT + A02(0, 1, 19) + c75728o.A06();
            A00 = sharedPreferencesA00.getString(str, null);
            FutureTask futureTask = new FutureTask(new Callable<Boolean>() { // from class: com.facebook.ads.redexgen.X.8k
                public static byte[] A04;
                public static String[] A05 = {"dMyKB8n8mY8sFmfmCsf5VwvZBLoVpPiR", "TBvdqjLuIRaxglwGY5TjNnUOxCNoUnNv", "FK0GmuaP9q8EyodOlfs4PJ6Rrg0VVoxV", "1UM", "Fv6ZlsmxNYwaZ6XY1w8nvtw6Sd1Ai0k0", "lERcqI9wEyu6Ta8yIDBCfbsl7aq4DQ3Q", "fq", "Qdyh6wSbko6o8Mj4qT2RTqVvwzMlz"};

                public static String A01(int i3, int i4, int i5) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
                    for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
                        bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 46);
                    }
                    return new String(bArrCopyOfRange);
                }

                public static void A02() {
                    A04 = new byte[]{37, 105, 103, 122, 105, 121, 61, 49, 51, 112, Utf8.REPLACEMENT_BYTE, 48, 58, 44, 49, 55, 58, 112, 40, 59, 48, 58, 55, 48, 57, 48, 32, 50, 35, 58, 62, 46, 49, 58, 62, 99, 97, 106, 97, 118, 109, 103};
                }

                static {
                    A02();
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Code duplicated, block: B:10:0x0034  */
                /* JADX WARN: Code duplicated, block: B:6:0x0017  */
                /* JADX WARN: Code duplicated, block: B:8:0x001f  */
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
                public final Boolean call() throws Exception {
                    String strA0B;
                    String checksumApiFingerprint;
                    String strA01 = null;
                    if (Build.VERSION.SDK_INT < 31) {
                        String strA02 = A01(0, 1, 88);
                        String checksumApiFingerprint2 = Build.VERSION.CODENAME;
                        if (strA02.equals(checksumApiFingerprint2)) {
                            if (C8187Im.A2b(c75317j)) {
                                strA0B = c75728o.A0B();
                                checksumApiFingerprint = A01(6, 19, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (checksumApiFingerprint.equals(strA0B)) {
                                    C75317j c75317j2 = c75317j;
                                    String checksumApiFingerprint3 = c75317j.getPackageName();
                                    strA01 = C8348LS.A01(c75317j2, checksumApiFingerprint3);
                                }
                            }
                        }
                    } else if (C8187Im.A2b(c75317j)) {
                        strA0B = c75728o.A0B();
                        checksumApiFingerprint = A01(6, 19, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                        if (checksumApiFingerprint.equals(strA0B)) {
                            C75317j c75317j3 = c75317j;
                            String checksumApiFingerprint4 = c75317j.getPackageName();
                            strA01 = C8348LS.A01(c75317j3, checksumApiFingerprint4);
                        }
                    }
                    if (strA01 == null) {
                        C75317j c75317j4 = c75317j;
                        String checksumApiFingerprint5 = c75317j.getPackageName();
                        C75948l.A00 = C8305Kj.A02(c75317j4, checksumApiFingerprint5);
                    } else {
                        boolean zA1a = C8187Im.A1a(c75317j);
                        String[] strArr = A05;
                        String str2 = strArr[7];
                        String checksumApiFingerprint6 = strArr[0];
                        if (str2.length() == checksumApiFingerprint6.length()) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A05;
                        strArr2[1] = "kDvoq9mMnaUwO0DWwqxaQOFrfqCdc2U4";
                        strArr2[5] = "nyTkqSQWVKKnLYnFLp1tRd7YKhoP35dr";
                        if (zA1a) {
                            C75317j c75317j5 = c75317j;
                            String checksumApiFingerprint7 = c75317j.getPackageName();
                            String strA03 = C8305Kj.A02(c75317j5, checksumApiFingerprint7);
                            String checksumApiFingerprint8 = A01(1, 5, 36);
                            C75638F c75638f = new C75638F(checksumApiFingerprint8);
                            c75638f.A05(1);
                            c75638f.A06(1);
                            c75638f.A0A(false);
                            JSONObject jSONObject = new JSONObject();
                            String checksumApiFingerprint9 = A01(25, 5, 125);
                            jSONObject.put(checksumApiFingerprint9, strA01);
                            String checksumApiFingerprint10 = A01(30, 5, BuildConfig.API_LEVEL);
                            jSONObject.put(checksumApiFingerprint10, strA03);
                            c75638f.A07(jSONObject);
                            InterfaceC75618D interfaceC75618DA07 = c75317j.A07();
                            int i3 = AbstractC75628E.A1I;
                            String checksumApiFingerprint11 = A01(35, 7, 42);
                            interfaceC75618DA07.AA1(checksumApiFingerprint11, i3, c75638f);
                        }
                        C75948l.A00 = strA01;
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferencesA00.edit();
                    String str3 = str;
                    String checksumApiFingerprint12 = C75948l.A00;
                    editorEdit.putString(str3, checksumApiFingerprint12).apply();
                    C75948l.A05.set(2);
                    return true;
                }
            });
            Executors.newSingleThreadExecutor().submit(futureTask);
            if (z2) {
                futureTask.get();
            }
        } catch (Exception unused) {
            A05.set(0);
        }
    }

    public static void A08(C75317j c75317j, boolean z2, String str) {
        if (A0A(c75317j)) {
            A09(c75317j, z2, str);
        } else {
            A07(c75317j, z2);
        }
    }

    public static void A09(C75317j c75317j, boolean z2, final String str) {
        if (str == null) {
            str = c75317j.getPackageName();
        }
        if (A0B(str)) {
            return;
        }
        A00(c75317j);
        final C8305Kj c8305Kj = new C8305Kj(c75317j, str);
        try {
            c8305Kj.A06();
            FutureTask futureTask = new FutureTask(new Callable<Boolean>() { // from class: com.facebook.ads.redexgen.X.8j
                /* JADX INFO: Access modifiers changed from: private */
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
                public final Boolean call() throws Exception {
                    c8305Kj.A05();
                    synchronized (C75948l.A04) {
                        C75948l.A04.put(str, 2);
                    }
                    return true;
                }
            });
            Executors.newSingleThreadExecutor().submit(futureTask);
            if (z2) {
                futureTask.get();
            }
        } catch (Exception unused) {
            synchronized (A04) {
                A04.put(str, 0);
            }
        }
    }

    public static boolean A0A(C75317j c75317j) {
        if (!ProcessUtils.isRemoteRenderingProcess()) {
            boolean zA2g = C8187Im.A2g(c75317j);
            if (A03[4].charAt(29) == 'E') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[5] = "Hubg";
            strArr[0] = "jm3dJ";
            if (!zA2g) {
                return false;
            }
        }
        return true;
    }

    public static boolean A0B(String str) {
        synchronized (A04) {
            int status = A01(str).intValue();
            if (status != 0) {
                return true;
            }
            A04.put(str, 1);
            return false;
        }
    }
}
