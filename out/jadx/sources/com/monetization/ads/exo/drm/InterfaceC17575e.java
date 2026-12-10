package com.monetization.ads.exo.drm;

import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.InterfaceC22338qs;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.e */
/* JADX INFO: loaded from: classes12.dex */
public interface InterfaceC17575e {

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.e$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a extends IOException {

        /* JADX INFO: renamed from: b */
        public final int f127445b;

        public a(Throwable th, int i3) {
            super(th);
            this.f127445b = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo116117a(@Nullable InterfaceC17577f.a aVar);

    /* JADX INFO: renamed from: b */
    void mo116121b(@Nullable InterfaceC17577f.a aVar);

    @Nullable
    InterfaceC22338qs getCryptoConfig();

    @Nullable
    a getError();

    UUID getSchemeUuid();

    int getState();

    boolean playClearSamplesWithoutKeys();

    @Nullable
    Map<String, String> queryKeyStatus();

    boolean requiresSecureDecoder(String str);
}
