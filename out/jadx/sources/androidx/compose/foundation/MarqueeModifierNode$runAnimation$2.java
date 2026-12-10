package androidx.compose.foundation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.runtime.SnapshotStateKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2", m151441f = "BasicMarquee.kt", m151442l = {371}, m151443m = "invokeSuspend")
final class MarqueeModifierNode$runAnimation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5931l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MarqueeModifierNode f5932m;

    /* JADX INFO: renamed from: androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "contentWithSpacingWidth", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2", m151441f = "BasicMarquee.kt", m151442l = {384, 386, 390, 390}, m151443m = "invokeSuspend")
    static final class C05932 extends SuspendLambda implements Function2<Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f5934l;

        /* JADX INFO: renamed from: m */
        int f5935m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f5936n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ MarqueeModifierNode f5937o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05932(MarqueeModifierNode marqueeModifierNode, Continuation continuation) {
            super(2, continuation);
            this.f5937o = marqueeModifierNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05932 c05932 = new C05932(this.f5937o, continuation);
            c05932.f5936n = obj;
            return c05932;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Float f3, Continuation continuation) {
            return ((C05932) create(f3, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00ba A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            AnimationSpec animationSpecM3870b;
            Float f3;
            Animatable animatable;
            Float fM151436d;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f5935m;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        AnimationSpec animationSpec = (AnimationSpec) this.f5934l;
                        f3 = (Float) this.f5936n;
                        ResultKt.m150695b(obj);
                        animationSpecM3870b = animationSpec;
                    } else if (i3 == 2) {
                        ResultKt.m150695b(obj);
                        animatable = this.f5937o.offset;
                        fM151436d = Boxing.m151436d(0.0f);
                        this.f5935m = 3;
                        if (animatable.m3196t(fM151436d, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Throwable th = (Throwable) this.f5936n;
                            ResultKt.m150695b(obj);
                            throw th;
                        }
                        ResultKt.m150695b(obj);
                    }
                    return Unit.f175455a;
                }
                ResultKt.m150695b(obj);
                Float f4 = (Float) this.f5936n;
                if (f4 == null) {
                    return Unit.f175455a;
                }
                animationSpecM3870b = BasicMarqueeKt.m3870b(this.f5937o.iterations, f4.floatValue(), this.f5937o.initialDelayMillis, this.f5937o.delayMillis, this.f5937o.velocity, DelegatableNodeKt.m19992i(this.f5937o));
                Animatable animatable2 = this.f5937o.offset;
                Float fM151436d2 = Boxing.m151436d(0.0f);
                this.f5936n = f4;
                this.f5934l = animationSpecM3870b;
                this.f5935m = 1;
                if (animatable2.m3196t(fM151436d2, this) == objF) {
                    return objF;
                }
                f3 = f4;
                Animatable animatable3 = this.f5937o.offset;
                this.f5936n = null;
                this.f5934l = null;
                this.f5935m = 2;
                if (Animatable.m3181f(animatable3, f3, animationSpecM3870b, null, null, this, 12, null) == objF) {
                    return objF;
                }
                animatable = this.f5937o.offset;
                fM151436d = Boxing.m151436d(0.0f);
                this.f5935m = 3;
                if (animatable.m3196t(fM151436d, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            } catch (Throwable th2) {
                Animatable animatable4 = this.f5937o.offset;
                Float fM151436d3 = Boxing.m151436d(0.0f);
                this.f5936n = th2;
                this.f5934l = null;
                this.f5935m = 4;
                if (animatable4.m3196t(fM151436d3, this) == objF) {
                    return objF;
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MarqueeModifierNode$runAnimation$2(MarqueeModifierNode marqueeModifierNode, Continuation continuation) {
        super(2, continuation);
        this.f5932m = marqueeModifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MarqueeModifierNode$runAnimation$2(this.f5932m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MarqueeModifierNode$runAnimation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5931l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final MarqueeModifierNode marqueeModifierNode = this.f5932m;
            Flow flowM15833p = SnapshotStateKt.m15833p(new Function0<Float>() { // from class: androidx.compose.foundation.MarqueeModifierNode$runAnimation$2.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Float invoke() {
                    if (marqueeModifierNode.m4141E2() <= marqueeModifierNode.m4140D2()) {
                        return null;
                    }
                    if (!MarqueeAnimationMode.m4131e(marqueeModifierNode.m4159C2(), MarqueeAnimationMode.INSTANCE.m4135a()) || marqueeModifierNode.m4143G2()) {
                        return Float.valueOf(marqueeModifierNode.m4141E2() + marqueeModifierNode.m4144H2());
                    }
                    return null;
                }
            });
            C05932 c05932 = new C05932(this.f5932m, null);
            this.f5931l = 1;
            if (FlowKt.m159110k(flowM15833p, c05932, this) == objF) {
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
