package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import android.graphics.Paint;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.YFl.YFl.aIu;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class Wwa implements InterfaceC5745tN {
    private final com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl AlY;
    private final YFl DSW;
    private final float NjR;

    /* JADX INFO: renamed from: Sg */
    private final C5749Sg f63202Sg;
    private final String YFl;

    /* JADX INFO: renamed from: nc */
    private final boolean f63203nc;
    private final EnumC5740Sg qsH;

    /* JADX INFO: renamed from: tN */
    private final List<C5749Sg> f63204tN;

    /* JADX INFO: renamed from: vc */
    private final C5749Sg f63205vc;

    /* JADX INFO: renamed from: wN */
    private final AlY f63206wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.Wwa$1 */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class C57391 {

        /* JADX INFO: renamed from: Sg */
        static final /* synthetic */ int[] f63207Sg;
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[EnumC5740Sg.values().length];
            f63207Sg = iArr;
            try {
                iArr[EnumC5740Sg.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63207Sg[EnumC5740Sg.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63207Sg[EnumC5740Sg.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[YFl.values().length];
            YFl = iArr2;
            try {
                iArr2[YFl.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                YFl[YFl.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                YFl[YFl.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.Wwa$Sg */
    /* JADX INFO: loaded from: classes2.dex */
    public enum EnumC5740Sg {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join YFl() {
            int i3 = C57391.f63207Sg[ordinal()];
            if (i3 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i3 == 2) {
                return Paint.Join.MITER;
            }
            if (i3 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum YFl {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap YFl() {
            int i3 = C57391.YFl[ordinal()];
            if (i3 != 1) {
                return i3 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    public Wwa(String str, C5749Sg c5749Sg, List<C5749Sg> list, com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl yFl, AlY alY, C5749Sg c5749Sg2, YFl yFl2, EnumC5740Sg enumC5740Sg, float f3, boolean z2) {
        this.YFl = str;
        this.f63202Sg = c5749Sg;
        this.f63204tN = list;
        this.AlY = yFl;
        this.f63206wN = alY;
        this.f63205vc = c5749Sg2;
        this.DSW = yFl2;
        this.qsH = enumC5740Sg;
        this.NjR = f3;
        this.f63203nc = z2;
    }

    public C5749Sg AlY() {
        return this.f63205vc;
    }

    public YFl DSW() {
        return this.DSW;
    }

    public float NjR() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: Sg */
    public com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl m56291Sg() {
        return this.AlY;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl) {
        return new aIu(njR, yFl, this);
    }

    public String YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: nc */
    public boolean m56292nc() {
        return this.f63203nc;
    }

    public EnumC5740Sg qsH() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: tN */
    public AlY m56293tN() {
        return this.f63206wN;
    }

    /* JADX INFO: renamed from: vc */
    public C5749Sg m56294vc() {
        return this.f63202Sg;
    }

    /* JADX INFO: renamed from: wN */
    public List<C5749Sg> m56295wN() {
        return this.f63204tN;
    }
}
