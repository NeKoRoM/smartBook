package com.kursx.smartbook.p211db.dao;

import com.kursx.smartbook.p211db.model.EnWord;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/InternalWordsDao;", "Lcom/kursx/smartbook/db/dao/WordsDao;", "", "id", "Lcom/kursx/smartbook/db/model/EnWord;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Lcom/kursx/smartbook/db/model/EnWord;", "", "a", "(I)V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface InternalWordsDao extends WordsDao {
    /* JADX INFO: renamed from: a */
    void mo101458a(int id);

    /* JADX INFO: renamed from: d */
    EnWord mo101459d(int id);
}
