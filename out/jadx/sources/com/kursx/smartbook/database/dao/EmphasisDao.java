package com.kursx.smartbook.database.dao;

import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\b\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\n\u0010\u0006J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH¦@¢\u0006\u0004\b\f\u0010\rJ \u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/EmphasisDao;", "", "", "hash", "Ltables/Emphasis;", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C13371cr.f99728n, "", "e", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface EmphasisDao {
    /* JADX INFO: renamed from: b */
    Object mo101156b(String str, Continuation continuation);

    /* JADX INFO: renamed from: c */
    Object mo101157c(String str, Continuation continuation);

    /* JADX INFO: renamed from: d */
    Object mo101158d(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: e */
    Object mo101159e(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: f */
    Object mo101160f(String str, Continuation continuation);

    /* JADX INFO: renamed from: g */
    Object mo101161g(Continuation continuation);
}
