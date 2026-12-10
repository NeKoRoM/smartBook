package com.apm.insight.p033k;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.C3940h;
import com.apm.insight.Npth;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.C3927b;
import com.apm.insight.entity.C3928c;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.runtime.C3999a;
import com.apm.insight.runtime.C4025o;
import com.apm.insight.runtime.C4026p;
import com.apm.insight.runtime.C4031u;
import com.apm.insight.runtime.p035a.C4005f;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;

/* JADX INFO: renamed from: com.apm.insight.k.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C3959g {

    /* JADX INFO: renamed from: a */
    private static final ConcurrentHashMap<Object, ConcurrentLinkedQueue<C3928c>> f52210a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private static final HashMap<Object, HashMap<String, ConcurrentLinkedQueue<C3928c>>> f52211b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private static volatile C3959g f52212c;

    /* JADX INFO: renamed from: e */
    private volatile boolean f52214e = false;

    /* JADX INFO: renamed from: f */
    private Runnable f52215f = new Runnable() { // from class: com.apm.insight.k.g.1
        @Override // java.lang.Runnable
        public void run() {
            if (Npth.isStopUpload()) {
                return;
            }
            if (!C3959g.f52211b.isEmpty() && C4025o.m45397e()) {
                C3959g.m44865f();
            }
            C3959g.this.m44868c();
            C3959g.this.f52213d.m45467a(C3959g.this.f52215f, 30000L);
        }
    };

    /* JADX INFO: renamed from: d */
    private final C4031u f52213d = C4026p.m45415b();

    private C3959g() {
    }

    /* JADX INFO: renamed from: a */
    public static C3959g m44856a() {
        if (f52212c == null) {
            synchronized (C3959g.class) {
                try {
                    if (f52212c == null) {
                        f52212c = new C3959g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f52212c;
    }

    /* JADX INFO: renamed from: a */
    public static void m44858a(@NonNull C3928c c3928c) {
        m44859a(C3940h.m44700a(), c3928c);
    }

    /* JADX INFO: renamed from: a */
    public static void m44859a(@Nullable final Object obj, @NonNull final C3928c c3928c) {
        String string;
        Handler handlerM45464a = C4026p.m45415b().m45464a();
        if (handlerM45464a == null || handlerM45464a.getLooper() != Looper.myLooper()) {
            C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.k.g.2
                @Override // java.lang.Runnable
                public void run() {
                    C3959g.m44859a(obj, c3928c);
                }
            });
            return;
        }
        if (obj == null) {
            obj = C3940h.m44700a();
        }
        if (!C4025o.m45397e()) {
            C3981p.m45043a("EventUploadQueue", "enqueue before init.");
            m44862c(obj, c3928c);
            return;
        }
        if (!C3999a.m45209a(obj)) {
            C3953a.m44786b();
        }
        m44865f();
        try {
            string = c3928c.m44613h().getString("log_type");
        } catch (JSONException e3) {
            e3.printStackTrace();
            string = null;
        }
        if (TextUtils.isEmpty(string) || !C3999a.m45210a(obj, string)) {
            C3981p.m45043a("EventUploadQueue", "logType " + string + " not sampled");
            return;
        }
        C3981p.m45043a("EventUploadQueue", "logType " + string + " enqueued");
        m44861b(obj, c3928c);
    }

    /* JADX INFO: renamed from: b */
    private static void m44861b(Object obj, C3928c c3928c) {
        ConcurrentHashMap<Object, ConcurrentLinkedQueue<C3928c>> concurrentHashMap;
        ConcurrentLinkedQueue<C3928c> concurrentLinkedQueue;
        synchronized (obj) {
            try {
                concurrentHashMap = f52210a;
                concurrentLinkedQueue = concurrentHashMap.get(obj);
                if (concurrentLinkedQueue == null) {
                    concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                    concurrentHashMap.put(obj, concurrentLinkedQueue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        concurrentLinkedQueue.add(c3928c);
        int size = concurrentHashMap.size();
        boolean z2 = size >= 30;
        C3981p.m45047b("[enqueue] size=" + size);
        if (z2) {
            m44866g();
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m44862c(Object obj, C3928c c3928c) {
        ConcurrentLinkedQueue<C3928c> concurrentLinkedQueue;
        try {
            String string = c3928c.m44613h().getString("log_type");
            HashMap<Object, HashMap<String, ConcurrentLinkedQueue<C3928c>>> map = f52211b;
            synchronized (map) {
                try {
                    HashMap<String, ConcurrentLinkedQueue<C3928c>> map2 = map.get(string);
                    if (map2 == null) {
                        map2 = new HashMap<>();
                        map.put(obj, map2);
                    }
                    concurrentLinkedQueue = map2.get(string);
                    if (concurrentLinkedQueue == null) {
                        concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                        map2.put(string, concurrentLinkedQueue);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            concurrentLinkedQueue.add(c3928c);
            if (concurrentLinkedQueue.size() > 100) {
                concurrentLinkedQueue.poll();
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static void m44865f() {
        HashMap map;
        HashMap<Object, HashMap<String, ConcurrentLinkedQueue<C3928c>>> map2 = f52211b;
        synchronized (map2) {
            map = new HashMap(map2);
            map2.clear();
        }
        if (!C3999a.m45212b()) {
            C3981p.m45043a("EventUploadQueue", "ApmConfig not inited, clear cache.");
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            for (Map.Entry entry2 : ((HashMap) entry.getValue()).entrySet()) {
                String str = (String) entry2.getKey();
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) entry2.getValue();
                if (concurrentLinkedQueue == null || (C3999a.m45212b() && !C3999a.m45210a(entry.getKey(), str))) {
                    C3981p.m45043a("EventUploadQueue", "logType " + str + " not sampled");
                } else {
                    while (!concurrentLinkedQueue.isEmpty()) {
                        try {
                            C3928c c3928c = (C3928c) concurrentLinkedQueue.poll();
                            if (c3928c == null) {
                                break;
                            } else {
                                m44861b(entry.getKey(), c3928c);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m44866g() {
        if (!C4025o.m45397e() || Npth.isStopUpload()) {
            return;
        }
        try {
            C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.k.g.3
                @Override // java.lang.Runnable
                public void run() {
                    C3959g.m44856a().m44868c();
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m44867b() {
        if (f52210a.isEmpty()) {
            this.f52213d.m45467a(this.f52215f, 30000L);
        } else {
            this.f52213d.m45466a(this.f52215f);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m44868c() {
        synchronized (this.f52213d) {
            try {
                if (this.f52214e) {
                    return;
                }
                this.f52214e = true;
                LinkedList linkedList = new LinkedList();
                for (Map.Entry<Object, ConcurrentLinkedQueue<C3928c>> entry : f52210a.entrySet()) {
                    ConcurrentLinkedQueue<C3928c> value = entry.getValue();
                    Object key = entry.getKey();
                    while (!value.isEmpty()) {
                        for (int i3 = 0; i3 < 30; i3++) {
                            try {
                                if (value.isEmpty()) {
                                    break;
                                }
                                linkedList.add(value.poll());
                            } catch (Throwable th) {
                                C3981p.m45048b(th);
                            }
                        }
                        if (linkedList.isEmpty()) {
                            break;
                        }
                        C3926a c3926aM45301a = C4005f.m45298a().m45301a(linkedList, C3927b.m44617a(key));
                        if (c3926aM45301a != null) {
                            C3981p.m45041a((Object) "upload events");
                            C3956d.m44824a().m44825a(c3926aM45301a.m44613h());
                        }
                        linkedList.clear();
                    }
                }
                this.f52214e = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
