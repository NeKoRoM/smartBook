package com.google.firebase.sessions;

import android.util.Base64;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u0006\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Lcom/google/firebase/sessions/SessionDataStoreConfigs;", "", "<init>", "()V", "", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "PROCESS_NAME", "c", "a", "()Ljava/lang/String;", "SESSIONS_CONFIG_NAME", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "SETTINGS_CONFIG_NAME", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SessionDataStoreConfigs {

    /* JADX INFO: renamed from: a */
    public static final SessionDataStoreConfigs f92174a = new SessionDataStoreConfigs();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final String PROCESS_NAME;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final String SESSIONS_CONFIG_NAME;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final String SETTINGS_CONFIG_NAME;

    static {
        String strEncodeToString = Base64.encodeToString(StringsKt.m157978x(ProcessDetailsProvider.f92173a.m86708e()), 10);
        PROCESS_NAME = strEncodeToString;
        SESSIONS_CONFIG_NAME = "firebase_session_" + strEncodeToString + "_data";
        SETTINGS_CONFIG_NAME = "firebase_session_" + strEncodeToString + "_settings";
    }

    private SessionDataStoreConfigs() {
    }

    /* JADX INFO: renamed from: a */
    public final String m86709a() {
        return SESSIONS_CONFIG_NAME;
    }

    /* JADX INFO: renamed from: b */
    public final String m86710b() {
        return SETTINGS_CONFIG_NAME;
    }
}
