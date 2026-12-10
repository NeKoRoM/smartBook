package androidx.compose.p005ui.input.pointer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0007\u001a\u00020\u0004*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0015\u0010\t\u001a\u00020\u0004*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006*\f\b\u0000\u0010\u000b\"\u00020\n2\u00020\n*\f\b\u0000\u0010\f\"\u00020\n2\u00020\n¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "a", "()I", "Landroidx/compose/ui/input/pointer/PointerButtons;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", "isPrimaryPressed", "c", "isSecondaryPressed", "", "NativePointerButtons", "NativePointerKeyboardModifiers", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PointerEvent_androidKt {
    /* JADX INFO: renamed from: a */
    public static final int m19354a() {
        return PointerKeyboardModifiers.m19463b(0);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m19355b(int i3) {
        return (i3 & 33) != 0;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m19356c(int i3) {
        return (i3 & 66) != 0;
    }
}
