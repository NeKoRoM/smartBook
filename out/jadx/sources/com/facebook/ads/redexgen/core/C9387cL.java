package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cL */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9387cL extends AbstractC71220r {
    public static byte[] A06;
    public static final String A07;
    public C9389cN A00;
    public EnumC8244Jj A01;
    public boolean A02;
    public final C9237Zs A03;
    public final InterfaceC8208J7 A04;
    public final AbstractC8504Ny A05;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A06 = new byte[]{-55, -56, -43, -43, -52, -39};
    }

    static {
        A05();
        A07 = C9387cL.class.getSimpleName();
    }

    public C9387cL(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, AbstractC8504Ny abstractC8504Ny, C8738Rk c8738Rk, AbstractC71230s abstractC71230s, EnumC8244Jj enumC8244Jj) {
        super(c9237Zs, abstractC71230s, c8738Rk);
        this.A04 = interfaceC8208J7;
        this.A05 = abstractC8504Ny;
        this.A03 = c9237Zs;
        this.A01 = enumC8244Jj;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71220r
    public final void A06(Map<String, String> map) {
        String string;
        if (this.A00 != null && !TextUtils.isEmpty(this.A00.A6r())) {
            this.A03.A0E().A36();
            AbstractC72152M.A02(this.A00.A05(), AbstractC8360Le.A00(A04(0, 6, 50)));
            this.A04.AA6(this.A00.A6r(), map);
            if (C8187Im.A14(this.A03)) {
                if (this.A01 == EnumC8244Jj.A09) {
                    string = AdPlacementType.MEDIUM_RECTANGLE.toString();
                } else {
                    string = AdPlacementType.BANNER.toString();
                }
                C8303Kh c8303KhA00 = C8303Kh.A00(this.A03);
                String placementType = this.A00.A6r();
                c8303KhA00.A0E(string, placementType);
            }
        }
    }

    public final synchronized void A07() {
        if (!this.A02 && this.A00 != null) {
            this.A02 = true;
            if (!TextUtils.isEmpty(this.A00.A03())) {
                ExecutorC8379Lx.A00(new C9388cM(this));
            }
        }
    }

    public final void A08(C9389cN c9389cN) {
        this.A00 = c9389cN;
    }
}
