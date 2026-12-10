package com.mbridge.msdk.video.p315bt.module.p318b;

import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;

/* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.b.a */
/* JADX INFO: loaded from: classes9.dex */
public final class C17239a implements InterVideoOutListener {

    /* JADX INFO: renamed from: a */
    private InterfaceC17245g f126011a;

    /* JADX INFO: renamed from: b */
    private String f126012b;

    /* JADX INFO: renamed from: c */
    private boolean f126013c;

    public C17239a(InterfaceC17245g interfaceC17245g) {
        this.f126012b = "";
        this.f126011a = interfaceC17245g;
    }

    public C17239a(InterfaceC17245g interfaceC17245g, String str, boolean z2) {
        this.f126011a = interfaceC17245g;
        this.f126012b = str;
        this.f126013c = z2;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        InterfaceC17245g interfaceC17245g = this.f126011a;
        if (interfaceC17245g != null) {
            interfaceC17245g.onAdClose(mBridgeIds, rewardInfo);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdCloseWithIVReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdShow(MBridgeIds mBridgeIds) {
        InterfaceC17245g interfaceC17245g = this.f126011a;
        if (interfaceC17245g != null) {
            interfaceC17245g.onAdShow(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onEndcardShow(MBridgeIds mBridgeIds) {
        InterfaceC17245g interfaceC17245g = this.f126011a;
        if (interfaceC17245g != null) {
            interfaceC17245g.onEndcardShow(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onLoadSuccess(MBridgeIds mBridgeIds) {
        InterfaceC17245g interfaceC17245g = this.f126011a;
        if (interfaceC17245g != null) {
            interfaceC17245g.onLoadSuccess(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onShowFail(C16456c c16456c, MBridgeIds mBridgeIds, String str) {
        InterfaceC17245g interfaceC17245g = this.f126011a;
        if (interfaceC17245g != null) {
            interfaceC17245g.onShowFail(mBridgeIds, str);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoAdClicked(boolean z2, MBridgeIds mBridgeIds) {
        InterfaceC17245g interfaceC17245g = this.f126011a;
        if (interfaceC17245g != null) {
            interfaceC17245g.onVideoAdClicked(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoComplete(MBridgeIds mBridgeIds) {
        InterfaceC17245g interfaceC17245g = this.f126011a;
        if (interfaceC17245g != null) {
            interfaceC17245g.onVideoComplete(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoLoadFail(MBridgeIds mBridgeIds, String str) {
        InterfaceC17245g interfaceC17245g = this.f126011a;
        if (interfaceC17245g != null) {
            interfaceC17245g.onVideoLoadFail(mBridgeIds, str);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
        InterfaceC17245g interfaceC17245g = this.f126011a;
        if (interfaceC17245g != null) {
            interfaceC17245g.onVideoLoadSuccess(mBridgeIds);
        }
    }
}
