package androidx.compose.material3.internal;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Landroidx/compose/material3/internal/BasicTooltipDefaults;", "", "<init>", "()V", "Landroidx/compose/foundation/MutatorMutex;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/MutatorMutex;", "a", "()Landroidx/compose/foundation/MutatorMutex;", "GlobalMutatorMutex", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class BasicTooltipDefaults {

    /* JADX INFO: renamed from: a */
    public static final BasicTooltipDefaults f22259a = new BasicTooltipDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final MutatorMutex GlobalMutatorMutex = new MutatorMutex();

    private BasicTooltipDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final MutatorMutex m13706a() {
        return GlobalMutatorMutex;
    }
}
