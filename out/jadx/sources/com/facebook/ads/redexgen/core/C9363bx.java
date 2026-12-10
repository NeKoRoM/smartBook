package com.facebook.ads.redexgen.core;

import android.view.View;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bx */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9363bx implements InterfaceC71280x {
    public static byte[] A02;
    public static String[] A03 = {"ebJtInVgM8lwtLsL8CqjQvfHZTFWXyTj", "MRT4Iz3aNiJEaKRUIrDApfghDq01n6sB", "qhIcWii6jOsLbVLe4G", "jd0Ec4CahT7YYBjB568owPC0gY4s3zOU", "RPiMcfQYBdHC0SSG6XvNc0NsjlYurq5U", "E74vSWGMqEH8Jt4WlgBEkdQ8nTEO7fKB", "DEVdv4rr1ByH9p4ezSF9ryFdFyWOGnGy", "23RYwIDt1nJrIBpc57"};
    public final /* synthetic */ C8002Fj A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{94, 88, Ascii.f52490SO, Ascii.f52490SO, 8, 10, Ascii.f52480CR, 8, 32, 3, Ascii.f52482FF, Ascii.f52482FF, 7, Ascii.DLE, 66, Ascii.f52493VT, Ascii.f52489SI, Ascii.DC2, Ascii.DLE, 7, 17, 17, Ascii.f52493VT, Ascii.f52480CR, Ascii.f52482FF, 66, 4, Ascii.f52493VT, Ascii.DLE, 7, 6, Ascii.f52483FS, Ascii.f52484GS, 49, Ascii.DC2, Ascii.f52484GS, Ascii.f52484GS, Ascii.SYN, 1, Utf8.REPLACEMENT_BYTE, Ascii.f52483FS, Ascii.DC4, Ascii.DC4, Ascii.SUB, Ascii.f52484GS, Ascii.DC4, 58, Ascii.f52488RS, 3, 1, Ascii.SYN, 0, 0, Ascii.SUB, Ascii.f52483FS, Ascii.f52484GS};
    }

    static {
        A01();
    }

    public C9363bx(C8002Fj c8002Fj, Runnable runnable) {
        this.A00 = c8002Fj;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71280x
    public final void ABN(InterfaceC9407cf interfaceC9407cf) {
        this.A00.A02.A0E().A4G();
        this.A00.A07.A0C();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71280x
    public final void ABO(InterfaceC9407cf interfaceC9407cf, View view) {
        this.A00.A02.A0E().A4F(interfaceC9407cf == ((AbstractC9360bu) this.A00).A00);
        if (interfaceC9407cf != ((AbstractC9360bu) this.A00).A00) {
            return;
        }
        this.A00.A0G().removeCallbacks(this.A01);
        InterfaceC71200p interfaceC71200p = ((AbstractC9360bu) this.A00).A01;
        C8002Fj c8002Fj = this.A00;
        String[] strArr = A03;
        if (strArr[6].charAt(14) != strArr[5].charAt(14)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A03;
        strArr2[0] = "gfJNIdbF2FrCa8qL8kuytpSS0QUlrsrj";
        strArr2[1] = "KzSpIsxhAVssntgB7OlLodebxm4ynnXJ";
        ((AbstractC9360bu) c8002Fj).A01 = interfaceC9407cf;
        this.A00.A01 = view;
        if (!this.A00.A0C) {
            this.A00.A07.A0F(interfaceC9407cf);
        } else {
            this.A00.A07.A0E(view);
            this.A00.A0P(interfaceC71200p);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71280x
    public final void ABP(InterfaceC9407cf interfaceC9407cf) {
        AbstractC8255Ju.A05(A00(31, 25, 61), A00(8, 23, 44), A00(0, 8, 37));
        this.A00.A02.A0E().A4I();
        this.A00.A07.A0D();
        this.A00.A0N();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71280x
    public final void ACN(InterfaceC9407cf interfaceC9407cf, C8242Jg c8242Jg) {
        this.A00.A02.A0E().A4H(interfaceC9407cf == ((AbstractC9360bu) this.A00).A00, c8242Jg.A03().getErrorCode());
        if (interfaceC9407cf != ((AbstractC9360bu) this.A00).A00) {
            return;
        }
        this.A00.A0G().removeCallbacks(this.A01);
        this.A00.A0P(interfaceC9407cf);
        this.A00.ABs(c8242Jg);
    }
}
