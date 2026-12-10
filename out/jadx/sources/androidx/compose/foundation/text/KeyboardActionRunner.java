package androidx.compose.foundation.text;

import androidx.compose.p005ui.focus.FocusDirection;
import androidx.compose.p005ui.focus.FocusManager;
import androidx.compose.p005ui.platform.SoftwareKeyboardController;
import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/foundation/text/KeyboardActionRunner;", "Landroidx/compose/foundation/text/KeyboardActionScope;", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "keyboardController", "<init>", "(Landroidx/compose/ui/platform/SoftwareKeyboardController;)V", "Landroidx/compose/ui/text/input/ImeAction;", "imeAction", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "a", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "Landroidx/compose/foundation/text/KeyboardActions;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/text/KeyboardActions;", "c", "()Landroidx/compose/foundation/text/KeyboardActions;", "f", "(Landroidx/compose/foundation/text/KeyboardActions;)V", "keyboardActions", "Landroidx/compose/ui/focus/FocusManager;", "Landroidx/compose/ui/focus/FocusManager;", "()Landroidx/compose/ui/focus/FocusManager;", "e", "(Landroidx/compose/ui/focus/FocusManager;)V", "focusManager", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class KeyboardActionRunner implements KeyboardActionScope {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SoftwareKeyboardController keyboardController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public KeyboardActions keyboardActions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public FocusManager focusManager;

    public KeyboardActionRunner(SoftwareKeyboardController softwareKeyboardController) {
        this.keyboardController = softwareKeyboardController;
    }

    /* JADX INFO: renamed from: a */
    public void m7095a(int imeAction) {
        ImeAction.Companion companion = ImeAction.INSTANCE;
        if (ImeAction.m23008m(imeAction, companion.m23015d())) {
            m7096b().mo17235i(FocusDirection.INSTANCE.m17209e());
            return;
        }
        if (ImeAction.m23008m(imeAction, companion.m23017f())) {
            m7096b().mo17235i(FocusDirection.INSTANCE.m17210f());
            return;
        }
        if (!ImeAction.m23008m(imeAction, companion.m23013b())) {
            if (ImeAction.m23008m(imeAction, companion.m23014c()) ? true : ImeAction.m23008m(imeAction, companion.m23018g()) ? true : ImeAction.m23008m(imeAction, companion.m23019h()) ? true : ImeAction.m23008m(imeAction, companion.m23012a())) {
                return;
            }
            ImeAction.m23008m(imeAction, companion.m23016e());
        } else {
            SoftwareKeyboardController softwareKeyboardController = this.keyboardController;
            if (softwareKeyboardController != null) {
                softwareKeyboardController.mo21211a();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final FocusManager m7096b() {
        FocusManager focusManager = this.focusManager;
        if (focusManager != null) {
            return focusManager;
        }
        Intrinsics.m151734B("focusManager");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final KeyboardActions m7097c() {
        KeyboardActions keyboardActions = this.keyboardActions;
        if (keyboardActions != null) {
            return keyboardActions;
        }
        Intrinsics.m151734B("keyboardActions");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m7098d(int imeAction) {
        Function1 onSend;
        ImeAction.Companion companion = ImeAction.INSTANCE;
        Unit unit = null;
        if (ImeAction.m23008m(imeAction, companion.m23013b())) {
            onSend = m7097c().getOnDone();
        } else if (ImeAction.m23008m(imeAction, companion.m23014c())) {
            onSend = m7097c().getOnGo();
        } else if (ImeAction.m23008m(imeAction, companion.m23015d())) {
            onSend = m7097c().getOnNext();
        } else if (ImeAction.m23008m(imeAction, companion.m23017f())) {
            onSend = m7097c().getOnPrevious();
        } else if (ImeAction.m23008m(imeAction, companion.m23018g())) {
            onSend = m7097c().getOnSearch();
        } else if (ImeAction.m23008m(imeAction, companion.m23019h())) {
            onSend = m7097c().getOnSend();
        } else {
            if (!(ImeAction.m23008m(imeAction, companion.m23012a()) ? true : ImeAction.m23008m(imeAction, companion.m23016e()))) {
                throw new IllegalStateException("invalid ImeAction");
            }
            onSend = null;
        }
        if (onSend != null) {
            onSend.invoke(this);
            unit = Unit.f175455a;
        }
        if (unit == null) {
            m7095a(imeAction);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7099e(FocusManager focusManager) {
        this.focusManager = focusManager;
    }

    /* JADX INFO: renamed from: f */
    public final void m7100f(KeyboardActions keyboardActions) {
        this.keyboardActions = keyboardActions;
    }
}
