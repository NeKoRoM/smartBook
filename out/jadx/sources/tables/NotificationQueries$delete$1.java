package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.NotificationQueries", m151441f = "NotificationQueries.kt", m151442l = {76}, m151443m = "delete")
final class NotificationQueries$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194896l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194897m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ NotificationQueries f194898n;

    /* JADX INFO: renamed from: o */
    int f194899o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationQueries$delete$1(NotificationQueries notificationQueries, Continuation continuation) {
        super(continuation);
        this.f194898n = notificationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194897m = obj;
        this.f194899o |= Integer.MIN_VALUE;
        return this.f194898n.m167729C(0L, this);
    }
}
