package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.rkt;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YoT;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AlY implements YFl.InterfaceC28255YFl, InterfaceC5711GA, InterfaceC5722wN {
    private final Path AlY;
    private final boolean DSW;
    private final NjR NjR;

    /* JADX INFO: renamed from: Sg */
    private final RectF f63065Sg;
    private final Paint YFl;

    /* JADX INFO: renamed from: eT */
    private rkt f63066eT;

    /* JADX INFO: renamed from: nc */
    private List<InterfaceC5711GA> f63067nc;
    private final List<InterfaceC5720tN> qsH;

    /* JADX INFO: renamed from: tN */
    private final Matrix f63068tN;

    /* JADX INFO: renamed from: vc */
    private final String f63069vc;

    /* JADX INFO: renamed from: wN */
    private final RectF f63070wN;

    public AlY(NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, com.bytedance.adsdk.p085Sg.p088tN.p089Sg.rkt rktVar, DSW dsw) {
        this(njR, yFl, rktVar.YFl(), rktVar.m56319tN(), YFl(njR, dsw, yFl, rktVar.m56318Sg()), YFl(rktVar.m56318Sg()));
    }

    AlY(NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, String str, boolean z2, List<InterfaceC5720tN> list, YoT yoT) {
        this.YFl = new com.bytedance.adsdk.p085Sg.YFl.YFl();
        this.f63065Sg = new RectF();
        this.f63068tN = new Matrix();
        this.AlY = new Path();
        this.f63070wN = new RectF();
        this.f63069vc = str;
        this.NjR = njR;
        this.DSW = z2;
        this.qsH = list;
        if (yoT != null) {
            rkt rktVarM56338nc = yoT.m56338nc();
            this.f63066eT = rktVarM56338nc;
            rktVarM56338nc.YFl(yFl);
            this.f63066eT.YFl(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC5720tN interfaceC5720tN = list.get(size);
            if (interfaceC5720tN instanceof InterfaceC5717nc) {
                arrayList.add((InterfaceC5717nc) interfaceC5720tN);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC5717nc) arrayList.get(size2)).YFl(list.listIterator(list.size()));
        }
    }

    static YoT YFl(List<InterfaceC5745tN> list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            InterfaceC5745tN interfaceC5745tN = list.get(i3);
            if (interfaceC5745tN instanceof YoT) {
                return (YoT) interfaceC5745tN;
            }
        }
        return null;
    }

    private static List<InterfaceC5720tN> YFl(NjR njR, DSW dsw, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, List<InterfaceC5745tN> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            InterfaceC5720tN interfaceC5720tNYFl = list.get(i3).YFl(njR, dsw, yFl);
            if (interfaceC5720tNYFl != null) {
                arrayList.add(interfaceC5720tNYFl);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: wN */
    private boolean m56235wN() {
        int i3 = 0;
        for (int i4 = 0; i4 < this.qsH.size(); i4++) {
            if ((this.qsH.get(i4) instanceof InterfaceC5722wN) && (i3 = i3 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5711GA
    public Path AlY() {
        this.f63068tN.reset();
        rkt rktVar = this.f63066eT;
        if (rktVar != null) {
            this.f63068tN.set(rktVar.AlY());
        }
        this.AlY.reset();
        if (this.DSW) {
            return this.AlY;
        }
        for (int size = this.qsH.size() - 1; size >= 0; size--) {
            InterfaceC5720tN interfaceC5720tN = this.qsH.get(size);
            if (interfaceC5720tN instanceof InterfaceC5711GA) {
                this.AlY.addPath(((InterfaceC5711GA) interfaceC5720tN).AlY(), this.f63068tN);
            }
        }
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    List<InterfaceC5711GA> m56236Sg() {
        if (this.f63067nc == null) {
            this.f63067nc = new ArrayList();
            for (int i3 = 0; i3 < this.qsH.size(); i3++) {
                InterfaceC5720tN interfaceC5720tN = this.qsH.get(i3);
                if (interfaceC5720tN instanceof InterfaceC5711GA) {
                    this.f63067nc.add((InterfaceC5711GA) interfaceC5720tN);
                }
            }
        }
        return this.f63067nc;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        this.NjR.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(Canvas canvas, Matrix matrix, int i3) {
        if (this.DSW) {
            return;
        }
        this.f63068tN.set(matrix);
        rkt rktVar = this.f63066eT;
        if (rktVar != null) {
            this.f63068tN.preConcat(rktVar.AlY());
            i3 = (int) (((((this.f63066eT.YFl() == null ? 100 : this.f63066eT.YFl().DSW().intValue()) / 100.0f) * i3) / 255.0f) * 255.0f);
        }
        boolean z2 = this.NjR.DSW() && m56235wN() && i3 != 255;
        if (z2) {
            this.f63065Sg.set(0.0f, 0.0f, 0.0f, 0.0f);
            YFl(this.f63065Sg, this.f63068tN, true);
            this.YFl.setAlpha(i3);
            C5770vc.YFl(canvas, this.f63065Sg, this.YFl);
        }
        if (z2) {
            i3 = 255;
        }
        for (int size = this.qsH.size() - 1; size >= 0; size--) {
            InterfaceC5720tN interfaceC5720tN = this.qsH.get(size);
            if (interfaceC5720tN instanceof InterfaceC5722wN) {
                ((InterfaceC5722wN) interfaceC5720tN).YFl(canvas, this.f63068tN, i3);
            }
        }
        if (z2) {
            canvas.restore();
        }
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        this.f63068tN.set(matrix);
        rkt rktVar = this.f63066eT;
        if (rktVar != null) {
            this.f63068tN.preConcat(rktVar.AlY());
        }
        this.f63070wN.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.qsH.size() - 1; size >= 0; size--) {
            InterfaceC5720tN interfaceC5720tN = this.qsH.get(size);
            if (interfaceC5720tN instanceof InterfaceC5722wN) {
                ((InterfaceC5722wN) interfaceC5720tN).YFl(this.f63070wN, this.f63068tN, z2);
                rectF.union(this.f63070wN);
            }
        }
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.qsH.size());
        arrayList.addAll(list);
        for (int size = this.qsH.size() - 1; size >= 0; size--) {
            InterfaceC5720tN interfaceC5720tN = this.qsH.get(size);
            interfaceC5720tN.YFl(arrayList, this.qsH.subList(0, size));
            arrayList.add(interfaceC5720tN);
        }
    }

    /* JADX INFO: renamed from: tN */
    Matrix m56237tN() {
        rkt rktVar = this.f63066eT;
        if (rktVar != null) {
            return rktVar.AlY();
        }
        this.f63068tN.reset();
        return this.f63068tN;
    }
}
