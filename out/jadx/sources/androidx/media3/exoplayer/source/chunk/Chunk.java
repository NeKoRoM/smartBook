package androidx.media3.exoplayer.source.chunk;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.upstream.Loader;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public abstract class Chunk implements Loader.Loadable {

    /* JADX INFO: renamed from: a */
    public final long f43002a = LoadEventInfo.m35979a();

    /* JADX INFO: renamed from: b */
    public final DataSpec f43003b;

    /* JADX INFO: renamed from: c */
    public final int f43004c;

    /* JADX INFO: renamed from: d */
    public final Format f43005d;

    /* JADX INFO: renamed from: e */
    public final int f43006e;

    /* JADX INFO: renamed from: f */
    public final Object f43007f;

    /* JADX INFO: renamed from: g */
    public final long f43008g;

    /* JADX INFO: renamed from: h */
    public final long f43009h;

    /* JADX INFO: renamed from: i */
    protected final StatsDataSource f43010i;

    public Chunk(DataSource dataSource, DataSpec dataSpec, int i3, Format format, int i4, Object obj, long j3, long j4) {
        this.f43010i = new StatsDataSource(dataSource);
        this.f43003b = (DataSpec) Assertions.m32644e(dataSpec);
        this.f43004c = i3;
        this.f43005d = format;
        this.f43006e = i4;
        this.f43007f = obj;
        this.f43008g = j3;
        this.f43009h = j4;
    }

    /* JADX INFO: renamed from: a */
    public final long m36325a() {
        return this.f43010i.m33187d();
    }

    /* JADX INFO: renamed from: b */
    public final long m36326b() {
        return this.f43009h - this.f43008g;
    }

    /* JADX INFO: renamed from: c */
    public final Map m36327c() {
        return this.f43010i.m33189f();
    }

    /* JADX INFO: renamed from: d */
    public final Uri m36328d() {
        return this.f43010i.m33188e();
    }
}
