package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.SnackbarHostState", m151441f = "SnackbarHost.kt", m151442l = {446, 449}, m151443m = "showSnackbar")
final class SnackbarHostState$showSnackbar$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f20581l;

    /* JADX INFO: renamed from: m */
    Object f20582m;

    /* JADX INFO: renamed from: n */
    Object f20583n;

    /* JADX INFO: renamed from: o */
    Object f20584o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f20585p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ SnackbarHostState f20586q;

    /* JADX INFO: renamed from: r */
    int f20587r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnackbarHostState$showSnackbar$2(SnackbarHostState snackbarHostState, Continuation continuation) {
        super(continuation);
        this.f20586q = snackbarHostState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f20585p = obj;
        this.f20587r |= Integer.MIN_VALUE;
        return this.f20586q.m12907d(null, this);
    }
}
