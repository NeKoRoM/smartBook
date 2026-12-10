package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;

/* JADX INFO: loaded from: classes.dex */
public class MBridgeBaitClickView extends RelativeLayout {
    public static final int ANIMATION_TYPE_DOUBLE_CLICK = 4;
    public static final int ANIMATION_TYPE_FAST_SCALE = 1;
    public static final int ANIMATION_TYPE_ROTATE = 5;
    public static final int ANIMATION_TYPE_SLOW_SCALE = 2;
    public static final int ANIMATION_TYPE_SLOW_SCALE_WITH_PAUSE = 3;

    /* JADX INFO: renamed from: a */
    private MBridgeDyImageView f122342a;

    /* JADX INFO: renamed from: b */
    private MBridgeDyImageView f122343b;

    /* JADX INFO: renamed from: c */
    private TextView f122344c;

    /* JADX INFO: renamed from: d */
    private String f122345d;

    /* JADX INFO: renamed from: e */
    private String f122346e;

    /* JADX INFO: renamed from: f */
    private String f122347f;

    /* JADX INFO: renamed from: g */
    private int f122348g;

    /* JADX INFO: renamed from: h */
    private int f122349h;

    /* JADX INFO: renamed from: i */
    private Animation f122350i;

    /* JADX INFO: renamed from: j */
    private Animation f122351j;

    /* JADX INFO: renamed from: k */
    private Animation f122352k;

    /* JADX INFO: renamed from: l */
    private Animation f122353l;

    public MBridgeBaitClickView(@NonNull Context context) {
        super(context);
        this.f122345d = "";
        this.f122346e = "";
        this.f122347f = "Click now for details";
        this.f122348g = 1;
        this.f122349h = 1342177280;
    }

