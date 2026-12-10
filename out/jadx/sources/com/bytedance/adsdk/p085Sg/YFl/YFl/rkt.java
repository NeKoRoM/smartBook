package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.YoT;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes9.dex */
public class rkt implements YFl.InterfaceC28255YFl, InterfaceC5711GA, InterfaceC5715eT, InterfaceC5717nc, InterfaceC5722wN {
    private final com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl AlY;
    private final YFl<Float, Float> DSW;
    private final com.bytedance.adsdk.p085Sg.YFl.p087Sg.rkt NjR;

    /* JADX INFO: renamed from: nc */
    private AlY f63130nc;
    private final YFl<Float, Float> qsH;

    /* JADX INFO: renamed from: tN */
    private final NjR f63131tN;

    /* JADX INFO: renamed from: vc */
    private final boolean f63132vc;

    /* JADX INFO: renamed from: wN */
    private final String f63133wN;
    private final Matrix YFl = new Matrix();

    /* JADX INFO: renamed from: Sg */
    private final Path f63129Sg = new Path();

    public rkt(NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, YoT yoT) {
        this.f63131tN = njR;
        this.AlY = yFl;
        this.f63133wN = yoT.YFl();
        this.f63132vc = yoT.m56298wN();
        YFl<Float, Float> YFl = yoT.m56296Sg().YFl();
        this.DSW = YFl;
        yFl.YFl(YFl);
        YFl.YFl(this);
        YFl<Float, Float> YFl2 = yoT.m56297tN().YFl();
        this.qsH = YFl2;
        yFl.YFl(YFl2);
        YFl2.YFl(this);
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.rkt rktVarM56338nc = yoT.AlY().m56338nc();
        this.NjR = rktVarM56338nc;
        rktVarM56338nc.YFl(yFl);
        rktVarM56338nc.YFl(this);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5711GA
    public Path AlY() {
        Path pathAlY = this.f63130nc.AlY();
        this.f63129Sg.reset();
        float fFloatValue = this.DSW.DSW().floatValue();
        float fFloatValue2 = this.qsH.DSW().floatValue();
        for (int i3 = ((int) fFloatValue) - 1; i3 >= 0; i3--) {
            this.YFl.set(this.NjR.m56229Sg(i3 + fFloatValue2));
            this.f63129Sg.addPath(pathAlY, this.YFl);
        }
        return this.f63129Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        this.f63131tN.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(Canvas canvas, Matrix matrix, int i3) {
        float fFloatValue = this.DSW.DSW().floatValue();
        float fFloatValue2 = this.qsH.DSW().floatValue();
        float fFloatValue3 = this.NjR.m56230Sg().DSW().floatValue() / 100.0f;
        float fFloatValue4 = this.NjR.m56231tN().DSW().floatValue() / 100.0f;
        for (int i4 = ((int) fFloatValue) - 1; i4 >= 0; i4--) {
            this.YFl.set(matrix);
            float f3 = i4;
            this.YFl.preConcat(this.NjR.m56229Sg(f3 + fFloatValue2));
            this.f63130nc.YFl(canvas, this.YFl, (int) (i3 * C5771wN.YFl(fFloatValue3, fFloatValue4, f3 / fFloatValue)));
        }
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        this.f63130nc.YFl(rectF, matrix, z2);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
        this.f63130nc.YFl(list, list2);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5717nc
    public void YFl(ListIterator<InterfaceC5720tN> listIterator) {
        if (this.f63130nc != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f63130nc = new AlY(this.f63131tN, this.AlY, "Repeater", this.f63132vc, arrayList, null);
    }
}
