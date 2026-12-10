package tables;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.KnownWordsQueries", m151441f = "KnownWordsQueries.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "delete")
final class KnownWordsQueries$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194847l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194848m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ KnownWordsQueries f194849n;

    /* JADX INFO: renamed from: o */
    int f194850o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsQueries$delete$1(KnownWordsQueries knownWordsQueries, Continuation continuation) {
        super(continuation);
        this.f194849n = knownWordsQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194848m = obj;
        this.f194850o |= Integer.MIN_VALUE;
        return this.f194849n.m167669J(null, null, this);
    }
}
