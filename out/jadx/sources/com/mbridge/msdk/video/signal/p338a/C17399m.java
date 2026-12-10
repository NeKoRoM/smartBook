package com.mbridge.msdk.video.signal.p338a;

import com.mbridge.msdk.video.module.MBridgeContainerView;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.m */
/* JADX INFO: loaded from: classes8.dex */
public final class C17399m extends C17391e {

    /* JADX INFO: renamed from: a */
    private MBridgeContainerView f126727a;

    public C17399m(MBridgeContainerView mBridgeContainerView) {
        this.f126727a = mBridgeContainerView;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final void configurationChanged(int i3, int i4, int i5) {
        super.configurationChanged(i3, i4, i5);
        try {
            MBridgeContainerView mBridgeContainerView = this.f126727a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.configurationChanged(i3, i4, i5);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final boolean endCardShowing() {
        try {
            MBridgeContainerView mBridgeContainerView = this.f126727a;
            if (mBridgeContainerView != null) {
                return mBridgeContainerView.endCardShowing();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.endCardShowing();
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final void hideAlertWebview() {
        super.hideAlertWebview();
        MBridgeContainerView mBridgeContainerView = this.f126727a;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.hideAlertWebview();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final void ivRewardAdsWithoutVideo(String str) {
        super.ivRewardAdsWithoutVideo(str);
        MBridgeContainerView mBridgeContainerView = this.f126727a;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.ivRewardAdsWithoutVideo(str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final boolean miniCardShowing() {
        try {
            MBridgeContainerView mBridgeContainerView = this.f126727a;
            if (mBridgeContainerView != null) {
                return mBridgeContainerView.miniCardShowing();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.miniCardShowing();
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final void readyStatus(int i3) {
        try {
            MBridgeContainerView mBridgeContainerView = this.f126727a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.readyStatus(i3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.readyStatus(i3);
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final void resizeMiniCard(int i3, int i4, int i5) {
        super.resizeMiniCard(i3, i4, i5);
        try {
            MBridgeContainerView mBridgeContainerView = this.f126727a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.resizeMiniCard(i3, i4, i5);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final boolean showAlertWebView() {
        super.showAlertWebView();
        MBridgeContainerView mBridgeContainerView = this.f126727a;
        if (mBridgeContainerView != null) {
            return mBridgeContainerView.showAlertWebView();
        }
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final void showEndcard(int i3) {
        super.showEndcard(i3);
        try {
            MBridgeContainerView mBridgeContainerView = this.f126727a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.showEndcard(i3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final void showMiniCard(int i3, int i4, int i5, int i6, int i7) {
        super.showMiniCard(i3, i4, i5, i6, i7);
        try {
            MBridgeContainerView mBridgeContainerView = this.f126727a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.showMiniCard(i3, i4, i5, i6, i7);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final void showVideoClickView(int i3) {
        super.showVideoClickView(i3);
        MBridgeContainerView mBridgeContainerView = this.f126727a;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.showVideoClickView(i3);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17501f
    public final void showVideoEndCover() {
        super.showVideoEndCover();
        try {
            MBridgeContainerView mBridgeContainerView = this.f126727a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.showVideoEndCover();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17391e, com.mbridge.msdk.video.signal.InterfaceC17505h
    public final void toggleCloseBtn(int i3) {
        super.toggleCloseBtn(i3);
        try {
            MBridgeContainerView mBridgeContainerView = this.f126727a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.toggleCloseBtn(i3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
