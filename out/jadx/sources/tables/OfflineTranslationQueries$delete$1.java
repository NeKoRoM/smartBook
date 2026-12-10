package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.OfflineTranslationQueries", m151441f = "OfflineTranslationQueries.kt", m151442l = {106}, m151443m = "delete")
final class OfflineTranslationQueries$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194916l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194917m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OfflineTranslationQueries f194918n;

    /* JADX INFO: renamed from: o */
    int f194919o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationQueries$delete$1(OfflineTranslationQueries offlineTranslationQueries, Continuation continuation) {
        super(continuation);
        this.f194918n = offlineTranslationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194917m = obj;
        this.f194919o |= Integer.MIN_VALUE;
        return this.f194918n.m167763I(null, this);
    }
}
