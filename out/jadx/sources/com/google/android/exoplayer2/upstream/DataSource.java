package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public interface DataSource extends DataReader {

    /* JADX INFO: loaded from: classes.dex */
    public interface Factory {
        DataSource createDataSource();
    }

    /* JADX INFO: renamed from: b */
    long mo70779b(DataSpec dataSpec);

    void close();

    /* JADX INFO: renamed from: d */
    void mo70780d(TransferListener transferListener);

    Map getResponseHeaders();

    Uri getUri();
}
