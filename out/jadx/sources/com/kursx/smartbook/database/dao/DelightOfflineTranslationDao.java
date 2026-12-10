package com.kursx.smartbook.database.dao;

import com.json.C13371cr;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u0017J\u0018\u0010\u001d\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001d\u0010\u0019J4\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/DelightOfflineTranslationDao;", "Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "database", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lcom/kursx/smartbook/database/SmartBookDatabase;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "word", "translator", "direction", C13371cr.f99728n, "", "count", "", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ltables/Offline_translation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Ltables/RecommendationsForMigration;", "e", "g", "words", "f", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lkotlinx/coroutines/CoroutineDispatcher;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DelightOfflineTranslationDao implements OfflineTranslationDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SmartBookDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineDispatcher ioDispatcher;

    public DelightOfflineTranslationDao(SmartBookDatabase database, CoroutineDispatcher ioDispatcher) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(ioDispatcher, "ioDispatcher");
        this.database = database;
        this.ioDispatcher = ioDispatcher;
    }

    @Override // com.kursx.smartbook.database.dao.OfflineTranslationDao
    /* JADX INFO: renamed from: a */
    public Object mo101184a(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightOfflineTranslationDao$clear$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.OfflineTranslationDao
    /* JADX INFO: renamed from: b */
    public Object mo101185b(String str, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightOfflineTranslationDao$delete$2(this, str, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.OfflineTranslationDao
    /* JADX INFO: renamed from: c */
    public Object mo101186c(String str, String str2, String str3, String str4, int i3, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightOfflineTranslationDao$insert$2(this, str, str2, str3, str4, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.OfflineTranslationDao
    /* JADX INFO: renamed from: d */
    public Object mo101187d(String str, String str2, String str3, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightOfflineTranslationDao$translation$2(this, str, str2, str3, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.OfflineTranslationDao
    /* JADX INFO: renamed from: e */
    public Object mo101188e(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightOfflineTranslationDao$recommendationsForMigration$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.OfflineTranslationDao
    /* JADX INFO: renamed from: f */
    public Object mo101189f(List list, String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightOfflineTranslationDao$getSavedCacheWords$2(this, list, str, str2, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.OfflineTranslationDao
    /* JADX INFO: renamed from: g */
    public Object mo101190g(String str, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightOfflineTranslationDao$resetAfterMigration$2(this, str, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
