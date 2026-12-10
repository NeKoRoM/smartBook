package androidx.compose.p005ui.input.pointer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0006J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "", "", "Landroidx/compose/ui/input/pointer/NativePointerKeyboardModifiers;", "packedValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "", "e", "(I)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "other", "", "c", "(ILjava/lang/Object;)Z", "a", "I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class PointerKeyboardModifiers {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int packedValue;

    private /* synthetic */ PointerKeyboardModifiers(int i3) {
        this.packedValue = i3;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ PointerKeyboardModifiers m19462a(int i3) {
        return new PointerKeyboardModifiers(i3);
    }

    /* JADX INFO: renamed from: b */
    public static int m19463b(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19464c(int i3, Object obj) {
        return (obj instanceof PointerKeyboardModifiers) && i3 == ((PointerKeyboardModifiers) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: d */
    public static int m19465d(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: e */
    public static String m19466e(int i3) {
        return "PointerKeyboardModifiers(packedValue=" + i3 + ')';
    }

    public boolean equals(Object obj) {
        return m19464c(this.packedValue, obj);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final /* synthetic */ int getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m19465d(this.packedValue);
    }

    public String toString() {
        return m19466e(this.packedValue);
    }
}
