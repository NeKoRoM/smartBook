package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1h */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C71741h {
    public static byte[] A05;
    public static String[] A06 = {"SwW", "nKJOmWTx3LjNZvOp7YbBROgXIyGkfXUh", "cNvS8LZQYgXEdOP85dYAvAy4C3J", "ICxq6EmLG0dgZi7UJ5PBV2wBsvrmCfpb", "tKedy3gZYTLe", "bmz0vq", "hvIAQTYE0cdtFIL2", "tj9oqRvQS19ndgZTuA"};
    public C74786f A00;
    public EnumC8518OC A01 = EnumC8518OC.A05;
    public ArrayList<C8605Pb> A02 = new ArrayList<>();
    public final AbstractC71451E A03;
    public final InterfaceC71731g A04;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A05 = new byte[]{-35, Ascii.ETB, 35, Ascii.f52483FS, Ascii.ESC, -66, -29, -23, -38, -25, -29, -42, -31, -107, -70, -25, -25, -28, -25, -107, -89, -91, -91, -85, -107, -20, -34, -23, -35, -28, -22, -23, -107, -42, -107, -21, -42, -31, -34, -39, -107, -74, -39, -66, -29, -37, -28, -93, Ascii.NAK, Ascii.CAN, 19, Ascii.CAN, Ascii.NAK, 40, Ascii.NAK, 19, Ascii.SYN, 41, 34, Ascii.CAN, 32, Ascii.f52481EM, -29, -14, -21, -36, -31, -38, -30, -25, -40, -23, -38, -21, -38, -26, -20, Ascii.DC2, Ascii.ETB, Ascii.DLE, Ascii.CAN, Ascii.f52484GS, Ascii.DC4, 19, -16, 19, -13, Ascii.DLE, 35, Ascii.DLE, -15, 36, Ascii.f52484GS, 19, Ascii.ESC, Ascii.DC4, Utf8.REPLACEMENT_BYTE, 68, 74, 59, 72, 73, 74, Utf8.REPLACEMENT_BYTE, 74, Utf8.REPLACEMENT_BYTE, 55, 66};
    }

    static {
        A06();
    }

    public C71741h(C9237Zs c9237Zs, C71871u c71871u, InterfaceC71731g interfaceC71731g, String str) {
        JSONObject dataObject = c71871u.A03();
        this.A03 = A01(c9237Zs, c71871u, str, dataObject);
        this.A04 = interfaceC71731g;
    }

    private AdError A00(C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD) {
        if (abstractC9379cD == null || abstractC9379cD.A1W().isEmpty()) {
            c9237Zs.A07().AA0(A04(62, 3, 33), AbstractC75628E.A0Z, new C75638F(A04(5, 43, 20)));
            return AdError.internalError(2006);
        }
        return null;
    }

    public static AbstractC71451E A01(C9237Zs c9237Zs, C71871u c71871u, String str, JSONObject jSONObject) {
        AbstractC71451E abstractC71451EA02 = null;
        if (jSONObject.has(A04(65, 12, 24))) {
            try {
                abstractC71451EA02 = C9377cB.A03(jSONObject, c9237Zs, true);
                abstractC71451EA02.A0x(true);
                abstractC71451EA02.A0u(A04(96, 12, 117));
            } catch (JSONException unused) {
            }
        }
        if (abstractC71451EA02 == null) {
            abstractC71451EA02 = C8005Fm.A02(jSONObject, c9237Zs);
        }
        abstractC71451EA02.A0t(str);
        C75818X c75818xA01 = c71871u.A01();
        if (c75818xA01 != null) {
            abstractC71451EA02.A0p(c75818xA01.A06());
        }
        return abstractC71451EA02;
    }

    private C74786f A03(C9237Zs c9237Zs) {
        return this.A00 != null ? this.A00 : new C74786f(c9237Zs);
    }

    private void A08(C9237Zs c9237Zs, C8005Fm c8005Fm) {
        C71681b playableData = c8005Fm.A1P().A0E().A06();
        A0B(playableData != null ? playableData.A0B() : EnumC8518OC.A05);
        C9368c2 c9368c2 = new C9368c2(this);
        C74786f c74786f = new C74786f(c9237Zs);
        boolean z2 = C8187Im.A26(c9237Zs) && C744365.A0A(c8005Fm.A0o());
        if (z2) {
            C744365 unifiedAssetsLoader = new C744365(c74786f, c8005Fm.A0o(), c8005Fm.A0c(), c8005Fm.A0l(), z2, new C9367c1(this));
            c74786f.A0d(new C8216JF(c8005Fm.A1U(), c9237Zs.A09()));
            unifiedAssetsLoader.A0B();
            return;
        }
        AbstractC71841r.A02(c9237Zs, c8005Fm, true, c9368c2);
    }

    private void A09(C9237Zs c9237Zs, EnumSet<CacheFlag> enumSet, AbstractC9379cD abstractC9379cD, int i3, InterfaceC71731g interfaceC71731g) {
        boolean zA19 = abstractC9379cD.A19();
        C74786f c74786fA03 = A03(c9237Zs);
        c74786fA03.A0d(new C8216JF(abstractC9379cD.A1U(), c9237Zs.A09()));
        boolean z2 = C8187Im.A26(c9237Zs) && C744365.A0A(abstractC9379cD.A0o());
        if (z2) {
            new C744365(c74786fA03, abstractC9379cD.A0o(), abstractC9379cD.A0c(), abstractC9379cD.A0l(), z2, new C9371c5(this, c9237Zs, zA19, abstractC9379cD, interfaceC71731g)).A0B();
            return;
        }
        String strA04 = A04(96, 12, 117);
        if (zA19) {
            C74746b c74746b = new C74746b(abstractC9379cD.A0Z(), abstractC9379cD.A0l(), strA04);
            c74746b.A04 = true;
            c74746b.A03 = A04(0, 5, 78);
            c74786fA03.A0X(c74746b);
        }
        c74786fA03.A0c(new C74766d(abstractC9379cD.A1S().A01(), C8649QJ.A04, C8649QJ.A04, abstractC9379cD.A0l(), A04(96, 12, 117)));
        boolean zContains = enumSet.contains(CacheFlag.VIDEO);
        int i4 = 0;
        boolean zA2n = C8187Im.A2n(c9237Zs, C8720RS.A03());
        for (C71461F adInfo : abstractC9379cD.A1W()) {
            C74766d c74766d = new C74766d(adInfo.A0E().A07(), AbstractC71801n.A00(adInfo.A0E()), AbstractC71801n.A01(adInfo.A0E()), abstractC9379cD.A0l(), A04(96, 12, 117));
            if (i4 == 0) {
                c74786fA03.A0b(c74766d);
            } else {
                c74786fA03.A0c(c74766d);
            }
            Iterator<String> it = adInfo.A0H().A01().iterator();
            while (it.hasNext()) {
                c74786fA03.A0c(new C74766d(it.next(), -1, -1, abstractC9379cD.A0l(), A04(96, 12, 117)));
            }
            if (zContains && !TextUtils.isEmpty(adInfo.A0E().A08())) {
                C74746b c74746b2 = new C74746b(adInfo.A0E().A08(), abstractC9379cD.A0l(), A04(96, 12, 117), adInfo.A0E().A05());
                c74746b2.A04 = false;
                if (i4 == 0) {
                    if (zA19 && !zA2n) {
                        c74786fA03.A0X(c74746b2);
                    } else {
                        c74786fA03.A0a(c74746b2);
                    }
                } else if (zA19 && !zA2n) {
                    c74786fA03.A0Y(c74746b2);
                } else {
                    c74786fA03.A0Z(c74746b2);
                }
            }
            i4++;
        }
        c74786fA03.A0W(new C9369c3(this, c9237Zs, zA19, abstractC9379cD, interfaceC71731g), new C74716Y(abstractC9379cD.A0l(), strA04, i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A(C9237Zs c9237Zs, EnumSet<CacheFlag> enumSet, C9377cB c9377cB, AbstractC9379cD abstractC9379cD, int i3, InterfaceC71731g interfaceC71731g) {
        A09(c9237Zs, enumSet, abstractC9379cD, i3, new C9373c7(this, c9237Zs, abstractC9379cD, c9377cB, i3, interfaceC71731g, enumSet));
    }

    private void A0B(EnumC8518OC enumC8518OC) {
        this.A01 = enumC8518OC;
    }

    private boolean A0C(C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD) {
        AdError adErrorA00 = A00(c9237Zs, abstractC9379cD);
        if (adErrorA00 != null) {
            this.A04.AB4(adErrorA00);
            return true;
        }
        return false;
    }

    public final AbstractC71451E A0D() {
        return this.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        return com.facebook.ads.redexgen.core.EnumC8277KG.A0D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        return com.facebook.ads.redexgen.core.EnumC8277KG.A0B;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC8277KG A0E() {
        if (this.A03.A15()) {
            return EnumC8277KG.A04;
        }
        AbstractC9379cD abstractC9379cD = (AbstractC9379cD) this.A03;
        if (abstractC9379cD.A19()) {
            return EnumC8277KG.A06;
        }
        if (abstractC9379cD.A1W().size() > 1) {
            return EnumC8277KG.A0A;
        }
        C71681b c71681bA06 = abstractC9379cD.A1P().A0E().A06();
        if (A06[4].length() == 14) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[1] = "HO5lN2vl3hawZ3xdOTbB4PXxItmZOFKM";
        strArr[3] = "QabHGQsenJFHZf5mHftqzVXi6FXcwsQx";
        if (c71681bA06 != null) {
            return EnumC8277KG.A0C;
        }
        boolean zA0L = A0L(abstractC9379cD);
        if (A06[0].length() != 2) {
            String[] strArr2 = A06;
            strArr2[1] = "iV2CDA2M2IfUZLXvhnmiNr1pV0Sur2CQ";
            strArr2[3] = "GDT4frbvCKvkZrCQcOaJTMqN9T6RIdn0";
        }
    }

    public final EnumC8518OC A0F() {
        return this.A01;
    }

    public final String A0G() {
        if (this.A03.A15()) {
            return ((C9377cB) this.A03).A1Q();
        }
        return ((AbstractC9379cD) this.A03).A1U();
    }

    public final void A0H() {
        this.A04.AHE();
    }

    public final void A0I(Intent intent, RewardData rewardData, String str) {
        this.A03.A0r(rewardData);
        this.A03.A0v(str);
        if (A0D().A15()) {
            intent.putExtra(A04(77, 19, 78), this.A03);
        }
        intent.putExtra(A04(48, 14, 83), this.A03);
    }

    public final void A0J(C9237Zs c9237Zs, EnumSet<CacheFlag> enumSet) {
        if (A0E() == EnumC8277KG.A04) {
            C9377cB c9377cB = (C9377cB) this.A03;
            AbstractC9379cD abstractC9379cDA1M = c9377cB.A1M();
            if (A0C(c9237Zs, abstractC9379cDA1M) || abstractC9379cDA1M == null) {
                return;
            }
            this.A04.AEv();
            A0A(c9237Zs, enumSet, c9377cB, abstractC9379cDA1M, 0, this.A04);
            return;
        }
        AbstractC9379cD abstractC9379cD = (AbstractC9379cD) this.A03;
        if (A06[5].length() == 0) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[1] = "h3j4XQE4N9RDZ4AU6tvjsFYKX3e30HKG";
        strArr[3] = "lDhcJ7lgFtqhZjTb781X3zaoWDc2BWUc";
        if (A0C(c9237Zs, abstractC9379cD)) {
            return;
        }
        this.A04.AEv();
        if (A0E() == EnumC8277KG.A0C) {
            C8005Fm c8005Fm = (C8005Fm) this.A03;
            String[] strArr2 = A06;
            if (strArr2[2].length() != strArr2[6].length()) {
                A06[7] = "0uVLF1bkkTEn2WeYm46QMmOd1A6";
                A08(c9237Zs, c8005Fm);
                return;
            } else {
                A08(c9237Zs, c8005Fm);
                return;
            }
        }
        A09(c9237Zs, enumSet, (C8005Fm) this.A03, -1, this.A04);
    }

    public final boolean A0K() {
        return this.A03.A11();
    }

    public final boolean A0L(AbstractC9379cD abstractC9379cD) {
        return !TextUtils.isEmpty(abstractC9379cD.A1P().A0E().A08());
    }
}
