package com.mbridge.msdk.out;

import com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g;

/* JADX INFO: loaded from: classes13.dex */
public interface RewardVideoListener extends InterfaceC17245g {
    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g
    void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo);

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g
    void onAdShow(MBridgeIds mBridgeIds);

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g
    void onEndcardShow(MBridgeIds mBridgeIds);

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g
    void onLoadSuccess(MBridgeIds mBridgeIds);

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g
    void onShowFail(MBridgeIds mBridgeIds, String str);

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g
    void onVideoAdClicked(MBridgeIds mBridgeIds);

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g
    void onVideoComplete(MBridgeIds mBridgeIds);

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g
    void onVideoLoadFail(MBridgeIds mBridgeIds, String str);

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g
    void onVideoLoadSuccess(MBridgeIds mBridgeIds);
}
