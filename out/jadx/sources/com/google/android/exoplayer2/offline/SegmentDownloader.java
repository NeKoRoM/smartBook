package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.cache.AbstractC10204c;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheKeyFactory;
import com.google.android.exoplayer2.upstream.cache.CacheWriter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.RunnableFutureTask;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class SegmentDownloader<M extends FilterableManifest<M>> implements Downloader {

    /* JADX INFO: renamed from: a */
    private final DataSpec f76814a;

    /* JADX INFO: renamed from: b */
    private final ParsingLoadable.Parser f76815b;

    /* JADX INFO: renamed from: c */
    private final ArrayList f76816c;

    /* JADX INFO: renamed from: d */
    private final CacheDataSource.Factory f76817d;

    /* JADX INFO: renamed from: e */
    private final Cache f76818e;

    /* JADX INFO: renamed from: f */
    private final CacheKeyFactory f76819f;

    /* JADX INFO: renamed from: g */
    private final PriorityTaskManager f76820g;

    /* JADX INFO: renamed from: h */
    private final Executor f76821h;

    /* JADX INFO: renamed from: i */
    private final long f76822i;

    /* JADX INFO: renamed from: j */
    private final ArrayList f76823j;

    /* JADX INFO: renamed from: k */
    private volatile boolean f76824k;

    /* JADX INFO: loaded from: classes13.dex */
    private static final class ProgressNotifier implements CacheWriter.ProgressListener {

        /* JADX INFO: renamed from: a */
        private final Downloader.ProgressListener f76828a;

        /* JADX INFO: renamed from: b */
        private final long f76829b;

        /* JADX INFO: renamed from: c */
        private final int f76830c;

        /* JADX INFO: renamed from: d */
        private long f76831d;

        /* JADX INFO: renamed from: e */
        private int f76832e;

        public ProgressNotifier(Downloader.ProgressListener progressListener, long j3, int i3, long j4, int i4) {
            this.f76828a = progressListener;
            this.f76829b = j3;
            this.f76830c = i3;
            this.f76831d = j4;
            this.f76832e = i4;
        }

        /* JADX INFO: renamed from: b */
        private float m70589b() {
            long j3 = this.f76829b;
            if (j3 != -1 && j3 != 0) {
                return (this.f76831d * 100.0f) / j3;
            }
            int i3 = this.f76830c;
            if (i3 != 0) {
                return (this.f76832e * 100.0f) / i3;
            }
            return -1.0f;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CacheWriter.ProgressListener
        /* JADX INFO: renamed from: a */
        public void mo70590a(long j3, long j4, long j5) {
            long j6 = this.f76831d + j5;
            this.f76831d = j6;
            this.f76828a.mo70532a(this.f76829b, j6, m70589b());
        }

        /* JADX INFO: renamed from: c */
        public void m70591c() {
            this.f76832e++;
            this.f76828a.mo70532a(this.f76829b, this.f76831d, m70589b());
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    protected static class Segment implements Comparable<Segment> {

        /* JADX INFO: renamed from: b */
        public final long f76833b;

        /* JADX INFO: renamed from: c */
        public final DataSpec f76834c;

        public Segment(long j3, DataSpec dataSpec) {
            this.f76833b = j3;
            this.f76834c = dataSpec;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Segment segment) {
            return Util.m74046o(this.f76833b, segment.f76833b);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class SegmentDownloadRunnable extends RunnableFutureTask<Void, IOException> {

        /* JADX INFO: renamed from: j */
        public final Segment f76835j;

        /* JADX INFO: renamed from: k */
        public final CacheDataSource f76836k;

        /* JADX INFO: renamed from: l */
        private final ProgressNotifier f76837l;

        /* JADX INFO: renamed from: m */
        public final byte[] f76838m;

        /* JADX INFO: renamed from: n */
        private final CacheWriter f76839n;

        public SegmentDownloadRunnable(Segment segment, CacheDataSource cacheDataSource, ProgressNotifier progressNotifier, byte[] bArr) {
            this.f76835j = segment;
            this.f76836k = cacheDataSource;
            this.f76837l = progressNotifier;
            this.f76838m = bArr;
            this.f76839n = new CacheWriter(cacheDataSource, segment.f76834c, bArr, progressNotifier);
        }

        @Override // com.google.android.exoplayer2.util.RunnableFutureTask
        /* JADX INFO: renamed from: c */
        protected void mo70575c() {
            this.f76839n.m73462b();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.exoplayer2.util.RunnableFutureTask
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Void mo70576d() throws InterruptedIOException {
            this.f76839n.m73461a();
            ProgressNotifier progressNotifier = this.f76837l;
            if (progressNotifier == null) {
                return null;
            }
            progressNotifier.m70591c();
            return null;
        }
    }

    public SegmentDownloader(MediaItem mediaItem, ParsingLoadable.Parser parser, CacheDataSource.Factory factory, Executor executor, long j3) {
        Assertions.m73586e(mediaItem.f73661c);
        this.f76814a = m70581f(mediaItem.f73661c.f73758b);
        this.f76815b = parser;
        this.f76816c = new ArrayList(mediaItem.f73661c.f73762g);
        this.f76817d = factory;
        this.f76821h = executor;
        this.f76818e = (Cache) Assertions.m73586e(factory.m73440e());
        this.f76819f = factory.m73441f();
        this.f76820g = factory.m73442g();
        this.f76823j = new ArrayList();
        this.f76822i = Util.m73960B0(j3);
    }

    /* JADX INFO: renamed from: c */
    private void m70579c(RunnableFutureTask runnableFutureTask) {
        synchronized (this.f76823j) {
            try {
                if (this.f76824k) {
                    throw new InterruptedException();
                }
                this.f76823j.add(runnableFutureTask);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m70580d(DataSpec dataSpec, DataSpec dataSpec2) {
        if (dataSpec.f80035a.equals(dataSpec2.f80035a)) {
            long j3 = dataSpec.f80042h;
            if (j3 != -1 && dataSpec.f80041g + j3 == dataSpec2.f80041g && Util.m74015c(dataSpec.f80043i, dataSpec2.f80043i) && dataSpec.f80044j == dataSpec2.f80044j && dataSpec.f80037c == dataSpec2.f80037c && dataSpec.f80039e.equals(dataSpec2.f80039e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    protected static DataSpec m70581f(Uri uri) {
        return new DataSpec.Builder().m73302i(uri).m73295b(1).m73294a();
    }

    /* JADX INFO: renamed from: i */
    private static void m70582i(List list, CacheKeyFactory cacheKeyFactory, long j3) {
        HashMap map = new HashMap();
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            Segment segment = (Segment) list.get(i4);
            String strMo73452a = cacheKeyFactory.mo73452a(segment.f76834c);
            Integer num = (Integer) map.get(strMo73452a);
            Segment segment2 = num == null ? null : (Segment) list.get(num.intValue());
            if (segment2 == null || segment.f76833b > segment2.f76833b + j3 || !m70580d(segment2.f76834c, segment.f76834c)) {
                map.put(strMo73452a, Integer.valueOf(i3));
                list.set(i3, segment);
                i3++;
            } else {
                long j4 = segment.f76834c.f80042h;
                list.set(((Integer) Assertions.m73586e(num)).intValue(), new Segment(segment2.f76833b, segment2.f76834c.m73293f(0L, j4 != -1 ? segment2.f76834c.f80042h + j4 : -1L)));
            }
        }
        Util.m73982M0(list, i3, list.size());
    }

    /* JADX INFO: renamed from: j */
    private void m70583j(int i3) {
        synchronized (this.f76823j) {
            this.f76823j.remove(i3);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m70584k(RunnableFutureTask runnableFutureTask) {
        synchronized (this.f76823j) {
            this.f76823j.remove(runnableFutureTask);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0034 */
    @Override // com.google.android.exoplayer2.offline.Downloader
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo70570a(Downloader.ProgressListener progressListener) {
        CacheDataSource cacheDataSourceM73438b;
        byte[] bArr;
        int i3;
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        PriorityTaskManager priorityTaskManager = this.f76820g;
        if (priorityTaskManager != null) {
            priorityTaskManager.m73890a(-1000);
        }
        CacheDataSource cacheDataSourceM73438b2 = this.f76817d.m73438b();
        FilterableManifest filterableManifestM70586g = m70586g(cacheDataSourceM73438b2, this.f76814a, false);
        if (!this.f76816c.isEmpty()) {
            filterableManifestM70586g = (FilterableManifest) filterableManifestM70586g.copy(this.f76816c);
        }
        List listMo70587h = mo70587h(cacheDataSourceM73438b2, filterableManifestM70586g, false);
        Collections.sort(listMo70587h);
        m70582i(listMo70587h, this.f76819f, this.f76822i);
        int size = listMo70587h.size();
        long j3 = 0;
        long j4 = 0;
        int i4 = 0;
        for (int size2 = listMo70587h.size() - 1; size2 >= 0; size2 = i3 - 1) {
            DataSpec dataSpec = ((Segment) listMo70587h.get(size2)).f76834c;
            String strMo73452a = this.f76819f.mo73452a(dataSpec);
            long j5 = dataSpec.f80042h;
            if (j5 == -1) {
                long jM73558a = AbstractC10204c.m73558a(this.f76818e.getContentMetadata(strMo73452a));
                if (jM73558a != -1) {
                    j5 = jM73558a - dataSpec.f80041g;
                }
            }
            int i5 = size2;
            long jMo73413c = this.f76818e.mo73413c(strMo73452a, dataSpec.f80041g, j5);
            j4 += jMo73413c;
            if (j5 != -1) {
                if (j5 == jMo73413c) {
                    i4++;
                    i3 = i5;
                    listMo70587h.remove(i3);
                } else {
                    i3 = i5;
                }
                if (j3 != -1) {
                    j3 += j5;
                }
            } else {
                i3 = i5;
                j3 = -1;
            }
        }
        ProgressNotifier progressNotifier = progressListener != null ? new ProgressNotifier(progressListener, j3, size, j4, i4) : null;
        arrayDeque.addAll(listMo70587h);
        while (!this.f76824k && !arrayDeque.isEmpty()) {
            PriorityTaskManager priorityTaskManager2 = this.f76820g;
            if (priorityTaskManager2 != null) {
                priorityTaskManager2.m73891b(-1000);
            }
            if (arrayDeque2.isEmpty()) {
                cacheDataSourceM73438b = this.f76817d.m73438b();
                bArr = new byte[131072];
            } else {
                SegmentDownloadRunnable segmentDownloadRunnable = (SegmentDownloadRunnable) arrayDeque2.removeFirst();
                cacheDataSourceM73438b = segmentDownloadRunnable.f76836k;
                bArr = segmentDownloadRunnable.f76838m;
            }
            SegmentDownloadRunnable segmentDownloadRunnable2 = new SegmentDownloadRunnable((Segment) arrayDeque.removeFirst(), cacheDataSourceM73438b, progressNotifier, bArr);
            m70579c(segmentDownloadRunnable2);
            this.f76821h.execute(segmentDownloadRunnable2);
            for (int size3 = this.f76823j.size() - 1; size3 >= 0; size3--) {
                SegmentDownloadRunnable segmentDownloadRunnable3 = (SegmentDownloadRunnable) this.f76823j.get(size3);
                if (arrayDeque.isEmpty() || segmentDownloadRunnable3.isDone()) {
                    try {
                        segmentDownloadRunnable3.get();
                        m70583j(size3);
                        arrayDeque2.addLast(segmentDownloadRunnable3);
                    } catch (ExecutionException e3) {
                        Throwable th = (Throwable) Assertions.m73586e(e3.getCause());
                        if (th instanceof PriorityTaskManager.PriorityTooLowException) {
                            arrayDeque.addFirst(segmentDownloadRunnable3.f76835j);
                            m70583j(size3);
                            arrayDeque2.addLast(segmentDownloadRunnable3);
                        } else {
                            if (th instanceof IOException) {
                                throw ((IOException) th);
                            }
                            Util.m73994S0(th);
                        }
                    }
                }
            }
            segmentDownloadRunnable2.m73898b();
        }
        for (int i6 = 0; i6 < this.f76823j.size(); i6++) {
            ((RunnableFutureTask) this.f76823j.get(i6)).cancel(true);
        }
        for (int size4 = this.f76823j.size() - 1; size4 >= 0; size4--) {
            ((RunnableFutureTask) this.f76823j.get(size4)).m73897a();
            m70583j(size4);
        }
        PriorityTaskManager priorityTaskManager3 = this.f76820g;
        if (priorityTaskManager3 != null) {
            priorityTaskManager3.m73893d(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void cancel() {
        synchronized (this.f76823j) {
            try {
                this.f76824k = true;
                for (int i3 = 0; i3 < this.f76823j.size(); i3++) {
                    ((RunnableFutureTask) this.f76823j.get(i3)).cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    protected final Object m70585e(RunnableFutureTask runnableFutureTask, boolean z2) throws Throwable {
        if (z2) {
            runnableFutureTask.run();
            try {
                return runnableFutureTask.get();
            } catch (ExecutionException e3) {
                Throwable th = (Throwable) Assertions.m73586e(e3.getCause());
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                Util.m73994S0(e3);
            }
        }
        while (!this.f76824k) {
            PriorityTaskManager priorityTaskManager = this.f76820g;
            if (priorityTaskManager != null) {
                priorityTaskManager.m73891b(-1000);
            }
            m70579c(runnableFutureTask);
            this.f76821h.execute(runnableFutureTask);
            try {
                Object obj = runnableFutureTask.get();
                runnableFutureTask.m73897a();
                m70584k(runnableFutureTask);
                return obj;
            } catch (ExecutionException e4) {
                try {
                    Throwable th2 = (Throwable) Assertions.m73586e(e4.getCause());
                    if (!(th2 instanceof PriorityTaskManager.PriorityTooLowException)) {
                        if (th2 instanceof IOException) {
                            throw ((IOException) th2);
                        }
                        Util.m73994S0(e4);
                    }
                    runnableFutureTask.m73897a();
                    m70584k(runnableFutureTask);
                } catch (Throwable th3) {
                    runnableFutureTask.m73897a();
                    m70584k(runnableFutureTask);
                    throw th3;
                }
            }
        }
        throw new InterruptedException();
    }

    /* JADX INFO: renamed from: g */
    protected final FilterableManifest m70586g(final DataSource dataSource, final DataSpec dataSpec, boolean z2) {
        return (FilterableManifest) m70585e(new RunnableFutureTask<M, IOException>() { // from class: com.google.android.exoplayer2.offline.SegmentDownloader.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.exoplayer2.util.RunnableFutureTask
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public FilterableManifest mo70576d() {
                return (FilterableManifest) ParsingLoadable.m73380e(dataSource, SegmentDownloader.this.f76815b, dataSpec, 4);
            }
        }, z2);
    }

    /* JADX INFO: renamed from: h */
    protected abstract List mo70587h(DataSource dataSource, FilterableManifest filterableManifest, boolean z2);

    @Override // com.google.android.exoplayer2.offline.Downloader
    public final void remove() {
        CacheDataSource cacheDataSourceM73439c = this.f76817d.m73439c();
        try {
            List listMo70587h = mo70587h(cacheDataSourceM73439c, m70586g(cacheDataSourceM73439c, this.f76814a, true), true);
            for (int i3 = 0; i3 < listMo70587h.size(); i3++) {
                this.f76818e.mo73412b(this.f76819f.mo73452a(((Segment) listMo70587h.get(i3)).f76834c));
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception unused2) {
        } finally {
            this.f76818e.mo73412b(this.f76819f.mo73452a(this.f76814a));
        }
    }
}
