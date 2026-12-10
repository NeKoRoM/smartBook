package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1$onPreFling$1 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1", m151441f = "BackdropScaffold.kt", m151442l = {709}, m151443m = "onPreFling-QWom1Mo")
final class C1025x677cf7ed extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f12340l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f12341m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1 f12342n;

    /* JADX INFO: renamed from: o */
    int f12343o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1025x677cf7ed(BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1 backdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1, Continuation continuation) {
        super(continuation);
        this.f12342n = backdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12341m = obj;
        this.f12343o |= Integer.MIN_VALUE;
        return this.f12342n.mo4741D0(0L, this);
    }
}
