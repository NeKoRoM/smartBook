package org.jetbrains.compose.resources;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.ResourceState_blockingKt$rememberResourceState$2$1", m151441f = "ResourceState.blocking.kt", m151442l = {30}, m151443m = "invokeSuspend")
final class ResourceState_blockingKt$rememberResourceState$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f186152l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function2 f186153m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ResourceEnvironment f186154n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResourceState_blockingKt$rememberResourceState$2$1(Function2 function2, ResourceEnvironment resourceEnvironment, Continuation continuation) {
        super(2, continuation);
        this.f186153m = function2;
        this.f186154n = resourceEnvironment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ResourceState_blockingKt$rememberResourceState$2$1(this.f186153m, this.f186154n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ResourceState_blockingKt$rememberResourceState$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186152l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f186153m;
            ResourceEnvironment resourceEnvironment = this.f186154n;
            this.f186152l = 1;
            obj = function2.invoke(resourceEnvironment, this);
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
