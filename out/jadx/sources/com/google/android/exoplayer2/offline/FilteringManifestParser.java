package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class FilteringManifestParser<T extends FilterableManifest<T>> implements ParsingLoadable.Parser<T> {

    /* JADX INFO: renamed from: a */
    private final ParsingLoadable.Parser f76803a;

    /* JADX INFO: renamed from: b */
    private final List f76804b;

    public FilteringManifestParser(ParsingLoadable.Parser parser, List list) {
        this.f76803a = parser;
        this.f76804b = list;
    }

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FilterableManifest parse(Uri uri, InputStream inputStream) {
        FilterableManifest filterableManifest = (FilterableManifest) this.f76803a.parse(uri, inputStream);
        List list = this.f76804b;
        return (list == null || list.isEmpty()) ? filterableManifest : (FilterableManifest) filterableManifest.copy(this.f76804b);
    }
}
