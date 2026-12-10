package com.kursx.smartbook.common;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/common/Constants;", "", "<init>", "()V", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "a", "()Ljava/util/List;", "mostPopularLanguages", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Constants {

    /* JADX INFO: renamed from: a */
    public static final Constants f107059a = new Constants();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final List mostPopularLanguages = CollectionsKt.m151045q("en", "ru", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "es", "fr", "ar", "it", "tr", "ja", "zh");

    private Constants() {
    }

    /* JADX INFO: renamed from: a */
    public final List m101028a() {
        return mostPopularLanguages;
    }
}
