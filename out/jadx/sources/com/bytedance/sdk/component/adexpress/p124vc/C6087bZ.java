package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.p122wN.C6070eT;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.bZ */
/* JADX INFO: loaded from: classes5.dex */
public class C6087bZ extends FrameLayout {
    private static final int NjR = (C6070eT.m57344Sg("", 0.0f, true)[1] / 2) + 1;

    /* JADX INFO: renamed from: nc */
    private static final int f64503nc = (C6070eT.m57344Sg("", 0.0f, true)[1] / 2) + 3;
    private float AlY;
    private double DSW;

    /* JADX INFO: renamed from: Sg */
    LinearLayout f64504Sg;
    LinearLayout YFl;
    private float qsH;

    /* JADX INFO: renamed from: tN */
    private float f64505tN;

    /* JADX INFO: renamed from: vc */
    private Drawable f64506vc;

    /* JADX INFO: renamed from: wN */
    private Drawable f64507wN;

    public C6087bZ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.YFl = new LinearLayout(getContext());
        this.f64504Sg = new LinearLayout(getContext());
        this.YFl.setOrientation(0);
        this.YFl.setGravity(8388611);
        this.f64504Sg.setOrientation(0);
        this.f64504Sg.setGravity(8388611);
        this.f64507wN = C6133qO.m57505tN(context, "tt_star_thick");
        this.f64506vc = C6133qO.m57505tN(context, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.f64505tN, (int) this.AlY));
        imageView.setPadding(1, NjR, 1, f64503nc);
        return imageView;
    }

    public void YFl(double d3, int i3, int i4, int i5) {
        float f3 = i4;
        this.f64505tN = (int) qsH.m56896tN(getContext(), f3);
        this.AlY = (int) qsH.m56896tN(getContext(), f3);
        this.DSW = d3;
        this.qsH = i5;
        removeAllViews();
        for (int i6 = 0; i6 < 5; i6++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i3, PorterDuff.Mode.SRC_IN);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.f64504Sg.addView(starImageView);
        }
        for (int i7 = 0; i7 < 5; i7++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.YFl.addView(starImageView2);
        }
        addView(this.YFl);
        addView(this.f64504Sg);
        requestLayout();
    }

    public Drawable getStarEmptyDrawable() {
        return this.f64507wN;
    }

    public Drawable getStarFillDrawable() {
        return this.f64506vc;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        this.YFl.measure(i3, i4);
        double d3 = this.DSW;
        float f3 = this.f64505tN;
        this.f64504Sg.measure(View.MeasureSpec.makeMeasureSpec((int) (((double) ((((int) d3) * f3) + 1.0f)) + (((double) (f3 - 2.0f)) * (d3 - ((double) ((int) d3))))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.YFl.getMeasuredHeight(), 1073741824));
        if (this.qsH > 0.0f) {
            LinearLayout linearLayout = this.YFl;
            linearLayout.setPadding(0, ((int) (linearLayout.getMeasuredHeight() - this.qsH)) / 2, 0, 0);
            this.f64504Sg.setPadding(0, ((int) (this.YFl.getMeasuredHeight() - this.qsH)) / 2, 0, 0);
        }
    }
}
