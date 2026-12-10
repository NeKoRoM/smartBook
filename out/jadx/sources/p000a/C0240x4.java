package p000a;

import java.util.Iterator;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: a.x4 */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetAgreementLinksTitlesUseCase", m151441f = "GetAgreementLinksTitlesUseCase.kt", m151442l = {25}, m151443m = "invoke")
public final class C0240x4 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public C0081h5 f1275l;

    /* JADX INFO: renamed from: m */
    public Map f1276m;

    /* JADX INFO: renamed from: n */
    public Iterator f1277n;

    /* JADX INFO: renamed from: o */
    public String f1278o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f1279p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C0081h5 f1280q;

    /* JADX INFO: renamed from: r */
    public int f1281r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0240x4(C0081h5 c0081h5, Continuation continuation) {
        super(continuation);
        this.f1280q = c0081h5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f1279p = obj;
        this.f1281r |= Integer.MIN_VALUE;
        return this.f1280q.m60d(null, this);
    }
}
