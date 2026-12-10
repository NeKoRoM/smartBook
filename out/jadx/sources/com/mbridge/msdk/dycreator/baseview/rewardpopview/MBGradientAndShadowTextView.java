package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes9.dex */
public class MBGradientAndShadowTextView extends TextView {

    /* JADX INFO: renamed from: a */
    private int f122468a;

    /* JADX INFO: renamed from: b */
    private int f122469b;

    /* JADX INFO: renamed from: c */
    private int f122470c;

    /* JADX INFO: renamed from: d */
    private int f122471d;

    /* JADX INFO: renamed from: e */
    private LinearGradient f122472e;
    public float mShadowDx;
    public float mShadowDy;
    public float mShadowRadius;

    /* JADX INFO: loaded from: classes8.dex */
    public static class GradientAndShadowParameters {
        public int gradientEndColor;
        public int gradientStartColor;
        public int shadowColor;
        public int textSize = 40;
        public float shadowRadius = 3.0f;
        public float shadowDx = 1.5f;
        public float shadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context) {
        super(context);
        this.f122468a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f122469b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f122470c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f122471d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        m111783a();
    }

    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f122468a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f122469b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f122470c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f122471d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122468a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f122469b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f122470c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f122471d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    @RequiresApi
    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.f122468a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f122469b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f122470c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f122471d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context, GradientAndShadowParameters gradientAndShadowParameters) {
        super(context);
        this.f122468a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f122469b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f122470c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f122471d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        if (gradientAndShadowParameters != null) {
            this.f122468a = gradientAndShadowParameters.gradientStartColor;
            this.f122469b = gradientAndShadowParameters.gradientEndColor;
            this.f122470c = gradientAndShadowParameters.shadowColor;
            this.f122471d = gradientAndShadowParameters.textSize;
            this.mShadowRadius = gradientAndShadowParameters.shadowRadius;
            this.mShadowDx = gradientAndShadowParameters.shadowDx;
            this.mShadowDy = gradientAndShadowParameters.shadowDy;
        }
        m111783a();
    }

    /* JADX INFO: renamed from: a */
    private void m111783a() {
        setTextSize(this.f122471d);
        setTypeface(Typeface.defaultFromStyle(3));
        this.f122472e = new LinearGradient(0.0f, 0.0f, 0.0f, getTextSize(), this.f122468a, this.f122469b, Shader.TileMode.CLAMP);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        getPaint().setShader(null);
        getPaint().setShadowLayer(3.0f, 1.5f, 1.8f, this.f122470c);
        super.onDraw(canvas);
        getPaint().clearShadowLayer();
        getPaint().setShader(this.f122472e);
        super.onDraw(canvas);
    }
}
