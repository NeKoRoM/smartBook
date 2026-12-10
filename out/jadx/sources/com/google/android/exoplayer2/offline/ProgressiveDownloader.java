package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheWriter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.RunnableFutureTask;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class ProgressiveDownloader implements Downloader {

    /* JADX INFO: renamed from: a */
    private final Executor f76805a;

    /* JADX INFO: renamed from: b */
    private final DataSpec f76806b;

    /* JADX INFO: renamed from: c */
    private final CacheDataSource f76807c;

    /* JADX INFO: renamed from: d */
    private final CacheWriter f76808d;

    /* JADX INFO: renamed from: e */
    private final PriorityTaskManager f76809e;

    /* JADX INFO: renamed from: f */
    private Downloader.ProgressListener f76810f;

    /* JADX INFO: renamed from: g */
    private volatile RunnableFutureTask f76811g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f76812h;

    public ProgressiveDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this.f76805a = (Executor) Assertions.m73586e(executor);
        Assertions.m73586e(mediaItem.f73661c);
        DataSpec dataSpecM73294a = new DataSpec.Builder().m73302i(mediaItem.f73661c.f73758b).m73299f(mediaItem.f73661c.f73763h).m73295b(4).m73294a();
        this.f76806b = dataSpecM73294a;
        CacheDataSource cacheDataSourceM73438b = factory.m73438b();
        this.f76807c = cacheDataSourceM73438b;
        this.f76808d = new CacheWriter(cacheDataSourceM73438b, dataSpecM73294a, null, new CacheWriter.ProgressListener() { // from class: com.google.android.exoplayer2.offline.f
            @Override // com.google.android.exoplayer2.upstream.cache.CacheWriter.ProgressListener
            /* JADX INFO: renamed from: a */
            public final void mo70590a(long j3, long j4, long j5) {
                this.f76849a.m70574d(j3, j4, j5);
            }
        });
        this.f76809e = factory.m73442g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m70574d(long j3, long j4, long j5) {
        Downloader.ProgressListener progressListener = this.f76810f;
        if (progressListener == null) {
            return;
        }
        progressListener.mo70532a(j3, j4, (j3 == -1 || j3 == 0) ? -1.0f : (j4 * 100.0f) / j3);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0021 */
    @Override // com.google.android.exoplayer2.offline.Downloader
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo70570a(Downloader.ProgressListener progressListener) {
        this.f76810f = progressListener;
        PriorityTaskManager priorityTaskManager = this.f76809e;
        if (priorityTaskManager != null) {
            priorityTaskManager.m73890a(-1000);
        }
        boolean z2 = false;
        while (!z2) {
            if (this.f76812h) {
                break;
            }
            this.f76811g = new RunnableFutureTask<Void, IOException>() { // from class: com.google.android.exoplayer2.offline.ProgressiveDownloader.1
                @Override // com.google.android.exoplayer2.util.RunnableFutureTask
                /* JADX INFO: renamed from: c */
                protected void mo70575c() {
                    ProgressiveDownloader.this.f76808d.m73462b();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.android.exoplayer2.util.RunnableFutureTask
                /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
                public Void mo70576d() throws InterruptedIOException {
                    ProgressiveDownloader.this.f76808d.m73461a();
                    return null;
                }
            };
            PriorityTaskManager priorityTaskManager2 = this.f76809e;
            if (priorityTaskManager2 != null) {
                priorityTaskManager2.m73891b(-1000);
            }
            this.f76805a.execute(this.f76811g);
            try {
                this.f76811g.get();
                z2 = true;
            } catch (ExecutionException e3) {
                Throwable th = (Throwable) Assertions.m73586e(e3.getCause());
                if (!(th instanceof PriorityTaskManager.PriorityTooLowException)) {
                    if (th instanceof IOException) {
                        throw ((IOException) th);
                    }
                    Util.m73994S0(th);
                }
            }
        }
        ((RunnableFutureTask) Assertions.m73586e(this.f76811g)).m73897a();
        PriorityTaskManager priorityTaskManager3 = this.f76809e;
        if (priorityTaskManager3 != null) {
            priorityTaskManager3.m73893d(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void cancel() {
        this.f76812h = true;
        RunnableFutureTask runnableFutureTask = this.f76811g;
        if (runnableFutureTask != null) {
            runnableFutureTask.cancel(true);
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void remove() {
        this.f76807c.m73434i().mo73412b(this.f76807c.m73435j().mo73452a(this.f76806b));
    }
}
