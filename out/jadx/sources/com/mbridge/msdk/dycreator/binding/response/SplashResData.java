package com.mbridge.msdk.dycreator.binding.response;

import com.mbridge.msdk.dycreator.binding.response.base.BaseRespData;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a;

/* JADX INFO: loaded from: classes12.dex */
public class SplashResData extends BaseRespData {

    /* JADX INFO: renamed from: a */
    private InterfaceC16284a f122516a;

    /* JADX INFO: renamed from: b */
    private EAction f122517b;

    public InterfaceC16284a getBaseViewData() {
        return this.f122516a;
    }

    public EAction geteAction() {
        return this.f122517b;
    }

    public void setBaseViewData(InterfaceC16284a interfaceC16284a) {
        this.f122516a = interfaceC16284a;
    }

    public void seteAction(EAction eAction) {
        this.f122517b = eAction;
    }
}
