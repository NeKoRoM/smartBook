package androidx.compose.foundation.layout;

import android.view.WindowInsetsAnimationController;
import androidx.compose.animation.core.SuspendAnimationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2", m151441f = "WindowInsetsConnection.android.kt", m151442l = {364}, m151443m = "invokeSuspend")
final class WindowInsetsNestedScrollConnection$fling$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f7850l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f7851m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WindowInsetsNestedScrollConnection f7852n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f7853o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ float f7854p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ SplineBasedFloatDecayAnimationSpec f7855q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ int f7856r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ int f7857s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Ref.FloatRef f7858t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ WindowInsetsAnimationController f7859u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ boolean f7860v;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1", m151441f = "WindowInsetsConnection.android.kt", m151442l = {348}, m151443m = "invokeSuspend")
    static final class C06851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f7861l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ int f7862m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ float f7863n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ SplineBasedFloatDecayAnimationSpec f7864o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ int f7865p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ int f7866q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ WindowInsetsNestedScrollConnection f7867r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ Ref.FloatRef f7868s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ WindowInsetsAnimationController f7869t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ boolean f7870u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06851(int i3, float f3, SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec, int i4, int i5, WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, Ref.FloatRef floatRef, WindowInsetsAnimationController windowInsetsAnimationController, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.f7862m = i3;
            this.f7863n = f3;
            this.f7864o = splineBasedFloatDecayAnimationSpec;
            this.f7865p = i4;
            this.f7866q = i5;
            this.f7867r = windowInsetsNestedScrollConnection;
            this.f7868s = floatRef;
            this.f7869t = windowInsetsAnimationController;
            this.f7870u = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C06851(this.f7862m, this.f7863n, this.f7864o, this.f7865p, this.f7866q, this.f7867r, this.f7868s, this.f7869t, this.f7870u, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C06851) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f7861l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                float f3 = this.f7862m;
                float f4 = this.f7863n;
                SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec = this.f7864o;
                final int i4 = this.f7865p;
                final int i5 = this.f7866q;
                final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection = this.f7867r;
                final Ref.FloatRef floatRef = this.f7868s;
                final WindowInsetsAnimationController windowInsetsAnimationController = this.f7869t;
                final boolean z2 = this.f7870u;
                Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.fling.2.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5574b(float f5, float f6) {
                        float f7 = i4;
                        if (f5 <= i5 && f7 <= f5) {
                            windowInsetsNestedScrollConnection.m5567h(f5);
                            return;
                        }
                        floatRef.f175966b = f6;
                        windowInsetsAnimationController.finish(z2);
                        windowInsetsNestedScrollConnection.animationController = null;
                        Job job = windowInsetsNestedScrollConnection.animationJob;
                        if (job != null) {
                            job.mo148631c(new WindowInsetsAnimationCancelledException());
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5574b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                        return Unit.f175455a;
                    }
                };
                this.f7861l = 1;
                if (SuspendAnimationKt.m3552g(f3, f4, splineBasedFloatDecayAnimationSpec, function2, this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowInsetsNestedScrollConnection$fling$2(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, int i3, float f3, SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec, int i4, int i5, Ref.FloatRef floatRef, WindowInsetsAnimationController windowInsetsAnimationController, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f7852n = windowInsetsNestedScrollConnection;
        this.f7853o = i3;
        this.f7854p = f3;
        this.f7855q = splineBasedFloatDecayAnimationSpec;
        this.f7856r = i4;
        this.f7857s = i5;
        this.f7858t = floatRef;
        this.f7859u = windowInsetsAnimationController;
        this.f7860v = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WindowInsetsNestedScrollConnection$fling$2 windowInsetsNestedScrollConnection$fling$2 = new WindowInsetsNestedScrollConnection$fling$2(this.f7852n, this.f7853o, this.f7854p, this.f7855q, this.f7856r, this.f7857s, this.f7858t, this.f7859u, this.f7860v, continuation);
        windowInsetsNestedScrollConnection$fling$2.f7851m = obj;
        return windowInsetsNestedScrollConnection$fling$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WindowInsetsNestedScrollConnection$fling$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f7850l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f7851m;
            WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection = this.f7852n;
            windowInsetsNestedScrollConnection.animationJob = BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C06851(this.f7853o, this.f7854p, this.f7855q, this.f7856r, this.f7857s, windowInsetsNestedScrollConnection, this.f7858t, this.f7859u, this.f7860v, null), 3, null);
            Job job = this.f7852n.animationJob;
            if (job != null) {
                this.f7850l = 1;
                if (job.mo148636r0(this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f7852n.animationJob = null;
        return Unit.f175455a;
    }
}
