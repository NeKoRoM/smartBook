package com.yandex.div.state.p351db;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/state/db/DivStateDao;", "", "Lcom/yandex/div/state/db/DivStateEntity;", "state", "", "a", "(Lcom/yandex/div/state/db/DivStateEntity;)V", "", "cardId", "c", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "div-states_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface DivStateDao {
    /* JADX INFO: renamed from: a */
    void mo124233a(DivStateEntity state);

    /* JADX INFO: renamed from: b */
    void mo124234b(String cardId);

    /* JADX INFO: renamed from: c */
    void mo124235c(String cardId);
}
