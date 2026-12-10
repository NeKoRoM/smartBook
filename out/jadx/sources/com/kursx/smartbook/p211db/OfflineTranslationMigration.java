package com.kursx.smartbook.p211db;

import com.kursx.smartbook.database.dao.OfflineTranslationDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import tables.RecommendationsForMigration;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\b\u0010\tJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/db/OfflineTranslationMigration;", "", "<init>", "()V", "Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "dao", "", "Lcom/kursx/smartbook/db/table/RecommendationEntity;", "c", "(Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offlineTranslationDao", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OfflineTranslationMigration {

    /* JADX INFO: renamed from: a */
    public static final OfflineTranslationMigration f107722a = new OfflineTranslationMigration();

    private OfflineTranslationMigration() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m101374c(OfflineTranslationDao offlineTranslationDao, Continuation continuation) {
        OfflineTranslationMigration$recommendationsForMigration$1 offlineTranslationMigration$recommendationsForMigration$1;
        HashMap map;
        if (continuation instanceof OfflineTranslationMigration$recommendationsForMigration$1) {
            offlineTranslationMigration$recommendationsForMigration$1 = (OfflineTranslationMigration$recommendationsForMigration$1) continuation;
            int i3 = offlineTranslationMigration$recommendationsForMigration$1.f107730o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                offlineTranslationMigration$recommendationsForMigration$1.f107730o = i3 - Integer.MIN_VALUE;
            } else {
                offlineTranslationMigration$recommendationsForMigration$1 = new OfflineTranslationMigration$recommendationsForMigration$1(this, continuation);
            }
        } else {
            offlineTranslationMigration$recommendationsForMigration$1 = new OfflineTranslationMigration$recommendationsForMigration$1(this, continuation);
        }
        Object obj = offlineTranslationMigration$recommendationsForMigration$1.f107728m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = offlineTranslationMigration$recommendationsForMigration$1.f107730o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            HashMap map2 = new HashMap();
            offlineTranslationMigration$recommendationsForMigration$1.f107727l = map2;
            offlineTranslationMigration$recommendationsForMigration$1.f107730o = 1;
            Object objMo101188e = offlineTranslationDao.mo101188e(offlineTranslationMigration$recommendationsForMigration$1);
            if (objMo101188e == objF) {
                return objF;
            }
            obj = objMo101188e;
            map = map2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (HashMap) offlineTranslationMigration$recommendationsForMigration$1.f107727l;
            ResultKt.m150695b(obj);
        }
        Iterable<RecommendationsForMigration> iterable = (Iterable) obj;
        ArrayList<RecommendationEntity> arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        for (RecommendationsForMigration recommendationsForMigration : iterable) {
            RecommendationEntity recommendationEntity = new RecommendationEntity(recommendationsForMigration.getWord(), recommendationsForMigration.getLanguage(), (int) recommendationsForMigration.getCount());
            recommendationEntity.setId((int) recommendationsForMigration.get_id());
            arrayList.add(recommendationEntity);
        }
        for (RecommendationEntity recommendationEntity2 : arrayList) {
            if (map.containsKey(recommendationEntity2.getWord())) {
                RecommendationEntity recommendationEntity3 = (RecommendationEntity) MapsKt.m151207l(map, recommendationEntity2.getWord());
                recommendationEntity3.m101787d(recommendationEntity3.getCount() + recommendationEntity2.getCount());
            } else {
                map.put(recommendationEntity2.getWord(), recommendationEntity2);
            }
        }
        Collection collectionValues = map.values();
        Intrinsics.m151743i(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    /* JADX INFO: renamed from: b */
    public final Object m101375b(OfflineTranslationDao offlineTranslationDao, RecommendationsRepository recommendationsRepository, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158454b(), new OfflineTranslationMigration$migrate$2(offlineTranslationDao, recommendationsRepository, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
