package p000a;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import spay.sdk.SPaySdkApp;

/* JADX INFO: renamed from: a.j4 */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "spay.sdk.SPaySdkApp", m151441f = "SPaySdkApp.kt", m151442l = {127}, m151443m = "requestConfig")
public final class C0100j4 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f563l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ SPaySdkApp f564m;

    /* JADX INFO: renamed from: n */
    public int f565n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0100j4(SPaySdkApp sPaySdkApp, Continuation continuation) {
        super(continuation);
        this.f564m = sPaySdkApp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f563l = obj;
        this.f565n |= Integer.MIN_VALUE;
        return SPaySdkApp.access$requestConfig(this.f564m, null, this);
    }
}
