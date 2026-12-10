package androidx.media3.exoplayer.offline;

import androidx.media3.common.MediaItem;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.RunnableFutureTask;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheWriter;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class ProgressiveDownloader implements Downloader {

    /* JADX INFO: renamed from: a */
    private final Executor f42415a;

    /* JADX INFO: renamed from: b */
    private final DataSpec f42416b;

    /* JADX INFO: renamed from: c */
    private final CacheDataSource f42417c;

    /* JADX INFO: renamed from: d */
    private final CacheWriter f42418d;

    /* JADX INFO: renamed from: e */
    private final PriorityTaskManager f42419e;

    /* JADX INFO: renamed from: f */
    private Downloader.ProgressListener f42420f;

    /* JADX INFO: renamed from: g */
    private volatile RunnableFutureTask f42421g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f42422h;

    public ProgressiveDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this.f42415a = (Executor) Assertions.m32644e(executor);
        Assertions.m32644e(mediaItem.f39027c);
        DataSpec dataSpecM33130a = new DataSpec.Builder().m33138i(mediaItem.f39027c.f39126b).m33135f(mediaItem.f39027c.f39131h).m33131b(4).m33130a();
        this.f42416b = dataSpecM33130a;
        CacheDataSource cacheDataSourceM33226b = factory.m33226b();
        this.f42417c = cacheDataSourceM33226b;
        this.f42418d = new CacheWriter(cacheDataSourceM33226b, dataSpecM33130a, null, new CacheWriter.ProgressListener() { // from class: androidx.media3.exoplayer.offline.f
            @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
            /* JADX INFO: renamed from: a */
            public final void mo33251a(long j3, long j4, long j5) {
                this.f42453a.m35776d(j3, j4, j5);
            }
        });
        this.f42419e = factory.m33230g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m35776d(long j3, long j4, long j5) {
        Downloader.ProgressListener progressListener = this.f42420f;
        if (progressListener == null) {
            return;
        }
        progressListener.mo35733a(j3, j4, (j3 == -1 || j3 == 0) ? -1.0f : (j4 * 100.0f) / j3);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0021 */
    @Override // androidx.media3.exoplayer.offline.Downloader
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo35772a(Downloader.ProgressListener progressListener) {
        this.f42420f = progressListener;
        PriorityTaskManager priorityTaskManager = this.f42419e;
        if (priorityTaskManager != null) {
            priorityTaskManager.m32163a(-1000);
        }
        boolean z2 = false;
        while (!z2) {
            if (this.f42422h) {
                break;
            }
            this.f42421g = new RunnableFutureTask<Void, IOException>() { // from class: androidx.media3.exoplayer.offline.ProgressiveDownloader.1
                @Override // androidx.media3.common.util.RunnableFutureTask
                /* JADX INFO: renamed from: c */
                protected void mo32880c() {
                    ProgressiveDownloader.this.f42418d.m33250b();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // androidx.media3.common.util.RunnableFutureTask
                /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
                public Void mo32881d() throws InterruptedIOException {
                    ProgressiveDownloader.this.f42418d.m33249a();
                    return null;
                }
            };
            PriorityTaskManager priorityTaskManager2 = this.f42419e;
            if (priorityTaskManager2 != null) {
                priorityTaskManager2.m32164b(-1000);
            }
            this.f42415a.execute(this.f42421g);
            try {
                this.f42421g.get();
                z2 = true;
            } catch (ExecutionException e3) {
                Throwable th = (Throwable) Assertions.m32644e(e3.getCause());
                if (!(th instanceof PriorityTaskManager.PriorityTooLowException)) {
                    if (th instanceof IOException) {
                        throw ((IOException) th);
                    }
                    Util.m32972Y0(th);
                }
            }
        }
        ((RunnableFutureTask) Assertions.m32644e(this.f42421g)).m32878a();
        PriorityTaskManager priorityTaskManager3 = this.f42419e;
        if (priorityTaskManager3 != null) {
            priorityTaskManager3.m32166d(-1000);
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public void cancel() {
        this.f42422h = true;
        RunnableFutureTask runnableFutureTask = this.f42421g;
        if (runnableFutureTask != null) {
            runnableFutureTask.cancel(true);
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public void remove() {
        this.f42417c.m33222e().mo33197b(this.f42417c.m33223f().mo33240a(this.f42416b));
    }
}
