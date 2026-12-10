package p000a;

import android.os.Parcelable;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: a.v5 */
/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel", m151441f = "RedirectActivityViewModel.kt", m151442l = {446, 441}, m151443m = "getPaymentTokenWithPurchase")
public final class C0221v5 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public Parcelable f1200l;

    /* JADX INFO: renamed from: m */
    public C0170q4 f1201m;

    /* JADX INFO: renamed from: n */
    public C0170q4 f1202n;

    /* JADX INFO: renamed from: o */
    public String f1203o;

    /* JADX INFO: renamed from: p */
    public String f1204p;

    /* JADX INFO: renamed from: q */
    public C0160p4 f1205q;

    /* JADX INFO: renamed from: r */
    public boolean f1206r;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f1207s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C0038d3 f1208t;

    /* JADX INFO: renamed from: u */
    public int f1209u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0221v5(C0038d3 c0038d3, Continuation continuation) {
        super(continuation);
        this.f1208t = c0038d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f1207s = obj;
        this.f1209u |= Integer.MIN_VALUE;
        return C0038d3.m36l(this.f1208t, null, false, this);
    }
}
