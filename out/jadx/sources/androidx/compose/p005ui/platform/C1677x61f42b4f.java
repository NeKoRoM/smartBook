package androidx.compose.p005ui.platform;

import androidx.compose.runtime.SnapshotStateKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: renamed from: androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "it", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3", m151441f = "PlatformTextInputModifierNode.kt", m151442l = {244}, m151443m = "invokeSuspend")
final class C1677x61f42b4f extends SuspendLambda implements Function2<Unit, Continuation<?>, Object> {

    /* JADX INFO: renamed from: l */
    int f29011l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ChainedPlatformTextInputInterceptor f29012m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PlatformTextInputMethodRequest f29013n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ PlatformTextInputSessionScope f29014o;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "interceptor", "Landroidx/compose/ui/platform/PlatformTextInputInterceptor;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$2", m151441f = "PlatformTextInputModifierNode.kt", m151442l = {245}, m151443m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2<PlatformTextInputInterceptor, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f29016l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f29017m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PlatformTextInputMethodRequest f29018n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ PlatformTextInputSessionScope f29019o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(PlatformTextInputMethodRequest platformTextInputMethodRequest, PlatformTextInputSessionScope platformTextInputSessionScope, Continuation continuation) {
            super(2, continuation);
            this.f29018n = platformTextInputMethodRequest;
            this.f29019o = platformTextInputSessionScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f29018n, this.f29019o, continuation);
            anonymousClass2.f29017m = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PlatformTextInputInterceptor platformTextInputInterceptor, Continuation continuation) {
            return ((AnonymousClass2) create(platformTextInputInterceptor, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f29016l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PlatformTextInputInterceptor platformTextInputInterceptor = (PlatformTextInputInterceptor) this.f29017m;
                PlatformTextInputMethodRequest platformTextInputMethodRequest = this.f29018n;
                PlatformTextInputSessionScope platformTextInputSessionScope = this.f29019o;
                this.f29016l = 1;
                if (platformTextInputInterceptor.m21351a(platformTextInputMethodRequest, platformTextInputSessionScope, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1677x61f42b4f(ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor, PlatformTextInputMethodRequest platformTextInputMethodRequest, PlatformTextInputSessionScope platformTextInputSessionScope, Continuation continuation) {
        super(2, continuation);
        this.f29012m = chainedPlatformTextInputInterceptor;
        this.f29013n = platformTextInputMethodRequest;
        this.f29014o = platformTextInputSessionScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C1677x61f42b4f(this.f29012m, this.f29013n, this.f29014o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Unit unit, Continuation continuation) {
        return ((C1677x61f42b4f) create(unit, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f29011l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor = this.f29012m;
            Flow flowM15833p = SnapshotStateKt.m15833p(new Function0<PlatformTextInputInterceptor>() { // from class: androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final PlatformTextInputInterceptor invoke() {
                    return chainedPlatformTextInputInterceptor.m21141b();
                }
            });
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f29013n, this.f29014o, null);
            this.f29011l = 1;
            if (FlowKt.m159110k(flowM15833p, anonymousClass2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw new IllegalStateException("Interceptors flow should never terminate.");
    }
}
