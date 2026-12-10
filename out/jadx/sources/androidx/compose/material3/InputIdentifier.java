package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/material3/InputIdentifier;", "", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)I", "", "h", "(I)Ljava/lang/String;", "g", "other", "", "e", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class InputIdentifier {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f18296c = m11918d(0);

    /* JADX INFO: renamed from: d */
    private static final int f18297d = m11918d(1);

    /* JADX INFO: renamed from: e */
    private static final int f18298e = m11918d(2);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/compose/material3/InputIdentifier$Companion;", "", "<init>", "()V", "Landroidx/compose/material3/InputIdentifier;", "SingleDateInput", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "StartDateInput", "c", "EndDateInput", "a", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m11924a() {
            return InputIdentifier.f18298e;
        }

        /* JADX INFO: renamed from: b */
        public final int m11925b() {
            return InputIdentifier.f18296c;
        }

        /* JADX INFO: renamed from: c */
        public final int m11926c() {
            return InputIdentifier.f18297d;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m11918d(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m11919e(int i3, Object obj) {
        return (obj instanceof InputIdentifier) && i3 == ((InputIdentifier) obj).getValue();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m11920f(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: g */
    public static int m11921g(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: h */
    public static String m11922h(int i3) {
        if (m11920f(i3, f18296c)) {
            return "SingleDateInput";
        }
        if (m11920f(i3, f18297d)) {
            return "StartDateInput";
        }
        return m11920f(i3, f18298e) ? "EndDateInput" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m11919e(this.value, obj);
    }

    public int hashCode() {
        return m11921g(this.value);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m11922h(this.value);
    }
}
