package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes.dex */
public interface MBSplashLoadListener {
    void isSupportZoomOut(MBridgeIds mBridgeIds, boolean z2);

    void onLoadFailed(MBridgeIds mBridgeIds, String str, int i3);

    void onLoadSuccessed(MBridgeIds mBridgeIds, int i3);
}
