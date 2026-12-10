package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import com.bytedance.sdk.component.utils.C6133qO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class YoT extends View {
    private int AlY;
    private int DSW;

    /* JADX INFO: renamed from: EH */
    private final List<YFl> f64494EH;

    /* JADX INFO: renamed from: GA */
    private PorterDuff.Mode f64495GA;
    private int[] NjR;

    /* JADX INFO: renamed from: Sg */
    Rect f64496Sg;
    Rect YFl;
    private Xfermode YoT;

    /* JADX INFO: renamed from: eT */
    private Paint f64497eT;

    /* JADX INFO: renamed from: nc */
    private Bitmap f64498nc;
    private LinearGradient pDU;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private int f64499tN;

    /* JADX INFO: renamed from: vc */
    private int f64500vc;

    /* JADX INFO: renamed from: wN */
    private int f64501wN;

    public static class YFl {

        /* JADX INFO: renamed from: Sg */
        private int f64502Sg = 0;
        private final int YFl;

        public YFl(int i3) {
            this.YFl = i3;
        }

        public void YFl() {
            this.f64502Sg += this.YFl;
        }
    }

    public YoT(Context context) {
        super(context);
        this.f64495GA = PorterDuff.Mode.DST_IN;
        this.f64494EH = new ArrayList();
        YFl();
    }

    private void YFl() {
        this.f64499tN = C6133qO.AlY(getContext(), "tt_splash_unlock_image_arrow");
        this.AlY = Color.parseColor("#00ffffff");
        this.f64501wN = Color.parseColor("#ffffffff");
        int color = Color.parseColor("#00ffffff");
        this.f64500vc = color;
        this.DSW = 10;
        this.qsH = 40;
        this.NjR = new int[]{this.AlY, this.f64501wN, color};
        setLayerType(1, null);
        this.f64497eT = new Paint(1);
        this.f64498nc = BitmapFactory.decodeResource(getResources(), this.f64499tN);
        this.YoT = new PorterDuffXfermode(this.f64495GA);
    }

    public void YFl(int i3) {
        this.f64494EH.add(new YFl(i3));
        postInvalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.f64498nc, this.YFl, this.f64496Sg, this.f64497eT);
        canvas.save();
        Iterator<YFl> it = this.f64494EH.iterator();
        while (it.hasNext()) {
            YFl next = it.next();
            this.pDU = new LinearGradient(next.f64502Sg, 0.0f, next.f64502Sg + this.qsH, this.DSW, this.NjR, (float[]) null, Shader.TileMode.CLAMP);
            this.f64497eT.setColor(-1);
            this.f64497eT.setShader(this.pDU);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f64497eT);
            this.f64497eT.setShader(null);
            next.YFl();
            if (next.f64502Sg > getWidth()) {
                it.remove();
            }
        }
        this.f64497eT.setXfermode(this.YoT);
        canvas.drawBitmap(this.f64498nc, this.YFl, this.f64496Sg, this.f64497eT);
        this.f64497eT.setXfermode(null);
        canvas.restore();
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (this.f64498nc == null) {
            return;
        }
        this.YFl = new Rect(0, 0, this.f64498nc.getWidth(), this.f64498nc.getHeight());
        this.f64496Sg = new Rect(0, 0, getWidth(), getHeight());
    }
}
