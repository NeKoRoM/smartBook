package com.google.android.exoplayer2.offline;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface DownloadCursor extends Closeable {
    /* JADX INFO: renamed from: G */
    Download mo70462G();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getPosition();

    boolean moveToNext();

    boolean moveToPosition(int i3);
}
