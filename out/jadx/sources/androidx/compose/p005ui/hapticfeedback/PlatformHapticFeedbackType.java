package androidx.compose.p005ui.hapticfeedback;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, m150671d2 = {"Landroidx/compose/ui/hapticfeedback/PlatformHapticFeedbackType;", "", "<init>", "()V", "Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "a", "()I", "LongPress", "c", "TextHandleMove", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PlatformHapticFeedbackType {

    /* JADX INFO: renamed from: a */
    public static final PlatformHapticFeedbackType f27425a = new PlatformHapticFeedbackType();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final int LongPress = HapticFeedbackType.m19129a(0);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final int TextHandleMove = HapticFeedbackType.m19129a(9);

    private PlatformHapticFeedbackType() {
    }

    /* JADX INFO: renamed from: a */
    public final int m19137a() {
        return LongPress;
    }

    /* JADX INFO: renamed from: b */
    public final int m19138b() {
        return TextHandleMove;
    }
}
