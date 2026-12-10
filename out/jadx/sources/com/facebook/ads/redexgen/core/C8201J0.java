package com.facebook.ads.redexgen.core;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.ads.internal.api.AudienceNetworkExportedActivityApi;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.J0 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8201J0 implements AudienceNetworkExportedActivityApi {
    public static byte[] A01;
    public static String[] A02 = {"mk4JADweKGMdEipgs7lqzWCmp9MhwBVd", "7Ny", "iKbrrxCAW5LmmXQLv4pN0A2xOojW5LEh", "hTGooAwgeIivj8mmjwzyxJz5o5QVTAJv", "t2q", "TYEvFDV2ICGQhAA5rVoFfbgoEst1cigG", "6Z5Mtc9AK5a0redP3ZVrPDgigSlCVve8", "dEPXAz2Hd7rZMNq86xusU7gw49uZCQrL"};
    public final Activity A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-17, -12, -6, 5, -8, -4, 5, -25, -10, -10, 5, -11, -8, -17, -21, -12, -6, -25, -6, -17, -11, -12, 5, -15, -21, -1, -44, -43, -45, -32, -62, -59, -32, -54, -59, -32, -52, -58, -38};
    }

    static {
        A01();
    }

    public C8201J0(Activity activity) {
        this.A00 = activity;
    }

    private void A02(int i3) {
        this.A00.setResult(i3);
        this.A00.finish();
    }

    private boolean A03(C8200Iz c8200Iz) {
        String callingPackage = this.A00.getCallingPackage();
        if (callingPackage != null) {
            String callingPackage2 = c8200Iz.A03;
            if (callingPackage.equals(callingPackage2)) {
                if (A02[6].charAt(24) != 'N') {
                    String[] strArr = A02;
                    strArr[3] = "K8elIBMg7jYz2h1Vp3N7ST3gxgb7rcrL";
                    strArr[2] = "atbN7xR2A34bPDsarDq1XfYhUcdmo37f";
                    return true;
                }
                String[] strArr2 = A02;
                strArr2[3] = "WL8DJ1n8qMW41xfoDndW3QEL4VTWFS4X";
                strArr2[2] = "L472DFJOuggr64sYy3SVVGT8Lyt3cNtD";
                return true;
            }
        }
        A02(12);
        if (c8200Iz.A00 instanceof C9341bb) {
            ((C9341bb) c8200Iz.A00).A0F().A0E().AFC();
        }
        if (c8200Iz.A00 instanceof C9338bY) {
            InterfaceC70980S interfaceC70980SA0E = ((C9338bY) c8200Iz.A00).A0H().A0E();
            if (A02[6].charAt(24) == 'N') {
                throw new RuntimeException();
            }
            String[] strArr3 = A02;
            strArr3[3] = "KnmB7vQIkrX7k7dgjGlnkXpo8slRCHvd";
            strArr3[2] = "L31mVvLUBUTWDHfS0xNAbfc4Adshav9b";
            interfaceC70980SA0E.AFC();
            return false;
        }
        return false;
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkExportedActivityApi
    public final void onCreate(Bundle bundle) {
        C9237Zs c9237ZsA05 = C74135b.A05(this.A00, UUID.randomUUID().toString());
        if (this.A00.isTaskRoot()) {
            c9237ZsA05.A0E().AF5();
            A02(10);
            return;
        }
        String stringExtra = this.A00.getIntent().getStringExtra(A00(26, 13, 64));
        if (stringExtra == null) {
            c9237ZsA05.A0E().AF8();
            A02(11);
            return;
        }
        C9037Wb c9037WbA00 = C9037Wb.A00();
        String[] strArr = A02;
        String adId = strArr[3];
        if (adId.charAt(2) == strArr[2].charAt(2)) {
            throw new RuntimeException();
        }
        A02[6] = "lksFSMsleDiju0zPRojKCtBItYjbAveN";
        C8200Iz c8200IzA04 = c9037WbA00.A04(stringExtra);
        InterfaceC719522 interfaceC719522 = c8200IzA04 != null ? c8200IzA04.A00 : null;
        if (c8200IzA04 != null && (interfaceC719522 instanceof C9338bY)) {
            boolean zA03 = A03(c8200IzA04);
            String[] strArr2 = A02;
            String adId2 = strArr2[3];
            if (adId2.charAt(2) == strArr2[2].charAt(2)) {
                throw new RuntimeException();
            }
            A02[6] = "e1bxVkSqO5M4Y9q0gpYlqAB3DYjxjVYF";
            if (!zA03) {
                return;
            }
            C9338bY c9338bY = (C9338bY) interfaceC719522;
            c9338bY.A0G().A01().A0I(this.A00);
            c9338bY.A0M(this.A00.getIntent().getIntExtra(A00(0, 26, 101), -1), 0L);
        } else if (c8200IzA04 != null && (interfaceC719522 instanceof C9341bb)) {
            if (!A03(c8200IzA04)) {
                return;
            }
            C9341bb c9341bb = (C9341bb) interfaceC719522;
            c9341bb.A0E().A05().A0I(this.A00);
            c9341bb.A0J();
        } else {
            c9237ZsA05.A0E().AFY();
            A02(13);
            return;
        }
        this.A00.setResult(-1);
        this.A00.finish();
    }
}
