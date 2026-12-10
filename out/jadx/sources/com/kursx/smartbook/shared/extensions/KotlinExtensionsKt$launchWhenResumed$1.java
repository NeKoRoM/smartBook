package com.kursx.smartbook.shared.extensions;

import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.RepeatOnLifecycleKt;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$launchWhenResumed$1", m151441f = "KotlinExtensions.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD}, m151443m = "invokeSuspend")
final class KotlinExtensionsKt$launchWhenResumed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118188l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f118189m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Lifecycle f118190n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f118191o;

    /* JADX INFO: renamed from: com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$launchWhenResumed$1$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$launchWhenResumed$1$1", m151441f = "KotlinExtensions.kt", m151442l = {75}, m151443m = "invokeSuspend")
    static final class C156351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f118192l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f118193m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Function2 f118194n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ CoroutineScope f118195o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C156351(Function2 function2, CoroutineScope coroutineScope, Continuation continuation) {
            super(2, continuation);
            this.f118194n = function2;
            this.f118195o = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C156351 c156351 = new C156351(this.f118194n, this.f118195o, continuation);
            c156351.f118193m = obj;
            return c156351;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C156351) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f118192l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f118193m;
                Function2 function2 = this.f118194n;
                this.f118192l = 1;
                if (function2.invoke(coroutineScope, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            CoroutineScopeKt.m158412f(this.f118195o, null, 1, null);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KotlinExtensionsKt$launchWhenResumed$1(Lifecycle lifecycle, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f118190n = lifecycle;
        this.f118191o = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KotlinExtensionsKt$launchWhenResumed$1 kotlinExtensionsKt$launchWhenResumed$1 = new KotlinExtensionsKt$launchWhenResumed$1(this.f118190n, this.f118191o, continuation);
        kotlinExtensionsKt$launchWhenResumed$1.f118189m = obj;
        return kotlinExtensionsKt$launchWhenResumed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KotlinExtensionsKt$launchWhenResumed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118188l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f118189m;
            Lifecycle lifecycle = this.f118190n;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            C156351 c156351 = new C156351(this.f118191o, coroutineScope, null);
            this.f118188l = 1;
            if (RepeatOnLifecycleKt.m31415a(lifecycle, state, c156351, this) == objF) {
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
