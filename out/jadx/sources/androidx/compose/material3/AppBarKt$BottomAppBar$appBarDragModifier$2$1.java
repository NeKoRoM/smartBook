package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "velocity", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.AppBarKt$BottomAppBar$appBarDragModifier$2$1", m151441f = "AppBar.kt", m151442l = {877}, m151443m = "invokeSuspend")
final class AppBarKt$BottomAppBar$appBarDragModifier$2$1 extends SuspendLambda implements Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f15970l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ float f15971m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BottomAppBarScrollBehavior f15972n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppBarKt$BottomAppBar$appBarDragModifier$2$1(BottomAppBarScrollBehavior bottomAppBarScrollBehavior, Continuation continuation) {
        super(3, continuation);
        this.f15972n = bottomAppBarScrollBehavior;
    }

    /* JADX INFO: renamed from: g */
    public final Object m10811g(CoroutineScope coroutineScope, float f3, Continuation continuation) {
        AppBarKt$BottomAppBar$appBarDragModifier$2$1 appBarKt$BottomAppBar$appBarDragModifier$2$1 = new AppBarKt$BottomAppBar$appBarDragModifier$2$1(this.f15972n, continuation);
        appBarKt$BottomAppBar$appBarDragModifier$2$1.f15971m = f3;
        return appBarKt$BottomAppBar$appBarDragModifier$2$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m10811g((CoroutineScope) obj, ((Number) obj2).floatValue(), (Continuation) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f15970l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            float f3 = this.f15971m;
            BottomAppBarState state = this.f15972n.getState();
            DecayAnimationSpec flingAnimationSpec = this.f15972n.getFlingAnimationSpec();
            AnimationSpec snapAnimationSpec = this.f15972n.getSnapAnimationSpec();
            this.f15970l = 1;
            if (AppBarKt.m10775D(state, f3, flingAnimationSpec, snapAnimationSpec, this) == objF) {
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
