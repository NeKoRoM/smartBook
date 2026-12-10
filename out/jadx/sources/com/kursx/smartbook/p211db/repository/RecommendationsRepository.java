package com.kursx.smartbook.p211db.repository;

import androidx.core.app.NotificationCompat;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0019\u0010\u0012J%\u0010\u001d\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00130\u001bj\b\u0012\u0004\u0012\u00020\u0013`\u001c0\u001aH&¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "", "", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enabled", "", "e", "(Z)V", "", "language", "Lkotlinx/coroutines/flow/SharedFlow;", "f", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/SharedFlow;", "word", "h", "(Ljava/lang/String;Ljava/lang/String;)Z", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kursx/smartbook/db/table/RecommendationEntity;", NotificationCompat.CATEGORY_RECOMMENDATION, CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/db/table/RecommendationEntity;)V", "g", "(Lcom/kursx/smartbook/db/table/RecommendationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/flow/Flow;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "()Lkotlinx/coroutines/flow/Flow;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface RecommendationsRepository {
    /* JADX INFO: renamed from: a */
    void mo101620a(String word, String language);

    /* JADX INFO: renamed from: e */
    void mo101621e(boolean enabled);

    /* JADX INFO: renamed from: f */
    SharedFlow mo101622f(String language);

    /* JADX INFO: renamed from: g */
    Object mo101623g(RecommendationEntity recommendationEntity, Continuation continuation);

    /* JADX INFO: renamed from: h */
    boolean mo101624h(String word, String language);

    /* JADX INFO: renamed from: i */
    void mo101625i(String word, String language);

    /* JADX INFO: renamed from: j */
    Flow mo101626j();

    /* JADX INFO: renamed from: k */
    void mo101627k(RecommendationEntity recommendation);

    /* JADX INFO: renamed from: l */
    Object mo101628l(Continuation continuation);
}
