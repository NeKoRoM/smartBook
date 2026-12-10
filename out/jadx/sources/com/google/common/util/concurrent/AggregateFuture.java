package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.UnmodifiableIterator;
import java.util.concurrent.Future;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes10.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class AggregateFuture<InputT, OutputT> extends AggregateFutureState<OutputT> {

    /* JADX INFO: renamed from: o */
    private static final Logger f88335o = Logger.getLogger(AggregateFuture.class.getName());

    /* JADX INFO: renamed from: n */
    private ImmutableCollection f88336n;

    /* JADX INFO: loaded from: classes9.dex */
    enum ReleaseResourcesReason {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    /* JADX INFO: renamed from: F */
    void mo82010F(ReleaseResourcesReason releaseResourcesReason) {
        Preconditions.m79303q(releaseResourcesReason);
        this.f88336n = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: m */
    protected final void mo81902m() {
        super.mo81902m();
        ImmutableCollection immutableCollection = this.f88336n;
        mo82010F(ReleaseResourcesReason.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (immutableCollection != null)) {
            boolean zM81941E = m81941E();
            UnmodifiableIterator it = immutableCollection.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zM81941E);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: y */
    protected final String mo81903y() {
        ImmutableCollection immutableCollection = this.f88336n;
        if (immutableCollection == null) {
            return super.mo81903y();
        }
        String strValueOf = String.valueOf(immutableCollection);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 8);
        sb.append("futures=");
        sb.append(strValueOf);
        return sb.toString();
    }
}
