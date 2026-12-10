package com.mbridge.msdk.newreward.player.presenter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.C16728d;
import com.mbridge.msdk.newreward.function.p302d.C16768c;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.player.iview.IBaseView;
import com.mbridge.msdk.newreward.player.iview.IMetaData;
import com.mbridge.msdk.newreward.player.redirect.RedirectModel;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import com.mbridge.msdk.videocommon.p342d.C17519c;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbsPresenter {
    int TEMPLATE_MARK_TYPE;
    C16673e adapterModel;
    CampaignEx campaignEx;
    int closeAlert;
    C16727c commandManager;
    Context context;
    IMetaData data;
    boolean isIV;
    boolean is_dy;
    int ivRewardAlertViewStatus = C16393a.f123058F;
    int ivRewardMode;
    int ivRewardValue;
    int ivRewardValueType;
    MBridgeIds mBridgeIds;
    View moreOfferTemp;
    RedirectModel redirectModel;
    C17513c reward;
    RewardVideoListener rewardVideoListener;
    ViewGroup rootParentView;
    int videoEndType;
    int videoSkipResult;
    int videoSkipTime;

    /* JADX WARN: Multi-variable type inference failed */
    public AbsPresenter(IBaseView iBaseView) {
        ViewGroup viewGroup = (ViewGroup) iBaseView;
        this.rootParentView = viewGroup;
        Context context = viewGroup.getContext();
        this.context = context;
        IMetaData iMetaData = (IMetaData) context;
        this.data = iMetaData;
        this.adapterModel = (C16673e) iMetaData.getDate();
        this.commandManager = C16728d.m114020a().m114024b();
        this.campaignEx = this.adapterModel.m113676U();
        this.mBridgeIds = this.adapterModel.m113674S();
        this.rewardVideoListener = this.adapterModel.m113666K();
        RedirectModel redirectModel = new RedirectModel();
        this.redirectModel = redirectModel;
        redirectModel.setCampaignEx(this.campaignEx);
        this.redirectModel.setContext(this.context);
        this.redirectModel.setSettingModel(this.adapterModel.m113764x());
        this.redirectModel.setUnitId(this.adapterModel.m113663H());
        this.redirectModel.setDevExtraData(this.adapterModel.m113678W());
        prepareShowParameter();
        buildReward("");
    }

    private void buildReward(String str) {
        if (this.campaignEx == null) {
            return;
        }
        this.reward = C17513c.m115749b(str);
        C17519c c17519cM114171b = this.adapterModel.m113764x().m114171b();
        if (c17519cM114171b != null) {
            this.reward.m115752a(c17519cM114171b.m115846m());
            this.reward.m115753a(c17519cM114171b.m115848n());
        }
        C17513c c17513c = this.reward;
        if (c17513c != null && c17513c.m115754b() <= 0) {
            this.reward.m115752a(1);
        }
        try {
            if (this.campaignEx.getRewardPlus() != null) {
                RewardPlus rewardPlus = this.campaignEx.getRewardPlus();
                if (!TextUtils.isEmpty(rewardPlus.getName()) && rewardPlus.getAmount() > 0) {
                    C17513c c17513c2 = new C17513c(rewardPlus.getName(), rewardPlus.getAmount());
                    this.reward = c17513c2;
                    if (c17513c2.m115754b() < 0) {
                        this.reward.m115752a(1);
                    }
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        RedirectModel redirectModel = this.redirectModel;
        if (redirectModel != null) {
            redirectModel.setReward(this.reward);
        }
    }

    private void prepareShowParameter() {
        if (this.campaignEx == null) {
            return;
        }
        boolean z2 = (this.adapterModel.m113738h() == 0 ? this.campaignEx.getAdType() : this.adapterModel.m113738h()) == 287;
        this.isIV = z2;
        if (z2) {
            this.ivRewardMode = this.adapterModel.m113667L();
            this.ivRewardValueType = this.adapterModel.m113761u();
            this.ivRewardValue = this.adapterModel.m113762v();
        }
        this.closeAlert = this.adapterModel.m113764x().m114171b().m115838i();
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx == null || campaignEx.getVst() <= -2) {
            this.videoSkipTime = this.adapterModel.m113764x().m114171b().m115830e();
        } else {
            this.videoSkipTime = this.campaignEx.getVst();
        }
        this.videoSkipResult = this.adapterModel.m113764x().m114171b().m115832f();
        this.videoEndType = this.campaignEx.getVideo_end_type();
    }

    public void adClosed() {
    }

    public void adShowFail(String str, int i3) {
        C16673e c16673e = this.adapterModel;
        if (c16673e != null) {
            c16673e.m113742j(true);
            C16768c.m114128a().m114130b().m114115a(this.adapterModel.m113738h(), this.adapterModel.m113658C(), this.adapterModel.m113663H(), this.adapterModel.m113662G(), 7);
        }
    }

    public void adShowSuccess() {
        C16673e c16673e = this.adapterModel;
        if (c16673e != null) {
            c16673e.m113742j(true);
            C16768c.m114128a().m114130b().m114115a(this.adapterModel.m113738h(), this.adapterModel.m113658C(), this.adapterModel.m113663H(), this.adapterModel.m113662G(), 6);
        }
    }

    public void click(View view) {
    }

    public int filterFindViewId(boolean z2, String str) {
        return z2 ? findDyID(str) : findID(str);
    }

    public int findDyID(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    public int findID(String str) {
        return C16526x.m113181a(this.context.getApplicationContext(), str, "id");
    }

    public abstract void finish(boolean z2);

    public abstract void getView();

    public abstract void initDataForView(C17247a c17247a);

    protected boolean isIVRewardEnable() {
        if (!this.isIV) {
            return false;
        }
        int i3 = this.ivRewardMode;
        return i3 == C16393a.f123061I || i3 == C16393a.f123060H;
    }

    public boolean isNotNULL(View... viewArr) {
        if (viewArr == null) {
            return false;
        }
        int length = viewArr.length;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < length) {
            if (viewArr[i3] == null) {
                return false;
            }
            i3++;
            z2 = true;
        }
        return z2;
    }

    public void onDestroy() {
    }

    public abstract void releaseSource();
}
