package com.kursx.smartbook.shared.extensions;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$launchAndCollect$1", m151441f = "KotlinExtensions.kt", m151442l = {45}, m151443m = "invokeSuspend")
public final class KotlinExtensionsKt$launchAndCollect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118167l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f118168m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f118169n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function3 f118170o;

    /* JADX INFO: renamed from: com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$launchAndCollect$1$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
    public static final class C156331<T> implements FlowCollector {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function3 f118171b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CoroutineScope f118172c;

        public C156331(Function3 function3, CoroutineScope coroutineScope) {
            this.f118171b = function3;
            this.f118172c = coroutineScope;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Object objInvoke = this.f118171b.invoke(this.f118172c, obj, continuation);
            return objInvoke == IntrinsicsKt.m151432f() ? objInvoke : Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinExtensionsKt$launchAndCollect$1(Flow flow, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.f118169n = flow;
        this.f118170o = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KotlinExtensionsKt$launchAndCollect$1 kotlinExtensionsKt$launchAndCollect$1 = new KotlinExtensionsKt$launchAndCollect$1(this.f118169n, this.f118170o, continuation);
        kotlinExtensionsKt$launchAndCollect$1.f118168m = obj;
        return kotlinExtensionsKt$launchAndCollect$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KotlinExtensionsKt$launchAndCollect$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118167l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f118168m;
            Flow flow = this.f118169n;
            C156331 c156331 = new C156331(this.f118170o, coroutineScope);
            this.f118167l = 1;
            if (flow.collect(c156331, this) == objF) {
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
