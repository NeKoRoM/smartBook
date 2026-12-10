package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.wN */
/* JADX INFO: loaded from: classes.dex */
public class C6098wN extends FrameLayout {

    /* JADX INFO: renamed from: Sg */
    private AnimatorSet f64542Sg;
    private ImageView YFl;

    public C6098wN(Context context) {
        super(context);
        m57391tN();
        AlY();
    }

    private void AlY() {
        this.f64542Sg = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.YFl, "scaleX", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.YFl, "scaleY", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(2000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f64542Sg.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: tN */
    private void m57391tN() {
        ImageView imageView = new ImageView(getContext());
        this.YFl = imageView;
        imageView.setImageResource(C6133qO.AlY(getContext(), "tt_white_hand"));
        int iYFl = (int) qsH.YFl(getContext(), 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iYFl, iYFl);
        layoutParams.gravity = 17;
        addView(this.YFl, layoutParams);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57392Sg() {
        AnimatorSet animatorSet = this.f64542Sg;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void YFl() {
        AnimatorSet animatorSet = this.f64542Sg;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }
}
