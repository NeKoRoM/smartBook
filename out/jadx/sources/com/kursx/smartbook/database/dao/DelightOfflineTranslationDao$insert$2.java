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
import tables.OfflineTranslationQueries;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightOfflineTranslationDao$insert$2", m151441f = "OfflineTranslationDao.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "invokeSuspend")
final class DelightOfflineTranslationDao$insert$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {

    /* JADX INFO: renamed from: l */
    int f107296l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightOfflineTranslationDao f107297m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107298n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107299o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107300p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f107301q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightOfflineTranslationDao$insert$2(DelightOfflineTranslationDao delightOfflineTranslationDao, String str, String str2, String str3, String str4, Continuation continuation) {
        super(2, continuation);
        this.f107297m = delightOfflineTranslationDao;
        this.f107298n = str;
        this.f107299o = str2;
        this.f107300p = str3;
        this.f107301q = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightOfflineTranslationDao$insert$2(this.f107297m, this.f107298n, this.f107299o, this.f107300p, this.f107301q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightOfflineTranslationDao$insert$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107296l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            OfflineTranslationQueries offlineTranslationQueries = this.f107297m.database.getOfflineTranslationQueries();
            String str = this.f107298n;
            String str2 = this.f107299o;
            String str3 = this.f107300p;
            String str4 = this.f107301q;
            this.f107296l = 1;
            if (offlineTranslationQueries.m167765N(str, str2, str3, str4, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return this.f107297m.database.getOfflineTranslationQueries().m167766Q().m42582c();
    }
}
