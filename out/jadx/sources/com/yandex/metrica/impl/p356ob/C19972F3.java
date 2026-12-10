package com.yandex.metrica.impl.p356ob;

import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.F3 */
/* JADX INFO: loaded from: classes6.dex */
public class C19972F3 {

    /* JADX INFO: renamed from: a */
    private final C21086vn f145119a;

    /* JADX INFO: renamed from: b */
    private final BlockingQueue<b> f145120b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: c */
    private ConcurrentHashMap<Class, CopyOnWriteArrayList<C20072J3<? extends C20022H3>>> f145121c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    private WeakHashMap<Object, CopyOnWriteArrayList<d>> f145122d = new WeakHashMap<>();

    /* JADX INFO: renamed from: e */
    private ConcurrentHashMap<Class, C20022H3> f145123e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.F3$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                C19972F3.this.getClass();
                try {
                    ((b) C19972F3.this.f145120b.take()).m130235a();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.F3$b */
    /* JADX INFO: loaded from: classes13.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        private final C20022H3 f145125a;

        /* JADX INFO: renamed from: b */
        private final C20072J3<? extends C20022H3> f145126b;

        private b(C20022H3 c20022h3, C20072J3<? extends C20022H3> c20072j3) {
            this.f145125a = c20022h3;
            this.f145126b = c20072j3;
        }

        /* synthetic */ b(C20022H3 c20022h3, C20072J3 c20072j3, a aVar) {
            this(c20022h3, c20072j3);
        }

        /* JADX INFO: renamed from: a */
        void m130235a() {
            try {
                if (this.f145126b.m130585a(this.f145125a)) {
                    return;
                }
                this.f145126b.m130586b(this.f145125a);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.F3$c */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class c {

        /* JADX INFO: renamed from: a */
        private static final C19972F3 f145127a = new C19972F3();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.F3$d */
    /* JADX INFO: loaded from: classes12.dex */
    private static class d {

        /* JADX INFO: renamed from: a */
        final CopyOnWriteArrayList<C20072J3<? extends C20022H3>> f145128a;

        /* JADX INFO: renamed from: b */
        final C20072J3<? extends C20022H3> f145129b;

        private d(CopyOnWriteArrayList<C20072J3<? extends C20022H3>> copyOnWriteArrayList, C20072J3<? extends C20022H3> c20072j3) {
            this.f145128a = copyOnWriteArrayList;
            this.f145129b = c20072j3;
        }

        /* synthetic */ d(CopyOnWriteArrayList copyOnWriteArrayList, C20072J3 c20072j3, a aVar) {
            this(copyOnWriteArrayList, c20072j3);
        }

        protected void finalize() throws Throwable {
            super.finalize();
            this.f145128a.remove(this.f145129b);
        }
    }

    @VisibleForTesting
    C19972F3() {
        C21086vn c21086vnM133347a = ThreadFactoryC21113wn.m133347a("YMM-BD", new a());
        this.f145119a = c21086vnM133347a;
        c21086vnM133347a.start();
    }

    /* JADX INFO: renamed from: a */
    public static final C19972F3 m130230a() {
        return c.f145127a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130232a(C20022H3 c20022h3) {
        synchronized (this) {
            CopyOnWriteArrayList<C20072J3<? extends C20022H3>> copyOnWriteArrayList = this.f145121c.get(c20022h3.getClass());
            if (copyOnWriteArrayList != null) {
                Iterator<C20072J3<? extends C20022H3>> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    this.f145120b.add(new b(c20022h3, it.next(), null));
                }
            }
        }
        this.f145123e.put(c20022h3.getClass(), c20022h3);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130233a(Object obj) {
        CopyOnWriteArrayList<d> copyOnWriteArrayListRemove = this.f145122d.remove(obj);
        if (copyOnWriteArrayListRemove != null) {
            for (d dVar : copyOnWriteArrayListRemove) {
                dVar.f145128a.remove(dVar.f145129b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130234a(Object obj, Class cls, C20072J3<? extends C20022H3> c20072j3) {
        try {
            CopyOnWriteArrayList<C20072J3<? extends C20022H3>> copyOnWriteArrayList = this.f145121c.get(cls);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                this.f145121c.put(cls, copyOnWriteArrayList);
            }
            copyOnWriteArrayList.add(c20072j3);
            CopyOnWriteArrayList<d> copyOnWriteArrayList2 = this.f145122d.get(obj);
            if (copyOnWriteArrayList2 == null) {
                copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                this.f145122d.put(obj, copyOnWriteArrayList2);
            }
            a aVar = null;
            copyOnWriteArrayList2.add(new d(copyOnWriteArrayList, c20072j3, aVar));
            C20022H3 c20022h3 = this.f145123e.get(cls);
            if (c20022h3 != null) {
                this.f145120b.add(new b(c20022h3, c20072j3, aVar));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
