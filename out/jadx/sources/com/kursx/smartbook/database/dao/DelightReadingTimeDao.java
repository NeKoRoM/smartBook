package com.kursx.smartbook.database.dao;

import com.json.C13832nb;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\nJ@\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0017\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u001c\u0010\nJ\u0018\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001bJ \u0010\u001e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0004\b \u0010\u001bJ\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0012\u001a\u00020\bH\u0096@¢\u0006\u0004\b!\u0010\u001bJ\u001a\u0010#\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b#\u0010$J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010%\u001a\u00020\bH\u0096@¢\u0006\u0004\b&\u0010\u001bJ8\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bH\u0096@¢\u0006\u0004\b(\u0010)J8\u0010*\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0096@¢\u0006\u0004\b*\u0010)J\u0010\u0010+\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b+\u0010\nJ\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u0018H\u0096@¢\u0006\u0004\b,\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/DelightReadingTimeDao;", "Lcom/kursx/smartbook/database/dao/ReadingTimeDao;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "database", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lcom/kursx/smartbook/database/SmartBookDatabase;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "book", "translation", "", "seconds", "clicks", "date", "", "sent", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dateTo", "", "Ltables/Reading_time_v2;", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "l", "m", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "o", "id", "f", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "like", "c", "today", C13832nb.f102296q, "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "e", "h", "Lcom/kursx/smartbook/database/SmartBookDatabase;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CoroutineDispatcher;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DelightReadingTimeDao implements ReadingTimeDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SmartBookDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineDispatcher ioDispatcher;

    public DelightReadingTimeDao(SmartBookDatabase database, CoroutineDispatcher ioDispatcher) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(ioDispatcher, "ioDispatcher");
        this.database = database;
        this.ioDispatcher = ioDispatcher;
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: a */
    public Object mo101192a(String str, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$clicks$2(this, str, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: c */
    public Object mo101193c(String str, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$getByLike$2(this, str, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: d */
    public Object mo101194d(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$delete0date$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: e */
    public Object mo101195e(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$clearSynchronizedTime$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: f */
    public Object mo101196f(int i3, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$getDateForId$2(this, i3, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: g */
    public Object mo101197g(String str, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$getSynchronizationData$2(this, str, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: h */
    public Object mo101198h(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$getYearsWithData$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: i */
    public Object mo101199i(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$getAllTimeSeconds$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: j */
    public Object mo101200j(int i3, int i4, String str, String str2, String str3, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$updateTime$2(this, i3, i4, str2, str, str3, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: k */
    public Object mo101201k(Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$updatedAt$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: l */
    public Object mo101202l(String str, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$getBookTimeSecondsForBook$2(this, str, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: m */
    public Object mo101203m(String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$getBookTimeSeconds$2(this, str, str2, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: n */
    public Object mo101204n(int i3, int i4, String str, String str2, String str3, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$appendTime$2(this, i3, i4, str2, str, str3, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: o */
    public Object mo101205o(String str, Continuation continuation) {
        return BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$getByDate$2(this, str, null), continuation);
    }

    @Override // com.kursx.smartbook.database.dao.ReadingTimeDao
    /* JADX INFO: renamed from: p */
    public Object mo101206p(String str, String str2, int i3, int i4, String str3, boolean z2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.ioDispatcher, new DelightReadingTimeDao$insertOrAbort$2(this, i3, i4, z2, str, str2, str3, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
