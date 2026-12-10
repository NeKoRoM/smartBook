package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.UnstableApi;
import java.util.UUID;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public interface MediaDrmCallback {
    /* JADX INFO: renamed from: a */
    byte[] mo35027a(UUID uuid, ExoMediaDrm.KeyRequest keyRequest);

    /* JADX INFO: renamed from: b */
    byte[] mo35028b(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest);
}
