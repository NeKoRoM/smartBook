package androidx.compose.p005ui.unit;

import androidx.compose.p005ui.util.MathHelpersKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a \u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\"\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a*\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u001e\u0010\u001a\u001a\u00020\u0016*\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018\"\u001e\u0010\u001f\u001a\u00020\u0004*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001c\"\u001e\u0010\u001f\u001a\u00020\u0004*\u00020 8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010#\u001a\u0004\b!\u0010\"\"\u001e\u0010\u001f\u001a\u00020\u0004*\u00020$8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010'\u001a\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, m150671d2 = {"", "value", "Landroidx/compose/ui/unit/TextUnitType;", "type", "Landroidx/compose/ui/unit/TextUnit;", "a", "(FJ)J", "", "unitType", "v", "i", "(JF)J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)V", "c", "(JJ)V", "start", "stop", "fraction", "h", "(JJF)J", "", "g", "(J)Z", "isUnspecified--R2X_6o$annotations", "isUnspecified", "e", "(F)J", "getSp$annotations", "(F)V", "sp", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(D)J", "(D)V", "", "f", "(I)J", "(I)V", "ui-unit_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextUnitKt {
    /* JADX INFO: renamed from: a */
    public static final long m23662a(float f3, long j3) {
        return m23670i(j3, f3);
    }

    /* JADX INFO: renamed from: b */
    public static final void m23663b(long j3) {
        if (m23668g(j3)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m23664c(long j3, long j4) {
        if (m23668g(j3) || m23668g(j4)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (TextUnitType.m23677g(TextUnit.m23656g(j3), TextUnit.m23656g(j4))) {
            return;
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) TextUnitType.m23679i(TextUnit.m23656g(j3))) + " and " + ((Object) TextUnitType.m23679i(TextUnit.m23656g(j4)))).toString());
    }

    /* JADX INFO: renamed from: d */
    public static final long m23665d(double d3) {
        return m23670i(4294967296L, (float) d3);
    }

    /* JADX INFO: renamed from: e */
    public static final long m23666e(float f3) {
        return m23670i(4294967296L, f3);
    }

    /* JADX INFO: renamed from: f */
    public static final long m23667f(int i3) {
        return m23670i(4294967296L, i3);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m23668g(long j3) {
        return TextUnit.m23655f(j3) == 0;
    }

    /* JADX INFO: renamed from: h */
    public static final long m23669h(long j3, long j4, float f3) {
        m23664c(j3, j4);
        return m23670i(TextUnit.m23655f(j3), MathHelpersKt.m23731b(TextUnit.m23657h(j3), TextUnit.m23657h(j4), f3));
    }

    /* JADX INFO: renamed from: i */
    public static final long m23670i(long j3, float f3) {
        return TextUnit.m23652c(j3 | (((long) Float.floatToIntBits(f3)) & 4294967295L));
    }
}
