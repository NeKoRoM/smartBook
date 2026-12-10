package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b!\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u000eJ\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u000eJ\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0011J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0014J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0011J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u0014J\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\"¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\"¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020\"¢\u0006\u0004\b'\u0010$J\r\u0010(\u001a\u00020\"¢\u0006\u0004\b(\u0010$J\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\"¢\u0006\u0004\b+\u0010$J\u0015\u0010,\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b.\u0010-J\r\u0010/\u001a\u00020\"¢\u0006\u0004\b/\u0010$J\u0013\u00102\u001a\b\u0012\u0004\u0012\u00020100¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0002072\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b8\u00109R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u0014\u0010@\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010?R\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010BR\u0014\u0010D\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010?R6\u0010I\u001a\"\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020F\u0018\u00010Ej\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020F\u0018\u0001`G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010HR$\u0010N\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010K\u001a\u0004\bL\u0010MR$\u0010P\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010?\u001a\u0004\bO\u0010*R$\u0010R\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010?\u001a\u0004\bQ\u0010*R$\u0010T\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bQ\u0010?\u001a\u0004\bS\u0010*R\u0014\u0010W\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010VR\u0016\u0010Y\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010?R\u0016\u0010[\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010?R\u0016\u0010]\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010?R$\u0010`\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b^\u0010K\u001a\u0004\b_\u0010MR\u0011\u0010b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\ba\u0010*R\u0011\u0010c\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b?\u0010MR\u0011\u0010e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bd\u0010MR\u0011\u0010g\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bf\u0010MR\u0011\u0010i\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bh\u0010*R\u0011\u0010j\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bZ\u0010*R\u0011\u0010k\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\\\u0010*R\u0011\u0010m\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bl\u0010*R\u0011\u0010o\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bn\u0010MR\u0013\u0010p\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b^\u0010!R\u0013\u0010q\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\bX\u0010!R\u0011\u0010s\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\br\u0010*R\u0011\u0010u\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bt\u0010*¨\u0006v"}, m150671d2 = {"Landroidx/compose/runtime/SlotReader;", "", "Landroidx/compose/runtime/SlotTable;", C13832nb.f102275Q, "<init>", "(Landroidx/compose/runtime/SlotTable;)V", "", "", "index", "M", "([II)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "O", "P", "(I)I", "", "J", "(I)Z", "N", "L", "(I)Ljava/lang/Object;", "E", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "D", "z", "F", "e", "A", "group", "B", "(II)Ljava/lang/Object;", "K", "()Ljava/lang/Object;", "", "c", "()V", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "U", "V", "S", "()I", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Q", "(I)V", "R", "g", "", "Landroidx/compose/runtime/KeyInfo;", "h", "()Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/Anchor;", "a", "(I)Landroidx/compose/runtime/Anchor;", "Landroidx/compose/runtime/SlotTable;", "y", "()Landroidx/compose/runtime/SlotTable;", "[I", "groups", "I", "groupsSize", "", "[Ljava/lang/Object;", "slots", "slotsSize", "Ljava/util/HashMap;", "Landroidx/compose/runtime/GroupSourceInformation;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "sourceInformationMap", "<set-?>", "Z", "i", "()Z", "closed", CampaignEx.JSON_KEY_AD_K, "currentGroup", "j", "currentEnd", "u", "parent", "Landroidx/compose/runtime/IntStack;", "Landroidx/compose/runtime/IntStack;", "currentSlotStack", "l", "emptyCount", "m", "currentSlot", C13832nb.f102296q, "currentSlotEnd", "o", "r", "hadNext", "x", "size", "isNode", "H", "isGroupEnd", "t", "inEmpty", TtmlNode.TAG_P, "groupSize", "groupEnd", "groupKey", CampaignEx.JSON_KEY_AD_Q, "groupSlotIndex", "s", "hasObjectKey", "groupObjectKey", "groupAux", "v", "parentNodes", "w", "remainingSlots", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SlotReader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SlotTable table;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int[] groups;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int groupsSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Object[] slots;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int slotsSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private HashMap sourceInformationMap;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private int current;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private int end;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private int parent;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final IntStack currentSlotStack;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int emptyCount;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int currentSlot;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int currentSlotEnd;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean hadNext;

    public SlotReader(SlotTable slotTable) {
        this.table = slotTable;
        this.groups = slotTable.getGroups();
        int groupsSize = slotTable.getGroupsSize();
        this.groupsSize = groupsSize;
        this.slots = slotTable.getSlots();
        this.slotsSize = slotTable.getSlotsSize();
        this.end = groupsSize;
        this.parent = -1;
        this.currentSlotStack = new IntStack();
    }

    /* JADX INFO: renamed from: M */
    private final Object m15535M(int[] iArr, int i3) {
        return SlotTableKt.m15621N(iArr, i3) ? this.slots[SlotTableKt.m15625R(iArr, i3)] : Composer.INSTANCE.m14946a();
    }

    /* JADX INFO: renamed from: O */
    private final Object m15536O(int[] iArr, int i3) {
        if (SlotTableKt.m15619L(iArr, i3)) {
            return this.slots[SlotTableKt.m15626S(iArr, i3)];
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private final Object m15537b(int[] iArr, int i3) {
        return SlotTableKt.m15617J(iArr, i3) ? this.slots[SlotTableKt.m15609B(iArr, i3)] : Composer.INSTANCE.m14946a();
    }

    /* JADX INFO: renamed from: A */
    public final Object m15538A(int index) {
        return m15539B(this.current, index);
    }

    /* JADX INFO: renamed from: B */
    public final Object m15539B(int group, int index) {
        int iM15629V = SlotTableKt.m15629V(this.groups, group);
        int i3 = group + 1;
        int i4 = iM15629V + index;
        return i4 < (i3 < this.groupsSize ? SlotTableKt.m15613F(this.groups, i3) : this.slotsSize) ? this.slots[i4] : Composer.INSTANCE.m14946a();
    }

    /* JADX INFO: renamed from: C */
    public final int m15540C(int index) {
        return SlotTableKt.m15622O(this.groups, index);
    }

    /* JADX INFO: renamed from: D */
    public final Object m15541D(int index) {
        return m15536O(this.groups, index);
    }

    /* JADX INFO: renamed from: E */
    public final int m15542E(int index) {
        return SlotTableKt.m15616I(this.groups, index);
    }

    /* JADX INFO: renamed from: F */
    public final boolean m15543F(int index) {
        return SlotTableKt.m15618K(this.groups, index);
    }

    /* JADX INFO: renamed from: G */
    public final boolean m15544G(int index) {
        return SlotTableKt.m15619L(this.groups, index);
    }

    /* JADX INFO: renamed from: H */
    public final boolean m15545H() {
        return m15576t() || this.current == this.end;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m15546I() {
        return SlotTableKt.m15621N(this.groups, this.current);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m15547J(int index) {
        return SlotTableKt.m15621N(this.groups, index);
    }

    /* JADX INFO: renamed from: K */
    public final Object m15548K() {
        int i3;
        if (this.emptyCount > 0 || (i3 = this.currentSlot) >= this.currentSlotEnd) {
            this.hadNext = false;
            return Composer.INSTANCE.m14946a();
        }
        this.hadNext = true;
        Object[] objArr = this.slots;
        this.currentSlot = i3 + 1;
        return objArr[i3];
    }

    /* JADX INFO: renamed from: L */
    public final Object m15549L(int index) {
        if (SlotTableKt.m15621N(this.groups, index)) {
            return m15535M(this.groups, index);
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public final int m15550N(int index) {
        return SlotTableKt.m15624Q(this.groups, index);
    }

    /* JADX INFO: renamed from: P */
    public final int m15551P(int index) {
        return SlotTableKt.m15627T(this.groups, index);
    }

    /* JADX INFO: renamed from: Q */
    public final void m15552Q(int index) {
        if (!(this.emptyCount == 0)) {
            ComposerKt.m15097s("Cannot reposition while in an empty region");
        }
        this.current = index;
        int iM15627T = index < this.groupsSize ? SlotTableKt.m15627T(this.groups, index) : -1;
        this.parent = iM15627T;
        if (iM15627T < 0) {
            this.end = this.groupsSize;
        } else {
            this.end = iM15627T + SlotTableKt.m15616I(this.groups, iM15627T);
        }
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    /* JADX INFO: renamed from: R */
    public final void m15553R(int index) {
        int iM15616I = SlotTableKt.m15616I(this.groups, index) + index;
        int i3 = this.current;
        if (!(i3 >= index && i3 <= iM15616I)) {
            ComposerKt.m15097s("Index " + index + " is not a parent of " + i3);
        }
        this.parent = index;
        this.end = iM15616I;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    /* JADX INFO: renamed from: S */
    public final int m15554S() {
        if (!(this.emptyCount == 0)) {
            ComposerKt.m15097s("Cannot skip while in an empty region");
        }
        int iM15624Q = SlotTableKt.m15621N(this.groups, this.current) ? 1 : SlotTableKt.m15624Q(this.groups, this.current);
        int i3 = this.current;
        this.current = i3 + SlotTableKt.m15616I(this.groups, i3);
        return iM15624Q;
    }

    /* JADX INFO: renamed from: T */
    public final void m15555T() {
        if (!(this.emptyCount == 0)) {
            ComposerKt.m15097s("Cannot skip the enclosing group while in an empty region");
        }
        this.current = this.end;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    /* JADX INFO: renamed from: U */
    public final void m15556U() {
        GroupSourceInformation groupSourceInformation;
        if (this.emptyCount <= 0) {
            int i3 = this.parent;
            int i4 = this.current;
            if (!(SlotTableKt.m15627T(this.groups, i4) == i3)) {
                PreconditionsKt.m15368a("Invalid slot table detected");
            }
            HashMap map = this.sourceInformationMap;
            if (map != null && (groupSourceInformation = (GroupSourceInformation) map.get(m15558a(i3))) != null) {
                groupSourceInformation.m15254h(this.table, i4);
            }
            IntStack intStack = this.currentSlotStack;
            int i5 = this.currentSlot;
            int i6 = this.currentSlotEnd;
            if (i5 == 0 && i6 == 0) {
                intStack.m15265j(-1);
            } else {
                intStack.m15265j(i5);
            }
            this.parent = i4;
            this.end = SlotTableKt.m15616I(this.groups, i4) + i4;
            int i7 = i4 + 1;
            this.current = i7;
            this.currentSlot = SlotTableKt.m15629V(this.groups, i4);
            this.currentSlotEnd = i4 >= this.groupsSize - 1 ? this.slotsSize : SlotTableKt.m15613F(this.groups, i7);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m15557V() {
        if (this.emptyCount <= 0) {
            if (!SlotTableKt.m15621N(this.groups, this.current)) {
                PreconditionsKt.m15368a("Expected a node group");
            }
            m15556U();
        }
    }

    /* JADX INFO: renamed from: a */
    public final Anchor m15558a(int index) {
        ArrayList anchors = this.table.getAnchors();
        int iM15628U = SlotTableKt.m15628U(anchors, index, this.groupsSize);
        if (iM15628U >= 0) {
            return (Anchor) anchors.get(iM15628U);
        }
        Anchor anchor = new Anchor(index);
        anchors.add(-(iM15628U + 1), anchor);
        return anchor;
    }

    /* JADX INFO: renamed from: c */
    public final void m15559c() {
        this.emptyCount++;
    }

    /* JADX INFO: renamed from: d */
    public final void m15560d() {
        this.closed = true;
        this.table.m15591d(this, this.sourceInformationMap);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m15561e(int index) {
        return SlotTableKt.m15611D(this.groups, index);
    }

    /* JADX INFO: renamed from: f */
    public final void m15562f() {
        if (!(this.emptyCount > 0)) {
            PreconditionsKt.m15368a("Unbalanced begin/end empty");
        }
        this.emptyCount--;
    }

    /* JADX INFO: renamed from: g */
    public final void m15563g() {
        if (this.emptyCount == 0) {
            if (!(this.current == this.end)) {
                ComposerKt.m15097s("endGroup() not called at the end of a group");
            }
            int iM15627T = SlotTableKt.m15627T(this.groups, this.parent);
            this.parent = iM15627T;
            this.end = iM15627T < 0 ? this.groupsSize : SlotTableKt.m15616I(this.groups, iM15627T) + iM15627T;
            int iM15264i = this.currentSlotStack.m15264i();
            if (iM15264i < 0) {
                this.currentSlot = 0;
                this.currentSlotEnd = 0;
            } else {
                this.currentSlot = iM15264i;
                this.currentSlotEnd = iM15627T >= this.groupsSize - 1 ? this.slotsSize : SlotTableKt.m15613F(this.groups, iM15627T + 1);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final List m15564h() {
        ArrayList arrayList = new ArrayList();
        if (this.emptyCount > 0) {
            return arrayList;
        }
        int iM15616I = this.current;
        int i3 = 0;
        while (iM15616I < this.end) {
            arrayList.add(new KeyInfo(SlotTableKt.m15622O(this.groups, iM15616I), m15536O(this.groups, iM15616I), iM15616I, SlotTableKt.m15621N(this.groups, iM15616I) ? 1 : SlotTableKt.m15624Q(this.groups, iM15616I), i3));
            iM15616I += SlotTableKt.m15616I(this.groups, iM15616I);
            i3++;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getCurrent() {
        return this.current;
    }

    /* JADX INFO: renamed from: l */
    public final Object m15568l() {
        int i3 = this.current;
        if (i3 < this.end) {
            return m15537b(this.groups, i3);
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public final int m15569m() {
        return this.end;
    }

    /* JADX INFO: renamed from: n */
    public final int m15570n() {
        int i3 = this.current;
        if (i3 < this.end) {
            return SlotTableKt.m15622O(this.groups, i3);
        }
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public final Object m15571o() {
        int i3 = this.current;
        if (i3 < this.end) {
            return m15536O(this.groups, i3);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final int m15572p() {
        return SlotTableKt.m15616I(this.groups, this.current);
    }

    /* JADX INFO: renamed from: q */
    public final int m15573q() {
        return this.currentSlot - SlotTableKt.m15629V(this.groups, this.parent);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getHadNext() {
        return this.hadNext;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m15575s() {
        int i3 = this.current;
        return i3 < this.end && SlotTableKt.m15619L(this.groups, i3);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m15576t() {
        return this.emptyCount > 0;
    }

    public String toString() {
        return "SlotReader(current=" + this.current + ", key=" + m15570n() + ", parent=" + this.parent + ", end=" + this.end + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final int getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: v */
    public final int m15578v() {
        int i3 = this.parent;
        if (i3 >= 0) {
            return SlotTableKt.m15624Q(this.groups, i3);
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public final int m15579w() {
        return this.currentSlotEnd - this.currentSlot;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final int getGroupsSize() {
        return this.groupsSize;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final SlotTable getTable() {
        return this.table;
    }

    /* JADX INFO: renamed from: z */
    public final Object m15582z(int index) {
        return m15537b(this.groups, index);
    }
}
