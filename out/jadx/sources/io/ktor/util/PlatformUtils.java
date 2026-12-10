package io.ktor.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0014\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/util/PlatformUtils;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "a", "()Z", "IS_BROWSER", "c", "getIS_JVM", "IS_JVM", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "IS_NATIVE", "e", "getIS_DEVELOPMENT_MODE", "IS_DEVELOPMENT_MODE", "f", "getIS_NEW_MM_ENABLED", "IS_NEW_MM_ENABLED", "ktor-utils"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PlatformUtils {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final boolean IS_BROWSER = false;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final boolean IS_NATIVE = false;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final boolean IS_DEVELOPMENT_MODE;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final boolean IS_NEW_MM_ENABLED;

    /* JADX INFO: renamed from: a */
    public static final PlatformUtils f169227a = new PlatformUtils();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final boolean IS_JVM = true;

    static {
        String property = System.getProperty("io.ktor.development");
        boolean z2 = false;
        if (property != null && Boolean.parseBoolean(property)) {
            z2 = true;
        }
        IS_DEVELOPMENT_MODE = z2;
        IS_NEW_MM_ENABLED = true;
    }

    private PlatformUtils() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m148138a() {
        return IS_BROWSER;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m148139b() {
        return IS_NATIVE;
    }
}
