package com.bytedance.adsdk.p085Sg.p088tN.p090tN;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.bytedance.adsdk.p085Sg.C5725nc;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;

/* JADX INFO: loaded from: classes14.dex */
public class AlY extends YFl {
    protected final C5725nc DSW;
    private final Rect NjR;
    private YFl<Bitmap, Bitmap> YoT;

    /* JADX INFO: renamed from: eT */
    private YFl<ColorFilter, ColorFilter> f63267eT;

    /* JADX INFO: renamed from: nc */
    private final Rect f63268nc;
    private final Paint qsH;

    AlY(NjR njR, C5764wN c5764wN) {
        super(njR, c5764wN);
        this.qsH = new com.bytedance.adsdk.p085Sg.YFl.YFl(3);
        this.NjR = new Rect();
        this.f63268nc = new Rect();
        this.DSW = njR.m56195vc(c5764wN.DSW());
    }

    private Bitmap YoT() {
        Bitmap bitmapDSW;
        YFl<Bitmap, Bitmap> yFl = this.YoT;
        if (yFl != null && (bitmapDSW = yFl.DSW()) != null) {
            return bitmapDSW;
        }
        Bitmap bitmapM56197wN = this.f63286Sg.m56197wN(this.f63295tN.DSW());
        if (bitmapM56197wN != null) {
            return bitmapM56197wN;
        }
        C5725nc c5725nc = this.DSW;
        if (c5725nc != null) {
            return c5725nc.m56259nc();
        }
        return null;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56344Sg(Canvas canvas, Matrix matrix, int i3) {
        super.mo56344Sg(canvas, matrix, i3);
        Bitmap bitmapYoT = YoT();
        if (bitmapYoT == null || bitmapYoT.isRecycled() || this.DSW == null) {
            return;
        }
        float fYFl = C5770vc.YFl();
        this.qsH.setAlpha(i3);
        YFl<ColorFilter, ColorFilter> yFl = this.f63267eT;
        if (yFl != null) {
            this.qsH.setColorFilter(yFl.DSW());
        }
        canvas.save();
        canvas.concat(matrix);
        this.NjR.set(0, 0, bitmapYoT.getWidth(), bitmapYoT.getHeight());
        if (this.f63286Sg.AlY()) {
            this.f63268nc.set(0, 0, (int) (this.DSW.YFl() * fYFl), (int) (this.DSW.m56258Sg() * fYFl));
        } else {
            this.f63268nc.set(0, 0, (int) (bitmapYoT.getWidth() * fYFl), (int) (bitmapYoT.getHeight() * fYFl));
        }
        canvas.drawBitmap(bitmapYoT, this.NjR, this.f63268nc, this.qsH);
        canvas.restore();
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl, com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        super.YFl(rectF, matrix, z2);
        if (this.DSW != null) {
            float fYFl = C5770vc.YFl();
            rectF.set(0.0f, 0.0f, this.DSW.YFl() * fYFl, this.DSW.m56258Sg() * fYFl);
            this.YFl.mapRect(rectF);
        }
    }
}
