package com.yandex.metrica.impl.p356ob;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E3 */
/* JADX INFO: loaded from: classes11.dex */
public class C19947E3 {

    /* JADX INFO: renamed from: a */
    private final c f145031a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC20340Tm<Thread, StackTraceElement[], C20827m7> f145032b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC20041Hm f145033c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E3$a */
    class a implements c {
        a() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E3$b */
    /* JADX INFO: loaded from: classes12.dex */
    class b implements Comparator<Thread> {
        b(C19947E3 c19947e3) {
        }

        @Override // java.util.Comparator
        public int compare(Thread thread, Thread thread2) {
            Thread thread3 = thread;
            Thread thread4 = thread2;
            if (thread3 != thread4) {
                String name = thread3.getName();
                String name2 = thread4.getName();
                int i3 = C20196O2.f145794a;
                if (name != null) {
                    if (name2 == null) {
                        return 1;
                    }
                    return name.compareTo(name2);
                }
                if (name2 != null) {
                    return -1;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E3$c */
    interface c {
    }

    public C19947E3() {
        this(new a(), new C19922D3(), C20442Y.m131616g().m131625j());
    }

    @VisibleForTesting
    C19947E3(@NonNull c cVar, @NonNull InterfaceC20340Tm<Thread, StackTraceElement[], C20827m7> interfaceC20340Tm, @NonNull InterfaceC20041Hm interfaceC20041Hm) {
        this.f145031a = cVar;
        this.f145032b = interfaceC20340Tm;
        this.f145033c = interfaceC20041Hm;
    }

    /* JADX INFO: renamed from: a */
    private List<C20827m7> m130203a(@NonNull Thread thread, @Nullable Thread thread2) {
        Map<Thread, StackTraceElement[]> allStackTraces;
        ArrayList arrayList = new ArrayList();
        TreeMap treeMap = new TreeMap(new b(this));
        try {
            ((a) this.f145031a).getClass();
            allStackTraces = Thread.getAllStackTraces();
        } catch (SecurityException unused) {
            allStackTraces = null;
        }
        if (allStackTraces != null) {
            treeMap.putAll(allStackTraces);
        }
        if (thread2 != null) {
            treeMap.remove(thread2);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            Thread thread3 = (Thread) entry.getKey();
            if (thread3 != thread && thread3 != thread2) {
                arrayList.add(this.f145032b.mo130154a(thread3, (StackTraceElement[]) entry.getValue()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public C20611e7 m130204a() {
        StackTraceElement[] stackTrace;
        ((a) this.f145031a).getClass();
        Thread thread = Looper.getMainLooper().getThread();
        try {
            stackTrace = thread.getStackTrace();
        } catch (SecurityException unused) {
            stackTrace = null;
        }
        return new C20611e7(this.f145032b.mo130154a(thread, stackTrace), m130203a(thread, null), ((C19941Dm) this.f145033c).m130190b());
    }

    /* JADX INFO: renamed from: a */
    public List<C20827m7> m130205a(@Nullable Thread thread) {
        StackTraceElement[] stackTrace;
        ((a) this.f145031a).getClass();
        Thread thread2 = Looper.getMainLooper().getThread();
        List<C20827m7> listM130203a = m130203a(thread2, thread);
        if (thread != thread2) {
            try {
                stackTrace = thread2.getStackTrace();
            } catch (SecurityException unused) {
                stackTrace = null;
            }
            ((ArrayList) listM130203a).add(0, this.f145032b.mo130154a(thread2, stackTrace));
        }
        return listM130203a;
    }
}
