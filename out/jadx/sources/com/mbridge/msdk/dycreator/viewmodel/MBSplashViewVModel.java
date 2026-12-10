package com.mbridge.msdk.dycreator.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.dycreator.binding.C16269b;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.p243g.C16287c;
import com.mbridge.msdk.dycreator.p243g.C16288d;
import com.mbridge.msdk.dycreator.p243g.C16290f;
import com.mbridge.msdk.dycreator.p243g.C16292h;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16526x;

/* JADX INFO: loaded from: classes14.dex */
public class MBSplashViewVModel implements BaseViewModel {

    /* JADX INFO: renamed from: a */
    private C16288d f122601a;

    /* JADX INFO: renamed from: b */
    private C16287c f122602b;

    /* JADX INFO: renamed from: c */
    private C16290f f122603c;

    /* JADX INFO: renamed from: d */
    private C16292h f122604d;

    /* JADX INFO: renamed from: e */
    private DynamicViewBackListener f122605e;

    /* JADX INFO: renamed from: f */
    private DyOption f122606f;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.viewmodel.MBSplashViewVModel$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class C162941 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122607a;

        static {
            int[] iArr = new int[EAction.values().length];
            f122607a = iArr;
            try {
                iArr[EAction.DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122607a[EAction.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public MBSplashViewVModel(DyOption dyOption) {
        this.f122606f = dyOption;
        String campaignUnitId = (dyOption == null || dyOption.getCampaignEx() == null) ? "" : dyOption.getCampaignEx().getCampaignUnitId();
        if (TextUtils.isEmpty(campaignUnitId)) {
            EventBus.getDefault().register(this);
        } else {
            EventBus.getDefault().register(campaignUnitId, this);
        }
    }

    public void onEventMainThread(SplashResData splashResData) {
        if (this.f122605e == null || splashResData == null) {
            return;
        }
        int i3 = C162941.f122607a[splashResData.geteAction().ordinal()];
        if (i3 == 1 || i3 == 2) {
            try {
                String campaignUnitId = "";
                if (splashResData.getBaseViewData() != null && splashResData.getBaseViewData().getBindData() != null) {
                    campaignUnitId = splashResData.getBaseViewData().getBindData().getCampaignUnitId();
                }
                if (TextUtils.isEmpty(campaignUnitId)) {
                    EventBus.getDefault().unregister(this);
                    C16269b.m111786a().m111795b();
                } else {
                    EventBus.getDefault().unregister(campaignUnitId);
                    C16269b.m111786a().m111795b();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                EventBus.getDefault().unregister(this);
                EventBus.getDefault().release();
                C16269b.m111786a().m111795b();
            }
        }
        this.f122605e.viewClicked(splashResData);
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setClickSubject(C16287c c16287c) {
        if (c16287c != null) {
            this.f122602b = c16287c;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setConcreteSubject(C16288d c16288d) {
        if (c16288d != null) {
            this.f122601a = c16288d;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setDynamicViewBackListener(DynamicViewBackListener dynamicViewBackListener) {
        if (dynamicViewBackListener != null) {
            this.f122605e = dynamicViewBackListener;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setEffectSubject(C16290f c16290f) {
        if (c16290f != null) {
            this.f122603c = c16290f;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setModelDataAndBind() {
        MBSplashData mBSplashData = new MBSplashData(this.f122606f);
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (contextM111984c != null) {
            DyOption dyOption = this.f122606f;
            if (dyOption != null) {
                CampaignEx campaignEx = dyOption.getCampaignEx();
                if (campaignEx != null) {
                    mBSplashData.setAdClickText(campaignEx.getAdCall());
                }
                mBSplashData.setCountDownText(contextM111984c.getResources().getString(C16526x.m113181a(contextM111984c, this.f122606f.isCanSkip() ? "mbridge_splash_count_time_can_skip" : "mbridge_splash_count_time_can_skip_not", "string")));
            }
            mBSplashData.setNoticeImage(C16526x.m113181a(contextM111984c, "mbridge_splash_notice", "drawable"));
            String strM112929t = C16485ab.m112929t(contextM111984c);
            mBSplashData.setLogoText((TextUtils.isEmpty(strM112929t) || !strM112929t.contains("zh")) ? "AD" : "广告");
        }
        C16288d c16288d = this.f122601a;
        if (c16288d != null) {
            c16288d.m111845a(mBSplashData);
        }
        C16287c c16287c = this.f122602b;
        if (c16287c != null) {
            c16287c.m111844a(mBSplashData);
        }
        C16290f c16290f = this.f122603c;
        if (c16290f != null) {
            c16290f.m111846a(mBSplashData);
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setReportSubject(C16292h c16292h) {
        if (c16292h != null) {
            this.f122604d = c16292h;
        }
    }
}
