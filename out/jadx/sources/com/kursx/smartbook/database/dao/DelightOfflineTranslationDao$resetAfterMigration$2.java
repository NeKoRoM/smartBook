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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightOfflineTranslationDao$resetAfterMigration$2", m151441f = "OfflineTranslationDao.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT}, m151443m = "invokeSuspend")
final class DelightOfflineTranslationDao$resetAfterMigration$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107304l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightOfflineTranslationDao f107305m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107306n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightOfflineTranslationDao$resetAfterMigration$2(DelightOfflineTranslationDao delightOfflineTranslationDao, String str, Continuation continuation) {
        super(2, continuation);
        this.f107305m = delightOfflineTranslationDao;
        this.f107306n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightOfflineTranslationDao$resetAfterMigration$2(this.f107305m, this.f107306n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightOfflineTranslationDao$resetAfterMigration$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107304l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            OfflineTranslationQueries offlineTranslationQueries = this.f107305m.database.getOfflineTranslationQueries();
            String str = this.f107306n;
            this.f107304l = 1;
            if (offlineTranslationQueries.m167769W(str, this) == objF) {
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
