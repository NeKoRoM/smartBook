package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.core.widget.DSW;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.qsH;

/* JADX INFO: loaded from: classes9.dex */
public class TopLayoutDislike2 extends C6826wN implements YFl<TopLayoutDislike2> {
    private boolean hasCutDown;
    private boolean hasShowClose;
    private boolean isVast;
    private AlY mCloseBtn;
    private View mImgDislike;
    private ImageView mImgSound;
    private boolean mIsSoundMute;
    private CharSequence mProgressStr;
    private ImageView mSkipIV;
    private TextView mTextViewCountDown;
    private InterfaceC6558Sg mTopListener;
    private boolean shouldShowSkipTime;
    private int skipTime;
    private int videoDuration;

    public TopLayoutDislike2(@NonNull Context context) {
        this(context, null);
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.mProgressStr = "";
        setOrientation(0);
    }

    private ImageView getCommonRingBGImageView() {
        AlY alY = new AlY(getContext());
        int iM60090tN = C6957GS.m60090tN(getContext(), 5.0f);
        alY.setPadding(iM60090tN, iM60090tN, iM60090tN, iM60090tN);
        alY.setScaleType(ImageView.ScaleType.CENTER);
        alY.setBackground(com.bytedance.sdk.openadsdk.core.widget.AlY.YFl());
        return alY;
    }

