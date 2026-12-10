package com.mbridge.msdk.dycreator.binding.base;

import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a;

/* JADX INFO: loaded from: classes3.dex */
public class ActionData {

    /* JADX INFO: renamed from: a */
    private InterfaceC16284a f122513a;

    /* JADX INFO: renamed from: b */
    private EAction f122514b;

    public InterfaceC16284a getBaseViewData() {
        return this.f122513a;
    }

    public EAction geteAction() {
        return this.f122514b;
    }

    public void setBaseViewData(InterfaceC16284a interfaceC16284a) {
        this.f122513a = interfaceC16284a;
    }

    public void seteAction(EAction eAction) {
        this.f122514b = eAction;
    }
}
