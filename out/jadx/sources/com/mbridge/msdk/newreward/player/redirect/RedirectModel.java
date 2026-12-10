package com.mbridge.msdk.newreward.player.redirect;

import android.content.Context;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newreward.function.p303e.C16774f;
import com.mbridge.msdk.newreward.p288a.C16674f;
import com.mbridge.msdk.videocommon.p340b.C17513c;

/* JADX INFO: loaded from: classes4.dex */
public class RedirectModel {
    private CampaignEx campaignEx;
    public int clickSenario = 0;
    public Context context;
    private int currPercentAge;
    public C16674f devExtraData;
    private int endScreenType;
    private int percentRate;
    public RedirectType redirectType;
    public C17513c reward;
    public C16774f settingModel;
    public String unitId;
    private int videoSourceCompleteTime;
    public float xInScreen;
    public float yInScreen;

    public CampaignEx getCampaignEx() {
        return this.campaignEx;
    }

    public int getClickSenario() {
        return this.clickSenario;
    }

    public Context getContext() {
        return this.context;
    }

    public int getCurrPercentAge() {
        return this.currPercentAge;
    }

    public C16674f getDevExtraData() {
        return this.devExtraData;
    }

    public int getEndScreenType() {
        return this.endScreenType;
    }

    public int getPercentRate() {
        return this.percentRate;
    }

    public RedirectType getRedirectType() {
        return this.redirectType;
    }

    public C17513c getReward() {
        return this.reward;
    }

    public C16774f getSettingModel() {
        return this.settingModel;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public int getVideoSourceCompleteTime() {
        return this.videoSourceCompleteTime;
    }

    public int getxInScreen() {
        return C16494ak.m113043b(C16315c.m112030m().m111984c(), this.xInScreen);
    }

    public int getyInScreen() {
        return C16494ak.m113043b(C16315c.m112030m().m111984c(), this.yInScreen);
    }

    public void setCampaignEx(CampaignEx campaignEx) {
        this.campaignEx = campaignEx;
    }

    public void setClickSenario(int i3) {
        this.clickSenario = i3;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void setCurrPercentAge(int i3) {
        this.currPercentAge = i3;
    }

    public void setDevExtraData(C16674f c16674f) {
        this.devExtraData = c16674f;
    }

    public void setEndScreenType(int i3) {
        this.endScreenType = i3;
    }

    public void setPercentRate(int i3) {
        this.percentRate = i3;
    }

    public RedirectModel setRedirectType(RedirectType redirectType) {
        this.redirectType = redirectType;
        return this;
    }

    public void setReward(C17513c c17513c) {
        this.reward = c17513c;
    }

    public void setSettingModel(C16774f c16774f) {
        this.settingModel = c16774f;
        if (c16774f == null || c16774f.m114171b() == null) {
            return;
        }
        setEndScreenType(c16774f.m114171b().m115854q());
    }

    public void setUnitId(String str) {
        this.unitId = str;
    }

    public void setVideoSourceCompleteTime(int i3) {
        this.videoSourceCompleteTime = i3;
    }

    public void setxInScreen(float f3) {
        this.xInScreen = f3;
    }

    public void setyInScreen(float f3) {
        this.yInScreen = f3;
    }
}
