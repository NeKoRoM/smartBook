package com.facebook.ads.redexgen.core;

import android.os.Handler;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fe */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7997Fe extends AbstractC9360bu {
    public static byte[] A00;
    public static String[] A01 = {"vV6RQP0QGAizSnvHrhrEiTJKYqnkk7vR", "gVueu7WJkm8gI", "", "raAPQvYZN3qaAVuN8G4E0NVfm2Y0LRUe", "w5hc", "", "RHGb3VvP2c2qxldOqnFEpaAIYmVmOJg8", "ZdfM9COnhESAyQW1NqvAdN1Ku5n51qre"};

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{-43, -45, -32, -110, -31, -32, -34, -21, -110, -27, -41, -26, -110, -31, -32, -110, -28, -41, -23, -45, -28, -42, -41, -42, -110, -24, -37, -42, -41, -31, -110, -45, -42, -27, -80, -79, 98, -93, -90, -93, -78, -74, -89, -76, 98, -76, -89, -93, -90, -69, 98, -74, -79, 98, -75, -89, -74, 98, -76, -89, -71, -93, -76, -90, 98, -79, -80};
    }

    static {
        A02();
    }

    public C7997Fe(C9237Zs c9237Zs, C71861t c71861t) {
        super(c9237Zs, c71861t);
    }

    private C9352bm A00(Runnable runnable) {
        return new C9352bm(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9360bu
    public final void A0O() {
        AbstractC9383cH abstractC9383cH = (AbstractC9383cH) this.A01;
        abstractC9383cH.A00(this.A08.A00);
        abstractC9383cH.A01(this.A08.A01);
        abstractC9383cH.A0I();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9360bu
    public final void A0Q(InterfaceC71200p interfaceC71200p, C75808W c75808w, C75788U c75788u, C71871u c71871u) {
        C8009Fq c8009Fq = (C8009Fq) interfaceC71200p;
        C9353bn c9353bn = new C9353bn(this, c71871u, c8009Fq);
        if (C8187Im.A2S(this.A0B)) {
            Handler handlerA0G = A0G();
            C75818X c75818xA05 = c75808w.A05();
            String[] strArr = A01;
            if (strArr[3].charAt(31) != strArr[7].charAt(31)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[5] = "";
            strArr2[2] = "";
            handlerA0G.postDelayed(c9353bn, c75818xA05.A05());
        }
        c8009Fq.A0J(this.A0B, A00(c9353bn), c71871u, this.A08.A06, this.A08.A04, this.A08.A05);
    }

    public final void A0Z(RewardData rewardData) {
        if (this.A01 != null) {
            if (this.A01.A82() == AdPlacementType.REWARDED_VIDEO) {
                AbstractC9383cH rewardedVideoAdapter = (AbstractC9383cH) this.A01;
                rewardedVideoAdapter.A02(rewardData);
                return;
            }
            throw new IllegalStateException(A01(0, 34, 82));
        }
        throw new IllegalStateException(A01(34, 33, 34));
    }
}
