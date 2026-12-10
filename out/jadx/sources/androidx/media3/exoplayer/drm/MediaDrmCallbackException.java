package androidx.media3.exoplayer.drm;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSpec;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class MediaDrmCallbackException extends IOException {

    /* JADX INFO: renamed from: b */
    public final DataSpec f41636b;

    /* JADX INFO: renamed from: c */
    public final Uri f41637c;

    /* JADX INFO: renamed from: d */
    public final Map f41638d;

    /* JADX INFO: renamed from: f */
    public final long f41639f;

    public MediaDrmCallbackException(DataSpec dataSpec, Uri uri, Map map, long j3, Throwable th) {
        super(th);
        this.f41636b = dataSpec;
        this.f41637c = uri;
        this.f41638d = map;
        this.f41639f = j3;
    }
}
