package com.mbridge.msdk.newreward.player.presenter;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.player.imodel.IPlayModel;
import com.mbridge.msdk.newreward.player.iview.IBaseView;
import com.mbridge.msdk.newreward.player.iview.IPlayTempleView;
import com.mbridge.msdk.newreward.player.redirect.RedirectModel;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import io.appmetrica.analytics.impl.C23480G2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes11.dex */
public abstract class BaseTemplatePresenter extends AbsPresenter implements VideoPlayerStatusListener {
    private static final int AD_SCAPE_VALUE = 1;
    private static final int VIDEO_ERROR_RULE_VALUE = 1;
    private final String TAG;
    boolean closeBtnVisible;
    int currentPlayProgress;
    boolean dialogContinueClicked;
    boolean hasIteratorPercentage;
    IPlayTempleView iView;
    boolean isAlertShowing;
    boolean isCloseBtnClicked;
    private ConcurrentHashMap<Integer, Integer> omsdkPercentageMap;
    private ConcurrentHashMap<Integer, Integer> percentageMap;
    public boolean playTemplateRanderSuccess;
    IPlayModel playTempleModel;
    private boolean progressHasDoAdSuccess;
    int videoCompleteTime;
    int videoSkipTime;
    int videoTotalLength;

    public BaseTemplatePresenter(IBaseView iBaseView) {
        super(iBaseView);
        this.TAG = "BaseTemplatePresenter";
        this.closeBtnVisible = false;
        this.isCloseBtnClicked = false;
        this.hasIteratorPercentage = false;
        this.percentageMap = new ConcurrentHashMap<>();
        this.omsdkPercentageMap = new ConcurrentHashMap<>();
        this.progressHasDoAdSuccess = false;
        this.playTemplateRanderSuccess = true;
        this.isAlertShowing = false;
        this.dialogContinueClicked = false;
    }

