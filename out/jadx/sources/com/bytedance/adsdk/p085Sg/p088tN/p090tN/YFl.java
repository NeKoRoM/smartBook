package com.bytedance.adsdk.p085Sg.p088tN.p090tN;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.bytedance.adsdk.p085Sg.C5725nc;
import com.bytedance.adsdk.p085Sg.C5772wN;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.AlY;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.qsH;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.rkt;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.pDU;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import com.bytedance.adsdk.p085Sg.p092wN.C5788nc;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
public abstract class YFl implements com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl, InterfaceC5722wN {
    final rkt AlY;
    private Paint Cfr;

    /* JADX INFO: renamed from: EH */
    private final RectF f63282EH;

    /* JADX INFO: renamed from: GA */
    private final Paint f63283GA;

    /* JADX INFO: renamed from: Ga */
    private boolean f63284Ga;

    /* JADX INFO: renamed from: Ne */
    private AlY f63285Ne;

    /* JADX INFO: renamed from: Sg */
    final NjR f63286Sg;
    private List<YFl> UZM;
    private YFl VOe;
    private final RectF Wwa;
    final Matrix YFl;

    /* JADX INFO: renamed from: YI */
    private final List<com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<?, ?>> f63287YI;
    private final Paint YoT;
    private final String aIu;

    /* JADX INFO: renamed from: bZ */
    private YFl f63288bZ;
    private boolean dXO;

    /* JADX INFO: renamed from: eT */
    private final Paint f63289eT;

    /* JADX INFO: renamed from: hQ */
    private final Matrix f63290hQ;

    /* JADX INFO: renamed from: lG */
    private final RectF f63291lG;
    private final Paint pDU;

    /* JADX INFO: renamed from: pq */
    private float f63293pq;

    /* JADX INFO: renamed from: qO */
    private final RectF f63294qO;
    private final RectF rkt;

    /* JADX INFO: renamed from: tN */
    final C5764wN f63295tN;

    /* JADX INFO: renamed from: vc */
    BlurMaskFilter f63296vc;

    /* JADX INFO: renamed from: wN */
    float f63297wN;
    private qsH wXo;
    private final Path DSW = new Path();
    private final Matrix qsH = new Matrix();
    private final Matrix NjR = new Matrix();

