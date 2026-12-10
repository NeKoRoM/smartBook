package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class FullSegmentEncryptionKeyCache {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap f41695a;

    public FullSegmentEncryptionKeyCache(final int i3) {
        this.f41695a = new LinkedHashMap<Uri, byte[]>(i3 + 1, 1.0f, false) { // from class: androidx.media3.exoplayer.hls.FullSegmentEncryptionKeyCache.1
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
                return size() > i3;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public byte[] m35067a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return (byte[]) this.f41695a.get(uri);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m35068b(Uri uri, byte[] bArr) {
        return (byte[]) this.f41695a.put((Uri) Assertions.m32644e(uri), (byte[]) Assertions.m32644e(bArr));
    }

    /* JADX INFO: renamed from: c */
    public byte[] m35069c(Uri uri) {
        return (byte[]) this.f41695a.remove(Assertions.m32644e(uri));
    }
}
