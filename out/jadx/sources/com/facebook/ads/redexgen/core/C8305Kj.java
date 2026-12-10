package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8305Kj {
    public static byte[] A05;
    public static final Object A06;
    public static final Map<String, String> A07;
    public static final AtomicBoolean A08;
    public final SharedPreferences A00;
    public final C75317j A01;
    public final C75728O A02;
    public final String A03;
    public final String A04;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{-100, -19, -14, -4, -25, -89, -45, -35, -32, -45, -29, 35, 47, 45, -18, 33, 46, 36, 50, 47, 41, 36, -18, 54, 37, 46, 36, 41, 46, 39, -21, -5, -23, -8, -15, 10, Ascii.SUB, 19, Ascii.f52490SO, 10, -18, -20, -11, -20, -7, -16, -22};
    }

    static {
        A04();
        A07 = new HashMap();
        A06 = new Object();
        A08 = new AtomicBoolean();
    }

    public C8305Kj(C75317j c75317j, String str) {
        this.A01 = c75317j;
        this.A03 = str;
        this.A02 = new C75728O(this.A01, str);
        this.A00 = AbstractC8279KJ.A00(this.A01);
        this.A04 = A01(1, 4, 93) + str + A01(0, 1, 18) + this.A02.A06();
    }

    private final String A00() {
        return this.A00.getString(this.A04, null);
    }

    public static String A02(C75317j c75317j, String str) {
        try {
            PackageManager packageManager = c75317j.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return C8348LS.A03(packageManager.getApplicationInfo(str, 0).sourceDir);
        } catch (Exception e3) {
            if (A08.compareAndSet(false, true)) {
                c75317j.A07().AA0(A01(40, 7, 56), AbstractC75628E.A1P, new C75638F(e3));
            }
            return null;
        }
    }

    public static String A03(String str) {
        String str2;
        synchronized (A06) {
            str2 = A07.get(str);
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final void A05() throws JSONException {
        String strA01;
        String checksumApiFingerprint;
        String strA02 = null;
        if (Build.VERSION.SDK_INT < 31) {
            String strA03 = A01(5, 1, 5);
            String checksumApiFingerprint2 = Build.VERSION.CODENAME;
            if (strA03.equals(checksumApiFingerprint2)) {
                if (C8187Im.A2b(this.A01)) {
                    strA01 = A01(11, 19, 113);
                    checksumApiFingerprint = this.A02.A0B();
                    if (strA01.equals(checksumApiFingerprint)) {
                        C75317j c75317j = this.A01;
                        String checksumApiFingerprint3 = this.A03;
                        strA02 = C8348LS.A01(c75317j, checksumApiFingerprint3);
                    }
                }
            }
        } else if (C8187Im.A2b(this.A01)) {
            strA01 = A01(11, 19, 113);
            checksumApiFingerprint = this.A02.A0B();
            if (strA01.equals(checksumApiFingerprint)) {
                C75317j c75317j2 = this.A01;
                String checksumApiFingerprint4 = this.A03;
                strA02 = C8348LS.A01(c75317j2, checksumApiFingerprint4);
            }
        }
        if (strA02 == null) {
            C75317j c75317j3 = this.A01;
            String checksumApiFingerprint5 = this.A03;
            strA02 = A02(c75317j3, checksumApiFingerprint5);
        } else if (C8187Im.A1a(this.A01)) {
            C75317j c75317j4 = this.A01;
            String checksumApiFingerprint6 = this.A03;
            String strA04 = A02(c75317j4, checksumApiFingerprint6);
            String checksumApiFingerprint7 = A01(6, 5, 33);
            C75638F c75638f = new C75638F(checksumApiFingerprint7);
            c75638f.A05(1);
            c75638f.A06(1);
            c75638f.A0A(false);
            JSONObject checksumsJson = new JSONObject();
            String checksumApiFingerprint8 = A01(30, 5, 57);
            checksumsJson.put(checksumApiFingerprint8, strA02);
            String checksumApiFingerprint9 = A01(35, 5, 88);
            checksumsJson.put(checksumApiFingerprint9, strA04);
            c75638f.A07(checksumsJson);
            InterfaceC75618D interfaceC75618DA07 = this.A01.A07();
            String legacyMd5 = A01(40, 7, 56);
            interfaceC75618DA07.AA1(legacyMd5, AbstractC75628E.A1I, c75638f);
        }
        synchronized (A06) {
            Map<String, String> map = A07;
            String checksumApiFingerprint10 = this.A03;
            map.put(checksumApiFingerprint10, strA02);
        }
        SharedPreferences.Editor editorEdit = this.A00.edit();
        String checksumApiFingerprint11 = this.A04;
        editorEdit.putString(checksumApiFingerprint11, strA02).apply();
    }

    public final void A06() {
        String strA00 = A00();
        synchronized (A06) {
            Map<String, String> map = A07;
            String storedFingerprint = this.A03;
            map.put(storedFingerprint, strA00);
        }
    }
}
