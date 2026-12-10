package androidx.compose.foundation.gestures;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "anchors", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "latestTarget"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4", m151441f = "AnchoredDraggable.kt", m151442l = {1022}, m151443m = "invokeSuspend")
final class AnchoredDraggableKt$animateTo$4 extends SuspendLambda implements Function4<AnchoredDragScope, DraggableAnchors<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6212l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6213m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6214n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f6215o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AnchoredDraggableState f6216p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableKt$animateTo$4(AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
        super(4, continuation);
        this.f6216p = anchoredDraggableState;
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object mo2346z(AnchoredDragScope anchoredDragScope, DraggableAnchors draggableAnchors, Object obj, Continuation continuation) {
        AnchoredDraggableKt$animateTo$4 anchoredDraggableKt$animateTo$4 = new AnchoredDraggableKt$animateTo$4(this.f6216p, continuation);
        anchoredDraggableKt$animateTo$4.f6213m = anchoredDragScope;
        anchoredDraggableKt$animateTo$4.f6214n = draggableAnchors;
        anchoredDraggableKt$animateTo$4.f6215o = obj;
        return anchoredDraggableKt$animateTo$4.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6212l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AnchoredDragScope anchoredDragScope = (AnchoredDragScope) this.f6213m;
            DraggableAnchors draggableAnchors = (DraggableAnchors) this.f6214n;
            Object obj2 = this.f6215o;
            AnchoredDraggableState anchoredDraggableState = this.f6216p;
            float fM4482r = anchoredDraggableState.m4482r();
            this.f6213m = null;
            this.f6214n = null;
            this.f6212l = 1;
            if (AnchoredDraggableKt.m4422h(anchoredDraggableState, fM4482r, anchoredDragScope, draggableAnchors, obj2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
