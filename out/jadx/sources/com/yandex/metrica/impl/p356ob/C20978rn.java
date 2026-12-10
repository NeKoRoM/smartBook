package com.yandex.metrica.impl.p356ob;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rn */
/* JADX INFO: loaded from: classes3.dex */
public class C20978rn implements InterfaceExecutorC21005sn {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Looper f148582a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final Handler f148583b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final HandlerThreadC21059un f148584c;

    @VisibleForTesting
    C20978rn(@NonNull HandlerThreadC21059un handlerThreadC21059un) {
        this(handlerThreadC21059un, handlerThreadC21059un.getLooper(), new Handler(handlerThreadC21059un.getLooper()));
    }

    @VisibleForTesting
    public C20978rn(@NonNull HandlerThreadC21059un handlerThreadC21059un, @NonNull Looper looper, @NonNull Handler handler) {
        this.f148584c = handlerThreadC21059un;
        this.f148582a = looper;
        this.f148583b = handler;
    }

    public C20978rn(@NonNull String str) {
        this(m132894a(str));
    }

    /* JADX INFO: renamed from: a */
    private static HandlerThreadC21059un m132894a(@NonNull String str) {
        HandlerThreadC21059un handlerThreadC21059unM133351b = new ThreadFactoryC21113wn(str).m133351b();
        handlerThreadC21059unM133351b.start();
        return handlerThreadC21059unM133351b;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public Handler m132895a() {
        return this.f148583b;
    }

    /* JADX INFO: renamed from: a */
    public <T> Future<T> m132896a(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        this.f148583b.post(futureTask);
        return futureTask;
    }

    /* JADX INFO: renamed from: a */
    public void m132897a(@NonNull Runnable runnable) {
        this.f148583b.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: a */
    public void m132898a(@NonNull Runnable runnable, long j3) {
        this.f148583b.postDelayed(runnable, TimeUnit.MILLISECONDS.toMillis(j3));
    }

    /* JADX INFO: renamed from: a */
    public void m132899a(@NonNull Runnable runnable, long j3, @NonNull TimeUnit timeUnit) {
        this.f148583b.postDelayed(runnable, timeUnit.toMillis(j3));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public Looper m132900b() {
        return this.f148582a;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21032tn
    /* JADX INFO: renamed from: c */
    public boolean mo132901c() {
        return this.f148584c.mo132901c();
    }

    /* JADX INFO: renamed from: d */
    public void m132902d() {
        this.f148583b.removeCallbacksAndMessages(null);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f148583b.post(runnable);
    }
}
