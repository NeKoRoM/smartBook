package ru.yoomoney.sdk.march;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "INPUT", "STATE", "", "state"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CoreKt$androidShowState$1", m151441f = "Core.kt", m151442l = {PsExtractor.PRIVATE_STREAM_1, 190}, m151443m = "invokeSuspend")
final class CoreKt$androidShowState$1 extends SuspendLambda implements Function2<Object, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f194196l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194197m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MainCoroutineDispatcher f194198n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReceiveChannel f194199o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function1 f194200p;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.march.CoreKt$androidShowState$1$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", "STATE", "", "INPUT", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CoreKt$androidShowState$1$1", m151441f = "Core.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C278841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f194201l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Function1 f194202m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Object f194203n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C278841(Function1 function1, Object obj, Continuation continuation) {
            super(2, continuation);
            this.f194202m = function1;
            this.f194203n = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C278841(this.f194202m, this.f194203n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C278841) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f194201l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f194202m.invoke(this.f194203n);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreKt$androidShowState$1(MainCoroutineDispatcher mainCoroutineDispatcher, ReceiveChannel receiveChannel, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f194198n = mainCoroutineDispatcher;
        this.f194199o = receiveChannel;
        this.f194200p = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CoreKt$androidShowState$1 coreKt$androidShowState$1 = new CoreKt$androidShowState$1(this.f194198n, this.f194199o, this.f194200p, continuation);
        coreKt$androidShowState$1.f194197m = obj;
        return coreKt$androidShowState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Object obj, Continuation continuation) {
        return ((CoreKt$androidShowState$1) create(obj, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194196l;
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
        Object obj2 = this.f194197m;
        MainCoroutineDispatcher mainCoroutineDispatcher = this.f194198n;
        C278841 c278841 = new C278841(this.f194200p, obj2, null);
        this.f194196l = 1;
        if (BuildersKt.m158288g(mainCoroutineDispatcher, c278841, this) == objF) {
            return objF;
        }
        ReceiveChannel receiveChannel = this.f194199o;
        this.f194196l = 2;
        obj = receiveChannel.mo158816G(this);
        return obj == objF ? objF : obj;
    }
}
