package com.kursx.smartbook.p211db;

import com.kursx.smartbook.database.dao.OfflineTranslationDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.OfflineTranslationMigration$migrate$2", m151441f = "OfflineTranslationMigration.kt", m151442l = {15, 17}, m151443m = "invokeSuspend")
final class OfflineTranslationMigration$migrate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f107723l;

    /* JADX INFO: renamed from: m */
    int f107724m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OfflineTranslationDao f107725n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ RecommendationsRepository f107726o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationMigration$migrate$2(OfflineTranslationDao offlineTranslationDao, RecommendationsRepository recommendationsRepository, Continuation continuation) {
        super(2, continuation);
        this.f107725n = offlineTranslationDao;
        this.f107726o = recommendationsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OfflineTranslationMigration$migrate$2(this.f107725n, this.f107726o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OfflineTranslationMigration$migrate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x0039->B:24:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        OfflineTranslationDao offlineTranslationDao;
        String word;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107724m;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.f107723l;
                ResultKt.m150695b(obj);
            }
            while (it.hasNext()) {
                RecommendationEntity recommendationEntity = (RecommendationEntity) it.next();
                this.f107726o.mo101627k(recommendationEntity);
                offlineTranslationDao = this.f107725n;
                word = recommendationEntity.getWord();
                this.f107723l = it;
                this.f107724m = 2;
                if (offlineTranslationDao.mo101190g(word, this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        OfflineTranslationMigration offlineTranslationMigration = OfflineTranslationMigration.f107722a;
        OfflineTranslationDao offlineTranslationDao2 = this.f107725n;
        this.f107724m = 1;
        obj = offlineTranslationMigration.m101374c(offlineTranslationDao2, this);
        if (obj == objF) {
            return objF;
        }
        it = ((Collection) obj).iterator();
        while (it.hasNext()) {
            RecommendationEntity recommendationEntity2 = (RecommendationEntity) it.next();
            this.f107726o.mo101627k(recommendationEntity2);
            offlineTranslationDao = this.f107725n;
            word = recommendationEntity2.getWord();
            this.f107723l = it;
            this.f107724m = 2;
            if (offlineTranslationDao.mo101190g(word, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
