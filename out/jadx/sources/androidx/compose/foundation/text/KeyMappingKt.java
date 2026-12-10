package androidx.compose.foundation.text;

import androidx.compose.p005ui.input.key.Key;
import androidx.compose.p005ui.input.key.KeyEvent;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\n\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/input/key/KeyEvent;", "", "shortcutModifier", "Landroidx/compose/foundation/text/KeyMapping;", "a", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/KeyMapping;", "Landroidx/compose/foundation/text/KeyMapping;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/foundation/text/KeyMapping;", "defaultKeyMapping", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class KeyMappingKt {

    /* JADX INFO: renamed from: a */
    private static final KeyMapping f10210a;

    static {
        final KeyMapping keyMappingM7092a = m7092a(new PropertyReference1Impl() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(KeyEvent_androidKt.m19209e(((KeyEvent) obj).getNativeKeyEvent()));
            }
        });
        f10210a = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$2$1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: a */
            public KeyCommand mo7091a(android.view.KeyEvent event) {
                KeyCommand keyCommand = null;
                if (KeyEvent_androidKt.m19210f(event) && KeyEvent_androidKt.m19209e(event)) {
                    long jM19205a = KeyEvent_androidKt.m19205a(event);
                    MappedKeys mappedKeys = MappedKeys.f10289a;
                    if (Key.m19171p(jM19205a, mappedKeys.m7186i())) {
                        keyCommand = KeyCommand.SELECT_LEFT_WORD;
                    } else if (Key.m19171p(jM19205a, mappedKeys.m7187j())) {
                        keyCommand = KeyCommand.SELECT_RIGHT_WORD;
                    } else if (Key.m19171p(jM19205a, mappedKeys.m7188k())) {
                        keyCommand = KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (Key.m19171p(jM19205a, mappedKeys.m7185h())) {
                        keyCommand = KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (KeyEvent_androidKt.m19209e(event)) {
                    long jM19205a2 = KeyEvent_androidKt.m19205a(event);
                    MappedKeys mappedKeys2 = MappedKeys.f10289a;
                    if (Key.m19171p(jM19205a2, mappedKeys2.m7186i())) {
                        keyCommand = KeyCommand.LEFT_WORD;
                    } else if (Key.m19171p(jM19205a2, mappedKeys2.m7187j())) {
                        keyCommand = KeyCommand.RIGHT_WORD;
                    } else if (Key.m19171p(jM19205a2, mappedKeys2.m7188k())) {
                        keyCommand = KeyCommand.PREV_PARAGRAPH;
                    } else if (Key.m19171p(jM19205a2, mappedKeys2.m7185h())) {
                        keyCommand = KeyCommand.NEXT_PARAGRAPH;
                    } else if (Key.m19171p(jM19205a2, mappedKeys2.m7190m())) {
                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                    } else if (Key.m19171p(jM19205a2, mappedKeys2.m7184g())) {
                        keyCommand = KeyCommand.DELETE_NEXT_WORD;
                    } else if (Key.m19171p(jM19205a2, mappedKeys2.m7180c())) {
                        keyCommand = KeyCommand.DELETE_PREV_WORD;
                    } else if (Key.m19171p(jM19205a2, mappedKeys2.m7179b())) {
                        keyCommand = KeyCommand.DESELECT;
                    }
                } else if (KeyEvent_androidKt.m19210f(event)) {
                    long jM19205a3 = KeyEvent_androidKt.m19205a(event);
                    MappedKeys mappedKeys3 = MappedKeys.f10289a;
                    if (Key.m19171p(jM19205a3, mappedKeys3.m7193p())) {
                        keyCommand = KeyCommand.SELECT_LINE_LEFT;
                    } else if (Key.m19171p(jM19205a3, mappedKeys3.m7192o())) {
                        keyCommand = KeyCommand.SELECT_LINE_RIGHT;
                    }
                } else if (KeyEvent_androidKt.m19208d(event)) {
                    long jM19205a4 = KeyEvent_androidKt.m19205a(event);
                    MappedKeys mappedKeys4 = MappedKeys.f10289a;
                    if (Key.m19171p(jM19205a4, mappedKeys4.m7180c())) {
                        keyCommand = KeyCommand.DELETE_FROM_LINE_START;
                    } else if (Key.m19171p(jM19205a4, mappedKeys4.m7184g())) {
                        keyCommand = KeyCommand.DELETE_TO_LINE_END;
                    }
                }
                return keyCommand == null ? keyMappingM7092a.mo7091a(event) : keyCommand;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static final KeyMapping m7092a(final Function1 function1) {
        return new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$commonKeyMapping$1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: a */
            public KeyCommand mo7091a(android.view.KeyEvent event) {
                if (((Boolean) function1.invoke(KeyEvent.m19187a(event))).booleanValue() && KeyEvent_androidKt.m19210f(event)) {
                    if (Key.m19171p(KeyEvent_androidKt.m19205a(event), MappedKeys.f10289a.m7201x())) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (((Boolean) function1.invoke(KeyEvent.m19187a(event))).booleanValue()) {
                    long jM19205a = KeyEvent_androidKt.m19205a(event);
                    MappedKeys mappedKeys = MappedKeys.f10289a;
                    if (Key.m19171p(jM19205a, mappedKeys.m7181d()) ? true : Key.m19171p(jM19205a, mappedKeys.m7191n())) {
                        return KeyCommand.COPY;
                    }
                    if (Key.m19171p(jM19205a, mappedKeys.m7198u())) {
                        return KeyCommand.PASTE;
                    }
                    if (Key.m19171p(jM19205a, mappedKeys.m7199v())) {
                        return KeyCommand.CUT;
                    }
                    if (Key.m19171p(jM19205a, mappedKeys.m7178a())) {
                        return KeyCommand.SELECT_ALL;
                    }
                    if (Key.m19171p(jM19205a, mappedKeys.m7200w())) {
                        return KeyCommand.REDO;
                    }
                    if (Key.m19171p(jM19205a, mappedKeys.m7201x())) {
                        return KeyCommand.UNDO;
                    }
                    return null;
                }
                if (KeyEvent_androidKt.m19209e(event)) {
                    return null;
                }
                if (KeyEvent_androidKt.m19210f(event)) {
                    long jM19205a2 = KeyEvent_androidKt.m19205a(event);
                    MappedKeys mappedKeys2 = MappedKeys.f10289a;
                    if (Key.m19171p(jM19205a2, mappedKeys2.m7186i())) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (Key.m19171p(jM19205a2, mappedKeys2.m7187j())) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (Key.m19171p(jM19205a2, mappedKeys2.m7188k())) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (Key.m19171p(jM19205a2, mappedKeys2.m7185h())) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (Key.m19171p(jM19205a2, mappedKeys2.m7195r())) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (Key.m19171p(jM19205a2, mappedKeys2.m7194q())) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (Key.m19171p(jM19205a2, mappedKeys2.m7193p())) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (Key.m19171p(jM19205a2, mappedKeys2.m7192o())) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (Key.m19171p(jM19205a2, mappedKeys2.m7191n())) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                long jM19205a3 = KeyEvent_androidKt.m19205a(event);
                MappedKeys mappedKeys3 = MappedKeys.f10289a;
                if (Key.m19171p(jM19205a3, mappedKeys3.m7186i())) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7187j())) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7188k())) {
                    return KeyCommand.UP;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7185h())) {
                    return KeyCommand.DOWN;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7195r())) {
                    return KeyCommand.PAGE_UP;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7194q())) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7193p())) {
                    return KeyCommand.LINE_START;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7192o())) {
                    return KeyCommand.LINE_END;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7189l())) {
                    return KeyCommand.NEW_LINE;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7180c())) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7184g())) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7196s())) {
                    return KeyCommand.PASTE;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7183f())) {
                    return KeyCommand.CUT;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7182e())) {
                    return KeyCommand.COPY;
                }
                if (Key.m19171p(jM19205a3, mappedKeys3.m7197t())) {
                    return KeyCommand.TAB;
                }
                return null;
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static final KeyMapping m7093b() {
        return f10210a;
    }
}
