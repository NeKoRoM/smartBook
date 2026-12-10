package com.kursx.smartbook.database.dao;

import androidx.core.app.NotificationCompat;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000bJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u0012\u0010\u000bJ\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0014\u0010\u0011J\u0018\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0015\u0010\u0011J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\bH\u0096@¢\u0006\u0004\b\u0016\u0010\u000bJ\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u0017\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0018\u0010\u000bJP\u0010\"\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0096@¢\u0006\u0004\b\"\u0010#JX\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0096@¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020\u00132\u0006\u0010$\u001a\u00020!H\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+¨\u0006,"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/DelightBookStatisticsDao;", "Lcom/kursx/smartbook/database/dao/BookStatisticsDao;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "database", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lcom/kursx/smartbook/database/SmartBookDatabase;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "Ltables/Book_statistics;", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "filename", "i", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "", "f", "e", "g", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "time", "readWords", NotificationCompat.CATEGORY_PROGRESS, "grade", "clicks", "", "finished", "sent", "", "l", "(Ljava/lang/String;IIIIIZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", CampaignEx.JSON_KEY_AD_K, "(JLjava/lang/String;IIIIIZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lkotlinx/coroutines/CoroutineDispatcher;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DelightBookStatisticsDao implements BookStatisticsDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SmartBookDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineDispatcher ioDispatcher;

    public DelightBookStatisticsDao(SmartBookDatabase database, CoroutineDispatcher ioDispatcher) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(ioDispatcher, "ioDispatcher");
        this.database = database;
        this.ioDispatcher = ioDispatcher;
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: b */
    public Object mo101136b(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$getAllTime$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: c */
    public Object mo101137c(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$getFinishedBooks$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: d */
    public Object mo101138d(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$deleteAll$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: e */
    public Object mo101139e(String str, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$decrementReadWords$2(this, str, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: f */
    public Object mo101140f(String str, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$finishBook$2(this, str, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: g */
    public Object mo101141g(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$getFinishedBooksFileNames$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: h */
    public Object mo101142h(long j3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$delete$2(this, j3, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: i */
    public Object mo101143i(String str, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$getStatistics$2(this, str, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: j */
    public Object mo101144j(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$getAll$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: k */
    public Object mo101145k(long j3, String str, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$update$2(this, i3, i4, i5, i6, i7, z2, z3, str, j3, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: l */
    public Object mo101146l(String str, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$insert$2(this, str, i3, i4, i5, i6, i7, z2, z3, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.BookStatisticsDao
    /* JADX INFO: renamed from: m */
    public Object mo101147m(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightBookStatisticsDao$getStatisticsForSending$2(this, null), continuation);
    }
}
