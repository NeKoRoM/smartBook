package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.android.gms.drive.MetadataChangeSet;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bl */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9351bl implements InterfaceC719320 {
    public static byte[] A05;
    public static String[] A06 = {"LqS4Vpkhy9E", "ge1EwIuJY0TovlYE8lSK4ibgoBpAWn9a", "g9aMV", "tM0yo6k6wg7fwB8A5Xyw1gAw", "QSFbFVun0ml7C8TY77Vqi1TYUccnWCEL", "t0vPMbYvCUeZJjWwsMbVoEbKc6G6LcPD", "iAyfyMUWIOpY9gjOpihEXzDIF", "NOfvqhzewpei8jQqPEPmMqHVwiKNDwof"};
    public AdError A00;
    public EnumC71921z A01 = EnumC71921z.A02;
    public EnumC71921z A02 = EnumC71921z.A02;
    public final AbstractC9348bi A03;
    public final C9237Zs A04;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {125, 41, 50, 125, Ascii.f52482FF, 2, 123, 77, 87, 2, 65, 67, 76, 2, 65, 74, 67, 76, 69, 71, 2, 107, 76, 86, 71, 69, 80, 67, 86, 75, 77, 76, 2, 103, 80, 80, 77, 80, 2, 79, 77, 70, 71, 2, 64, 91, 2, 81, 71, 86, 86, 75, 76, 69, 2, 99, 70, 113, 71, 86, 86, 75, 76, 69, 81, Ascii.f52482FF, 81, 71, 86, 107, 76, 86, 71, 69, 80, 67, 86, 75, 77, 76, 103, 80, 80, 77, 80, 111, 77, 70, 71, 10, Ascii.f52493VT, 37, 33, 34, Ascii.SYN, 7, 10, 6, Ascii.f52480CR, 0, 6, 45, 6, Ascii.ETB, Ascii.DC4, Ascii.f52482FF, 17, 8, 65, 117, 104, 106, 39, 90, Ascii.DEL, 98, 99, 106, 45, 100, 99, 121, 104, Ascii.DEL, 99, 108, 97, 45, 121, Ascii.DEL, 108, 99, 126, 100, 121, 100, 98, 99, 35, 125, 108, 117, 106, 105, 103, 98, 46, 47, 121, 98, 101, 125, 34, 35, 120, 100, 109, 120, 44, 101, Ascii.DEL, 44, 109, 96, 126, 105, 109, 104, 117, 44, 64, 67, 77, 72, 69, 66, 75, 32, 44, 64, 67, 77, 72, 73, 72, 44, 99, 126, 44, 95, 68, 67, 91, 69, 66, 75, 123, 103, 110, 123, 47, 102, 124, 47, 110, 99, 125, 106, 110, 107, 118, 47, 92, 71, 64, 88, 70, 65, 72, 121, 101, 108, 121, 45, 100, 126, 45, 99, 98, 121, 45, 65, 66, 76, 73, 72, 73};
        String[] strArr = A06;
        if (strArr[1].charAt(28) == strArr[5].charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[1] = "uHXyGv91YS5AZybwuzmh7pK9ZkTxCxly";
        strArr2[5] = "aSclBZwoH94XlBt4xX3FAXD0bzJVnGEs";
        A05 = bArr;
    }

    static {
        A01();
    }

    public C9351bl(C9237Zs c9237Zs, AbstractC9348bi abstractC9348bi) {
        this.A04 = c9237Zs;
        this.A03 = abstractC9348bi;
    }

    private void A02(EnumC71921z enumC71921z, EnumC71921z enumC71921z2) {
        String strA00 = A00(113, 26, 44);
        StringBuilder sb = new StringBuilder();
        String errorTitle = A00(108, 5, 38);
        StringBuilder sbAppend = sb.append(errorTitle).append(enumC71921z);
        String errorTitle2 = A00(0, 4, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
        String string = sbAppend.append(errorTitle2).append(enumC71921z2).toString();
        InterfaceC75618D interfaceC75618DA07 = this.A04.A07();
        int i3 = AbstractC75628E.A0e;
        C75638F c75638f = new C75638F(strA00, string);
        String errorTitle3 = A00(139, 3, 61);
        interfaceC75618DA07.AA0(errorTitle3, i3, c75638f);
        String errorTitle4 = strA00 + ' ' + string;
        this.A04.A0E().AHl(errorTitle4);
    }

    private void A03(String str, String str2, boolean z2) {
        AdSettings.IntegrationErrorMode integrationErrorModeA00 = AbstractC71891w.A00(this.A04);
        String str3 = String.format(Locale.US, AdErrorType.INCORRECT_API_CALL_ERROR.getDefaultErrorMessage(), str, str2);
        String strA00 = A00(139, 3, 61);
        String strA01 = A00(91, 17, 66);
        if (!z2) {
            Log.e(strA01, str3);
            this.A04.A07().AA0(strA00, AbstractC75628E.A0c, new C75638F(str3));
            this.A04.A0E().AHk(str3);
            return;
        }
        switch (C71911y.A00[integrationErrorModeA00.ordinal()]) {
            case 1:
                String errorMessage = str3 + A00(4, 87, 3);
                throw new C719421(errorMessage);
            case 2:
                this.A03.A08();
                this.A03.A0B(10, AdErrorType.INCORRECT_STATE_ERROR, str3);
                this.A04.A0E().AHk(str3);
                Log.e(strA01, str3);
                this.A04.A07().AA0(strA00, AbstractC75628E.A0c, new C75638F(str3));
                break;
        }
        Log.e(strA01, str3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC719320
    public final boolean A5z() {
        boolean z2 = (this.A01 == EnumC71921z.A02 || this.A01 == EnumC71921z.A04) && this.A02 != EnumC71921z.A07;
        if (z2) {
            this.A01 = EnumC71921z.A06;
        } else {
            A03(A00(142, 6, 39), A00(154, 42, 45), false);
        }
        return !z2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC719320
    public final boolean A60() {
        if (this.A01 == EnumC71921z.A04 && this.A00 != null && this.A00.getErrorCode() == 2008) {
            this.A04.A0E().AFM();
            this.A03.A0B(10, AdErrorType.AD_PRESENTATION_ERROR, null);
            return true;
        }
        EnumC71921z enumC71921z = this.A01;
        EnumC71921z enumC71921z2 = EnumC71921z.A05;
        String[] strArr = A06;
        if (strArr[6].length() == strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[4] = "mF60z106z8KVykzxhCmjg96dV72kpnud";
        strArr2[7] = "JHGcNRxcSq72OhujKZnAiyvPQwA3qgql";
        boolean z2 = enumC71921z == enumC71921z2 && (this.A02 != EnumC71921z.A07 || C8187Im.A0g(this.A04));
        if (z2) {
            this.A01 = EnumC71921z.A02;
            this.A02 = EnumC71921z.A07;
        } else {
            EnumC71921z enumC71921z3 = this.A01;
            EnumC71921z enumC71921z4 = EnumC71921z.A05;
            String strA00 = A00(148, 6, 43);
            if (enumC71921z3 != enumC71921z4) {
                A03(strA00, A00(219, 18, 44), true);
            } else {
                A03(strA00, A00(196, 23, 46), false);
            }
        }
        return !z2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC719320
    public final EnumC71921z A6J() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC719320
    public final EnumC71921z A6K() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC719320
    public final void AGM(EnumC71921z enumC71921z) {
        this.A01 = enumC71921z;
        this.A02 = enumC71921z;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC719320
    public final void AGQ(AdError adError) {
        this.A01 = EnumC71921z.A04;
        this.A02 = EnumC71921z.A04;
        this.A00 = adError;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC719320
    public final void AGV() {
        if (this.A01 != EnumC71921z.A06) {
            A02(this.A01, EnumC71921z.A05);
        }
        EnumC71921z enumC71921z = EnumC71921z.A05;
        String[] strArr = A06;
        if (strArr[4].charAt(13) == strArr[7].charAt(13)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[6] = "0CQ8O9HdNp0eBnIGd0pIqA2Cb";
        strArr2[2] = "A9QPt";
        this.A01 = enumC71921z;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC719320
    public final void AGf() {
        if (this.A02 != EnumC71921z.A07) {
            A02(this.A01, EnumC71921z.A08);
        }
        this.A02 = EnumC71921z.A08;
    }
}