    /* JADX INFO: renamed from: nc */
    private final Paint f63292nc = new com.bytedance.adsdk.p085Sg.YFl.YFl(1);

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.tN.YFl$2 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C57612 {

        /* JADX INFO: renamed from: Sg */
        static final /* synthetic */ int[] f63298Sg;
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[com.bytedance.adsdk.Sg.tN.Sg.qsH.YFl.values().length];
            f63298Sg = iArr;
            try {
                iArr[com.bytedance.adsdk.Sg.tN.Sg.qsH.YFl.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63298Sg[com.bytedance.adsdk.Sg.tN.Sg.qsH.YFl.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63298Sg[com.bytedance.adsdk.Sg.tN.Sg.qsH.YFl.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63298Sg[com.bytedance.adsdk.Sg.tN.Sg.qsH.YFl.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[C5764wN.YFl.values().length];
            YFl = iArr2;
            try {
                iArr2[C5764wN.YFl.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                YFl[C5764wN.YFl.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                YFl[C5764wN.YFl.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                YFl[C5764wN.YFl.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                YFl[C5764wN.YFl.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                YFl[C5764wN.YFl.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                YFl[C5764wN.YFl.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    YFl(NjR njR, C5764wN c5764wN) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f63289eT = new com.bytedance.adsdk.p085Sg.YFl.YFl(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.YoT = new com.bytedance.adsdk.p085Sg.YFl.YFl(1, mode2);
        com.bytedance.adsdk.p085Sg.YFl.YFl yFl = new com.bytedance.adsdk.p085Sg.YFl.YFl(1);
        this.f63283GA = yFl;
        this.pDU = new com.bytedance.adsdk.p085Sg.YFl.YFl(PorterDuff.Mode.CLEAR);
        this.f63282EH = new RectF();
        this.rkt = new RectF();
        this.f63291lG = new RectF();
        this.Wwa = new RectF();
        this.f63294qO = new RectF();
        this.YFl = new Matrix();
        this.f63287YI = new ArrayList();
        this.f63284Ga = true;
        this.f63297wN = 0.0f;
        this.f63290hQ = new Matrix();
        this.f63293pq = 1.0f;
        this.f63286Sg = njR;
        this.f63295tN = c5764wN;
        this.aIu = c5764wN.m56377vc() + "#draw";
        if (c5764wN.YoT() == C5764wN.Sg.INVERT) {
            yFl.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            yFl.setXfermode(new PorterDuffXfermode(mode));
        }
        rkt rktVarM56338nc = c5764wN.m56367EH().m56338nc();
        this.AlY = rktVarM56338nc;
        rktVarM56338nc.YFl((com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl) this);
        if (c5764wN.m56374nc() != null && !c5764wN.m56374nc().isEmpty()) {
            qsH qsh = new qsH(c5764wN.m56374nc());
            this.wXo = qsh;
            Iterator<com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<pDU, Path>> it = qsh.m56226Sg().iterator();
            while (it.hasNext()) {
                it.next().YFl(this);
            }
            for (com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl2 : this.wXo.m56227tN()) {
                YFl(yFl2);
                yFl2.YFl(this);
            }
        }
        YoT();
    }

    private void AlY(Canvas canvas, Matrix matrix, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<pDU, Path> yFl, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl2) {
        C5770vc.YFl(canvas, this.f63282EH, this.f63289eT);
        this.DSW.set(yFl.DSW());
        this.DSW.transform(matrix);
        this.f63292nc.setAlpha((int) (yFl2.DSW().intValue() * 2.55f));
        canvas.drawPath(this.DSW, this.f63292nc);
        canvas.restore();
    }

    /* JADX INFO: renamed from: EH */
    private void m56351EH() {
        if (this.UZM != null) {
            return;
        }
        if (this.f63288bZ == null) {
            this.UZM = Collections.emptyList();
            return;
        }
        this.UZM = new ArrayList();
        for (YFl yFl = this.f63288bZ; yFl != null; yFl = yFl.f63288bZ) {
            this.UZM.add(yFl);
        }
    }

    /* JADX INFO: renamed from: GA */
    private void m56352GA() {
        this.f63286Sg.invalidateSelf();
    }

    /* JADX INFO: renamed from: Sg */
    private void m56353Sg(Canvas canvas, Matrix matrix, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<pDU, Path> yFl, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl2) {
        C5770vc.YFl(canvas, this.f63282EH, this.f63292nc);
        canvas.drawRect(this.f63282EH, this.f63292nc);
        this.DSW.set(yFl.DSW());
        this.DSW.transform(matrix);
        this.f63292nc.setAlpha((int) (yFl2.DSW().intValue() * 2.55f));
        canvas.drawPath(this.DSW, this.YoT);
        canvas.restore();
    }

    /* JADX INFO: renamed from: Sg */
    private void m56354Sg(RectF rectF, Matrix matrix) {
        if (m56363tN() && this.f63295tN.YoT() != C5764wN.Sg.INVERT) {
            this.Wwa.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.VOe.YFl(this.Wwa, matrix, true);
            if (rectF.intersect(this.Wwa)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m56355Sg(boolean z2) {
        if (z2 != this.f63284Ga) {
            this.f63284Ga = z2;
            m56352GA();
        }
    }

    static YFl YFl(C5759Sg c5759Sg, C5764wN c5764wN, NjR njR, DSW dsw, Context context) {
        switch (C57612.YFl[c5764wN.m56372eT().ordinal()]) {
            case 1:
                return new DSW(njR, c5764wN, c5759Sg, dsw);
            case 2:
                return new C5759Sg(njR, c5764wN, dsw.m56145Sg(c5764wN.DSW()), dsw, context);
            case 3:
                return new qsH(njR, c5764wN);
            case 4:
                return YFl(njR, c5764wN) ? new C5762tN(njR, c5764wN, context) : new AlY(njR, c5764wN);
            case 5:
                return new C5763vc(njR, c5764wN);
            case 6:
                return new NjR(njR, c5764wN);
            default:
                Objects.toString(c5764wN.m56372eT());
                return null;
        }
    }

    private void YFl(Canvas canvas) {
        C5772wN.YFl("Layer#clearLayer");
        RectF rectF = this.f63282EH;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.pDU);
        C5772wN.m56424Sg("Layer#clearLayer");
    }

    private void YFl(Canvas canvas, Matrix matrix) {
        C5772wN.YFl("Layer#saveLayer");
        C5770vc.YFl(canvas, this.f63282EH, this.f63289eT, 19);
        if (Build.VERSION.SDK_INT < 28) {
            YFl(canvas);
        }
        C5772wN.m56424Sg("Layer#saveLayer");
        for (int i3 = 0; i3 < this.wXo.YFl().size(); i3++) {
            com.bytedance.adsdk.p085Sg.p088tN.p089Sg.qsH qsh = this.wXo.YFl().get(i3);
            com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<pDU, Path> yFl = this.wXo.m56226Sg().get(i3);
            com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl2 = this.wXo.m56227tN().get(i3);
            int i4 = C57612.f63298Sg[qsh.YFl().ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    if (i3 == 0) {
                        this.f63292nc.setColor(-16777216);
                        this.f63292nc.setAlpha(255);
                        canvas.drawRect(this.f63282EH, this.f63292nc);
                    }
                    if (qsh.AlY()) {
                        m56358tN(canvas, matrix, yFl, yFl2);
                    } else {
                        YFl(canvas, matrix, yFl);
                    }
                } else if (i4 != 3) {
                    if (i4 == 4) {
                        if (qsh.AlY()) {
                            m56353Sg(canvas, matrix, yFl, yFl2);
                        } else {
                            YFl(canvas, matrix, yFl, yFl2);
                        }
                    }
                } else if (qsh.AlY()) {
                    m56359wN(canvas, matrix, yFl, yFl2);
                } else {
                    AlY(canvas, matrix, yFl, yFl2);
                }
            } else if (pDU()) {
                this.f63292nc.setAlpha(255);
                canvas.drawRect(this.f63282EH, this.f63292nc);
            }
        }
        C5772wN.YFl("Layer#restoreLayer");
        canvas.restore();
        C5772wN.m56424Sg("Layer#restoreLayer");
    }

    private void YFl(Canvas canvas, Matrix matrix, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<pDU, Path> yFl) {
        this.DSW.set(yFl.DSW());
        this.DSW.transform(matrix);
        canvas.drawPath(this.DSW, this.YoT);
    }

    private void YFl(Canvas canvas, Matrix matrix, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<pDU, Path> yFl, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl2) {
        this.DSW.set(yFl.DSW());
        this.DSW.transform(matrix);
        this.f63292nc.setAlpha((int) (yFl2.DSW().intValue() * 2.55f));
        canvas.drawPath(this.DSW, this.f63292nc);
    }

    private void YFl(RectF rectF, Matrix matrix) {
        this.f63291lG.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (DSW()) {
            int size = this.wXo.YFl().size();
            for (int i3 = 0; i3 < size; i3++) {
                com.bytedance.adsdk.p085Sg.p088tN.p089Sg.qsH qsh = this.wXo.YFl().get(i3);
                Path pathDSW = this.wXo.m56226Sg().get(i3).DSW();
                if (pathDSW != null) {
                    this.DSW.set(pathDSW);
                    this.DSW.transform(matrix);
                    int i4 = C57612.f63298Sg[qsh.YFl().ordinal()];
                    if (i4 == 1 || i4 == 2) {
                        return;
                    }
                    if ((i4 == 3 || i4 == 4) && qsh.AlY()) {
                        return;
                    }
                    this.DSW.computeBounds(this.f63294qO, false);
                    if (i3 == 0) {
                        this.f63291lG.set(this.f63294qO);
                    } else {
                        RectF rectF2 = this.f63291lG;
                        rectF2.set(Math.min(rectF2.left, this.f63294qO.left), Math.min(this.f63291lG.top, this.f63294qO.top), Math.max(this.f63291lG.right, this.f63294qO.right), Math.max(this.f63291lG.bottom, this.f63294qO.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f63291lG)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private static boolean YFl(NjR njR, C5764wN c5764wN) {
        C5725nc c5725ncM56195vc;
        if (njR == null || c5764wN == null || (c5725ncM56195vc = njR.m56195vc(c5764wN.DSW())) == null) {
            return false;
        }
        return "text:".equals(c5725ncM56195vc.NjR());
    }

    private void YoT() {
        if (this.f63295tN.AlY().isEmpty()) {
            m56355Sg(true);
            return;
        }
        AlY alY = new AlY(this.f63295tN.AlY());
        this.f63285Ne = alY;
        alY.YFl();
        this.f63285Ne.YFl(new com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl() { // from class: com.bytedance.adsdk.Sg.tN.tN.YFl.1
            @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
            public void YFl() {
                YFl yFl = YFl.this;
                yFl.m56355Sg(yFl.f63285Ne.NjR() == 1.0f);
            }
        });
        m56355Sg(this.f63285Ne.DSW().floatValue() == 1.0f);
        YFl(this.f63285Ne);
    }

    private boolean pDU() {
        if (this.wXo.m56226Sg().isEmpty()) {
            return false;
        }
        for (int i3 = 0; i3 < this.wXo.YFl().size(); i3++) {
            if (this.wXo.YFl().get(i3).YFl() != com.bytedance.adsdk.Sg.tN.Sg.qsH.YFl.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: tN */
    private void m56357tN(float f3) {
        this.f63286Sg.m56184bZ().m56150tN().YFl(this.f63295tN.m56377vc(), f3);
    }

    /* JADX INFO: renamed from: tN */
    private void m56358tN(Canvas canvas, Matrix matrix, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<pDU, Path> yFl, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl2) {
        C5770vc.YFl(canvas, this.f63282EH, this.YoT);
        canvas.drawRect(this.f63282EH, this.f63292nc);
        this.YoT.setAlpha((int) (yFl2.DSW().intValue() * 2.55f));
        this.DSW.set(yFl.DSW());
        this.DSW.transform(matrix);
        canvas.drawPath(this.DSW, this.YoT);
        canvas.restore();
    }

    /* JADX INFO: renamed from: wN */
    private void m56359wN(Canvas canvas, Matrix matrix, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<pDU, Path> yFl, com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl2) {
        C5770vc.YFl(canvas, this.f63282EH, this.f63289eT);
        canvas.drawRect(this.f63282EH, this.f63292nc);
        this.YoT.setAlpha((int) (yFl2.DSW().intValue() * 2.55f));
        this.DSW.set(yFl.DSW());
        this.DSW.transform(matrix);
        canvas.drawPath(this.DSW, this.YoT);
        canvas.restore();
    }

    public Matrix AlY() {
        return this.f63290hQ;
    }

    boolean DSW() {
        qsH qsh = this.wXo;
        return (qsh == null || qsh.m56226Sg().isEmpty()) ? false : true;
    }

    public String NjR() {
        return this.f63295tN.m56377vc();
    }

    /* JADX INFO: renamed from: Sg */
    public BlurMaskFilter m56360Sg(float f3) {
        if (this.f63297wN == f3) {
            return this.f63296vc;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f3 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f63296vc = blurMaskFilter;
        this.f63297wN = f3;
        return blurMaskFilter;
    }

    /* JADX INFO: renamed from: Sg */
    C5764wN m56361Sg() {
        return this.f63295tN;
    }

    /* JADX INFO: renamed from: Sg */
    public void mo56344Sg(Canvas canvas, Matrix matrix, int i3) {
        YFl(i3);
    }

    /* JADX INFO: renamed from: Sg */
    void m56362Sg(YFl yFl) {
        this.f63288bZ = yFl;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        m56352GA();
    }

    void YFl(@FloatRange(from = 0.0d, to = 1.0d) float f3) {
        this.AlY.YFl(f3);
        if (this.wXo != null) {
            for (int i3 = 0; i3 < this.wXo.m56226Sg().size(); i3++) {
                this.wXo.m56226Sg().get(i3).YFl(f3);
            }
        }
        AlY alY = this.f63285Ne;
        if (alY != null) {
            alY.YFl(f3);
        }
        YFl yFl = this.VOe;
        if (yFl != null) {
            yFl.YFl(f3);
        }
        for (int i4 = 0; i4 < this.f63287YI.size(); i4++) {
            this.f63287YI.get(i4).YFl(f3);
        }
    }

    protected void YFl(int i3) {
        this.f63293pq = ((this.AlY.YFl() != null ? this.AlY.YFl().DSW().intValue() : 100) / 100.0f) * (i3 / 255.0f);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(Canvas canvas, Matrix matrix, int i3) {
        Paint paint;
        Integer numDSW;
        C5772wN.YFl(this.aIu);
        if (!this.f63284Ga || this.f63295tN.m56369Ne()) {
            C5772wN.m56424Sg(this.aIu);
            return;
        }
        m56351EH();
        C5772wN.YFl("Layer#parentMatrix");
        this.f63290hQ.set(matrix);
        this.qsH.reset();
        this.qsH.set(matrix);
        for (int size = this.UZM.size() - 1; size >= 0; size--) {
            this.qsH.preConcat(this.UZM.get(size).AlY.AlY());
        }
        C5772wN.m56424Sg("Layer#parentMatrix");
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<?, Integer> YFl = this.AlY.YFl();
        int iIntValue = (int) ((((i3 / 255.0f) * ((YFl == null || (numDSW = YFl.DSW()) == null) ? 100 : numDSW.intValue())) / 100.0f) * 255.0f);
        if (!m56363tN() && !DSW()) {
            this.qsH.preConcat(this.AlY.AlY());
            C5772wN.YFl("Layer#drawLayer");
            mo56344Sg(canvas, this.qsH, iIntValue);
            C5772wN.m56424Sg("Layer#drawLayer");
            m56357tN(C5772wN.m56424Sg(this.aIu));
            return;
        }
        C5772wN.YFl("Layer#computeBounds");
        YFl(this.f63282EH, this.qsH, false);
        m56354Sg(this.f63282EH, matrix);
        this.qsH.preConcat(this.AlY.AlY());
        YFl(this.f63282EH, this.qsH);
        this.rkt.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.NjR);
        if (!this.NjR.isIdentity()) {
            Matrix matrix2 = this.NjR;
            matrix2.invert(matrix2);
            this.NjR.mapRect(this.rkt);
        }
        if (!this.f63282EH.intersect(this.rkt)) {
            this.f63282EH.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        C5772wN.m56424Sg("Layer#computeBounds");
        if (this.f63282EH.width() >= 1.0f && this.f63282EH.height() >= 1.0f) {
            C5772wN.YFl("Layer#saveLayer");
            this.f63292nc.setAlpha(255);
            C5770vc.YFl(canvas, this.f63282EH, this.f63292nc);
            C5772wN.m56424Sg("Layer#saveLayer");
            YFl(canvas);
            C5772wN.YFl("Layer#drawLayer");
            mo56344Sg(canvas, this.qsH, iIntValue);
            C5772wN.m56424Sg("Layer#drawLayer");
            if (DSW()) {
                YFl(canvas, this.qsH);
            }
            if (m56363tN()) {
                C5772wN.YFl("Layer#drawMatte");
                C5772wN.YFl("Layer#saveLayer");
                C5770vc.YFl(canvas, this.f63282EH, this.f63283GA, 19);
                C5772wN.m56424Sg("Layer#saveLayer");
                YFl(canvas);
                this.VOe.YFl(canvas, matrix, iIntValue);
                C5772wN.YFl("Layer#restoreLayer");
                canvas.restore();
                C5772wN.m56424Sg("Layer#restoreLayer");
                C5772wN.m56424Sg("Layer#drawMatte");
            }
            C5772wN.YFl("Layer#restoreLayer");
            canvas.restore();
            C5772wN.m56424Sg("Layer#restoreLayer");
        }
        if (this.dXO && (paint = this.Cfr) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.Cfr.setColor(-251901);
            this.Cfr.setStrokeWidth(4.0f);
            canvas.drawRect(this.f63282EH, this.Cfr);
            this.Cfr.setStyle(Paint.Style.FILL);
            this.Cfr.setColor(1357638635);
            canvas.drawRect(this.f63282EH, this.Cfr);
        }
        m56357tN(C5772wN.m56424Sg(this.aIu));
    }

    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        this.f63282EH.set(0.0f, 0.0f, 0.0f, 0.0f);
        m56351EH();
        this.YFl.set(matrix);
        if (z2) {
            List<YFl> list = this.UZM;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.YFl.preConcat(this.UZM.get(size).AlY.AlY());
                }
            } else {
                YFl yFl = this.f63288bZ;
                if (yFl != null) {
                    this.YFl.preConcat(yFl.AlY.AlY());
                }
            }
        }
        this.YFl.preConcat(this.AlY.AlY());
    }

    public void YFl(com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<?, ?> yFl) {
        if (yFl == null) {
            return;
        }
        this.f63287YI.add(yFl);
    }

    void YFl(YFl yFl) {
        this.VOe = yFl;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
    }

    void YFl(boolean z2) {
        if (z2 && this.Cfr == null) {
            this.Cfr = new com.bytedance.adsdk.p085Sg.YFl.YFl();
        }
        this.dXO = z2;
    }

    /* JADX INFO: renamed from: eT */
    public C5788nc mo56345eT() {
        return this.f63295tN.m56371bZ();
    }

    /* JADX INFO: renamed from: nc */
    public com.bytedance.adsdk.p085Sg.p088tN.p089Sg.YFl mo56346nc() {
        return this.f63295tN.VOe();
    }

    public boolean qsH() {
        return this.f63284Ga;
    }

    /* JADX INFO: renamed from: tN */
    boolean m56363tN() {
        return this.VOe != null;
    }

    /* JADX INFO: renamed from: vc */
    public float m56364vc() {
        return this.f63293pq;
    }

    /* JADX INFO: renamed from: wN */
    public String m56365wN() {
        C5764wN c5764wN = this.f63295tN;
        if (c5764wN != null) {
            return c5764wN.DSW();
        }
        return null;
    }
}
