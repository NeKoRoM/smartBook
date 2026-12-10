package com.mbridge.msdk.video.signal;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.f */
/* JADX INFO: loaded from: classes11.dex */
public interface InterfaceC17501f {
    void configurationChanged(int i3, int i4, int i5);

    boolean endCardShowing();

    void hideAlertWebview();

    void ivRewardAdsWithoutVideo(String str);

    boolean miniCardShowing();

    void readyStatus(int i3);

    void resizeMiniCard(int i3, int i4, int i5);

    boolean showAlertWebView();

    void showEndcard(int i3);

    void showMiniCard(int i3, int i4, int i5, int i6, int i7);

    void showVideoClickView(int i3);

    void showVideoEndCover();
}
