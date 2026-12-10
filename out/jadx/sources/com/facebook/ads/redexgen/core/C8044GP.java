package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8044GP extends AbstractC9414cm {
    public static byte[] A02;
    public static final String A03;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 108);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{93, 122, 114, 119, 126, Ascii.DEL, 59, 111, 116, 59, 116, 107, 126, 117, 59, 119, 114, 117, 112, 59, 110, 105, 119, 33, 59, 67, 70, 65, 68};
    }

    static {
        A01();
        A03 = C8044GP.class.getSimpleName();
    }

    public C8044GP(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, Uri uri, Map<String, String> mExtraData, C71190o c71190o, boolean z2) {
        super(c9237Zs, interfaceC8208J7, str, c71190o, z2);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9414cm
    public final EnumC71120g A0D() {
        EnumC71120g enumC71120gA0G = EnumC71120g.A09;
        if (((AbstractC9414cm) this).A02) {
            enumC71120gA0G = A0G();
        }
        A0E(this.A01, enumC71120gA0G);
        return enumC71120gA0G;
    }

    public final EnumC71120g A0G() {
        EnumC71120g enumC71120g = EnumC71120g.A09;
        try {
            C8322L2.A0C(new C8322L2(), ((AbstractC71130h) this).A00, AbstractC8325L5.A00(this.A00.getQueryParameter(A00(25, 4, 67))), ((AbstractC71130h) this).A02);
            return enumC71120g;
        } catch (Exception unused) {
            String str = A00(0, 25, 119) + this.A00.toString();
            return EnumC71120g.A04;
        }
    }
}