    public MBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f122345d = "";
        this.f122346e = "";
        this.f122347f = "Click now for details";
        this.f122348g = 1;
        this.f122349h = 1342177280;
    }

    public MBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122345d = "";
        this.f122346e = "";
        this.f122347f = "Click now for details";
        this.f122348g = 1;
        this.f122349h = 1342177280;
    }

    @RequiresApi
    public MBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.f122345d = "";
        this.f122346e = "";
        this.f122347f = "Click now for details";
        this.f122348g = 1;
        this.f122349h = 1342177280;
    }

    public void init() {
        try {
            setBackgroundColor(this.f122349h);
            try {
                this.f122347f = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh") ? "点击查看详情" : "Click now for details";
            } catch (Throwable th) {
                C16489af.m112967b("MBridgeAnimationClickView", th.getMessage());
            }
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            int iM113019a = C16494ak.m113019a(getContext(), 55.0f);
            int iM113019a2 = C16494ak.m113019a(getContext(), 33.0f);
            this.f122343b = new MBridgeDyImageView(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM113019a, iM113019a);
            layoutParams.setMargins(iM113019a2, iM113019a2, 0, 0);
            this.f122343b.setLayoutParams(layoutParams);
            final int iM113181a = C16526x.m113181a(getContext(), "mbridge_icon_click_circle", "drawable");
            if (TextUtils.isEmpty(this.f122346e)) {
                this.f122343b.setImageResource(iM113181a);
            } else {
                C16404b.m112516a(C16315c.m112030m().m111984c()).m112518a(this.f122345d, new InterfaceC16405c() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.1
                    @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                    public void onFailedLoad(String str, String str2) {
                        MBridgeBaitClickView.this.f122343b.setImageResource(iM113181a);
                    }

                    @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                    public void onSuccessLoad(Bitmap bitmap, String str) {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        MBridgeBaitClickView.this.f122343b.setImageBitmap(bitmap);
                    }
                });
            }
            int iM113019a3 = C16494ak.m113019a(getContext(), 108.0f);
            int iM113019a4 = C16494ak.m113019a(getContext(), 35.0f);
            int iM113019a5 = C16494ak.m113019a(getContext(), 43.0f);
            this.f122342a = new MBridgeDyImageView(getContext());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM113019a3, iM113019a3);
            layoutParams2.setMargins(iM113019a4, iM113019a5, 0, 0);
            this.f122342a.setLayoutParams(layoutParams2);
            final int iM113181a2 = C16526x.m113181a(getContext(), "mbridge_icon_click_hand", "drawable");
            if (TextUtils.isEmpty(this.f122345d)) {
                this.f122342a.setImageResource(iM113181a2);
            } else {
                C16404b.m112516a(C16315c.m112030m().m111984c()).m112518a(this.f122345d, new InterfaceC16405c() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.2
                    @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                    public void onFailedLoad(String str, String str2) {
                        MBridgeBaitClickView.this.f122342a.setImageResource(iM113181a2);
                    }

                    @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                    public void onSuccessLoad(Bitmap bitmap, String str) {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        MBridgeBaitClickView.this.f122342a.setImageBitmap(bitmap);
                    }
                });
            }
            relativeLayout.addView(this.f122343b);
            relativeLayout.addView(this.f122342a);
            LinearLayout linearLayout = new LinearLayout(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(13);
            linearLayout.setLayoutParams(layoutParams3);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.addView(relativeLayout);
            this.f122344c = new TextView(getContext());
            this.f122344c.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            this.f122344c.setText(this.f122347f);
            this.f122344c.setTextColor(-1);
            this.f122344c.setGravity(14);
            linearLayout.addView(this.f122344c);
            addView(linearLayout);
        } catch (Throwable th2) {
            C16489af.m112967b("MBridgeAnimationClickView", th2.getMessage());
        }
    }

    public void init(int i3) {
        this.f122348g = i3;
        init();
    }

    public void init(int i3, int i4) {
        this.f122349h = i3;
        this.f122348g = i4;
        init();
    }

    public void init(int i3, int i4, String str, String str2, String str3) {
        this.f122349h = i3;
        this.f122348g = i4;
        this.f122345d = str;
        this.f122346e = str2;
        this.f122347f = str3;
        init();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAnimation();
        Animation animation = this.f122350i;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.f122351j;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.f122352k;
        if (animation3 != null) {
            animation3.cancel();
        }
        Animation animation4 = this.f122353l;
        if (animation4 != null) {
            animation4.cancel();
        }
    }

    public void startAnimation() {
        int i3 = this.f122348g;
        if (i3 == 2) {
            this.f122343b.setVisibility(4);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            this.f122350i = scaleAnimation;
            scaleAnimation.setDuration(500L);
            this.f122350i.setRepeatCount(-1);
            this.f122350i.setRepeatMode(2);
            MBridgeDyImageView mBridgeDyImageView = this.f122342a;
            if (mBridgeDyImageView != null) {
                mBridgeDyImageView.startAnimation(this.f122350i);
                return;
            }
            return;
        }
        if (i3 == 3) {
            MBridgeDyImageView mBridgeDyImageView2 = this.f122343b;
            if (mBridgeDyImageView2 != null) {
                mBridgeDyImageView2.setVisibility(4);
            }
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            this.f122350i = scaleAnimation2;
            scaleAnimation2.setDuration(500L);
            this.f122350i.setRepeatCount(1);
            this.f122350i.setRepeatMode(2);
            ScaleAnimation scaleAnimation3 = new ScaleAnimation(0.0f, 1.5f, 0.0f, 1.5f, 1, 0.5f, 1, 0.5f);
            this.f122351j = scaleAnimation3;
            scaleAnimation3.setDuration(1000L);
            this.f122351j.setRepeatCount(0);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            this.f122352k = alphaAnimation;
            alphaAnimation.setDuration(1000L);
            this.f122352k.setRepeatCount(0);
            final AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(this.f122351j);
            animationSet.addAnimation(this.f122352k);
            this.f122351j.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (MBridgeBaitClickView.this.f122343b != null) {
                        MBridgeBaitClickView.this.f122343b.setVisibility(4);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    if (MBridgeBaitClickView.this.f122343b != null) {
                        MBridgeBaitClickView.this.f122343b.setVisibility(0);
                    }
                }
            });
            this.f122350i.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.4
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    MBridgeBaitClickView.this.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MBridgeBaitClickView.this.f122342a != null) {
                                MBridgeBaitClickView.this.f122342a.startAnimation(MBridgeBaitClickView.this.f122350i);
                            }
                        }
                    }, 1000L);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    MBridgeBaitClickView.this.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MBridgeBaitClickView.this.f122343b != null) {
                                MBridgeBaitClickView.this.f122343b.startAnimation(animationSet);
                            }
                        }
                    }, 550L);
                }
            });
            MBridgeDyImageView mBridgeDyImageView3 = this.f122342a;
            if (mBridgeDyImageView3 != null) {
                mBridgeDyImageView3.startAnimation(this.f122350i);
                return;
            }
            return;
        }
        if (i3 == 4) {
            this.f122343b.setVisibility(4);
            ScaleAnimation scaleAnimation4 = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
            this.f122350i = scaleAnimation4;
            scaleAnimation4.setDuration(200L);
            this.f122350i.setRepeatCount(1);
            this.f122350i.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    MBridgeBaitClickView.this.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MBridgeBaitClickView.this.f122342a != null) {
                                MBridgeBaitClickView.this.f122342a.startAnimation(MBridgeBaitClickView.this.f122350i);
                            }
                        }
                    }, 1000L);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            MBridgeDyImageView mBridgeDyImageView4 = this.f122342a;
            if (mBridgeDyImageView4 != null) {
                mBridgeDyImageView4.startAnimation(this.f122350i);
                return;
            }
            return;
        }
        if (i3 != 5) {
            ScaleAnimation scaleAnimation5 = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            this.f122350i = scaleAnimation5;
            scaleAnimation5.setDuration(200L);
            this.f122350i.setRepeatCount(-1);
            this.f122350i.setRepeatMode(2);
            MBridgeDyImageView mBridgeDyImageView5 = this.f122342a;
            if (mBridgeDyImageView5 != null) {
                mBridgeDyImageView5.startAnimation(this.f122350i);
            }
            ScaleAnimation scaleAnimation6 = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
            this.f122351j = scaleAnimation6;
            scaleAnimation6.setDuration(400L);
            this.f122351j.setRepeatCount(-1);
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.3f);
            this.f122352k = alphaAnimation2;
            alphaAnimation2.setDuration(400L);
            this.f122352k.setRepeatCount(-1);
            AnimationSet animationSet2 = new AnimationSet(true);
            animationSet2.addAnimation(this.f122351j);
            animationSet2.addAnimation(this.f122352k);
            MBridgeDyImageView mBridgeDyImageView6 = this.f122343b;
            if (mBridgeDyImageView6 != null) {
                mBridgeDyImageView6.startAnimation(animationSet2);
                return;
            }
            return;
        }
        RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 30.0f, 1, 0.5f, 1, 0.5f);
        this.f122353l = rotateAnimation;
        rotateAnimation.setDuration(300L);
        this.f122353l.setRepeatMode(2);
        this.f122353l.setRepeatCount(-1);
        ScaleAnimation scaleAnimation7 = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
        this.f122351j = scaleAnimation7;
        scaleAnimation7.setDuration(600L);
        this.f122351j.setRepeatCount(-1);
        AlphaAnimation alphaAnimation3 = new AlphaAnimation(1.0f, 0.0f);
        this.f122352k = alphaAnimation3;
        alphaAnimation3.setDuration(600L);
        this.f122352k.setRepeatCount(-1);
        AnimationSet animationSet3 = new AnimationSet(true);
        animationSet3.addAnimation(this.f122351j);
        animationSet3.addAnimation(this.f122352k);
        MBridgeDyImageView mBridgeDyImageView7 = this.f122342a;
        if (mBridgeDyImageView7 != null) {
            mBridgeDyImageView7.startAnimation(this.f122353l);
        }
        MBridgeDyImageView mBridgeDyImageView8 = this.f122343b;
        if (mBridgeDyImageView8 != null) {
            mBridgeDyImageView8.startAnimation(animationSet3);
        }
    }
}
