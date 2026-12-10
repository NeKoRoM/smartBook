package com.kursx.smartbook.shared.extensions;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$launchIfResumed$1", m151441f = "KotlinExtensions.kt", m151442l = {50}, m151443m = "invokeSuspend")
final class KotlinExtensionsKt$launchIfResumed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118185l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f118186m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f118187n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KotlinExtensionsKt$launchIfResumed$1(Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f118187n = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KotlinExtensionsKt$launchIfResumed$1 kotlinExtensionsKt$launchIfResumed$1 = new KotlinExtensionsKt$launchIfResumed$1(this.f118187n, continuation);
        kotlinExtensionsKt$launchIfResumed$1.f118186m = obj;
        return kotlinExtensionsKt$launchIfResumed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KotlinExtensionsKt$launchIfResumed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118185l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f118186m;
            Function2 function2 = this.f118187n;
            this.f118185l = 1;
            if (function2.invoke(coroutineScope, this) == objF) {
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
