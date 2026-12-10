package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdSettings;
import com.facebook.ads.RewardData;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8668Qc {
    public static byte[] A05;
    public Executor A00 = ExecutorC8390M8.A06;
    public final C9237Zs A01;
    public final InterfaceC8409MR A02;
    public final InterfaceC8453N9 A03;
    public final String A04;

    static {
        A04();
    }

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{5, Ascii.DC4, Ascii.DC4, Ascii.f52480CR, 8, 19, Ascii.f52492US, Ascii.f52492US, Ascii.ESC, Ascii.f52488RS, -27, -38, -38, 34, 34, 34, -39, -48, Ascii.f52488RS, -39, 17, Ascii.f52482FF, Ascii.f52490SO, Ascii.DLE, Ascii.f52480CR, Ascii.SUB, Ascii.SUB, Ascii.SYN, -39, Ascii.f52490SO, Ascii.SUB, Ascii.CAN, -38, Ascii.f52482FF, 32, Ascii.f52489SI, Ascii.DC4, Ascii.DLE, Ascii.f52481EM, Ascii.f52490SO, Ascii.DLE, 10, Ascii.f52481EM, Ascii.DLE, Ascii.f52492US, 34, Ascii.SUB, Ascii.f52484GS, Ascii.SYN, -38, Ascii.f52488RS, Ascii.DLE, Ascii.f52484GS, 33, Ascii.DLE, Ascii.f52484GS, 10, Ascii.f52488RS, Ascii.DC4, Ascii.f52489SI, Ascii.DLE, 10, Ascii.f52484GS, Ascii.DLE, 34, Ascii.f52482FF, Ascii.f52484GS, Ascii.f52489SI, -31, -19, -19, -23, -20, -77, -88, -88, -16, -16, -16, -89, -33, -38, -36, -34, -37, -24, -24, -28, -89, -36, -24, -26, -88, -38, -18, -35, -30, -34, -25, -36, -34, -40, -25, -34, -19, -16, -24, -21, -28, -88, -20, -34, -21, -17, -34, -21, -40, -20, -30, -35, -34, -40, -21, -34, -16, -38, -21, -35, Ascii.DC4, 7, Ascii.f52492US, 35, Ascii.CAN, 19, 42, 47, 35, Ascii.f52488RS};
    }

    public C8668Qc(C9237Zs c9237Zs, InterfaceC8453N9 interfaceC8453N9, String str, InterfaceC8409MR interfaceC8409MR) {
        this.A01 = c9237Zs;
        this.A03 = interfaceC8453N9;
        this.A04 = str;
        this.A02 = interfaceC8409MR;
    }

    public static String A03(RewardData rewardData, String str, String str2) {
        String urlPrefix;
        if (rewardData != null) {
            String serverSideProxyURL = AdSettings.getUrlPrefix();
            if (serverSideProxyURL == null || serverSideProxyURL.isEmpty()) {
                urlPrefix = A02(68, 60, 45);
            } else {
                String urlPrefix2 = A02(5, 63, 95);
                urlPrefix = String.format(Locale.US, urlPrefix2, serverSideProxyURL);
            }
            Uri uriA00 = AbstractC8325L5.A00(urlPrefix);
            Uri.Builder uriBuilder = new Uri.Builder();
            String urlPrefix3 = uriA00.getScheme();
            uriBuilder.scheme(urlPrefix3);
            String urlPrefix4 = uriA00.getAuthority();
            uriBuilder.authority(urlPrefix4);
            String urlPrefix5 = uriA00.getPath();
            uriBuilder.path(urlPrefix5);
            String urlPrefix6 = uriA00.getQuery();
            uriBuilder.query(urlPrefix6);
            String urlPrefix7 = uriA00.getFragment();
            uriBuilder.fragment(urlPrefix7);
            String serverSideProxyURL2 = A02(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 4, InterfaceC13347c3.d.b.f99517h);
            String urlPrefix8 = rewardData.getUserID();
            uriBuilder.appendQueryParameter(serverSideProxyURL2, urlPrefix8);
            String serverSideProxyURL3 = A02(128, 2, 88);
            String urlPrefix9 = rewardData.getCurrency();
            uriBuilder.appendQueryParameter(serverSideProxyURL3, urlPrefix9);
            String urlPrefix10 = A02(TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 4, 99);
            uriBuilder.appendQueryParameter(urlPrefix10, str);
            String urlPrefix11 = A02(0, 5, 88);
            uriBuilder.appendQueryParameter(urlPrefix11, str2);
            String urlPrefix12 = uriBuilder.build().toString();
            return urlPrefix12;
        }
        return null;
    }

    public final void A05() {
        if (!TextUtils.isEmpty(this.A04)) {
            AsyncTaskC8764SA asyncTaskC8764SA = new AsyncTaskC8764SA(this.A01, new HashMap());
            asyncTaskC8764SA.A07(new C8831TG(this));
            asyncTaskC8764SA.executeOnExecutor(this.A00, this.A04);
        }
    }
}
