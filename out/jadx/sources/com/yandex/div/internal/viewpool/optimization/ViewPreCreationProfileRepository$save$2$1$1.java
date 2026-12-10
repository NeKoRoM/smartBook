package com.yandex.div.internal.viewpool.optimization;

import com.yandex.div.internal.viewpool.ViewPreCreationProfile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "it"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileRepository$save$2$1$1", m151441f = "ViewPreCreationProfileRepository.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ViewPreCreationProfileRepository$save$2$1$1 extends SuspendLambda implements Function2<ViewPreCreationProfile, Continuation<? super ViewPreCreationProfile>, Object> {

    /* JADX INFO: renamed from: l */
    int f135838l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ViewPreCreationProfile f135839m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewPreCreationProfileRepository$save$2$1$1(ViewPreCreationProfile viewPreCreationProfile, Continuation continuation) {
        super(2, continuation);
        this.f135839m = viewPreCreationProfile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewPreCreationProfileRepository$save$2$1$1(this.f135839m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ViewPreCreationProfile viewPreCreationProfile, Continuation continuation) {
        return ((ViewPreCreationProfileRepository$save$2$1$1) create(viewPreCreationProfile, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f135838l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return this.f135839m;
    }
}