    private void initListener() {
        View view = this.mImgDislike;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.mo58060tN(view2);
                    }
                }
            });
        }
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Drawable drawableYFl;
                    TopLayoutDislike2 topLayoutDislike2 = TopLayoutDislike2.this;
                    topLayoutDislike2.mIsSoundMute = !topLayoutDislike2.mIsSoundMute;
                    if (TopLayoutDislike2.this.mSkipIV != null) {
                        drawableYFl = TopLayoutDislike2.this.mIsSoundMute ? C6133qO.m57505tN(TopLayoutDislike2.this.getContext(), "tt_reward_full_mute") : C6133qO.m57505tN(TopLayoutDislike2.this.getContext(), "tt_reward_full_unmute");
                    } else {
                        drawableYFl = TopLayoutDislike2.this.mIsSoundMute ? qsH.YFl(TopLayoutDislike2.this.getContext(), "tt_mute_wrapper") : qsH.YFl(TopLayoutDislike2.this.getContext(), "tt_unmute_wrapper");
                    }
                    TopLayoutDislike2.this.mImgSound.setImageDrawable(drawableYFl);
                    if (TopLayoutDislike2.this.mImgSound.getDrawable() != null) {
                        TopLayoutDislike2.this.mImgSound.getDrawable().setAutoMirrored(true);
                    }
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.mo58059Sg(view2);
                    }
                }
            });
        }
        ImageView imageView2 = this.mSkipIV;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.YFl(view2);
                    }
                }
            });
        } else {
            TextView textView = this.mTextViewCountDown;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TopLayoutDislike2.this.mTopListener != null) {
                            TopLayoutDislike2.this.mTopListener.YFl(view2);
                        }
                    }
                });
            }
        }
        AlY alY = this.mCloseBtn;
        if (alY != null) {
            alY.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.AlY(view2);
                    }
                }
            });
        }
    }

    private void initView() {
        int iM60090tN = C6957GS.m60090tN(getContext(), 16.0f);
        int iM60090tN2 = C6957GS.m60090tN(getContext(), 20.0f);
        int iM60090tN3 = C6957GS.m60090tN(getContext(), 28.0f);
        this.mImgSound = getCommonRingBGImageView();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iM60090tN3, iM60090tN3);
        layoutParams.leftMargin = iM60090tN;
        layoutParams.topMargin = iM60090tN2;
        this.mImgSound.setLayoutParams(layoutParams);
        ImageView commonRingBGImageView = getCommonRingBGImageView();
        this.mImgDislike = commonRingBGImageView;
        commonRingBGImageView.setId(520093713);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iM60090tN3, iM60090tN3);
        layoutParams2.topMargin = iM60090tN2;
        layoutParams2.leftMargin = iM60090tN;
        this.mImgDislike.setLayoutParams(layoutParams2);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        view.setLayoutParams(layoutParams3);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(getContext());
        this.mTextViewCountDown = qsh;
        qsh.setBackground(com.bytedance.sdk.openadsdk.core.widget.AlY.m59746Sg());
        this.mTextViewCountDown.setId(520093714);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, C6957GS.m60090tN(getContext(), 28.0f));
        layoutParams4.topMargin = C6957GS.m60090tN(getContext(), 20.0f);
        int iM60090tN4 = C6957GS.m60090tN(getContext(), 16.0f);
        layoutParams2.rightMargin = iM60090tN4;
        layoutParams4.rightMargin = iM60090tN4;
        int iM60090tN5 = C6957GS.m60090tN(getContext(), 12.0f);
        C6957GS.m60090tN(getContext(), 5.0f);
        this.mTextViewCountDown.setPadding(iM60090tN5, 0, iM60090tN5, 0);
        this.mTextViewCountDown.setLayoutParams(layoutParams4);
        this.mTextViewCountDown.setGravity(17);
        this.mTextViewCountDown.setTextColor(-1);
        this.mTextViewCountDown.setTextSize(14.0f);
        this.mTextViewCountDown.setVisibility(8);
        this.mSkipIV = getCommonRingBGImageView();
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(iM60090tN3, iM60090tN3);
        layoutParams5.topMargin = iM60090tN2;
        layoutParams5.rightMargin = iM60090tN;
        this.mSkipIV.setLayoutParams(layoutParams5);
        this.mSkipIV.setScaleType(ImageView.ScaleType.CENTER_CROP);
        AlY alYM59747Sg = DSW.m59747Sg(getContext());
        this.mCloseBtn = alYM59747Sg;
        alYM59747Sg.setId(520093708);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 8388661;
        layoutParams6.topMargin = C6957GS.m60090tN(getContext(), 20.0f);
        layoutParams6.rightMargin = C6957GS.m60090tN(getContext(), 24.0f);
        this.mCloseBtn.setLayoutParams(layoutParams6);
        this.mCloseBtn.setContentDescription(C6133qO.YFl(getContext(), "tt_ad_close_text"));
        this.mCloseBtn.setVisibility(8);
        addView(this.mImgSound);
        addView(this.mImgDislike);
        addView(view);
        addView(this.mTextViewCountDown);
        addView(this.mSkipIV);
        addView(this.mCloseBtn);
    }

    private void updateTime(boolean z2) {
        if (this.hasShowClose) {
            return;
        }
        if (this.shouldShowSkipTime) {
            this.mSkipIV.setVisibility(8);
            this.mTextViewCountDown.setVisibility(0);
        } else if (z2) {
            this.mTextViewCountDown.setVisibility(0);
            this.mSkipIV.setVisibility(8);
        } else {
            this.mTextViewCountDown.setVisibility(8);
            this.mSkipIV.setVisibility(0);
        }
    }

    public void clickDislike() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void clickSkip() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.performClick();
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void clickSound() {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public View getCloseButton() {
        return this.mCloseBtn;
    }

    public TopLayoutDislike2 load(@NonNull Wwa wwa) {
        initView();
        this.mImgDislike.setVisibility(0);
        ((ImageView) this.mImgDislike).setImageResource(C6133qO.AlY(C6707lG.YFl(), "tt_reward_full_feedback"));
        if (!rkt.JwO().pDU(String.valueOf(wwa.mo59319kU())) || wwa.rkt() == 5 || wwa.rkt() == 6) {
            this.mSkipIV.setImageResource(C6133qO.AlY(C6707lG.YFl(), "tt_close_btn"));
        } else {
            this.mSkipIV.setImageResource(C6133qO.AlY(C6707lG.YFl(), "tt_skip_btn"));
        }
        if (this.mSkipIV.getDrawable() != null) {
            this.mSkipIV.getDrawable().setAutoMirrored(true);
        }
        this.mSkipIV.setVisibility(8);
        this.videoDuration = wwa.BPI() == null ? 0 : ((int) wwa.BPI().m55713H()) * wwa.BPI().m55727h();
        if (com.bytedance.sdk.openadsdk.core.model.rkt.m59493tN(wwa) && wwa.NjR() != null) {
            this.videoDuration = (int) wwa.NjR().m59423Sg();
        } else if (com.bytedance.sdk.openadsdk.core.model.rkt.AlY(wwa) && wwa.NjR() != null) {
            this.videoDuration = (int) wwa.NjR().AlY();
        }
        if (this.videoDuration <= 0) {
            this.videoDuration = 10;
        }
        if (wwa.mo59283Uv() != 8 || wwa.mo59342pq() == null) {
            this.skipTime = C6707lG.AlY().mo59668nc(wwa.mo59342pq().getCodeId());
        } else {
            this.skipTime = C6707lG.AlY().mo59674qO(wwa.mo59342pq().getCodeId());
        }
        if (C6711Ne.m59219tN(wwa)) {
            this.skipTime = C6707lG.AlY().YFl(String.valueOf(wwa.mo59319kU()), wwa.TMt());
            this.videoDuration = wwa.VJb();
        }
        int i3 = this.skipTime;
        this.shouldShowSkipTime = i3 == -1 || i3 >= this.videoDuration;
        if (wwa.mo59368yn()) {
            this.mImgDislike.setVisibility(8);
            this.isVast = true;
        }
        this.mTextViewCountDown.setVisibility(4);
        this.mTextViewCountDown.setText("");
        this.mTextViewCountDown.setEnabled(false);
        this.mTextViewCountDown.setClickable(false);
        initListener();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setListener(InterfaceC6558Sg interfaceC6558Sg) {
        this.mTopListener = interfaceC6558Sg;
    }

    public void setShouldShowSkipTime(boolean z2) {
        this.shouldShowSkipTime = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setShowDislike(boolean z2) {
        View view = this.mImgDislike;
        if (view == null || this.isVast) {
            return;
        }
        view.setVisibility(z2 ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setShowSkip(boolean z2) {
        TextView textView = this.mTextViewCountDown;
        if (textView == null) {
            return;
        }
        if (!z2) {
            textView.setText("");
        }
        if (this.mSkipIV.getVisibility() == 4) {
            return;
        }
        this.hasShowClose = !z2;
        this.mSkipIV.setVisibility((z2 && this.hasCutDown) ? 0 : 8);
        this.mTextViewCountDown.setVisibility(z2 & (TextUtils.isEmpty(this.mTextViewCountDown.getText()) ^ true) ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setShowSound(boolean z2) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setSkipEnable(boolean z2) {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setEnabled(z2);
            this.mSkipIV.setClickable(z2);
            return;
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.setEnabled(z2);
            this.mTextViewCountDown.setClickable(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setSkipInvisiable() {
        this.mTextViewCountDown.setWidth(20);
        this.mTextViewCountDown.setVisibility(4);
        this.mSkipIV.setVisibility(4);
        this.hasShowClose = true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setSkipText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.mTextViewCountDown.setText(charSequence);
        if (this.mTextViewCountDown.getVisibility() != 0) {
            this.mTextViewCountDown.setVisibility(0);
        }
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setSoundMute(boolean z2) {
        Drawable drawableYFl;
        this.mIsSoundMute = z2;
        if (this.mSkipIV != null) {
            drawableYFl = z2 ? C6133qO.m57505tN(getContext(), "tt_reward_full_mute") : C6133qO.m57505tN(getContext(), "tt_reward_full_unmute");
        } else {
            drawableYFl = z2 ? qsH.YFl(getContext(), "tt_mute_wrapper") : qsH.YFl(getContext(), "tt_unmute_wrapper");
        }
        this.mImgSound.setImageDrawable(drawableYFl);
        if (this.mImgSound.getDrawable() != null) {
            this.mImgSound.getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    @SuppressLint({"SetTextI18n"})
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.mProgressStr = charSequence;
        }
        if (this.mSkipIV == null) {
            return;
        }
        this.hasCutDown = true;
        if (this.shouldShowSkipTime) {
            this.mTextViewCountDown.setText(((Object) this.mProgressStr) + "s");
            updateTime(false);
            return;
        }
        String str = (String) this.mProgressStr;
        try {
            int i3 = this.skipTime;
            int i4 = i3 == 0 ? Integer.parseInt(str) : i3 - (this.videoDuration - Integer.parseInt(str));
            if (i4 <= 0) {
                this.mTextViewCountDown.setText(((Object) this.mProgressStr) + "s");
                updateTime(false);
                return;
            }
            if (this.skipTime == 0) {
                updateTime(false);
                return;
            }
            this.mTextViewCountDown.setText(i4 + "s");
            updateTime(true);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void showCloseButton() {
        setSkipInvisiable();
        this.mSkipIV.setVisibility(8);
        this.mCloseBtn.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void showCountDownText() {
        this.mTextViewCountDown.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void showSkipButton() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.mTextViewCountDown.setVisibility(8);
    }
}
