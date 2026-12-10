package androidx.compose.p005ui.platform;

import androidx.compose.p005ui.input.pointer.PointerEvent_androidKt;
import androidx.compose.p005ui.input.pointer.PointerKeyboardModifiers;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\n\"\u0004\b\u000b\u0010\fR0\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000e8W@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/ui/platform/WindowInfoImpl;", "Landroidx/compose/ui/platform/WindowInfo;", "<init>", "()V", "Landroidx/compose/runtime/MutableState;", "", "a", "Landroidx/compose/runtime/MutableState;", "_isWindowFocused", "value", "()Z", "c", "(Z)V", "isWindowFocused", "Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "getKeyboardModifiers-k7X9c1A", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "getKeyboardModifiers-k7X9c1A$annotations", "keyboardModifiers", "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class WindowInfoImpl implements WindowInfo {

    /* JADX INFO: renamed from: c */
    private static final MutableState f29330c = SnapshotStateKt__SnapshotStateKt.m15856e(PointerKeyboardModifiers.m19462a(PointerEvent_androidKt.m19354a()), null, 2, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableState _isWindowFocused = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);

    @Override // androidx.compose.p005ui.platform.WindowInfo
    /* JADX INFO: renamed from: a */
    public boolean mo21445a() {
        return ((Boolean) this._isWindowFocused.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public void m21446b(int i3) {
        f29330c.setValue(PointerKeyboardModifiers.m19462a(i3));
    }

    /* JADX INFO: renamed from: c */
    public void m21447c(boolean z2) {
        this._isWindowFocused.setValue(Boolean.valueOf(z2));
    }
}
