package com.kursx.smartbook.shared.extensions;

import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$launchWhileStarted$1", m151441f = "KotlinExtensions.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT}, m151443m = "invokeSuspend")
final class KotlinExtensionsKt$launchWhileStarted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118196l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LifecycleOwner f118197m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f118198n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KotlinExtensionsKt$launchWhileStarted$1(LifecycleOwner lifecycleOwner, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f118197m = lifecycleOwner;
        this.f118198n = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KotlinExtensionsKt$launchWhileStarted$1(this.f118197m, this.f118198n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KotlinExtensionsKt$launchWhileStarted$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118196l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            LifecycleOwner lifecycleOwner = this.f118197m;
            Lifecycle.State state = Lifecycle.State.STARTED;
            Function2 function2 = this.f118198n;
            this.f118196l = 1;
            if (RepeatOnLifecycleKt.m31416b(lifecycleOwner, state, function2, this) == objF) {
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
