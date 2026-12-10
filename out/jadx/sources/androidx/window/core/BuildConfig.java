package androidx.window.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Landroidx/window/core/BuildConfig;", "", "<init>", "()V", "Landroidx/window/core/SpecificationComputer$VerificationMode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/window/core/SpecificationComputer$VerificationMode;", "a", "()Landroidx/window/core/SpecificationComputer$VerificationMode;", "verificationMode", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public final class BuildConfig {

    /* JADX INFO: renamed from: a */
    public static final BuildConfig f48463a = new BuildConfig();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final SpecificationComputer.VerificationMode verificationMode = SpecificationComputer.VerificationMode.QUIET;

    private BuildConfig() {
    }

    /* JADX INFO: renamed from: a */
    public final SpecificationComputer.VerificationMode m41655a() {
        return verificationMode;
    }
}
