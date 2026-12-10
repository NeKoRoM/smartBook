package androidx.media3.exoplayer.hls.playlist;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.offline.FilterableManifest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public abstract class HlsPlaylist implements FilterableManifest<HlsPlaylist> {

    /* JADX INFO: renamed from: a */
    public final String f42016a;

    /* JADX INFO: renamed from: b */
    public final List f42017b;

    /* JADX INFO: renamed from: c */
    public final boolean f42018c;

    protected HlsPlaylist(String str, List list, boolean z2) {
        this.f42016a = str;
        this.f42017b = Collections.unmodifiableList(list);
        this.f42018c = z2;
    }
}
