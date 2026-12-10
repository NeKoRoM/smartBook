package com.mbridge.msdk.video.module.p334a.p335a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.signal.InterfaceC17507j;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.p340b.C17513c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.c */
/* JADX INFO: loaded from: classes11.dex */
public final class C17369c extends C17370d {

    /* JADX INFO: renamed from: k */
    private IJSFactory f126626k;

    public C17369c(IJSFactory iJSFactory, CampaignEx campaignEx, C17513c c17513c, C17520a c17520a, String str, String str2, InterfaceC17366a interfaceC17366a, int i3, boolean z2) {
        super(campaignEx, c17520a, c17513c, str, str2, interfaceC17366a, i3, z2);
        this.f126626k = iJSFactory;
        if (iJSFactory == null) {
            this.f126635a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17370d, com.mbridge.msdk.video.module.p334a.p335a.C17377k, com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
    /* JADX INFO: renamed from: a */
    public final void mo115024a(int i3, Object obj) {
        if (this.f126635a) {
            if (i3 != 8) {
                if (i3 == 105) {
                    this.f126626k.getJSNotifyProxy().mo115561a(3, obj.toString());
                    i3 = -1;
                } else if (i3 == 107) {
                    this.f126626k.getJSContainerModule().showVideoClickView(-1);
                    this.f126626k.getJSVideoModule().setCover(false);
                    this.f126626k.getJSVideoModule().setMiniEndCardState(false);
                    this.f126626k.getJSVideoModule().videoOperate(1);
                } else if (i3 == 112) {
                    this.f126626k.getJSVideoModule().setCover(true);
                    this.f126626k.getJSVideoModule().setMiniEndCardState(true);
                    this.f126626k.getJSVideoModule().videoOperate(2);
                } else if (i3 == 115) {
                    InterfaceC17507j jSVideoModule = this.f126626k.getJSVideoModule();
                    this.f126626k.getJSContainerModule().resizeMiniCard(jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                }
            } else if (this.f126626k.getJSContainerModule().showAlertWebView()) {
                this.f126626k.getJSVideoModule().alertWebViewShowed();
            } else {
                this.f126626k.getJSVideoModule().showAlertView();
            }
        }
        super.mo115024a(i3, obj);
    }
}
