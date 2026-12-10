package androidx.compose.foundation;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\u00020\u00158\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/foundation/MarqueeDefaults;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getIterations", "()I", "getIterations$annotations", "Iterations", "c", "getRepeatDelayMillis", "getRepeatDelayMillis$annotations", "RepeatDelayMillis", "Landroidx/compose/foundation/MarqueeSpacing;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/MarqueeSpacing;", "getSpacing", "()Landroidx/compose/foundation/MarqueeSpacing;", "Spacing", "Landroidx/compose/ui/unit/Dp;", "e", "F", "getVelocity-D9Ej5fM", "()F", "Velocity", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MarqueeDefaults {

    /* JADX INFO: renamed from: a */
    public static final MarqueeDefaults f5902a = new MarqueeDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final int Iterations = 3;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final int RepeatDelayMillis = 1200;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final MarqueeSpacing Spacing = MarqueeSpacing.INSTANCE.m4170b(0.33333334f);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float Velocity = C1840Dp.m23553h(30);

    private MarqueeDefaults() {
    }
}
