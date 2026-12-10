package com.bytedance.adsdk.ugeno.NjR.p102wN;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.DSW.AlY;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import com.bytedance.adsdk.ugeno.InterfaceC5887tN;

/* JADX INFO: loaded from: classes11.dex */
public class YFl extends FrameLayout {
    private float AlY;
    private Context DSW;

    /* JADX INFO: renamed from: Sg */
    private float f63495Sg;
    private float YFl;
    private InterfaceC5887tN qsH;

    /* JADX INFO: renamed from: tN */
    private double f63496tN;

    /* JADX INFO: renamed from: vc */
    private LinearLayout f63497vc;

    /* JADX INFO: renamed from: wN */
    private LinearLayout f63498wN;

    public YFl(Context context) {
        super(context);
        this.DSW = context;
        this.f63498wN = new LinearLayout(context);
        this.f63497vc = new LinearLayout(context);
        this.f63498wN.setOrientation(0);
        this.f63498wN.setGravity(8388611);
        this.f63497vc.setOrientation(0);
        this.f63497vc.setGravity(8388611);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.YFl, (int) this.f63495Sg);
        float f3 = this.AlY;
        layoutParams.leftMargin = (int) f3;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f3;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public void YFl(double d3, int i3, int i4, float f3, int i5) {
        removeAllViews();
        this.f63498wN.removeAllViews();
        this.f63497vc.removeAllViews();
        this.YFl = (int) qsH.YFl(this.DSW, f3);
        this.f63495Sg = (int) qsH.YFl(this.DSW, f3);
        this.f63496tN = d3;
        this.AlY = i5;
        for (int i6 = 0; i6 < 5; i6++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setImageResource(AlY.YFl(this.DSW, "tt_ugen_rating_star"));
            starImageView.setColorFilter(i3, PorterDuff.Mode.SRC_IN);
            this.f63497vc.addView(starImageView);
        }
        for (int i7 = 0; i7 < 5; i7++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageResource(AlY.YFl(this.DSW, "tt_ugen_rating_star"));
            starImageView2.setColorFilter(i4);
            this.f63498wN.addView(starImageView2);
        }
        addView(this.f63498wN);
        addView(this.f63497vc);
        requestLayout();
    }

    public void YFl(InterfaceC5887tN interfaceC5887tN) {
        this.qsH = interfaceC5887tN;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC5887tN interfaceC5887tN = this.qsH;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.DSW();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC5887tN interfaceC5887tN = this.qsH;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.qsH();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        InterfaceC5887tN interfaceC5887tN = this.qsH;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.YFl(i3, i4, i5, i6);
        }
        super.onLayout(z2, i3, i4, i5, i6);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        InterfaceC5887tN interfaceC5887tN = this.qsH;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.YFl(i3, i4);
        }
        super.onMeasure(i3, i4);
        this.f63498wN.measure(i3, i4);
        double dFloor = Math.floor(this.f63496tN);
        float f3 = this.AlY;
        float f4 = this.YFl;
        this.f63497vc.measure(View.MeasureSpec.makeMeasureSpec((int) ((((double) (f3 + f3 + f4)) * dFloor) + ((double) f3) + ((this.f63496tN - dFloor) * ((double) f4))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f63498wN.getMeasuredHeight(), 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        InterfaceC5887tN interfaceC5887tN = this.qsH;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56527Sg(i3, i4, i5, i6);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }
}
