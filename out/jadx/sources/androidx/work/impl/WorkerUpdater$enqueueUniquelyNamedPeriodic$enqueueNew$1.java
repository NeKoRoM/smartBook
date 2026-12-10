package androidx.work.impl;

import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkRequest;
import androidx.work.impl.utils.EnqueueRunnable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
final class WorkerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ WorkRequest f48890g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ WorkManagerImpl f48891h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ String f48892i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ OperationImpl f48893j;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168302invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168302invoke() {
        new EnqueueRunnable(new WorkContinuationImpl(this.f48891h, this.f48892i, ExistingWorkPolicy.KEEP, CollectionsKt.m151033e(this.f48890g)), this.f48893j).run();
    }
}
