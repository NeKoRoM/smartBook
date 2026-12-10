package com.kursx.smartbook.database.dao;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tables.Recommendation;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Ltables/Recommendation;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightRecommendationsDao$word$2", m151441f = "RecommendationsDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightRecommendationsDao$word$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Recommendation>, Object> {

    /* JADX INFO: renamed from: l */
    int f107397l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightRecommendationsDao f107398m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107399n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107400o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightRecommendationsDao$word$2(DelightRecommendationsDao delightRecommendationsDao, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f107398m = delightRecommendationsDao;
        this.f107399n = str;
        this.f107400o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightRecommendationsDao$word$2(this.f107398m, this.f107399n, this.f107400o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightRecommendationsDao$word$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107397l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return this.f107398m.database.getRecommendationQueries().m167977j0(this.f107399n, this.f107400o).m42583d();
    }
}
