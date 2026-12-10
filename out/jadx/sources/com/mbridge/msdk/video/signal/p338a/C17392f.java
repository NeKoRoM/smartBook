package com.mbridge.msdk.video.signal.p338a;

import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.InterfaceC17504g;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.f */
/* JADX INFO: loaded from: classes12.dex */
public class C17392f implements InterfaceC17504g {
    @Override // com.mbridge.msdk.video.signal.InterfaceC17504g
    /* JADX INFO: renamed from: a */
    public void mo115559a(int i3) {
        C16489af.m112964a("DefaultJSNotifyProxy", "onVideoStatusNotify:" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17504g
    /* JADX INFO: renamed from: a */
    public void mo115560a(int i3, int i4, int i5, int i6) {
        C16489af.m112964a("DefaultJSNotifyProxy", "showDataInfo");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17504g
    /* JADX INFO: renamed from: a */
    public void mo115561a(int i3, String str) {
        C16489af.m112964a("DefaultJSNotifyProxy", "onClick:" + i3 + ",pt:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17504g
    /* JADX INFO: renamed from: a */
    public void mo115562a(MBridgeVideoView.C17364b c17364b) {
        C16489af.m112964a("DefaultJSNotifyProxy", "onProgressNotify:" + c17364b.toString());
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17504g
    /* JADX INFO: renamed from: a */
    public void mo115563a(Object obj) {
        C16489af.m112964a("DefaultJSNotifyProxy", "onWebviewShow:" + obj);
    }
}
