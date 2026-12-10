package com.mbridge.msdk.dycreator.viewmodel;

import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.p243g.C16287c;
import com.mbridge.msdk.dycreator.p243g.C16288d;
import com.mbridge.msdk.dycreator.p243g.C16290f;
import com.mbridge.msdk.dycreator.p243g.C16292h;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;

/* JADX INFO: loaded from: classes12.dex */
public class MBCommonViewVModel implements BaseViewModel {

    /* JADX INFO: renamed from: a */
    private C16288d f122590a;

    /* JADX INFO: renamed from: b */
    private C16287c f122591b;

    /* JADX INFO: renamed from: c */
    private C16290f f122592c;

    /* JADX INFO: renamed from: d */
    private C16292h f122593d;

    /* JADX INFO: renamed from: e */
    private DynamicViewBackListener f122594e;

    public MBCommonViewVModel() {
        EventBus.getDefault().register(this);
    }

    public void onEventMainThread(SplashResData splashResData) {
        DynamicViewBackListener dynamicViewBackListener = this.f122594e;
        if (dynamicViewBackListener != null) {
            dynamicViewBackListener.viewClicked(splashResData);
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setClickSubject(C16287c c16287c) {
        if (c16287c != null) {
            this.f122591b = c16287c;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setConcreteSubject(C16288d c16288d) {
        if (c16288d != null) {
            this.f122590a = c16288d;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setDynamicViewBackListener(DynamicViewBackListener dynamicViewBackListener) {
        if (dynamicViewBackListener != null) {
            this.f122594e = dynamicViewBackListener;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setEffectSubject(C16290f c16290f) {
        if (c16290f != null) {
            this.f122592c = c16290f;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setModelDataAndBind() {
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setReportSubject(C16292h c16292h) {
        if (c16292h != null) {
            this.f122593d = c16292h;
        }
    }
}
