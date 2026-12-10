package com.bytedance.adsdk.p085Sg.p088tN.p090tN;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.bytedance.adsdk.p085Sg.C5772wN;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.tN.Sg */
/* JADX INFO: loaded from: classes3.dex */
public class C5759Sg extends YFl {
    private YFl<Float, Float> DSW;
    private final RectF NjR;
    private boolean YoT;

    /* JADX INFO: renamed from: eT */
    private final Paint f63280eT;

    /* JADX INFO: renamed from: nc */
    private final RectF f63281nc;
    private final List<YFl> qsH;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.tN.Sg$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[C5764wN.Sg.values().length];
            YFl = iArr;
            try {
                iArr[C5764wN.Sg.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[C5764wN.Sg.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C5759Sg(NjR njR, C5764wN c5764wN, List<C5764wN> list, DSW dsw, Context context) {
        int i3;
        YFl yFl;
        C5764wN.Sg sgYoT;
        int i4;
        super(njR, c5764wN);
        this.qsH = new ArrayList();
        this.NjR = new RectF();
        this.f63281nc = new RectF();
        this.f63280eT = new Paint();
        this.YoT = true;
        C5749Sg c5749SgWXo = c5764wN.wXo();
        if (c5749SgWXo != null) {
            YFl<Float, Float> YFl = c5749SgWXo.YFl();
            this.DSW = YFl;
            YFl(YFl);
            this.DSW.YFl(this);
        } else {
            this.DSW = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(dsw.m56143GA().size());
        int size = list.size() - 1;
        YFl yFl2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            C5764wN c5764wN2 = list.get(size);
            YFl YFl2 = YFl.YFl(this, c5764wN2, njR, dsw, context);
            if (YFl2 != null) {
                longSparseArray.put(YFl2.m56361Sg().m56378wN(), YFl2);
                if (yFl2 != null) {
                    yFl2.YFl(YFl2);
                    yFl2 = null;
                } else {
                    this.qsH.add(0, YFl2);
                    if (c5764wN2 != null && (sgYoT = c5764wN2.YoT()) != null && ((i4 = AnonymousClass1.YFl[sgYoT.ordinal()]) == 1 || i4 == 2)) {
                        yFl2 = YFl2;
                    }
                }
            }
            size--;
        }
        for (i3 = 0; i3 < longSparseArray.size(); i3++) {
            YFl yFl3 = (YFl) longSparseArray.get(longSparseArray.keyAt(i3));
            if (yFl3 != null && (yFl = (YFl) longSparseArray.get(yFl3.m56361Sg().m56368GA())) != null) {
                yFl3.m56362Sg(yFl);
            }
        }
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56344Sg(Canvas canvas, Matrix matrix, int i3) {
        super.mo56344Sg(canvas, matrix, i3);
        C5772wN.YFl("CompositionLayer#draw");
        this.f63281nc.set(0.0f, 0.0f, this.f63295tN.qsH(), this.f63295tN.NjR());
        matrix.mapRect(this.f63281nc);
        boolean z2 = this.f63286Sg.DSW() && this.qsH.size() > 1 && i3 != 255;
        if (z2) {
            this.f63280eT.setAlpha(i3);
            C5770vc.YFl(canvas, this.f63281nc, this.f63280eT);
        } else {
            canvas.save();
        }
        if (z2) {
            i3 = 255;
        }
        for (int size = this.qsH.size() - 1; size >= 0; size--) {
            if (((this.YoT || !"__container".equals(this.f63295tN.m56377vc())) && !this.f63281nc.isEmpty()) ? canvas.clipRect(this.f63281nc) : true) {
                this.qsH.get(size).YFl(canvas, matrix, i3);
            }
        }
        canvas.restore();
        C5772wN.m56424Sg("CompositionLayer#draw");
    }

    /* JADX INFO: renamed from: Sg */
    public void m56350Sg(boolean z2) {
        this.YoT = z2;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl
    public void YFl(@FloatRange(from = 0.0d, to = 1.0d) float f3) {
        super.YFl(f3);
        if (this.DSW != null) {
            f3 = ((this.DSW.DSW().floatValue() * this.f63295tN.YFl().YoT()) - this.f63295tN.YFl().m56152vc()) / (this.f63286Sg.m56184bZ().m56148lG() + 0.01f);
        }
        if (this.DSW == null) {
            f3 -= this.f63295tN.m56376tN();
        }
        if (this.f63295tN.m56370Sg() != 0.0f && !"__container".equals(this.f63295tN.m56377vc())) {
            f3 /= this.f63295tN.m56370Sg();
        }
        for (int size = this.qsH.size() - 1; size >= 0; size--) {
            this.qsH.get(size).YFl(f3);
        }
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl, com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        super.YFl(rectF, matrix, z2);
        for (int size = this.qsH.size() - 1; size >= 0; size--) {
            this.NjR.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.qsH.get(size).YFl(this.NjR, this.YFl, true);
            rectF.union(this.NjR);
        }
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl
    public void YFl(boolean z2) {
        super.YFl(z2);
        Iterator<YFl> it = this.qsH.iterator();
        while (it.hasNext()) {
            it.next().YFl(z2);
        }
    }

    public List<YFl> YoT() {
        return this.qsH;
    }
}
