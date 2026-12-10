package androidx.compose.foundation.layout;

import android.view.WindowInsetsAnimationController;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3", m151441f = "WindowInsetsConnection.android.kt", m151442l = {}, m151443m = "invokeSuspend")
final class WindowInsetsNestedScrollConnection$fling$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f7877l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f7878m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WindowInsetsNestedScrollConnection f7879n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f7880o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f7881p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ float f7882q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ WindowInsetsAnimationController f7883r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ boolean f7884s;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1", m151441f = "WindowInsetsConnection.android.kt", m151442l = {374}, m151443m = "invokeSuspend")
    static final class C06861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f7885l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ int f7886m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ int f7887n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ float f7888o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ WindowInsetsAnimationController f7889p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ boolean f7890q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ WindowInsetsNestedScrollConnection f7891r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06861(int i3, int i4, float f3, WindowInsetsAnimationController windowInsetsAnimationController, boolean z2, WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, Continuation continuation) {
            super(2, continuation);
            this.f7886m = i3;
            this.f7887n = i4;
            this.f7888o = f3;
            this.f7889p = windowInsetsAnimationController;
            this.f7890q = z2;
            this.f7891r = windowInsetsNestedScrollConnection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C06861(this.f7886m, this.f7887n, this.f7888o, this.f7889p, this.f7890q, this.f7891r, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C06861) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f7885l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Animatable animatableM3200b = AnimatableKt.m3200b(this.f7886m, 0.0f, 2, null);
                Float fM151436d = Boxing.m151436d(this.f7887n);
                Float fM151436d2 = Boxing.m151436d(this.f7888o);
                final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection = this.f7891r;
                Function1<Animatable<Float, AnimationVector1D>, Unit> function1 = new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.fling.3.1.1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5575b(Animatable animatable) {
                        windowInsetsNestedScrollConnection.m5567h(((Number) animatable.m3192m()).floatValue());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m5575b((Animatable) obj2);
                        return Unit.f175455a;
                    }
                };
                this.f7885l = 1;
                if (Animatable.m3181f(animatableM3200b, fM151436d, null, fM151436d2, function1, this, 2, null) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f7889p.finish(this.f7890q);
            this.f7891r.animationController = null;
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowInsetsNestedScrollConnection$fling$3(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, int i3, int i4, float f3, WindowInsetsAnimationController windowInsetsAnimationController, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f7879n = windowInsetsNestedScrollConnection;
        this.f7880o = i3;
        this.f7881p = i4;
        this.f7882q = f3;
        this.f7883r = windowInsetsAnimationController;
        this.f7884s = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WindowInsetsNestedScrollConnection$fling$3 windowInsetsNestedScrollConnection$fling$3 = new WindowInsetsNestedScrollConnection$fling$3(this.f7879n, this.f7880o, this.f7881p, this.f7882q, this.f7883r, this.f7884s, continuation);
        windowInsetsNestedScrollConnection$fling$3.f7878m = obj;
        return windowInsetsNestedScrollConnection$fling$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WindowInsetsNestedScrollConnection$fling$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f7877l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f7878m;
        WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection = this.f7879n;
        windowInsetsNestedScrollConnection.animationJob = BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C06861(this.f7880o, this.f7881p, this.f7882q, this.f7883r, this.f7884s, windowInsetsNestedScrollConnection, null), 3, null);
        return Unit.f175455a;
    }
}
