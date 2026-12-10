package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C16489af;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class AcquireRewardPopViewParameters {
    public AcquireRewardPopViewBehaviourListener behaviourListener;
    public String failTip;
    public String failTitle;
    public String language;
    public String placementId;
    public List<String> rightAnswerList;
    public String slideSuccessTitle;
    public String slideTip;
    public String slideTitle;
    public String successTip;
    public String successTitle;
    public String tips;
    public String title;
    public String unitId;
    public int viewType;
    public List<String> wrongAnswerList;
    public int autoDismissTime = 5;
    public int reduceTime = 0;
    public boolean canClickMaskArea = true;
    public int viewBackLayerTopColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFC27A;
    public int viewBackLayerBottomColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FF932B;
    public int viewForegroundTopColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBE2;
    public int viewForegroundBottomColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFE0B5;
    public int buttonBackgroundLightColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FF8B00;
    public int buttonBackgroundDarkColor = AcquireRewardPopViewConst.DEFAULT_COLOR_33EF7601;
    public int titleTextColor = AcquireRewardPopViewConst.DEFAULT_COLOR_E56F19;
    public int tipTextColor = AcquireRewardPopViewConst.DEFAULT_COLOR_89664C;
    public int buttonTextLightColor = -1;
    public int buttonTextDarkColor = AcquireRewardPopViewConst.DEFAULT_COLOR_D26700;
    public int successTipTextColor = -1;
    public int failTipTextColor = -1;
    public int containerBackgroundColor = AcquireRewardPopViewConst.DEFAULT_COLOR_50000000;
    public int successTitleGradientStartColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
    public int successTitleGradientEndColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
    public int successTitleShadowColor = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
    public int successTitleTextSize = 40;
    public float successTitleShadowRadius = 3.0f;
    public float successTitleShadowDx = 1.5f;
    public float successTitleShadowDy = 1.8f;
    public int failTitleGradientStartColor = -1;
    public int failTitleGradientEndColor = AcquireRewardPopViewConst.DEFAULT_COLOR_8B6B45;
    public int failTitleShadowColor = AcquireRewardPopViewConst.DEFAULT_COLOR_3B3127;
    public int failTitleTextSize = 40;
    public float failTitleShadowRadius = 3.0f;
    public float failTitleShadowDx = 1.5f;
    public float failTitleShadowDy = 1.8f;

    /* JADX INFO: loaded from: classes7.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private AcquireRewardPopViewParameters f122436a;

        /* JADX WARN: Code duplicated, block: B:17:0x0048  */
        public Builder(String str, String str2, int i3, String str3) {
            String str4;
            AcquireRewardPopViewParameters acquireRewardPopViewParameters = new AcquireRewardPopViewParameters();
            this.f122436a = acquireRewardPopViewParameters;
            acquireRewardPopViewParameters.placementId = str;
            acquireRewardPopViewParameters.unitId = str2;
            acquireRewardPopViewParameters.viewType = i3;
            acquireRewardPopViewParameters.language = str3;
            if (TextUtils.isEmpty(str3)) {
                str4 = "EN";
            } else if (str3.equalsIgnoreCase("CN")) {
                str4 = "ZH";
            } else if (str3.equalsIgnoreCase("UK")) {
                str4 = "EN";
            } else if (str3.equalsIgnoreCase("JP")) {
                str4 = "JA";
            } else if (str3.equalsIgnoreCase("KR")) {
                str4 = "KO";
            } else {
                str4 = "EN";
            }
            if (str4.equalsIgnoreCase("ZH")) {
                AcquireRewardPopViewParameters acquireRewardPopViewParameters2 = this.f122436a;
                acquireRewardPopViewParameters2.title = AcquireRewardPopViewConst.DEFAULT_QUESTION_TITLE_TEXT_CN;
                acquireRewardPopViewParameters2.tips = AcquireRewardPopViewConst.DEFAULT_QUESTION_TIP_TEXT_CN;
                acquireRewardPopViewParameters2.successTitle = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TITLE_TEXT_CN;
                acquireRewardPopViewParameters2.successTip = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TIP_TEXT_CN;
                acquireRewardPopViewParameters2.failTitle = AcquireRewardPopViewConst.DEFAULT_FAIL_TITLE_TEXT_CN;
                acquireRewardPopViewParameters2.failTip = AcquireRewardPopViewConst.DEFAULT_FAIL_TIP_TEXT_CN;
                acquireRewardPopViewParameters2.slideTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_TITLE_TEXT_CN;
                acquireRewardPopViewParameters2.slideTip = AcquireRewardPopViewConst.DEFAULT_SLIDE_TIP_TEXT_CN;
                acquireRewardPopViewParameters2.slideSuccessTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_SUCCESS_TEXT_CN;
                acquireRewardPopViewParameters2.wrongAnswerList = Arrays.asList(AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_CN);
                return;
            }
            if (str4.equalsIgnoreCase("EN")) {
                AcquireRewardPopViewParameters acquireRewardPopViewParameters3 = this.f122436a;
                acquireRewardPopViewParameters3.title = AcquireRewardPopViewConst.DEFAULT_QUESTION_TITLE_TEXT_EN;
                acquireRewardPopViewParameters3.tips = AcquireRewardPopViewConst.DEFAULT_QUESTION_TIP_TEXT_EN;
                acquireRewardPopViewParameters3.successTitle = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TITLE_TEXT_EN;
                acquireRewardPopViewParameters3.successTip = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TIP_TEXT_EN;
                acquireRewardPopViewParameters3.failTitle = AcquireRewardPopViewConst.DEFAULT_FAIL_TITLE_TEXT_EN;
                acquireRewardPopViewParameters3.failTip = AcquireRewardPopViewConst.DEFAULT_FAIL_TIP_TEXT_EN;
                acquireRewardPopViewParameters3.slideTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_TITLE_TEXT_EN;
                acquireRewardPopViewParameters3.slideTip = AcquireRewardPopViewConst.DEFAULT_SLIDE_TIP_TEXT_EN;
                acquireRewardPopViewParameters3.slideSuccessTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_SUCCESS_TEXT_EN;
                acquireRewardPopViewParameters3.wrongAnswerList = Arrays.asList(AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_EN);
                return;
            }
            if (str4.equalsIgnoreCase("JA")) {
                AcquireRewardPopViewParameters acquireRewardPopViewParameters4 = this.f122436a;
                acquireRewardPopViewParameters4.title = AcquireRewardPopViewConst.DEFAULT_QUESTION_TITLE_TEXT_JP;
                acquireRewardPopViewParameters4.tips = AcquireRewardPopViewConst.DEFAULT_QUESTION_TIP_TEXT_JP;
                acquireRewardPopViewParameters4.successTitle = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TITLE_TEXT_JP;
                acquireRewardPopViewParameters4.successTip = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TIP_TEXT_JP;
                acquireRewardPopViewParameters4.failTitle = AcquireRewardPopViewConst.DEFAULT_FAIL_TITLE_TEXT_JP;
                acquireRewardPopViewParameters4.failTip = AcquireRewardPopViewConst.DEFAULT_FAIL_TIP_TEXT_JP;
                acquireRewardPopViewParameters4.slideTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_TITLE_TEXT_JP;
                acquireRewardPopViewParameters4.slideTip = AcquireRewardPopViewConst.DEFAULT_SLIDE_TIP_TEXT_JP;
                acquireRewardPopViewParameters4.slideSuccessTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_SUCCESS_TEXT_JP;
                acquireRewardPopViewParameters4.wrongAnswerList = Arrays.asList(AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_JP);
                return;
            }
            if (str4.equalsIgnoreCase("KO")) {
                AcquireRewardPopViewParameters acquireRewardPopViewParameters5 = this.f122436a;
                acquireRewardPopViewParameters5.title = AcquireRewardPopViewConst.DEFAULT_QUESTION_TITLE_TEXT_KR;
                acquireRewardPopViewParameters5.tips = AcquireRewardPopViewConst.DEFAULT_QUESTION_TIP_TEXT_KR;
                acquireRewardPopViewParameters5.successTitle = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TITLE_TEXT_KR;
                acquireRewardPopViewParameters5.successTip = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TIP_TEXT_KR;
                acquireRewardPopViewParameters5.failTitle = AcquireRewardPopViewConst.DEFAULT_FAIL_TITLE_TEXT_KR;
                acquireRewardPopViewParameters5.failTip = AcquireRewardPopViewConst.DEFAULT_FAIL_TIP_TEXT_KR;
                acquireRewardPopViewParameters5.slideTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_TITLE_TEXT_KR;
                acquireRewardPopViewParameters5.slideTip = AcquireRewardPopViewConst.DEFAULT_SLIDE_TIP_TEXT_KR;
                acquireRewardPopViewParameters5.slideSuccessTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_SUCCESS_TEXT_KR;
                acquireRewardPopViewParameters5.wrongAnswerList = Arrays.asList(AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_KR);
            }
        }

        public AcquireRewardPopViewParameters build() {
            return this.f122436a;
        }

        public Builder setAutoDismissTime(int i3) {
            this.f122436a.autoDismissTime = i3;
            return this;
        }

        public Builder setBehaviourListener(AcquireRewardPopViewBehaviourListener acquireRewardPopViewBehaviourListener) {
            this.f122436a.behaviourListener = acquireRewardPopViewBehaviourListener;
            return this;
        }

        public Builder setButtonBackgroundDarkColor(int i3) {
            this.f122436a.buttonBackgroundDarkColor = i3;
            return this;
        }

        public Builder setButtonBackgroundLightColor(int i3) {
            this.f122436a.buttonBackgroundLightColor = i3;
            return this;
        }

        public Builder setButtonTextDarkColor(int i3) {
            this.f122436a.buttonTextDarkColor = i3;
            return this;
        }

        public Builder setButtonTextLightColor(int i3) {
            this.f122436a.buttonTextLightColor = i3;
            return this;
        }

        public Builder setCanClickMaskArea(boolean z2) {
            this.f122436a.canClickMaskArea = z2;
            return this;
        }

        public Builder setContainerBackgroundColor(int i3) {
            this.f122436a.containerBackgroundColor = i3;
            return this;
        }

        public Builder setFailTip(String str) {
            this.f122436a.failTip = str;
            return this;
        }

        public Builder setFailTipTextColor(int i3) {
            this.f122436a.failTipTextColor = i3;
            return this;
        }

        public Builder setFailTitle(String str) {
            this.f122436a.failTitle = str;
            return this;
        }

        public Builder setFailTitleGradientEndColor(int i3) {
            this.f122436a.failTitleGradientEndColor = i3;
            return this;
        }

        public Builder setFailTitleGradientStartColor(int i3) {
            this.f122436a.failTitleGradientStartColor = i3;
            return this;
        }

        public Builder setFailTitleShadowColor(int i3) {
            this.f122436a.failTitleShadowColor = i3;
            return this;
        }

        public Builder setFailTitleShadowDx(float f3) {
            this.f122436a.failTitleShadowDx = f3;
            return this;
        }

        public Builder setFailTitleShadowDy(float f3) {
            this.f122436a.failTitleShadowDy = f3;
            return this;
        }

        public Builder setFailTitleShadowRadius(float f3) {
            this.f122436a.failTitleShadowRadius = f3;
            return this;
        }

        public Builder setFailTitleTextSize(int i3) {
            this.f122436a.failTitleTextSize = i3;
            return this;
        }

        public Builder setReduceTime(int i3) {
            this.f122436a.reduceTime = i3;
            return this;
        }

        public Builder setRightAnswerList(ArrayList<String> arrayList) {
            this.f122436a.rightAnswerList = arrayList;
            return this;
        }

        public Builder setSlideSuccessTitle(String str) {
            this.f122436a.slideSuccessTitle = str;
            return this;
        }

        public Builder setSlideTip(String str) {
            this.f122436a.slideTip = str;
            return this;
        }

        public Builder setSlideTitle(String str) {
            this.f122436a.slideTitle = str;
            return this;
        }

        public Builder setSuccessTip(String str) {
            this.f122436a.successTip = str;
            return this;
        }

        public Builder setSuccessTipTextColor(int i3) {
            this.f122436a.successTipTextColor = i3;
            return this;
        }

        public Builder setSuccessTitle(String str) {
            this.f122436a.successTitle = str;
            return this;
        }

        public Builder setSuccessTitleGradientEndColor(int i3) {
            this.f122436a.successTitleGradientEndColor = i3;
            return this;
        }

        public Builder setSuccessTitleGradientStartColor(int i3) {
            this.f122436a.successTitleGradientStartColor = i3;
            return this;
        }

        public Builder setSuccessTitleShadowColor(int i3) {
            this.f122436a.successTitleShadowColor = i3;
            return this;
        }

        public Builder setSuccessTitleShadowDx(float f3) {
            this.f122436a.successTitleShadowDx = f3;
            return this;
        }

        public Builder setSuccessTitleShadowDy(float f3) {
            this.f122436a.successTitleShadowDy = f3;
            return this;
        }

        public Builder setSuccessTitleShadowRadius(float f3) {
            this.f122436a.successTitleShadowRadius = f3;
            return this;
        }

        public Builder setSuccessTitleTextSize(int i3) {
            this.f122436a.successTitleTextSize = i3;
            return this;
        }

        public Builder setTipTextColor(int i3) {
            this.f122436a.tipTextColor = i3;
            return this;
        }

        public Builder setTips(String str) {
            this.f122436a.tips = str;
            return this;
        }

        public Builder setTitle(String str) {
            this.f122436a.title = str;
            return this;
        }

        public Builder setTitleTextColor(int i3) {
            this.f122436a.titleTextColor = i3;
            return this;
        }

        public Builder setViewBackLayerBottomColor(int i3) {
            this.f122436a.viewBackLayerBottomColor = i3;
            return this;
        }

        public Builder setViewBackLayerTopColor(int i3) {
            this.f122436a.viewBackLayerTopColor = i3;
            return this;
        }

        public Builder setViewForegroundBottomColor(int i3) {
            this.f122436a.viewForegroundBottomColor = i3;
            return this;
        }

        public Builder setViewForegroundTopColor(int i3) {
            this.f122436a.viewForegroundTopColor = i3;
            return this;
        }

        public Builder setWrongAnswerList(ArrayList<String> arrayList) {
            this.f122436a.wrongAnswerList = arrayList;
            return this;
        }
    }

    public static Builder builder(String str, String str2, int i3, String str3) {
        if (TextUtils.isEmpty(str2)) {
            C16489af.m112967b("AcquireRewardPopViewParameters", "Unit id must not null.");
            return null;
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "EN";
        }
        return new Builder(str, str2, i3, str3);
    }
}
