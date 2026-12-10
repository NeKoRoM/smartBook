package com.kursx.smartbook.database.dao;

import app.cash.sqldelight.coroutines.FlowQuery;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.kursx.smartbook.entities.Direction;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u000eJ \u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0010\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0014\u0010\u0012J#\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b\u001e\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/DelightKnownWordsDao;", "Lcom/kursx/smartbook/database/dao/KnownWordsDao;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "database", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lcom/kursx/smartbook/database/SmartBookDatabase;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "word", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "g", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "j", "c", "(Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "Lkotlinx/coroutines/flow/Flow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/entities/Direction;)Lkotlinx/coroutines/flow/Flow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "h", "(Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lkotlinx/coroutines/CoroutineDispatcher;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DelightKnownWordsDao implements KnownWordsDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SmartBookDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineDispatcher ioDispatcher;

    public DelightKnownWordsDao(SmartBookDatabase database, CoroutineDispatcher ioDispatcher) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(ioDispatcher, "ioDispatcher");
        this.database = database;
        this.ioDispatcher = ioDispatcher;
    }

    @Override // com.kursx.smartbook.database.dao.KnownWordsDao
    /* JADX INFO: renamed from: a */
    public Object mo101163a(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightKnownWordsDao$count$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.KnownWordsDao
    /* JADX INFO: renamed from: b */
    public Object mo101164b(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightKnownWordsDao$directions$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.KnownWordsDao
    /* JADX INFO: renamed from: c */
    public Object mo101165c(Direction direction, Continuation continuation) {
        Object objM167670M = this.database.getKnownWordsQueries().m167670M(direction.getValue(), continuation);
        return objM167670M == IntrinsicsKt.m151432f() ? objM167670M : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.KnownWordsDao
    /* JADX INFO: renamed from: d */
    public Flow mo101166d(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return FlowQuery.m42622a(FlowQuery.m42623b(this.database.getKnownWordsQueries().m167675Z(direction.getValue())), this.ioDispatcher);
    }

    @Override // com.kursx.smartbook.database.dao.KnownWordsDao
    /* JADX INFO: renamed from: f */
    public Object mo101167f(Direction direction, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightKnownWordsDao$words$2(this, direction, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.KnownWordsDao
    /* JADX INFO: renamed from: g */
    public Object mo101168g(String str, Direction direction, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightKnownWordsDao$insert$2(this, str, direction, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.KnownWordsDao
    /* JADX INFO: renamed from: h */
    public Object mo101169h(Direction direction, String str, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightKnownWordsDao$contains$2(this, direction, str, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.KnownWordsDao
    /* JADX INFO: renamed from: i */
    public Object mo101170i(String str, Direction direction, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightKnownWordsDao$insertAbort$2(this, str, direction, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.KnownWordsDao
    /* JADX INFO: renamed from: j */
    public Object mo101171j(String str, Direction direction, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightKnownWordsDao$delete$2(this, str, direction, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
