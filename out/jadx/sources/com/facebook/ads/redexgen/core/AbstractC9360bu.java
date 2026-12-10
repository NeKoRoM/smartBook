package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.dynamicloading.FlashPreferences;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bu */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9360bu implements InterfaceC8269K8 {
    public static byte[] A0D;
    public static String[] A0E = {"mx9sJqsz4sgJcdPgoYbgRIW9VnwzqRx6", "rFbyGWP2Ub8PQhtH", "vlmOFoI5eqS6Nw0ENJhYNh6o4BRmenqE", "", "JTMxf3amnDxIP84vbXSIdB2jgXN5bQ", "LkG9NIMCA2H26FKF", "xLNm9V1ZNmyFYJ5qhdZubuzSePd6Iimu", "7SoM7bEoo8CKfR8pxc6QG8O9JCd0xBEh"};
    public static final Handler A0F;
    public static final C71250u A0G = null;
    public static final C8270K9 A0H = null;
    public static final String A0I;
    public InterfaceC71200p A00;
    public InterfaceC71200p A01;
    public C75808W A04;
    public C8267K6 A05;
    public C8270K9 A06;
    public AbstractC71210q A07;
    public final C71861t A08;
    public final InterfaceC8208J7 A09;
    public final C71250u A0A;
    public final C9237Zs A0B;
    public volatile boolean A0C;
    public long A03 = -1;
    public String A02 = null;

    public static String A07(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 95);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0D = new byte[]{-58, -23, -26, -11, -7, -22, -9, -91, -23, -12, -22, -8, -91, -13, -12, -7, -91, -22, -3, -18, -8, -7, -14, Ascii.NAK, Ascii.DC2, 33, 37, Ascii.SYN, 35, -47, Ascii.SUB, 36, -47, Ascii.f52492US, 38, Ascii.f52484GS, Ascii.f52484GS, -47, -39, Ascii.DC4, Ascii.f52481EM, Ascii.DC2, Ascii.SUB, Ascii.f52492US, -47, Ascii.f52492US, 32, 37, -47, Ascii.f52484GS, 32, Ascii.DC2, Ascii.NAK, Ascii.SYN, Ascii.NAK, -38, -56, -21, -24, -9, -5, -20, -7, -89, -16, -6, -89, -11, -4, -13, -13, -89, -81, -22, -17, -24, -16, -11, -20, -21, -80, -91, -56, -59, -44, -40, -55, -42, -124, -51, -41, -124, -46, -39, -48, -48, -124, -116, -46, -45, -124, -57, -52, -59, -51, -46, -115, 6, 41, 38, 53, 57, 42, 55, -27, 46, 56, -27, 51, 58, 49, 49, -27, 52, 51, -27, 56, 57, 38, 55, 57, 6, 41, -21, Ascii.f52482FF, -67, 10, Ascii.f52482FF, Ascii.f52489SI, 2, -67, -2, 1, -67, 0, -2, Ascii.f52493VT, 1, 6, 1, -2, 17, 2, Ascii.DLE, -53, -50, -23, -26, -27, -34, -105, -40, -37, -40, -25, -21, -36, -23, -105, -21, -16, -25, -36, -91, Utf8.REPLACEMENT_BYTE, 66, -2, Utf8.REPLACEMENT_BYTE, 74, 80, 67, Utf8.REPLACEMENT_BYTE, 66, 87, -2, 81, 82, Utf8.REPLACEMENT_BYTE, 80, 82, 67, 66, 47, 50, 65, -51, -36, -43, 62, 67, 60, 68, 73, 58, 75, 60, 77, 60, 72, 78, -50, -33, -29, -32, -13, -32, -50, -31, -23, -28, -30, -13, -97, -24, -14, -97, -19, -12, -21, -21, 19, Ascii.f52483FS, 17, 32, 39, Ascii.f52488RS, 34, 19, Ascii.DC2, Ascii.f52480CR, Ascii.ETB, Ascii.DC2, 60, 69, 77, 64, 73, 70, 69, 68, 60, 69, 75, -9, 64, 74, -9, 60, 68, 71, 75, 80, 51, 57, 46, 64, 53, 44, 48, 60, 59, 51, 54, 52, Ascii.NAK, 33, Ascii.DC4, 32, 36, Ascii.DC4, Ascii.f52484GS, Ascii.DC2, 40, Ascii.f52490SO, Ascii.DC2, Ascii.DLE, Ascii.f52492US, Ascii.f52492US, Ascii.CAN, Ascii.f52484GS, Ascii.SYN, -3, 2, 10, -11, 0, -3, -8, -76, 4, 0, -11, -9, -7, 1, -7, 2, 8, -76, -3, 2, -76, 6, -7, 7, 4, 3, 2, 7, -7, 36, 39, Ascii.f52481EM, Ascii.f52483FS, Ascii.ETB, 44, 33, 37, Ascii.f52484GS, Ascii.ETB, 37, 43, 17, 4, Ascii.DLE, Ascii.DC4, 4, Ascii.DC2, 19, -2, 8, 3, 10, 5, -7, -10, 9, -6, -12, 9, -2, 2, -6, 8, 9, -10, 2, 5};
    }

    public abstract void A0O();

    public abstract void A0Q(InterfaceC71200p interfaceC71200p, C75808W c75808w, C75788U c75788u, C71871u c71871u);

    static {
        A08();
        AbstractC8387M5.A02();
        A0I = AbstractC9360bu.class.getSimpleName();
        A0F = new Handler(Looper.getMainLooper());
    }

    public AbstractC9360bu(C9237Zs c9237Zs, C71861t c71861t) {
        this.A0B = c9237Zs;
        this.A08 = c71861t;
        if (A0H != null) {
            this.A06 = A0H;
        } else {
            this.A06 = new C8270K9(this.A0B);
        }
        this.A06.A0Q(this);
        if (A0G != null) {
            this.A0A = A0G;
        } else {
            this.A0A = new C71250u();
        }
        DynamicLoaderFactory.makeLoader(this.A0B).getInitApi().onAdLoadInvoked(this.A0B);
        this.A09 = c9237Zs.A09();
        this.A0B.A0E().A5D();
    }

    private void A09(C75808W c75808w) {
        if (ProcessUtils.isRemoteRenderingProcess()) {
            return;
        }
        SharedPreferences sharedPreferences = FlashPreferences.getSharedPreferences(this.A0B);
        if (c75808w.A0C() != null) {
            sharedPreferences.edit().putString(A07(262, 12, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS), c75808w.A0C()).putLong(A07(342, 16, 54), System.currentTimeMillis()).apply();
            return;
        }
        sharedPreferences.edit().clear().apply();
    }

    private void A0A(C8994Vu c8994Vu) {
        C75808W placement = c8994Vu.A00();
        if (placement == null || placement.A05() == null) {
            String strA07 = A07(291, 29, 53);
            C8242Jg error = new C8242Jg(AdErrorType.NO_AD_PLACEMENT, strA07);
            this.A0B.A0E().A5F(error.A03().getErrorCode(), strA07);
            if (this.A07 != null) {
                this.A07.A0G(error);
                return;
            }
            return;
        }
        this.A04 = placement;
        this.A00 = null;
        C75808W c75808w = this.A04;
        JSONObject jSONObjectA0E = c75808w.A0E();
        String strA08 = A07(195, 3, 13);
        if (jSONObjectA0E == null) {
            C75788U c75788uA04 = c75808w.A04();
            if (!A0E(c75808w, c75788uA04)) {
                return;
            }
            if (this.A00 == null) {
                this.A0B.A07().AA0(strA08, AbstractC75628E.A0a, new C75638F(A07(81, 26, 5), c75788uA04.A02()));
                ABs(C8242Jg.A00(AdErrorType.INTERNAL_ERROR));
                return;
            }
            A0Q(this.A00, c75808w, c75788uA04, new C71871u(c75788uA04.A04(), c75808w.A05(), this.A08.A0A, c75808w.A05().A0C()));
        } else {
            ArrayList arrayList = new ArrayList();
            C75788U c75788uA05 = c75808w.A04();
            do {
                if (arrayList.isEmpty()) {
                    if (A0E(c75808w, c75788uA05)) {
                        arrayList.add(c75788uA05);
                    } else {
                        return;
                    }
                } else if (A0D(c75788uA05)) {
                    arrayList.add(c75788uA05);
                }
                c75788uA05 = c75808w.A04();
            } while (c75788uA05 != null);
            InterfaceC71200p interfaceC71200p = this.A00;
            String[] strArr = A0E;
            if (strArr[7].charAt(26) != strArr[6].charAt(26)) {
                throw new RuntimeException();
            }
            A0E[2] = "ioxWOihgwDfBac41kTr6w1CF9LpRHapv";
            if (interfaceC71200p == null) {
                this.A0B.A07().AA0(strA08, AbstractC75628E.A0a, new C75638F(A07(56, 25, 40), ((C75788U) arrayList.get(0)).A02()));
                ABs(C8242Jg.A00(AdErrorType.INTERNAL_ERROR));
                return;
            }
            boolean z2 = false;
            try {
                if (arrayList.size() > 1 && this.A00 != null && this.A00.AH5()) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((C75788U) it.next()).A04());
                    }
                    jSONObject.put(A07(PsExtractor.AUDIO_STREAM, 3, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL), jSONArray);
                    jSONObject.put(A07(198, 12, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES), c75808w.A0E());
                    A0Q(this.A00, c75808w, c75788uA05, new C71871u(jSONObject, c75808w.A05(), this.A08.A0A, c75808w.A05().A0C()));
                    z2 = true;
                }
            } catch (Exception unused) {
                z2 = false;
            }
            if (!z2) {
                if (arrayList.isEmpty()) {
                    C8242Jg c8242JgA01 = C8242Jg.A01(AdErrorType.NO_FILL, A07(0, 0, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS));
                    this.A0B.A0E().A5F(c8242JgA01.A03().getErrorCode(), A07(133, 22, 62));
                    if (this.A07 != null) {
                        this.A07.A0G(c8242JgA01);
                        return;
                    }
                    return;
                }
                if (this.A00 == null) {
                    this.A0B.A07().AA0(strA08, AbstractC75628E.A0a, new C75638F(A07(22, 34, 82), ((C75788U) arrayList.get(0)).A02()));
                    ABs(C8242Jg.A00(AdErrorType.INTERNAL_ERROR));
                    return;
                }
                C75788U c75788u = (C75788U) arrayList.get(0);
                A0Q(this.A00, c75808w, c75788u, new C71871u(c75788u.A04(), c75808w.A05(), this.A08.A0A, c75808w.A05().A0C()));
            }
        }
        A09(placement);
    }

    private final void A0B(String str, AdExperienceType adExperienceType) {
        this.A0B.A0E().A5G(str != null);
        this.A03 = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT < 17) {
            ABs(new C8242Jg(AdErrorType.API_NOT_SUPPORTED, A07(0, 0, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS)));
            return;
        }
        try {
            C8251Jq bidPayload = new C8251Jq(this.A0B, str, this.A08.A0A, this.A08.A09);
            this.A05 = this.A08.A00(this.A0B, bidPayload, adExperienceType);
            if (this.A06 != null) {
                this.A06.A0P(this.A05);
            }
        } catch (C8243Jh e3) {
            ABs(C8242Jg.A02(e3));
        }
    }

    private void A0C(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.A02 = jSONObject.optString(A07(230, 12, 79));
            C71270w.A01(this.A0B).A0O(jSONObject);
        }
    }

    private boolean A0D(C75788U c75788u) {
        return (c75788u == null || c75788u.A04() == null) ? false : true;
    }

    private boolean A0E(C75808W c75808w, C75788U c75788u) {
        String strA07 = A07(0, 0, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS);
        if (c75788u == null) {
            C8242Jg c8242JgA01 = C8242Jg.A01(AdErrorType.NO_FILL, strA07);
            this.A0B.A0E().A5F(c8242JgA01.A03().getErrorCode(), A07(133, 22, 62));
            if (this.A07 != null) {
                this.A07.A0G(c8242JgA01);
            }
            return false;
        }
        String strA02 = c75788u.A02();
        InterfaceC71200p interfaceC71200pA00 = this.A0A.A00(this.A0B, c75808w.A05().A0D());
        if (interfaceC71200pA00 == null) {
            this.A0B.A07().AA0(A07(195, 3, 13), AbstractC75628E.A0a, new C75638F(A07(0, 22, 38), strA02));
            ABs(C8242Jg.A00(AdErrorType.INTERNAL_ERROR));
            return false;
        }
        if (!this.A08.A01().contains(interfaceC71200pA00.A82())) {
            C8242Jg c8242JgA02 = C8242Jg.A01(AdErrorType.INTERNAL_ERROR, strA07);
            this.A0B.A0E().A5F(c8242JgA02.A03().getErrorCode(), A07(155, 19, 24));
            if (this.A07 != null) {
                AbstractC71210q abstractC71210q = this.A07;
                if (A0E[0].length() != 32) {
                    throw new RuntimeException();
                }
                String[] strArr = A0E;
                strArr[7] = "XDVsCbJ3K5v8dlUMGtS0uKtjThdAM1fs";
                strArr[6] = "AXbWkB0jI9efrJtSTWvCCcVR8Wd1ee9G";
                abstractC71210q.A0G(c8242JgA02);
            }
            return false;
        }
        this.A00 = interfaceC71200pA00;
        JSONObject jSONObjectA04 = c75788u.A04();
        if (jSONObjectA04 != null) {
            String strOptString = jSONObjectA04.optString(A07(332, 10, 64));
            this.A0B.A0E().AGd(strOptString);
            this.A0B.A0C(strOptString);
            C9236Zr c9236ZrA00 = AbstractC75307i.A00();
            if (c9236ZrA00 != null) {
                c9236ZrA00.A0C(strOptString);
            }
            JSONObject dataObject = jSONObjectA04.optJSONObject(A07(274, 17, 80));
            A0C(dataObject);
            if (this.A05 == null) {
                String strA08 = A07(242, 20, 120);
                C8242Jg c8242JgA03 = C8242Jg.A01(AdErrorType.UNKNOWN_ERROR, strA08);
                this.A0B.A0E().A5F(c8242JgA03.A03().getErrorCode(), strA08);
                if (this.A07 != null) {
                    this.A07.A0G(c8242JgA03);
                }
                return false;
            }
            return true;
        }
        String strA09 = A07(212, 18, 32);
        C8242Jg c8242JgA04 = C8242Jg.A01(AdErrorType.UNKNOWN_ERROR, strA09);
        this.A0B.A0E().A5F(c8242JgA04.A03().getErrorCode(), strA09);
        if (this.A07 != null) {
            this.A07.A0G(c8242JgA04);
        }
        return false;
    }

    public final long A0F() {
        if (this.A04 != null) {
            return this.A04.A03();
        }
        String[] strArr = A0E;
        if (strArr[7].charAt(26) != strArr[6].charAt(26)) {
            throw new RuntimeException();
        }
        A0E[2] = "cOTrI9DB0oxjTyLR1voyMrEgWVbVphTL";
        return -1L;
    }

    public final Handler A0G() {
        return A0F;
    }

    public AbstractC71451E A0H() {
        if (this.A01 != null) {
            InterfaceC71200p interfaceC71200p = this.A01;
            if (A0E[2].charAt(15) == 'D') {
                return ((AbstractC9383cH) interfaceC71200p).A0H();
            }
            A0E[0] = "oRXWb94touLPnP0lmqQIoCQNN81QkmVq";
            return ((AbstractC9383cH) interfaceC71200p).A0H();
        }
        String[] strArr = A0E;
        if (strArr[3].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[7] = "c4mFc8cvcfHQyghvzrB7bYP2aMdrhGND";
        strArr2[6] = "OOjdStzIF6ducmayoMT1WxOsFGdjLtMG";
        return null;
    }

    public final C75818X A0I() {
        if (this.A04 == null) {
            return null;
        }
        return this.A04.A05();
    }

    public final void A0J() {
        if (!C8187Im.A1l(this.A0B)) {
            return;
        }
        InterfaceC71200p interfaceC71200p = this.A01;
        String[] strArr = A0E;
        if (strArr[3].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[3] = "";
        strArr2[4] = "YS2d1pFjROLoYd3yH38ADYRoaACmCS";
        if (interfaceC71200p != null) {
            C8303Kh.A00(this.A0B).A0D(this.A01.A82().toString(), this.A01.A6r());
        }
        if (this.A06 != null) {
            this.A06.A0Q(null);
            this.A06 = null;
        }
        this.A07 = null;
        this.A00 = null;
        this.A01 = null;
    }

    public final void A0K() {
        String strA6r;
        this.A0B.A0E().A3C(C8376Lu.A01(this.A03));
        if (this.A01 == null || (strA6r = this.A01.A6r()) == null) {
            return;
        }
        HashMap map = new HashMap();
        String strA04 = C8376Lu.A04(this.A03);
        String clientToken = A07(320, 12, 89);
        map.put(clientToken, strA04);
        new C8216JF(strA6r, this.A09).A04(EnumC8215JE.A08, map);
    }

    public final void A0L() {
        InterfaceC71200p interfaceC71200p = this.A01;
        String strA07 = A07(195, 3, 13);
        if (interfaceC71200p == null) {
            String strA08 = A07(107, 26, 102);
            this.A0B.A07().AA0(strA07, AbstractC75628E.A0Q, new C75638F(strA08));
            AdErrorType adErrorType = AdErrorType.INTERNAL_ERROR;
            this.A0B.A0E().A5F(adErrorType.getErrorCode(), strA08);
            if (this.A07 != null) {
                AbstractC71210q abstractC71210q = this.A07;
                String errorMessage = adErrorType.getDefaultErrorMessage();
                abstractC71210q.A0G(C8242Jg.A01(adErrorType, errorMessage));
            }
            this.A0B.A0E().A5I();
            return;
        }
        if (this.A0C) {
            String strA09 = A07(174, 18, 127);
            this.A0B.A07().AA0(strA07, AbstractC75628E.A0M, new C75638F(strA09));
            AdErrorType adErrorType2 = AdErrorType.AD_ALREADY_STARTED;
            this.A0B.A0E().A5F(adErrorType2.getErrorCode(), strA09);
            if (this.A07 != null) {
                AbstractC71210q abstractC71210q2 = this.A07;
                String errorMessage2 = adErrorType2.getDefaultErrorMessage();
                abstractC71210q2.A0G(C8242Jg.A01(adErrorType2, errorMessage2));
            }
            this.A0B.A0E().A5H();
            return;
        }
        if (!TextUtils.isEmpty(this.A01.A6r())) {
            this.A09.AAT(this.A01.A6r());
        }
        this.A0B.A0E().A5J();
        this.A0C = true;
        A0O();
    }

    public final void A0M() {
        A0X(false);
    }

    public final void A0N() {
        if (this.A02 != null) {
            C71270w.A01(this.A0B).A0N(this.A02);
        }
    }

    public final void A0P(InterfaceC71200p interfaceC71200p) {
        if (interfaceC71200p != null) {
            interfaceC71200p.onDestroy();
        }
    }

    public final void A0R(AbstractC71210q abstractC71210q) {
        this.A07 = abstractC71210q;
    }

    public final void A0S(C71871u c71871u) {
        A0U(c71871u.A03().optString(A07(210, 2, 12)));
    }

    public void A0T(String str) {
        A0B(str, null);
    }

    public final void A0U(String str) {
        this.A0B.A0E().A5C();
        if (!TextUtils.isEmpty(str)) {
            new C8216JF(str, this.A09).A04(EnumC8215JE.A04, null);
        }
    }

    public final void A0V(String str) {
        A0T(str);
    }

    public final void A0W(String str, AdExperienceType adExperienceType) {
        A0B(str, adExperienceType);
    }

    public void A0X(boolean z2) {
        if (!z2 && !this.A0C) {
            return;
        }
        this.A0B.A0E().A5K();
        A0P(this.A01);
        this.A0C = false;
    }

    public final boolean A0Y() {
        return this.A04 == null || this.A04.A0H();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8269K8
    public final synchronized void ABs(C8242Jg c8242Jg) {
        A0G().post(new C9361bv(this, c8242Jg));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8269K8
    public final synchronized void ADj(C8994Vu c8994Vu) {
        try {
            A0A(c8994Vu);
        } catch (Exception e3) {
            this.A0B.A07().AA0(A07(195, 3, 13), AbstractC75628E.A0T, new C75638F(e3));
        }
    }
}
