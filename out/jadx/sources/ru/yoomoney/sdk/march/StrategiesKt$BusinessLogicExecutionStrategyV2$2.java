package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003\"\b\b\u0002\u0010\u0005*\u00020\u0003*\u00020\u0006H\u008a@"}, m150671d2 = {"<anonymous>", "", "STATE", "", "ACTION", "EFFECT", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV2$2", m151441f = "Strategies.kt", m151442l = {104}, m151443m = "invokeSuspend")
final class StrategiesKt$BusinessLogicExecutionStrategyV2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f194275l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f194276m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object f194277n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Object f194278o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function2 f194279p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ SendChannel f194280q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ReceiveChannel f194281r;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV2$2$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u0003\"\b\b\u0002\u0010\u0004*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "ACTION", "STATE", "", "EFFECT"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV2$2$1", m151441f = "Strategies.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C278871 extends SuspendLambda implements Function1<Continuation<Object>, Object> {

        /* JADX INFO: renamed from: l */
        int f194282l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Object f194283m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C278871(Object obj, Continuation continuation) {
            super(1, continuation);
            this.f194283m = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C278871(this.f194283m, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C278871) create(continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f194282l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            return this.f194283m;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StrategiesKt$BusinessLogicExecutionStrategyV2$2(Object obj, Object obj2, Function2 function2, SendChannel sendChannel, ReceiveChannel receiveChannel, Continuation continuation) {
        super(2, continuation);
        this.f194277n = obj;
        this.f194278o = obj2;
        this.f194279p = function2;
        this.f194280q = sendChannel;
        this.f194281r = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StrategiesKt$BusinessLogicExecutionStrategyV2$2 strategiesKt$BusinessLogicExecutionStrategyV2$2 = new StrategiesKt$BusinessLogicExecutionStrategyV2$2(this.f194277n, this.f194278o, this.f194279p, this.f194280q, this.f194281r, continuation);
        strategiesKt$BusinessLogicExecutionStrategyV2$2.f194276m = obj;
        return strategiesKt$BusinessLogicExecutionStrategyV2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StrategiesKt$BusinessLogicExecutionStrategyV2$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194275l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f194276m;
            Out out = new Out(this.f194277n, CollectionsKt.m151033e(new Effect.Input.Fun(new C278871(this.f194278o, null))));
            final Function2 function2 = this.f194279p;
            final SendChannel sendChannel = this.f194280q;
            final ReceiveChannel receiveChannel = this.f194281r;
            Job jobM167225f = CoreKt.m167225f(coroutineScope, out, new Function2<Object, Object, Out<Object, Object>>() { // from class: ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV2$2.2

                /* JADX INFO: renamed from: ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV2$2$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes5.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u0003\"\b\b\u0002\u0010\u0004*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "ACTION", "STATE", "", "EFFECT"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
                @DebugMetadata(m151440c = "ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV2$2$2$1", m151441f = "Strategies.kt", m151442l = {98, 99}, m151443m = "invokeSuspend")
                static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<Object>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f194287l;

                    /* JADX INFO: renamed from: m */
                    final /* synthetic */ SendChannel f194288m;

                    /* JADX INFO: renamed from: n */
                    final /* synthetic */ Triple f194289n;

                    /* JADX INFO: renamed from: o */
                    final /* synthetic */ ReceiveChannel f194290o;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(SendChannel sendChannel, Triple triple, ReceiveChannel receiveChannel, Continuation continuation) {
                        super(1, continuation);
                        this.f194288m = sendChannel;
                        this.f194289n = triple;
                        this.f194290o = receiveChannel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Continuation continuation) {
                        return new AnonymousClass1(this.f194288m, this.f194289n, this.f194290o, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Continuation continuation) {
                        return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objF = IntrinsicsKt.m151432f();
                        int i3 = this.f194287l;
                        if (i3 != 0) {
                            if (i3 == 1) {
                                ResultKt.m150695b(obj);
                            } else {
                                if (i3 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m150695b(obj);
                            }
                        }
                        ResultKt.m150695b(obj);
                        SendChannel sendChannel = this.f194288m;
                        Triple triple = this.f194289n;
                        this.f194287l = 1;
                        if (sendChannel.mo147631H(triple, this) == objF) {
                            return objF;
                        }
                        ReceiveChannel receiveChannel = this.f194290o;
                        this.f194287l = 2;
                        obj = receiveChannel.mo158816G(this);
                        return obj == objF ? objF : obj;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Out invoke(Object state, Object action) {
                    Intrinsics.m151744j(state, "state");
                    Intrinsics.m151744j(action, "action");
                    Triple triple = (Triple) function2.invoke(state, action);
                    return new Out(triple.m150701f(), CollectionsKt.m151033e(new Effect.Input.Fun(new AnonymousClass1(sendChannel, triple, receiveChannel, null))));
                }
            }, null, null, 12, null);
            this.f194275l = 1;
            if (jobM167225f.mo148636r0(this) == objF) {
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
