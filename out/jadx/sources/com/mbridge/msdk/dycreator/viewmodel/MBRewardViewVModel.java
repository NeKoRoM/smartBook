package com.mbridge.msdk.dycreator.viewmodel;

import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.p241f.C16283a;
import com.mbridge.msdk.dycreator.p243g.C16287c;
import com.mbridge.msdk.dycreator.p243g.C16288d;
import com.mbridge.msdk.dycreator.p243g.C16290f;
import com.mbridge.msdk.dycreator.p243g.C16292h;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;

/* JADX INFO: loaded from: classes6.dex */
public class MBRewardViewVModel implements BaseViewModel {

    /* JADX INFO: renamed from: a */
    private C16288d f122595a;

    /* JADX INFO: renamed from: b */
    private C16287c f122596b;

    /* JADX INFO: renamed from: c */
    private C16290f f122597c;

    /* JADX INFO: renamed from: d */
    private C16292h f122598d;

    /* JADX INFO: renamed from: e */
    private DynamicViewBackListener f122599e;

    /* JADX INFO: renamed from: f */
    private DyOption f122600f;

    public MBRewardViewVModel(DyOption dyOption) {
        this.f122600f = dyOption;
        EventBus.getDefault().register(this);
    }

    public void onEventMainThread(SplashResData splashResData) {
        DynamicViewBackListener dynamicViewBackListener = this.f122599e;
        if (dynamicViewBackListener != null) {
            dynamicViewBackListener.viewClicked(splashResData);
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setClickSubject(C16287c c16287c) {
        if (c16287c != null) {
            this.f122596b = c16287c;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setConcreteSubject(C16288d c16288d) {
        if (c16288d != null) {
            this.f122595a = c16288d;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setDynamicViewBackListener(DynamicViewBackListener dynamicViewBackListener) {
        if (dynamicViewBackListener != null) {
            this.f122599e = dynamicViewBackListener;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setEffectSubject(C16290f c16290f) {
        if (c16290f != null) {
            this.f122597c = c16290f;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setModelDataAndBind() {
        C16283a c16283a = new C16283a(this.f122600f);
        C16288d c16288d = this.f122595a;
        if (c16288d != null) {
            c16288d.m111845a(c16283a);
        }
        C16287c c16287c = this.f122596b;
        if (c16287c != null) {
            c16287c.m111844a(c16283a);
        }
        C16290f c16290f = this.f122597c;
        if (c16290f != null) {
            c16290f.m111846a(c16283a);
        }
        C16292h c16292h = this.f122598d;
        if (c16292h != null) {
            c16292h.m111847a(c16283a);
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setReportSubject(C16292h c16292h) {
        if (c16292h != null) {
            this.f122598d = c16292h;
        }
    }
}
