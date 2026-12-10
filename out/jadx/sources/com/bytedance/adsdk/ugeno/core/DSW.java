package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class DSW {
    private View AlY;
    private String DSW;

    /* JADX INFO: renamed from: Sg */
    private YFl f63612Sg;
    Paint YFl;

    /* JADX INFO: renamed from: tN */
    private AnimatorSet f63613tN = new AnimatorSet();

    /* JADX INFO: renamed from: vc */
    private int f63614vc;

    /* JADX INFO: renamed from: wN */
    private int f63615wN;

    public DSW(View view, YFl yFl) {
        this.AlY = view;
        this.f63612Sg = yFl;
        Paint paint = new Paint();
        this.YFl = paint;
        paint.setAntiAlias(true);
    }

    /* JADX INFO: renamed from: Sg */
    public void m56569Sg() {
        AnimatorSet animatorSet = this.f63613tN;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void YFl() {
        ArrayList arrayList = new ArrayList();
        List<YFl.C28266YFl> listM56578tN = this.f63612Sg.m56578tN();
        if (listM56578tN == null || listM56578tN.size() <= 0) {
            return;
        }
        for (YFl.C28266YFl c28266YFl : listM56578tN) {
            if (c28266YFl != null) {
                ObjectAnimator objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(c28266YFl.YFl());
                if (TextUtils.equals(c28266YFl.m56590wN(), "translateX")) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(c28266YFl.m56590wN(), "translateY")) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(c28266YFl.m56590wN());
                }
                objectAnimator.setStartDelay(c28266YFl.AlY());
                objectAnimator.setTarget(this.AlY);
                if (TextUtils.equals(c28266YFl.m56590wN(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    objectAnimator.setIntValues((int) c28266YFl.m56589vc(), (int) c28266YFl.DSW());
                    Log.d("UGenAnimation", "playAnimation: from = " + c28266YFl.m56589vc() + "; to=" + c28266YFl.DSW());
                } else {
                    objectAnimator.setFloatValues(c28266YFl.m56589vc(), c28266YFl.DSW());
                }
                int iM56575Sg = (int) this.f63612Sg.m56575Sg();
                if (iM56575Sg != 0) {
                    objectAnimator.setRepeatCount(iM56575Sg);
                } else {
                    objectAnimator.setRepeatCount((int) c28266YFl.m56581Sg());
                }
                if (TextUtils.equals(c28266YFl.m56590wN(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String strM56579vc = this.f63612Sg.m56579vc();
                if (TextUtils.isEmpty(strM56579vc)) {
                    strM56579vc = c28266YFl.m56586tN();
                }
                if (TextUtils.equals(strM56579vc, "reverse")) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (c28266YFl.qsH() != null && c28266YFl.qsH().length > 0) {
                    objectAnimator.setFloatValues(c28266YFl.qsH());
                }
                if (TextUtils.equals(c28266YFl.m56590wN(), "rotationX")) {
                    this.AlY.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.DSW.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DSW.this.AlY.setPivotX(DSW.this.AlY.getWidth() / 2.0f);
                            DSW.this.AlY.setPivotY(DSW.this.AlY.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(c28266YFl.m56590wN(), "ripple")) {
                    this.DSW = c28266YFl.m56585nc();
                }
                String strNjR = c28266YFl.NjR();
                strNjR.hashCode();
                switch (strNjR) {
                    case "accelerate":
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case "decelerate":
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case "linear":
                    case "standard":
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case "accelerateDecelerate":
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.f63612Sg.AlY() != 0) {
            this.f63613tN.setDuration(this.f63612Sg.AlY());
        }
        this.f63613tN.setStartDelay(this.f63612Sg.m56580wN());
        if (TextUtils.equals(this.f63612Sg.YFl(), "sequentially")) {
            this.f63613tN.playSequentially(arrayList);
        } else {
            this.f63613tN.playTogether(arrayList);
        }
        this.f63613tN.start();
    }

    public void YFl(int i3, int i4) {
        this.f63615wN = i3 / 2;
        this.f63614vc = i4 / 2;
    }

    public void YFl(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() == 0.0f || TextUtils.isEmpty(this.DSW)) {
                return;
            }
            this.YFl.setColor(com.bytedance.adsdk.ugeno.DSW.YFl.YFl(this.DSW));
            this.YFl.setAlpha(90);
            ((ViewGroup) this.AlY.getParent()).setClipChildren(true);
            int i3 = this.f63615wN;
            int i4 = this.f63614vc;
            canvas.drawCircle(i3, i4, Math.min(i3, i4) * 2 * iAnimation.getRipple(), this.YFl);
        } catch (Throwable th) {
            Log.d("UGenAnimation", "ripple animation error " + th.getMessage());
        }
    }
}
