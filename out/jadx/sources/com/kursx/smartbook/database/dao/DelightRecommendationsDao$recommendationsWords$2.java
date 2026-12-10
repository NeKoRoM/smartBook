package com.kursx.smartbook.database.dao;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightRecommendationsDao$recommendationsWords$2", m151441f = "RecommendationsDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightRecommendationsDao$recommendationsWords$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {

    /* JADX INFO: renamed from: l */
    int f107393l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightRecommendationsDao f107394m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107395n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107396o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightRecommendationsDao$recommendationsWords$2(DelightRecommendationsDao delightRecommendationsDao, int i3, String str, Continuation continuation) {
        super(2, continuation);
        this.f107394m = delightRecommendationsDao;
        this.f107395n = i3;
        this.f107396o = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightRecommendationsDao$recommendationsWords$2(this.f107394m, this.f107395n, this.f107396o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightRecommendationsDao$recommendationsWords$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107393l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return this.f107394m.database.getRecommendationQueries().m167976h0(this.f107395n, this.f107396o).m42581b();
    }
}
