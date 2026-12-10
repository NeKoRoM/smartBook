package com.facebook.ads;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes13.dex */
public interface FullScreenAd extends InterfaceC7041Ad {

    @Keep
    public interface ShowAdConfig {
    }

    @Keep
    public interface ShowConfigBuilder {
        ShowAdConfig build();
    }

    InterfaceC7041Ad.LoadConfigBuilder buildLoadAdConfig();

    ShowConfigBuilder buildShowAdConfig();

    boolean show();
}
