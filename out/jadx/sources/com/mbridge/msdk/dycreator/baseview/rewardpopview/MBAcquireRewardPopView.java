package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class MBAcquireRewardPopView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private final String f122437a;

    /* JADX INFO: renamed from: b */
    private AcquireRewardPopViewParameters f122438b;

    /* JADX INFO: renamed from: c */
    private AnimationSet f122439c;

    /* JADX INFO: renamed from: d */
    private float f122440d;

    /* JADX INFO: renamed from: e */
    private float f122441e;

    /* JADX INFO: renamed from: f */
    private float f122442f;

    /* JADX INFO: renamed from: g */
    private float f122443g;

    /* JADX INFO: renamed from: h */
    private int f122444h;

    /* JADX INFO: renamed from: i */
    private boolean f122445i;

    /* JADX INFO: renamed from: j */
    private boolean f122446j;

    /* JADX INFO: renamed from: k */
    private TextView f122447k;

    /* JADX INFO: renamed from: l */
    private final View.OnClickListener f122448l;

    /* JADX INFO: renamed from: m */
    private Runnable f122449m;

    /* JADX INFO: renamed from: n */
    private Runnable f122450n;

    /* JADX INFO: renamed from: o */
    private View.OnTouchListener f122451o;

    /* JADX INFO: renamed from: p */
    private final View.OnClickListener f122452p;

    /* JADX INFO: renamed from: q */
    private final View.OnClickListener f122453q;

    public MBAcquireRewardPopView(Context context) {
        super(context);
        this.f122437a = "MBAcquireRewardPopView";
        this.f122440d = 0.0f;
        this.f122441e = 0.0f;
        this.f122442f = 0.0f;
        this.f122443g = 0.0f;
        this.f122448l = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f122449m);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean zContains = MBAcquireRewardPopView.this.f122438b.rightAnswerList.contains(str);
                MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                View viewM111773e = zContains ? MBAcquireRewardPopView.m111773e(mBAcquireRewardPopView2) : MBAcquireRewardPopView.m111774f(mBAcquireRewardPopView2);
                View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    MBAcquireRewardPopView.m111764a(MBAcquireRewardPopView.this, childAt, viewM111773e);
                }
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    if (zContains) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f122438b.reduceTime);
                    } else {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_WRONG_ANSWER);
                    }
                }
                MBAcquireRewardPopView mBAcquireRewardPopView3 = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView3.postDelayed(mBAcquireRewardPopView3.f122450n, 2000L);
            }
        };
        this.f122449m = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.6
            @Override // java.lang.Runnable
            public void run() {
                if (MBAcquireRewardPopView.this.f122444h > 0) {
                    MBAcquireRewardPopView.m111777i(MBAcquireRewardPopView.this);
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.postDelayed(mBAcquireRewardPopView.f122449m, 1000L);
                } else {
                    if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_AUTO_DISMISS);
                    }
                    MBAcquireRewardPopView.this.f122445i = false;
                    MBAcquireRewardPopView.this.setVisibility(8);
                    MBAcquireRewardPopView.this.removeAllViews();
                }
            }
        };
        this.f122450n = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        MBAcquireRewardPopView.this.f122445i = false;
                        MBAcquireRewardPopView.this.setVisibility(8);
                        MBAcquireRewardPopView.this.removeAllViews();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                MBAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.f122451o = new View.OnTouchListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    MBAcquireRewardPopView.this.f122440d = motionEvent.getX();
                    MBAcquireRewardPopView.this.f122441e = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        MBAcquireRewardPopView.this.f122442f = motionEvent.getX();
                        MBAcquireRewardPopView.this.f122443g = motionEvent.getY();
                    }
                } else if (MBAcquireRewardPopView.this.f122442f <= MBAcquireRewardPopView.this.f122440d || Math.abs(MBAcquireRewardPopView.this.f122442f - MBAcquireRewardPopView.this.f122440d) <= 50.0f || Math.abs(MBAcquireRewardPopView.this.f122443g - MBAcquireRewardPopView.this.f122441e) >= 100.0f) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f122440d, MBAcquireRewardPopView.this.f122441e);
                } else {
                    if (MBAcquireRewardPopView.this.f122446j) {
                        return false;
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f122449m);
                    MBAcquireRewardPopView.this.f122446j = true;
                    View viewM111773e = MBAcquireRewardPopView.m111773e(MBAcquireRewardPopView.this);
                    View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        MBAcquireRewardPopView.m111764a(MBAcquireRewardPopView.this, childAt, viewM111773e);
                    }
                    if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f122438b.reduceTime);
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView2.postDelayed(mBAcquireRewardPopView2.f122450n, 2000L);
                }
                return false;
            }
        };
        this.f122452p = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f122440d, MBAcquireRewardPopView.this.f122441e);
                }
            }
        };
        this.f122453q = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_CLOSE);
                }
                MBAcquireRewardPopView.this.f122445i = false;
                MBAcquireRewardPopView.this.setVisibility(8);
                MBAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    public MBAcquireRewardPopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f122437a = "MBAcquireRewardPopView";
        this.f122440d = 0.0f;
        this.f122441e = 0.0f;
        this.f122442f = 0.0f;
        this.f122443g = 0.0f;
        this.f122448l = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f122449m);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean zContains = MBAcquireRewardPopView.this.f122438b.rightAnswerList.contains(str);
                MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                View viewM111773e = zContains ? MBAcquireRewardPopView.m111773e(mBAcquireRewardPopView2) : MBAcquireRewardPopView.m111774f(mBAcquireRewardPopView2);
                View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    MBAcquireRewardPopView.m111764a(MBAcquireRewardPopView.this, childAt, viewM111773e);
                }
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    if (zContains) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f122438b.reduceTime);
                    } else {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_WRONG_ANSWER);
                    }
                }
                MBAcquireRewardPopView mBAcquireRewardPopView3 = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView3.postDelayed(mBAcquireRewardPopView3.f122450n, 2000L);
            }
        };
        this.f122449m = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.6
            @Override // java.lang.Runnable
            public void run() {
                if (MBAcquireRewardPopView.this.f122444h > 0) {
                    MBAcquireRewardPopView.m111777i(MBAcquireRewardPopView.this);
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.postDelayed(mBAcquireRewardPopView.f122449m, 1000L);
                } else {
                    if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_AUTO_DISMISS);
                    }
                    MBAcquireRewardPopView.this.f122445i = false;
                    MBAcquireRewardPopView.this.setVisibility(8);
                    MBAcquireRewardPopView.this.removeAllViews();
                }
            }
        };
        this.f122450n = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        MBAcquireRewardPopView.this.f122445i = false;
                        MBAcquireRewardPopView.this.setVisibility(8);
                        MBAcquireRewardPopView.this.removeAllViews();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                MBAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.f122451o = new View.OnTouchListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    MBAcquireRewardPopView.this.f122440d = motionEvent.getX();
                    MBAcquireRewardPopView.this.f122441e = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        MBAcquireRewardPopView.this.f122442f = motionEvent.getX();
                        MBAcquireRewardPopView.this.f122443g = motionEvent.getY();
                    }
                } else if (MBAcquireRewardPopView.this.f122442f <= MBAcquireRewardPopView.this.f122440d || Math.abs(MBAcquireRewardPopView.this.f122442f - MBAcquireRewardPopView.this.f122440d) <= 50.0f || Math.abs(MBAcquireRewardPopView.this.f122443g - MBAcquireRewardPopView.this.f122441e) >= 100.0f) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f122440d, MBAcquireRewardPopView.this.f122441e);
                } else {
                    if (MBAcquireRewardPopView.this.f122446j) {
                        return false;
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f122449m);
                    MBAcquireRewardPopView.this.f122446j = true;
                    View viewM111773e = MBAcquireRewardPopView.m111773e(MBAcquireRewardPopView.this);
                    View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        MBAcquireRewardPopView.m111764a(MBAcquireRewardPopView.this, childAt, viewM111773e);
                    }
                    if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f122438b.reduceTime);
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView2.postDelayed(mBAcquireRewardPopView2.f122450n, 2000L);
                }
                return false;
            }
        };
        this.f122452p = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f122440d, MBAcquireRewardPopView.this.f122441e);
                }
            }
        };
        this.f122453q = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_CLOSE);
                }
                MBAcquireRewardPopView.this.f122445i = false;
                MBAcquireRewardPopView.this.setVisibility(8);
                MBAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    public MBAcquireRewardPopView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122437a = "MBAcquireRewardPopView";
        this.f122440d = 0.0f;
        this.f122441e = 0.0f;
        this.f122442f = 0.0f;
        this.f122443g = 0.0f;
        this.f122448l = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f122449m);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean zContains = MBAcquireRewardPopView.this.f122438b.rightAnswerList.contains(str);
                MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                View viewM111773e = zContains ? MBAcquireRewardPopView.m111773e(mBAcquireRewardPopView2) : MBAcquireRewardPopView.m111774f(mBAcquireRewardPopView2);
                View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    MBAcquireRewardPopView.m111764a(MBAcquireRewardPopView.this, childAt, viewM111773e);
                }
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    if (zContains) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f122438b.reduceTime);
                    } else {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_WRONG_ANSWER);
                    }
                }
                MBAcquireRewardPopView mBAcquireRewardPopView3 = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView3.postDelayed(mBAcquireRewardPopView3.f122450n, 2000L);
            }
        };
        this.f122449m = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.6
            @Override // java.lang.Runnable
            public void run() {
                if (MBAcquireRewardPopView.this.f122444h > 0) {
                    MBAcquireRewardPopView.m111777i(MBAcquireRewardPopView.this);
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.postDelayed(mBAcquireRewardPopView.f122449m, 1000L);
                } else {
                    if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_AUTO_DISMISS);
                    }
                    MBAcquireRewardPopView.this.f122445i = false;
                    MBAcquireRewardPopView.this.setVisibility(8);
                    MBAcquireRewardPopView.this.removeAllViews();
                }
            }
        };
        this.f122450n = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        MBAcquireRewardPopView.this.f122445i = false;
                        MBAcquireRewardPopView.this.setVisibility(8);
                        MBAcquireRewardPopView.this.removeAllViews();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                MBAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.f122451o = new View.OnTouchListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    MBAcquireRewardPopView.this.f122440d = motionEvent.getX();
                    MBAcquireRewardPopView.this.f122441e = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        MBAcquireRewardPopView.this.f122442f = motionEvent.getX();
                        MBAcquireRewardPopView.this.f122443g = motionEvent.getY();
                    }
                } else if (MBAcquireRewardPopView.this.f122442f <= MBAcquireRewardPopView.this.f122440d || Math.abs(MBAcquireRewardPopView.this.f122442f - MBAcquireRewardPopView.this.f122440d) <= 50.0f || Math.abs(MBAcquireRewardPopView.this.f122443g - MBAcquireRewardPopView.this.f122441e) >= 100.0f) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f122440d, MBAcquireRewardPopView.this.f122441e);
                } else {
                    if (MBAcquireRewardPopView.this.f122446j) {
                        return false;
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f122449m);
                    MBAcquireRewardPopView.this.f122446j = true;
                    View viewM111773e = MBAcquireRewardPopView.m111773e(MBAcquireRewardPopView.this);
                    View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        MBAcquireRewardPopView.m111764a(MBAcquireRewardPopView.this, childAt, viewM111773e);
                    }
                    if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f122438b.reduceTime);
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView2.postDelayed(mBAcquireRewardPopView2.f122450n, 2000L);
                }
                return false;
            }
        };
        this.f122452p = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f122440d, MBAcquireRewardPopView.this.f122441e);
                }
            }
        };
        this.f122453q = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_CLOSE);
                }
                MBAcquireRewardPopView.this.f122445i = false;
                MBAcquireRewardPopView.this.setVisibility(8);
                MBAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    @RequiresApi
    public MBAcquireRewardPopView(Context context, @Nullable AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.f122437a = "MBAcquireRewardPopView";
        this.f122440d = 0.0f;
        this.f122441e = 0.0f;
        this.f122442f = 0.0f;
        this.f122443g = 0.0f;
        this.f122448l = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f122449m);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean zContains = MBAcquireRewardPopView.this.f122438b.rightAnswerList.contains(str);
                MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                View viewM111773e = zContains ? MBAcquireRewardPopView.m111773e(mBAcquireRewardPopView2) : MBAcquireRewardPopView.m111774f(mBAcquireRewardPopView2);
                View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    MBAcquireRewardPopView.m111764a(MBAcquireRewardPopView.this, childAt, viewM111773e);
                }
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    if (zContains) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f122438b.reduceTime);
                    } else {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_WRONG_ANSWER);
                    }
                }
                MBAcquireRewardPopView mBAcquireRewardPopView3 = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView3.postDelayed(mBAcquireRewardPopView3.f122450n, 2000L);
            }
        };
        this.f122449m = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.6
            @Override // java.lang.Runnable
            public void run() {
                if (MBAcquireRewardPopView.this.f122444h > 0) {
                    MBAcquireRewardPopView.m111777i(MBAcquireRewardPopView.this);
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.postDelayed(mBAcquireRewardPopView.f122449m, 1000L);
                } else {
                    if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_AUTO_DISMISS);
                    }
                    MBAcquireRewardPopView.this.f122445i = false;
                    MBAcquireRewardPopView.this.setVisibility(8);
                    MBAcquireRewardPopView.this.removeAllViews();
                }
            }
        };
        this.f122450n = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        MBAcquireRewardPopView.this.f122445i = false;
                        MBAcquireRewardPopView.this.setVisibility(8);
                        MBAcquireRewardPopView.this.removeAllViews();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                MBAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.f122451o = new View.OnTouchListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    MBAcquireRewardPopView.this.f122440d = motionEvent.getX();
                    MBAcquireRewardPopView.this.f122441e = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        MBAcquireRewardPopView.this.f122442f = motionEvent.getX();
                        MBAcquireRewardPopView.this.f122443g = motionEvent.getY();
                    }
                } else if (MBAcquireRewardPopView.this.f122442f <= MBAcquireRewardPopView.this.f122440d || Math.abs(MBAcquireRewardPopView.this.f122442f - MBAcquireRewardPopView.this.f122440d) <= 50.0f || Math.abs(MBAcquireRewardPopView.this.f122443g - MBAcquireRewardPopView.this.f122441e) >= 100.0f) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f122440d, MBAcquireRewardPopView.this.f122441e);
                } else {
                    if (MBAcquireRewardPopView.this.f122446j) {
                        return false;
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f122449m);
                    MBAcquireRewardPopView.this.f122446j = true;
                    View viewM111773e = MBAcquireRewardPopView.m111773e(MBAcquireRewardPopView.this);
                    View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        MBAcquireRewardPopView.m111764a(MBAcquireRewardPopView.this, childAt, viewM111773e);
                    }
                    if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f122438b.reduceTime);
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView2.postDelayed(mBAcquireRewardPopView2.f122450n, 2000L);
                }
                return false;
            }
        };
        this.f122452p = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f122440d, MBAcquireRewardPopView.this.f122441e);
                }
            }
        };
        this.f122453q = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f122438b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f122438b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_CLOSE);
                }
                MBAcquireRewardPopView.this.f122445i = false;
                MBAcquireRewardPopView.this.setVisibility(8);
                MBAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private GradientDrawable m111760a(int[] iArr, GradientDrawable.Orientation orientation) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(iArr);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: a */
    private View m111761a(ArrayList<String> arrayList) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C16494ak.m113019a(getContext(), 290.0f), -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setClickable(true);
        AcquireRewardPopViewParameters acquireRewardPopViewParameters = this.f122438b;
        int i3 = acquireRewardPopViewParameters.viewBackLayerTopColor;
        int i4 = acquireRewardPopViewParameters.viewBackLayerBottomColor;
        int i5 = acquireRewardPopViewParameters.viewForegroundTopColor;
        int i6 = acquireRewardPopViewParameters.viewForegroundBottomColor;
        int[] iArr = {i3, i4};
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        GradientDrawable gradientDrawableM111760a = m111760a(iArr, orientation);
        gradientDrawableM111760a.setCornerRadius(C16494ak.m113019a(getContext(), 12.0f));
        GradientDrawable gradientDrawableM111760a2 = m111760a(new int[]{i5, i6}, orientation);
        gradientDrawableM111760a2.setCornerRadius(C16494ak.m113019a(getContext(), 12.0f));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawableM111760a, gradientDrawableM111760a2});
        layerDrawable.setLayerInset(1, 5, 5, 5, 5);
        linearLayout.setBackground(layerDrawable);
        ImageView imageView = new ImageView(getContext());
        int iM113019a = C16494ak.m113019a(getContext(), 20.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iM113019a, iM113019a);
        layoutParams2.gravity = 8388613;
        layoutParams2.setMargins(0, 13, 13, 0);
        imageView.setLayoutParams(layoutParams2);
        imageView.setImageResource(getResources().getIdentifier("mbridge_reward_popview_close", "drawable", C16315c.m112030m().m111993g()));
        imageView.setOnClickListener(this.f122453q);
        linearLayout.addView(imageView);
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        int iM113019a2 = C16494ak.m113019a(getContext(), 18.0f);
        layoutParams3.setMargins(iM113019a2, 5, iM113019a2, C16494ak.m113019a(getContext(), 12.0f));
        textView.setLayoutParams(layoutParams3);
        textView.setText(this.f122438b.title);
        textView.setTextColor(this.f122438b.titleTextColor);
        textView.setTextSize(18.0f);
        textView.setGravity(17);
        linearLayout.addView(textView);
        if (arrayList != null && arrayList.size() > 1) {
            int iM113019a3 = C16494ak.m113019a(getContext(), 8.0f);
            int iM113019a4 = C16494ak.m113019a(getContext(), 24.0f);
            int iM113019a5 = C16494ak.m113019a(getContext(), 30.0f);
            int iM113019a6 = C16494ak.m113019a(getContext(), 12.0f);
            int iM113019a7 = C16494ak.m113019a(getContext(), 40.0f);
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                boolean zContains = this.f122438b.rightAnswerList.contains(arrayList.get(i7));
                TextView textView2 = new TextView(getContext());
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams4.gravity = 1;
                layoutParams4.setMargins(iM113019a5, iM113019a6, iM113019a5, 0);
                textView2.setPadding(iM113019a4, iM113019a3, iM113019a4, iM113019a3);
                textView2.setLayoutParams(layoutParams4);
                textView2.setText(arrayList.get(i7));
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setTag(arrayList.get(i7));
                textView2.setTextSize(17.0f);
                textView2.setGravity(17);
                AcquireRewardPopViewParameters acquireRewardPopViewParameters2 = this.f122438b;
                textView2.setTextColor(zContains ? acquireRewardPopViewParameters2.buttonTextLightColor : acquireRewardPopViewParameters2.buttonTextDarkColor);
                AcquireRewardPopViewParameters acquireRewardPopViewParameters3 = this.f122438b;
                int i8 = zContains ? acquireRewardPopViewParameters3.buttonBackgroundLightColor : acquireRewardPopViewParameters3.buttonBackgroundDarkColor;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(i8);
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(iM113019a7);
                textView2.setBackground(gradientDrawable);
                textView2.setOnClickListener(this.f122448l);
                linearLayout.addView(textView2);
            }
        }
        this.f122447k = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        int iM113019a8 = C16494ak.m113019a(getContext(), 16.0f);
        int iM113019a9 = C16494ak.m113019a(getContext(), 18.0f);
        layoutParams5.setMargins(iM113019a9, iM113019a8, iM113019a9, iM113019a8);
        layoutParams5.gravity = 1;
        this.f122447k.setLayoutParams(layoutParams5);
        TextView textView3 = this.f122447k;
        AcquireRewardPopViewParameters acquireRewardPopViewParameters4 = this.f122438b;
        textView3.setText(String.format(acquireRewardPopViewParameters4.tips, Integer.valueOf(acquireRewardPopViewParameters4.reduceTime)));
        this.f122447k.setTextColor(this.f122438b.tipTextColor);
        this.f122447k.setGravity(17);
        this.f122447k.setTextSize(12.0f);
        linearLayout.addView(this.f122447k);
        return linearLayout;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111763a(MBAcquireRewardPopView mBAcquireRewardPopView, final View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.8f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(1000L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(1000L);
        AnimationSet animationSet = new AnimationSet(true);
        mBAcquireRewardPopView.f122439c = animationSet;
        animationSet.addAnimation(translateAnimation);
        mBAcquireRewardPopView.f122439c.addAnimation(alphaAnimation);
        final AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(1000L);
        alphaAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                view.startAnimation(MBAcquireRewardPopView.this.f122439c);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        mBAcquireRewardPopView.f122439c.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                view.startAnimation(alphaAnimation2);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        view.startAnimation(mBAcquireRewardPopView.f122439c);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111764a(MBAcquireRewardPopView mBAcquireRewardPopView, View view, View view2) {
        mBAcquireRewardPopView.removeView(view);
        mBAcquireRewardPopView.addView(view2);
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ View m111773e(MBAcquireRewardPopView mBAcquireRewardPopView) {
        String str;
        LinearLayout linearLayout = new LinearLayout(mBAcquireRewardPopView.getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        MBGradientAndShadowTextView.GradientAndShadowParameters gradientAndShadowParameters = new MBGradientAndShadowTextView.GradientAndShadowParameters();
        AcquireRewardPopViewParameters acquireRewardPopViewParameters = mBAcquireRewardPopView.f122438b;
        gradientAndShadowParameters.gradientStartColor = acquireRewardPopViewParameters.successTitleGradientStartColor;
        gradientAndShadowParameters.gradientEndColor = acquireRewardPopViewParameters.successTitleGradientEndColor;
        gradientAndShadowParameters.shadowColor = acquireRewardPopViewParameters.successTitleShadowColor;
        MBGradientAndShadowTextView mBGradientAndShadowTextView = new MBGradientAndShadowTextView(mBAcquireRewardPopView.getContext(), gradientAndShadowParameters);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, C16494ak.m113019a(mBAcquireRewardPopView.getContext(), 12.0f));
        layoutParams2.gravity = 1;
        mBGradientAndShadowTextView.setLayoutParams(layoutParams2);
        AcquireRewardPopViewParameters acquireRewardPopViewParameters2 = mBAcquireRewardPopView.f122438b;
        int i3 = acquireRewardPopViewParameters2.viewType;
        if (i3 == 1) {
            str = acquireRewardPopViewParameters2.successTitle;
        } else {
            str = i3 == 2 ? acquireRewardPopViewParameters2.slideSuccessTitle : "";
        }
        mBGradientAndShadowTextView.setGravity(17);
        mBGradientAndShadowTextView.setText(String.format(" %s ", str));
        linearLayout.addView(mBGradientAndShadowTextView);
        GradientDrawable gradientDrawableM111760a = mBAcquireRewardPopView.m111760a(new int[]{AcquireRewardPopViewConst.DEFAULT_COLOR_00FDB258, AcquireRewardPopViewConst.DEFAULT_COLOR_FFE39E4A, AcquireRewardPopViewConst.DEFAULT_COLOR_FFE39E4A, AcquireRewardPopViewConst.DEFAULT_COLOR_00F3A850}, GradientDrawable.Orientation.LEFT_RIGHT);
        TextView textView = new TextView(mBAcquireRewardPopView.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView.setLayoutParams(layoutParams3);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(mBAcquireRewardPopView.f122438b.successTipTextColor);
        AcquireRewardPopViewParameters acquireRewardPopViewParameters3 = mBAcquireRewardPopView.f122438b;
        textView.setText(String.format(acquireRewardPopViewParameters3.successTip, Integer.valueOf(acquireRewardPopViewParameters3.reduceTime)));
        int iM113019a = C16494ak.m113019a(mBAcquireRewardPopView.getContext(), 6.0f);
        int iM113019a2 = C16494ak.m113019a(mBAcquireRewardPopView.getContext(), 32.0f);
        textView.setPadding(iM113019a2, iM113019a, iM113019a2, iM113019a);
        textView.setBackground(gradientDrawableM111760a);
        linearLayout.addView(textView);
        return linearLayout;
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ View m111774f(MBAcquireRewardPopView mBAcquireRewardPopView) {
        LinearLayout linearLayout = new LinearLayout(mBAcquireRewardPopView.getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        MBGradientAndShadowTextView.GradientAndShadowParameters gradientAndShadowParameters = new MBGradientAndShadowTextView.GradientAndShadowParameters();
        AcquireRewardPopViewParameters acquireRewardPopViewParameters = mBAcquireRewardPopView.f122438b;
        gradientAndShadowParameters.gradientStartColor = acquireRewardPopViewParameters.failTitleGradientStartColor;
        gradientAndShadowParameters.gradientEndColor = acquireRewardPopViewParameters.failTitleGradientEndColor;
        gradientAndShadowParameters.shadowColor = acquireRewardPopViewParameters.failTitleShadowColor;
        MBGradientAndShadowTextView mBGradientAndShadowTextView = new MBGradientAndShadowTextView(mBAcquireRewardPopView.getContext(), gradientAndShadowParameters);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, C16494ak.m113019a(mBAcquireRewardPopView.getContext(), 12.0f));
        layoutParams2.gravity = 1;
        mBGradientAndShadowTextView.setGravity(17);
        mBGradientAndShadowTextView.setLayoutParams(layoutParams2);
        mBGradientAndShadowTextView.setText(String.format(" %s ", mBAcquireRewardPopView.f122438b.failTitle));
        linearLayout.addView(mBGradientAndShadowTextView);
        GradientDrawable gradientDrawableM111760a = mBAcquireRewardPopView.m111760a(new int[]{AcquireRewardPopViewConst.DEFAULT_COLOR_00B09A80, AcquireRewardPopViewConst.DEFAULT_COLOR_FFB09A80, AcquireRewardPopViewConst.DEFAULT_COLOR_FFB09A80, AcquireRewardPopViewConst.DEFAULT_COLOR_00B09A80}, GradientDrawable.Orientation.LEFT_RIGHT);
        TextView textView = new TextView(mBAcquireRewardPopView.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView.setLayoutParams(layoutParams3);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(mBAcquireRewardPopView.f122438b.failTipTextColor);
        textView.setText(String.format(mBAcquireRewardPopView.f122438b.failTip, ""));
        int iM113019a = C16494ak.m113019a(mBAcquireRewardPopView.getContext(), 6.0f);
        int iM113019a2 = C16494ak.m113019a(mBAcquireRewardPopView.getContext(), 32.0f);
        textView.setPadding(iM113019a2, iM113019a, iM113019a2, iM113019a);
        textView.setBackground(gradientDrawableM111760a);
        linearLayout.addView(textView);
        return linearLayout;
    }

    /* JADX INFO: renamed from: i */
    static /* synthetic */ int m111777i(MBAcquireRewardPopView mBAcquireRewardPopView) {
        int i3 = mBAcquireRewardPopView.f122444h;
        mBAcquireRewardPopView.f122444h = i3 - 1;
        return i3;
    }

    public void init(AcquireRewardPopViewParameters acquireRewardPopViewParameters) {
        View view;
        if (acquireRewardPopViewParameters == null) {
            C16489af.m112967b("MBAcquireRewardPopView", "Must generate parameters.");
            return;
        }
        this.f122438b = acquireRewardPopViewParameters;
        if (acquireRewardPopViewParameters.viewType == 1) {
            ArrayList<String> arrayList = new ArrayList<>();
            AcquireRewardPopViewParameters acquireRewardPopViewParameters2 = this.f122438b;
            if (acquireRewardPopViewParameters2 != null) {
                Collection<? extends String> collection = acquireRewardPopViewParameters2.rightAnswerList;
                if (collection != null) {
                    arrayList.addAll(collection);
                }
                if (this.f122438b.wrongAnswerList != null) {
                    int iNextInt = new Random().nextInt(this.f122438b.wrongAnswerList.size());
                    if (iNextInt > this.f122438b.wrongAnswerList.size() - 1) {
                        iNextInt = 0;
                    }
                    arrayList.add(this.f122438b.wrongAnswerList.get(iNextInt));
                }
            }
            View viewM111761a = m111761a(arrayList);
            view = viewM111761a;
            if (this.f122438b.canClickMaskArea) {
                setOnClickListener(this.f122452p);
                view = viewM111761a;
            }
        } else {
            view = null;
        }
        View view2 = view;
        if (this.f122438b.viewType == 2) {
            int iM113019a = C16494ak.m113019a(getContext(), 290.0f);
            LinearLayout linearLayout = new LinearLayout(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM113019a, -2);
            layoutParams.addRule(13);
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.setOrientation(1);
            MBGradientAndShadowTextView.GradientAndShadowParameters gradientAndShadowParameters = new MBGradientAndShadowTextView.GradientAndShadowParameters();
            AcquireRewardPopViewParameters acquireRewardPopViewParameters3 = this.f122438b;
            gradientAndShadowParameters.gradientStartColor = acquireRewardPopViewParameters3.successTitleGradientStartColor;
            gradientAndShadowParameters.gradientEndColor = acquireRewardPopViewParameters3.successTitleGradientEndColor;
            gradientAndShadowParameters.shadowColor = acquireRewardPopViewParameters3.successTitleShadowColor;
            gradientAndShadowParameters.textSize = 30;
            MBGradientAndShadowTextView mBGradientAndShadowTextView = new MBGradientAndShadowTextView(getContext(), gradientAndShadowParameters);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, 0, 0, C16494ak.m113019a(getContext(), 12.0f));
            layoutParams2.gravity = 1;
            mBGradientAndShadowTextView.setLayoutParams(layoutParams2);
            mBGradientAndShadowTextView.setText(String.format(" %s ", this.f122438b.slideTitle));
            mBGradientAndShadowTextView.setGravity(17);
            linearLayout.addView(mBGradientAndShadowTextView);
            GradientDrawable gradientDrawableM111760a = m111760a(new int[]{AcquireRewardPopViewConst.DEFAULT_COLOR_00FDB258, AcquireRewardPopViewConst.DEFAULT_COLOR_FFE39E4A, AcquireRewardPopViewConst.DEFAULT_COLOR_FFE39E4A, AcquireRewardPopViewConst.DEFAULT_COLOR_00F3A850}, GradientDrawable.Orientation.LEFT_RIGHT);
            this.f122447k = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 1;
            layoutParams3.setMargins(0, 0, 0, C16494ak.m113019a(getContext(), 25.0f));
            this.f122447k.setLayoutParams(layoutParams3);
            this.f122447k.setTextSize(12.0f);
            this.f122447k.setGravity(17);
            this.f122447k.setTextColor(this.f122438b.successTipTextColor);
            TextView textView = this.f122447k;
            AcquireRewardPopViewParameters acquireRewardPopViewParameters4 = this.f122438b;
            textView.setText(String.format(acquireRewardPopViewParameters4.slideTip, Integer.valueOf(acquireRewardPopViewParameters4.reduceTime)));
            int iM113019a2 = C16494ak.m113019a(getContext(), 6.0f);
            int iM113019a3 = C16494ak.m113019a(getContext(), 32.0f);
            this.f122447k.setPadding(iM113019a3, iM113019a2, iM113019a3, iM113019a2);
            this.f122447k.setBackground(gradientDrawableM111760a);
            linearLayout.addView(this.f122447k);
            View imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 1;
            imageView.setLayoutParams(layoutParams4);
            imageView.setBackgroundResource(getResources().getIdentifier("mbridge_slide_rightarrow", "drawable", C16315c.m112030m().m111993g()));
            linearLayout.addView(imageView);
            View imageView2 = new ImageView(getContext());
            imageView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            imageView2.setBackgroundResource(getResources().getIdentifier("mbridge_slide_hand", "drawable", C16315c.m112030m().m111993g()));
            linearLayout.addView(imageView2);
            imageView2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view3) {
                    MBAcquireRewardPopView.m111763a(MBAcquireRewardPopView.this, view3);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view3) {
                    if (MBAcquireRewardPopView.this.f122439c != null) {
                        MBAcquireRewardPopView.this.f122439c.cancel();
                    }
                }
            });
            linearLayout.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.2
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view3) {
                    MBAcquireRewardPopView.this.setLongClickable(true);
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.setOnTouchListener(mBAcquireRewardPopView.f122451o);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view3) {
                }
            });
            view2 = linearLayout;
        }
        if (view2 != null) {
            setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            setBackgroundColor(this.f122438b.containerBackgroundColor);
            addView(view2);
            int i3 = this.f122438b.autoDismissTime;
            if (i3 > 0) {
                this.f122444h = i3;
                post(this.f122449m);
                this.f122445i = true;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f122449m);
    }

    public void onPause() {
        if (!this.f122445i || this.f122444h <= 0) {
            return;
        }
        removeCallbacks(this.f122449m);
    }

    public void onResume() {
        if (!this.f122445i || this.f122444h <= 0) {
            return;
        }
        post(this.f122449m);
    }

    public void onStop() {
        if (!this.f122445i || this.f122444h <= 0) {
            return;
        }
        removeCallbacks(this.f122449m);
    }

    public void onTimeLessThanReduce(int i3) {
        AcquireRewardPopViewParameters acquireRewardPopViewParameters = this.f122438b;
        acquireRewardPopViewParameters.reduceTime = i3;
        TextView textView = this.f122447k;
        if (textView != null) {
            textView.setText(String.format(acquireRewardPopViewParameters.tips, Integer.valueOf(i3)));
        }
    }
}
