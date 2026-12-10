package com.kursx.smartbook.server;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/server/FirebaseToken;", "", "<init>", "()V", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)V", "token", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FirebaseToken {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String token;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: b */
    public final void m106060b(String str) {
        this.token = str;
    }
}
