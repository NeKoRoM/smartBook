package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.HashMap;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8551Oj {
    public static byte[] A00;
    public static String[] A01 = {"e7juOHCMVCS96MucXvvyM5upzpE0CxcL", "6Axk6XM18YFtFlcC0tEdKqjogVlmemrm", "CHYE97fUe", "94l1C", "pvrd7E3JtMrEOvPAC3lcGaqqDdvc2Rnk", "mswd2ljSuB4EOxjza27Iz7krcpdQKmDN", "x2gmwPWroRNX0socjzMaFBH0Y3mBhUE3", "1dJrelJWCcDuEHtNsp3IaM8Oqex3ZZ7a"};

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{-73, -32, 10, -73, -32, 5, 10, Ascii.f52493VT, -8, 5, Ascii.f52493VT, -73, -2, -8, 4, -4, 10, -73, -8, 3, 3, 6, Ascii.f52490SO, -4, -5, -47, -73, -121, -80, -38, -121, -80, -43, -38, -37, -56, -43, -37, -121, -50, -56, -44, -52, -38, -95, -121, -57, Ascii.f52490SO, Ascii.SYN, Ascii.SYN, Ascii.f52490SO, 19, Ascii.f52482FF, -57, Ascii.f52480CR, 8, 19, 19, 9, 8, 10, Ascii.DC2, -57, Ascii.f52483FS, Ascii.f52481EM, 19, -57, 8, Ascii.f52484GS, 8, Ascii.DLE, 19, 8, 9, 19, Ascii.f52482FF, -31, -57, 79, -104, -94, -126, -93, -98, -95, -108, 105, 79, 90, -95, -9, -22, -27, -26, -16, -95, -10, -13, -19, -95, -22, -12, -95, -17, -10, -19, -19, -69, -95, 4, Ascii.DLE, Ascii.f52490SO, -49, 7, 2, 4, 6, 3, Ascii.DLE, Ascii.DLE, Ascii.f52482FF, -49, Ascii.f52482FF, 2, Ascii.NAK, 2, Ascii.f52489SI, 2, -42, -41, -46, -43, -56, -35, -34, -39, -36, -49, -55, -33, -36, -42, -55, -31, -49, -52, -55, -48, -53, -42, -42, -52, -53, -51, -43, -30, -43, -48, -47, -37, -53, -31, -34, -40};
        String[] strArr = A01;
        if (strArr[5].charAt(19) != strArr[7].charAt(19)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[3] = "ump74";
        strArr2[2] = "QJx5Vwz5z";
    }

    static {
        A02();
    }

    public static AbstractC8550Oi A00(C8554Om c8554Om, Bundle bundle, boolean z2) {
        AbstractC8550Oi c8912uz;
        c8554Om.A05().A0G().A00(false);
        C71461F c71461fA1P = c8554Om.A04().A1P();
        double dA00 = AbstractC8547Of.A00(c71461fA1P);
        boolean isWatchAndBrowse = c8554Om.A04().A1P().A0P();
        boolean zA06 = AbstractC8547Of.A06(c8554Om.A00(), c8554Om.A01(), dA00);
        AbstractC71130h abstractC71130hA00 = C71140i.A00(c8554Om.A05(), c8554Om.A06(), A01(0, 0, 8), AbstractC8325L5.A00(c8554Om.A04().A1P().A0G().A05()), new HashMap(), c8554Om.A04().A1Q());
        boolean z3 = !TextUtils.isEmpty(c71461fA1P.A0E().A08());
        if (C8187Im.A1p(c8554Om.A05())) {
            C9237Zs c9237ZsA05 = c8554Om.A05();
            String[] strArr = A01;
            if (strArr[4].charAt(27) == strArr[6].charAt(27)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[5] = "oHCvC4ERmXYMU8sW9KKIPv7pnY2wXb01";
            strArr2[7] = "G3HUaMks2xBdg2z9mSbIts1gYwx1OgmU";
            c9237ZsA05.A0A().AHO(c8554Om.A02(), c8554Om.A04().A1U(), z3);
        }
        boolean zA03 = A03(c8554Om, z3);
        if ((isWatchAndBrowse && (abstractC71130hA00 instanceof C8045GQ)) || zA03) {
            c8912uz = new C8903UQ(c8554Om, zA03);
        } else if (z3) {
            c8912uz = new C7765BX(c8554Om);
        } else if (!z3 && C8187Im.A2V(c8554Om.A05())) {
            c8912uz = new C7766BY(c8554Om, zA06);
        } else if (zA06) {
            c8912uz = new C8915Uc(c8554Om, c8554Om.A00() == 2);
        } else {
            c8912uz = new C8912UZ(c8554Om, AbstractC8547Of.A04(dA00));
        }
        if (z2) {
            c8912uz.A10(c71461fA1P, c8554Om.A04().A1U(), dA00, bundle);
        }
        return c8912uz;
    }

    public static boolean A03(C8554Om c8554Om, boolean z2) {
        boolean z3 = false;
        if (!c8554Om.A04().A1H() || !z2) {
            return false;
        }
        Uri uriA00 = AbstractC8325L5.A00(c8554Om.A04().A1P().A0G().A05());
        String authority = uriA00.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            c8554Om.A05().A0E().AAf();
            return false;
        }
        boolean isInstantGamesEnabled = authority.equals(A01(128, 5, 58));
        boolean isInstantGames = uriA00.getQueryParameter(A01(155, 9, 67)) == null;
        String queryParameter = uriA00.getQueryParameter(A01(133, 22, 65));
        boolean isGoogleFallBackUrlAvailable = !TextUtils.isEmpty(queryParameter) && queryParameter.contains(c8554Om.A04().A0d());
        boolean zEquals = c8554Om.A05().getPackageName().equals(A01(InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, 19, 120));
        boolean zA1I = c8554Om.A04().A1I();
        if (isInstantGamesEnabled && isInstantGames && isGoogleFallBackUrlAvailable && (!zEquals || zA1I)) {
            z3 = true;
        }
        if (!z3 && Build.VERSION.SDK_INT >= 24) {
            c8554Om.A05().A0E().AAe(A01(78, 11, 6) + isInstantGamesEnabled + A01(89, 20, 88) + isInstantGames + A01(46, 32, WebSocketProtocol.PAYLOAD_SHORT) + isGoogleFallBackUrlAvailable + A01(27, 19, 62) + zEquals + A01(0, 27, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS) + zA1I);
        }
        return z3;
    }
}
