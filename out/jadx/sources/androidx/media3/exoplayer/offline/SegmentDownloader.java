package androidx.media3.exoplayer.offline;

import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.RunnableFutureTask;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.AbstractC2563c;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheKeyFactory;
import androidx.media3.datasource.cache.CacheWriter;
import androidx.media3.exoplayer.offline.FilterableManifest;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public abstract class SegmentDownloader<M extends FilterableManifest<M>> implements Downloader {

    /* JADX INFO: renamed from: a */
    private final DataSpec f42424a;

    /* JADX INFO: renamed from: b */
    private final ParsingLoadable.Parser f42425b;

    /* JADX INFO: renamed from: c */
    private final ArrayList f42426c;

    /* JADX INFO: renamed from: d */
    private final CacheDataSource.Factory f42427d;

    /* JADX INFO: renamed from: e */
    private final Cache f42428e;

    /* JADX INFO: renamed from: f */
    private final CacheKeyFactory f42429f;

    /* JADX INFO: renamed from: g */
    private final PriorityTaskManager f42430g;

    /* JADX INFO: renamed from: h */
    private final Executor f42431h;

    /* JADX INFO: renamed from: i */
    private final long f42432i;

    /* JADX INFO: renamed from: j */
    private final ArrayList f42433j;

    /* JADX INFO: renamed from: k */
    private volatile boolean f42434k;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class ProgressNotifier implements CacheWriter.ProgressListener {

        /* JADX INFO: renamed from: a */
        private final Downloader.ProgressListener f42438a;

        /* JADX INFO: renamed from: b */
        private final long f42439b;

        /* JADX INFO: renamed from: c */
        private final int f42440c;

        /* JADX INFO: renamed from: d */
        private long f42441d;

        /* JADX INFO: renamed from: e */
        private int f42442e;

        public ProgressNotifier(Downloader.ProgressListener progressListener, long j3, int i3, long j4, int i4) {
            this.f42438a = progressListener;
            this.f42439b = j3;
            this.f42440c = i3;
            this.f42441d = j4;
            this.f42442e = i4;
        }

        /* JADX INFO: renamed from: b */
        private float m35788b() {
            long j3 = this.f42439b;
            if (j3 != -1 && j3 != 0) {
                return (this.f42441d * 100.0f) / j3;
            }
            int i3 = this.f42440c;
            if (i3 != 0) {
                return (this.f42442e * 100.0f) / i3;
            }
            return -1.0f;
        }

        @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
        /* JADX INFO: renamed from: a */
        public void mo33251a(long j3, long j4, long j5) {
            long j6 = this.f42441d + j5;
            this.f42441d = j6;
            this.f42438a.mo35733a(this.f42439b, j6, m35788b());
        }

        /* JADX INFO: renamed from: c */
        public void m35789c() {
            this.f42442e++;
            this.f42438a.mo35733a(this.f42439b, this.f42441d, m35788b());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    protected static class Segment implements Comparable<Segment> {

        /* JADX INFO: renamed from: b */
        public final long f42443b;

        /* JADX INFO: renamed from: c */
        public final DataSpec f42444c;

        public Segment(long j3, DataSpec dataSpec) {
            this.f42443b = j3;
            this.f42444c = dataSpec;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Segment segment) {
            return Util.m33014n(this.f42443b, segment.f42443b);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class SegmentDownloadRunnable extends RunnableFutureTask<Void, IOException> {

        /* JADX INFO: renamed from: j */
        public final Segment f42445j;

        /* JADX INFO: renamed from: k */
        public final CacheDataSource f42446k;

        /* JADX INFO: renamed from: l */
        private final ProgressNotifier f42447l;

        /* JADX INFO: renamed from: m */
        public final byte[] f42448m;

        /* JADX INFO: renamed from: n */
        private final CacheWriter f42449n;

        public SegmentDownloadRunnable(Segment segment, CacheDataSource cacheDataSource, ProgressNotifier progressNotifier, byte[] bArr) {
            this.f42445j = segment;
            this.f42446k = cacheDataSource;
            this.f42447l = progressNotifier;
            this.f42448m = bArr;
            this.f42449n = new CacheWriter(cacheDataSource, segment.f42444c, bArr, progressNotifier);
        }

        @Override // androidx.media3.common.util.RunnableFutureTask
        /* JADX INFO: renamed from: c */
        protected void mo32880c() {
            this.f42449n.m33250b();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.media3.common.util.RunnableFutureTask
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Void mo32881d() throws InterruptedIOException {
            this.f42449n.m33249a();
            ProgressNotifier progressNotifier = this.f42447l;
            if (progressNotifier == null) {
                return null;
            }
            progressNotifier.m35789c();
            return null;
        }
    }

    public SegmentDownloader(MediaItem mediaItem, ParsingLoadable.Parser parser, CacheDataSource.Factory factory, Executor executor, long j3) {
        Assertions.m32644e(mediaItem.f39027c);
        this.f42424a = m35781f(mediaItem.f39027c.f39126b);
        this.f42425b = parser;
        this.f42426c = new ArrayList(mediaItem.f39027c.f39130g);
        this.f42427d = factory;
        this.f42431h = executor;
        this.f42428e = (Cache) Assertions.m32644e(factory.m33228e());
        this.f42429f = factory.m33229f();
        this.f42430g = factory.m33230g();
        this.f42433j = new ArrayList();
        this.f42432i = Util.m32936G0(j3);
    }

    /* JADX INFO: renamed from: c */
    private void m35779c(RunnableFutureTask runnableFutureTask) {
        synchronized (this.f42433j) {
            try {
                if (this.f42434k) {
                    throw new InterruptedException();
                }
                this.f42433j.add(runnableFutureTask);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m35780d(DataSpec dataSpec, DataSpec dataSpec2) {
        if (dataSpec.f40074a.equals(dataSpec2.f40074a)) {
            long j3 = dataSpec.f40081h;
            if (j3 != -1 && dataSpec.f40080g + j3 == dataSpec2.f40080g && Util.m32981c(dataSpec.f40082i, dataSpec2.f40082i) && dataSpec.f40083j == dataSpec2.f40083j && dataSpec.f40076c == dataSpec2.f40076c && dataSpec.f40078e.equals(dataSpec2.f40078e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    protected static DataSpec m35781f(Uri uri) {
        return new DataSpec.Builder().m33138i(uri).m33131b(1).m33130a();
    }

    /* JADX INFO: renamed from: i */
    private static void m35782i(List list, CacheKeyFactory cacheKeyFactory, long j3) {
        HashMap map = new HashMap();
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            Segment segment = (Segment) list.get(i4);
            String strMo33240a = cacheKeyFactory.mo33240a(segment.f42444c);
            Integer num = (Integer) map.get(strMo33240a);
            Segment segment2 = num == null ? null : (Segment) list.get(num.intValue());
            if (segment2 == null || segment.f42443b > segment2.f42443b + j3 || !m35780d(segment2.f42444c, segment.f42444c)) {
                map.put(strMo33240a, Integer.valueOf(i3));
                list.set(i3, segment);
                i3++;
            } else {
                long j4 = segment.f42444c.f40081h;
                list.set(((Integer) Assertions.m32644e(num)).intValue(), new Segment(segment2.f42443b, segment2.f42444c.m33128f(0L, j4 != -1 ? segment2.f42444c.f40081h + j4 : -1L)));
            }
        }
        Util.m32956Q0(list, i3, list.size());
    }

    /* JADX INFO: renamed from: j */
    private void m35783j(int i3) {
        synchronized (this.f42433j) {
            this.f42433j.remove(i3);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m35784k(RunnableFutureTask runnableFutureTask) {
        synchronized (this.f42433j) {
            this.f42433j.remove(runnableFutureTask);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0034 */
    @Override // androidx.media3.exoplayer.offline.Downloader
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo35772a(Downloader.ProgressListener progressListener) {
        CacheDataSource cacheDataSourceM33226b;
        byte[] bArr;
        int i3;
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        PriorityTaskManager priorityTaskManager = this.f42430g;
        if (priorityTaskManager != null) {
            priorityTaskManager.m32163a(-1000);
        }
        CacheDataSource cacheDataSourceM33226b2 = this.f42427d.m33226b();
        FilterableManifest filterableManifestM35786g = m35786g(cacheDataSourceM33226b2, this.f42424a, false);
        if (!this.f42426c.isEmpty()) {
            filterableManifestM35786g = (FilterableManifest) filterableManifestM35786g.copy(this.f42426c);
        }
        List listMo35255h = mo35255h(cacheDataSourceM33226b2, filterableManifestM35786g, false);
        Collections.sort(listMo35255h);
        m35782i(listMo35255h, this.f42429f, this.f42432i);
        int size = listMo35255h.size();
        long j3 = 0;
        long j4 = 0;
        int i4 = 0;
        for (int size2 = listMo35255h.size() - 1; size2 >= 0; size2 = i3 - 1) {
            DataSpec dataSpec = ((Segment) listMo35255h.get(size2)).f42444c;
            String strMo33240a = this.f42429f.mo33240a(dataSpec);
            long j5 = dataSpec.f40081h;
            if (j5 == -1) {
                long jM33347a = AbstractC2563c.m33347a(this.f42428e.getContentMetadata(strMo33240a));
                if (jM33347a != -1) {
                    j5 = jM33347a - dataSpec.f40080g;
                }
            }
            int i5 = size2;
            long jMo33198c = this.f42428e.mo33198c(strMo33240a, dataSpec.f40080g, j5);
            j4 += jMo33198c;
            if (j5 != -1) {
                if (j5 == jMo33198c) {
                    i4++;
                    i3 = i5;
                    listMo35255h.remove(i3);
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
        arrayDeque.addAll(listMo35255h);
        while (!this.f42434k && !arrayDeque.isEmpty()) {
            PriorityTaskManager priorityTaskManager2 = this.f42430g;
            if (priorityTaskManager2 != null) {
                priorityTaskManager2.m32164b(-1000);
            }
            if (arrayDeque2.isEmpty()) {
                cacheDataSourceM33226b = this.f42427d.m33226b();
                bArr = new byte[131072];
            } else {
                SegmentDownloadRunnable segmentDownloadRunnable = (SegmentDownloadRunnable) arrayDeque2.removeFirst();
                cacheDataSourceM33226b = segmentDownloadRunnable.f42446k;
                bArr = segmentDownloadRunnable.f42448m;
            }
            SegmentDownloadRunnable segmentDownloadRunnable2 = new SegmentDownloadRunnable((Segment) arrayDeque.removeFirst(), cacheDataSourceM33226b, progressNotifier, bArr);
            m35779c(segmentDownloadRunnable2);
            this.f42431h.execute(segmentDownloadRunnable2);
            for (int size3 = this.f42433j.size() - 1; size3 >= 0; size3--) {
                SegmentDownloadRunnable segmentDownloadRunnable3 = (SegmentDownloadRunnable) this.f42433j.get(size3);
                if (arrayDeque.isEmpty() || segmentDownloadRunnable3.isDone()) {
                    try {
                        segmentDownloadRunnable3.get();
                        m35783j(size3);
                        arrayDeque2.addLast(segmentDownloadRunnable3);
                    } catch (ExecutionException e3) {
                        Throwable th = (Throwable) Assertions.m32644e(e3.getCause());
                        if (th instanceof PriorityTaskManager.PriorityTooLowException) {
                            arrayDeque.addFirst(segmentDownloadRunnable3.f42445j);
                            m35783j(size3);
                            arrayDeque2.addLast(segmentDownloadRunnable3);
                        } else {
                            if (th instanceof IOException) {
                                throw ((IOException) th);
                            }
                            Util.m32972Y0(th);
                        }
                    }
                }
            }
            segmentDownloadRunnable2.m32879b();
        }
        for (int i6 = 0; i6 < this.f42433j.size(); i6++) {
            ((RunnableFutureTask) this.f42433j.get(i6)).cancel(true);
        }
        for (int size4 = this.f42433j.size() - 1; size4 >= 0; size4--) {
            ((RunnableFutureTask) this.f42433j.get(size4)).m32878a();
            m35783j(size4);
        }
        PriorityTaskManager priorityTaskManager3 = this.f42430g;
        if (priorityTaskManager3 != null) {
            priorityTaskManager3.m32166d(-1000);
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public void cancel() {
        synchronized (this.f42433j) {
            try {
                this.f42434k = true;
                for (int i3 = 0; i3 < this.f42433j.size(); i3++) {
                    ((RunnableFutureTask) this.f42433j.get(i3)).cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    protected final Object m35785e(RunnableFutureTask runnableFutureTask, boolean z2) throws Throwable {
        if (z2) {
            runnableFutureTask.run();
            try {
                return runnableFutureTask.get();
            } catch (ExecutionException e3) {
                Throwable th = (Throwable) Assertions.m32644e(e3.getCause());
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                Util.m32972Y0(e3);
            }
        }
        while (!this.f42434k) {
            PriorityTaskManager priorityTaskManager = this.f42430g;
            if (priorityTaskManager != null) {
                priorityTaskManager.m32164b(-1000);
            }
            m35779c(runnableFutureTask);
            this.f42431h.execute(runnableFutureTask);
            try {
                Object obj = runnableFutureTask.get();
                runnableFutureTask.m32878a();
                m35784k(runnableFutureTask);
                return obj;
            } catch (ExecutionException e4) {
                try {
                    Throwable th2 = (Throwable) Assertions.m32644e(e4.getCause());
                    if (!(th2 instanceof PriorityTaskManager.PriorityTooLowException)) {
                        if (th2 instanceof IOException) {
                            throw ((IOException) th2);
                        }
                        Util.m32972Y0(e4);
                    }
                    runnableFutureTask.m32878a();
                    m35784k(runnableFutureTask);
                } catch (Throwable th3) {
                    runnableFutureTask.m32878a();
                    m35784k(runnableFutureTask);
                    throw th3;
                }
            }
        }
        throw new InterruptedException();
    }

    /* JADX INFO: renamed from: g */
    protected final FilterableManifest m35786g(final DataSource dataSource, final DataSpec dataSpec, boolean z2) {
        return (FilterableManifest) m35785e(new RunnableFutureTask<M, IOException>() { // from class: androidx.media3.exoplayer.offline.SegmentDownloader.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.media3.common.util.RunnableFutureTask
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public FilterableManifest mo32881d() {
                return (FilterableManifest) ParsingLoadable.m36798e(dataSource, SegmentDownloader.this.f42425b, dataSpec, 4);
            }
        }, z2);
    }

    /* JADX INFO: renamed from: h */
    protected abstract List mo35255h(DataSource dataSource, FilterableManifest filterableManifest, boolean z2);

    @Override // androidx.media3.exoplayer.offline.Downloader
    public final void remove() {
        CacheDataSource cacheDataSourceM33227c = this.f42427d.m33227c();
        try {
            List listMo35255h = mo35255h(cacheDataSourceM33227c, m35786g(cacheDataSourceM33227c, this.f42424a, true), true);
            for (int i3 = 0; i3 < listMo35255h.size(); i3++) {
                this.f42428e.mo33197b(this.f42429f.mo33240a(((Segment) listMo35255h.get(i3)).f42444c));
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception unused2) {
        } finally {
            this.f42428e.mo33197b(this.f42429f.mo33240a(this.f42424a));
        }
    }
}
