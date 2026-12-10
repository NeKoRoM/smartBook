package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import androidx.compose.p005ui.input.key.Key_androidKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001e\u0010\u0007\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0018\u0010\u000b\u001a\u00020\u0006*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", "Landroidx/compose/ui/input/key/KeyEvent;", "", "keyCode", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/KeyEvent;I)Z", "c", "(Landroid/view/KeyEvent;)Z", "isFromSoftKeyboard", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextFieldKeyEventHandler_androidKt {
    /* JADX INFO: renamed from: b */
    public static final TextFieldKeyEventHandler m7959b() {
        return new AndroidTextFieldKeyEventHandler();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m7960c(KeyEvent keyEvent) {
        return (keyEvent.getFlags() & 2) == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m7961d(KeyEvent keyEvent, int i3) {
        return Key_androidKt.m19218b(KeyEvent_androidKt.m19205a(keyEvent)) == i3;
    }
}
