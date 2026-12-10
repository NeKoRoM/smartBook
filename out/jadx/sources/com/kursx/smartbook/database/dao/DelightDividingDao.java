package com.kursx.smartbook.database.dao;

import com.kursx.smartbook.database.SmartBookDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J*\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/DelightDividingDao;", "Lcom/kursx/smartbook/database/dao/DividingDao;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "database", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lcom/kursx/smartbook/database/SmartBookDatabase;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "bookId", "", "chapter", "indexes", "type", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "", "a", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ltables/Dividing;", "c", "(ILjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lkotlinx/coroutines/CoroutineDispatcher;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DelightDividingDao implements DividingDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SmartBookDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineDispatcher ioDispatcher;

    public DelightDividingDao(SmartBookDatabase database, CoroutineDispatcher ioDispatcher) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(ioDispatcher, "ioDispatcher");
        this.database = database;
        this.ioDispatcher = ioDispatcher;
    }

    @Override // com.kursx.smartbook.database.dao.DividingDao
    /* JADX INFO: renamed from: a */
    public Object mo101150a(int i3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightDividingDao$delete$2(this, i3, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.DividingDao
    /* JADX INFO: renamed from: b */
    public Object mo101151b(int i3, String str, String str2, int i4, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightDividingDao$insert$2(this, i3, str, str2, i4, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.DividingDao
    /* JADX INFO: renamed from: c */
    public Object mo101152c(int i3, String str, int i4, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightDividingDao$getBy$2(this, i3, str, i4, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.DividingDao
    /* JADX INFO: renamed from: d */
    public Object mo101153d(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightDividingDao$deleteAll$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.DividingDao
    /* JADX INFO: renamed from: e */
    public Object mo101154e(int i3, int i4, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightDividingDao$delete$4(this, i3, i4, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
