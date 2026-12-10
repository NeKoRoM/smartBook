package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class PriorityDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f40155a;

    /* JADX INFO: renamed from: b */
    private final PriorityTaskManager f40156b;

    /* JADX INFO: renamed from: c */
    private final int f40157c;

    /* JADX INFO: loaded from: classes.dex */
    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: a */
        private final DataSource.Factory f40158a;

        /* JADX INFO: renamed from: b */
        private final PriorityTaskManager f40159b;

        /* JADX INFO: renamed from: c */
        private final int f40160c;

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PriorityDataSource createDataSource() {
            return new PriorityDataSource(this.f40158a.createDataSource(), this.f40159b, this.f40160c);
        }
    }

    public PriorityDataSource(DataSource dataSource, PriorityTaskManager priorityTaskManager, int i3) {
        this.f40155a = (DataSource) Assertions.m32644e(dataSource);
        this.f40156b = (PriorityTaskManager) Assertions.m32644e(priorityTaskManager);
        this.f40157c = i3;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) {
        this.f40156b.m32165c(this.f40157c);
        return this.f40155a.mo33106b(dataSpec);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public void mo33107c(TransferListener transferListener) {
        Assertions.m32644e(transferListener);
        this.f40155a.mo33107c(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f40155a.close();
    }

    @Override // androidx.media3.datasource.DataSource
    public Map getResponseHeaders() {
        return this.f40155a.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40155a.getUri();
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        this.f40156b.m32165c(this.f40157c);
        return this.f40155a.read(bArr, i3, i4);
    }
}
