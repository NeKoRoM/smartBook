package androidx.compose.material;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1$onPostFling$1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1", m151441f = "BackdropScaffold.kt", m151442l = {IronSourceError.ERROR_NT_INSTANCE_LOAD_EMPTY_SERVER_DATA}, m151443m = "onPostFling-RZ2iAVY")
final class C1024x9c2945e2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f12336l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f12337m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1 f12338n;

    /* JADX INFO: renamed from: o */
    int f12339o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1024x9c2945e2(BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1 backdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1, Continuation continuation) {
        super(continuation);
        this.f12338n = backdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12337m = obj;
        this.f12339o |= Integer.MIN_VALUE;
        return this.f12338n.mo4742Q(0L, 0L, this);
    }
}
