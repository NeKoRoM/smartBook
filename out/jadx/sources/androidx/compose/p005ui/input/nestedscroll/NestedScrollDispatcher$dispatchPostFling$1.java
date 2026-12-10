package androidx.compose.p005ui.input.nestedscroll;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", m151441f = "NestedScrollModifier.kt", m151442l = {218}, m151443m = "dispatchPostFling-RZ2iAVY")
final class NestedScrollDispatcher$dispatchPostFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f27741l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ NestedScrollDispatcher f27742m;

    /* JADX INFO: renamed from: n */
    int f27743n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NestedScrollDispatcher$dispatchPostFling$1(NestedScrollDispatcher nestedScrollDispatcher, Continuation continuation) {
        super(continuation);
        this.f27742m = nestedScrollDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27741l = obj;
        this.f27743n |= Integer.MIN_VALUE;
        return this.f27742m.m19221a(0L, 0L, this);
    }
}
