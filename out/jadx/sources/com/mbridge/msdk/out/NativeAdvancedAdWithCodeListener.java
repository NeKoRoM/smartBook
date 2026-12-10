package com.mbridge.msdk.out;

import com.google.android.gms.games.GamesStatusCodes;
import com.mbridge.msdk.p244e.C16296a;

/* JADX INFO: loaded from: classes9.dex */
public abstract class NativeAdvancedAdWithCodeListener implements NativeAdvancedAdListener {
    @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
    public void onLoadFailed(MBridgeIds mBridgeIds, String str) {
        onLoadFailedWithCode(mBridgeIds, C16296a.m111865a(GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_CREATION_NOT_ALLOWED, str), str);
    }

    public abstract void onLoadFailedWithCode(MBridgeIds mBridgeIds, int i3, String str);
}
