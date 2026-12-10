package com.arkivanov.essenty.backhandler;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/BackHandler;", "", "Lcom/arkivanov/essenty/backhandler/BackCallback;", "callback", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/arkivanov/essenty/backhandler/BackCallback;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/backhandler/BackCallback;)V", "e", "back-handler_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface BackHandler {
    /* JADX INFO: renamed from: b */
    void mo54649b(BackCallback callback);

    /* JADX INFO: renamed from: d */
    boolean mo54650d(BackCallback callback);

    /* JADX INFO: renamed from: e */
    void mo54651e(BackCallback callback);
}
