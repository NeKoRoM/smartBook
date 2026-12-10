package androidx.compose.p005ui.graphics;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes11.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \f2\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/graphics/StampedPathEffectStyle;", "", "", "value", "a", "(I)I", "", "e", "(I)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/Object;)Z", "I", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class StampedPathEffectStyle {

    /* JADX INFO: renamed from: c */
    private static final int f26712c = m18160a(0);

    /* JADX INFO: renamed from: d */
    private static final int f26713d = m18160a(1);

    /* JADX INFO: renamed from: e */
    private static final int f26714e = m18160a(2);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: renamed from: a */
    public static int m18160a(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18161b(int i3, Object obj) {
        return (obj instanceof StampedPathEffectStyle) && i3 == ((StampedPathEffectStyle) obj).getValue();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m18162c(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: d */
    public static int m18163d(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: e */
    public static String m18164e(int i3) {
        if (m18162c(i3, f26712c)) {
            return "Translate";
        }
        if (m18162c(i3, f26713d)) {
            return "Rotate";
        }
        return m18162c(i3, f26714e) ? "Morph" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m18161b(this.value, obj);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public int hashCode() {
        return m18163d(this.value);
    }

    public String toString() {
        return m18164e(this.value);
    }
}
