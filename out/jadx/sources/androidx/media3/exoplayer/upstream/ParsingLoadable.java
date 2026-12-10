package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceInputStream;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.exoplayer.source.LoadEventInfo;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class ParsingLoadable<T> implements Loader.Loadable {

    /* JADX INFO: renamed from: a */
    public final long f43503a;

    /* JADX INFO: renamed from: b */
    public final DataSpec f43504b;

    /* JADX INFO: renamed from: c */
    public final int f43505c;

    /* JADX INFO: renamed from: d */
    private final StatsDataSource f43506d;

    /* JADX INFO: renamed from: e */
    private final Parser f43507e;

    /* JADX INFO: renamed from: f */
    private volatile Object f43508f;

    /* JADX INFO: loaded from: classes7.dex */
    public interface Parser<T> {
        Object parse(Uri uri, InputStream inputStream);
    }

    public ParsingLoadable(DataSource dataSource, Uri uri, int i3, Parser parser) {
        this(dataSource, new DataSpec.Builder().m33138i(uri).m33131b(1).m33130a(), i3, parser);
    }

    public ParsingLoadable(DataSource dataSource, DataSpec dataSpec, int i3, Parser parser) {
        this.f43506d = new StatsDataSource(dataSource);
        this.f43504b = dataSpec;
        this.f43505c = i3;
        this.f43507e = parser;
        this.f43503a = LoadEventInfo.m35979a();
    }

    /* JADX INFO: renamed from: e */
    public static Object m36798e(DataSource dataSource, Parser parser, DataSpec dataSpec, int i3) {
        ParsingLoadable parsingLoadable = new ParsingLoadable(dataSource, dataSpec, i3, parser);
        parsingLoadable.load();
        return Assertions.m32644e(parsingLoadable.m36801c());
    }

    /* JADX INFO: renamed from: a */
    public long m36799a() {
        return this.f43506d.m33187d();
    }

    /* JADX INFO: renamed from: b */
    public Map m36800b() {
        return this.f43506d.m33189f();
    }

    /* JADX INFO: renamed from: c */
    public final Object m36801c() {
        return this.f43508f;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void cancelLoad() {
    }

    /* JADX INFO: renamed from: d */
    public Uri m36802d() {
        return this.f43506d.m33188e();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void load() {
        this.f43506d.m33190g();
        DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.f43506d, this.f43504b);
        try {
            dataSourceInputStream.m33121b();
            this.f43508f = this.f43507e.parse((Uri) Assertions.m32644e(this.f43506d.getUri()), dataSourceInputStream);
        } finally {
            Util.m33011m(dataSourceInputStream);
        }
    }
}
