package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16494ak;

/* JADX INFO: loaded from: classes.dex */
public class MBSplashShakeView extends MBLinearLayout {

    /* JADX INFO: renamed from: a */
    private final String f122288a;

    /* JADX INFO: renamed from: b */
    private final String f122289b;

    /* JADX INFO: renamed from: c */
    private final String f122290c;

    /* JADX INFO: renamed from: d */
    private final String f122291d;

    /* JADX INFO: renamed from: e */
    private final String f122292e;

    /* JADX INFO: renamed from: f */
    private final String f122293f;

    /* JADX INFO: renamed from: g */
    private ImageView f122294g;

    /* JADX INFO: renamed from: h */
    private Animation f122295h;

    public MBSplashShakeView(Context context) {
        super(context);
        this.f122288a = "浏览第三方应用";
        this.f122289b = "View";
        this.f122290c = "打开第三方应用";
        this.f122291d = "Open";
        this.f122292e = "下载第三方应用";
        this.f122293f = "Install";
    }

    public MBSplashShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f122288a = "浏览第三方应用";
        this.f122289b = "View";
        this.f122290c = "打开第三方应用";
        this.f122291d = "Open";
        this.f122292e = "下载第三方应用";
        this.f122293f = "Install";
    }

    public MBSplashShakeView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122288a = "浏览第三方应用";
        this.f122289b = "View";
        this.f122290c = "打开第三方应用";
        this.f122291d = "Open";
        this.f122292e = "下载第三方应用";
        this.f122293f = "Install";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0121  */
    /* JADX WARN: Code duplicated, block: B:33:0x013b  */
    /* JADX WARN: Code duplicated, block: B:34:0x013d  */
    /* JADX WARN: Code duplicated, block: B:6:0x00e1  */
    public void initView(String str) {
        byte b3 = 1;
        setOrientation(1);
        setGravity(1);
        View imageView = new ImageView(getContext());
        imageView.setLayoutParams(new LinearLayout.LayoutParams(C16494ak.m113019a(getContext(), 80.0f), C16494ak.m113019a(getContext(), 80.0f)));
        int color = Color.parseColor("#60000000");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(200);
        imageView.setBackground(gradientDrawable);
        this.f122294g = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C16494ak.m113019a(getContext(), 40.0f), C16494ak.m113019a(getContext(), 40.0f));
        layoutParams.gravity = 17;
        this.f122294g.setLayoutParams(layoutParams);
        this.f122294g.setImageResource(getResources().getIdentifier("mbridge_cm_btn_shake", "drawable", C16315c.m112030m().m111993g()));
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        frameLayout.addView(imageView);
        frameLayout.addView(this.f122294g);
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = C16494ak.m113019a(getContext(), 10.0f);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(17);
        textView.setText("Shake your phone");
        textView.setTextSize(16.0f);
        textView.setTextColor(-1);
        if (!TextUtils.isEmpty(str)) {
            str.hashCode();
            switch (str.hashCode()) {
                case -672744069:
                    if (!str.equals("Install")) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case 2464362:
                    if (!str.equals("Open")) {
                        b3 = -1;
                    }
                    break;
                case 2666181:
                    if (!str.equals("View")) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case 855294846:
                    if (!str.equals("下载第三方应用")) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case 1383132195:
                    if (!str.equals("打开第三方应用")) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case 1681333335:
                    if (!str.equals("浏览第三方应用")) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    break;
                default:
                    if (!getContext().getResources().getConfiguration().locale.getLanguage().contains("zh")) {
                        str = "View";
                    } else {
                        str = "浏览第三方应用";
                    }
                    break;
            }
        } else if (!getContext().getResources().getConfiguration().locale.getLanguage().contains("zh")) {
            str = "浏览第三方应用";
        } else {
            str = "View";
        }
        TextView textView2 = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = C16494ak.m113019a(getContext(), 5.0f);
        textView2.setLayoutParams(layoutParams3);
        textView2.setGravity(17);
        textView2.setText(str);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(-1);
        addView(frameLayout);
        addView(textView);
        addView(textView2);
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f122294g != null) {
            RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 10.0f, 1, 0.5f, 1, 0.5f);
            this.f122295h = rotateAnimation;
            rotateAnimation.setDuration(100L);
            this.f122295h.setRepeatMode(2);
            this.f122295h.setRepeatCount(-1);
            this.f122294g.startAnimation(this.f122295h);
        }
    }
}
