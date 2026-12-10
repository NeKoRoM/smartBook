package com.yandex.div.core.view2;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.yandex.div.internal.viewpool.ViewPreCreationProfile;
import com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "com.yandex.div.core.view2.DivViewCreator$viewPreCreationProfile$1$1", m151441f = "DivViewCreator.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER}, m151443m = "invokeSuspend")
final class DivViewCreator$viewPreCreationProfile$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ViewPreCreationProfile>, Object> {

    /* JADX INFO: renamed from: l */
    int f132640l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ViewPreCreationProfileRepository f132641m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f132642n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DivViewCreator$viewPreCreationProfile$1$1(ViewPreCreationProfileRepository viewPreCreationProfileRepository, String str, Continuation continuation) {
        super(2, continuation);
        this.f132641m = viewPreCreationProfileRepository;
        this.f132642n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DivViewCreator$viewPreCreationProfile$1$1(this.f132641m, this.f132642n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DivViewCreator$viewPreCreationProfile$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f132640l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ViewPreCreationProfileRepository viewPreCreationProfileRepository = this.f132641m;
            String str = this.f132642n;
            this.f132640l = 1;
            obj = viewPreCreationProfileRepository.m123674e(str, this);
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
