package com.yandex.mobile.ads.impl;

import android.util.SparseArray;
import com.monetization.ads.exo.offline.C17656e;
import com.monetization.ads.exo.offline.DownloadRequest;
import com.monetization.ads.exo.offline.InterfaceC17655d;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zw */
/* JADX INFO: loaded from: classes13.dex */
public final class C22910zw implements y00 {

    /* JADX INFO: renamed from: c */
    private static final SparseArray<Constructor<? extends InterfaceC17655d>> f162040c;

    /* JADX INFO: renamed from: a */
    private final C22376rk.a f162041a;

    /* JADX INFO: renamed from: b */
    private final Executor f162042b;

    static {
        SparseArray<Constructor<? extends InterfaceC17655d>> sparseArray = new SparseArray<>();
        try {
            sparseArray.put(0, m143631a(Class.forName("com.monetization.ads.exo.source.dash.offline.DashDownloader")));
        } catch (ClassNotFoundException unused) {
        }
        try {
            sparseArray.put(2, m143631a(Class.forName("com.monetization.ads.exo.source.hls.offline.HlsDownloader")));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            sparseArray.put(1, m143631a(Class.forName("com.monetization.ads.exo.source.smoothstreaming.offline.SsDownloader")));
        } catch (ClassNotFoundException unused3) {
        }
        f162040c = sparseArray;
    }

    public C22910zw(C22376rk.a aVar, ExecutorService executorService) {
        this.f162041a = (C22376rk.a) C21988le.m138527a(aVar);
        this.f162042b = (Executor) C21988le.m138527a(executorService);
    }

    /* JADX INFO: renamed from: a */
    private static Constructor<? extends InterfaceC17655d> m143631a(Class<?> cls) {
        try {
            return cls.asSubclass(InterfaceC17655d.class).getConstructor(rr0.class, C22376rk.a.class, Executor.class);
        } catch (NoSuchMethodException e3) {
            throw new IllegalStateException("Downloader constructor missing", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC17655d m143632a(DownloadRequest downloadRequest) {
        int iM141280a = u12.m141280a(downloadRequest.f127614c, downloadRequest.f127615d);
        if (iM141280a != 0 && iM141280a != 1 && iM141280a != 2) {
            if (iM141280a == 4) {
                return new C17656e(new rr0.C22395a().m140447a(downloadRequest.f127614c).m140448a(downloadRequest.f127618g).m140450a(), this.f162041a, this.f162042b);
            }
            throw new IllegalArgumentException(C22550uc.m141386a("Unsupported type: ", iM141280a));
        }
        Constructor<? extends InterfaceC17655d> constructor = f162040c.get(iM141280a);
        if (constructor == null) {
            throw new IllegalStateException(C22550uc.m141386a("Module missing for content type ", iM141280a));
        }
        try {
            return constructor.newInstance(new rr0.C22395a().m140447a(downloadRequest.f127614c).m140449a(downloadRequest.f127616e).m140448a(downloadRequest.f127618g).m140450a(), this.f162041a, this.f162042b);
        } catch (Exception unused) {
            throw new IllegalStateException(C22550uc.m141386a("Failed to instantiate downloader for content type ", iM141280a));
        }
    }
}
