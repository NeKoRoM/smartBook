package com.bytedance.sdk.openadsdk.component.reward.top;

import android.view.View;

/* JADX INFO: loaded from: classes11.dex */
public interface YFl<T extends View> {
    void clickSkip();

    void clickSound();

    View getCloseButton();

    void setListener(InterfaceC6558Sg interfaceC6558Sg);

    void setShowDislike(boolean z2);

    void setShowSkip(boolean z2);

    void setShowSound(boolean z2);

    void setSkipEnable(boolean z2);

    void setSkipInvisiable();

    void setSkipText(CharSequence charSequence);

    void setSoundMute(boolean z2);

    void setTime(CharSequence charSequence, CharSequence charSequence2);

    void showCloseButton();

    void showCountDownText();

    void showSkipButton();
}
