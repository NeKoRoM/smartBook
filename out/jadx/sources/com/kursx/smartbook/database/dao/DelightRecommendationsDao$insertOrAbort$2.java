package com.kursx.smartbook.database.dao;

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
import tables.RecommendationQueries;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightRecommendationsDao$insertOrAbort$2", m151441f = "RecommendationsDao.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "invokeSuspend")
final class DelightRecommendationsDao$insertOrAbort$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {

    /* JADX INFO: renamed from: l */
    int f107383l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightRecommendationsDao f107384m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107385n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107386o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightRecommendationsDao$insertOrAbort$2(DelightRecommendationsDao delightRecommendationsDao, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f107384m = delightRecommendationsDao;
        this.f107385n = str;
        this.f107386o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightRecommendationsDao$insertOrAbort$2(this.f107384m, this.f107385n, this.f107386o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightRecommendationsDao$insertOrAbort$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107383l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            RecommendationQueries recommendationQueries = this.f107384m.database.getRecommendationQueries();
            String str = this.f107385n;
            String str2 = this.f107386o;
            this.f107383l = 1;
            if (recommendationQueries.m167970T(str, str2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return this.f107384m.database.getRecommendationQueries().m167973b0().m42582c();
    }
}
