package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.NotificationQueries", m151441f = "NotificationQueries.kt", m151442l = {67}, m151443m = "insert")
final class NotificationQueries$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194900l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194901m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ NotificationQueries f194902n;

    /* JADX INFO: renamed from: o */
    int f194903o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationQueries$insert$1(NotificationQueries notificationQueries, Continuation continuation) {
        super(continuation);
        this.f194902n = notificationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194901m = obj;
        this.f194903o |= Integer.MIN_VALUE;
        return this.f194902n.m167730F(null, null, null, null, null, this);
    }
}
