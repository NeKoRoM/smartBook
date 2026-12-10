package p000a;

import android.os.Parcelable;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: a.l5 */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel", m151441f = "RedirectActivityViewModel.kt", m151442l = {423, 418}, m151443m = "getPaymentTokenWithOrderId")
public final class C0121l5 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public Parcelable f654l;

    /* JADX INFO: renamed from: m */
    public C0070g4 f655m;

    /* JADX INFO: renamed from: n */
    public C0070g4 f656n;

    /* JADX INFO: renamed from: o */
    public String f657o;

    /* JADX INFO: renamed from: p */
    public String f658p;

    /* JADX INFO: renamed from: q */
    public C0005a3 f659q;

    /* JADX INFO: renamed from: r */
    public boolean f660r;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f661s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C0038d3 f662t;

    /* JADX INFO: renamed from: u */
    public int f663u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0121l5(C0038d3 c0038d3, Continuation continuation) {
        super(continuation);
        this.f662t = c0038d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f661s = obj;
        this.f663u |= Integer.MIN_VALUE;
        return C0038d3.m34i(this.f662t, null, false, this);
    }
}
