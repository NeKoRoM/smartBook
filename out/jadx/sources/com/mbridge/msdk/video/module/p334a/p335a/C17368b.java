package com.mbridge.msdk.video.module.p334a.p335a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.p340b.C17513c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.b */
/* JADX INFO: loaded from: classes10.dex */
public final class C17368b extends C17370d {

    /* JADX INFO: renamed from: k */
    private MBridgeVideoView f126624k;

    /* JADX INFO: renamed from: l */
    private MBridgeContainerView f126625l;

    public C17368b(MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, C17513c c17513c, C17520a c17520a, String str, String str2, InterfaceC17366a interfaceC17366a, int i3, boolean z2) {
        super(campaignEx, c17520a, c17513c, str, str2, interfaceC17366a, i3, z2);
        this.f126624k = mBridgeVideoView;
        this.f126625l = mBridgeContainerView;
        if (mBridgeVideoView == null || mBridgeContainerView == null) {
            this.f126635a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17370d, com.mbridge.msdk.video.module.p334a.p335a.C17377k, com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
    /* JADX INFO: renamed from: a */
    public final void mo115024a(int i3, Object obj) {
        if (this.f126635a) {
            if (i3 == 8) {
                MBridgeContainerView mBridgeContainerView = this.f126625l;
                if (mBridgeContainerView == null) {
                    MBridgeVideoView mBridgeVideoView = this.f126624k;
                    if (mBridgeVideoView != null) {
                        mBridgeVideoView.showAlertView();
                    }
                } else if (mBridgeContainerView.showAlertWebView()) {
                    MBridgeVideoView mBridgeVideoView2 = this.f126624k;
                    if (mBridgeVideoView2 != null) {
                        mBridgeVideoView2.alertWebViewShowed();
                    }
                } else {
                    MBridgeVideoView mBridgeVideoView3 = this.f126624k;
                    if (mBridgeVideoView3 != null) {
                        mBridgeVideoView3.showAlertView();
                    }
                }
            } else if (i3 == 107) {
                this.f126625l.showVideoClickView(-1);
                this.f126624k.setCover(false);
                this.f126624k.setMiniEndCardState(false);
                this.f126624k.videoOperate(1);
            } else if (i3 == 112) {
                this.f126624k.setCover(true);
                this.f126624k.setMiniEndCardState(true);
                this.f126624k.videoOperate(2);
            } else if (i3 == 115) {
                this.f126625l.resizeMiniCard(this.f126624k.getBorderViewWidth(), this.f126624k.getBorderViewHeight(), this.f126624k.getBorderViewRadius());
            }
        }
        super.mo115024a(i3, obj);
    }
}
