package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.S8 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8762S8 {
    public static InterfaceC8742Ro A00;
    public static byte[] A01;
    public static final Set<String> A02;
    public static final Set<String> A03;
    public static final AtomicBoolean A04;

    public static String A05(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A01 = new byte[]{51, 114, 121, 9, 84, 69, 113, 55, 55, 120, 5, 112, 1, Ascii.f52481EM, 51, Ascii.DC2, 114, 47, Ascii.CAN, 117, 44, 46, 36, 43, 114, 40, 55, 48, 114, Ascii.NAK, 47, 51, 43, 125, 74, Utf8.REPLACEMENT_BYTE, 96, 71, 122, 102, 66, Ascii.DEL, 106, 97, 126, 98, 39, 91, 97, 106, 72, 100, 122, 126, 62, 101, 90, 100, 35, 117, 94, Ascii.DEL, 49, 6, 81, 35, 43, 66, 103, 86, 39, 106, 95, 80, 119, Ascii.DEL, 122, 39, 97, 99, 103, 106, 98, 82, 86, 112, 105, 75, 92, 118, 82, 46, Ascii.f52481EM, 88, 115, 98, 97, 121, 100, 125, Ascii.DEL, 120, 113, 54, 116, 115, 112, 121, 100, 115, 54, Ascii.DEL, 120, Ascii.DEL, 98, 55, 83, 81, 83, 66, 61, 106, 101, 81, 105, 111, 64, 109, 32, Ascii.DEL, 106, 94, 89, 111, 101, 114, 94, 67, 62, 98, 123, 108, 70, 54, 1, Ascii.f52489SI, 7, Ascii.f52483FS, Ascii.f52488RS, 2, Ascii.f52489SI, 0, Ascii.f52493VT, 49, 3, 1, 10, Ascii.f52493VT, 49, 1, 0, Ascii.f52484GS, Ascii.SYN, 7, 4, Ascii.f52483FS, 1, Ascii.CAN, 33, 58, Ascii.f52489SI, 103, Ascii.DC2, 7, 59, 7, Utf8.REPLACEMENT_BYTE, Ascii.SYN, 108, 5, 96, 3, 3, 0, 49, Ascii.SYN, 37, Ascii.SUB, 39, 19, Ascii.f52484GS, 109, 57, 51, 4, 104, 95};
    }

    static {
        A07();
        A02 = new HashSet();
        A03 = new HashSet();
        A02.add(A05(6, 29, 93));
        A03.add(A05(168, 29, 72));
        A03.add(A05(35, 29, 17));
        A03.add(A05(64, 29, 14));
        A03.add(A05(116, 29, 22));
        A04 = new AtomicBoolean();
    }

    public static InterfaceC8744Rq A00(C75317j c75317j) {
        return A03(true, c75317j);
    }

    public static InterfaceC8744Rq A01(C75317j c75317j) {
        return A02(true, c75317j);
    }

    public static InterfaceC8744Rq A02(boolean z2, C75317j c75317j) {
        C8748Ru c8748Ru = new C8748Ru();
        C8751Rx networkModuleRequestConfigurationBuilder = A04(c75317j);
        if (!A0B(c75317j)) {
            c8748Ru.A02(A03);
            c8748Ru.A01(A02);
        }
        if (C8327L7.A04()) {
            networkModuleRequestConfigurationBuilder.A08(C8327L7.A02());
        }
        C8335LF c8335lfA00 = AbstractC8746Rs.A00();
        C8748Ru networkModuleConfigurationBuilder = c8748Ru.A00(networkModuleRequestConfigurationBuilder.A09());
        return c8335lfA00.A00(networkModuleConfigurationBuilder.A03(z2).A04(c75317j.A04().A9O()).A05(), c75317j.A07(), ExecutorC8390M8.A01());
    }

    public static InterfaceC8744Rq A03(boolean z2, C75317j c75317j) {
        return AbstractC8746Rs.A00().A00(new C8748Ru().A03(z2).A00(A04(c75317j).A09()).A04(c75317j.A04().A9O()).A05(), c75317j.A07(), ExecutorC8390M8.A01());
    }

    public static C8751Rx A04(C75317j c75317j) {
        A08(c75317j);
        C8751Rx c8751Rx = new C8751Rx();
        if (A0B(c75317j) || C8327L7.A04()) {
            c8751Rx.A02(360000).A04(UnityAdsConstants.RequestPolicy.RETRY_MAX_DURATION);
        } else {
            c8751Rx.A02(C8187Im.A09(c75317j)).A04(C8187Im.A0B(c75317j));
        }
        c8751Rx.A03(C8187Im.A0A(c75317j)).A05(C8187Im.A0C(c75317j)).A06(C8187Im.A0D(c75317j));
        synchronized (C8762S8.class) {
            if (A00 != null && (A00 instanceof InterfaceC8742Ro)) {
                c8751Rx.A07(A00);
            }
        }
        return c8751Rx;
    }

    public static void A06() {
        A04.set(true);
    }

    public static void A08(C75317j c75317j) {
        if (!A04.get()) {
            c75317j.A07().AA0(A05(161, 7, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS), AbstractC75628E.A21, new C75638F(A05(93, 23, 11)));
        }
    }

    public static synchronized void A09(InterfaceC8742Ro interfaceC8742Ro) {
        A00 = interfaceC8742Ro;
    }

    public static boolean A0A(C75317j c75317j) {
        int i3 = Build.VERSION.SDK_INT;
        String strA05 = A05(145, 16, BuildConfig.API_LEVEL);
        if (i3 < 17) {
            return Settings.System.getInt(c75317j.getContentResolver(), strA05, 0) != 0;
        }
        return Settings.Global.getInt(c75317j.getContentResolver(), strA05, 0) != 0;
    }

    public static boolean A0B(C75317j c75317j) {
        String strA8d = c75317j.A04().A8d();
        if (!TextUtils.isEmpty(strA8d)) {
            String urlPrefix = A05(3, 3, 58);
            if (!strA8d.endsWith(urlPrefix)) {
                String urlPrefix2 = A05(0, 3, 0);
                if (strA8d.endsWith(urlPrefix2)) {
                }
            }
            return true;
        }
        return false;
    }
}
