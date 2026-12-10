package com.google.common.eventbus;

import com.google.common.annotations.VisibleForTesting;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
@ElementTypesAreNonnullByDefault
class Subscriber {

    /* JADX INFO: renamed from: a */
    final Object f87506a;

    /* JADX INFO: renamed from: b */
    private final Method f87507b;

    /* JADX INFO: loaded from: classes11.dex */
    @VisibleForTesting
    static final class SynchronizedSubscriber extends Subscriber {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Subscriber)) {
            return false;
        }
        Subscriber subscriber = (Subscriber) obj;
        return this.f87506a == subscriber.f87506a && this.f87507b.equals(subscriber.f87507b);
    }

    public final int hashCode() {
        return ((this.f87507b.hashCode() + 31) * 31) + System.identityHashCode(this.f87506a);
    }
}
