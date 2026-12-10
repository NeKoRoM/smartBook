package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M0 */
/* JADX INFO: loaded from: classes4.dex */
public class C20144M0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<d> f145642a = new ArrayList();

    /* JADX INFO: renamed from: b */
    @Nullable
    private C20262Qi f145643b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M0$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        private boolean f145644a = false;

        /* JADX INFO: renamed from: b */
        private long f145645b;

        /* JADX INFO: renamed from: c */
        private long f145646c;

        /* JADX INFO: renamed from: d */
        private long f145647d;

        /* JADX INFO: renamed from: e */
        @NonNull
        private final c f145648e;

        public b(@Nullable C20262Qi c20262Qi, @NonNull c cVar, @NonNull String str) {
            this.f145648e = cVar;
            this.f145646c = c20262Qi == null ? 0L : c20262Qi.m131064p();
            this.f145645b = c20262Qi != null ? c20262Qi.m131027B() : 0L;
            this.f145647d = Long.MAX_VALUE;
        }

        /* JADX INFO: renamed from: a */
        void m130747a() {
            this.f145644a = true;
        }

        /* JADX INFO: renamed from: a */
        void m130748a(long j3, @NonNull TimeUnit timeUnit) {
            this.f145647d = timeUnit.toMillis(j3);
        }

        /* JADX INFO: renamed from: a */
        void m130749a(@NonNull C20262Qi c20262Qi) {
            this.f145645b = c20262Qi.m131027B();
            this.f145646c = c20262Qi.m131064p();
        }

        /* JADX INFO: renamed from: b */
        boolean m130750b() {
            if (this.f145644a) {
                return true;
            }
            c cVar = this.f145648e;
            long j3 = this.f145646c;
            long j4 = this.f145645b;
            long j5 = this.f145647d;
            cVar.getClass();
            return j4 - j3 >= j5;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M0$c */
    /* JADX INFO: loaded from: classes13.dex */
    public static class c {
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M0$d */
    /* JADX INFO: loaded from: classes2.dex */
    public static class d {

        /* JADX INFO: renamed from: a */
        @NonNull
        private b f145649a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C21089w.b f145650b;

        /* JADX INFO: renamed from: c */
        @NonNull
        private final InterfaceExecutorC21005sn f145651c;

        private d(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C21089w.b bVar, @NonNull b bVar2) {
            this.f145650b = bVar;
            this.f145649a = bVar2;
            this.f145651c = interfaceExecutorC21005sn;
        }

        /* JADX INFO: renamed from: a */
        public void m130751a(long j3) {
            this.f145649a.m130748a(j3, TimeUnit.SECONDS);
        }

        /* JADX INFO: renamed from: a */
        public void m130752a(@NonNull C20262Qi c20262Qi) {
            this.f145649a.m130749a(c20262Qi);
        }

        /* JADX INFO: renamed from: a */
        public boolean m130753a(int i3) {
            if (!this.f145649a.m130750b()) {
                return false;
            }
            this.f145650b.m133302a(TimeUnit.SECONDS.toMillis(i3), this.f145651c);
            this.f145649a.m130747a();
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized d m130745a(@NonNull Runnable runnable, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull String str) {
        d dVar;
        C21089w.b bVar = new C21089w.b(runnable, C20219P0.m130902i().m130903a());
        b bVar2 = new b(this.f145643b, new c(), str);
        synchronized (this) {
            dVar = new d(interfaceExecutorC21005sn, bVar, bVar2);
            this.f145642a.add(dVar);
        }
        return dVar;
        return dVar;
    }

    /* JADX INFO: renamed from: a */
    public void m130746a(@NonNull C20262Qi c20262Qi) {
        ArrayList arrayList;
        synchronized (this) {
            this.f145643b = c20262Qi;
            arrayList = new ArrayList(this.f145642a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d) it.next()).m130752a(c20262Qi);
        }
    }
}
