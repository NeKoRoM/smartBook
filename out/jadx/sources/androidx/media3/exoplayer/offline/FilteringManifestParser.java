package androidx.media3.exoplayer.offline;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.offline.FilterableManifest;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class FilteringManifestParser<T extends FilterableManifest<T>> implements ParsingLoadable.Parser<T> {

    /* JADX INFO: renamed from: a */
    private final ParsingLoadable.Parser f42413a;

    /* JADX INFO: renamed from: b */
    private final List f42414b;

    public FilteringManifestParser(ParsingLoadable.Parser parser, List list) {
        this.f42413a = parser;
        this.f42414b = list;
    }

    @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FilterableManifest parse(Uri uri, InputStream inputStream) {
        FilterableManifest filterableManifest = (FilterableManifest) this.f42413a.parse(uri, inputStream);
        List list = this.f42414b;
        return (list == null || list.isEmpty()) ? filterableManifest : (FilterableManifest) filterableManifest.copy(this.f42414b);
    }
}
