package p000a;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: a.f3 */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryImpl", m151441f = "SPayRepositoryImpl.kt", m151442l = {167}, m151443m = "getSessionStatus")
public final class C0059f3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public C0049e3 f394l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f395m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0049e3 f396n;

    /* JADX INFO: renamed from: o */
    public int f397o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0059f3(C0049e3 c0049e3, Continuation continuation) {
        super(continuation);
        this.f396n = c0049e3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f395m = obj;
        this.f397o |= Integer.MIN_VALUE;
        return this.f396n.mo42a(null, this);
    }
}
