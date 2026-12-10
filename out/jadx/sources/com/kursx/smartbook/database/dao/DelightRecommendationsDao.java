package com.kursx.smartbook.database.dao;

import app.cash.sqldelight.coroutines.FlowQuery;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0011\u0010\u000fJ \u0010\u0012\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0012\u0010\u000fJ\"\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000fJ \u0010\u0015\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0015\u0010\u000fJ#\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00190\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ&\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00192\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0019H\u0096@¢\u0006\u0004\b\u001e\u0010\nJ\u0010\u0010\u001f\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u001f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/DelightRecommendationsDao;", "Lcom/kursx/smartbook/database/dao/RecommendationsDao;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "database", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lcom/kursx/smartbook/database/SmartBookDatabase;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "word", "language", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "c", "Ltables/Recommendation;", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "minCount", "Lkotlinx/coroutines/flow/Flow;", "", "e", "(I)Lkotlinx/coroutines/flow/Flow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "h", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lkotlinx/coroutines/CoroutineDispatcher;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DelightRecommendationsDao implements RecommendationsDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SmartBookDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineDispatcher ioDispatcher;

    public DelightRecommendationsDao(SmartBookDatabase database, CoroutineDispatcher ioDispatcher) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(ioDispatcher, "ioDispatcher");
        this.database = database;
        this.ioDispatcher = ioDispatcher;
    }

    @Override // com.kursx.smartbook.database.dao.RecommendationsDao
    /* JADX INFO: renamed from: a */
    public Object mo101208a(Continuation continuation) {
        return this.database.getRecommendationQueries().m167967L().m42582c();
    }

    @Override // com.kursx.smartbook.database.dao.RecommendationsDao
    /* JADX INFO: renamed from: b */
    public Object mo101209b(String str, String str2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightRecommendationsDao$delete$2(this, str, str2, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.RecommendationsDao
    /* JADX INFO: renamed from: c */
    public Object mo101210c(String str, String str2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightRecommendationsDao$increment$2(this, str, str2, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.RecommendationsDao
    /* JADX INFO: renamed from: d */
    public Object mo101211d(String str, int i3, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightRecommendationsDao$recommendationsWords$2(this, i3, str, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.RecommendationsDao
    /* JADX INFO: renamed from: e */
    public Flow mo101212e(int minCount) {
        return FlowQuery.m42622a(FlowQuery.m42623b(this.database.getRecommendationQueries().m167974d0(minCount)), this.ioDispatcher);
    }

    @Override // com.kursx.smartbook.database.dao.RecommendationsDao
    /* JADX INFO: renamed from: f */
    public Object mo101213f(String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightRecommendationsDao$insertOrAbort$2(this, str, str2, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.RecommendationsDao
    /* JADX INFO: renamed from: g */
    public Object mo101214g(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightRecommendationsDao$languages$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.RecommendationsDao
    /* JADX INFO: renamed from: h */
    public Object mo101215h(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightRecommendationsDao$clearText$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.RecommendationsDao
    /* JADX INFO: renamed from: i */
    public Object mo101216i(String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightRecommendationsDao$word$2(this, str, str2, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.RecommendationsDao
    /* JADX INFO: renamed from: j */
    public Object mo101217j(String str, String str2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightRecommendationsDao$insertOrIgnore$2(this, str, str2, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
