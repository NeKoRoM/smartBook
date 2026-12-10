package androidx.compose.p005ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.collection.MutableObjectList;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0003J%\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f8\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/NodeParent;", "", "<init>", "()V", "Landroidx/collection/LongSparseArray;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "changes", "Landroidx/compose/ui/layout/LayoutCoordinates;", "parentCoordinates", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "internalPointerEvent", "", "isInBounds", "a", "(Landroidx/collection/LongSparseArray;Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/input/pointer/InternalPointerEvent;Z)Z", "f", "e", "(Landroidx/compose/ui/input/pointer/InternalPointerEvent;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "", "pointerIdValue", "Landroidx/collection/MutableObjectList;", "Landroidx/compose/ui/input/pointer/Node;", "hitNodes", "i", "(JLandroidx/collection/MutableObjectList;)V", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/input/pointer/InternalPointerEvent;)V", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "g", "()Landroidx/compose/runtime/collection/MutableVector;", "children", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class NodeParent {

    /* JADX INFO: renamed from: b */
    public static final int f27801b = MutableVector.f25241f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableVector children = new MutableVector(new Node[16], 0);

    /* JADX INFO: renamed from: a */
    public boolean mo19298a(LongSparseArray changes, LayoutCoordinates parentCoordinates, InternalPointerEvent internalPointerEvent, boolean isInBounds) {
        MutableVector mutableVector = this.children;
        int size = mutableVector.getSize();
        if (size <= 0) {
            return false;
        }
        Object[] content = mutableVector.getContent();
        int i3 = 0;
        boolean z2 = false;
        do {
            z2 = ((Node) content[i3]).mo19298a(changes, parentCoordinates, internalPointerEvent, isInBounds) || z2;
            i3++;
        } while (i3 < size);
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public void mo19299b(InternalPointerEvent internalPointerEvent) {
        int size = this.children.getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (((Node) this.children.getContent()[size]).getPointerIds().m19532g()) {
                this.children.m16079v(size);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m19307c() {
        this.children.m16065h();
    }

    /* JADX INFO: renamed from: d */
    public void mo19300d() {
        MutableVector mutableVector = this.children;
        int size = mutableVector.getSize();
        if (size > 0) {
            Object[] content = mutableVector.getContent();
            int i3 = 0;
            do {
                ((Node) content[i3]).mo19300d();
                i3++;
            } while (i3 < size);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean mo19301e(InternalPointerEvent internalPointerEvent) {
        MutableVector mutableVector = this.children;
        int size = mutableVector.getSize();
        boolean z2 = false;
        if (size > 0) {
            Object[] content = mutableVector.getContent();
            int i3 = 0;
            boolean z3 = false;
            do {
                z3 = ((Node) content[i3]).mo19301e(internalPointerEvent) || z3;
                i3++;
            } while (i3 < size);
            z2 = z3;
        }
        mo19299b(internalPointerEvent);
        return z2;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo19302f(LongSparseArray changes, LayoutCoordinates parentCoordinates, InternalPointerEvent internalPointerEvent, boolean isInBounds) {
        MutableVector mutableVector = this.children;
        int size = mutableVector.getSize();
        if (size <= 0) {
            return false;
        }
        Object[] content = mutableVector.getContent();
        int i3 = 0;
        boolean z2 = false;
        do {
            z2 = ((Node) content[i3]).mo19302f(changes, parentCoordinates, internalPointerEvent, isInBounds) || z2;
            i3++;
        } while (i3 < size);
        return z2;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final MutableVector getChildren() {
        return this.children;
    }

    /* JADX INFO: renamed from: h */
    public final void m19309h() {
        int i3 = 0;
        while (i3 < this.children.getSize()) {
            Node node = (Node) this.children.getContent()[i3];
            if (node.getPointerInputFilter().getIsAttached()) {
                i3++;
                node.m19309h();
            } else {
                node.mo19300d();
                this.children.m16079v(i3);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo19303i(long pointerIdValue, MutableObjectList hitNodes) {
        MutableVector mutableVector = this.children;
        int size = mutableVector.getSize();
        if (size > 0) {
            Object[] content = mutableVector.getContent();
            int i3 = 0;
            do {
                ((Node) content[i3]).mo19303i(pointerIdValue, hitNodes);
                i3++;
            } while (i3 < size);
        }
    }
}
