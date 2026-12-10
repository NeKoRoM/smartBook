package androidx.media3.exoplayer.offline;

import androidx.media3.common.util.UnstableApi;
import java.io.Closeable;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public interface DownloadCursor extends Closeable {
    /* JADX INFO: renamed from: G */
    Download mo35662G();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getPosition();

    boolean moveToNext();

    boolean moveToPosition(int i3);
}
