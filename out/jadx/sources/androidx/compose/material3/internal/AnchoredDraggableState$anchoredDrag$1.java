package androidx.compose.material3.internal;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.AnchoredDraggableState", m151441f = "AnchoredDraggable.kt", m151442l = {IronSourceError.ERROR_NO_INTERNET_CONNECTION}, m151443m = "anchoredDrag")
final class AnchoredDraggableState$anchoredDrag$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f22222l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f22223m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AnchoredDraggableState f22224n;

    /* JADX INFO: renamed from: o */
    int f22225o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$anchoredDrag$1(AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
        super(continuation);
        this.f22224n = anchoredDraggableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f22223m = obj;
        this.f22225o |= Integer.MIN_VALUE;
        return this.f22224n.m13682i(null, null, this);
    }
}
