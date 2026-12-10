package app.cash.sqldelight;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lapp/cash/sqldelight/SuspendingTransactionWrapper;", "R", "Lapp/cash/sqldelight/SuspendingTransactionWithoutReturn;", "Lapp/cash/sqldelight/SuspendingTransactionWithReturn;", "Lapp/cash/sqldelight/Transacter$Transaction;", "transaction", "<init>", "(Lapp/cash/sqldelight/Transacter$Transaction;)V", "a", "Lapp/cash/sqldelight/Transacter$Transaction;", "getTransaction", "()Lapp/cash/sqldelight/Transacter$Transaction;", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class SuspendingTransactionWrapper<R> implements SuspendingTransactionWithoutReturn, SuspendingTransactionWithReturn<R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Transacter.Transaction transaction;

    public SuspendingTransactionWrapper(Transacter.Transaction transaction) {
        Intrinsics.m151744j(transaction, "transaction");
        this.transaction = transaction;
    }
}
