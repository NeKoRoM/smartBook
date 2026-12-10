package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.p005ui.input.key.Key;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/foundation/text/KeyMapping;", "a", "Landroidx/compose/foundation/text/KeyMapping;", "()Landroidx/compose/foundation/text/KeyMapping;", "platformDefaultKeyMapping", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class KeyMapping_androidKt {

    /* JADX INFO: renamed from: a */
    private static final KeyMapping f10214a = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMapping_androidKt$platformDefaultKeyMapping$1
        @Override // androidx.compose.foundation.text.KeyMapping
        /* JADX INFO: renamed from: a */
        public KeyCommand mo7091a(KeyEvent event) {
            KeyCommand keyCommand = null;
            if (KeyEvent_androidKt.m19210f(event) && KeyEvent_androidKt.m19208d(event)) {
                long jM19205a = KeyEvent_androidKt.m19205a(event);
                MappedKeys mappedKeys = MappedKeys.f10289a;
                if (Key.m19171p(jM19205a, mappedKeys.m7186i())) {
                    keyCommand = KeyCommand.SELECT_LINE_LEFT;
                } else if (Key.m19171p(jM19205a, mappedKeys.m7187j())) {
                    keyCommand = KeyCommand.SELECT_LINE_RIGHT;
                } else if (Key.m19171p(jM19205a, mappedKeys.m7188k())) {
                    keyCommand = KeyCommand.SELECT_HOME;
                } else if (Key.m19171p(jM19205a, mappedKeys.m7185h())) {
                    keyCommand = KeyCommand.SELECT_END;
                }
            } else if (KeyEvent_androidKt.m19208d(event)) {
                long jM19205a2 = KeyEvent_androidKt.m19205a(event);
                MappedKeys mappedKeys2 = MappedKeys.f10289a;
                if (Key.m19171p(jM19205a2, mappedKeys2.m7186i())) {
                    keyCommand = KeyCommand.LINE_LEFT;
                } else if (Key.m19171p(jM19205a2, mappedKeys2.m7187j())) {
                    keyCommand = KeyCommand.LINE_RIGHT;
                } else if (Key.m19171p(jM19205a2, mappedKeys2.m7188k())) {
                    keyCommand = KeyCommand.HOME;
                } else if (Key.m19171p(jM19205a2, mappedKeys2.m7185h())) {
                    keyCommand = KeyCommand.END;
                }
            }
            return keyCommand == null ? KeyMappingKt.m7093b().mo7091a(event) : keyCommand;
        }
    };

    /* JADX INFO: renamed from: a */
    public static final KeyMapping m7094a() {
        return f10214a;
    }
}
