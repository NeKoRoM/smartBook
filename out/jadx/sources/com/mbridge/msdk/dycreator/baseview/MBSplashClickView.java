package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;

/* JADX INFO: loaded from: classes7.dex */
public class MBSplashClickView extends MBRelativeLayout {
    public final int TYPE_SPLASH_BTN_CLICK;
    public final int TYPE_SPLASH_BTN_GO;
    public final int TYPE_SPLASH_BTN_OPEN;

    /* JADX INFO: renamed from: a */
    private final String f122258a;

    /* JADX INFO: renamed from: b */
    private final String f122259b;

    /* JADX INFO: renamed from: c */
    private final String f122260c;

    /* JADX INFO: renamed from: d */
    private final String f122261d;

    /* JADX INFO: renamed from: e */
    private final String f122262e;

    /* JADX INFO: renamed from: f */
    private final String f122263f;

    /* JADX INFO: renamed from: g */
    private final String f122264g;

    /* JADX INFO: renamed from: h */
    private final String f122265h;

    /* JADX INFO: renamed from: i */
    private final String f122266i;

    /* JADX INFO: renamed from: j */
    private final String f122267j;

    /* JADX INFO: renamed from: k */
    private final String f122268k;

    /* JADX INFO: renamed from: l */
    private final String f122269l;

    /* JADX INFO: renamed from: m */
    private String f122270m;

    /* JADX INFO: renamed from: n */
    private int f122271n;

    /* JADX INFO: renamed from: o */
    private ImageView f122272o;

    /* JADX INFO: renamed from: p */
    private ImageView f122273p;

    /* JADX INFO: renamed from: q */
    private final RectF f122274q;

    /* JADX INFO: renamed from: r */
    private final Paint f122275r;

    /* JADX INFO: renamed from: s */
    private final Paint f122276s;

    public MBSplashClickView(Context context) {
        super(context);
        this.f122258a = "浏览第三方应用";
        this.f122259b = "View";
        this.f122260c = "打开第三方应用";
        this.f122261d = "Open";
        this.f122262e = "下载第三方应用";
        this.f122263f = "Install";
        this.f122264g = "mbridge_splash_btn_arrow_right";
        this.f122265h = "mbridge_splash_btn_circle";
        this.f122266i = "mbridge_splash_btn_finger";
        this.f122267j = "mbridge_splash_btn_go";
        this.f122268k = "mbridge_splash_btn_light";
        this.f122269l = "mbridge_expand_data";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f122274q = new RectF();
        this.f122275r = new Paint();
        this.f122276s = new Paint();
        m111743a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f122258a = "浏览第三方应用";
        this.f122259b = "View";
        this.f122260c = "打开第三方应用";
        this.f122261d = "Open";
        this.f122262e = "下载第三方应用";
        this.f122263f = "Install";
        this.f122264g = "mbridge_splash_btn_arrow_right";
        this.f122265h = "mbridge_splash_btn_circle";
        this.f122266i = "mbridge_splash_btn_finger";
        this.f122267j = "mbridge_splash_btn_go";
        this.f122268k = "mbridge_splash_btn_light";
        this.f122269l = "mbridge_expand_data";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f122274q = new RectF();
        this.f122275r = new Paint();
        this.f122276s = new Paint();
        m111743a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122258a = "浏览第三方应用";
        this.f122259b = "View";
        this.f122260c = "打开第三方应用";
        this.f122261d = "Open";
        this.f122262e = "下载第三方应用";
        this.f122263f = "Install";
        this.f122264g = "mbridge_splash_btn_arrow_right";
        this.f122265h = "mbridge_splash_btn_circle";
        this.f122266i = "mbridge_splash_btn_finger";
        this.f122267j = "mbridge_splash_btn_go";
        this.f122268k = "mbridge_splash_btn_light";
        this.f122269l = "mbridge_expand_data";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f122274q = new RectF();
        this.f122275r = new Paint();
        this.f122276s = new Paint();
        m111743a();
    }

