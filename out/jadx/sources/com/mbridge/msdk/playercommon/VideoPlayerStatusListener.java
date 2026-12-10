package com.mbridge.msdk.playercommon;

/* JADX INFO: loaded from: classes10.dex */
public interface VideoPlayerStatusListener {
    void onBufferingEnd();

    void onBufferingStart(String str);

    void onPlayCompleted();

    void onPlayError(String str);

    void onPlayProgress(int i3, int i4);

    void onPlayProgressMS(int i3, int i4);

    void onPlaySetDataSourceError(String str);

    void onPlayStarted(int i3);
}