    private void advImpList(int i3) {
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx == null || campaignEx.getAdvImpList() == null) {
            return;
        }
        try {
            if (this.campaignEx.getAdvImpList().isEmpty()) {
                return;
            }
            this.redirectModel.setCurrPercentAge(i3);
            this.playTempleModel.eventAdvImpList(this.redirectModel);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    private void callbackAdClose() {
        if (isIVRewardEnable()) {
            this.playTempleModel.onAdCloseWithIVReward(this.mBridgeIds, this.adapterModel.m113700ab(), this.ivRewardAlertViewStatus);
        }
        adClosed();
        if (this.isCloseBtnClicked) {
            this.playTempleModel.eventTrackingForClose(this.redirectModel);
        }
        if (!this.isIV && !this.adapterModel.m113679X() && this.adapterModel.m113700ab()) {
            this.adapterModel.m113741i(true);
            this.playTempleModel.eventAddReward(this.redirectModel);
        }
        finish(true);
    }

    private void checkOMSdkProgress(int i3, int i4) {
        try {
            if (this.playTempleModel != null) {
                if (this.omsdkPercentageMap.isEmpty()) {
                    for (int i5 = 0; i5 <= 100; i5 += 25) {
                        this.omsdkPercentageMap.put(Integer.valueOf((i4 * i5) / 100), Integer.valueOf(i5));
                    }
                }
                if (i3 == 1 && this.omsdkPercentageMap.contains(0)) {
                    i3 = 0;
                }
                if (this.omsdkPercentageMap.containsKey(Integer.valueOf(i3))) {
                    int iIntValue = this.omsdkPercentageMap.get(Integer.valueOf(i3)).intValue();
                    this.omsdkPercentageMap.remove(Integer.valueOf(i3));
                    this.playTempleModel.checkOMSdkProgress(iIntValue, i4);
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    private void checkPlayCloseBtnState(int i3, int i4) {
        int i5;
        int i6;
        int i7;
        if (i3 == i4) {
            this.closeBtnVisible = true;
            this.iView.setAdCloseVisibility(true);
        }
        if (!this.adapterModel.m113700ab() && (i7 = this.videoCompleteTime) > 0 && i3 > i7) {
            this.adapterModel.m113749m(true);
        }
        if ((this.closeBtnVisible || (i6 = this.videoSkipTime) < 0 || i3 < i6) && ((i5 = this.videoCompleteTime) <= 0 || i3 <= i5)) {
            return;
        }
        this.closeBtnVisible = true;
        this.iView.setAdCloseVisibility(true);
    }

    private void checkTrackingForPlayPercentage(int i3, int i4) {
        ConcurrentHashMap<Integer, Integer> concurrentHashMap;
        ConcurrentHashMap<Integer, Integer> concurrentHashMap2;
        try {
            if (!this.hasIteratorPercentage && (concurrentHashMap2 = this.percentageMap) != null && concurrentHashMap2.isEmpty()) {
                this.hasIteratorPercentage = true;
                Iterator<Map<Integer, String>> it = this.campaignEx.getNativeVideoTracking().m112360i().iterator();
                while (it.hasNext()) {
                    for (Map.Entry<Integer, String> entry : it.next().entrySet()) {
                        this.percentageMap.put(Integer.valueOf((int) ((entry.getKey().intValue() / 100.0f) * i4)), entry.getKey());
                    }
                }
            }
            if (i3 == 1 && (concurrentHashMap = this.percentageMap) != null && concurrentHashMap.containsKey(0)) {
                i3 = 0;
            }
            ConcurrentHashMap<Integer, Integer> concurrentHashMap3 = this.percentageMap;
            if (concurrentHashMap3 == null || !concurrentHashMap3.containsKey(Integer.valueOf(i3))) {
                return;
            }
            int iIntValue = this.percentageMap.get(Integer.valueOf(i3)).intValue();
            this.percentageMap.remove(Integer.valueOf(i3));
            this.redirectModel.setPercentRate(iIntValue);
            this.playTempleModel.eventTrackingForPlayPercentage(this.redirectModel, iIntValue);
        } catch (Exception e3) {
            C16489af.m112967b("BaseTemplatePresenter", e3.getMessage());
        }
    }

    private void closeOrShowHalfEndCard() {
        C16727c c16727c = this.commandManager;
        c16727c.m114017g(c16727c.m113995a("add_temple", "HALF_TEMPLATE_EC", "adapter_model", this.adapterModel, "parent_temple", this.data.getRootViewGroup()), EnumC16730f.SHOW_ADD_TEMPLE);
        this.iView.removeTempleFromSuperView(this.data.getRootViewGroup());
    }

    private void doVideoEndTypeLogic() {
        try {
            int i3 = this.videoEndType;
            if (i3 == 1) {
                callbackAdClose();
                return;
            }
            if (i3 == 2) {
                showEndCard("");
                return;
            }
            if (i3 == 3) {
                showEndCard("VAST");
                return;
            }
            if (i3 == 4) {
                showEndCard("SHOW_CLICK_URL");
                IPlayModel iPlayModel = this.playTempleModel;
                if (iPlayModel != null) {
                    iPlayModel.eventTrackingForClick(this.redirectModel);
                    this.playTempleModel.eventNoticeUrl(this.redirectModel, 2);
                    this.playTempleModel.onAdClick(this.mBridgeIds);
                    return;
                }
                return;
            }
            if (i3 != 5) {
                if (i3 != 100) {
                    showEndCard("");
                    return;
                } else {
                    showEndCard("404");
                    return;
                }
            }
            C16191c.m111609d(this.context, C16191c.m111601a(this.campaignEx.getClickURL(), "-999", "-999"));
            IPlayModel iPlayModel2 = this.playTempleModel;
            if (iPlayModel2 != null) {
                iPlayModel2.eventTrackingForClick(this.redirectModel);
                this.playTempleModel.eventNoticeUrl(this.redirectModel, 2);
                this.playTempleModel.onAdClick(this.mBridgeIds);
            }
            callbackAdClose();
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
            finish(true);
        }
    }

    private void initCountDown() {
        C16727c c16727c = this.commandManager;
        Object objM114009d = c16727c.m114009d(c16727c.m113995a("videoCompleteTime", Integer.valueOf(this.videoCompleteTime)), EnumC16730f.TEMP_PLAY_START_COUNT_DOWN);
        if (this.iView.getCountDownView() != null) {
            try {
                if (objM114009d instanceof Map) {
                    Map map = (Map) objM114009d;
                    int iIntValue = ((Integer) map.get("width")).intValue();
                    int iIntValue2 = ((Integer) map.get("height")).intValue();
                    int iIntValue3 = ((Integer) map.get(C23480G2.f163257g)).intValue();
                    int iIntValue4 = ((Integer) map.get("padding")).intValue();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.iView.getCountDownView().getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = iIntValue;
                        layoutParams.height = iIntValue2;
                    }
                    this.iView.setCountDown("", iIntValue4, iIntValue3, layoutParams);
                }
            } catch (Throwable th) {
                C16489af.m112967b("BaseTemplatePresenter", th.getMessage());
            }
        }
    }

    private void setCountDownInfo(int i3, int i4) {
        try {
            C16727c c16727c = this.commandManager;
            Object objM114009d = c16727c.m114009d(c16727c.m113995a("campaign", this.campaignEx, "isIV", Boolean.valueOf(this.isIV), "videoCompleteTime", Integer.valueOf(this.videoCompleteTime), "videoSkipTime", Integer.valueOf(this.videoSkipTime), "curPlayPosition", Integer.valueOf(i3), "allDuration", Integer.valueOf(i4)), EnumC16730f.TEMP_PLAY_PROGRESS_COUNT_DOWN);
            if ((objM114009d instanceof Map) && ((Integer) ((Map) objM114009d).get("valueVisible")).intValue() == 0) {
                this.iView.setCountDown((String) ((Map) objM114009d).get("countMsg"), 0, 0, null);
            }
            IPlayTempleView iPlayTempleView = this.iView;
            if (iPlayTempleView == null || iPlayTempleView.getPrivacyButton() == null) {
                return;
            }
            this.iView.getPrivacyButton().setTag(String.valueOf(i3));
        } catch (Exception e3) {
            C16489af.m112967b("BaseTemplatePresenter", e3.getMessage());
        }
    }

    private void setSegmentsProgressBarState() {
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx != null && campaignEx.getProgressBarShow() == 1) {
            this.iView.setSegmentsProgressBar(0);
        }
    }

    private void setSkipAndCompleteTime(int i3) {
        if (this.campaignEx.getVst() > -2) {
            this.videoSkipTime = this.campaignEx.getVst();
        } else if (this.adapterModel.m113764x().m114171b() != null) {
            this.videoSkipTime = this.adapterModel.m113764x().m114171b().m115830e();
        }
        int videoCompleteTime = this.campaignEx.getVideoCompleteTime();
        this.videoCompleteTime = videoCompleteTime;
        if (videoCompleteTime <= 0) {
            this.videoCompleteTime = i3;
        }
    }

    private void showEndCard(String str) {
        try {
            C16727c c16727c = this.commandManager;
            if (TextUtils.isEmpty(str)) {
                str = this.adapterModel.m113708aj();
            }
            c16727c.m114017g(c16727c.m113995a("add_temple", str, "adapter_model", this.adapterModel, "template_type", 18, "parent_temple", this.data.getRootViewGroup()), EnumC16730f.SHOW_ADD_TEMPLE);
            this.iView.removeTempleFromSuperView(this.data.getRootViewGroup());
            finish(false);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    private void showIVRewardDialogOnPlayMode() {
        if (isIVRewardEnable() && this.ivRewardAlertViewStatus == C16393a.f123058F && this.ivRewardMode == C16393a.f123061I) {
            int i3 = this.ivRewardValueType;
            if (i3 == C16393a.f123062J && ((int) ((this.currentPlayProgress / this.videoTotalLength) * 100.0f)) >= this.ivRewardValue) {
                onPause();
                this.ivRewardAlertViewStatus = C16393a.f123059G;
                this.iView.setAlertViewType(this.adapterModel.m113663H(), 0, this.ivRewardMode);
                this.iView.alertShow();
                return;
            }
            if (i3 != C16393a.f123063K || this.currentPlayProgress < this.ivRewardValue) {
                return;
            }
            onPause();
            this.ivRewardAlertViewStatus = C16393a.f123059G;
            this.iView.setAlertViewType(this.adapterModel.m113663H(), 0, this.ivRewardMode);
            this.iView.alertShow();
        }
    }

    private void updatePlayCampaignFrequence() {
        this.commandManager.m114001a(this.adapterModel, "PlayFrequenceReceiver");
    }

    private void updateSegmentsProgressBar(int i3, int i4) {
        try {
            if (this.iView.getSegmentsProgressBar() == null || this.iView.getSegmentsProgressBar().getVisibility() != 0) {
                return;
            }
            this.iView.getSegmentsProgressBar().setProgress((i3 * 100) / i4, 0);
        } catch (Exception e3) {
            C16489af.m112967b("BaseTemplatePresenter", e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void adClosed() {
        if (this.adapterModel.m113699aa()) {
            return;
        }
        this.adapterModel.m113747l(true);
        if (this.reward != null) {
            this.playTempleModel.onAdClose(this.mBridgeIds, new RewardInfo(this.adapterModel.m113700ab(), this.reward.m115751a(), String.valueOf(this.reward.m115754b())), 1);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void adShowFail(String str, int i3) {
        if (this.adapterModel.m113680Y()) {
            return;
        }
        this.adapterModel.m113742j(true);
        super.adShowFail(str, i3);
        IPlayModel iPlayModel = this.playTempleModel;
        if (iPlayModel != null) {
            iPlayModel.onShowFail(this.mBridgeIds, str, i3);
        }
        finish(true);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void adShowSuccess() {
        if (this.adapterModel.m113680Y()) {
            return;
        }
        super.adShowSuccess();
        if (!this.adapterModel.m113706ah()) {
            this.playTempleModel.onAdShow(this.mBridgeIds);
            this.playTempleModel.eventOnlyImpression(this.redirectModel);
        }
        this.playTempleModel.eventImpression(this.redirectModel);
        updatePlayCampaignFrequence();
        this.playTempleModel.eventPvUrls(this.redirectModel);
        this.playTempleModel.eventTrackingForImpression(this.redirectModel);
        this.playTempleModel.eventAdUrlList(this.redirectModel);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        if (view.getId() == filterFindViewId(false, "mbridge_alertview_close_button")) {
            if (isIVRewardEnable()) {
                this.ivRewardAlertViewStatus = C16393a.f123056D;
            }
            this.isCloseBtnClicked = true;
            this.isAlertShowing = false;
            closeAdOrShowEndCard();
            this.iView.alertDismiss();
            return;
        }
        if (view.getId() == filterFindViewId(false, "mbridge_alertview_continue_button")) {
            if (isIVRewardEnable()) {
                this.ivRewardAlertViewStatus = C16393a.f123057E;
                this.dialogContinueClicked = true;
                this.iView.setAdCloseVisibility(false);
            }
            this.isAlertShowing = false;
            this.iView.alertDismiss();
        }
    }

    public void closeAdOrShowEndCard() {
        if (isIVRewardEnable()) {
            this.adapterModel.m113713b(this.ivRewardAlertViewStatus);
        }
        if (this.videoSkipResult == 2) {
            doVideoEndTypeLogic();
        } else {
            callbackAdClose();
        }
        if (this.isCloseBtnClicked) {
            this.playTempleModel.eventTrackingForClose(this.redirectModel);
        }
    }

    public int getBufferTimeout() {
        try {
            C17517a c17517aM114169a = this.adapterModel.m113764x().m114169a();
            if (c17517aM114169a != null) {
                return (int) c17517aM114169a.m115776h();
            }
            return 5;
        } catch (Throwable th) {
            th.printStackTrace();
            return 5;
        }
    }

    public void handleInterceptTouchEvent(MotionEvent motionEvent) {
        RedirectModel redirectModel = this.redirectModel;
        if (redirectModel == null || motionEvent == null) {
            return;
        }
        redirectModel.setxInScreen(motionEvent.getRawX());
        this.redirectModel.setyInScreen(motionEvent.getRawY());
    }

    public boolean isHalfScreenOffer() {
        CampaignEx campaignEx = this.campaignEx;
        return campaignEx != null && campaignEx.getAdSpaceT() == 2;
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingEnd() {
        IPlayModel iPlayModel = this.playTempleModel;
        if (iPlayModel != null) {
            iPlayModel.onBufferingEnd();
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingStart(String str) {
        IPlayModel iPlayModel = this.playTempleModel;
        if (iPlayModel != null) {
            iPlayModel.onBufferingStart(str);
        }
    }

    public void onCloseButtonClick() {
        if (this.isIV) {
            this.isCloseBtnClicked = true;
            if (this.campaignEx.getAdSpaceT() != 2) {
                showIVRewardDialogOnCloseMode();
            }
        } else if (this.adapterModel.m113700ab()) {
            this.isCloseBtnClicked = true;
            closeAdOrShowEndCard();
            return;
        } else if (this.closeAlert == 1) {
            this.isAlertShowing = true;
            this.iView.setAlertViewType(this.adapterModel.m113663H(), 1, -1);
            this.iView.alertShow();
        } else {
            this.isCloseBtnClicked = true;
            closeAdOrShowEndCard();
        }
        if (this.adapterModel.m113700ab()) {
            return;
        }
        this.playTempleModel.skipped();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void onDestroy() {
        IPlayModel iPlayModel;
        super.onDestroy();
        if (!this.adapterModel.m113680Y()) {
            this.adapterModel.m113742j(true);
            super.adShowFail(C16308a.m111939a(890003), 890003);
            IPlayModel iPlayModel2 = this.playTempleModel;
            if (iPlayModel2 != null) {
                iPlayModel2.onShowFail(this.mBridgeIds, C16308a.m111939a(890003), 890003);
            }
        }
        if (this.adapterModel.m113699aa()) {
            return;
        }
        this.adapterModel.m113747l(true);
        if (this.reward == null || (iPlayModel = this.playTempleModel) == null) {
            return;
        }
        iPlayModel.onAdClose(this.mBridgeIds, new RewardInfo(this.adapterModel.m113700ab(), this.reward.m115751a(), String.valueOf(this.reward.m115754b())), 1);
    }

    public void onPause() {
        this.iView.pause();
        if (this.isCloseBtnClicked || this.adapterModel.m113700ab()) {
            return;
        }
        this.playTempleModel.eventTrackingForPause(this.redirectModel);
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayCompleted() {
        this.adapterModel.m113749m(true);
        this.playTempleModel.onVideoComplete(this.mBridgeIds);
        if (this.campaignEx.getAdSpaceT() != 1) {
            closeOrShowHalfEndCard();
            return;
        }
        if (isIVRewardEnable()) {
            this.adapterModel.m113713b(this.ivRewardAlertViewStatus);
        }
        doVideoEndTypeLogic();
        if (this.isCloseBtnClicked) {
            this.playTempleModel.eventTrackingForClose(this.redirectModel);
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayError(String str) {
        this.playTempleModel.eventTrackingForPlayError(this.redirectModel, str);
        if (this.adapterModel.m113764x().m114171b().m115813C() != 1) {
            adShowFail(C16308a.m111939a(890004), 890004);
            return;
        }
        if (!this.progressHasDoAdSuccess) {
            this.progressHasDoAdSuccess = true;
            adShowSuccess();
        }
        if (this.campaignEx.getAdSpaceT() == 1) {
            closeAdOrShowEndCard();
        } else {
            closeOrShowHalfEndCard();
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgress(int i3, int i4) {
        if (this.iView == null || this.campaignEx == null) {
            return;
        }
        try {
            this.currentPlayProgress = i3;
            this.videoTotalLength = i4 == 0 ? 1 : i4;
            adShowSuccess();
            advImpList(i3);
            setCountDownInfo(i3, i4);
            if (isIVRewardEnable()) {
                showIVRewardDialogOnPlayMode();
            }
            updateSegmentsProgressBar(i3, i4);
            checkOMSdkProgress(i3, i4);
            checkPlayCloseBtnState(i3, i4);
            checkTrackingForPlayPercentage(this.currentPlayProgress, i4);
        } catch (Exception e3) {
            C16489af.m112967b("BaseTemplatePresenter", e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgressMS(int i3, int i4) {
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlaySetDataSourceError(String str) {
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayStarted(int i3) {
        if (this.iView == null || this.campaignEx == null) {
            return;
        }
        try {
            setSkipAndCompleteTime(i3);
            initCountDown();
            this.iView.setMuteState(this.adapterModel.m113670O() == 2);
            setSegmentsProgressBarState();
        } catch (Exception e3) {
            C16489af.m112967b("BaseTemplatePresenter", e3.getMessage());
        }
    }

    public void onResume() {
        this.iView.resume();
        this.playTempleModel.eventTrackingForResume(this.redirectModel);
    }

    public void showIVRewardDialogOnCloseMode() {
        if (!isIVRewardEnable()) {
            closeAdOrShowEndCard();
            return;
        }
        if (this.ivRewardMode == C16393a.f123060H) {
            int i3 = this.ivRewardValueType;
            if (i3 == C16393a.f123062J && ((int) ((this.currentPlayProgress / this.videoTotalLength) * 100.0f)) >= this.ivRewardValue) {
                closeAdOrShowEndCard();
            } else if (i3 == C16393a.f123063K && this.currentPlayProgress >= this.ivRewardValue) {
                closeAdOrShowEndCard();
            } else {
                this.iView.setAlertViewType(this.adapterModel.m113663H(), 0, this.ivRewardMode);
                this.iView.alertShow();
            }
        }
    }
}
