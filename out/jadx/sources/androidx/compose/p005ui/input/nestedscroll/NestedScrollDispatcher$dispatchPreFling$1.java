package androidx.compose.p005ui.input.nestedscroll;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", m151441f = "NestedScrollModifier.kt", m151442l = {InterfaceC13347c3.c.b.f99505d}, m151443m = "dispatchPreFling-QWom1Mo")
final class NestedScrollDispatcher$dispatchPreFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f27744l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ NestedScrollDispatcher f27745m;

    /* JADX INFO: renamed from: n */
    int f27746n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NestedScrollDispatcher$dispatchPreFling$1(NestedScrollDispatcher nestedScrollDispatcher, Continuation continuation) {
        super(continuation);
        this.f27745m = nestedScrollDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27744l = obj;
        this.f27746n |= Integer.MIN_VALUE;
        return this.f27745m.m19223c(0L, this);
    }
}
