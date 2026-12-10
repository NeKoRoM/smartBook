package androidx.compose.material3.internal;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1", m151441f = "AnchoredDraggable.kt", m151442l = {IronSourceError.ERROR_NT_INSTANCE_LOAD_EMPTY_SERVER_DATA}, m151443m = "emit")
final class AnchoredDraggableKt$restartable$2$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f22189l;

    /* JADX INFO: renamed from: m */
    Object f22190m;

    /* JADX INFO: renamed from: n */
    Object f22191n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f22192o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AnchoredDraggableKt$restartable$2.C13251 f22193p;

    /* JADX INFO: renamed from: q */
    int f22194q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableKt$restartable$2$1$emit$1(AnchoredDraggableKt$restartable$2.C13251 c13251, Continuation continuation) {
        super(continuation);
        this.f22193p = c13251;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f22192o = obj;
        this.f22194q |= Integer.MIN_VALUE;
        return this.f22193p.emit(null, this);
    }
}
