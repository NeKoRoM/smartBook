package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import androidx.concurrent.futures.AbstractResolvableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
class DelegatingScheduledFuture<V> extends AbstractResolvableFuture<V> implements ScheduledFuture<V> {

    /* JADX INFO: renamed from: j */
    private final ScheduledFuture f89007j;

    /* JADX INFO: loaded from: classes14.dex */
    interface Completer<T> {
        /* JADX INFO: renamed from: a */
        void mo82600a(Throwable th);

        void set(Object obj);
    }

    /* JADX INFO: loaded from: classes8.dex */
    interface Resolver<T> {
        /* JADX INFO: renamed from: a */
        ScheduledFuture mo82601a(Completer completer);
    }

    DelegatingScheduledFuture(Resolver resolver) {
        this.f89007j = resolver.mo82601a(new Completer<V>() { // from class: com.google.firebase.concurrent.DelegatingScheduledFuture.1
            @Override // com.google.firebase.concurrent.DelegatingScheduledFuture.Completer
            /* JADX INFO: renamed from: a */
            public void mo82600a(Throwable th) {
                DelegatingScheduledFuture.this.mo23926r(th);
            }

            @Override // com.google.firebase.concurrent.DelegatingScheduledFuture.Completer
            public void set(Object obj) {
                DelegatingScheduledFuture.this.mo23925q(obj);
            }
        });
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    /* JADX INFO: renamed from: b */
    protected void mo23922b() {
        this.f89007j.cancel(m23927t());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.f89007j.getDelay(timeUnit);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        return this.f89007j.compareTo(delayed);
    }
}
