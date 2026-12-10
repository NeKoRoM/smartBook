package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.C5495Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.C5471Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.C5472tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.C5468Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.C5469tN;
import com.bytedance.sdk.component.qsH.qsH;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class AlY {

    /* JADX INFO: renamed from: n */
    private static volatile AlY f62028n;

    /* JADX INFO: renamed from: a */
    private volatile int f62029a = 163840;

    /* JADX INFO: renamed from: b */
    private final SparseArray f62030b;

    /* JADX INFO: renamed from: c */
    private final C5460Sg f62031c;

    /* JADX INFO: renamed from: d */
    private final ExecutorService f62032d;

    /* JADX INFO: renamed from: e */
    private volatile C5469tN f62033e;

    /* JADX INFO: renamed from: f */
    private volatile C5472tN f62034f;

    /* JADX INFO: renamed from: g */
    private volatile C5471Sg f62035g;

    /* JADX INFO: renamed from: h */
    private final HashSet f62036h;

    /* JADX INFO: renamed from: i */
    private final C5467Sg.Sg f62037i;

    /* JADX INFO: renamed from: j */
    private volatile C5475tN f62038j;

    /* JADX INFO: renamed from: k */
    private volatile C5475tN f62039k;

    /* JADX INFO: renamed from: l */
    private volatile String f62040l;

    /* JADX INFO: renamed from: m */
    private volatile boolean f62041m;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.AlY$Sg */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C5460Sg<T> extends LinkedBlockingDeque<T> {

        /* JADX INFO: renamed from: b */
        private ThreadPoolExecutor f62050b;

        private C5460Sg() {
        }

        /* JADX INFO: renamed from: a */
        public void m55414a(ThreadPoolExecutor threadPoolExecutor) {
            synchronized (this) {
                try {
                    if (this.f62050b != null) {
                        throw new IllegalStateException("You can only call setExecutor() once!");
                    }
                    if (threadPoolExecutor == null) {
                        throw new NullPointerException("executor argument can't be null!");
                    }
                    this.f62050b = threadPoolExecutor;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public boolean offer(Object obj) {
            synchronized (this) {
                try {
                    int poolSize = this.f62050b.getPoolSize();
                    int activeCount = this.f62050b.getActiveCount();
                    int maximumPoolSize = this.f62050b.getMaximumPoolSize();
                    if (activeCount < poolSize || poolSize >= maximumPoolSize) {
                        return offerFirst(obj);
                    }
                    if (C5481wN.f62206d) {
                        Log.i("TAG_PROXY_TT", "create new preloader thread");
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class YFl {

        /* JADX INFO: renamed from: a */
        final boolean f62051a;

        /* JADX INFO: renamed from: b */
        final boolean f62052b;

        /* JADX INFO: renamed from: c */
        final int f62053c;

        /* JADX INFO: renamed from: d */
        final String f62054d;

        /* JADX INFO: renamed from: e */
        final Map f62055e;

        /* JADX INFO: renamed from: f */
        final String[] f62056f;

        YFl(boolean z2, boolean z3, int i3, String str, Map map, String[] strArr) {
            this.f62051a = z2;
            this.f62052b = z3;
            this.f62053c = i3;
            this.f62054d = str;
            this.f62055e = map;
            this.f62056f = strArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || YFl.class != obj.getClass()) {
                return false;
            }
            YFl yFl = (YFl) obj;
            if (this.f62051a == yFl.f62051a && this.f62052b == yFl.f62052b && this.f62053c == yFl.f62053c) {
                return this.f62054d.equals(yFl.f62054d);
            }
            return false;
        }

        public int hashCode() {
            return ((((((this.f62051a ? 1 : 0) * 31) + (this.f62052b ? 1 : 0)) * 31) + this.f62053c) * 31) + this.f62054d.hashCode();
        }
    }

    private AlY() {
        SparseArray sparseArray = new SparseArray(2);
        this.f62030b = sparseArray;
        this.f62036h = new HashSet();
        this.f62037i = new C5467Sg.Sg() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.AlY.1
            @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.C5467Sg.Sg
            /* JADX INFO: renamed from: a */
            public void mo55413a(C5467Sg c5467Sg) {
                int iM55474i = c5467Sg.m55474i();
                synchronized (AlY.this.f62030b) {
                    try {
                        Map map = (Map) AlY.this.f62030b.get(iM55474i);
                        if (map != null) {
                            map.remove(c5467Sg.f62125j);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (C5481wN.f62206d) {
                    Log.d("TAG_PROXY_Preloader", "afterExecute, key: " + c5467Sg.f62125j);
                }
            }
        };
        C5460Sg c5460Sg = new C5460Sg();
        this.f62031c = c5460Sg;
        ExecutorService executorServiceM55400f = m55400f(c5460Sg);
        this.f62032d = executorServiceM55400f;
        c5460Sg.m55414a((ThreadPoolExecutor) executorServiceM55400f);
        sparseArray.put(0, new HashMap());
        sparseArray.put(1, new HashMap());
    }

    /* JADX INFO: renamed from: f */
    private static ExecutorService m55400f(final C5460Sg c5460Sg) {
        int i3;
        int iM55630f = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55630f();
        if (iM55630f <= 0) {
            i3 = 1;
        } else {
            i3 = iM55630f > 4 ? 4 : iM55630f;
        }
        return new ThreadPoolExecutor(0, i3, 60L, TimeUnit.SECONDS, c5460Sg, new ThreadFactory() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.AlY.4
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable) { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.AlY.4.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            Process.setThreadPriority(10);
                        } catch (Throwable unused) {
                        }
                        super.run();
                    }
                };
                thread.setName("csj_video_preload_" + thread.getId());
                thread.setDaemon(true);
                if (C5481wN.f62206d) {
                    Log.i("TAG_PROXY_Preloader", "new preload thead: " + thread.getName());
                }
                return thread;
            }
        }, new RejectedExecutionHandler() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.AlY.5
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                try {
                    c5460Sg.offerFirst(runnable);
                    if (C5481wN.f62206d) {
                        Log.i("TAG_PROXY_TT", "task rejected in preloader, put first!!!");
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public static AlY m55401o() {
        if (f62028n == null) {
            synchronized (AlY.class) {
                try {
                    if (f62028n == null) {
                        f62028n = new AlY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f62028n;
    }

    /* JADX INFO: renamed from: a */
    public void m55402a() {
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55641q(new qsH("cancelAll") { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.AlY.3
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<C5467Sg> arrayList = new ArrayList();
                synchronized (AlY.this.f62030b) {
                    try {
                        int size = AlY.this.f62030b.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            Map map = (Map) AlY.this.f62030b.get(AlY.this.f62030b.keyAt(i3));
                            if (map != null) {
                                arrayList.addAll(map.values());
                                map.clear();
                            }
                        }
                        AlY.this.f62031c.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                for (C5467Sg c5467Sg : arrayList) {
                    c5467Sg.mo55425f();
                    if (C5481wN.f62206d) {
                        Log.w("TAG_PROXY_Preloader", "PreloadTask: " + c5467Sg + ", canceled!!!");
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: c */
    C5475tN m55403c() {
        return this.f62039k;
    }

    /* JADX INFO: renamed from: e */
    C5475tN m55404e() {
        return this.f62038j;
    }

    /* JADX INFO: renamed from: g */
    public void m55405g(int i3) {
        if (i3 > 0) {
            this.f62029a = i3;
        }
        if (C5481wN.f62206d) {
            Log.i("TAG_PROXY_Preloader", "MaxPreloadSize: ".concat(String.valueOf(i3)));
        }
    }

    /* JADX INFO: renamed from: h */
    void m55406h(C5469tN c5469tN) {
        this.f62033e = c5469tN;
    }

    /* JADX INFO: renamed from: i */
    void m55407i(C5472tN c5472tN) {
        this.f62034f = c5472tN;
    }

    /* JADX INFO: renamed from: j */
    public void m55408j(String str) {
        m55412n(false, false, str);
    }

    /* JADX INFO: renamed from: k */
    void m55409k(boolean z2, String str) throws Throwable {
        C5467Sg c5467Sg;
        this.f62040l = str;
        this.f62041m = z2;
        if (C5481wN.f62206d) {
            Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, ".concat(String.valueOf(str)));
        }
        HashSet<C5467Sg> hashSet = null;
        HashSet<YFl> hashSet2 = null;
        if (str == null) {
            synchronized (this.f62036h) {
                try {
                    if (!this.f62036h.isEmpty()) {
                        hashSet2 = new HashSet(this.f62036h);
                        this.f62036h.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (hashSet2 != null) {
                for (YFl yFl : hashSet2) {
                    m55410l(yFl.f62051a, yFl.f62052b, yFl.f62053c, yFl.f62054d, yFl.f62055e, yFl.f62056f);
                    if (C5481wN.f62206d) {
                        Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, resume preload: " + yFl.f62054d);
                    }
                }
                return;
            }
            return;
        }
        int i3 = C5481wN.f62212j;
        if (i3 != 3 && i3 != 2) {
            if (i3 == 1) {
                synchronized (this.f62030b) {
                    try {
                        Map map = (Map) this.f62030b.get(C5468Sg.m55457a(z2));
                        c5467Sg = map != null ? (C5467Sg) map.remove(str) : null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (c5467Sg != null) {
                    c5467Sg.mo55425f();
                    return;
                }
                return;
            }
            return;
        }
        synchronized (this.f62030b) {
            try {
                int size = this.f62030b.size();
                for (int i4 = 0; i4 < size; i4++) {
                    SparseArray sparseArray = this.f62030b;
                    Map map2 = (Map) sparseArray.get(sparseArray.keyAt(i4));
                    if (map2 != null) {
                        Collection collectionValues = map2.values();
                        if (collectionValues != null && !collectionValues.isEmpty()) {
                            if (hashSet == null) {
                                hashSet = new HashSet();
                            }
                            hashSet.addAll(collectionValues);
                        }
                        map2.clear();
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (hashSet == null || hashSet.isEmpty()) {
            return;
        }
        for (C5467Sg c5467Sg2 : hashSet) {
            c5467Sg2.mo55425f();
            if (C5481wN.f62206d) {
                Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, cancel preload: " + c5467Sg2.f62124i);
            }
        }
        if (i3 == 3) {
            synchronized (this.f62036h) {
                try {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        YFl yFl2 = (YFl) ((C5467Sg) it.next()).f62090u;
                        if (yFl2 != null) {
                            this.f62036h.add(yFl2);
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m55410l(boolean z2, boolean z3, int i3, String str, Map map, String... strArr) throws Throwable {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z4 = C5481wN.f62206d;
        if (z4) {
            Log.d("TAG_PROXY_Preloader", "preload start ！！！！");
        }
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl yFl = z2 ? this.f62035g : this.f62034f;
        C5469tN c5469tN = this.f62033e;
        if (yFl == null || c5469tN == null) {
            if (z4) {
                Log.e("TAG_PROXY_Preloader", "cache or videoProxyDB null in Preloader!!!");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            return;
        }
        int i4 = i3 <= 0 ? this.f62029a : i3;
        String strM55679a = z3 ? str : C5495Sg.m55679a(str);
        File fileMo55476a = yFl.mo55476a(strM55679a);
        if (fileMo55476a != null && fileMo55476a.length() >= i4) {
            if (z4) {
                Log.i("TAG_PROXY_Preloader", "no need preload, file size: " + fileMo55476a.length() + ", need preload size: " + i4);
                return;
            }
            return;
        }
        if (C5478vc.m55514k().m55529q(C5468Sg.m55457a(z2), strM55679a)) {
            if (z4) {
                Log.w("TAG_PROXY_Preloader", "has running proxy task, skip preload for key: ".concat(String.valueOf(str)));
                return;
            }
            return;
        }
        SparseArray sparseArray2 = this.f62030b;
        synchronized (sparseArray2) {
            try {
                Map map2 = (Map) this.f62030b.get(z2 ? 1 : 0);
                if (!map2.containsKey(strM55679a)) {
                    int i5 = i4;
                    sparseArray = sparseArray2;
                    try {
                        YFl yFl2 = new YFl(z2, z3, i4, str, map, strArr);
                        String str2 = this.f62040l;
                        if (str2 != null) {
                            int i6 = C5481wN.f62212j;
                            if (i6 == 3) {
                                synchronized (this.f62036h) {
                                    this.f62036h.add(yFl2);
                                }
                                if (z4) {
                                    Log.w("TAG_PROXY_Preloader", "cancel preload: " + str + ", add to pending queue");
                                }
                                return;
                            }
                            if (i6 == 2) {
                                if (z4) {
                                    Log.w("TAG_PROXY_Preloader", "cancel preload: ".concat(String.valueOf(str)));
                                }
                                return;
                            } else if (i6 == 1 && this.f62041m == z2 && str2.equals(strM55679a)) {
                                if (z4) {
                                    Log.w("TAG_PROXY_Preloader", "cancel preload: " + str + ", it is playing");
                                }
                                return;
                            }
                        }
                        List listM55638n = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55638n(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55639o(map));
                        if (listM55638n != null) {
                            arrayList = new ArrayList(listM55638n.size());
                            int size = listM55638n.size();
                            for (int i7 = 0; i7 < size; i7++) {
                                NjR.C5465Sg c5465Sg = (NjR.C5465Sg) listM55638n.get(i7);
                                if (c5465Sg != null) {
                                    arrayList.add(new NjR.C5465Sg(c5465Sg.f62075a, c5465Sg.f62076b));
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        C5467Sg c5467SgM55456k = new C5467Sg.YFl().m55451f(yFl).m55450e(c5469tN).m55454i(str).m55446a(strM55679a).m55452g(new YoT(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55640p(strArr))).m55455j(arrayList).m55447b(i5).m55449d(this.f62037i).m55453h(yFl2).m55456k();
                        map2.put(strM55679a, c5467SgM55456k);
                        this.f62032d.execute(c5467SgM55456k);
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                sparseArray = sparseArray2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m55411m(boolean z2, boolean z3, int i3, String str, String... strArr) throws Throwable {
        m55410l(z2, z3, i3, str, null, strArr);
    }

    /* JADX INFO: renamed from: n */
    public void m55412n(final boolean z2, final boolean z3, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55641q(new qsH("cancel b b S") { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.AlY.2
            @Override // java.lang.Runnable
            public void run() {
                C5467Sg c5467Sg;
                synchronized (AlY.this.f62030b) {
                    try {
                        Map map = (Map) AlY.this.f62030b.get(C5468Sg.m55457a(z2));
                        if (map != null) {
                            c5467Sg = (C5467Sg) map.remove(z3 ? str : C5495Sg.m55679a(str));
                        } else {
                            c5467Sg = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (c5467Sg != null) {
                    c5467Sg.mo55425f();
                }
            }
        });
    }
}
