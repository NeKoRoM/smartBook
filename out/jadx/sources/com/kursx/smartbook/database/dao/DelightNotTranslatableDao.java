package com.kursx.smartbook.database.dao;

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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0011\u0010\u000eJ4\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0016\u0010\u0015J&\u0010\u0017\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/DelightNotTranslatableDao;", "Lcom/kursx/smartbook/database/dao/NotTranslatableDao;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "database", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lcom/kursx/smartbook/database/SmartBookDatabase;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "word", "translator", "direction", "", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "text", "", "a", "", "words", "c", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lkotlinx/coroutines/CoroutineDispatcher;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DelightNotTranslatableDao implements NotTranslatableDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SmartBookDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineDispatcher ioDispatcher;

    public DelightNotTranslatableDao(SmartBookDatabase database, CoroutineDispatcher ioDispatcher) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(ioDispatcher, "ioDispatcher");
        this.database = database;
        this.ioDispatcher = ioDispatcher;
    }

    @Override // com.kursx.smartbook.database.dao.NotTranslatableDao
    /* JADX INFO: renamed from: a */
    public Object mo101173a(String str, String str2, String str3, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightNotTranslatableDao$count$2(this, str, str2, str3, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.NotTranslatableDao
    /* JADX INFO: renamed from: b */
    public Object mo101174b(List list, String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightNotTranslatableDao$countOfList$2(this, list, str, str2, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.NotTranslatableDao
    /* JADX INFO: renamed from: c */
    public Object mo101175c(List list, String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightNotTranslatableDao$findNotTranslatable$2(this, list, str, str2, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.NotTranslatableDao
    /* JADX INFO: renamed from: d */
    public Object mo101176d(List list, String str, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightNotTranslatableDao$delete$2(this, list, str, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.NotTranslatableDao
    /* JADX INFO: renamed from: e */
    public Object mo101177e(String str, String str2, String str3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightNotTranslatableDao$insert$2(this, str, str2, str3, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
