package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.p005ui.focus.FocusDirection;
import androidx.compose.p005ui.focus.FocusManager;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.text.input.ImeAction;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m150671d2 = {"androidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode$keyboardActionScope$1", "Landroidx/compose/foundation/text/KeyboardActionScope;", "Landroidx/compose/ui/text/input/ImeAction;", "imeAction", "", "a", "(I)V", "Landroidx/compose/ui/focus/FocusManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/ui/focus/FocusManager;", "focusManager", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextFieldDecoratorModifierNode$keyboardActionScope$1 implements KeyboardActionScope {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ TextFieldDecoratorModifierNode f10935a;

    TextFieldDecoratorModifierNode$keyboardActionScope$1(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        this.f10935a = textFieldDecoratorModifierNode;
    }

    /* JADX INFO: renamed from: b */
    private final FocusManager m7946b() {
        return (FocusManager) CompositionLocalConsumerModifierNodeKt.m19983a(this.f10935a, CompositionLocalsKt.m21160f());
    }

    /* JADX INFO: renamed from: a */
    public void m7947a(int imeAction) {
        ImeAction.Companion companion = ImeAction.INSTANCE;
        if (ImeAction.m23008m(imeAction, companion.m23015d())) {
            m7946b().mo17235i(FocusDirection.INSTANCE.m17209e());
        } else if (ImeAction.m23008m(imeAction, companion.m23017f())) {
            m7946b().mo17235i(FocusDirection.INSTANCE.m17210f());
        } else if (ImeAction.m23008m(imeAction, companion.m23013b())) {
            this.f10935a.m7921Y2().mo21211a();
        }
    }
}
