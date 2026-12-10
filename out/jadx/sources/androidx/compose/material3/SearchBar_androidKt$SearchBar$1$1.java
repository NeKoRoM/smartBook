package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.SearchBar_androidKt$SearchBar$1$1", m151441f = "SearchBar.android.kt", m151442l = {191}, m151443m = "invokeSuspend")
final class SearchBar_androidKt$SearchBar$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f19901l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Animatable f19902m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ boolean f19903n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutableFloatState f19904o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ MutableState f19905p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ MutableState f19906q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SearchBar_androidKt$SearchBar$1$1(Animatable animatable, boolean z2, MutableFloatState mutableFloatState, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.f19902m = animatable;
        this.f19903n = z2;
        this.f19904o = mutableFloatState;
        this.f19905p = mutableState;
        this.f19906q = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SearchBar_androidKt$SearchBar$1$1(this.f19902m, this.f19903n, this.f19904o, this.f19905p, this.f19906q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SearchBar_androidKt$SearchBar$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FiniteAnimationSpec finiteAnimationSpec;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f19901l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (((Number) this.f19902m.m3192m()).floatValue() <= 0.0f || ((Number) this.f19902m.m3192m()).floatValue() >= 1.0f) {
                finiteAnimationSpec = this.f19903n ? SearchBar_androidKt.f19846l : SearchBar_androidKt.f19847m;
            } else {
                finiteAnimationSpec = SearchBar_androidKt.f19848n;
            }
            FiniteAnimationSpec finiteAnimationSpec2 = finiteAnimationSpec;
            float f3 = this.f19903n ? 1.0f : 0.0f;
            if (((Number) this.f19902m.m3192m()).floatValue() != f3) {
                Animatable animatable = this.f19902m;
                Float fM151436d = Boxing.m151436d(f3);
                this.f19901l = 1;
                if (Animatable.m3181f(animatable, fM151436d, finiteAnimationSpec2, null, null, this, 12, null) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        if (!this.f19903n) {
            this.f19904o.mo15325o(Float.NaN);
            this.f19905p.setValue(null);
            this.f19906q.setValue(null);
        }
        return Unit.f175455a;
    }
}
