package com.kursx.smartbook.database.dao;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\t\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H¦@¢\u0006\u0004\b\t\u0010\u0007J \u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H¦@¢\u0006\u0004\b\n\u0010\u0007J\"\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H¦@¢\u0006\u0004\b\f\u0010\u0007J \u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H¦@¢\u0006\u0004\b\r\u0010\u0007J#\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bH¦@¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/RecommendationsDao;", "", "", "word", "language", "", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "c", "Ltables/Recommendation;", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "minCount", "Lkotlinx/coroutines/flow/Flow;", "", "e", "(I)Lkotlinx/coroutines/flow/Flow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "a", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface RecommendationsDao {
    /* JADX INFO: renamed from: a */
    Object mo101208a(Continuation continuation);

    /* JADX INFO: renamed from: b */
    Object mo101209b(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: c */
    Object mo101210c(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: d */
    Object mo101211d(String str, int i3, Continuation continuation);

    /* JADX INFO: renamed from: e */
    Flow mo101212e(int minCount);

    /* JADX INFO: renamed from: f */
    Object mo101213f(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: g */
    Object mo101214g(Continuation continuation);

    /* JADX INFO: renamed from: h */
    Object mo101215h(Continuation continuation);

    /* JADX INFO: renamed from: i */
    Object mo101216i(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: j */
    Object mo101217j(String str, String str2, Continuation continuation);
}
