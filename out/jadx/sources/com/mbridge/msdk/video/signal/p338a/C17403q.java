package com.mbridge.msdk.video.signal.p338a;

import com.mbridge.msdk.video.module.MBridgeVideoView;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.q */
/* JADX INFO: loaded from: classes13.dex */
public final class C17403q extends C17404r {
    public C17403q(MBridgeVideoView mBridgeVideoView) {
        this.f126731a = mBridgeVideoView;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void alertWebViewShowed() {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.alertWebViewShowed();
        } else {
            super.alertWebViewShowed();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void closeVideoOperate(int i3, int i4) {
        super.closeVideoOperate(i3, i4);
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.closeVideoOperate(i3, i4);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void dismissAllAlert() {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.dismissAllAlert();
        } else {
            super.dismissAllAlert();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final int getBorderViewHeight() {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        return mBridgeVideoView != null ? mBridgeVideoView.getBorderViewHeight() : super.getBorderViewHeight();
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final int getBorderViewLeft() {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        return mBridgeVideoView != null ? mBridgeVideoView.getBorderViewLeft() : super.getBorderViewLeft();
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final int getBorderViewRadius() {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        return mBridgeVideoView != null ? mBridgeVideoView.getBorderViewRadius() : super.getBorderViewRadius();
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final int getBorderViewTop() {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        return mBridgeVideoView != null ? mBridgeVideoView.getBorderViewTop() : super.getBorderViewTop();
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final int getBorderViewWidth() {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        return mBridgeVideoView != null ? mBridgeVideoView.getBorderViewWidth() : super.getBorderViewWidth();
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final String getCurrentProgress() {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        return mBridgeVideoView != null ? mBridgeVideoView.getCurrentProgress() : super.getCurrentProgress();
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void hideAlertView(int i3) {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.hideAlertView(i3);
        } else {
            super.hideAlertView(i3);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final boolean isH5Canvas() {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        return mBridgeVideoView != null ? mBridgeVideoView.isH5Canvas() : super.isH5Canvas();
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void progressBarOperate(int i3) {
        super.progressBarOperate(i3);
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.progressBarOperate(i3);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void progressOperate(int i3, int i4) {
        super.progressOperate(i3, i4);
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.progressOperate(i3, i4);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void setCover(boolean z2) {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setCover(z2);
        } else {
            super.setCover(z2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void setMiniEndCardState(boolean z2) {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setMiniEndCardState(z2);
        } else {
            super.setMiniEndCardState(z2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void setScaleFitXY(int i3) {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setScaleFitXY(i3);
        } else {
            super.setScaleFitXY(i3);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void setVisible(int i3) {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setVisible(i3);
        } else {
            super.setVisible(i3);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void showAlertView() {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.showAlertView();
        } else {
            super.showAlertView();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void showIVRewardAlertView(String str) {
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.showIVRewardAlertView(str);
        } else {
            super.showIVRewardAlertView(str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void showVideoLocation(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        super.showVideoLocation(i3, i4, i5, i6, i7, i8, i9, i10, i11);
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.showVideoLocation(i3, i4, i5, i6, i7, i8, i9, i10, i11);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void soundOperate(int i3, int i4) {
        super.soundOperate(i3, i4);
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.soundOperate(i3, i4);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void soundOperate(int i3, int i4, String str) {
        super.soundOperate(i3, i4, str);
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.soundOperate(i3, i4, str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17394h, com.mbridge.msdk.video.signal.InterfaceC17507j
    public final void videoOperate(int i3) {
        super.videoOperate(i3);
        MBridgeVideoView mBridgeVideoView = this.f126731a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.videoOperate(i3);
        }
    }
}
