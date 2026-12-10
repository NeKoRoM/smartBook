package androidx.compose.p005ui.input.pointer;

import androidx.collection.MutableLongObjectMap;
import androidx.collection.MutableObjectList;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u001a\u0010$\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\"\u0010#R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, m150671d2 = {"Landroidx/compose/ui/input/pointer/HitPathTracker;", "", "Landroidx/compose/ui/layout/LayoutCoordinates;", "rootCoordinates", "<init>", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "", "pointerId", "Landroidx/collection/MutableObjectList;", "Landroidx/compose/ui/input/pointer/Node;", "hitNodes", "", "f", "(JLandroidx/collection/MutableObjectList;)V", "Landroidx/compose/ui/input/pointer/PointerId;", "", "Landroidx/compose/ui/Modifier$Node;", "pointerInputNodes", "", "prunePointerIdsAndChangesNotInNodesList", "a", "(JLjava/util/List;Z)V", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "internalPointerEvent", "isInBounds", "c", "(Landroidx/compose/ui/input/pointer/InternalPointerEvent;Z)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/input/pointer/NodeParent;", "Landroidx/compose/ui/input/pointer/NodeParent;", "getRoot$ui_release", "()Landroidx/compose/ui/input/pointer/NodeParent;", "root", "Landroidx/collection/MutableLongObjectMap;", "Landroidx/collection/MutableLongObjectMap;", "hitPointerIdsAndNodes", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class HitPathTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LayoutCoordinates rootCoordinates;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final NodeParent root = new NodeParent();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableLongObjectMap hitPointerIdsAndNodes = new MutableLongObjectMap(10);

    public HitPathTracker(LayoutCoordinates layoutCoordinates) {
        this.rootCoordinates = layoutCoordinates;
    }

    /* JADX INFO: renamed from: f */
    private final void m19276f(long pointerId, MutableObjectList hitNodes) {
        this.root.mo19303i(pointerId, hitNodes);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX INFO: renamed from: a */
    public final void m19277a(long pointerId, List pointerInputNodes, boolean prunePointerIdsAndChangesNotInNodesList) {
        MutableLongObjectMap mutableLongObjectMap;
        Object objM2315c;
        Object obj;
        NodeParent nodeParent = this.root;
        this.hitPointerIdsAndNodes.m2440h();
        int size = pointerInputNodes.size();
        boolean z2 = true;
        for (int i3 = 0; i3 < size; i3++) {
            Modifier.Node node = (Modifier.Node) pointerInputNodes.get(i3);
            if (z2) {
                MutableVector children = nodeParent.getChildren();
                int size2 = children.getSize();
                if (size2 <= 0) {
                    obj = null;
                    break;
                }
                Object[] content = children.getContent();
                int i4 = 0;
                while (true) {
                    obj = content[i4];
                    if (Intrinsics.m151739e(((Node) obj).getPointerInputFilter(), node)) {
                        break;
                    }
                    i4++;
                    if (i4 >= size2) {
                        obj = null;
                        break;
                    }
                }
                Node node2 = (Node) obj;
                if (node2 != null) {
                    node2.m19306n();
                    node2.getPointerIds().m19527b(pointerId);
                    MutableLongObjectMap mutableLongObjectMap2 = this.hitPointerIdsAndNodes;
                    Object objM2315c2 = mutableLongObjectMap2.m2315c(pointerId);
                    if (objM2315c2 == null) {
                        objM2315c2 = new MutableObjectList(0, 1, null);
                        mutableLongObjectMap2.m2444s(pointerId, objM2315c2);
                    }
                    ((MutableObjectList) objM2315c2).m2479l(node2);
                    nodeParent = node2;
                } else {
                    z2 = false;
                    Node node3 = new Node(node);
                    node3.getPointerIds().m19527b(pointerId);
                    mutableLongObjectMap = this.hitPointerIdsAndNodes;
                    objM2315c = mutableLongObjectMap.m2315c(pointerId);
                    if (objM2315c == null) {
                        objM2315c = new MutableObjectList(0, 1, null);
                        mutableLongObjectMap.m2444s(pointerId, objM2315c);
                    }
                    ((MutableObjectList) objM2315c).m2479l(node3);
                    nodeParent.getChildren().m16059b(node3);
                    nodeParent = node3;
                }
            } else {
                Node node4 = new Node(node);
                node4.getPointerIds().m19527b(pointerId);
                mutableLongObjectMap = this.hitPointerIdsAndNodes;
                objM2315c = mutableLongObjectMap.m2315c(pointerId);
                if (objM2315c == null) {
                    objM2315c = new MutableObjectList(0, 1, null);
                    mutableLongObjectMap.m2444s(pointerId, objM2315c);
                }
                ((MutableObjectList) objM2315c).m2479l(node4);
                nodeParent.getChildren().m16059b(node4);
                nodeParent = node4;
            }
        }
        if (!prunePointerIdsAndChangesNotInNodesList) {
            return;
        }
        MutableLongObjectMap mutableLongObjectMap3 = this.hitPointerIdsAndNodes;
        long[] jArr = mutableLongObjectMap3.keys;
        Object[] objArr = mutableLongObjectMap3.values;
        long[] jArr2 = mutableLongObjectMap3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j3 = jArr2[i5];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j3) < 128) {
                        int i8 = (i5 << 3) + i7;
                        m19276f(jArr[i8], (MutableObjectList) objArr[i8]);
                    }
                    j3 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19278b() {
        this.root.m19307c();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m19279c(InternalPointerEvent internalPointerEvent, boolean isInBounds) {
        if (this.root.mo19298a(internalPointerEvent.getChanges(), this.rootCoordinates, internalPointerEvent, isInBounds)) {
            return this.root.mo19301e(internalPointerEvent) || this.root.mo19302f(internalPointerEvent.getChanges(), this.rootCoordinates, internalPointerEvent, isInBounds);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m19280d() {
        this.root.mo19300d();
        m19278b();
    }

    /* JADX INFO: renamed from: e */
    public final void m19281e() {
        this.root.m19309h();
    }
}
