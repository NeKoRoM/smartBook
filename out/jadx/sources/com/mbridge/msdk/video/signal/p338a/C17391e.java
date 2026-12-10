package com.mbridge.msdk.video.signal.p338a;

import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.video.signal.InterfaceC17501f;
import com.mbridge.msdk.video.signal.InterfaceC17505h;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.e */
/* JADX INFO: loaded from: classes8.dex */
public class C17391e implements InterfaceC17501f, InterfaceC17505h {
    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void configurationChanged(int i3, int i4, int i5) {
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public boolean endCardShowing() {
        C16489af.m112964a("DefaultJSContainerModule", "endCardShowing");
        return true;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void hideAlertWebview() {
        C16489af.m112964a("DefaultJSContainerModule", "hideAlertWebview ,msg=");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void ivRewardAdsWithoutVideo(String str) {
        C16489af.m112964a("DefaultJSContainerModule", "ivRewardAdsWithoutVideo,params=");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public boolean miniCardShowing() {
        C16489af.m112964a("DefaultJSContainerModule", "miniCardShowing");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17505h
    public void notifyCloseBtn(int i3) {
        C16489af.m112964a("DefaultJSContainerModule", "notifyCloseBtn:state = " + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void readyStatus(int i3) {
        C16489af.m112964a("DefaultJSContainerModule", "readyStatus:isReady=" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void resizeMiniCard(int i3, int i4, int i5) {
        C16489af.m112964a("DefaultJSContainerModule", "showMiniCard width = " + i3 + " height = " + i4 + " radius = " + i5);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public boolean showAlertWebView() {
        C16489af.m112964a("DefaultJSContainerModule", "showAlertWebView ,msg=");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void showEndcard(int i3) {
        C16489af.m112964a("DefaultJSContainerModule", "showEndcard,type=" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void showMiniCard(int i3, int i4, int i5, int i6, int i7) {
        C16489af.m112964a("DefaultJSContainerModule", "showMiniCard top = " + i3 + " left = " + i4 + " width = " + i5 + " height = " + i6 + " radius = " + i7);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void showVideoClickView(int i3) {
        C16489af.m112964a("DefaultJSContainerModule", "showVideoClickView:" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void showVideoEndCover() {
        C16489af.m112964a("DefaultJSContainerModule", "showVideoEndCover");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17505h
    public void toggleCloseBtn(int i3) {
        C16489af.m112964a("DefaultJSContainerModule", "toggleCloseBtn:state=" + i3);
    }
}
