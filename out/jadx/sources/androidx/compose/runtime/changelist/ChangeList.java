package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.RememberManager;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SlotTable;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J)\u0010\u0010\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0003J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010'\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\u0003J\u0015\u0010*\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010\u0003J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\u0003J\r\u0010.\u001a\u00020\b¢\u0006\u0004\b.\u0010\u0003J\u001d\u00101\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J%\u00105\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00100\u001a\u00020/2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0017¢\u0006\u0004\b8\u0010#J)\u0010=\u001a\u00020\b2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\b092\u0006\u0010<\u001a\u00020:¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b@\u0010(J@\u0010F\u001a\u00020\b\"\u0004\b\u0000\u0010A\"\u0004\b\u0001\u0010B2\u0006\u0010\u0013\u001a\u00028\u00012\u001d\u0010E\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0C¢\u0006\u0002\bD¢\u0006\u0004\bF\u0010GJ\u001d\u0010J\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u00172\u0006\u0010I\u001a\u00020\u0017¢\u0006\u0004\bJ\u0010KJ%\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0017¢\u0006\u0004\bM\u0010NJ\u0015\u0010P\u001a\u00020\b2\u0006\u0010O\u001a\u00020\u0017¢\u0006\u0004\bP\u0010#J\u0015\u0010Q\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0017¢\u0006\u0004\bQ\u0010#J\u001d\u0010T\u001a\u00020\b2\u000e\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160R¢\u0006\u0004\bT\u0010UJ\u001b\u0010X\u001a\u00020\b2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\b0V¢\u0006\u0004\bX\u0010YJ\u001d\u0010\\\u001a\u00020\b2\u0006\u0010[\u001a\u00020Z2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\\\u0010]J%\u0010`\u001a\u00020\b2\u000e\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160^2\u0006\u0010_\u001a\u00020Z¢\u0006\u0004\b`\u0010aJ/\u0010g\u001a\u00020\b2\b\u0010c\u001a\u0004\u0018\u00010b2\u0006\u0010e\u001a\u00020d2\u0006\u00100\u001a\u00020f2\u0006\u0010L\u001a\u00020f¢\u0006\u0004\bg\u0010hJ%\u0010k\u001a\u00020\b2\u0006\u0010<\u001a\u00020i2\u0006\u0010e\u001a\u00020d2\u0006\u0010j\u001a\u00020f¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u00020\b¢\u0006\u0004\bm\u0010\u0003J!\u0010o\u001a\u00020\b2\u0006\u0010n\u001a\u00020\u00002\n\b\u0002\u0010_\u001a\u0004\u0018\u00010Z¢\u0006\u0004\bo\u0010pJ\u0017\u0010s\u001a\u00020q2\u0006\u0010r\u001a\u00020qH\u0016¢\u0006\u0004\bs\u0010tR\u0014\u0010w\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010vR\u0011\u0010z\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bx\u0010y¨\u0006{"}, m150671d2 = {"Landroidx/compose/runtime/changelist/ChangeList;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "<init>", "()V", "", "e", "()Z", "f", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/Applier;", "applier", "Landroidx/compose/runtime/SlotWriter;", "slots", "Landroidx/compose/runtime/RememberManager;", "rememberManager", "c", "(Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V", "Landroidx/compose/runtime/RememberObserver;", "value", "y", "(Landroidx/compose/runtime/RememberObserver;)V", "", "", "groupSlotIndex", "I", "(Ljava/lang/Object;I)V", "Landroidx/compose/runtime/Anchor;", "anchor", "F", "(Ljava/lang/Object;Landroidx/compose/runtime/Anchor;I)V", "h", "(Landroidx/compose/runtime/Anchor;Ljava/lang/Object;)V", "count", "E", "(I)V", "B", CampaignEx.JSON_KEY_AD_K, "data", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/Object;)V", "r", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/runtime/Anchor;)V", "o", "D", "z", "Landroidx/compose/runtime/SlotTable;", "from", "t", "(Landroidx/compose/runtime/Anchor;Landroidx/compose/runtime/SlotTable;)V", "Landroidx/compose/runtime/changelist/FixupList;", "fixups", "u", "(Landroidx/compose/runtime/Anchor;Landroidx/compose/runtime/SlotTable;Landroidx/compose/runtime/changelist/FixupList;)V", "offset", "v", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composition;", "action", "composition", C13832nb.f102296q, "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composition;)V", "node", "K", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "H", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "removeFrom", "moveCount", "A", "(II)V", "to", "w", "(III)V", "distance", "g", "J", "", "nodes", "m", "([Ljava/lang/Object;)V", "Lkotlin/Function0;", "effect", "C", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/internal/IntRef;", "effectiveNodeIndexOut", "l", "(Landroidx/compose/runtime/internal/IntRef;Landroidx/compose/runtime/Anchor;)V", "", "effectiveNodeIndex", "i", "(Ljava/util/List;Landroidx/compose/runtime/internal/IntRef;)V", "Landroidx/compose/runtime/MovableContentState;", "resolvedState", "Landroidx/compose/runtime/CompositionContext;", "parentContext", "Landroidx/compose/runtime/MovableContentStateReference;", "j", "(Landroidx/compose/runtime/MovableContentState;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/MovableContentStateReference;Landroidx/compose/runtime/MovableContentStateReference;)V", "Landroidx/compose/runtime/ControlledComposition;", "reference", "x", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/MovableContentStateReference;)V", TtmlNode.TAG_P, "changeList", "s", "(Landroidx/compose/runtime/changelist/ChangeList;Landroidx/compose/runtime/internal/IntRef;)V", "", "linePrefix", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/Operations;", "Landroidx/compose/runtime/changelist/Operations;", "operations", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "size", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChangeList extends OperationsDebugStringFormattable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Operations operations = new Operations();

    /* JADX INFO: renamed from: A */
    public final void m15885A(int removeFrom, int moveCount) {
        Operations operations = this.operations;
        Operation.RemoveNode removeNode = Operation.RemoveNode.f25208c;
        operations.m16038D(removeNode);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16050e(operationsM16046a, Operation.IntParameter.m15990a(0), removeFrom);
        Operations.WriteScope.m16050e(operationsM16046a, Operation.IntParameter.m15990a(1), moveCount);
        if (operations.pushedIntMask == operations.m16029p(removeNode.getInts()) && operations.pushedObjectMask == operations.m16029p(removeNode.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = removeNode.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(removeNode.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = removeNode.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(removeNode.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + removeNode + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: B */
    public final void m15886B() {
        this.operations.m16037C(Operation.ResetSlots.f25209c);
    }

    /* JADX INFO: renamed from: C */
    public final void m15887C(Function0 effect) {
        Operations operations = this.operations;
        Operation.SideEffect sideEffect = Operation.SideEffect.f25210c;
        operations.m16038D(sideEffect);
        Operations.WriteScope.m16051f(Operations.WriteScope.m16046a(operations), Operation.ObjectParameter.m15996a(0), effect);
        if (operations.pushedIntMask == operations.m16029p(sideEffect.getInts()) && operations.pushedObjectMask == operations.m16029p(sideEffect.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = sideEffect.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(sideEffect.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = sideEffect.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(sideEffect.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + sideEffect + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: D */
    public final void m15888D() {
        this.operations.m16037C(Operation.SkipToEndOfCurrentGroup.f25211c);
    }

    /* JADX INFO: renamed from: E */
    public final void m15889E(int count) {
        Operations operations = this.operations;
        Operation.TrimParentValues trimParentValues = Operation.TrimParentValues.f25214c;
        operations.m16038D(trimParentValues);
        Operations.WriteScope.m16050e(Operations.WriteScope.m16046a(operations), Operation.IntParameter.m15990a(0), count);
        if (operations.pushedIntMask == operations.m16029p(trimParentValues.getInts()) && operations.pushedObjectMask == operations.m16029p(trimParentValues.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = trimParentValues.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(trimParentValues.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = trimParentValues.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(trimParentValues.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + trimParentValues + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: F */
    public final void m15890F(Object value, Anchor anchor, int groupSlotIndex) {
        Operations operations = this.operations;
        Operation.UpdateAnchoredValue updateAnchoredValue = Operation.UpdateAnchoredValue.f25215c;
        operations.m16038D(updateAnchoredValue);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), value);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), anchor);
        Operations.WriteScope.m16050e(operationsM16046a, Operation.IntParameter.m15990a(0), groupSlotIndex);
        if (operations.pushedIntMask == operations.m16029p(updateAnchoredValue.getInts()) && operations.pushedObjectMask == operations.m16029p(updateAnchoredValue.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = updateAnchoredValue.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(updateAnchoredValue.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = updateAnchoredValue.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(updateAnchoredValue.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + updateAnchoredValue + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: G */
    public final void m15891G(Object data) {
        Operations operations = this.operations;
        Operation.UpdateAuxData updateAuxData = Operation.UpdateAuxData.f25216c;
        operations.m16038D(updateAuxData);
        Operations.WriteScope.m16051f(Operations.WriteScope.m16046a(operations), Operation.ObjectParameter.m15996a(0), data);
        if (operations.pushedIntMask == operations.m16029p(updateAuxData.getInts()) && operations.pushedObjectMask == operations.m16029p(updateAuxData.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = updateAuxData.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(updateAuxData.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = updateAuxData.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(updateAuxData.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + updateAuxData + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: H */
    public final void m15892H(Object value, Function2 block) {
        Operations operations = this.operations;
        Operation.UpdateNode updateNode = Operation.UpdateNode.f25217c;
        operations.m16038D(updateNode);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), value);
        int iM15996a = Operation.ObjectParameter.m15996a(1);
        Intrinsics.m151742h(block, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        Operations.WriteScope.m16051f(operationsM16046a, iM15996a, (Function2) TypeIntrinsics.m151802f(block, 2));
        if (operations.pushedIntMask == operations.m16029p(updateNode.getInts()) && operations.pushedObjectMask == operations.m16029p(updateNode.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = updateNode.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(updateNode.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = updateNode.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(updateNode.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + updateNode + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: I */
    public final void m15893I(Object value, int groupSlotIndex) {
        Operations operations = this.operations;
        Operation.UpdateValue updateValue = Operation.UpdateValue.f25218c;
        operations.m16038D(updateValue);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), value);
        Operations.WriteScope.m16050e(operationsM16046a, Operation.IntParameter.m15990a(0), groupSlotIndex);
        if (operations.pushedIntMask == operations.m16029p(updateValue.getInts()) && operations.pushedObjectMask == operations.m16029p(updateValue.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = updateValue.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(updateValue.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = updateValue.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(updateValue.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + updateValue + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: J */
    public final void m15894J(int count) {
        Operations operations = this.operations;
        Operation.Ups ups = Operation.Ups.f25219c;
        operations.m16038D(ups);
        Operations.WriteScope.m16050e(Operations.WriteScope.m16046a(operations), Operation.IntParameter.m15990a(0), count);
        if (operations.pushedIntMask == operations.m16029p(ups.getInts()) && operations.pushedObjectMask == operations.m16029p(ups.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = ups.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(ups.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = ups.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(ups.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + ups + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: K */
    public final void m15895K(Object node) {
        if (node instanceof ComposeNodeLifecycleCallback) {
            this.operations.m16037C(Operation.UseCurrentNode.f25220c);
        }
    }

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    /* JADX INFO: renamed from: a */
    public String mo15896a(String linePrefix) {
        StringBuilder sb = new StringBuilder();
        sb.append("ChangeList instance containing ");
        sb.append(m15899d());
        sb.append(" operations");
        if (sb.length() > 0) {
            sb.append(":\n");
            sb.append(this.operations.mo15896a(linePrefix));
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final void m15897b() {
        this.operations.m16039o();
    }

    /* JADX INFO: renamed from: c */
    public final void m15898c(Applier applier, SlotWriter slots, RememberManager rememberManager) {
        this.operations.m16040u(applier, slots, rememberManager);
    }

    /* JADX INFO: renamed from: d */
    public final int m15899d() {
        return this.operations.getOpCodesSize();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m15900e() {
        return this.operations.m16042y();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m15901f() {
        return this.operations.m16043z();
    }

    /* JADX INFO: renamed from: g */
    public final void m15902g(int distance) {
        Operations operations = this.operations;
        Operation.AdvanceSlotsBy advanceSlotsBy = Operation.AdvanceSlotsBy.f25184c;
        operations.m16038D(advanceSlotsBy);
        Operations.WriteScope.m16050e(Operations.WriteScope.m16046a(operations), Operation.IntParameter.m15990a(0), distance);
        if (operations.pushedIntMask == operations.m16029p(advanceSlotsBy.getInts()) && operations.pushedObjectMask == operations.m16029p(advanceSlotsBy.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = advanceSlotsBy.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(advanceSlotsBy.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = advanceSlotsBy.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(advanceSlotsBy.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + advanceSlotsBy + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: h */
    public final void m15903h(Anchor anchor, Object value) {
        Operations operations = this.operations;
        Operation.AppendValue appendValue = Operation.AppendValue.f25185c;
        operations.m16038D(appendValue);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), anchor);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), value);
        if (operations.pushedIntMask == operations.m16029p(appendValue.getInts()) && operations.pushedObjectMask == operations.m16029p(appendValue.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = appendValue.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(appendValue.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = appendValue.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(appendValue.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + appendValue + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: i */
    public final void m15904i(List nodes, IntRef effectiveNodeIndex) {
        if (nodes.isEmpty()) {
            return;
        }
        Operations operations = this.operations;
        Operation.CopyNodesToNewAnchorLocation copyNodesToNewAnchorLocation = Operation.CopyNodesToNewAnchorLocation.f25187c;
        operations.m16038D(copyNodesToNewAnchorLocation);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), nodes);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), effectiveNodeIndex);
        if (operations.pushedIntMask == operations.m16029p(copyNodesToNewAnchorLocation.getInts()) && operations.pushedObjectMask == operations.m16029p(copyNodesToNewAnchorLocation.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = copyNodesToNewAnchorLocation.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(copyNodesToNewAnchorLocation.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = copyNodesToNewAnchorLocation.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(copyNodesToNewAnchorLocation.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + copyNodesToNewAnchorLocation + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: j */
    public final void m15905j(MovableContentState resolvedState, CompositionContext parentContext, MovableContentStateReference from, MovableContentStateReference to) {
        Operations operations = this.operations;
        Operation.CopySlotTableToAnchorLocation copySlotTableToAnchorLocation = Operation.CopySlotTableToAnchorLocation.f25188c;
        operations.m16038D(copySlotTableToAnchorLocation);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), resolvedState);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), parentContext);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(3), to);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(2), from);
        if (operations.pushedIntMask == operations.m16029p(copySlotTableToAnchorLocation.getInts()) && operations.pushedObjectMask == operations.m16029p(copySlotTableToAnchorLocation.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = copySlotTableToAnchorLocation.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(copySlotTableToAnchorLocation.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = copySlotTableToAnchorLocation.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(copySlotTableToAnchorLocation.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + copySlotTableToAnchorLocation + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: k */
    public final void m15906k() {
        this.operations.m16037C(Operation.DeactivateCurrentGroup.f25189c);
    }

    /* JADX INFO: renamed from: l */
    public final void m15907l(IntRef effectiveNodeIndexOut, Anchor anchor) {
        Operations operations = this.operations;
        Operation.DetermineMovableContentNodeIndex determineMovableContentNodeIndex = Operation.DetermineMovableContentNodeIndex.f25190c;
        operations.m16038D(determineMovableContentNodeIndex);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), effectiveNodeIndexOut);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), anchor);
        if (operations.pushedIntMask == operations.m16029p(determineMovableContentNodeIndex.getInts()) && operations.pushedObjectMask == operations.m16029p(determineMovableContentNodeIndex.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = determineMovableContentNodeIndex.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(determineMovableContentNodeIndex.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = determineMovableContentNodeIndex.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(determineMovableContentNodeIndex.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + determineMovableContentNodeIndex + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: m */
    public final void m15908m(Object[] nodes) {
        if (nodes.length == 0) {
            return;
        }
        Operations operations = this.operations;
        Operation.Downs downs = Operation.Downs.f25191c;
        operations.m16038D(downs);
        Operations.WriteScope.m16051f(Operations.WriteScope.m16046a(operations), Operation.ObjectParameter.m15996a(0), nodes);
        if (operations.pushedIntMask == operations.m16029p(downs.getInts()) && operations.pushedObjectMask == operations.m16029p(downs.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = downs.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(downs.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = downs.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(downs.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + downs + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: n */
    public final void m15909n(Function1 action, Composition composition) {
        Operations operations = this.operations;
        Operation.EndCompositionScope endCompositionScope = Operation.EndCompositionScope.f25192c;
        operations.m16038D(endCompositionScope);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), action);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), composition);
        if (operations.pushedIntMask == operations.m16029p(endCompositionScope.getInts()) && operations.pushedObjectMask == operations.m16029p(endCompositionScope.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = endCompositionScope.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(endCompositionScope.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = endCompositionScope.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(endCompositionScope.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + endCompositionScope + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: o */
    public final void m15910o() {
        this.operations.m16037C(Operation.EndCurrentGroup.f25193c);
    }

    /* JADX INFO: renamed from: p */
    public final void m15911p() {
        this.operations.m16037C(Operation.EndMovableContentPlacement.f25194c);
    }

    /* JADX INFO: renamed from: q */
    public final void m15912q(Anchor anchor) {
        Operations operations = this.operations;
        Operation.EnsureGroupStarted ensureGroupStarted = Operation.EnsureGroupStarted.f25195c;
        operations.m16038D(ensureGroupStarted);
        Operations.WriteScope.m16051f(Operations.WriteScope.m16046a(operations), Operation.ObjectParameter.m15996a(0), anchor);
        if (operations.pushedIntMask == operations.m16029p(ensureGroupStarted.getInts()) && operations.pushedObjectMask == operations.m16029p(ensureGroupStarted.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = ensureGroupStarted.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(ensureGroupStarted.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = ensureGroupStarted.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(ensureGroupStarted.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + ensureGroupStarted + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: r */
    public final void m15913r() {
        this.operations.m16037C(Operation.EnsureRootGroupStarted.f25196c);
    }

    /* JADX INFO: renamed from: s */
    public final void m15914s(ChangeList changeList, IntRef effectiveNodeIndex) {
        if (changeList.m15901f()) {
            Operations operations = this.operations;
            Operation.ApplyChangeList applyChangeList = Operation.ApplyChangeList.f25186c;
            operations.m16038D(applyChangeList);
            Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
            Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), changeList);
            Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), effectiveNodeIndex);
            if (operations.pushedIntMask == operations.m16029p(applyChangeList.getInts()) && operations.pushedObjectMask == operations.m16029p(applyChangeList.getObjects())) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int iM15985b = applyChangeList.getInts();
            int i3 = 0;
            for (int i4 = 0; i4 < iM15985b; i4++) {
                if (((1 << i4) & operations.pushedIntMask) != 0) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(applyChangeList.mo15988e(Operation.IntParameter.m15990a(i4)));
                    i3++;
                }
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder();
            int iM15987d = applyChangeList.getObjects();
            int i5 = 0;
            for (int i6 = 0; i6 < iM15987d; i6++) {
                if (((1 << i6) & operations.pushedObjectMask) != 0) {
                    if (i3 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(applyChangeList.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                    i5++;
                }
            }
            String string2 = sb2.toString();
            Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
            PreconditionsKt.m15369b("Error while pushing " + applyChangeList + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m15915t(Anchor anchor, SlotTable from) {
        Operations operations = this.operations;
        Operation.InsertSlots insertSlots = Operation.InsertSlots.f25198c;
        operations.m16038D(insertSlots);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), anchor);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), from);
        if (operations.pushedIntMask == operations.m16029p(insertSlots.getInts()) && operations.pushedObjectMask == operations.m16029p(insertSlots.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = insertSlots.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(insertSlots.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = insertSlots.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(insertSlots.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + insertSlots + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: u */
    public final void m15916u(Anchor anchor, SlotTable from, FixupList fixups) {
        Operations operations = this.operations;
        Operation.InsertSlotsWithFixups insertSlotsWithFixups = Operation.InsertSlotsWithFixups.f25199c;
        operations.m16038D(insertSlotsWithFixups);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), anchor);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), from);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(2), fixups);
        if (operations.pushedIntMask == operations.m16029p(insertSlotsWithFixups.getInts()) && operations.pushedObjectMask == operations.m16029p(insertSlotsWithFixups.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = insertSlotsWithFixups.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(insertSlotsWithFixups.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = insertSlotsWithFixups.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(insertSlotsWithFixups.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + insertSlotsWithFixups + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: v */
    public final void m15917v(int offset) {
        Operations operations = this.operations;
        Operation.MoveCurrentGroup moveCurrentGroup = Operation.MoveCurrentGroup.f25201c;
        operations.m16038D(moveCurrentGroup);
        Operations.WriteScope.m16050e(Operations.WriteScope.m16046a(operations), Operation.IntParameter.m15990a(0), offset);
        if (operations.pushedIntMask == operations.m16029p(moveCurrentGroup.getInts()) && operations.pushedObjectMask == operations.m16029p(moveCurrentGroup.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = moveCurrentGroup.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(moveCurrentGroup.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = moveCurrentGroup.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(moveCurrentGroup.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + moveCurrentGroup + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: w */
    public final void m15918w(int to, int from, int count) {
        Operations operations = this.operations;
        Operation.MoveNode moveNode = Operation.MoveNode.f25202c;
        operations.m16038D(moveNode);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16050e(operationsM16046a, Operation.IntParameter.m15990a(1), to);
        Operations.WriteScope.m16050e(operationsM16046a, Operation.IntParameter.m15990a(0), from);
        Operations.WriteScope.m16050e(operationsM16046a, Operation.IntParameter.m15990a(2), count);
        if (operations.pushedIntMask == operations.m16029p(moveNode.getInts()) && operations.pushedObjectMask == operations.m16029p(moveNode.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = moveNode.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(moveNode.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = moveNode.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(moveNode.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + moveNode + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: x */
    public final void m15919x(ControlledComposition composition, CompositionContext parentContext, MovableContentStateReference reference) {
        Operations operations = this.operations;
        Operation.ReleaseMovableGroupAtCurrent releaseMovableGroupAtCurrent = Operation.ReleaseMovableGroupAtCurrent.f25205c;
        operations.m16038D(releaseMovableGroupAtCurrent);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), composition);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), parentContext);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(2), reference);
        if (operations.pushedIntMask == operations.m16029p(releaseMovableGroupAtCurrent.getInts()) && operations.pushedObjectMask == operations.m16029p(releaseMovableGroupAtCurrent.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = releaseMovableGroupAtCurrent.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(releaseMovableGroupAtCurrent.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = releaseMovableGroupAtCurrent.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(releaseMovableGroupAtCurrent.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + releaseMovableGroupAtCurrent + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: y */
    public final void m15920y(RememberObserver value) {
        Operations operations = this.operations;
        Operation.Remember remember = Operation.Remember.f25206c;
        operations.m16038D(remember);
        Operations.WriteScope.m16051f(Operations.WriteScope.m16046a(operations), Operation.ObjectParameter.m15996a(0), value);
        if (operations.pushedIntMask == operations.m16029p(remember.getInts()) && operations.pushedObjectMask == operations.m16029p(remember.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iM15985b = remember.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < iM15985b; i4++) {
            if (((1 << i4) & operations.pushedIntMask) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(remember.mo15988e(Operation.IntParameter.m15990a(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int iM15987d = remember.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < iM15987d; i6++) {
            if (((1 << i6) & operations.pushedObjectMask) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(remember.mo15989f(Operation.ObjectParameter.m15996a(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + remember + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    /* JADX INFO: renamed from: z */
    public final void m15921z() {
        this.operations.m16037C(Operation.RemoveCurrentGroup.f25207c);
    }
}
