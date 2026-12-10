package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SnackbarHostState", m151441f = "SnackbarHost.kt", m151442l = {387, 390}, m151443m = "showSnackbar")
final class SnackbarHostState$showSnackbar$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f14398l;

    /* JADX INFO: renamed from: m */
    Object f14399m;

    /* JADX INFO: renamed from: n */
    Object f14400n;

    /* JADX INFO: renamed from: o */
    Object f14401o;

    /* JADX INFO: renamed from: p */
    Object f14402p;

    /* JADX INFO: renamed from: q */
    Object f14403q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f14404r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ SnackbarHostState f14405s;

    /* JADX INFO: renamed from: t */
    int f14406t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnackbarHostState$showSnackbar$1(SnackbarHostState snackbarHostState, Continuation continuation) {
        super(continuation);
        this.f14405s = snackbarHostState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14404r = obj;
        this.f14406t |= Integer.MIN_VALUE;
        return this.f14405s.m10129d(null, null, null, this);
    }
}
