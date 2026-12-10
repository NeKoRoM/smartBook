package com.mbridge.msdk.out;

import com.mbridge.msdk.p244e.C16296a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MBSplashLoadWithCodeListener implements MBSplashLoadListener {
    @Override // com.mbridge.msdk.out.MBSplashLoadListener
    public void onLoadFailed(MBridgeIds mBridgeIds, String str, int i3) {
        onLoadFailedWithCode(mBridgeIds, C16296a.m111865a(5000, str), str, i3);
    }

    public abstract void onLoadFailedWithCode(MBridgeIds mBridgeIds, int i3, String str, int i4);
}
