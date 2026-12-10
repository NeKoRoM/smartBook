package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/material3/TimePickerLayoutType;", "", "", "value", "c", "(I)I", "", "g", "(I)Ljava/lang/String;", "f", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
public final class TimePickerLayoutType {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f21722c = m13344c(0);

    /* JADX INFO: renamed from: d */
    private static final int f21723d = m13344c(1);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/material3/TimePickerLayoutType$Companion;", "", "<init>", "()V", "Landroidx/compose/material3/TimePickerLayoutType;", "Horizontal", "I", "a", "()I", "Vertical", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m13350a() {
            return TimePickerLayoutType.f21722c;
        }

        /* JADX INFO: renamed from: b */
        public final int m13351b() {
            return TimePickerLayoutType.f21723d;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m13344c(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m13345d(int i3, Object obj) {
        return (obj instanceof TimePickerLayoutType) && i3 == ((TimePickerLayoutType) obj).getValue();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m13346e(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: f */
    public static int m13347f(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: g */
    public static String m13348g(int i3) {
        if (m13346e(i3, f21722c)) {
            return "Horizontal";
        }
        return m13346e(i3, f21723d) ? "Vertical" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m13345d(this.value, obj);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public int hashCode() {
        return m13347f(this.value);
    }

    public String toString() {
        return m13348g(this.value);
    }
}
