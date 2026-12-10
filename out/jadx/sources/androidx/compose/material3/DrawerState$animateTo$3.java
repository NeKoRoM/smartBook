package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.material3.internal.AnchoredDragScope;
import androidx.compose.material3.internal.DraggableAnchors;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/material3/internal/AnchoredDragScope;", "anchors", "Landroidx/compose/material3/internal/DraggableAnchors;", "Landroidx/compose/material3/DrawerValue;", "latestTarget"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.DrawerState$animateTo$3", m151441f = "NavigationDrawer.kt", m151442l = {254}, m151443m = "invokeSuspend")
final class DrawerState$animateTo$3 extends SuspendLambda implements Function4<AnchoredDragScope, DraggableAnchors<DrawerValue>, DrawerValue, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f17802l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f17803m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f17804n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f17805o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DrawerState f17806p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ float f17807q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ AnimationSpec f17808r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DrawerState$animateTo$3(DrawerState drawerState, float f3, AnimationSpec animationSpec, Continuation continuation) {
        super(4, continuation);
        this.f17806p = drawerState;
        this.f17807q = f3;
        this.f17808r = animationSpec;
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object mo2346z(AnchoredDragScope anchoredDragScope, DraggableAnchors draggableAnchors, DrawerValue drawerValue, Continuation continuation) {
        DrawerState$animateTo$3 drawerState$animateTo$3 = new DrawerState$animateTo$3(this.f17806p, this.f17807q, this.f17808r, continuation);
        drawerState$animateTo$3.f17803m = anchoredDragScope;
        drawerState$animateTo$3.f17804n = draggableAnchors;
        drawerState$animateTo$3.f17805o = drawerValue;
        return drawerState$animateTo$3.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f17802l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final AnchoredDragScope anchoredDragScope = (AnchoredDragScope) this.f17803m;
            float fMo13774e = ((DraggableAnchors) this.f17804n).mo13774e((DrawerValue) this.f17805o);
            if (!Float.isNaN(fMo13774e)) {
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                float fM11667f = Float.isNaN(this.f17806p.m11667f()) ? 0.0f : this.f17806p.m11667f();
                floatRef.f175966b = fM11667f;
                float f3 = this.f17807q;
                AnimationSpec animationSpec = this.f17808r;
                Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: androidx.compose.material3.DrawerState$animateTo$3.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11681b(float f4, float f5) {
                        anchoredDragScope.mo13644a(f4, f5);
                        floatRef.f175966b = f4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m11681b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                        return Unit.f175455a;
                    }
                };
                this.f17803m = null;
                this.f17804n = null;
                this.f17802l = 1;
                if (SuspendAnimationKt.m3547b(fM11667f, fMo13774e, f3, animationSpec, function2, this) == objF) {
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
