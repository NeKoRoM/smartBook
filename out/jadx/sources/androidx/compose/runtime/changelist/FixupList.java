package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.RememberManager;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J)\u0010\u000f\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0018\u001a\u00020\u00072\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0003J@\u0010!\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u001b\"\u0004\b\u0001\u0010\u001c2\u0006\u0010\u001d\u001a\u00028\u00002\u001d\u0010 \u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u001e¢\u0006\u0002\b\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010(R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010(R\u0011\u0010-\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m150671d2 = {"Landroidx/compose/runtime/changelist/FixupList;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "<init>", "()V", "", "g", "()Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/Applier;", "applier", "Landroidx/compose/runtime/SlotWriter;", "slots", "Landroidx/compose/runtime/RememberManager;", "rememberManager", "e", "(Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V", "Lkotlin/Function0;", "", "factory", "", "insertIndex", "Landroidx/compose/runtime/Anchor;", "groupAnchor", "c", "(Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/Anchor;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "h", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "linePrefix", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/Operations;", "Landroidx/compose/runtime/changelist/Operations;", "operations", "pendingOperations", "f", "()I", "size", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FixupList extends OperationsDebugStringFormattable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Operations operations = new Operations();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Operations pendingOperations = new Operations();

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    /* JADX INFO: renamed from: a */
    public String mo15896a(String linePrefix) {
        StringBuilder sb = new StringBuilder();
        sb.append("FixupList instance containing " + m15981f() + " operations");
        if (sb.length() > 0) {
            sb.append(":\n" + this.operations.mo15896a(linePrefix));
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final void m15977b() {
        this.pendingOperations.m16039o();
        this.operations.m16039o();
    }

    /* JADX INFO: renamed from: c */
    public final void m15978c(Function0 factory, int insertIndex, Anchor groupAnchor) {
        Operations operations = this.operations;
        Operation.InsertNodeFixup insertNodeFixup = Operation.InsertNodeFixup.f25197c;
        operations.m16038D(insertNodeFixup);
        Operations operationsM16046a = Operations.WriteScope.m16046a(operations);
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(0), factory);
        Operations.WriteScope.m16050e(operationsM16046a, Operation.IntParameter.m15990a(0), insertIndex);
        int i3 = 1;
        Operations.WriteScope.m16051f(operationsM16046a, Operation.ObjectParameter.m15996a(1), groupAnchor);
        if (!(operations.pushedIntMask == operations.m16029p(insertNodeFixup.getInts()) && operations.pushedObjectMask == operations.m16029p(insertNodeFixup.getObjects()))) {
            StringBuilder sb = new StringBuilder();
            int iM15985b = insertNodeFixup.getInts();
            int i4 = 0;
            int i5 = 0;
            while (i5 < iM15985b) {
                if (((i3 << i5) & operations.pushedIntMask) != 0) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    sb.append(insertNodeFixup.mo15988e(Operation.IntParameter.m15990a(i5)));
                    i4++;
                }
                i5++;
                i3 = 1;
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder();
            int iM15987d = insertNodeFixup.getObjects();
            int i6 = 0;
            int i7 = 0;
            while (i7 < iM15987d) {
                if (((1 << i7) & operations.pushedObjectMask) != 0) {
                    if (i4 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(insertNodeFixup.mo15989f(Operation.ObjectParameter.m15996a(i7)));
                    i6++;
                }
                i7++;
                operations = operations;
            }
            String string2 = sb2.toString();
            Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
            PreconditionsKt.m15369b("Error while pushing " + insertNodeFixup + ". Not all arguments were provided. Missing " + i4 + " int arguments (" + string + ") and " + i6 + " object arguments (" + string2 + ").");
        }
        Operations operations2 = this.pendingOperations;
        Operation.PostInsertNodeFixup postInsertNodeFixup = Operation.PostInsertNodeFixup.f25204c;
        operations2.m16038D(postInsertNodeFixup);
        Operations operationsM16046a2 = Operations.WriteScope.m16046a(operations2);
        Operations.WriteScope.m16050e(operationsM16046a2, Operation.IntParameter.m15990a(0), insertIndex);
        Operations.WriteScope.m16051f(operationsM16046a2, Operation.ObjectParameter.m15996a(0), groupAnchor);
        if (operations2.pushedIntMask == operations2.m16029p(postInsertNodeFixup.getInts()) && operations2.pushedObjectMask == operations2.m16029p(postInsertNodeFixup.getObjects())) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        int iM15985b2 = postInsertNodeFixup.getInts();
        int i8 = 0;
        for (int i9 = 0; i9 < iM15985b2; i9++) {
            if (((1 << i9) & operations2.pushedIntMask) != 0) {
                if (i8 > 0) {
                    sb3.append(", ");
                }
                sb3.append(postInsertNodeFixup.mo15988e(Operation.IntParameter.m15990a(i9)));
                i8++;
            }
        }
        String string3 = sb3.toString();
        Intrinsics.m151743i(string3, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder();
        int iM15987d2 = postInsertNodeFixup.getObjects();
        int i10 = 0;
        int i11 = 0;
        while (i11 < iM15987d2) {
            if (((1 << i11) & operations2.pushedObjectMask) != 0) {
                if (i8 > 0) {
                    sb4.append(", ");
                }
                sb4.append(postInsertNodeFixup.mo15989f(Operation.ObjectParameter.m15996a(i11)));
                i10++;
            }
            i11++;
            operations2 = operations2;
        }
        String string4 = sb4.toString();
        Intrinsics.m151743i(string4, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.m15369b("Error while pushing " + postInsertNodeFixup + ". Not all arguments were provided. Missing " + i8 + " int arguments (" + string3 + ") and " + i10 + " object arguments (" + string4 + ").");
    }

    /* JADX INFO: renamed from: d */
    public final void m15979d() {
        if (!this.pendingOperations.m16043z()) {
            ComposerKt.m15097s("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.pendingOperations.m16036B(this.operations);
    }

    /* JADX INFO: renamed from: e */
    public final void m15980e(Applier applier, SlotWriter slots, RememberManager rememberManager) {
        if (!this.pendingOperations.m16042y()) {
            ComposerKt.m15097s("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.operations.m16040u(applier, slots, rememberManager);
    }

    /* JADX INFO: renamed from: f */
    public final int m15981f() {
        return this.operations.getOpCodesSize();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m15982g() {
        return this.operations.m16042y();
    }

    /* JADX INFO: renamed from: h */
    public final void m15983h(Object value, Function2 block) {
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
}
