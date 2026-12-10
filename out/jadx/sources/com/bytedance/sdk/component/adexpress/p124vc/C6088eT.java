package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p123tN.YFl;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.eT */
/* JADX INFO: loaded from: classes11.dex */
public class C6088eT extends FrameLayout {
    private final RotateAnimation AlY;

    /* JADX INFO: renamed from: Sg */
    private final ImageView f64508Sg;
    private final TextView YFl;

    /* JADX INFO: renamed from: tN */
    private final YoT f64509tN;

    public C6088eT(Context context) {
        super(context);
        addView(YFl.AlY(context));
        this.YFl = (TextView) findViewById(2097610742);
        this.f64508Sg = (ImageView) findViewById(2097610745);
        this.f64509tN = (YoT) findViewById(2097610744);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        this.AlY = rotateAnimation;
        rotateAnimation.setDuration(300L);
        rotateAnimation.setRepeatMode(2);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable getHaloAnimation() {
        return new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.eT.1
            @Override // java.lang.Runnable
            public void run() {
                C6088eT.this.f64508Sg.startAnimation(C6088eT.this.AlY);
                C6088eT.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.eT.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C6088eT.this.f64509tN.YFl(4);
                    }
                }, 100L);
                C6088eT.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.eT.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C6088eT.this.f64509tN.YFl(4);
                    }
                }, 300L);
                C6088eT c6088eT = C6088eT.this;
                c6088eT.postDelayed(c6088eT.getHaloAnimation(), 1200L);
            }
        };
    }

    /* JADX INFO: renamed from: Sg */
    public void m57375Sg() {
        this.AlY.cancel();
    }

    public void YFl() {
        postDelayed(getHaloAnimation(), 300L);
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "Slide or click to jump to the details page or third-party application";
        }
        TextView textView = this.YFl;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
