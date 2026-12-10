package com.dynatrace.android.agent.crash;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;

/* JADX INFO: loaded from: classes11.dex */
public enum PlatformType {
    JAVA("a"),
    JAVA_SCRIPT("j"),
    XAMARIN("x"),
    DART(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D),
    CUSTOM("c");


    /* JADX INFO: renamed from: b */
    private final String f68747b;

    PlatformType(String str) {
        this.f68747b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m61305a() {
        return this.f68747b;
    }
}
