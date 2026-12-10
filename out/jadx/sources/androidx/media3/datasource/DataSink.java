package androidx.media3.datasource;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface DataSink {

    /* JADX INFO: loaded from: classes5.dex */
    public interface Factory {
        DataSink createDataSink();
    }

    /* JADX INFO: renamed from: b */
    void mo33105b(DataSpec dataSpec);

    void close();

    void write(byte[] bArr, int i3, int i4);
}
