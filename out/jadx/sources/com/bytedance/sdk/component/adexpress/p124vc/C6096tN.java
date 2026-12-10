package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.AlY.NjR;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.utils.UZM;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.tN */
/* JADX INFO: loaded from: classes9.dex */
public class C6096tN extends FrameLayout {
    private TextView AlY;

    /* JADX INFO: renamed from: Sg */
    private ImageView f64538Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private ImageView f64539tN;

    /* JADX INFO: renamed from: vc */
    private AnimatorSet f64540vc;

    /* JADX INFO: renamed from: wN */
    private C6089lG f64541wN;

    public C6096tN(Context context) {
        super(context);
        this.f64540vc = new AnimatorSet();
        this.YFl = context;
        m57388wN();
        m57387vc();
    }

    /* JADX INFO: renamed from: vc */
    private void m57387vc() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f64539tN, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setRepeatMode(2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f64539tN, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f64540vc.setDuration(800L);
        this.f64540vc.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: wN */
    private void m57388wN() {
        FrameLayout frameLayout = new FrameLayout(this.YFl);
        this.f64541wN = new C6089lG(this.YFl);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 95.0f), (int) qsH.YFl(this.YFl, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(this.f64541wN, layoutParams);
        this.f64538Sg = new ImageView(this.YFl);
        int iYFl = UZM.YFl(this.YFl, 60.0f);
        this.f64538Sg.setImageDrawable(NjR.YFl(1, null, null, new int[]{iYFl, iYFl}, Integer.valueOf(UZM.YFl(this.YFl, 1.0f)), Integer.valueOf(Color.parseColor("#80FFFFFF"))));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 75.0f), (int) qsH.YFl(this.YFl, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(this.f64538Sg, layoutParams2);
        this.f64539tN = new ImageView(this.YFl);
        int iYFl2 = UZM.YFl(this.YFl, 50.0f);
        this.f64539tN.setImageDrawable(NjR.YFl(1, Integer.valueOf(Color.parseColor("#80FFFFFF")), null, new int[]{iYFl2, iYFl2}, null, null));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 63.0f), (int) qsH.YFl(this.YFl, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView(this.f64539tN, layoutParams3);
        addView(frameLayout);
        TextView textView = new TextView(this.YFl);
        this.AlY = textView;
        textView.setTextColor(-1);
        this.AlY.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        addView(this.AlY, layoutParams4);
    }

    public void AlY() {
        this.f64541wN.m57376Sg();
        this.f64541wN.m57377tN();
    }

    /* JADX INFO: renamed from: Sg */
    public void m57389Sg() {
        this.f64540vc.cancel();
    }

    public void YFl() {
        this.f64540vc.start();
    }

    public void setGuideText(String str) {
        this.AlY.setText(str);
    }

    /* JADX INFO: renamed from: tN */
    public void m57390tN() {
        this.f64541wN.YFl();
    }
}
