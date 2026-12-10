package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8009Fq extends AbstractC9383cH {
    public static C74786f A0D;
    public static byte[] A0E;
    public static String[] A0F = {"g9SdUg6XNSnvVCS02jX19aczyGq48qDV", "lGSQ9LsgX83H3UqklEPZgAjaPEKabNT0", "y0oXMo4BXc2on8MNFvJxgBv", "Ulfd9L14l0ScyK0QB689zsPu0EZ5wfqr", "W3xKKEfUMxBXJmvfztSkCM8j4ls7Vw3H", "lNYBpqeQZYlfeCveDiVEAZh", "rx8", "elj"};
    public long A00;
    public InterfaceC713817 A01;
    public C713918 A02;
    public AbstractC71451E A03;
    public C9237Zs A04;
    public EnumC8277KG A05;
    public C8605Pb A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public final String A0B = UUID.randomUUID().toString();
    public final AtomicBoolean A0C = new AtomicBoolean();

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 51);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0E = new byte[]{-98, -16, -14, -14, -12, -5, -12, 1, -2, -4, -12, 3, -12, 1, -18, 1, -2, 3, -16, 3, -8, -2, -3, -58, -45, -60, -58, -56, -39, -50, -37, -50, -39, -34, 1, 6, -1, 7, Ascii.f52482FF, 3, 2, -33, 2, -30, -1, Ascii.DC2, -1, -32, 19, Ascii.f52482FF, 2, 10, 3, Ascii.f52484GS, Ascii.NAK, Ascii.DC4, Ascii.f52481EM, 17, 36, Ascii.f52481EM, Ascii.f52492US, Ascii.f52488RS, -12, 17, 36, 17, Ascii.DLE, Ascii.f52482FF, 1, 3, 5, Ascii.f52480CR, 5, Ascii.f52490SO, Ascii.DC4, -23, 4, -68, -66, -79, -80, -79, -78, -75, -70, -79, -80, -101, -66, -75, -79, -70, -64, -83, -64, -75, -69, -70, -105, -79, -59, -17, -30, -18, -14, -30, -16, -15, -47, -26, -22, -30, -2, -15, 3, -19, -2, -16, -33, -15, -2, 2, -15, -2, -31, -34, -40, -13, -26, -8, -30, -13, -27, -26, -27, -41, -22, -27, -26, -16, -62, -27, -59, -30, -11, -30, -61, -10, -17, -27, -19, -26, Ascii.f52483FS, Ascii.f52489SI, 33, Ascii.f52493VT, Ascii.f52483FS, Ascii.f52490SO, Ascii.f52489SI, Ascii.f52490SO, 9, 32, 19, Ascii.f52490SO, Ascii.f52489SI, Ascii.f52481EM, -61, -68, -73, -65, -61, -77, -105, -78, -4, -17, -21, -3, -38, -1, -10, -21};
    }

    static {
        A08();
    }

    private void A06() {
        C72432o.A00(this.A04).A06(this.A02, this.A02.A00());
    }

    private void A07() {
        if (this.A02 != null) {
            try {
                C72432o.A00(this.A04).A05(this.A02);
            } catch (Exception unused) {
            }
        }
    }

    private void A09(Intent intent) {
        int i3 = super.A00;
        String strA04 = A04(77, 24, 25);
        if (i3 != -1 && Settings.System.getInt(this.A04.getContentResolver(), A04(1, 22, 92), 0) != 1) {
            int i4 = super.A00;
            String[] strArr = A0F;
            if (strArr[4].charAt(19) == strArr[0].charAt(19)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[5] = "RWC7frN5DjKRH0uo4BJmLzj";
            strArr2[2] = "FPcb0UYEDF6wwONX6Ty9E2F";
            intent.putExtra(strA04, i4);
            return;
        }
        C9237Zs c9237Zs = this.A04;
        String[] strArr3 = A0F;
        if (strArr3[7].length() == strArr3[6].length()) {
            String[] strArr4 = A0F;
            strArr4[5] = "O4w3do1khQsKhsE3USwlJ7C";
            strArr4[2] = "rALKIAVwphrvKmHx0hqaLzY";
            if (C8187Im.A0f(c9237Zs)) {
                return;
            }
        } else if (C8187Im.A0f(c9237Zs)) {
            return;
        }
        intent.putExtra(strA04, 6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B(C9237Zs c9237Zs, C9377cB c9377cB, int i3) {
        if (i3 >= c9377cB.A1K()) {
            return;
        }
        C8003Fk c8003Fk = (C8003Fk) c9377cB.A1N(i3);
        A0D = new C74786f(c9237Zs);
        A0D.A0d(new C8216JF(c8003Fk.A1U(), c9237Zs.A09()));
        AbstractC71851s.A02(c9237Zs, A0D, c8003Fk);
        A0D.A0W(new C8010Fr(this, i3 == 0, c9237Zs, c8003Fk, c9377cB, i3), new C74716Y(c8003Fk.A0l(), A04(152, 14, 119), i3));
    }

    private void A0C(boolean z2) {
        if (this.A05 == EnumC8277KG.A0F) {
            A0E(z2);
            return;
        }
        if (this.A05 == EnumC8277KG.A0H) {
            A0F(z2);
        } else if (this.A05 == EnumC8277KG.A0G) {
            A0D(z2);
        } else {
            A0F(z2);
        }
    }

    private void A0D(boolean z2) {
        C74786f c74786f = new C74786f(this.A04);
        boolean z3 = C8187Im.A26(this.A04) && C744365.A0A(this.A03.A0o());
        if (z3) {
            C744365 unifiedAssetsLoader = new C744365(c74786f, this.A03.A0o(), this.A03.A0c(), this.A03.A0l(), z3, new C9391cP(this));
            c74786f.A0d(new C8216JF(((AbstractC9379cD) this.A03).A1U(), this.A04.A09()));
            unifiedAssetsLoader.A0B();
            return;
        }
        AbstractC71841r.A02(this.A04, (AbstractC9379cD) this.A03, z2, new C9390cO(this));
    }

    private void A0E(boolean z2) {
        C74786f c74786f = new C74786f(this.A04);
        c74786f.A0d(new C8216JF(((AbstractC9379cD) this.A03).A1U(), this.A04.A09()));
        AbstractC71851s.A03(this.A04, c74786f, (C8003Fk) this.A03);
        c74786f.A0W(new C9395cT(this), new C74716Y(this.A03.A0l(), A04(152, 14, 119)));
    }

    private void A0F(boolean z2) {
        boolean z3 = false;
        if (this.A03.A15()) {
            C9377cB c9377cB = (C9377cB) this.A03;
            for (int i3 = 0; i3 < c9377cB.A1K(); i3++) {
                if (TextUtils.isEmpty(c9377cB.A1N(i3).A1P().A0E().A08())) {
                    this.A01.ADU(this, AdError.INTERNAL_ERROR);
                    return;
                }
            }
            A0B(this.A04, c9377cB, 0);
            return;
        }
        C74786f c74786f = new C74786f(this.A04);
        c74786f.A0d(new C8216JF(((AbstractC9379cD) this.A03).A1U(), this.A04.A09()));
        if (C8187Im.A26(this.A04) && C744365.A0A(this.A03.A0o())) {
            z3 = true;
        }
        boolean zA19 = this.A03.A19();
        if (z3) {
            C744365 unifiedAssetsLoader = new C744365(c74786f, this.A03.A0o(), this.A03.A0c(), this.A03.A0l(), z3, new C9393cR(this, zA19));
            unifiedAssetsLoader.A0B();
            return;
        }
        C8003Fk c8003Fk = (C8003Fk) this.A03;
        if (TextUtils.isEmpty(c8003Fk.A1P().A0E().A08())) {
            this.A01.ADU(this, AdError.INTERNAL_ERROR);
        } else {
            AbstractC71851s.A02(this.A04, c74786f, c8003Fk);
            c74786f.A0W(new C8016Fx(this, z2, zA19, c8003Fk, this), new C74716Y(c8003Fk.A0l(), A04(152, 14, 119)));
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9383cH
    public final int A0G() {
        if (this.A03 == null) {
            return -1;
        }
        return this.A03.A0S();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9383cH
    public final AbstractC71451E A0H() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9383cH
    public final boolean A0I() {
        if (!this.A0C.get()) {
            return false;
        }
        this.A03.A0q(super.A01);
        String strA03 = C8668Qc.A03(super.A02, this.A0B, this.A07);
        this.A03.A0r(super.A02);
        this.A03.A0v(strA03);
        AdActivityIntent adActivityIntentA04 = C8312Kq.A04(this.A04);
        adActivityIntentA04.putExtra(A04(174, 8, 83), this.A05);
        adActivityIntentA04.putExtra(A04(127, 25, 78), this.A03);
        adActivityIntentA04.putExtra(A04(34, 19, 107), this.A03);
        adActivityIntentA04.putExtra(A04(166, 8, 27), this.A0B);
        if (strA03 != null) {
            adActivityIntentA04.putExtra(A04(InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 15, 89), strA03);
        }
        adActivityIntentA04.putExtra(A04(66, 11, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR), this.A0A);
        adActivityIntentA04.putExtra(A04(101, 11, 74), this.A00);
        if (this.A09 != null) {
            adActivityIntentA04.putExtra(A04(53, 13, 125), this.A09);
        }
        A09(adActivityIntentA04);
        if (!ProcessUtils.isRemoteRenderingProcess()) {
            adActivityIntentA04.setFlags(adActivityIntentA04.getFlags() | DriveFile.MODE_READ_ONLY);
        }
        ActivityUtils.A03(this.A04);
        try {
            if (ProcessUtils.isRemoteRenderingProcess()) {
                if (!C8312Kq.A0J(this.A04, adActivityIntentA04)) {
                    this.A04.A0E().AFT();
                    if (this.A01 != null) {
                        this.A01.ADU(this, AdError.AD_PRESENTATION_ERROR);
                    }
                    return false;
                }
                return true;
            }
            C8312Kq.A0A(this.A04, adActivityIntentA04);
            return true;
        } catch (C8310Ko e3) {
            String[] strArr = A0F;
            if (strArr[1].charAt(25) != strArr[3].charAt(25)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[7] = "zr3";
            strArr2[6] = "zCM";
            Throwable cause = e3.getCause();
            C8310Ko cause2 = e3;
            if (cause != null) {
                cause2 = e3.getCause();
            }
            this.A04.A07().AA0(A04(23, 11, 50), AbstractC75628E.A01, new C75638F(cause2));
            return true;
        }
    }

    public final void A0J(C9237Zs c9237Zs, InterfaceC713817 interfaceC713817, C71871u c71871u, boolean z2, String str, String str2) {
        String strA04;
        this.A0C.set(false);
        this.A04 = c9237Zs;
        this.A01 = interfaceC713817;
        this.A0A = c71871u.A02();
        this.A00 = c71871u.A00();
        this.A09 = str2;
        if (this.A0A != null) {
            String str3 = this.A0A;
            String strA05 = A04(0, 1, 12);
            String[] strArr = A0F;
            if (strArr[7].length() == strArr[6].length()) {
                String[] strArr2 = A0F;
                strArr2[7] = "x5W";
                strArr2[6] = "dMK";
                strA04 = str3.split(strA05)[0];
            }
            throw new RuntimeException();
        }
        strA04 = A04(0, 0, 100);
        this.A07 = strA04;
        this.A03 = AbstractC71451E.A00(c71871u.A03(), this.A04);
        this.A03.A0t(str);
        this.A03.A0p(c71871u.A01().A06());
        if (this.A03.A15()) {
            this.A08 = ((C9377cB) this.A03).A1Q();
        } else {
            this.A08 = ((AbstractC9379cD) this.A03).A1U();
        }
        if (this.A03.A19()) {
            this.A05 = EnumC8277KG.A08;
            if (this.A03.A11()) {
                this.A04.A0E().AGg(EnumC71100e.A08);
            } else {
                this.A04.A0E().AGg(EnumC71100e.A0A);
            }
        } else {
            switch (this.A03.A0R()) {
                case 0:
                    this.A05 = EnumC8277KG.A0H;
                    this.A04.A0E().AGg(EnumC71100e.A0D);
                    break;
                case 1:
                    this.A05 = EnumC8277KG.A0G;
                    this.A04.A0E().AGg(EnumC71100e.A0C);
                    break;
                case 2:
                    this.A05 = EnumC8277KG.A05;
                    this.A04.A0E().AGg(EnumC71100e.A05);
                    break;
                case 3:
                    this.A05 = EnumC8277KG.A0F;
                    this.A04.A0E().AGg(EnumC71100e.A04);
                    break;
                case 4:
                    this.A05 = EnumC8277KG.A0I;
                    this.A04.A0E().AGg(EnumC71100e.A0E);
                    break;
            }
        }
        if (C8187Im.A0s(c9237Zs)) {
            AbstractC71451E abstractC71451E = this.A03;
            String[] strArr3 = A0F;
            if (strArr3[4].charAt(19) != strArr3[0].charAt(19)) {
                String[] strArr4 = A0F;
                strArr4[4] = "c2SjyVfNFMTSQhwflPzyjFy3Fjr2snH4";
                strArr4[0] = "k4vT1WhZbJ1Mlr1eks5fTJscMmdnfo8D";
                if (abstractC71451E.A15()) {
                    C9377cB c9377cB = (C9377cB) this.A03;
                    for (int iA1K = c9377cB.A1K() - 1; iA1K >= 0; iA1K--) {
                        AbstractC9379cD abstractC9379cDA1N = c9377cB.A1N(iA1K);
                        if (AbstractC71170l.A06(this.A04, AbstractC71170l.A01(c9237Zs, abstractC9379cDA1N.A0o(), abstractC9379cDA1N.A1U()), c9237Zs.A09())) {
                            this.A04.A0E().A4g();
                            c9377cB.A1S(iA1K);
                            return;
                        }
                    }
                    if (c9377cB.A1K() == 0) {
                        this.A01.ADU(this, AdError.NO_FILL);
                        return;
                    }
                } else if (AbstractC71170l.A06(this.A04, AbstractC71170l.A01(c9237Zs, c71871u.A03(), ((AbstractC9379cD) this.A03).A1U()), c9237Zs.A09())) {
                    this.A04.A0E().A4g();
                    this.A01.ADU(this, AdError.NO_FILL);
                    return;
                }
            }
            throw new RuntimeException();
        }
        this.A02 = new C713918(this.A0B, this, interfaceC713817);
        A06();
        A0C(z2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final String A6r() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final boolean AH5() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final void onDestroy() {
        A07();
    }
}
