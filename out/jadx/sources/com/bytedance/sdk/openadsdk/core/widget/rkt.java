package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes11.dex */
public class rkt extends View {
    private Drawable AlY;

    /* JADX INFO: renamed from: Sg */
    private final boolean f67145Sg;
    private final Path YFl;

    /* JADX INFO: renamed from: tN */
    private int f67146tN;

    /* JADX INFO: renamed from: vc */
    private float f67147vc;

    /* JADX INFO: renamed from: wN */
    private Drawable f67148wN;

    public rkt(Context context) {
        this(context, false);
    }

    public rkt(Context context, boolean z2) {
        super(context);
        this.YFl = new Path();
        this.f67145Sg = z2;
        YFl();
    }

    /* JADX INFO: renamed from: Sg */
    private void m59787Sg() {
        int width = getWidth();
        int height = getHeight();
        if (this.f67147vc <= 0.0f || width <= 0 || height <= 0) {
            return;
        }
        this.YFl.reset();
        this.YFl.addRect(new RectF(0.0f, 0.0f, width * this.f67147vc, height), Path.Direction.CCW);
    }

    private void YFl() {
        Context context = getContext();
        this.AlY = C6133qO.m57505tN(context, this.f67145Sg ? "tt_star_thick_dark" : "tt_star_thick");
        this.f67148wN = C6133qO.m57505tN(context, "tt_star");
    }

    public void YFl(double d3, int i3) {
        int iYFl = (int) C6957GS.YFl(getContext(), i3, false);
        this.f67146tN = iYFl;
        this.AlY.setBounds(0, 0, iYFl, iYFl);
        Drawable drawable = this.f67148wN;
        int i4 = this.f67146tN;
        drawable.setBounds(0, 0, i4, i4);
        this.f67147vc = ((float) d3) / 5.0f;
        m59787Sg();
        requestLayout();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f67146tN <= 0) {
            return;
        }
        int iSave = canvas.save();
        for (int i3 = 0; i3 < 5; i3++) {
            this.AlY.draw(canvas);
            canvas.translate(this.f67146tN, 0.0f);
        }
        canvas.restoreToCount(iSave);
        canvas.clipPath(this.YFl);
        for (int i4 = 0; i4 < 5; i4++) {
            this.f67148wN.draw(canvas);
            canvas.translate(this.f67146tN, 0.0f);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f67146tN * 5, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f67146tN, 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        m59787Sg();
    }
}
