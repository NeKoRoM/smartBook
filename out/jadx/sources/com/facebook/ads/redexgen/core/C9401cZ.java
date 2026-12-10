package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.util.Log;
import android.view.WindowManager;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.drive.DriveFile;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cZ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9401cZ implements InterfaceC71200p, InterfaceC71731g {
    public static byte[] A0B;
    public static String[] A0C = {"Tri2", "1D6RXHNY", "CY2J", "FG3HLf7FRck3Q4", "aTw9XxKg19aD2PWH35UjlgQd", "aN0Sboz7ddtAAnQUWG6qQ4oJRDDzSUBt", "pWs", "z"};
    public long A00;
    public RewardData A01;
    public InterfaceC713110 A02;
    public C713211 A03;
    public C71741h A04;
    public C9237Zs A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public final String A0A = UUID.randomUUID().toString();

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A0B = new byte[]{-37, -7, 6, -65, Ascii.f52482FF, -72, Ascii.f52493VT, Ascii.f52482FF, -7, 10, Ascii.f52482FF, -72, -39, Ascii.f52480CR, -4, 1, -3, 6, -5, -3, -26, -3, Ascii.f52482FF, Ascii.f52489SI, 7, 10, 3, -39, -5, Ascii.f52482FF, 1, Ascii.f52490SO, 1, Ascii.f52482FF, 17, -58, -72, -27, -7, 3, -3, -72, Ascii.f52493VT, Ascii.f52480CR, 10, -3, -72, Ascii.f52482FF, 0, -7, Ascii.f52482FF, -72, 1, Ascii.f52482FF, -65, Ascii.f52493VT, -72, 1, 6, -72, 17, 7, Ascii.f52480CR, 10, -72, -39, 6, -4, 10, 7, 1, -4, -27, -7, 6, 1, -2, -3, Ascii.f52493VT, Ascii.f52482FF, -58, Ascii.DLE, 5, 4, -72, -2, 1, 4, -3, -58, -16, -20, -21, Ascii.f52492US, Ascii.f52490SO, 19, Ascii.f52489SI, Ascii.CAN, Ascii.f52480CR, Ascii.f52489SI, -8, Ascii.f52489SI, Ascii.f52488RS, 33, Ascii.f52481EM, Ascii.f52483FS, Ascii.NAK, -55, -48, -35, -50, -48, -46, -29, -40, -27, -40, -29, -24, -1, -9, -10, -5, -13, 6, -5, 1, 0, -42, -13, 6, -13, Ascii.DLE, Ascii.f52482FF, 1, 3, 5, Ascii.f52480CR, 5, Ascii.f52490SO, Ascii.DC4, -23, 4, -55, -53, -66, -67, -66, -65, -62, -57, -66, -67, -88, -53, -62, -66, -57, -51, -70, -51, -62, -56, -57, -92, -66, -46, -7, -20, -8, -4, -20, -6, -5, -37, -16, -12, -20, -6, -13, -18, -10, -6, -22, -50, -23, 34, Ascii.NAK, 17, 35, 0, 37, Ascii.f52483FS, 17, Ascii.f52482FF, -2, 3, -7, 4, Ascii.f52482FF};
    }

    static {
        A05();
    }

    private int A00() {
        WindowManager windowManager = (WindowManager) this.A05.getSystemService(A03(194, 6, 65));
        int rotation = windowManager.getDefaultDisplay().getRotation();
        EnumC8518OC enumC8518OCA02 = A02();
        if (enumC8518OCA02 == EnumC8518OC.A05) {
            String[] strArr = A0C;
            String str = strArr[4];
            String str2 = strArr[7];
            int rotation2 = str.length();
            if (rotation2 != str2.length()) {
                String[] strArr2 = A0C;
                strArr2[6] = "b7o";
                strArr2[3] = "Q7inAkPu5HYVeU";
                return -1;
            }
        } else if (enumC8518OCA02 == EnumC8518OC.A03) {
            switch (rotation) {
                case 2:
                case 3:
                    int rotation3 = A0C[1].length();
                    if (rotation3 != 29) {
                        String[] strArr3 = A0C;
                        strArr3[6] = "bcp";
                        strArr3[3] = "BEZRNTMscmchpM";
                        return 8;
                    }
                    break;
                default:
                    return 0;
            }
        } else {
            switch (rotation) {
                case 2:
                    return 9;
                default:
                    String[] strArr4 = A0C;
                    String str3 = strArr4[4];
                    String str4 = strArr4[7];
                    int rotation4 = str3.length();
                    if (rotation4 == str4.length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr5 = A0C;
                    strArr5[0] = "VdY7";
                    strArr5[2] = "KFhl";
                    return 1;
            }
        }
        throw new RuntimeException();
    }

    private final EnumC8277KG A01() {
        return this.A04.A0E();
    }

    private EnumC8518OC A02() {
        return this.A04.A0F();
    }

    private void A04() {
        this.A09 = true;
    }

    private void A06(Intent intent) {
        this.A04.A0I(intent, this.A01, C8668Qc.A03(this.A01, this.A0A, this.A06));
    }

    private final void A07(C9237Zs c9237Zs, InterfaceC713110 interfaceC713110, C71871u c71871u, EnumSet<CacheFlag> cacheFlags, String str) {
        C71741h c71741h = new C71741h(c9237Zs, c71871u, this, str);
        AbstractC71451E abstractC71451EA0D = c71741h.A0D();
        if (C8187Im.A0s(c9237Zs) && (abstractC71451EA0D instanceof AbstractC9379cD) && AbstractC71170l.A06(this.A05, AbstractC71170l.A01(c9237Zs, c71871u.A03(), ((AbstractC9379cD) abstractC71451EA0D).A1U()), c9237Zs.A09())) {
            this.A05.A0E().A4g();
            this.A02.ACG(this, AdError.NO_FILL);
        } else {
            this.A04 = c71741h;
            A08(c71741h.A0E());
            c71741h.A0J(c9237Zs, cacheFlags);
        }
    }

    private void A08(EnumC8277KG enumC8277KG) {
        if (enumC8277KG.equals(EnumC8277KG.A04)) {
            this.A05.A0E().AGg(EnumC71100e.A05);
            return;
        }
        if (enumC8277KG.equals(EnumC8277KG.A0A)) {
            this.A05.A0E().AGg(EnumC71100e.A04);
            return;
        }
        if (enumC8277KG.equals(EnumC8277KG.A0B)) {
            this.A05.A0E().AGg(EnumC71100e.A0B);
            return;
        }
        if (enumC8277KG.equals(EnumC8277KG.A0D)) {
            this.A05.A0E().AGg(EnumC71100e.A0D);
            return;
        }
        if (enumC8277KG.equals(EnumC8277KG.A0C)) {
            this.A05.A0E().AGg(EnumC71100e.A0C);
            return;
        }
        if (!enumC8277KG.equals(EnumC8277KG.A06)) {
            return;
        }
        if (this.A04.A0K()) {
            this.A05.A0E().AGg(EnumC71100e.A08);
            return;
        }
        if ((A09() instanceof AbstractC9379cD) && this.A04.A0L((AbstractC9379cD) A09())) {
            InterfaceC70980S interfaceC70980SA0E = this.A05.A0E();
            if (A0C[1].length() == 29) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[6] = "5zP";
            strArr[3] = "kcwn0HZtMTZNOx";
            interfaceC70980SA0E.AGg(EnumC71100e.A0A);
            return;
        }
        this.A05.A0E().AGg(EnumC71100e.A09);
    }

    public final AbstractC71451E A09() {
        return this.A04.A0D();
    }

    public final void A0A(C9237Zs c9237Zs, InterfaceC713110 interfaceC713110, C71871u c71871u, EnumSet<CacheFlag> enumSet, String str, String str2, RewardData rewardData) {
        this.A05 = c9237Zs;
        this.A02 = interfaceC713110;
        this.A08 = c71871u.A02();
        this.A06 = this.A08 != null ? this.A08.split(A03(107, 1, 22))[0] : A03(0, 0, 85);
        this.A00 = c71871u.A00();
        this.A07 = str2;
        this.A01 = rewardData;
        A07(c9237Zs, interfaceC713110, c71871u, enumSet, str);
    }

    public final boolean A0B() {
        if (!this.A09) {
            if (this.A02 != null) {
                this.A02.ACG(this, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            }
            return false;
        }
        AdActivityIntent adActivityIntentA04 = C8312Kq.A04(this.A05);
        adActivityIntentA04.putExtra(A03(143, 24, 5), A00());
        adActivityIntentA04.putExtra(A03(178, 8, 49), this.A0A);
        adActivityIntentA04.putExtra(A03(132, 11, 76), this.A08);
        adActivityIntentA04.putExtra(A03(167, 11, 51), this.A00);
        EnumC8277KG enumC8277KGA01 = A01();
        A08(enumC8277KGA01);
        adActivityIntentA04.putExtra(A03(186, 8, 88), enumC8277KGA01);
        if (this.A07 != null) {
            adActivityIntentA04.putExtra(A03(119, 13, 62), this.A07);
        }
        A06(adActivityIntentA04);
        if (!ProcessUtils.isRemoteRenderingProcess()) {
            String[] strArr = A0C;
            if (strArr[4].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[0] = "Sc68";
            strArr2[2] = "wieN";
            adActivityIntentA04.addFlags(DriveFile.MODE_READ_ONLY);
        }
        try {
            ActivityUtils.A03(this.A05);
            if (ProcessUtils.isRemoteRenderingProcess()) {
                if (!C8312Kq.A0J(this.A05, adActivityIntentA04)) {
                    this.A05.A0E().AFT();
                    if (this.A02 != null) {
                        this.A02.ACG(this, AdError.AD_PRESENTATION_ERROR);
                    }
                    return false;
                }
                return true;
            }
            C8312Kq.A0A(this.A05, adActivityIntentA04);
            return true;
        } catch (C8310Ko e3) {
            Throwable cause = e3.getCause();
            C8310Ko cause2 = e3;
            if (cause != null) {
                cause2 = e3.getCause();
            }
            this.A05.A07().AA0(A03(108, 11, 27), AbstractC75628E.A0D, new C75638F(cause2));
            Log.e(A03(90, 17, 86), A03(0, 90, 68), cause2);
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final String A6r() {
        return this.A04.A0G();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final AdPlacementType A82() {
        return AdPlacementType.INTERSTITIAL;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71731g
    public final void AB4(AdError adError) {
        if (this.A02 != null) {
            this.A02.ACG(this, adError);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71731g
    public final void AB5() {
        A04();
        this.A02.ACF(this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71731g
    public final void AEv() {
        this.A03 = new C713211(this.A05, this.A0A, this, this.A02);
        this.A03.A02();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final boolean AH5() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71731g
    public final void AHE() {
        if (this.A03 != null) {
            C713211 c713211 = this.A03;
            String[] strArr = A0C;
            if (strArr[0].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[0] = "DiF0";
            strArr2[2] = "lQT3";
            c713211.A03();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final void onDestroy() {
        if (this.A04 != null) {
            this.A04.A0H();
        }
    }
}
