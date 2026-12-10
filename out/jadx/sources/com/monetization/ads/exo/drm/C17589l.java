package com.monetization.ads.exo.drm;

import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.C22074mk;
import com.yandex.mobile.ads.impl.InterfaceC22338qs;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.l */
/* JADX INFO: loaded from: classes4.dex */
public final class C17589l implements InterfaceC17575e {

    /* JADX INFO: renamed from: a */
    private final InterfaceC17575e.a f127460a;

    public C17589l(InterfaceC17575e.a aVar) {
        this.f127460a = (InterfaceC17575e.a) C21988le.m138527a(aVar);
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    /* JADX INFO: renamed from: a */
    public final void mo116117a(@Nullable InterfaceC17577f.a aVar) {
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    /* JADX INFO: renamed from: b */
    public final void mo116121b(@Nullable InterfaceC17577f.a aVar) {
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    @Nullable
    public final InterfaceC22338qs getCryptoConfig() {
        return null;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    @Nullable
    public final InterfaceC17575e.a getError() {
        return this.f127460a;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    public final UUID getSchemeUuid() {
        return C22074mk.f155557a;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    public final int getState() {
        return 1;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    public final boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    @Nullable
    public final Map<String, String> queryKeyStatus() {
        return null;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    public final boolean requiresSecureDecoder(String str) {
        return false;
    }
}
