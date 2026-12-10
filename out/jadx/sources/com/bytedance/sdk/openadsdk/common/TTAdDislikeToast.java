package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes7.dex */
public class TTAdDislikeToast extends C6824tN {
    private static String sDislikeSendTip;
    private static String sDislikeTip;
    private static String sSkipText;
    private final Handler mHandler;
    private TextView mTextView;

    public TTAdDislikeToast(Context context) {
        this(context, null);
    }

    public TTAdDislikeToast(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTAdDislikeToast(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.mHandler = new Handler(Looper.getMainLooper());
        setVisibility(8);
        setClickable(false);
        setFocusable(false);
        initToast(context);
    }

    public static String getDislikeSendTip() {
        if (sDislikeSendTip == null) {
            Context contextYFl = C6707lG.YFl();
            sDislikeSendTip = C6133qO.YFl(contextYFl, "tt_feedback_thank_text") + "\n" + C6133qO.YFl(contextYFl, "tt_feedback_experience_text");
        }
        return sDislikeSendTip;
    }

    public static String getDislikeTip() {
        if (sDislikeTip == null) {
            sDislikeTip = C6133qO.YFl(C6707lG.YFl(), "tt_feedback_submit_text");
        }
        return sDislikeTip;
    }

    public static String getSkipText() {
        if (sSkipText == null) {
            sSkipText = C6133qO.YFl(C6707lG.YFl(), "tt_reward_screen_skip_tx");
        }
        return sSkipText;
    }

    private void initToast(Context context) {
        TextView textView = new TextView(context);
        this.mTextView = textView;
        textView.setClickable(false);
        this.mTextView.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = C6957GS.m60090tN(getContext(), 75.0f);
        int iM60090tN = C6957GS.m60090tN(C6707lG.YFl(), 16.0f);
        int iM60090tN2 = C6957GS.m60090tN(C6707lG.YFl(), 12.0f);
        this.mTextView.setPadding(iM60090tN, iM60090tN2, iM60090tN, iM60090tN2);
        this.mTextView.setLayoutParams(layoutParams);
        this.mTextView.setTextColor(-1);
        this.mTextView.setTextSize(16.0f);
        this.mTextView.setGravity(8388611);
        Drawable drawableM57505tN = C6133qO.m57505tN(getContext(), "tt_dislike_toast");
        int iM60090tN3 = C6957GS.m60090tN(getContext(), 16.0f);
        drawableM57505tN.setBounds(0, 0, iM60090tN3, iM60090tN3);
        this.mTextView.setCompoundDrawablePadding(iM60090tN3 / 2);
        this.mTextView.setCompoundDrawables(drawableM57505tN, null, null, null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.argb(209, 37, 37, 37));
        gradientDrawable.setCornerRadius(C6957GS.m60090tN(C6707lG.YFl(), 12.0f));
        this.mTextView.setBackground(gradientDrawable);
        addView(this.mTextView);
    }

    public static void onResourceUpdated() {
        Context contextYFl = C6707lG.YFl();
        sSkipText = C6133qO.YFl(contextYFl, "tt_reward_screen_skip_tx");
        sDislikeTip = C6133qO.YFl(contextYFl, "tt_feedback_submit_text");
        sDislikeSendTip = C6133qO.YFl(contextYFl, "tt_feedback_thank_text") + "\n" + C6133qO.YFl(contextYFl, "tt_feedback_experience_text");
    }

    public void hide() {
        setVisibility(8);
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public void onDestroy() {
        setVisibility(8);
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public void show(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandler.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.TTAdDislikeToast.1
            @Override // java.lang.Runnable
            public void run() {
                if (TTAdDislikeToast.this.mTextView != null) {
                    TTAdDislikeToast.this.mTextView.setText(String.valueOf(str));
                }
                TTAdDislikeToast.this.setVisibility(0);
            }
        });
        this.mHandler.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.TTAdDislikeToast.2
            @Override // java.lang.Runnable
            public void run() {
                TTAdDislikeToast.this.setVisibility(8);
            }
        }, 2000L);
    }
}
