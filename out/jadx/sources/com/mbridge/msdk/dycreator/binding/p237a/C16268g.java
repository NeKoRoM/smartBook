package com.mbridge.msdk.dycreator.binding.p237a;

import android.view.View;
import com.mbridge.msdk.dycreator.binding.base.BaseStrategy;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.binding.a.g */
/* JADX INFO: loaded from: classes12.dex */
public final class C16268g<T extends View, K> implements BaseStrategy {
    @Override // com.mbridge.msdk.dycreator.binding.base.BaseStrategy
    public final void bindClickData(View view, InterfaceC16284a interfaceC16284a) {
        SplashResData splashResData = new SplashResData();
        splashResData.setBaseViewData(interfaceC16284a);
        splashResData.seteAction(EAction.PRIVATE_ADDRESS);
        EventBus.getDefault().post(splashResData);
    }
}
