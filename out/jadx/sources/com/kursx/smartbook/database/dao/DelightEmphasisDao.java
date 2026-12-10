package com.kursx.smartbook.database.dao;

import com.json.C13371cr;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0010\u0010\fJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0015\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0019\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/DelightEmphasisDao;", "Lcom/kursx/smartbook/database/dao/EmphasisDao;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "database", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lcom/kursx/smartbook/database/SmartBookDatabase;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "hash", "Ltables/Emphasis;", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C13371cr.f99728n, "", "e", "a", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lkotlinx/coroutines/CoroutineDispatcher;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DelightEmphasisDao implements EmphasisDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SmartBookDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineDispatcher ioDispatcher;

    public DelightEmphasisDao(SmartBookDatabase database, CoroutineDispatcher ioDispatcher) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(ioDispatcher, "ioDispatcher");
        this.database = database;
        this.ioDispatcher = ioDispatcher;
    }

    @Override // com.kursx.smartbook.database.dao.EmphasisDao
    /* JADX INFO: renamed from: b */
    public Object mo101156b(String str, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightEmphasisDao$delete$2(this, str, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.EmphasisDao
    /* JADX INFO: renamed from: c */
    public Object mo101157c(String str, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightEmphasisDao$countOf$2(this, str, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.EmphasisDao
    /* JADX INFO: renamed from: d */
    public Object mo101158d(String str, String str2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightEmphasisDao$update$2(this, str, str2, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.EmphasisDao
    /* JADX INFO: renamed from: e */
    public Object mo101159e(String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightEmphasisDao$insert$2(this, str, str2, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.EmphasisDao
    /* JADX INFO: renamed from: f */
    public Object mo101160f(String str, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightEmphasisDao$get$2(this, str, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.EmphasisDao
    /* JADX INFO: renamed from: g */
    public Object mo101161g(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightEmphasisDao$getForEditing$2(this, null), continuation);
    }
}
