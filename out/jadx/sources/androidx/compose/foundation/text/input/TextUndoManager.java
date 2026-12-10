package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.internal.undo.TextUndoOperation;
import androidx.compose.foundation.text.input.internal.undo.TextUndoOperationKt;
import androidx.compose.foundation.text.input.internal.undo.UndoManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001#B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R/\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0012R\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\"\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006$"}, m150671d2 = {"Landroidx/compose/foundation/text/input/TextUndoManager;", "", "Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;", "initialStagingUndo", "Landroidx/compose/foundation/text/input/internal/undo/UndoManager;", "undoManager", "<init>", "(Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;Landroidx/compose/foundation/text/input/internal/undo/UndoManager;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "Landroidx/compose/foundation/text/input/TextFieldState;", "state", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/foundation/text/input/TextFieldState;)V", "i", "op", "h", "(Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;)V", "c", "a", "Landroidx/compose/foundation/text/input/internal/undo/UndoManager;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableState;", "g", "()Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;", "j", "stagingUndo", "", "f", "()Z", "canUndo", "e", "canRedo", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextUndoManager {

    /* JADX INFO: renamed from: d */
    public static final int f10605d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final UndoManager undoManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState stagingUndo;

    public TextUndoManager(TextUndoOperation textUndoOperation, UndoManager undoManager) {
        this.undoManager = undoManager;
        this.stagingUndo = SnapshotStateKt__SnapshotStateKt.m15856e(textUndoOperation, null, 2, null);
    }

    public /* synthetic */ TextUndoManager(TextUndoOperation textUndoOperation, UndoManager undoManager, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : textUndoOperation, (i3 & 2) != 0 ? new UndoManager(null, null, 100, 3, null) : undoManager);
    }

    /* JADX INFO: renamed from: d */
    private final void m7531d() {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.mo16628h() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            TextUndoOperation textUndoOperationM7532g = m7532g();
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            if (textUndoOperationM7532g != null) {
                this.undoManager.m8362h(textUndoOperationM7532g);
            }
            m7533j(null);
        } catch (Throwable th) {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final TextUndoOperation m7532g() {
        return (TextUndoOperation) this.stagingUndo.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final void m7533j(TextUndoOperation textUndoOperation) {
        this.stagingUndo.setValue(textUndoOperation);
    }

    /* JADX INFO: renamed from: c */
    public final void m7534c() {
        m7533j(null);
        this.undoManager.m8358d();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7535e() {
        return this.undoManager.m8359e() && m7532g() == null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7536f() {
        return this.undoManager.m8360f() || m7532g() != null;
    }

    /* JADX INFO: renamed from: h */
    public final void m7537h(TextUndoOperation op) {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.mo16628h() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            TextUndoOperation textUndoOperationM7532g = m7532g();
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            if (textUndoOperationM7532g == null) {
                m7533j(op);
                return;
            }
            TextUndoOperation textUndoOperationM7545b = TextUndoManagerKt.m7545b(textUndoOperationM7532g, op);
            if (textUndoOperationM7545b != null) {
                m7533j(textUndoOperationM7545b);
            } else {
                m7531d();
                m7533j(op);
            }
        } catch (Throwable th) {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7538i(TextFieldState state) {
        if (m7535e()) {
            TextUndoOperationKt.m8353a(state, (TextUndoOperation) this.undoManager.m8363i());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7539k(TextFieldState state) {
        if (m7536f()) {
            m7531d();
            TextUndoOperationKt.m8354b(state, (TextUndoOperation) this.undoManager.m8364j());
        }
    }
}
