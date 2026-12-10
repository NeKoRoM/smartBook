package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.V4 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8943V4 implements InterfaceC8460NG {
    public static byte[] A01;
    public static String[] A02 = {"8F1ylXiPLmOJlxHuSB0OfTD8ERnub0Jc", "S6BOYeNFrgFu99vNdASrFyo", "dJPilyeR7SZ6Rr21hdX", "myhsKKLHgmC4nogMMn1nxIO", "jSXY2xjzyKT8sDO", "m4o2VQ2UIP9pfbMg6FrqdCCZlyPN5tpn", "ArrKoNW9WxnAbKv8I1vfh8MoVmXkp7wv", "MU6Xe0UyfSgNRnTq3TqZG"};
    public final /* synthetic */ AbstractC8458NE A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{1, Ascii.f52480CR, Ascii.f52489SI, 76, 4, 3, 1, 7, 0, Ascii.f52480CR, Ascii.f52480CR, 9, 76, 3, 6, 17, 76, 3, 6, Ascii.DLE, 7, Ascii.DC2, Ascii.f52480CR, Ascii.DLE, Ascii.SYN, Ascii.f52493VT, Ascii.f52482FF, 5, 76, 36, 43, 44, 43, 49, 42, 61, 35, 38, 61, 48, 39, 50, 45, 48, 54, 43, 44, 37, 61, 36, 46, 45, 53};
    }

    static {
        A01();
    }

    public C8943V4(AbstractC8458NE abstractC8458NE) {
        this.A00 = abstractC8458NE;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8460NG
    public final void A4h() {
        if (this.A00.A07 != null) {
            this.A00.A07.A4P(A00(0, 53, BuildConfig.API_LEVEL));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8460NG
    public final void A4i() {
        this.A00.A0M();
        if (this.A00.A08 != null) {
            this.A00.A08.ADN(true);
        }
        this.A00.A0B();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8460NG
    public final void A8n() {
        if (this.A00.A03 == null) {
            A4i();
            if (A02[0].charAt(15) == 'S') {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[1] = "E4Sw3glaT0j7tztglKcmJ4X";
            strArr[3] = "i6sG1P4DTWmVPFfNkRQLKmp";
            return;
        }
        AbstractC8458NE.A01(this.A00);
        if (this.A00.A03.A02() == null) {
            this.A00.A0C();
        } else {
            AbstractC8458NE abstractC8458NE = this.A00;
            AbstractC8458NE abstractC8458NE2 = this.A00;
            if (A02[7].length() != 21) {
                String[] strArr2 = A02;
                strArr2[1] = "INFlSY3hMh2PzUDbq0dGz0F";
                strArr2[3] = "HzdMOFaNJmeC7SCfZ9pfkiD";
                abstractC8458NE.A0E(abstractC8458NE2.A03.A02());
            } else {
                A02[0] = "z9yYgUlQPv8m5YvZTPOnZi9Yl33249VB";
                abstractC8458NE.A0E(abstractC8458NE2.A03.A02());
            }
        }
        if (Build.VERSION.SDK_INT >= 16 && C8187Im.A2N(this.A00.A05)) {
            this.A00.performAccessibilityAction(128, null);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8460NG
    public final void A9m() {
        if (!TextUtils.isEmpty(this.A00.A04.A0I())) {
            C8322L2.A0M(new C8322L2(), this.A00.A05, AbstractC8325L5.A00(this.A00.A04.A0I()), this.A00.A09);
        }
        this.A00.A02.A04();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8460NG
    public final void A9n() {
        this.A00.A0M();
        if (this.A00.A08 != null) {
            this.A00.A08.ADN(true);
        }
        if (!TextUtils.isEmpty(this.A00.A04.A0C())) {
            C8322L2.A0M(new C8322L2(), this.A00.A05, AbstractC8325L5.A00(this.A00.A04.A0C()), this.A00.A09);
        }
        this.A00.A02.A06();
        this.A00.A0B();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8460NG
    public final void ACj(EnumC72232U enumC72232U) {
        C72252W c72252wA0B;
        AbstractC8458NE.A00(this.A00);
        this.A00.A01 = enumC72232U;
        if (this.A00.A01 == EnumC72232U.A04) {
            c72252wA0B = this.A00.A04.A0A();
        } else {
            AbstractC8458NE abstractC8458NE = this.A00;
            if (A02[0].charAt(15) != 'S') {
                String[] strArr = A02;
                strArr[6] = "aVWWA7RlXQ4WxwD1lKH3adLgfY6YTeho";
                strArr[5] = "uW2I9G42iXHj1OU85KkNtz4HKFKkrOfh";
                c72252wA0B = abstractC8458NE.A04.A0B();
            } else {
                c72252wA0B = abstractC8458NE.A04.A0B();
            }
        }
        AbstractC8458NE abstractC8458NE2 = this.A00;
        String[] strArr2 = A02;
        if (strArr2[6].charAt(11) == strArr2[5].charAt(11)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A02;
        strArr3[1] = "uGU0gkKbqe2rkd9hIKZj6BU";
        strArr3[3] = "Cw3GzUJKwEhWx9AKZcDfceI";
        abstractC8458NE2.A0E(c72252wA0B);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8460NG
    public final void ACt(C72252W c72252w) {
        AbstractC8458NE.A00(this.A00);
        this.A00.A02.A07(c72252w.A01());
        if (c72252w.A05().isEmpty()) {
            this.A00.A0D(c72252w);
            return;
        }
        AbstractC8458NE abstractC8458NE = this.A00;
        String[] strArr = A02;
        if (strArr[2].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[6] = "wullz3k0Ma2cYDBinBI95xBWIfHYuzlI";
        strArr2[5] = "wkJ6jlNGXVBBqnzofRVuEUhlZdNAnE5y";
        abstractC8458NE.A0E(c72252w);
    }
}
