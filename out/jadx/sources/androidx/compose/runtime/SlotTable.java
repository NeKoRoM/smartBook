package androidx.compose.runtime;

import androidx.collection.MutableIntObjectMap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.CompositionGroup;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010(\n\u0002\b'\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\nJ\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u000b2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001eH\u0000¢\u0006\u0004\b!\u0010\"J\u008f\u0001\u00101\u001a\u00020 2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00062\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u0006\u0010*\u001a\u00020\u00062\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`,2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0000¢\u0006\u0004\b1\u00102J\u0087\u0001\u00103\u001a\u00020 2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00062\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u0006\u0010*\u001a\u00020\u00062\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`,2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0000¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0015¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0004\u0018\u00010\u001d2\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020 ¢\u0006\u0004\b:\u0010\u0005J\r\u0010;\u001a\u00020 ¢\u0006\u0004\b;\u0010\u0005J!\u0010=\u001a\u0004\u0018\u00010(2\u0006\u00107\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0000¢\u0006\u0004\b=\u0010>J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00030?H\u0096\u0002¢\u0006\u0004\b@\u0010AR$\u0010%\u001a\u00020$2\u0006\u0010B\u001a\u00020$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010C\u001a\u0004\bD\u0010ER$\u0010&\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR4\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010J\u001a\u0004\bK\u0010LR$\u0010*\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010G\u001a\u0004\bM\u0010IR\u0016\u0010N\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010GR$\u0010#\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b;\u0010O\u001a\u0004\bP\u00106R\"\u0010U\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bQ\u0010G\u001a\u0004\bR\u0010I\"\u0004\bS\u0010TR2\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZRB\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R*\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\b`\u0010b\"\u0004\bc\u0010dR\u0014\u0010e\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u00106¨\u0006f"}, m150671d2 = {"Landroidx/compose/runtime/SlotTable;", "Landroidx/compose/runtime/tooling/CompositionData;", "", "Landroidx/compose/runtime/tooling/CompositionGroup;", "<init>", "()V", "", "index", "Landroidx/compose/runtime/Anchor;", "F", "(I)Landroidx/compose/runtime/Anchor;", "Landroidx/compose/runtime/SlotReader;", "z", "()Landroidx/compose/runtime/SlotReader;", "Landroidx/compose/runtime/SlotWriter;", "A", "()Landroidx/compose/runtime/SlotWriter;", "a", "anchor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Anchor;)I", "", "B", "(Landroidx/compose/runtime/Anchor;)Z", "groupIndex", "y", "(ILandroidx/compose/runtime/Anchor;)Z", "reader", "Ljava/util/HashMap;", "Landroidx/compose/runtime/GroupSourceInformation;", "Lkotlin/collections/HashMap;", "sourceInformationMap", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/SlotReader;Ljava/util/HashMap;)V", "writer", "", "groups", "groupsSize", "", "", "slots", "slotsSize", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "anchors", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/collection/MutableIntSet;", "calledByMap", "f", "(Landroidx/compose/runtime/SlotWriter;[II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/MutableIntObjectMap;)V", "C", "([II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/MutableIntObjectMap;)V", "j", "()Z", "group", "E", "(I)Landroidx/compose/runtime/GroupSourceInformation;", "g", "h", "slotIndex", "D", "(II)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", "<set-?>", "[I", "m", "()[I", "c", "I", C13832nb.f102296q, "()I", "[Ljava/lang/Object;", "o", "()[Ljava/lang/Object;", TtmlNode.TAG_P, "readers", "Z", "x", "i", "w", "setVersion$runtime_release", "(I)V", "version", "Ljava/util/ArrayList;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/ArrayList;", "setAnchors$runtime_release", "(Ljava/util/ArrayList;)V", "Ljava/util/HashMap;", "u", "()Ljava/util/HashMap;", "setSourceInformationMap$runtime_release", "(Ljava/util/HashMap;)V", "l", "Landroidx/collection/MutableIntObjectMap;", "()Landroidx/collection/MutableIntObjectMap;", "setCalledByMap$runtime_release", "(Landroidx/collection/MutableIntObjectMap;)V", "isEmpty", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SlotTable implements CompositionData, Iterable<CompositionGroup>, KMappedMarker {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int groupsSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int slotsSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int readers;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean writer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int version;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private HashMap sourceInformationMap;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private MutableIntObjectMap calledByMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] groups = new int[0];

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Object[] slots = new Object[0];

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private ArrayList anchors = new ArrayList();

    /* JADX INFO: renamed from: F */
    private final Anchor m15583F(int index) {
        int i3;
        if (this.writer) {
            ComposerKt.m15097s("use active SlotWriter to crate an anchor for location instead");
        }
        if (index < 0 || index >= (i3 = this.groupsSize)) {
            return null;
        }
        return SlotTableKt.m15614G(this.anchors, index, i3);
    }

    /* JADX INFO: renamed from: A */
    public final SlotWriter m15584A() {
        if (this.writer) {
            ComposerKt.m15097s("Cannot start a writer when another writer is pending");
        }
        if (!(this.readers <= 0)) {
            ComposerKt.m15097s("Cannot start a writer when a reader is pending");
        }
        this.writer = true;
        this.version++;
        return new SlotWriter(this);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m15585B(Anchor anchor) {
        int iM15628U;
        return anchor.m14856b() && (iM15628U = SlotTableKt.m15628U(this.anchors, anchor.getLocation(), this.groupsSize)) >= 0 && Intrinsics.m151739e(this.anchors.get(iM15628U), anchor);
    }

    /* JADX INFO: renamed from: C */
    public final void m15586C(int[] groups, int groupsSize, Object[] slots, int slotsSize, ArrayList anchors, HashMap sourceInformationMap, MutableIntObjectMap calledByMap) {
        this.groups = groups;
        this.groupsSize = groupsSize;
        this.slots = slots;
        this.slotsSize = slotsSize;
        this.anchors = anchors;
        this.sourceInformationMap = sourceInformationMap;
        this.calledByMap = calledByMap;
    }

    /* JADX INFO: renamed from: D */
    public final Object m15587D(int group, int slotIndex) {
        int iM15629V = SlotTableKt.m15629V(this.groups, group);
        int i3 = group + 1;
        return (slotIndex < 0 || slotIndex >= (i3 < this.groupsSize ? SlotTableKt.m15613F(this.groups, i3) : this.slots.length) - iM15629V) ? Composer.INSTANCE.m14946a() : this.slots[iM15629V + slotIndex];
    }

    /* JADX INFO: renamed from: E */
    public final GroupSourceInformation m15588E(int group) {
        Anchor anchorM15583F;
        HashMap map = this.sourceInformationMap;
        if (map == null || (anchorM15583F = m15583F(group)) == null) {
            return null;
        }
        return (GroupSourceInformation) map.get(anchorM15583F);
    }

    /* JADX INFO: renamed from: a */
    public final Anchor m15589a(int index) {
        if (this.writer) {
            ComposerKt.m15097s("use active SlotWriter to create an anchor location instead");
        }
        boolean z2 = false;
        if (index >= 0 && index < this.groupsSize) {
            z2 = true;
        }
        if (!z2) {
            PreconditionsKt.m15368a("Parameter index is out of range");
        }
        ArrayList arrayList = this.anchors;
        int iM15628U = SlotTableKt.m15628U(arrayList, index, this.groupsSize);
        if (iM15628U >= 0) {
            return (Anchor) arrayList.get(iM15628U);
        }
        Anchor anchor = new Anchor(index);
        arrayList.add(-(iM15628U + 1), anchor);
        return anchor;
    }

    /* JADX INFO: renamed from: b */
    public final int m15590b(Anchor anchor) {
        if (this.writer) {
            ComposerKt.m15097s("Use active SlotWriter to determine anchor location instead");
        }
        if (!anchor.m14856b()) {
            PreconditionsKt.m15368a("Anchor refers to a group that was removed");
        }
        return anchor.getLocation();
    }

    /* JADX INFO: renamed from: d */
    public final void m15591d(SlotReader reader, HashMap sourceInformationMap) {
        if (!(reader.getTable() == this && this.readers > 0)) {
            ComposerKt.m15097s("Unexpected reader close()");
        }
        this.readers--;
        if (sourceInformationMap != null) {
            synchronized (this) {
                try {
                    HashMap map = this.sourceInformationMap;
                    if (map != null) {
                        map.putAll(sourceInformationMap);
                    } else {
                        this.sourceInformationMap = sourceInformationMap;
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m15592f(SlotWriter writer, int[] groups, int groupsSize, Object[] slots, int slotsSize, ArrayList anchors, HashMap sourceInformationMap, MutableIntObjectMap calledByMap) {
        if (!(writer.getCom.ironsource.nb.Q java.lang.String() == this && this.writer)) {
            PreconditionsKt.m15368a("Unexpected writer close()");
        }
        this.writer = false;
        m15586C(groups, groupsSize, slots, slotsSize, anchors, sourceInformationMap, calledByMap);
    }

    /* JADX INFO: renamed from: g */
    public final void m15593g() {
        this.calledByMap = new MutableIntObjectMap(0, 1, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m15594h() {
        this.sourceInformationMap = new HashMap();
    }

    public boolean isEmpty() {
        return this.groupsSize == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<CompositionGroup> iterator() {
        return new GroupIterator(this, 0, this.groupsSize);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m15595j() {
        return this.groupsSize > 0 && SlotTableKt.m15611D(this.groups, 0);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final ArrayList getAnchors() {
        return this.anchors;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final MutableIntObjectMap getCalledByMap() {
        return this.calledByMap;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int[] getGroups() {
        return this.groups;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getGroupsSize() {
        return this.groupsSize;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Object[] getSlots() {
        return this.slots;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getSlotsSize() {
        return this.slotsSize;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final HashMap getSourceInformationMap() {
        return this.sourceInformationMap;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getWriter() {
        return this.writer;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m15605y(int groupIndex, Anchor anchor) {
        if (this.writer) {
            ComposerKt.m15097s("Writer is active");
        }
        if (!(groupIndex >= 0 && groupIndex < this.groupsSize)) {
            ComposerKt.m15097s("Invalid group index");
        }
        if (m15585B(anchor)) {
            int iM15616I = SlotTableKt.m15616I(this.groups, groupIndex) + groupIndex;
            int iM14855a = anchor.getLocation();
            if (groupIndex <= iM14855a && iM14855a < iM15616I) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public final SlotReader m15606z() {
        if (this.writer) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.readers++;
        return new SlotReader(this);
    }
}
