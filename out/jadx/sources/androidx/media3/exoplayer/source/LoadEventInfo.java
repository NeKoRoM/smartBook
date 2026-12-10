package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSpec;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class LoadEventInfo {

    /* JADX INFO: renamed from: h */
    private static final AtomicLong f42605h = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final long f42606a;

    /* JADX INFO: renamed from: b */
    public final DataSpec f42607b;

    /* JADX INFO: renamed from: c */
    public final Uri f42608c;

    /* JADX INFO: renamed from: d */
    public final Map f42609d;

    /* JADX INFO: renamed from: e */
    public final long f42610e;

    /* JADX INFO: renamed from: f */
    public final long f42611f;

    /* JADX INFO: renamed from: g */
    public final long f42612g;

    public LoadEventInfo(long j3, DataSpec dataSpec, long j4) {
        this(j3, dataSpec, dataSpec.f40074a, Collections.emptyMap(), j4, 0L, 0L);
    }

    public LoadEventInfo(long j3, DataSpec dataSpec, Uri uri, Map map, long j4, long j5, long j6) {
        this.f42606a = j3;
        this.f42607b = dataSpec;
        this.f42608c = uri;
        this.f42609d = map;
        this.f42610e = j4;
        this.f42611f = j5;
        this.f42612g = j6;
    }

    /* JADX INFO: renamed from: a */
    public static long m35979a() {
        return f42605h.getAndIncrement();
    }
}
