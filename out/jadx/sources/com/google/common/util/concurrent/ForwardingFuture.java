package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ForwardingObject;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
@CanIgnoreReturnValue
public abstract class ForwardingFuture<V> extends ForwardingObject implements Future<V> {

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class SimpleForwardingFuture<V> extends ForwardingFuture<V> {

        /* JADX INFO: renamed from: b */
        private final Future f88478b;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Future mo79608I() {
            return this.f88478b;
        }
    }

    protected ForwardingFuture() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: B */
    public abstract Future mo79608I();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z2) {
        return mo79608I().cancel(z2);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return mo79608I().get();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j3, TimeUnit timeUnit) {
        return mo79608I().get(j3, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return mo79608I().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return mo79608I().isDone();
    }
}
