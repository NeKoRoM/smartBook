package com.google.android.exoplayer2.drm;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class MediaDrmCallbackException extends IOException {

    /* JADX INFO: renamed from: b */
    public final DataSpec f75188b;

    /* JADX INFO: renamed from: c */
    public final Uri f75189c;

    /* JADX INFO: renamed from: d */
    public final Map f75190d;

    /* JADX INFO: renamed from: f */
    public final long f75191f;

    public MediaDrmCallbackException(DataSpec dataSpec, Uri uri, Map map, long j3, Throwable th) {
        super(th);
        this.f75188b = dataSpec;
        this.f75189c = uri;
        this.f75190d = map;
        this.f75191f = j3;
    }
}
