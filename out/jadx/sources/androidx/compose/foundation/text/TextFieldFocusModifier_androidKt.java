package androidx.compose.foundation.text;

import android.view.InputDevice;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusDirection;
import androidx.compose.p005ui.focus.FocusManager;
import androidx.compose.p005ui.input.key.KeyEvent;
import androidx.compose.p005ui.input.key.KeyEventType;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import androidx.compose.p005ui.input.key.KeyInputModifierKt;
import androidx.compose.p005ui.input.key.Key_androidKt;
import androidx.compose.p005ui.platform.SoftwareKeyboardController;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001e\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "state", "Landroidx/compose/ui/focus/FocusManager;", "focusManager", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/ui/focus/FocusManager;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/input/key/KeyEvent;", "", "keyCode", "", "c", "(Landroid/view/KeyEvent;I)Z", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextFieldFocusModifier_androidKt {
    /* JADX INFO: renamed from: b */
    public static final Modifier m7274b(Modifier modifier, final LegacyTextFieldState legacyTextFieldState, final FocusManager focusManager) {
        return KeyInputModifierKt.m19214b(modifier, new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.foundation.text.TextFieldFocusModifier_androidKt$interceptDPadAndMoveFocus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Boolean m7276b(android.view.KeyEvent keyEvent) {
                InputDevice device = keyEvent.getDevice();
                boolean zMo17235i = false;
                if (device != null && device.supportsSource(513) && !device.isVirtual() && KeyEventType.m19198f(KeyEvent_androidKt.m19206b(keyEvent), KeyEventType.INSTANCE.m19202a()) && keyEvent.getSource() != 257) {
                    if (TextFieldFocusModifier_androidKt.m7275c(keyEvent, 19)) {
                        zMo17235i = focusManager.mo17235i(FocusDirection.INSTANCE.m17212h());
                    } else if (TextFieldFocusModifier_androidKt.m7275c(keyEvent, 20)) {
                        zMo17235i = focusManager.mo17235i(FocusDirection.INSTANCE.m17205a());
                    } else if (TextFieldFocusModifier_androidKt.m7275c(keyEvent, 21)) {
                        zMo17235i = focusManager.mo17235i(FocusDirection.INSTANCE.m17208d());
                    } else if (TextFieldFocusModifier_androidKt.m7275c(keyEvent, 22)) {
                        zMo17235i = focusManager.mo17235i(FocusDirection.INSTANCE.m17211g());
                    } else if (TextFieldFocusModifier_androidKt.m7275c(keyEvent, 23)) {
                        SoftwareKeyboardController keyboardController = legacyTextFieldState.getKeyboardController();
                        if (keyboardController != null) {
                            keyboardController.show();
                        }
                        zMo17235i = true;
                    }
                }
                return Boolean.valueOf(zMo17235i);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m7276b(((KeyEvent) obj).getNativeKeyEvent());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final boolean m7275c(android.view.KeyEvent keyEvent, int i3) {
        return Key_androidKt.m19218b(KeyEvent_androidKt.m19205a(keyEvent)) == i3;
    }
}
