package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Applier;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.RememberManager;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0016\b\u0000\u0018\u0000 U2\u00020\u0001:\u0003VWXB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u000fJ\u001e\u0010\u001a\u001a\u00020\u00042\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u000fJ\u001f\u0010\u001d\u001a\u00020\u0010*\u00060\u001bR\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u0010*\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\u0010\"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b$\u0010%J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020&¢\u0006\u0004\b)\u0010(J\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u0003J\u0017\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0013H\u0007¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0013¢\u0006\u0004\b.\u0010-J\u0015\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u0000¢\u0006\u0004\b0\u00101J)\u00108\u001a\u00020\t2\n\u00103\u001a\u0006\u0012\u0002\b\u0003022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0010H\u0017¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b<\u0010\u0012R\u001e\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010>R\u0016\u0010B\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010AR\u001e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010AR\u0016\u0010O\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010AR\u0016\u0010Q\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010AR\u0011\u0010T\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bR\u0010S\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Y"}, m150671d2 = {"Landroidx/compose/runtime/changelist/Operations;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "<init>", "()V", "", "currentSize", "requiredSize", "r", "(II)I", "", "s", "(I)V", "t", "paramCount", TtmlNode.TAG_P, "(I)I", "", "x", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/Operation;", "A", "()Landroidx/compose/runtime/changelist/Operation;", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD, "F", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Landroidx/compose/runtime/changelist/Operations$OpIterator;", "linePrefix", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/runtime/changelist/Operations$OpIterator;Ljava/lang/String;)Ljava/lang/String;", "", "v", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "E", "(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;", "", "y", "()Z", "z", "o", "operation", "D", "(Landroidx/compose/runtime/changelist/Operation;)V", "C", "other", "B", "(Landroidx/compose/runtime/changelist/Operations;)V", "Landroidx/compose/runtime/Applier;", "applier", "Landroidx/compose/runtime/SlotWriter;", "slots", "Landroidx/compose/runtime/RememberManager;", "rememberManager", "u", "(Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V", "toString", "()Ljava/lang/String;", "a", "", "[Landroidx/compose/runtime/changelist/Operation;", "opCodes", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "opCodesSize", "", "c", "[I", "intArgs", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "intArgsSize", "e", "[Ljava/lang/Object;", "objectArgs", "f", "objectArgsSize", "g", "pushedIntMask", "h", "pushedObjectMask", "w", "()I", "size", "i", "Companion", "OpIterator", "WriteScope", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Operations extends OperationsDebugStringFormattable {

    /* JADX INFO: renamed from: j */
    public static final int f25224j = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int opCodesSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int intArgsSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int objectArgsSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int pushedIntMask;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int pushedObjectMask;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Operation[] opCodes = new Operation[16];

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int[] intArgs = new int[16];

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Object[] objectArgs = new Object[16];

    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/runtime/changelist/Operations$OpIterator;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "<init>", "(Landroidx/compose/runtime/changelist/Operations;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "a", "(I)Ljava/lang/Object;", "I", "opIdx", "intIdx", "c", "objIdx", "Landroidx/compose/runtime/changelist/Operation;", "()Landroidx/compose/runtime/changelist/Operation;", "operation", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public final class OpIterator implements OperationArgContainer {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private int opIdx;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int intIdx;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int objIdx;

        public OpIterator() {
        }

        @Override // androidx.compose.runtime.changelist.OperationArgContainer
        /* JADX INFO: renamed from: a */
        public Object mo16003a(int parameter) {
            return Operations.this.objectArgs[this.objIdx + parameter];
        }

        @Override // androidx.compose.runtime.changelist.OperationArgContainer
        /* JADX INFO: renamed from: b */
        public int mo16004b(int parameter) {
            return Operations.this.intArgs[this.intIdx + parameter];
        }

        /* JADX INFO: renamed from: c */
        public final Operation m16044c() {
            Operation operation = Operations.this.opCodes[this.opIdx];
            Intrinsics.m151741g(operation);
            return operation;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m16045d() {
            if (this.opIdx >= Operations.this.opCodesSize) {
                return false;
            }
            Operation operationM16044c = m16044c();
            this.intIdx += operationM16044c.getInts();
            this.objIdx += operationM16044c.getObjects();
            int i3 = this.opIdx + 1;
            this.opIdx = i3;
            return i3 < Operations.this.opCodesSize;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u000f\u001a\u00020\n\"\u0004\b\u0000\u0010\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\t\u001a\u00028\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/runtime/changelist/Operations$WriteScope;", "", "Landroidx/compose/runtime/changelist/Operations;", "stack", "a", "(Landroidx/compose/runtime/changelist/Operations;)Landroidx/compose/runtime/changelist/Operations;", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD, "", "value", "", "e", "(Landroidx/compose/runtime/changelist/Operations;II)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "f", "(Landroidx/compose/runtime/changelist/Operations;ILjava/lang/Object;)V", "", "g", "(Landroidx/compose/runtime/changelist/Operations;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/changelist/Operations;)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/changelist/Operations;Ljava/lang/Object;)Z", "Landroidx/compose/runtime/changelist/Operations;", "Landroidx/compose/runtime/changelist/Operation;", "c", "(Landroidx/compose/runtime/changelist/Operations;)Landroidx/compose/runtime/changelist/Operation;", "operation", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @JvmInline
    @SourceDebugExtension
    public static final class WriteScope {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Operations stack;

        /* JADX INFO: renamed from: a */
        public static Operations m16046a(Operations operations) {
            return operations;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m16047b(Operations operations, Object obj) {
            return (obj instanceof WriteScope) && Intrinsics.m151739e(operations, ((WriteScope) obj).getStack());
        }

        /* JADX INFO: renamed from: c */
        public static final Operation m16048c(Operations operations) {
            return operations.m16012A();
        }

        /* JADX INFO: renamed from: d */
        public static int m16049d(Operations operations) {
            return operations.hashCode();
        }

        /* JADX INFO: renamed from: e */
        public static final void m16050e(Operations operations, int i3, int i4) {
            int i5 = 1 << i3;
            if (!((operations.pushedIntMask & i5) == 0)) {
                PreconditionsKt.m15369b("Already pushed argument " + m16048c(operations).mo15988e(i3));
            }
            operations.pushedIntMask |= i5;
            operations.intArgs[operations.m16014F(i3)] = i4;
        }

        /* JADX INFO: renamed from: f */
        public static final void m16051f(Operations operations, int i3, Object obj) {
            int i4 = 1 << i3;
            if (!((operations.pushedObjectMask & i4) == 0)) {
                PreconditionsKt.m15369b("Already pushed argument " + m16048c(operations).mo15989f(i3));
            }
            operations.pushedObjectMask |= i4;
            operations.objectArgs[operations.m16015G(i3)] = obj;
        }

        /* JADX INFO: renamed from: g */
        public static String m16052g(Operations operations) {
            return "WriteScope(stack=" + operations + ')';
        }

        public boolean equals(Object obj) {
            return m16047b(this.stack, obj);
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final /* synthetic */ Operations getStack() {
            return this.stack;
        }

        public int hashCode() {
            return m16049d(this.stack);
        }

        public String toString() {
            return m16052g(this.stack);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final Operation m16012A() {
        Operation operation = this.opCodes[this.opCodesSize - 1];
        Intrinsics.m151741g(operation);
        return operation;
    }

    /* JADX INFO: renamed from: E */
    private final String m16013E(Iterable iterable, final String str) {
        return CollectionsKt.m151091E0(iterable, ", ", C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, new Function1<Object, CharSequence>() { // from class: androidx.compose.runtime.changelist.Operations$toCollectionString$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Object obj) {
                return this.f25238g.m16034v(obj, str);
            }
        }, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final int m16014F(int parameter) {
        return (this.intArgsSize - m16012A().getInts()) + parameter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final int m16015G(int parameter) {
        return (this.objectArgsSize - m16012A().getObjects()) + parameter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final int m16029p(int paramCount) {
        if (paramCount == 0) {
            return 0;
        }
        return (-1) >>> (32 - paramCount);
    }

    /* JADX INFO: renamed from: q */
    private final String m16030q(OpIterator opIterator, String str) {
        Operation operationM16044c = opIterator.m16044c();
        if (operationM16044c.getInts() == 0 && operationM16044c.getObjects() == 0) {
            return operationM16044c.m15986c();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(operationM16044c.m15986c());
        sb.append('(');
        String strM16035x = m16035x(str);
        int iM15985b = operationM16044c.getInts();
        boolean z2 = true;
        for (int i3 = 0; i3 < iM15985b; i3++) {
            int iM15990a = Operation.IntParameter.m15990a(i3);
            String strMo15988e = operationM16044c.mo15988e(iM15990a);
            if (z2) {
                z2 = false;
            } else {
                sb.append(", ");
            }
            sb.append('\n');
            Intrinsics.m151743i(sb, "append('\\n')");
            sb.append(strM16035x);
            sb.append(strMo15988e);
            sb.append(" = ");
            sb.append(opIterator.mo16004b(iM15990a));
        }
        int iM15987d = operationM16044c.getObjects();
        for (int i4 = 0; i4 < iM15987d; i4++) {
            int iM15996a = Operation.ObjectParameter.m15996a(i4);
            String strMo15989f = operationM16044c.mo15989f(iM15996a);
            if (z2) {
                z2 = false;
            } else {
                sb.append(", ");
            }
            sb.append('\n');
            Intrinsics.m151743i(sb, "append('\\n')");
            sb.append(strM16035x);
            sb.append(strMo15989f);
            sb.append(" = ");
            sb.append(m16034v(opIterator.mo16003a(iM15996a), strM16035x));
        }
        sb.append('\n');
        Intrinsics.m151743i(sb, "append('\\n')");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: r */
    private final int m16031r(int currentSize, int requiredSize) {
        return RangesKt.m151903d(currentSize + RangesKt.m151907h(currentSize, 1024), requiredSize);
    }

    /* JADX INFO: renamed from: s */
    private final void m16032s(int requiredSize) {
        int[] iArr = this.intArgs;
        int length = iArr.length;
        if (requiredSize > length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, m16031r(length, requiredSize));
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.intArgs = iArrCopyOf;
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m16033t(int requiredSize) {
        Object[] objArr = this.objectArgs;
        int length = objArr.length;
        if (requiredSize > length) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, m16031r(length, requiredSize));
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.objectArgs = objArrCopyOf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final String m16034v(Object obj, String str) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof Object[]) {
            return m16013E(ArraysKt.m150966b0((Object[]) obj), str);
        }
        if (obj instanceof int[]) {
            return m16013E(ArraysKt.m150962Z((int[]) obj), str);
        }
        if (obj instanceof long[]) {
            return m16013E(ArraysKt.m150964a0((long[]) obj), str);
        }
        if (obj instanceof float[]) {
            return m16013E(ArraysKt.m150960Y((float[]) obj), str);
        }
        if (obj instanceof double[]) {
            return m16013E(ArraysKt.m150958X((double[]) obj), str);
        }
        if (obj instanceof Iterable) {
            return m16013E((Iterable) obj, str);
        }
        return obj instanceof OperationsDebugStringFormattable ? ((OperationsDebugStringFormattable) obj).mo15896a(str) : obj.toString();
    }

    /* JADX INFO: renamed from: x */
    private final String m16035x(String str) {
        return str + "    ";
    }

    /* JADX INFO: renamed from: B */
    public final void m16036B(Operations other) {
        if (m16042y()) {
            throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
        }
        Operation[] operationArr = this.opCodes;
        int i3 = this.opCodesSize - 1;
        this.opCodesSize = i3;
        Operation operation = operationArr[i3];
        Intrinsics.m151741g(operation);
        this.opCodes[this.opCodesSize] = null;
        other.m16038D(operation);
        int i4 = this.objectArgsSize;
        int i5 = other.objectArgsSize;
        int iM15987d = operation.getObjects();
        for (int i6 = 0; i6 < iM15987d; i6++) {
            i5--;
            i4--;
            Object[] objArr = other.objectArgs;
            Object[] objArr2 = this.objectArgs;
            objArr[i5] = objArr2[i4];
            objArr2[i4] = null;
        }
        int i7 = this.intArgsSize;
        int i8 = other.intArgsSize;
        int iM15985b = operation.getInts();
        for (int i9 = 0; i9 < iM15985b; i9++) {
            i8--;
            i7--;
            int[] iArr = other.intArgs;
            int[] iArr2 = this.intArgs;
            iArr[i8] = iArr2[i7];
            iArr2[i7] = 0;
        }
        this.objectArgsSize -= operation.getObjects();
        this.intArgsSize -= operation.getInts();
    }

    /* JADX INFO: renamed from: C */
    public final void m16037C(Operation operation) {
        if (!(operation.getInts() == 0 && operation.getObjects() == 0)) {
            PreconditionsKt.m15368a("Cannot push " + operation + " without arguments because it expects " + operation.getInts() + " ints and " + operation.getObjects() + " objects.");
        }
        m16038D(operation);
    }

    /* JADX INFO: renamed from: D */
    public final void m16038D(Operation operation) {
        this.pushedIntMask = 0;
        this.pushedObjectMask = 0;
        int i3 = this.opCodesSize;
        if (i3 == this.opCodes.length) {
            Object[] objArrCopyOf = Arrays.copyOf(this.opCodes, this.opCodesSize + RangesKt.m151907h(i3, 1024));
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.opCodes = (Operation[]) objArrCopyOf;
        }
        m16032s(this.intArgsSize + operation.getInts());
        m16033t(this.objectArgsSize + operation.getObjects());
        Operation[] operationArr = this.opCodes;
        int i4 = this.opCodesSize;
        this.opCodesSize = i4 + 1;
        operationArr[i4] = operation;
        this.intArgsSize += operation.getInts();
        this.objectArgsSize += operation.getObjects();
    }

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    /* JADX INFO: renamed from: a */
    public String mo15896a(String linePrefix) {
        StringBuilder sb = new StringBuilder();
        if (m16043z()) {
            OpIterator opIterator = new OpIterator();
            int i3 = 1;
            while (true) {
                sb.append(linePrefix);
                int i4 = i3 + 1;
                sb.append(i3);
                sb.append(". ");
                sb.append(m16030q(opIterator, linePrefix));
                Intrinsics.m151743i(sb, "append(value)");
                sb.append('\n');
                Intrinsics.m151743i(sb, "append('\\n')");
                if (!opIterator.m16045d()) {
                    break;
                }
                i3 = i4;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: o */
    public final void m16039o() {
        this.opCodesSize = 0;
        this.intArgsSize = 0;
        ArraysKt.m150888y(this.objectArgs, null, 0, this.objectArgsSize);
        this.objectArgsSize = 0;
    }

    public String toString() {
        return super.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m16040u(Applier applier, SlotWriter slots, RememberManager rememberManager) {
        if (m16043z()) {
            OpIterator opIterator = new OpIterator();
            do {
                opIterator.m16044c().mo15984a(opIterator, applier, slots, rememberManager);
            } while (opIterator.m16045d());
        }
        m16039o();
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getOpCodesSize() {
        return this.opCodesSize;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m16042y() {
        return getOpCodesSize() == 0;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m16043z() {
        return getOpCodesSize() != 0;
    }
}
