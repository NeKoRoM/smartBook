package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p123tN.YFl;

/* JADX INFO: loaded from: classes13.dex */
public class qsH extends C6078Ne {
    private ImageView AlY;

    /* JADX INFO: renamed from: Sg */
    private ImageView f64530Sg;
    private TextView YFl;

    /* JADX INFO: renamed from: tN */
    private ImageView f64531tN;

    /* JADX INFO: renamed from: vc */
    private AnimatorSet f64532vc;

    /* JADX INFO: renamed from: wN */
    private int f64533wN;

    public qsH(Context context) {
        super(context);
        this.f64532vc = new AnimatorSet();
        m57382Sg(context);
    }

    private void AlY() {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.setDuration(2000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.start();
    }

    /* JADX INFO: renamed from: Sg */
    private void m57382Sg(Context context) {
        addView(YFl.m57346Sg(context));
        this.f64530Sg = (ImageView) findViewById(2097610751);
        this.f64531tN = (ImageView) findViewById(2097610750);
        this.AlY = (ImageView) findViewById(2097610749);
        this.YFl = (TextView) findViewById(2097610748);
    }

    @Override // com.bytedance.sdk.component.adexpress.p124vc.C6078Ne
    /* JADX INFO: renamed from: Sg */
    public void mo57353Sg() {
        this.f64532vc.cancel();
    }

    @Override // com.bytedance.sdk.component.adexpress.p124vc.C6078Ne
    public void YFl() {
        AlY();
    }

    @Override // com.bytedance.sdk.component.adexpress.p124vc.C6078Ne
    protected void YFl(Context context) {
    }

    public float getAlphaColor() {
        return this.f64533wN;
    }

    public void setAlphaColor(int i3) {
        if (i3 < 0 || i3 > 60) {
            return;
        }
        int i4 = i3 + 195;
        ImageView imageView = this.AlY;
        int iRgb = Color.rgb(i4, i4, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(iRgb, mode);
        int i5 = ((i3 + 20) % 60) + 195;
        this.f64531tN.setColorFilter(Color.rgb(i5, i5, i5), mode);
        int i6 = ((i3 + 40) % 60) + 195;
        this.f64530Sg.setColorFilter(Color.rgb(i6, i6, i6), mode);
    }

    public void setButtonText(String str) {
        if (this.YFl == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.YFl.setText(str);
    }
}
