package com.google.android.exoplayer2.offline;

import android.util.SparseArray;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.source.dash.offline.DashDownloader;
import com.google.android.exoplayer2.source.hls.offline.HlsDownloader;
import com.google.android.exoplayer2.source.smoothstreaming.offline.SsDownloader;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.util.Util;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DefaultDownloaderFactory implements DownloaderFactory {

    /* JADX INFO: renamed from: c */
    private static final SparseArray f76704c = m70464c();

    /* JADX INFO: renamed from: a */
    private final CacheDataSource.Factory f76705a;

    /* JADX INFO: renamed from: b */
    private final Executor f76706b;

    /* JADX INFO: renamed from: b */
    private Downloader m70463b(DownloadRequest downloadRequest, int i3) {
        Constructor constructor = (Constructor) f76704c.get(i3);
        if (constructor == null) {
            throw new IllegalStateException("Module missing for content type " + i3);
        }
        try {
            return (Downloader) constructor.newInstance(new MediaItem.Builder().m67664j(downloadRequest.f76766c).m67661g(downloadRequest.f76768f).m67656b(downloadRequest.f76770h).m67655a(), this.f76705a, this.f76706b);
        } catch (Exception e3) {
            throw new IllegalStateException("Failed to instantiate downloader for content type " + i3, e3);
        }
    }

    /* JADX INFO: renamed from: c */
    private static SparseArray m70464c() {
        SparseArray sparseArray = new SparseArray();
        try {
            sparseArray.put(0, m70465d(DashDownloader.class));
        } catch (ClassNotFoundException unused) {
        }
        try {
            sparseArray.put(2, m70465d(HlsDownloader.class));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            sparseArray.put(1, m70465d(SsDownloader.class));
        } catch (ClassNotFoundException unused3) {
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: d */
    private static Constructor m70465d(Class cls) {
        try {
            return cls.asSubclass(Downloader.class).getConstructor(MediaItem.class, CacheDataSource.Factory.class, Executor.class);
        } catch (NoSuchMethodException e3) {
            throw new IllegalStateException("Downloader constructor missing", e3);
        }
    }

    @Override // com.google.android.exoplayer2.offline.DownloaderFactory
    /* JADX INFO: renamed from: a */
    public Downloader mo70466a(DownloadRequest downloadRequest) {
        int iM74047o0 = Util.m74047o0(downloadRequest.f76766c, downloadRequest.f76767d);
        if (iM74047o0 == 0 || iM74047o0 == 1 || iM74047o0 == 2) {
            return m70463b(downloadRequest, iM74047o0);
        }
        if (iM74047o0 == 4) {
            return new ProgressiveDownloader(new MediaItem.Builder().m67664j(downloadRequest.f76766c).m67656b(downloadRequest.f76770h).m67655a(), this.f76705a, this.f76706b);
        }
        throw new IllegalArgumentException("Unsupported type: " + iM74047o0);
    }
}
