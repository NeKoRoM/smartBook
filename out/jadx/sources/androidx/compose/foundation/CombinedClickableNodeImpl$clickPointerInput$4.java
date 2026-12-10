package androidx.compose.foundation;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.p005ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "offset", "Landroidx/compose/ui/geometry/Offset;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$4", m151441f = "Clickable.kt", m151442l = {787}, m151443m = "invokeSuspend")
final class CombinedClickableNodeImpl$clickPointerInput$4 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5750l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f5751m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ long f5752n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ CombinedClickableNodeImpl f5753o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CombinedClickableNodeImpl$clickPointerInput$4(CombinedClickableNodeImpl combinedClickableNodeImpl, Continuation continuation) {
        super(3, continuation);
        this.f5753o = combinedClickableNodeImpl;
    }

    /* JADX INFO: renamed from: g */
    public final Object m3988g(PressGestureScope pressGestureScope, long j3, Continuation continuation) {
        CombinedClickableNodeImpl$clickPointerInput$4 combinedClickableNodeImpl$clickPointerInput$4 = new CombinedClickableNodeImpl$clickPointerInput$4(this.f5753o, continuation);
        combinedClickableNodeImpl$clickPointerInput$4.f5751m = pressGestureScope;
        combinedClickableNodeImpl$clickPointerInput$4.f5752n = j3;
        return combinedClickableNodeImpl$clickPointerInput$4.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m3988g((PressGestureScope) obj, ((Offset) obj2).getPackedValue(), (Continuation) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5750l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PressGestureScope pressGestureScope = (PressGestureScope) this.f5751m;
            long j3 = this.f5752n;
            if (this.f5753o.getEnabled()) {
                CombinedClickableNodeImpl combinedClickableNodeImpl = this.f5753o;
                this.f5750l = 1;
                if (combinedClickableNodeImpl.m3784L2(pressGestureScope, j3, this) == objF) {
                    return objF;
                }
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
