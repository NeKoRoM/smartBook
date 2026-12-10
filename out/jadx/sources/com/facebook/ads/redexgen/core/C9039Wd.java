package com.facebook.ads.redexgen.core;

import android.view.View;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wd */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9039Wd implements InterfaceC8220JJ {
    public static byte[] A04;
    public static String[] A05 = {"HMqNF3eSIzlMBYXVNU3nP1NvWYo5", "x1o785RKTr7Jq0RcU0BPUyycJ3fBjUeE", "GBfmO3K", "Po", "VaaklUluHJvo1XkXnH3kavV5L6d7gpHG", "rG9SvJ3uZ6", "s9MPDvRc6n", "AU4sbnw7bsTTRuLyXll9UaPcK28fS"};
    public static final String A06;
    public ViewOnAttachStateChangeListenerC9040We A00;
    public C9467do<C8194It, C8199Iy> A01;
    public final C9236Zr A02;
    public final C8193Is A03 = C8193Is.A01();

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A05[1].length() == 18) {
                throw new RuntimeException();
            }
            A05[1] = "YaUcq3PJYQGMSsmKTTLasxzUL6lFeW7O";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 121);
            i6++;
        }
    }

    public static void A02() {
        A04 = new byte[]{79, 115, 126, 59, 118, 126, Ascii.DEL, 114, 122, 59, 120, 105, 126, 122, 111, 114, 109, 126, 59, 109, 114, 126, 108, 59, 114, 104, 59, 117, 110, 119, 119, 53, 121, 66, 94, 73, 75, 69, 95, 88, 73, 94, 69, 66, 75, Ascii.f52482FF, 77, Ascii.f52482FF, 66, 89, 64, 64, Ascii.f52482FF, 79, 94, 73, 77, 88, 69, 90, 73, Ascii.f52482FF, 90, 69, 73, 91, Ascii.f52480CR, 83, 108, 96, 114, 117, 106, 108, 107, 113, 65, 100, 113, 100, 37, 108, 118, 37, 107, 112, 105, 105, 36, Ascii.f52481EM, Ascii.f52489SI, 9, 5, 4, Ascii.f52490SO, 53, 9, 2, Ascii.f52493VT, 4, 4, Ascii.f52489SI, 6};
    }

    static {
        A02();
        A06 = C9039Wd.class.getSimpleName();
    }

    public C9039Wd(C9236Zr c9236Zr) {
        this.A02 = c9236Zr;
    }

    private void A01() {
        this.A02.A07().AA0(A00(89, 14, 19), 3600, new C75638F(A00(67, 22, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES)));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8220JJ
    public final void ABh() {
        if (this.A01 != null) {
            this.A01.A04.A00();
        } else {
            A01();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8220JJ
    public final void AE9() {
        if (this.A01 != null) {
            this.A01.A04.A03();
        } else {
            A01();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8220JJ
    public final void AHC(View view) {
        if (this.A01 == null) {
            this.A02.A07().AA0(A00(89, 14, 19), 3600, new C75638F(A00(32, 35, 85)));
            return;
        }
        this.A03.A08(view);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8220JJ
    public final void AHO(View view, String str, boolean z2) {
        AHP(view, str, z2, false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8220JJ
    public final void AHP(View view, String str, boolean z2, boolean z3) {
        AHQ(view, str, z2, z3, false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8220JJ
    public final void AHQ(View view, String str, boolean z2, boolean z3, boolean z4) {
        if (view != null) {
            this.A00 = new ViewOnAttachStateChangeListenerC9040We(view);
            this.A03.A0A(this.A00, view);
            if (z3) {
                this.A00.A03();
            }
            this.A01 = C9467do.A00(new C8194It(this.A02, view, str, z2, z4), new C8199Iy(), A06).A05(new C9041Wf(new C9038Wc())).A06();
            this.A03.A09(view, this.A01);
            return;
        }
        this.A02.A07().AA0(A00(89, 14, 19), 3600, new C75638F(A00(0, 32, 98)));
    }
}
