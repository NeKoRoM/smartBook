package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.j2objc.annotations.ReflectionSupport;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
@ReflectionSupport
abstract class AggregateFutureState<OutputT> extends AbstractFuture.TrustedFuture<OutputT> {

    /* JADX INFO: renamed from: l */
    private static final AtomicHelper f88340l;

    /* JADX INFO: renamed from: m */
    private static final Logger f88341m = Logger.getLogger(AggregateFutureState.class.getName());

    /* JADX INFO: renamed from: j */
    private volatile Set f88342j;

    /* JADX INFO: renamed from: k */
    private volatile int f88343k;

    /* JADX INFO: loaded from: classes4.dex */
    private static abstract class AtomicHelper {
        private AtomicHelper() {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class SafeAtomicHelper extends AtomicHelper {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater f88344a;

        /* JADX INFO: renamed from: b */
        final AtomicIntegerFieldUpdater f88345b;

        SafeAtomicHelper(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            super();
            this.f88344a = atomicReferenceFieldUpdater;
            this.f88345b = atomicIntegerFieldUpdater;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class SynchronizedAtomicHelper extends AtomicHelper {
        private SynchronizedAtomicHelper() {
            super();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        AtomicHelper synchronizedAtomicHelper;
        Throwable th = null;
        Object[] objArr = 0;
        try {
            synchronizedAtomicHelper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(AggregateFutureState.class, Set.class, "j"), AtomicIntegerFieldUpdater.newUpdater(AggregateFutureState.class, CampaignEx.JSON_KEY_AD_K));
        } catch (Throwable th2) {
            synchronizedAtomicHelper = new SynchronizedAtomicHelper();
            th = th2;
        }
        f88340l = synchronizedAtomicHelper;
        if (th != null) {
            f88341m.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
