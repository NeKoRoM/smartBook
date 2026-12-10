package androidx.media3.exoplayer.offline;

import android.util.SparseArray;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.exoplayer.hls.offline.HlsDownloader;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public class DefaultDownloaderFactory implements DownloaderFactory {

    /* JADX INFO: renamed from: c */
    private static final SparseArray f42314c = m35664c();

    /* JADX INFO: renamed from: a */
    private final CacheDataSource.Factory f42315a;

    /* JADX INFO: renamed from: b */
    private final Executor f42316b;

    /* JADX INFO: renamed from: b */
    private Downloader m35663b(DownloadRequest downloadRequest, int i3) {
        Constructor constructor = (Constructor) f42314c.get(i3);
        if (constructor == null) {
            throw new IllegalStateException("Module missing for content type " + i3);
        }
        try {
            return (Downloader) constructor.newInstance(new MediaItem.Builder().m31944j(downloadRequest.f42376c).m31941g(downloadRequest.f42378f).m31936b(downloadRequest.f42380h).m31935a(), this.f42315a, this.f42316b);
        } catch (Exception e3) {
            throw new IllegalStateException("Failed to instantiate downloader for content type " + i3, e3);
        }
    }

    /* JADX INFO: renamed from: c */
    private static SparseArray m35664c() {
        SparseArray sparseArray = new SparseArray();
        try {
            sparseArray.put(0, m35665d(Class.forName("androidx.media3.exoplayer.dash.offline.DashDownloader")));
        } catch (ClassNotFoundException unused) {
        }
        try {
            sparseArray.put(2, m35665d(HlsDownloader.class));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            sparseArray.put(1, m35665d(Class.forName("androidx.media3.exoplayer.smoothstreaming.offline.SsDownloader")));
        } catch (ClassNotFoundException unused3) {
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: d */
    private static Constructor m35665d(Class cls) {
        try {
            return cls.asSubclass(Downloader.class).getConstructor(MediaItem.class, CacheDataSource.Factory.class, Executor.class);
        } catch (NoSuchMethodException e3) {
            throw new IllegalStateException("Downloader constructor missing", e3);
        }
    }

    @Override // androidx.media3.exoplayer.offline.DownloaderFactory
    /* JADX INFO: renamed from: a */
    public Downloader mo35666a(DownloadRequest downloadRequest) {
        int iM33025r0 = Util.m33025r0(downloadRequest.f42376c, downloadRequest.f42377d);
        if (iM33025r0 == 0 || iM33025r0 == 1 || iM33025r0 == 2) {
            return m35663b(downloadRequest, iM33025r0);
        }
        if (iM33025r0 == 4) {
            return new ProgressiveDownloader(new MediaItem.Builder().m31944j(downloadRequest.f42376c).m31936b(downloadRequest.f42380h).m31935a(), this.f42315a, this.f42316b);
        }
        throw new IllegalArgumentException("Unsupported type: " + iM33025r0);
    }
}
