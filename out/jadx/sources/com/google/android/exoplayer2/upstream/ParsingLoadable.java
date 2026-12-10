package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class ParsingLoadable<T> implements Loader.Loadable {

    /* JADX INFO: renamed from: a */
    public final long f80168a;

    /* JADX INFO: renamed from: b */
    public final DataSpec f80169b;

    /* JADX INFO: renamed from: c */
    public final int f80170c;

    /* JADX INFO: renamed from: d */
    private final StatsDataSource f80171d;

    /* JADX INFO: renamed from: e */
    private final Parser f80172e;

    /* JADX INFO: renamed from: f */
    private volatile Object f80173f;

    /* JADX INFO: loaded from: classes3.dex */
    public interface Parser<T> {
        Object parse(Uri uri, InputStream inputStream);
    }

    public ParsingLoadable(DataSource dataSource, Uri uri, int i3, Parser parser) {
        this(dataSource, new DataSpec.Builder().m73302i(uri).m73295b(1).m73294a(), i3, parser);
    }

    public ParsingLoadable(DataSource dataSource, DataSpec dataSpec, int i3, Parser parser) {
        this.f80171d = new StatsDataSource(dataSource);
        this.f80169b = dataSpec;
        this.f80170c = i3;
        this.f80172e = parser;
        this.f80168a = LoadEventInfo.m70782a();
    }

    /* JADX INFO: renamed from: e */
    public static Object m73380e(DataSource dataSource, Parser parser, DataSpec dataSpec, int i3) {
        ParsingLoadable parsingLoadable = new ParsingLoadable(dataSource, dataSpec, i3, parser);
        parsingLoadable.load();
        return Assertions.m73586e(parsingLoadable.m73383c());
    }

    /* JADX INFO: renamed from: a */
    public long m73381a() {
        return this.f80171d.m73399g();
    }

    /* JADX INFO: renamed from: b */
    public Map m73382b() {
        return this.f80171d.m73401j();
    }

    /* JADX INFO: renamed from: c */
    public final Object m73383c() {
        return this.f80173f;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public final void cancelLoad() {
    }

    /* JADX INFO: renamed from: d */
    public Uri m73384d() {
        return this.f80171d.m73400i();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public final void load() {
        this.f80171d.m73402k();
        DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.f80171d, this.f80169b);
        try {
            dataSourceInputStream.m73286b();
            this.f80173f = this.f80172e.parse((Uri) Assertions.m73586e(this.f80171d.getUri()), dataSourceInputStream);
        } finally {
            Util.m74044n(dataSourceInputStream);
        }
    }
}