    /* JADX INFO: renamed from: a */
    private View m111741a(ViewGroup viewGroup, String str) {
        if (viewGroup != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (viewGroup.getId() == str.hashCode()) {
                        return viewGroup;
                    }
                    int childCount = viewGroup.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = viewGroup.getChildAt(i3);
                        if (childAt.getId() == str.hashCode()) {
                            return childAt;
                        }
                        if (childAt instanceof ViewGroup) {
                            m111741a((ViewGroup) childAt, str);
                        }
                    }
                    return null;
                }
            } catch (Exception e3) {
                C16489af.m112967b("MBSplashClickView", e3.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m111743a() {
        this.f122275r.setAntiAlias(true);
        this.f122275r.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f122276s.setAntiAlias(true);
        this.f122276s.setColor(-1);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.f122274q, this.f122276s, 31);
        canvas.drawRoundRect(this.f122274q, 200.0f, 200.0f, this.f122276s);
        canvas.saveLayer(this.f122274q, this.f122275r, 31);
        super.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0015  */
    public void initView(String str) {
        RelativeLayout.LayoutParams layoutParams;
        View viewM111741a;
        final int identifier = 0;
        this.f122270m = str;
        str.hashCode();
        switch (str) {
            case "Install":
            case "下载第三方应用":
                this.f122271n = 3;
                break;
            case "Open":
            case "打开第三方应用":
                this.f122271n = 1;
                break;
            case "View":
            case "浏览第三方应用":
                this.f122271n = 2;
                break;
            default:
                boolean zContains = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
                if (TextUtils.isEmpty(this.f122270m)) {
                    this.f122270m = zContains ? "浏览第三方应用" : "View";
                }
                this.f122271n = 2;
                break;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        String string = (viewGroup == null || (viewM111741a = m111741a(viewGroup, "mbridge_expand_data")) == null || !(viewM111741a instanceof TextView)) ? "" : ((TextView) viewM111741a).getText().toString();
        int i3 = this.f122271n;
        int color = Color.parseColor("#666666");
        int color2 = Color.parseColor("#8FC31F");
        int color3 = Color.parseColor("#000000");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (i3 == 2) {
            gradientDrawable.setColor(color2);
        } else {
            gradientDrawable.setColor(color3);
            gradientDrawable.setStroke(2, color);
        }
        gradientDrawable.setCornerRadius(200);
        setBackground(gradientDrawable);
        TextView textView = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(15);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(17);
        textView.setTextSize(20.0f);
        textView.setTextColor(-1);
        textView.setText(this.f122270m);
        this.f122272o = new ImageView(getContext());
        int i4 = this.f122271n;
        if (i4 == 2) {
            identifier = getResources().getIdentifier("mbridge_splash_btn_go", "drawable", C16315c.m112030m().m111993g());
            layoutParams = new RelativeLayout.LayoutParams(C16494ak.m113019a(getContext(), 35.0f), C16494ak.m113019a(getContext(), 35.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(15);
            layoutParams.rightMargin = C16494ak.m113019a(getContext(), 10.0f);
        } else if (i4 == 1) {
            identifier = getResources().getIdentifier("mbridge_splash_btn_light", "drawable", C16315c.m112030m().m111993g());
            layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            ImageView imageView = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams3.addRule(11);
            layoutParams3.addRule(15);
            layoutParams3.rightMargin = C16494ak.m113019a(getContext(), 50.0f);
            imageView.setImageResource(getResources().getIdentifier("mbridge_splash_btn_arrow_right", "drawable", C16315c.m112030m().m111993g()));
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setLayoutParams(layoutParams3);
            addView(imageView);
        } else if (i4 == 3) {
            identifier = getResources().getIdentifier("mbridge_splash_btn_finger", "drawable", C16315c.m112030m().m111993g());
            layoutParams = new RelativeLayout.LayoutParams(C16494ak.m113019a(getContext(), 25.0f), C16494ak.m113019a(getContext(), 25.0f));
            layoutParams.addRule(11);
            layoutParams.rightMargin = C16494ak.m113019a(getContext(), 50.0f);
            layoutParams.topMargin = C16494ak.m113019a(getContext(), 18.0f);
            this.f122273p = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(C16494ak.m113019a(getContext(), 30.0f), C16494ak.m113019a(getContext(), 30.0f));
            layoutParams4.addRule(11);
            layoutParams4.rightMargin = C16494ak.m113019a(getContext(), 50.0f);
            layoutParams4.topMargin = C16494ak.m113019a(getContext(), 5.0f);
            this.f122273p.setLayoutParams(layoutParams4);
            this.f122273p.setImageResource(getResources().getIdentifier("mbridge_splash_btn_circle", "drawable", C16315c.m112030m().m111993g()));
            addView(this.f122273p);
        } else {
            layoutParams = null;
        }
        this.f122272o.setLayoutParams(layoutParams);
        if (TextUtils.isEmpty(string)) {
            this.f122272o.setImageResource(identifier);
        } else {
            final ImageView imageView2 = this.f122272o;
            if (imageView2 != null) {
                try {
                    if (TextUtils.isEmpty(string)) {
                        imageView2.setBackgroundResource(identifier);
                    }
                    C16404b.m112516a(C16315c.m112030m().m111984c()).m112518a(string, new InterfaceC16405c() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.4
                        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                        public void onFailedLoad(String str2, String str3) {
                            ImageView imageView3 = imageView2;
                            if (imageView3 != null) {
                                imageView3.setBackgroundResource(identifier);
                            }
                        }

                        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                        public void onSuccessLoad(Bitmap bitmap, String str2) {
                            if (imageView2 != null) {
                                if (bitmap == null || bitmap.isRecycled()) {
                                    imageView2.setBackgroundResource(identifier);
                                    return;
                                }
                                if (MBSplashClickView.this.f122273p != null) {
                                    MBSplashClickView mBSplashClickView = MBSplashClickView.this;
                                    mBSplashClickView.removeView(mBSplashClickView.f122273p);
                                }
                                imageView2.setImageBitmap(bitmap);
                            }
                        }
                    });
                } catch (Exception e3) {
                    C16489af.m112964a("MBSplashClickView", e3.getMessage());
                    imageView2.setBackgroundResource(identifier);
                }
            }
        }
        addView(textView);
        addView(this.f122272o);
        invalidate();
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i3 = this.f122271n;
        if (i3 == 2) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(500L);
            scaleAnimation.setRepeatCount(-1);
            scaleAnimation.setRepeatMode(2);
            this.f122272o.startAnimation(scaleAnimation);
            return;
        }
        if (i3 == 1) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0, -100.0f, 0, 1000.0f, 0, 0.0f, 0, 0.0f);
            translateAnimation.setDuration(1000L);
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(final Animation animation) {
                    MBSplashClickView.this.f122272o.setVisibility(4);
                    MBSplashClickView.this.f122272o.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MBSplashClickView.this.f122272o.startAnimation(animation);
                        }
                    }, 2000L);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    MBSplashClickView.this.f122272o.setVisibility(0);
                }
            });
            this.f122272o.startAnimation(translateAnimation);
            return;
        }
        if (i3 == 3) {
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            scaleAnimation2.setDuration(1000L);
            scaleAnimation2.setRepeatCount(-1);
            scaleAnimation2.setRepeatMode(2);
            final ScaleAnimation scaleAnimation3 = new ScaleAnimation(0.0f, 0.5f, 0.0f, 0.5f, 1, 0.5f, 1, 0.5f);
            scaleAnimation3.setDuration(400L);
            scaleAnimation3.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    MBSplashClickView.this.f122273p.setVisibility(4);
                    MBSplashClickView.this.f122273p.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MBSplashClickView.this.f122273p.startAnimation(scaleAnimation3);
                        }
                    }, 1600L);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    MBSplashClickView.this.f122273p.setVisibility(0);
                }
            });
            this.f122273p.setVisibility(4);
            this.f122272o.startAnimation(scaleAnimation2);
            this.f122273p.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.2
                @Override // java.lang.Runnable
                public void run() {
                    MBSplashClickView.this.f122273p.startAnimation(scaleAnimation3);
                }
            }, 800L);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        this.f122274q.set(0.0f, 0.0f, getWidth(), getHeight());
    }
}
