package com.yandex.metrica.impl.p356ob;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wn */
/* JADX INFO: loaded from: classes5.dex */
public class ThreadFactoryC21113wn implements ThreadFactory {

    /* JADX INFO: renamed from: b */
    private static final AtomicInteger f149167b = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    private final String f149168a;

    public ThreadFactoryC21113wn(String str) {
        this.f149168a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C21086vn m133347a(String str, Runnable runnable) {
        return new C21086vn(runnable, new ThreadFactoryC21113wn(str).m133348a());
    }

    /* JADX INFO: renamed from: a */
    private String m133348a() {
        return this.f149168a + "-" + f149167b.incrementAndGet();
    }

    /* JADX INFO: renamed from: a */
    public static String m133349a(String str) {
        return str + "-" + f149167b.incrementAndGet();
    }

    /* JADX INFO: renamed from: c */
    public static int m133350c() {
        return f149167b.incrementAndGet();
    }

    /* JADX INFO: renamed from: b */
    public HandlerThreadC21059un m133351b() {
        return new HandlerThreadC21059un(m133348a());
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new C21086vn(runnable, m133348a());
    }
}
