package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.logger.IronSourceError;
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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/material/AnchoredDragScope;", "anchors", "Landroidx/compose/material/DraggableAnchors;", "latestTarget"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.AnchoredDraggableKt$animateTo$2", m151441f = "AnchoredDraggable.kt", m151442l = {IronSourceError.ERROR_NT_LOAD_NO_FILL}, m151443m = "invokeSuspend")
final class AnchoredDraggableKt$animateTo$2 extends SuspendLambda implements Function4<AnchoredDragScope, DraggableAnchors<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f11960l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f11961m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f11962n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f11963o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AnchoredDraggableState f11964p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ float f11965q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableKt$animateTo$2(AnchoredDraggableState anchoredDraggableState, float f3, Continuation continuation) {
        super(4, continuation);
        this.f11964p = anchoredDraggableState;
        this.f11965q = f3;
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object mo2346z(AnchoredDragScope anchoredDragScope, DraggableAnchors draggableAnchors, Object obj, Continuation continuation) {
        AnchoredDraggableKt$animateTo$2 anchoredDraggableKt$animateTo$2 = new AnchoredDraggableKt$animateTo$2(this.f11964p, this.f11965q, continuation);
        anchoredDraggableKt$animateTo$2.f11961m = anchoredDragScope;
        anchoredDraggableKt$animateTo$2.f11962n = draggableAnchors;
        anchoredDraggableKt$animateTo$2.f11963o = obj;
        return anchoredDraggableKt$animateTo$2.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f11960l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final AnchoredDragScope anchoredDragScope = (AnchoredDragScope) this.f11961m;
            float fMo9543e = ((DraggableAnchors) this.f11962n).mo9543e(this.f11963o);
            if (!Float.isNaN(fMo9543e)) {
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                float fM9093w = Float.isNaN(this.f11964p.m9093w()) ? 0.0f : this.f11964p.m9093w();
                floatRef.f175966b = fM9093w;
                float f3 = this.f11965q;
                AnimationSpec animationSpec = this.f11964p.getAnimationSpec();
                Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: androidx.compose.material.AnchoredDraggableKt$animateTo$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9059b(float f4, float f5) {
                        anchoredDragScope.mo9046a(f4, f5);
                        floatRef.f175966b = f4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m9059b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                        return Unit.f175455a;
                    }
                };
                this.f11961m = null;
                this.f11962n = null;
                this.f11960l = 1;
                if (SuspendAnimationKt.m3547b(fM9093w, fMo9543e, f3, animationSpec, function2, this) == objF) {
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
