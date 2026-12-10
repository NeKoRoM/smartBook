package androidx.compose.p005ui.input.pointer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0006J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerButtons;", "", "", "Landroidx/compose/ui/input/pointer/NativePointerButtons;", "packedValue", "a", "(I)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Ljava/lang/String;", "c", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/Object;)Z", "I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class PointerButtons {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int packedValue;

    /* JADX INFO: renamed from: a */
    public static int m19310a(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m19311b(int i3, Object obj) {
        return (obj instanceof PointerButtons) && i3 == ((PointerButtons) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: c */
    public static int m19312c(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public static String m19313d(int i3) {
        return "PointerButtons(packedValue=" + i3 + ')';
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final /* synthetic */ int getPackedValue() {
        return this.packedValue;
    }

    public boolean equals(Object obj) {
        return m19311b(this.packedValue, obj);
    }

    public int hashCode() {
        return m19312c(this.packedValue);
    }

    public String toString() {
        return m19313d(this.packedValue);
    }
}
