package io.ktor.utils.p391io.pool;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: io.ktor.utils.io.pool.a */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC24756a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m149191a(AtomicReferenceArray atomicReferenceArray, int i3, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i3, obj, obj2)) {
            if (atomicReferenceArray.get(i3) != obj) {
                return false;
            }
        }
        return true;
    }
}
