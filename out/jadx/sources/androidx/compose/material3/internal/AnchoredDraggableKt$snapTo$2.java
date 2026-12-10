package androidx.compose.material3.internal;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/material3/internal/AnchoredDragScope;", "anchors", "Landroidx/compose/material3/internal/DraggableAnchors;", "latestTarget"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.AnchoredDraggableKt$snapTo$2", m151441f = "AnchoredDraggable.kt", m151442l = {}, m151443m = "invokeSuspend")
final class AnchoredDraggableKt$snapTo$2 extends SuspendLambda implements Function4<AnchoredDragScope, DraggableAnchors<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f22195l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f22196m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f22197n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f22198o;

    AnchoredDraggableKt$snapTo$2(Continuation continuation) {
        super(4, continuation);
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object mo2346z(AnchoredDragScope anchoredDragScope, DraggableAnchors draggableAnchors, Object obj, Continuation continuation) {
        AnchoredDraggableKt$snapTo$2 anchoredDraggableKt$snapTo$2 = new AnchoredDraggableKt$snapTo$2(continuation);
        anchoredDraggableKt$snapTo$2.f22196m = anchoredDragScope;
        anchoredDraggableKt$snapTo$2.f22197n = draggableAnchors;
        anchoredDraggableKt$snapTo$2.f22198o = obj;
        return anchoredDraggableKt$snapTo$2.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f22195l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        AnchoredDragScope anchoredDragScope = (AnchoredDragScope) this.f22196m;
        float fMo13774e = ((DraggableAnchors) this.f22197n).mo13774e(this.f22198o);
        if (!Float.isNaN(fMo13774e)) {
            AbstractC1346b.m13906a(anchoredDragScope, fMo13774e, 0.0f, 2, null);
        }
        return Unit.f175455a;
    }
}
