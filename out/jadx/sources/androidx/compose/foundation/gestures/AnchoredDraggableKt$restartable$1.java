package androidx.compose.foundation.gestures;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", m151441f = "AnchoredDraggable.kt", m151442l = {IronSourceConstants.RV_CALLBACK_AVAILABILITY_TRUE}, m151443m = "restartable")
final class AnchoredDraggableKt$restartable$1<I> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f6232l;

    /* JADX INFO: renamed from: m */
    int f6233m;

    AnchoredDraggableKt$restartable$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6232l = obj;
        this.f6233m |= Integer.MIN_VALUE;
        return AnchoredDraggableKt.m4428n(null, null, this);
    }
}
