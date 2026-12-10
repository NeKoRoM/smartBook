package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.AndroidPredictiveBackAnimatable$awaitAll$2", m151441f = "AndroidPredictiveBackAnimatable.kt", m151442l = {131}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class AndroidPredictiveBackAnimatable$awaitAll$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f61356l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f61357m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2[] f61358n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidPredictiveBackAnimatable$awaitAll$2(Function2[] function2Arr, Continuation continuation) {
        super(2, continuation);
        this.f61358n = function2Arr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AndroidPredictiveBackAnimatable$awaitAll$2 androidPredictiveBackAnimatable$awaitAll$2 = new AndroidPredictiveBackAnimatable$awaitAll$2(this.f61358n, continuation);
        androidPredictiveBackAnimatable$awaitAll$2.f61357m = obj;
        return androidPredictiveBackAnimatable$awaitAll$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AndroidPredictiveBackAnimatable$awaitAll$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f61356l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f61357m;
            Function2[] function2Arr = this.f61358n;
            ArrayList arrayList = new ArrayList(function2Arr.length);
            for (Function2 function2 : function2Arr) {
                arrayList.add(BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, function2, 3, null));
            }
            this.f61356l = 1;
            if (AwaitKt.m158276c(arrayList, this) == objF) {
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
