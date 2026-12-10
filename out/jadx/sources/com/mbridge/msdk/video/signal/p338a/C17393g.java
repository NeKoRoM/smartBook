package com.mbridge.msdk.video.signal.p338a;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.video.signal.InterfaceC17506i;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.g */
/* JADX INFO: loaded from: classes9.dex */
public class C17393g implements InterfaceC17506i {
    @Override // com.mbridge.msdk.video.signal.InterfaceC17506i
    /* JADX INFO: renamed from: a */
    public String mo115564a() {
        C16489af.m112964a("js", "getEndScreenInfo");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17506i
    /* JADX INFO: renamed from: a */
    public void mo115565a(String str) {
        C16489af.m112964a("js", "triggerCloseBtn,state=" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17506i
    /* JADX INFO: renamed from: b */
    public void mo115566b(String str) {
        C16489af.m112964a("js", "setOrientation,landscape=" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17506i
    /* JADX INFO: renamed from: c */
    public void mo115567c(String str) {
        C16489af.m112964a("js", "handlerPlayableException，msg=" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17505h
    public void notifyCloseBtn(int i3) {
        C16489af.m112964a("js", "notifyCloseBtn,state=" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17505h
    public void toggleCloseBtn(int i3) {
        C16489af.m112964a("js", "toggleCloseBtn,state=" + i3);
    }
}
