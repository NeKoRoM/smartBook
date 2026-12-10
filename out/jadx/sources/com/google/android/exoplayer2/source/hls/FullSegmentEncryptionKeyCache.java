package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class FullSegmentEncryptionKeyCache {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap f77793a;

    public FullSegmentEncryptionKeyCache(final int i3) {
        this.f77793a = new LinkedHashMap<Uri, byte[]>(i3 + 1, 1.0f, false) { // from class: com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache.1
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
                return size() > i3;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public byte[] m71515a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return (byte[]) this.f77793a.get(uri);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m71516b(Uri uri, byte[] bArr) {
        return (byte[]) this.f77793a.put((Uri) Assertions.m73586e(uri), (byte[]) Assertions.m73586e(bArr));
    }

    /* JADX INFO: renamed from: c */
    public byte[] m71517c(Uri uri) {
        return (byte[]) this.f77793a.remove(Assertions.m73586e(uri));
    }
}
