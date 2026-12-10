package androidx.compose.foundation.text.input.internal.undo;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001$B1\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010#\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/undo/UndoManager;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "initialUndoStack", "initialRedoStack", "", "capacity", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "undoableAction", "", "h", "(Ljava/lang/Object;)V", "j", "()Ljava/lang/Object;", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "a", "I", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "undoStack", "c", "redoStack", "", "f", "()Z", "canUndo", "e", "canRedo", "g", "()I", "size", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class UndoManager<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    public static final int f11331e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private SnapshotStateList undoStack;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private SnapshotStateList redoStack;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion;", "", "<init>", "()V", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UndoManager(List list, List list2, int i3) {
        this.capacity = i3;
        SnapshotStateList snapshotStateList = new SnapshotStateList();
        snapshotStateList.addAll(list);
        this.undoStack = snapshotStateList;
        SnapshotStateList snapshotStateList2 = new SnapshotStateList();
        snapshotStateList2.addAll(list2);
        this.redoStack = snapshotStateList2;
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive integer");
        }
        if (m8361g() <= i3) {
            return;
        }
        throw new IllegalArgumentException(("Initial list of undo and redo operations have a size=(" + m8361g() + ") greater than the given capacity=(" + i3 + ").").toString());
    }

    public /* synthetic */ UndoManager(List list, List list2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? CollectionsKt.m151042n() : list, (i4 & 2) != 0 ? CollectionsKt.m151042n() : list2, (i4 & 4) != 0 ? 100 : i3);
    }

    /* JADX INFO: renamed from: d */
    public final void m8358d() {
        this.undoStack.clear();
        this.redoStack.clear();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8359e() {
        return !this.redoStack.isEmpty();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m8360f() {
        return !this.undoStack.isEmpty();
    }

    /* JADX INFO: renamed from: g */
    public final int m8361g() {
        return this.undoStack.size() + this.redoStack.size();
    }

    /* JADX INFO: renamed from: h */
    public final void m8362h(Object undoableAction) {
        this.redoStack.clear();
        while (m8361g() > this.capacity - 1) {
            CollectionsKt.m151069N(this.undoStack);
        }
        this.undoStack.add(undoableAction);
    }

    /* JADX INFO: renamed from: i */
    public final Object m8363i() {
        if (!m8359e()) {
            throw new IllegalStateException("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
        }
        Object objP = CollectionsKt.m151071P(this.redoStack);
        this.undoStack.add(objP);
        return objP;
    }

    /* JADX INFO: renamed from: j */
    public final Object m8364j() {
        if (!m8360f()) {
            throw new IllegalStateException("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
        }
        Object objP = CollectionsKt.m151071P(this.undoStack);
        this.redoStack.add(objP);
        return objP;
    }
}
