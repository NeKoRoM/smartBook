package com.monetization.ads.exo.drm;

import android.media.MediaDrmException;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.yandex.mobile.ads.impl.InterfaceC22338qs;
import com.yandex.mobile.ads.impl.lc1;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.k */
/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
public final class C17587k implements InterfaceC17591m {
    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17591m.a mo116207a(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i3, @Nullable HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17591m.d mo116208a() {
        throw new IllegalStateException();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final Map<String, String> mo116209a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final void mo116210a(@Nullable InterfaceC17591m.b bVar) {
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo116211a(byte[] bArr, lc1 lc1Var) {
        AbstractC17588k0.m116220a(this, bArr, lc1Var);
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final void mo116212a(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final boolean mo116213a(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: b */
    public final int mo116214b() {
        return 1;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: b */
    public final void mo116215b(byte[] bArr) {
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    @Nullable
    /* JADX INFO: renamed from: b */
    public final byte[] mo116216b(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: c */
    public final void mo116217c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: c */
    public final byte[] mo116218c() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: d */
    public final InterfaceC22338qs mo116219d(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    public final void release() {
    }
}
