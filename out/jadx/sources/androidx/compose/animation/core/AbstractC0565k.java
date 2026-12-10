package androidx.compose.animation.core;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.compose.animation.core.k */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0565k {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m3758a(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
