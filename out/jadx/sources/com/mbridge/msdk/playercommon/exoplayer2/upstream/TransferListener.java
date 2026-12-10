package com.mbridge.msdk.playercommon.exoplayer2.upstream;

/* JADX INFO: loaded from: classes6.dex */
public interface TransferListener<S> {
    void onBytesTransferred(S s2, int i3);

    void onTransferEnd(S s2);

    void onTransferStart(S s2, DataSpec dataSpec);
}
