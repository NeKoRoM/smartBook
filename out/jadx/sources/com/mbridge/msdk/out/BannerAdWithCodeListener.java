package com.mbridge.msdk.out;

import com.mbridge.msdk.p244e.C16296a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BannerAdWithCodeListener implements BannerAdListener {
    @Override // com.mbridge.msdk.out.BannerAdListener
    public void onLoadFailed(MBridgeIds mBridgeIds, String str) {
        onLoadFailedWithCode(mBridgeIds, C16296a.m111865a(2000, str), str);
    }

    public abstract void onLoadFailedWithCode(MBridgeIds mBridgeIds, int i3, String str);
}
