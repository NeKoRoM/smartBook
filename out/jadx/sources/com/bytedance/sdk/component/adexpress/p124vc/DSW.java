package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.p123tN.YFl;

/* JADX INFO: loaded from: classes9.dex */
public class DSW extends C6078Ne {

    /* JADX INFO: renamed from: Sg */
    private View f64447Sg;
    private TextView YFl;

    /* JADX INFO: renamed from: tN */
    private AnimatorSet f64448tN;

    public DSW(Context context) {
        super(context);
        this.f64448tN = new AnimatorSet();
        m57352Sg(context);
    }

    private void AlY() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f64447Sg, "translationY", 0.0f, qsH.YFl(getContext(), -3.0f));
        objectAnimatorOfFloat.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f64447Sg, "alpha", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f64448tN.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.f64448tN.setDuration(1000L);
        this.f64448tN.start();
    }

    /* JADX INFO: renamed from: Sg */
    private void m57352Sg(Context context) {
        View viewYFl = YFl.YFl(context);
        this.f64447Sg = viewYFl;
        addView(viewYFl);
        setClipChildren(false);
        this.YFl = (TextView) findViewById(2097610748);
    }

    @Override // com.bytedance.sdk.component.adexpress.p124vc.C6078Ne
    /* JADX INFO: renamed from: Sg */
    public void mo57353Sg() {
        this.f64448tN.cancel();
    }

    @Override // com.bytedance.sdk.component.adexpress.p124vc.C6078Ne
    public void YFl() {
        AlY();
    }

    @Override // com.bytedance.sdk.component.adexpress.p124vc.C6078Ne
    protected void YFl(Context context) {
    }

    public void setButtonText(String str) {
        if (this.YFl == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.YFl.setText(str);
    }
}
