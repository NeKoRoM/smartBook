package com.google.android.exoplayer2.upstream;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface DataSink {

    /* JADX INFO: loaded from: classes5.dex */
    public interface Factory {
        DataSink createDataSink();
    }

    /* JADX INFO: renamed from: b */
    void mo73217b(DataSpec dataSpec);

    void close();

    void write(byte[] bArr, int i3, int i4);
}
