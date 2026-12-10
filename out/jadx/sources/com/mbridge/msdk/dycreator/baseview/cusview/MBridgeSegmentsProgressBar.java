package com.mbridge.msdk.dycreator.baseview.cusview;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16526x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MBridgeSegmentsProgressBar extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private final String f122384a;

    /* JADX INFO: renamed from: b */
    private int f122385b;

    /* JADX INFO: renamed from: c */
    private int f122386c;

    /* JADX INFO: renamed from: d */
    private int f122387d;

    /* JADX INFO: renamed from: e */
    private int f122388e;

    /* JADX INFO: renamed from: f */
    private int f122389f;

    /* JADX INFO: renamed from: g */
    private int f122390g;

    /* JADX INFO: renamed from: h */
    private int f122391h;

    /* JADX INFO: renamed from: i */
    private List<ProgressBar> f122392i;

    /* JADX INFO: renamed from: j */
    private TextView f122393j;

    /* JADX INFO: renamed from: k */
    private String f122394k;

    /* JADX INFO: renamed from: l */
    private boolean f122395l;

    public MBridgeSegmentsProgressBar(Context context) {
        super(context);
        this.f122384a = "MBridgeSegmentsProgressBar";
        this.f122386c = 1;
        this.f122387d = 20;
        this.f122388e = 10;
        this.f122389f = 1;
        this.f122390g = -1711276033;
        this.f122391h = -1;
        this.f122392i = new ArrayList();
        this.f122395l = false;
    }

    public MBridgeSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f122384a = "MBridgeSegmentsProgressBar";
        this.f122386c = 1;
        this.f122387d = 20;
        this.f122388e = 10;
        this.f122389f = 1;
        this.f122390g = -1711276033;
        this.f122391h = -1;
        this.f122392i = new ArrayList();
        this.f122395l = false;
    }

    public MBridgeSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122384a = "MBridgeSegmentsProgressBar";
        this.f122386c = 1;
        this.f122387d = 20;
        this.f122388e = 10;
        this.f122389f = 1;
        this.f122390g = -1711276033;
        this.f122391h = -1;
        this.f122392i = new ArrayList();
        this.f122395l = false;
    }

    @RequiresApi
    public MBridgeSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.f122384a = "MBridgeSegmentsProgressBar";
        this.f122386c = 1;
        this.f122387d = 20;
        this.f122388e = 10;
        this.f122389f = 1;
        this.f122390g = -1711276033;
        this.f122391h = -1;
        this.f122392i = new ArrayList();
        this.f122395l = false;
    }

    /* JADX INFO: renamed from: a */
    private StringBuilder m111755a(int i3) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(String.format(this.f122394k, Integer.valueOf(i3), Integer.valueOf(this.f122385b)));
        } catch (Throwable th) {
            sb.append(this.f122385b);
            sb.append("videos, the");
            sb.append(i3);
            sb.append(" is playing.");
            C16489af.m112967b("MBridgeSegmentsProgressBar", th.getMessage());
        }
        return sb;
    }

    /* JADX INFO: renamed from: a */
    private void m111756a() {
        Drawable drawable;
        try {
            this.f122395l = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
        } catch (Throwable th) {
            C16489af.m112967b("MBridgeSegmentsProgressBar", th.getMessage());
        }
        try {
            if (this.f122386c == 1) {
                setOrientation(1);
                if (TextUtils.isEmpty(this.f122394k)) {
                    this.f122394k = this.f122395l ? "正在播放第%s个，共%s个视频" : "The %s is playing, %s videos.";
                }
            }
            if (this.f122386c == 2) {
                setOrientation(0);
                if (TextUtils.isEmpty(this.f122394k)) {
                    this.f122394k = this.f122395l ? "广告 %s/%s" : "ADS %s/%s";
                }
            }
            this.f122392i.clear();
            removeAllViews();
            setBackground(m111758c());
            TextView textView = new TextView(getContext());
            this.f122393j = textView;
            textView.setTextColor(-1);
            this.f122393j.setTextSize(12.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            this.f122393j.setLayoutParams(layoutParams);
            if (this.f122386c == 1) {
                layoutParams.gravity = 5;
                TextView textView2 = this.f122393j;
                int i3 = this.f122387d;
                textView2.setPadding(i3 / 2, 15, i3 / 2, 5);
            }
            if (this.f122386c == 2) {
                this.f122393j.setGravity(16);
                TextView textView3 = this.f122393j;
                int i4 = this.f122387d;
                textView3.setPadding(i4 / 2, 0, i4 / 2, 0);
            }
            try {
                int iM113181a = C16526x.m113181a(getContext(), "mbridge_reward_video_icon", "drawable");
                if (iM113181a != 0 && (drawable = getContext().getResources().getDrawable(iM113181a)) != null) {
                    drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                    this.f122393j.setCompoundDrawables(drawable, null, null, null);
                    this.f122393j.setCompoundDrawablePadding(5);
                }
            } catch (Throwable th2) {
                C16489af.m112967b("MBridgeSegmentsProgressBar", th2.getMessage());
            }
            this.f122393j.setText(m111755a(this.f122389f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 25);
            linearLayout.setLayoutParams(layoutParams2);
            for (int i5 = 0; i5 < this.f122385b; i5++) {
                ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
                progressBar.setMax(100);
                progressBar.setProgress(0);
                progressBar.setProgressDrawable(m111757b());
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 20, 1.0f);
                int i6 = this.f122387d;
                layoutParams3.leftMargin = i6 / 2;
                layoutParams3.rightMargin = i6 / 2;
                progressBar.setLayoutParams(layoutParams3);
                linearLayout.addView(progressBar);
                this.f122392i.add(progressBar);
            }
            int i7 = this.f122386c;
            if (i7 == 1) {
                setPadding(15, 10, 15, 25);
                addView(this.f122393j);
                addView(linearLayout);
            } else {
                if (i7 != 2) {
                    addView(linearLayout);
                    return;
                }
                setPadding(15, 0, 15, 25);
                layoutParams2.gravity = 16;
                layoutParams2.weight = 1.0f;
                addView(linearLayout);
                addView(this.f122393j);
            }
        } catch (Throwable th3) {
            C16489af.m112967b("MBridgeSegmentsProgressBar", th3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    private LayerDrawable m111757b() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.f122388e);
        gradientDrawable.setColor(this.f122390g);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(this.f122388e);
        gradientDrawable2.setColor(this.f122391h);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ScaleDrawable(gradientDrawable2, 3, 1.0f, -1.0f)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }

    /* JADX INFO: renamed from: c */
    private GradientDrawable m111758c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setDither(true);
        gradientDrawable.setColors(new int[]{0, 1291845632});
        return gradientDrawable;
    }

    public void dismiss() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1000L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MBridgeSegmentsProgressBar.this.setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        startAnimation(alphaAnimation);
    }

    public void init(int i3, int i4) {
        this.f122385b = i3;
        this.f122386c = i4;
        m111756a();
    }

    public void init(int i3, int i4, int i5, int i6) {
        this.f122385b = i3;
        this.f122386c = i4;
        this.f122391h = i5;
        this.f122390g = i6;
        m111756a();
    }

    public void init(int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f122385b = i3;
        this.f122386c = i4;
        this.f122391h = i5;
        this.f122390g = i6;
        this.f122387d = i7;
        this.f122388e = i8;
        m111756a();
    }

    public void setIndicatorText(String str) {
        this.f122394k = str;
    }

    public void setProgress(int i3, int i4) {
        try {
            if (this.f122392i.size() == 0) {
                return;
            }
            if (i4 < this.f122392i.size()) {
                this.f122392i.get(i4).setProgress(i3);
            }
            int i5 = i4 + 1;
            if (i5 > this.f122389f) {
                this.f122389f = i5;
                TextView textView = this.f122393j;
                if (textView != null) {
                    textView.setText(m111755a(i5));
                }
            }
        } catch (Throwable th) {
            C16489af.m112967b("MBridgeSegmentsProgressBar", th.getMessage());
        }
    }
}
