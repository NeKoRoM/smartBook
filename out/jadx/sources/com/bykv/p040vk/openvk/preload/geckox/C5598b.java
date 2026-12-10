package com.bykv.p040vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.preload.geckox.net.INetWork;
import com.bykv.p040vk.openvk.preload.geckox.p066a.p067a.C5590a;
import com.bykv.p040vk.openvk.preload.geckox.p083i.InterfaceC5648a;
import com.bykv.p040vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5657a;
import java.io.File;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.b */
/* JADX INFO: loaded from: classes4.dex */
public class C5598b {

    /* JADX INFO: renamed from: q */
    private static IThreadPoolCallback f62714q;

    /* JADX INFO: renamed from: r */
    private static ThreadPoolExecutor f62715r;

    /* JADX INFO: renamed from: a */
    public final Context f62716a;

    /* JADX INFO: renamed from: b */
    final InterfaceC5648a f62717b;

    /* JADX INFO: renamed from: c */
    public final IStatisticMonitor f62718c;

    /* JADX INFO: renamed from: d */
    public final INetWork f62719d;

    /* JADX INFO: renamed from: e */
    public final List<String> f62720e;

    /* JADX INFO: renamed from: f */
    public final List<String> f62721f;

    /* JADX INFO: renamed from: g */
    final C5590a f62722g;

    /* JADX INFO: renamed from: h */
    public final Long f62723h;

    /* JADX INFO: renamed from: i */
    public final String f62724i;

    /* JADX INFO: renamed from: j */
    public final String f62725j;

    /* JADX INFO: renamed from: k */
    public final String f62726k;

    /* JADX INFO: renamed from: l */
    public final String f62727l;

    /* JADX INFO: renamed from: m */
    public final String f62728m;

    /* JADX INFO: renamed from: n */
    public final File f62729n;

    /* JADX INFO: renamed from: o */
    public final boolean f62730o;

    /* JADX INFO: renamed from: p */
    public JSONObject f62731p;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.b$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        INetWork f62732a;

        /* JADX INFO: renamed from: b */
        List<String> f62733b;

        /* JADX INFO: renamed from: c */
        List<String> f62734c;

        /* JADX INFO: renamed from: d */
        Context f62735d;

        /* JADX INFO: renamed from: e */
        InterfaceC5648a f62736e;

        /* JADX INFO: renamed from: f */
        IStatisticMonitor f62737f;

        /* JADX INFO: renamed from: g */
        boolean f62738g = true;

        /* JADX INFO: renamed from: h */
        C5590a f62739h;

        /* JADX INFO: renamed from: i */
        Long f62740i;

        /* JADX INFO: renamed from: j */
        String f62741j;

        /* JADX INFO: renamed from: k */
        String f62742k;

        /* JADX INFO: renamed from: l */
        String f62743l;

        /* JADX INFO: renamed from: m */
        File f62744m;

        /* JADX INFO: renamed from: n */
        String f62745n;

        /* JADX INFO: renamed from: o */
        String f62746o;

        public a(Context context) {
            this.f62735d = context.getApplicationContext();
        }
    }

    private C5598b(a aVar) {
        Context context = aVar.f62735d;
        this.f62716a = context;
        if (context == null) {
            throw new IllegalArgumentException("context == null");
        }
        List<String> list = aVar.f62733b;
        this.f62720e = list;
        this.f62721f = aVar.f62734c;
        this.f62717b = aVar.f62736e;
        this.f62722g = aVar.f62739h;
        Long l2 = aVar.f62740i;
        this.f62723h = l2;
        if (TextUtils.isEmpty(aVar.f62741j)) {
            this.f62724i = C5657a.m56115a(context);
        } else {
            this.f62724i = aVar.f62741j;
        }
        String str = aVar.f62742k;
        this.f62725j = str;
        this.f62727l = aVar.f62745n;
        this.f62728m = aVar.f62746o;
        File file = aVar.f62744m;
        if (file == null) {
            this.f62729n = new File(context.getFilesDir(), "gecko_offline_res_x");
        } else {
            this.f62729n = file;
        }
        String str2 = aVar.f62743l;
        this.f62726k = str2;
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("host == null");
        }
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        if (l2 == null) {
            throw new IllegalArgumentException("appId == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("deviceId key empty");
        }
        this.f62719d = aVar.f62732a;
        this.f62718c = aVar.f62737f;
        this.f62730o = aVar.f62738g;
    }

    /* synthetic */ C5598b(a aVar, byte b3) {
        this(aVar);
    }

    /* JADX INFO: renamed from: a */
    public static Executor m56019a() {
        return m56022c();
    }

    /* JADX INFO: renamed from: a */
    public static void m56020a(IThreadPoolCallback iThreadPoolCallback) {
        f62714q = iThreadPoolCallback;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m56021b() {
        return m56022c();
    }

    /* JADX INFO: renamed from: c */
    public static ExecutorService m56022c() {
        IThreadPoolCallback iThreadPoolCallback = f62714q;
        ExecutorService threadPool = iThreadPoolCallback != null ? iThreadPoolCallback.getThreadPool() : null;
        if (threadPool != null) {
            return threadPool;
        }
        if (f62715r == null) {
            synchronized (C5598b.class) {
                try {
                    if (f62715r == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        f62715r = threadPoolExecutor;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f62715r;
    }
}
