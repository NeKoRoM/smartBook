package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.offline.FilterableManifest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public abstract class HlsPlaylist implements FilterableManifest<HlsPlaylist> {

    /* JADX INFO: renamed from: a */
    public final String f78114a;

    /* JADX INFO: renamed from: b */
    public final List f78115b;

    /* JADX INFO: renamed from: c */
    public final boolean f78116c;

    protected HlsPlaylist(String str, List list, boolean z2) {
        this.f78114a = str;
        this.f78115b = Collections.unmodifiableList(list);
        this.f78116c = z2;
    }
}
