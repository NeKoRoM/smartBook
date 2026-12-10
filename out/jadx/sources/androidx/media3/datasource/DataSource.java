package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.DataReader;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public interface DataSource extends DataReader {

    /* JADX INFO: loaded from: classes5.dex */
    public interface Factory {
        DataSource createDataSource();
    }

    /* JADX INFO: renamed from: b */
    long mo33106b(DataSpec dataSpec);

    /* JADX INFO: renamed from: c */
    void mo33107c(TransferListener transferListener);

    void close();

    Map getResponseHeaders();

    Uri getUri();
}
