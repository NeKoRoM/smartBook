package com.mbridge.msdk.newreward.player.presenter;

import android.app.Activity;
import android.content.Context;
import android.widget.RelativeLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.player.imodel.IBigTempModel;
import com.mbridge.msdk.newreward.player.iview.IBaseView;
import com.mbridge.msdk.newreward.player.model.BigTemplateModel;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17249b;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17258d;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p332j.C17276c;
import java.lang.reflect.Proxy;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class BigTemplatePresenter extends AbsPresenter implements InterfaceC17258d {
    BigTemplateModel bigTemplateModel;
    IBigTempModel iBigTempModel;
    IBaseView iView;
    CampaignEx.C16376c rewardTemplateMode;
    int videoTemplateCode;

    public BigTemplatePresenter(IBaseView iBaseView) {
        super(iBaseView);
        this.videoTemplateCode = 904;
        this.redirectModel.setCampaignEx(getDefaultCampaign(this.adapterModel));
        this.TEMPLATE_MARK_TYPE = 1;
        this.iView = iBaseView;
        BigTemplateModel bigTemplateModel = new BigTemplateModel(this.commandManager, this.rewardVideoListener);
        this.bigTemplateModel = bigTemplateModel;
        this.iBigTempModel = (IBigTempModel) Proxy.newProxyInstance(bigTemplateModel.getClass().getClassLoader(), new Class[]{IBigTempModel.class}, new C16784e(this.bigTemplateModel, this.adapterModel, this.commandManager));
    }

    private CampaignEx getDefaultCampaign(C16673e c16673e) {
        try {
            if (c16673e.m113659D() == null || c16673e.m113659D().m114133a() == null || c16673e.m113659D().m114133a().isEmpty()) {
                return null;
            }
            return c16673e.m113659D().m114133a().get(0);
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e3.printStackTrace();
            return null;
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void adShowFail(String str, int i3) {
        if (this.adapterModel.m113680Y()) {
            return;
        }
        this.adapterModel.m113742j(true);
        super.adShowFail(str, i3);
        IBigTempModel iBigTempModel = this.iBigTempModel;
        if (iBigTempModel != null) {
            iBigTempModel.onShowFail(this.mBridgeIds, str, i3);
        }
        finish(true);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void adShowSuccess() {
        if (this.adapterModel.m113706ah()) {
            return;
        }
        this.adapterModel.m113756q(true);
        this.iBigTempModel.onAdShow(this.mBridgeIds);
        this.iBigTempModel.eventOnlyImpression(this.redirectModel);
    }

    @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17258d
    public void countDownClick() {
        CampaignEx defaultCampaign = getDefaultCampaign(this.adapterModel);
        if (defaultCampaign == null) {
            finish(true);
            return;
        }
        try {
            this.adapterModel.m113690a(defaultCampaign);
            CampaignEx.C16376c c16376c = this.rewardTemplateMode;
            if (c16376c != null) {
                this.videoTemplateCode = c16376c.m112256f();
            }
            C16727c c16727c = this.commandManager;
            c16727c.m114017g(c16727c.m113995a("add_temple", Integer.valueOf(this.videoTemplateCode), "template_type", 17, "parent_temple", this.data.getRootViewGroup(), "adapter_model", this.adapterModel), EnumC16730f.SHOW_ADD_TEMPLE);
            this.iView.removeTempleFromSuperView(this.data.getRootViewGroup());
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void finish(boolean z2) {
        if (z2) {
            Context context = this.context;
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void getView() throws Throwable {
        C17252c c17252cM115271a = new C17276c().m115271a(this.context, this.adapterModel.m113659D().m114133a());
        HashMap map = new HashMap();
        map.put("choice_one_callback", this);
        C17249b.m115109a().m115111a(c17252cM115271a, new InterfaceC17262h() { // from class: com.mbridge.msdk.newreward.player.presenter.BigTemplatePresenter.1
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public void viewInflaterFail(EnumC17253a enumC17253a) {
                BigTemplatePresenter.this.adShowFail(C16308a.m111939a(890008), 890008);
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public void viewInflaterSuccess(C17247a c17247a) {
                BigTemplatePresenter.this.initDataForView(c17247a);
            }
        }, map);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void initDataForView(C17247a c17247a) {
        if (c17247a != null) {
            try {
                if (c17247a.m115103a() != null) {
                    c17247a.m115103a().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.iView.addViewToCurrentViewGroup(c17247a.m115103a());
                }
                this.is_dy = c17247a.m115108c();
                adShowSuccess();
                this.iView.initViews(this.is_dy);
            } catch (Exception e3) {
                adShowFail(C16308a.m111939a(890008), 890008);
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17258d
    public void itemClick(CampaignEx campaignEx) {
        if (campaignEx == null) {
            finish(true);
            return;
        }
        try {
            campaignEx.setShowType(C16453a.f123349d);
            this.campaignEx = campaignEx;
            this.adapterModel.m113690a(campaignEx);
            CampaignEx.C16376c rewardTemplateMode = campaignEx.getRewardTemplateMode();
            this.rewardTemplateMode = rewardTemplateMode;
            if (rewardTemplateMode != null) {
                this.videoTemplateCode = rewardTemplateMode.m112256f();
            }
            C16727c c16727c = this.commandManager;
            c16727c.m114017g(c16727c.m113995a("add_temple", Integer.valueOf(this.videoTemplateCode), "template_type", 17, "adapter_model", this.adapterModel, "parent_temple", this.data.getRootViewGroup()), EnumC16730f.SHOW_ADD_TEMPLE);
            this.iView.removeTempleFromSuperView(this.data.getRootViewGroup());
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void releaseSource() {
    }
}
