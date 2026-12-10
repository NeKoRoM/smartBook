package org.jetbrains.compose.resources;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "V", "K", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.AsyncCache$getOrLoad$2$deferred$1$1", m151441f = "AsyncCache.kt", m151442l = {19}, m151443m = "invokeSuspend")
final class AsyncCache$getOrLoad$2$deferred$1$1<V> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super V>, Object> {

    /* JADX INFO: renamed from: l */
    int f186055l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function1 f186056m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncCache$getOrLoad$2$deferred$1$1(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f186056m = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AsyncCache$getOrLoad$2$deferred$1$1(this.f186056m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AsyncCache$getOrLoad$2$deferred$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186055l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function1 function1 = this.f186056m;
            this.f186055l = 1;
            obj = function1.invoke(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
