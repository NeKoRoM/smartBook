package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rf */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC8733Rf {
    void A8o();

    boolean A90();

    boolean A91();

    boolean A9a();

    void AEN(boolean z2, int i3);

    void AGo(int i3);

    void AGt(EnumC8684Qs enumC8684Qs, int i3);

    void AH1(int i3);

    void destroy();

    int getCurrentPosition();

    int getDuration();

    long getInitialBufferTime();

    EnumC8684Qs getStartReason();

    EnumC8735Rh getState();

    int getVideoHeight();

    int getVideoWidth();

    View getView();

    float getVolume();

    void seekTo(int i3);

    void setBackgroundPlaybackEnabled(boolean z2);

    void setControlsAnchorView(View view);

    void setFullScreen(boolean z2);

    void setRequestedVolume(float f3);

    void setVideoMPD(String str);

    void setVideoStateChangeListener(InterfaceC8736Ri interfaceC8736Ri);

    void setup(Uri uri);
}
