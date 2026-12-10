package androidx.privacysandbox.ads.adservices.topics;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon", m151441f = "TopicsManagerImplCommon.kt", m151442l = {22}, m151443m = "getTopics$suspendImpl")
final class TopicsManagerImplCommon$getTopics$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f46338l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f46339m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TopicsManagerImplCommon f46340n;

    /* JADX INFO: renamed from: o */
    int f46341o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TopicsManagerImplCommon$getTopics$1(TopicsManagerImplCommon topicsManagerImplCommon, Continuation continuation) {
        super(continuation);
        this.f46340n = topicsManagerImplCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46339m = obj;
        this.f46341o |= Integer.MIN_VALUE;
        return TopicsManagerImplCommon.m39413e(this.f46340n, null, this);
    }
}
