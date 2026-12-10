package androidx.compose.p005ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.collection.MutableObjectList;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.util.PointerIdArray;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.node.PointerInputModifierNode;
import androidx.compose.p005ui.node.PointerInputModifierNodeKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14207w8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u001d\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J5\u0010!\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010\u000eJ\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000eJ\u0017\u0010$\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00101\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b\"\u0010.\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010:R\u0016\u0010=\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010:¨\u0006>"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/Node;", "Landroidx/compose/ui/input/pointer/NodeParent;", "Landroidx/compose/ui/Modifier$Node;", "modifierNode", "<init>", "(Landroidx/compose/ui/Modifier$Node;)V", "Landroidx/compose/ui/input/pointer/PointerEvent;", "oldEvent", "newEvent", "", "m", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEvent;)Z", "", "j", "()V", "", "pointerIdValue", "Landroidx/collection/MutableObjectList;", "hitNodes", "i", "(JLandroidx/collection/MutableObjectList;)V", "Landroidx/collection/LongSparseArray;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "changes", "Landroidx/compose/ui/layout/LayoutCoordinates;", "parentCoordinates", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "internalPointerEvent", "isInBounds", "f", "(Landroidx/collection/LongSparseArray;Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/input/pointer/InternalPointerEvent;Z)Z", "e", "(Landroidx/compose/ui/input/pointer/InternalPointerEvent;)Z", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, C13832nb.f102296q, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/input/pointer/InternalPointerEvent;)V", "", "toString", "()Ljava/lang/String;", "c", "Landroidx/compose/ui/Modifier$Node;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/input/pointer/util/PointerIdArray;", "Landroidx/compose/ui/input/pointer/util/PointerIdArray;", "l", "()Landroidx/compose/ui/input/pointer/util/PointerIdArray;", "pointerIds", "Landroidx/collection/LongSparseArray;", "relevantChanges", "Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "g", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pointerEvent", "h", "Z", "wasIn", "isIn", "hasExited", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Node extends NodeParent {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Modifier.Node pointerInputFilter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private LayoutCoordinates coordinates;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private PointerEvent pointerEvent;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean wasIn;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final PointerIdArray pointerIds = new PointerIdArray();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LongSparseArray relevantChanges = new LongSparseArray(2);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isIn = true;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean hasExited = true;

    public Node(Modifier.Node node) {
        this.pointerInputFilter = node;
    }

    /* JADX INFO: renamed from: j */
    private final void m19296j() {
        this.relevantChanges.m2328b();
        this.coordinates = null;
    }

    /* JADX INFO: renamed from: m */
    private final boolean m19297m(PointerEvent oldEvent, PointerEvent newEvent) {
        if (oldEvent == null || oldEvent.getChanges().size() != newEvent.getChanges().size()) {
            return true;
        }
        int size = newEvent.getChanges().size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!Offset.m17459j(((PointerInputChange) oldEvent.getChanges().get(i3)).getPosition(), ((PointerInputChange) newEvent.getChanges().get(i3)).getPosition())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0258  */
    /* JADX WARN: Code duplicated, block: B:105:0x0266  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x022b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0230  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:98:0x0248  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.ui.Modifier$Node] */
    @Override // androidx.compose.p005ui.input.pointer.NodeParent
    /* JADX INFO: renamed from: a */
    public boolean mo19298a(LongSparseArray changes, LayoutCoordinates parentCoordinates, InternalPointerEvent internalPointerEvent, boolean isInBounds) {
        Object obj;
        int type;
        PointerEventType.Companion companion;
        int type2;
        PointerEventType.Companion companion2;
        int iM19348b;
        boolean z2;
        int i3;
        boolean zMo19298a = super.mo19298a(changes, parentCoordinates, internalPointerEvent, isInBounds);
        if (!this.pointerInputFilter.getIsAttached()) {
            return true;
        }
        ?? M19990g = this.pointerInputFilter;
        int iM20631a = NodeKind.m20631a(16);
        ?? mutableVector = 0;
        while (M19990g != 0) {
            if (M19990g instanceof PointerInputModifierNode) {
                this.coordinates = PointerInputModifierNodeKt.m20722a((PointerInputModifierNode) M19990g);
            } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                int i4 = 0;
                M19990g = M19990g;
                mutableVector = mutableVector;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iM20631a) != 0) {
                        i4++;
                        mutableVector = mutableVector;
                        if (i4 == 1) {
                            M19990g = delegate;
                        } else {
                            if (mutableVector == 0) {
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            }
                            if (M19990g != 0) {
                                mutableVector.m16059b(M19990g);
                                M19990g = 0;
                            }
                            mutableVector.m16059b(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    M19990g = M19990g;
                    mutableVector = mutableVector;
                }
                if (i4 == 1) {
                }
            }
            M19990g = DelegatableNodeKt.m19990g(mutableVector);
        }
        int iM2339p = changes.m2339p();
        int i5 = 0;
        while (i5 < iM2339p) {
            long jM2335l = changes.m2335l(i5);
            PointerInputChange pointerInputChange = (PointerInputChange) changes.m2340q(i5);
            if (this.pointerIds.m19529d(jM2335l)) {
                long previousPosition = pointerInputChange.getPreviousPosition();
                i3 = i5;
                long position = pointerInputChange.getPosition();
                if (Offset.m17465p(previousPosition) && Offset.m17465p(position)) {
                    ArrayList arrayList = new ArrayList(pointerInputChange.m19399e().size());
                    List listM19399e = pointerInputChange.m19399e();
                    int size = listM19399e.size();
                    int i6 = 0;
                    while (i6 < size) {
                        HistoricalChange historicalChange = (HistoricalChange) listM19399e.get(i6);
                        boolean z3 = zMo19298a;
                        long position2 = historicalChange.getPosition();
                        if (Offset.m17465p(position2)) {
                            long uptimeMillis = historicalChange.getUptimeMillis();
                            LayoutCoordinates layoutCoordinates = this.coordinates;
                            Intrinsics.m151741g(layoutCoordinates);
                            arrayList.add(new HistoricalChange(uptimeMillis, layoutCoordinates.mo19645K(parentCoordinates, position2), historicalChange.getOriginalEventPosition(), null));
                        }
                        i6++;
                        listM19399e = listM19399e;
                        size = size;
                        zMo19298a = z3;
                    }
                    z2 = zMo19298a;
                    LongSparseArray longSparseArray = this.relevantChanges;
                    LayoutCoordinates layoutCoordinates2 = this.coordinates;
                    Intrinsics.m151741g(layoutCoordinates2);
                    long jMo19645K = layoutCoordinates2.mo19645K(parentCoordinates, previousPosition);
                    LayoutCoordinates layoutCoordinates3 = this.coordinates;
                    Intrinsics.m151741g(layoutCoordinates3);
                    longSparseArray.m2336m(jM2335l, pointerInputChange.m19397b((731 & 1) != 0 ? pointerInputChange.id : 0L, (731 & 2) != 0 ? pointerInputChange.uptimeMillis : 0L, (731 & 4) != 0 ? pointerInputChange.position : layoutCoordinates3.mo19645K(parentCoordinates, position), (731 & 8) != 0 ? pointerInputChange.pressed : false, (731 & 16) != 0 ? pointerInputChange.previousUptimeMillis : 0L, (731 & 32) != 0 ? pointerInputChange.previousPosition : jMo19645K, (731 & 64) != 0 ? pointerInputChange.previousPressed : false, (731 & 128) != 0 ? pointerInputChange.type : 0, arrayList, (731 & 512) != 0 ? pointerInputChange.scrollDelta : 0L));
                } else {
                    z2 = zMo19298a;
                }
            } else {
                z2 = zMo19298a;
                i3 = i5;
            }
            i5 = i3 + 1;
            iM2339p = iM2339p;
            zMo19298a = z2;
        }
        boolean z4 = zMo19298a;
        if (this.relevantChanges.m2334i()) {
            this.pointerIds.m19528c();
            getChildren().m16065h();
            return true;
        }
        for (int size2 = this.pointerIds.getSize() - 1; -1 < size2; size2--) {
            if (!changes.m2330d(this.pointerIds.m19530e(size2))) {
                this.pointerIds.m19535j(size2);
            }
        }
        ArrayList arrayList2 = new ArrayList(this.relevantChanges.m2339p());
        int iM2339p2 = this.relevantChanges.m2339p();
        for (int i7 = 0; i7 < iM2339p2; i7++) {
            arrayList2.add(this.relevantChanges.m2340q(i7));
        }
        PointerEvent pointerEvent = new PointerEvent(arrayList2, internalPointerEvent);
        List changes2 = pointerEvent.getChanges();
        int size3 = changes2.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size3) {
                obj = null;
                break;
            }
            Object obj2 = changes2.get(i8);
            if (internalPointerEvent.m19282a(((PointerInputChange) obj2).getId())) {
                obj = obj2;
                break;
            }
            i8++;
        }
        PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
        if (pointerInputChange2 != null) {
            if (isInBounds) {
                if (!this.isIn && (pointerInputChange2.getPressed() || pointerInputChange2.getPreviousPressed())) {
                    LayoutCoordinates layoutCoordinates4 = this.coordinates;
                    Intrinsics.m151741g(layoutCoordinates4);
                    this.isIn = !PointerEventKt.m19326e(pointerInputChange2, layoutCoordinates4.mo19651a());
                }
                if (this.isIn != this.wasIn) {
                    type2 = pointerEvent.getType();
                    companion2 = PointerEventType.INSTANCE;
                    if (!PointerEventType.m19343j(type2, companion2.m19349c()) || PointerEventType.m19343j(pointerEvent.getType(), companion2.m19347a()) || PointerEventType.m19343j(pointerEvent.getType(), companion2.m19348b())) {
                        if (this.isIn) {
                            iM19348b = companion2.m19347a();
                        } else {
                            iM19348b = companion2.m19348b();
                        }
                        pointerEvent.m19321g(iM19348b);
                    } else {
                        type = pointerEvent.getType();
                        companion = PointerEventType.INSTANCE;
                        if (!PointerEventType.m19343j(type, companion.m19347a()) && this.wasIn && !this.hasExited) {
                            pointerEvent.m19321g(companion.m19349c());
                        } else if (PointerEventType.m19343j(pointerEvent.getType(), companion.m19348b()) && this.isIn && pointerInputChange2.getPressed()) {
                            pointerEvent.m19321g(companion.m19349c());
                        }
                    }
                } else {
                    type = pointerEvent.getType();
                    companion = PointerEventType.INSTANCE;
                    if (!PointerEventType.m19343j(type, companion.m19347a())) {
                        if (PointerEventType.m19343j(pointerEvent.getType(), companion.m19348b())) {
                            pointerEvent.m19321g(companion.m19349c());
                        }
                    } else if (PointerEventType.m19343j(pointerEvent.getType(), companion.m19348b())) {
                        pointerEvent.m19321g(companion.m19349c());
                    }
                }
            } else {
                this.isIn = false;
            }
            if (this.isIn != this.wasIn) {
                type2 = pointerEvent.getType();
                companion2 = PointerEventType.INSTANCE;
                if (PointerEventType.m19343j(type2, companion2.m19349c())) {
                }
                if (this.isIn) {
                    iM19348b = companion2.m19347a();
                } else {
                    iM19348b = companion2.m19348b();
                }
                pointerEvent.m19321g(iM19348b);
            } else {
                type = pointerEvent.getType();
                companion = PointerEventType.INSTANCE;
                if (!PointerEventType.m19343j(type, companion.m19347a())) {
                    if (PointerEventType.m19343j(pointerEvent.getType(), companion.m19348b())) {
                        pointerEvent.m19321g(companion.m19349c());
                    }
                } else if (PointerEventType.m19343j(pointerEvent.getType(), companion.m19348b())) {
                    pointerEvent.m19321g(companion.m19349c());
                }
            }
        }
        boolean z5 = z4 || !PointerEventType.m19343j(pointerEvent.getType(), PointerEventType.INSTANCE.m19349c()) || m19297m(this.pointerEvent, pointerEvent);
        this.pointerEvent = pointerEvent;
        return z5;
    }

    @Override // androidx.compose.p005ui.input.pointer.NodeParent
    /* JADX INFO: renamed from: b */
    public void mo19299b(InternalPointerEvent internalPointerEvent) {
        super.mo19299b(internalPointerEvent);
        PointerEvent pointerEvent = this.pointerEvent;
        if (pointerEvent == null) {
            return;
        }
        this.wasIn = this.isIn;
        List changes = pointerEvent.getChanges();
        int size = changes.size();
        for (int i3 = 0; i3 < size; i3++) {
            PointerInputChange pointerInputChange = (PointerInputChange) changes.get(i3);
            boolean pressed = pointerInputChange.getPressed();
            boolean zM19282a = internalPointerEvent.m19282a(pointerInputChange.getId());
            boolean z2 = this.isIn;
            if ((!pressed && !zM19282a) || (!pressed && !z2)) {
                this.pointerIds.m19534i(pointerInputChange.getId());
            }
        }
        this.isIn = false;
        this.hasExited = PointerEventType.m19343j(pointerEvent.getType(), PointerEventType.INSTANCE.m19348b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v4 */
    @Override // androidx.compose.p005ui.input.pointer.NodeParent
    /* JADX INFO: renamed from: d */
    public void mo19300d() {
        MutableVector children = getChildren();
        int size = children.getSize();
        if (size > 0) {
            Object[] content = children.getContent();
            int i3 = 0;
            do {
                ((Node) content[i3]).mo19300d();
                i3++;
            } while (i3 < size);
        }
        ?? M19990g = this.pointerInputFilter;
        int iM20631a = NodeKind.m20631a(16);
        ?? mutableVector = 0;
        while (M19990g != 0) {
            if (M19990g instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) M19990g).mo3794u0();
            } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                int i4 = 0;
                M19990g = M19990g;
                mutableVector = mutableVector;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iM20631a) != 0) {
                        i4++;
                        mutableVector = mutableVector;
                        if (i4 == 1) {
                            M19990g = delegate;
                        } else {
                            if (mutableVector == 0) {
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            }
                            if (M19990g != 0) {
                                mutableVector.m16059b(M19990g);
                                M19990g = 0;
                            }
                            mutableVector.m16059b(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    M19990g = M19990g;
                    mutableVector = mutableVector;
                }
                if (i4 == 1) {
                }
            }
            M19990g = DelegatableNodeKt.m19990g(mutableVector);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // androidx.compose.p005ui.input.pointer.NodeParent
    /* JADX INFO: renamed from: e */
    public boolean mo19301e(InternalPointerEvent internalPointerEvent) {
        MutableVector children;
        int size;
        boolean z2 = false;
        int i3 = 0;
        z2 = false;
        if (!this.relevantChanges.m2334i() && this.pointerInputFilter.getIsAttached()) {
            PointerEvent pointerEvent = this.pointerEvent;
            Intrinsics.m151741g(pointerEvent);
            LayoutCoordinates layoutCoordinates = this.coordinates;
            Intrinsics.m151741g(layoutCoordinates);
            long jMo19651a = layoutCoordinates.mo19651a();
            ?? M19990g = this.pointerInputFilter;
            int iM20631a = NodeKind.m20631a(16);
            ?? mutableVector = 0;
            while (M19990g != 0) {
                if (M19990g instanceof PointerInputModifierNode) {
                    ((PointerInputModifierNode) M19990g).mo3789R0(pointerEvent, PointerEventPass.Final, jMo19651a);
                } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                    Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                    int i4 = 0;
                    M19990g = M19990g;
                    mutableVector = mutableVector;
                    while (delegate != null) {
                        if ((delegate.getKindSet() & iM20631a) != 0) {
                            i4++;
                            mutableVector = mutableVector;
                            if (i4 == 1) {
                                M19990g = delegate;
                            } else {
                                if (mutableVector == 0) {
                                    mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                }
                                if (M19990g != 0) {
                                    mutableVector.m16059b(M19990g);
                                    M19990g = 0;
                                }
                                mutableVector.m16059b(delegate);
                            }
                        }
                        delegate = delegate.getChild();
                        M19990g = M19990g;
                        mutableVector = mutableVector;
                    }
                    if (i4 == 1) {
                    }
                }
                M19990g = DelegatableNodeKt.m19990g(mutableVector);
            }
            if (this.pointerInputFilter.getIsAttached() && (size = (children = getChildren()).getSize()) > 0) {
                Object[] content = children.getContent();
                do {
                    ((Node) content[i3]).mo19301e(internalPointerEvent);
                    i3++;
                } while (i3 < size);
            }
            z2 = true;
        }
        mo19299b(internalPointerEvent);
        m19296j();
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v3, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r14v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // androidx.compose.p005ui.input.pointer.NodeParent
    /* JADX INFO: renamed from: f */
    public boolean mo19302f(LongSparseArray changes, LayoutCoordinates parentCoordinates, InternalPointerEvent internalPointerEvent, boolean isInBounds) {
        MutableVector children;
        int size;
        if (this.relevantChanges.m2334i() || !this.pointerInputFilter.getIsAttached()) {
            return false;
        }
        PointerEvent pointerEvent = this.pointerEvent;
        Intrinsics.m151741g(pointerEvent);
        LayoutCoordinates layoutCoordinates = this.coordinates;
        Intrinsics.m151741g(layoutCoordinates);
        long jMo19651a = layoutCoordinates.mo19651a();
        ?? M19990g = this.pointerInputFilter;
        int iM20631a = NodeKind.m20631a(16);
        ?? mutableVector = 0;
        while (M19990g != 0) {
            if (M19990g instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) M19990g).mo3789R0(pointerEvent, PointerEventPass.Initial, jMo19651a);
            } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                int i3 = 0;
                M19990g = M19990g;
                mutableVector = mutableVector;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iM20631a) != 0) {
                        i3++;
                        mutableVector = mutableVector;
                        if (i3 == 1) {
                            M19990g = delegate;
                        } else {
                            if (mutableVector == 0) {
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            }
                            if (M19990g != 0) {
                                mutableVector.m16059b(M19990g);
                                M19990g = 0;
                            }
                            mutableVector.m16059b(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    M19990g = M19990g;
                    mutableVector = mutableVector;
                }
                if (i3 == 1) {
                }
            }
            M19990g = DelegatableNodeKt.m19990g(mutableVector);
        }
        if (this.pointerInputFilter.getIsAttached() && (size = (children = getChildren()).getSize()) > 0) {
            Object[] content = children.getContent();
            int i4 = 0;
            do {
                Node node = (Node) content[i4];
                LongSparseArray longSparseArray = this.relevantChanges;
                LayoutCoordinates layoutCoordinates2 = this.coordinates;
                Intrinsics.m151741g(layoutCoordinates2);
                node.mo19302f(longSparseArray, layoutCoordinates2, internalPointerEvent, isInBounds);
                i4++;
            } while (i4 < size);
        }
        if (this.pointerInputFilter.getIsAttached()) {
            ?? M19990g2 = this.pointerInputFilter;
            int iM20631a2 = NodeKind.m20631a(16);
            ?? mutableVector2 = 0;
            while (M19990g2 != 0) {
                if (M19990g2 instanceof PointerInputModifierNode) {
                    ((PointerInputModifierNode) M19990g2).mo3789R0(pointerEvent, PointerEventPass.Main, jMo19651a);
                } else if ((M19990g2.getKindSet() & iM20631a2) != 0 && (M19990g2 instanceof DelegatingNode)) {
                    Modifier.Node delegate2 = ((DelegatingNode) M19990g2).getDelegate();
                    int i5 = 0;
                    mutableVector2 = mutableVector2;
                    M19990g2 = M19990g2;
                    while (delegate2 != null) {
                        if ((delegate2.getKindSet() & iM20631a2) != 0) {
                            i5++;
                            mutableVector2 = mutableVector2;
                            if (i5 == 1) {
                                M19990g2 = delegate2;
                            } else {
                                if (mutableVector2 == 0) {
                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                }
                                if (M19990g2 != 0) {
                                    mutableVector2.m16059b(M19990g2);
                                    M19990g2 = 0;
                                }
                                mutableVector2.m16059b(delegate2);
                            }
                        }
                        delegate2 = delegate2.getChild();
                        mutableVector2 = mutableVector2;
                        M19990g2 = M19990g2;
                    }
                    if (i5 == 1) {
                    }
                }
                M19990g2 = DelegatableNodeKt.m19990g(mutableVector2);
            }
        }
        return true;
    }

    @Override // androidx.compose.p005ui.input.pointer.NodeParent
    /* JADX INFO: renamed from: i */
    public void mo19303i(long pointerIdValue, MutableObjectList hitNodes) {
        if (this.pointerIds.m19529d(pointerIdValue) && !hitNodes.m2568a(this)) {
            this.pointerIds.m19533h(pointerIdValue);
            this.relevantChanges.m2337n(pointerIdValue);
        }
        MutableVector children = getChildren();
        int size = children.getSize();
        if (size > 0) {
            Object[] content = children.getContent();
            int i3 = 0;
            do {
                ((Node) content[i3]).mo19303i(pointerIdValue, hitNodes);
                i3++;
            } while (i3 < size);
        }
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Modifier.Node getPointerInputFilter() {
        return this.pointerInputFilter;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final PointerIdArray getPointerIds() {
        return this.pointerIds;
    }

    /* JADX INFO: renamed from: n */
    public final void m19306n() {
        this.isIn = true;
    }

    public String toString() {
        return "Node(pointerInputFilter=" + this.pointerInputFilter + ", children=" + getChildren() + ", pointerIds=" + this.pointerIds + ')';
    }
}
