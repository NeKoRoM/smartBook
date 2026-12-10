package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.UUID;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bu */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7786Bu extends C8822T7 {
    public static byte[] A0F;
    public static String[] A0G = {"Cb7nBOTqt", "Uv90YERdy9SZ9btNePue9j4WSufKww0d", "5tFdsnJl1aHC8QazlewrqKxrXvRcdsO5", "4XUHzfDXngka", "6zmG8GCKaenNI", "iTvfTfiU680tAW5ZUJpNe0fUcB62AaOp", "iIjhxtVkNHrsB", "9VdyyBhNHsky"};
    public static final String A0H;
    public Uri A00;
    public NativeAd A01;
    public InterfaceC8208J7 A02;
    public InterfaceC8422Me A03;
    public C8827TC A04;
    public C76379S A05;
    public String A06;
    public String A07;
    public String A08;
    public final C714019 A09;
    public final C9237Zs A0A;
    public final AbstractC8799Sj A0B;
    public final AbstractC8793Sd A0C;
    public final AbstractC8741Rn A0D;
    public final String A0E;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = bArrCopyOfRange[i6];
            if (A0G[0].length() == 17) {
                throw new RuntimeException();
            }
            A0G[2] = "GV7dEmS9dQikFIsLGq03TvmmBp0PGqms";
            bArrCopyOfRange[i6] = (byte) ((b3 ^ i5) ^ 4);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0F = new byte[]{32, 2, Ascii.f52480CR, 68, Ascii.ETB, 67, Ascii.DLE, Ascii.ETB, 2, 17, Ascii.ETB, 67, 34, Ascii.SYN, 7, 10, 6, Ascii.f52480CR, 0, 6, 45, 6, Ascii.ETB, Ascii.DC4, Ascii.f52482FF, 17, 8, 34, 0, Ascii.ETB, 10, Ascii.NAK, 10, Ascii.ETB, Ascii.SUB, 77, 67, 46, 2, 8, 6, 67, Ascii.DLE, Ascii.SYN, 17, 6, 67, Ascii.ETB, Ascii.f52493VT, 2, Ascii.ETB, 67, 10, Ascii.ETB, 68, Ascii.DLE, 67, 10, Ascii.f52480CR, 67, Ascii.SUB, Ascii.f52482FF, Ascii.SYN, 17, 67, 34, Ascii.f52480CR, 7, 17, Ascii.f52482FF, 10, 7, 46, 2, Ascii.f52480CR, 10, 5, 6, Ascii.DLE, Ascii.ETB, 77, Ascii.ESC, Ascii.f52490SO, Ascii.f52489SI, 67, 5, 10, Ascii.f52489SI, 6, 77, Ascii.f52484GS, 42, 42, 55, 42, 98, 120, 35, 39, 36, Ascii.DLE, 1, Ascii.f52482FF, 0, Ascii.f52493VT, 6, 0, 43, 0, 17, Ascii.DC2, 10, Ascii.ETB, Ascii.f52490SO, Ascii.NAK, 45, 43, 44, 120, 43, 61, 44, Ascii.ESC, 52, 49, 61, 54, 44, Ascii.f52482FF, 55, 51, 61, 54, 120, 62, 49, 42, 43, 44, 3, 59, 61, 58, 110, 61, 43, 58, Ascii.CAN, 39, 42, 43, 33, Ascii.ESC, Ascii.f52483FS, 7, 110, 33, 60, 110, 61, 43, 58, Ascii.CAN, 39, 42, 43, 33, 3, Ascii.f52488RS, 10, 110, 40, 39, 60, 61, 58, Ascii.f52488RS, 17, 32, Ascii.f52488RS, Ascii.f52483FS, Ascii.f52493VT, Ascii.SYN, 9, Ascii.SYN, Ascii.f52493VT, 6, 51, 60, 57, 53, 62, 36, 4, Utf8.REPLACEMENT_BYTE, 59, 53, 62, 62, 47, 60, 61, 39, 32, 41, Ascii.ETB, Ascii.NAK, 2, 3, 2, 1, Ascii.f52490SO, 9, 2, 3, 40, Ascii.NAK, Ascii.f52490SO, 2, 9, 19, 6, 19, Ascii.f52490SO, 8, 9, 44, 2, Ascii.f52488RS, 86, 77, 74, 82, 86, 70, 106, 71, 42, 44, 58, 17, 62, 43, 54, 41, 58, Ascii.f52483FS, 43, 62, Ascii.f52484GS, 42, 43, 43, 48, 49, 117, 106, 103, 102, 108, 79, 108, 100, 100, 102, 113, 85, 74, 71, 70, 76, 110, 115, 103, 66, 93, 80, 81, 91, 103, 81, 81, 95, 96, 93, 89, 81, 99, 124, 113, 112, 122, 64, 71, 89, 17, Ascii.f52490SO, 3, 2, 8, 56, 19, Ascii.f52490SO, 10, 2, 56, Ascii.ETB, 8, Ascii.f52493VT, Ascii.f52493VT, Ascii.f52490SO, 9, 0, 56, Ascii.f52490SO, 9, 19, 2, Ascii.NAK, 17, 6, Ascii.f52493VT, 19, Ascii.f52482FF, 0, Ascii.DC2, 49, Ascii.f52483FS, Ascii.NAK, 0};
    }

    static {
        A03();
        A0H = C7786Bu.class.getSimpleName();
    }

    public C7786Bu(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new C7802CA(this);
        this.A0C = new C7788Bw(this);
        this.A0B = new C7787Bv(this);
        this.A09 = new C714019(this, c9237Zs);
        this.A0A = c9237Zs;
        A02();
    }

    public C7786Bu(C9237Zs c9237Zs, AttributeSet attributeSet) {
        super(c9237Zs, attributeSet);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new C7802CA(this);
        this.A0C = new C7788Bw(this);
        this.A0B = new C7787Bv(this);
        this.A09 = new C714019(this, c9237Zs);
        this.A0A = c9237Zs;
        A02();
    }

    public C7786Bu(C9237Zs c9237Zs, AttributeSet attributeSet, int i3) {
        super(c9237Zs, attributeSet, i3);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new C7802CA(this);
        this.A0C = new C7788Bw(this);
        this.A0B = new C7787Bv(this);
        this.A09 = new C714019(this, c9237Zs);
        this.A0A = c9237Zs;
        A02();
    }

    private void A02() {
        getEventBus().A03(this.A0D, this.A0C, this.A0B);
    }

    private void A04(Intent intent) {
        if (this.A05 == null) {
            A05(A01(IronSourceConstants.FIRST_INSTANCE_RESULT, 25, 92));
            return;
        }
        if (this.A00 == null && this.A08 == null) {
            A05(A01(139, 37, 74));
            String[] strArr = A0G;
            if (strArr[4].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            A0G[0] = "rwc2";
            return;
        }
        intent.putExtra(A01(237, 18, 91), this.A07);
        intent.putExtra(A01(322, 8, 97), EnumC8277KG.A09);
        intent.putExtra(A01(287, 8, 17), this.A00.toString());
        intent.putExtra(A01(187, 11, 84), this.A06 == null ? A01(0, 0, 6) : this.A06);
        intent.putExtra(A01(266, 8, 39), this.A08);
        intent.putExtra(A01(InterfaceC13347c3.c.b.f99507f, 24, 99), AbstractC8345LP.A00(this.A0A));
        intent.putExtra(A01(274, 13, 48), getCurrentPositionInMillis());
        String[] strArr2 = A0G;
        if (strArr2[7].length() != strArr2[3].length()) {
            throw new RuntimeException();
        }
        A0G[0] = "bFTSk0Gp6QusC65PcsD";
        intent.putExtra(A01(229, 8, 39), this.A0E);
        intent.putExtra(A01(255, 11, 7), this.A05.A0b());
        intent.putExtra(A01(295, 27, 99), getVideoProgressReportIntervalMs());
        intent.addFlags(DriveFile.MODE_READ_ONLY);
    }

    private void A05(String str) {
        this.A0A.A07().AA0(A01(198, 7, 74), AbstractC75628E.A28, new C75638F(AdErrorType.PARSER_FAILURE.getDefaultErrorMessage(), A01(90, 7, 92) + str));
        if (AdInternalSettings.isDebugBuild()) {
            Log.w(A0H, str);
        }
    }

    public final void A0n() {
        if (this.A01 != null) {
            this.A01.onCtaBroadcast();
        }
    }

    public final void A0o() {
        AdActivityIntent adActivityIntentA04 = C8312Kq.A04(this.A0A);
        A04(adActivityIntentA04);
        try {
            A0e(false, 6);
            setVisibility(8);
            C8312Kq.A0A(this.A0A, adActivityIntentA04);
        } catch (Exception e3) {
            this.A0A.A07().AA0(A01(176, 11, 123), AbstractC75628E.A0D, new C75638F(e3));
            Log.e(A01(97, 17, 97), A01(0, 90, InterfaceC13347c3.d.b.f99513d), e3);
        }
    }

    public InterfaceC8422Me getListener() {
        return this.A03;
    }

    public String getUniqueId() {
        return this.A0E;
    }

    @Override // com.facebook.ads.redexgen.core.C8822T7, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A09.A02();
    }

    @Override // com.facebook.ads.redexgen.core.C8822T7, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.A09.A03();
        super.onDetachedFromWindow();
    }

    public void setAdEventManager(InterfaceC8208J7 interfaceC8208J7) {
        this.A02 = interfaceC8208J7;
    }

    public void setClientToken(String str) {
        C76379S c76379s;
        if (this.A04 != null) {
            C8827TC c8827tc = this.A04;
            String[] strArr = A0G;
            if (strArr[5].charAt(7) == strArr[1].charAt(7)) {
                throw new RuntimeException();
            }
            A0G[2] = "geldSN57Uojbab2WOS9MzcIW4E8sQ4xA";
            c8827tc.A05();
        }
        if (this.A05 != null) {
            this.A05.A0o();
        }
        this.A06 = str;
        C8827TC c8827tc2 = null;
        if (str != null) {
            c76379s = new C76379S(this.A0A, this.A02, this, str);
        } else {
            c76379s = null;
        }
        this.A05 = c76379s;
        if (this.A05 != null && C8187Im.A1q(this.A0A)) {
            if (str != null) {
                c8827tc2 = new C8827TC(this.A0A, this.A02, this, str, this.A05, null);
            }
            this.A04 = c8827tc2;
            return;
        }
        this.A04 = null;
    }

    public void setEnableBackgroundVideo(boolean z2) {
        super.A0D.setBackgroundPlaybackEnabled(z2);
    }

    public void setListener(InterfaceC8422Me interfaceC8422Me) {
        this.A03 = interfaceC8422Me;
    }

    public void setNativeAd(NativeAd nativeAd) {
        this.A01 = nativeAd;
    }

    public void setVideoCTA(String str) {
        this.A07 = str;
    }

    @Override // com.facebook.ads.redexgen.core.C8822T7
    public void setVideoMPD(String str) {
        if (str != null && this.A05 == null) {
            A05(A01(IronSourceConstants.FIRST_INSTANCE_RESULT, 25, 92));
            return;
        }
        this.A08 = str;
        String[] strArr = A0G;
        if (strArr[7].length() != strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0G;
        strArr2[4] = "ao7Mn74HmNnh4";
        strArr2[6] = "E6rOC8IWnX5Ja";
        super.setVideoMPD(str);
    }

    @Override // com.facebook.ads.redexgen.core.C8822T7
    public void setVideoURI(Uri uri) {
        if (uri != null && this.A05 == null) {
            A05(A01(IronSourceConstants.FIRST_INSTANCE_RESULT, 25, 92));
            return;
        }
        this.A00 = uri;
        super.setVideoURI(uri);
        String[] strArr = A0G;
        if (strArr[5].charAt(7) == strArr[1].charAt(7)) {
            throw new RuntimeException();
        }
        A0G[0] = "z2OQUaNXEwktMvnJ8h1OzGBt0";
    }
}
