package com.kursx.smartbook.database.dao;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0007\u0010\u0005J\u001a\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\f\u0010\u0005J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\u000e\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\u000f\u0010\u000bJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H¦@¢\u0006\u0004\b\u0010\u0010\u0005J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0011\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\rH¦@¢\u0006\u0004\b\u0012\u0010\u0005J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0015\u0010\u0016JX\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH¦@¢\u0006\u0004\b\u001f\u0010 JP\u0010!\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH¦@¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/BookStatisticsDao;", "", "", "Ltables/Book_statistics;", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "filename", "i", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "", "f", "e", "g", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "id", "h", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "time", "readWords", NotificationCompat.CATEGORY_PROGRESS, "grade", "clicks", "", "finished", "sent", CampaignEx.JSON_KEY_AD_K, "(JLjava/lang/String;IIIIIZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(Ljava/lang/String;IIIIIZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface BookStatisticsDao {
    /* JADX INFO: renamed from: b */
    Object mo101136b(Continuation continuation);

    /* JADX INFO: renamed from: c */
    Object mo101137c(Continuation continuation);

    /* JADX INFO: renamed from: d */
    Object mo101138d(Continuation continuation);

    /* JADX INFO: renamed from: e */
    Object mo101139e(String str, Continuation continuation);

    /* JADX INFO: renamed from: f */
    Object mo101140f(String str, Continuation continuation);

    /* JADX INFO: renamed from: g */
    Object mo101141g(Continuation continuation);

    /* JADX INFO: renamed from: h */
    Object mo101142h(long j3, Continuation continuation);

    /* JADX INFO: renamed from: i */
    Object mo101143i(String str, Continuation continuation);

    /* JADX INFO: renamed from: j */
    Object mo101144j(Continuation continuation);

    /* JADX INFO: renamed from: k */
    Object mo101145k(long j3, String str, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, Continuation continuation);

    /* JADX INFO: renamed from: l */
    Object mo101146l(String str, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, Continuation continuation);

    /* JADX INFO: renamed from: m */
    Object mo101147m(Continuation continuation);
}
