package com.mbridge.msdk.dycreator.baseview.videoview.listener;

/* JADX INFO: loaded from: classes3.dex */
public interface VideoViewEventListener {
    void onBufferingEnd();

    void onBufferingFail(String str);

    void onBufferingStart();

    void onPlayCompleted();

    void onPlayProgress(int i3, int i4);

    void onPlayStart(String str);

    void onPlayerError(int i3, String str);
}
