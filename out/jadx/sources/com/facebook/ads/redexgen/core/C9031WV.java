package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9031WV implements InterfaceC8208J7 {
    public static InterfaceC8208J7 A03;
    public static byte[] A04;
    public static final String A05;
    public static volatile boolean A06;
    public final C9236Zr A00;
    public final InterfaceC761091 A01;
    public final InterfaceC8207J6 A02;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{50, 119, 100, 119, 124, 102, 60, 54, 3, 3, Ascii.DC2, Ascii.SUB, 7, 3, Ascii.f52488RS, Ascii.f52481EM, Ascii.DLE, 87, 3, Ascii.CAN, 87, Ascii.ESC, Ascii.CAN, Ascii.DLE, 87, Ascii.SYN, Ascii.f52481EM, 87, Ascii.f52488RS, Ascii.f52481EM, 1, Ascii.SYN, Ascii.ESC, Ascii.f52488RS, 19, 87, 66, 100, 119, 117, 115, 87, 85, 94, 85, 66, 89, 83, Ascii.f52484GS, Ascii.DLE, Ascii.f52481EM, Ascii.f52482FF};
    }

    static {
        A03();
        A05 = C9031WV.class.getSimpleName();
        A06 = false;
    }

    public C9031WV(C9236Zr c9236Zr) {
        InterfaceC8206J5 dispatchCallback;
        this.A00 = c9236Zr;
        if (AbstractC8189Io.A0T(c9236Zr)) {
            this.A01 = AbstractC76088z.A00(c9236Zr);
            dispatchCallback = AbstractC8213JC.A00(c9236Zr, this.A01);
        } else {
            C7938Ef c7938EfA01 = AbstractC76088z.A01(c9236Zr);
            dispatchCallback = AbstractC8213JC.A01(c9236Zr, c7938EfA01);
            this.A01 = c7938EfA01;
        }
        this.A02 = new C9034WY(c9236Zr, dispatchCallback);
        ExecutorC8390M8.A08.execute(new C9033WX(this));
        A04(c9236Zr);
    }

    public static synchronized InterfaceC8208J7 A01(C9236Zr c9236Zr) {
        if (A03 == null) {
            A03 = new C9031WV(c9236Zr);
        }
        return A03;
    }

    public static synchronized void A04(C9236Zr c9236Zr) {
        if (A06) {
            return;
        }
        c9236Zr.A03().AB3();
        A06 = true;
    }

    private void A05(C8205J4 c8205j4) {
        if (!c8205j4.A0A()) {
            Log.e(A05, A02(7, 29, 55) + c8205j4.A06() + A02(0, 7, 82));
        } else {
            A06(c8205j4);
            this.A01.AHh(c8205j4, new C9032WW(this, c8205j4));
        }
    }

    private void A06(C8205J4 c8205j4) {
        switch (c8205j4.A06()) {
            case A0Q:
            case A0K:
            case A07:
            case A0J:
            case A0R:
            case A0T:
            case A0U:
                C75638F c75638f = new C75638F(new Exception(A02(36, 5, 86)));
                c75638f.A05(1);
                try {
                    c75638f.A07(new JSONObject().put(A02(48, 4, 41), c8205j4.A06().toString()));
                    break;
                } catch (JSONException unused) {
                }
                this.A00.A07().AA1(A02(41, 7, InterfaceC13347c3.d.b.f99519j), AbstractC75628E.A1H, c75638f);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void A9t(String str, Map<String, String> data) {
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A04).A02(EnumC8211JA.A04).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void A9v(String str, Map<String, String> data) {
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A04).A02(EnumC8211JA.A06).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void A9w(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A04).A02(EnumC8211JA.A07).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A0I)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void A9x(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A04).A02(EnumC8211JA.A08).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A06)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void A9z(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A04).A02(EnumC8211JA.A0B).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AA3(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A04).A02(EnumC8211JA.A0C).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AA6(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A05).A02(EnumC8211JA.A0D).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A0T)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AA7(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A05).A02(EnumC8211JA.A0E).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AA8(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A05).A02(EnumC8211JA.A0F).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A0V)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AA9(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A05).A02(EnumC8211JA.A0K).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A0W)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAI(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A05).A02(EnumC8211JA.A0H).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A0X)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAK(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A04).A02(EnumC8211JA.A0J).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A0Y)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAL(String str, Map<String, String> data, String str2, EnumC8210J9 enumC8210J9) {
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(enumC8210J9).A02(EnumC8211JA.A00(str2)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAM(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C8205J4 adEvent = new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A04).A02(EnumC8211JA.A0L).A07(this.A00);
        A05(adEvent);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAQ(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A05).A02(EnumC8211JA.A0N).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A0g)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAR(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A05).A02(EnumC8211JA.A0O).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A0h)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAT(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A01(EnumC8210J9.A04).A02(EnumC8211JA.A0P).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A0i)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAU(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A04).A02(EnumC8211JA.A0G).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAY(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A05).A02(EnumC8211JA.A0Q).A06(AbstractC8218JH.A0A(str, EnumC8215JE.A0m)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAZ(String str, Map<String, String> data) {
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A05).A02(EnumC8211JA.A0V).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AAb(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C8204J3().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC8210J9.A05).A02(EnumC8211JA.A0W).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8208J7
    public final void AEU(String str) {
        new AsyncTaskC8764SA(this.A00).execute(str);
    }
}
