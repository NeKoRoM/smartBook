package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.runtime.DerivedSnapshotState, reason: from toString */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001.B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJA\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010\u0018\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006/"}, m150671d2 = {"Landroidx/compose/runtime/DerivedSnapshotState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/DerivedState;", "Lkotlin/Function0;", "calculation", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "policy", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SnapshotMutationPolicy;)V", "Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "readable", "Landroidx/compose/runtime/snapshots/Snapshot;", "snapshot", "", "forceDependencyReads", "B", "(Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;Landroidx/compose/runtime/snapshots/Snapshot;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "", "C", "()Ljava/lang/String;", "Landroidx/compose/runtime/snapshots/StateRecord;", "A", "(Landroidx/compose/runtime/snapshots/Snapshot;)Landroidx/compose/runtime/snapshots/StateRecord;", "value", "", "h", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "toString", "c", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/SnapshotMutationPolicy;", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "f", "Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "first", "l", "()Landroidx/compose/runtime/snapshots/StateRecord;", "firstStateRecord", "getValue", "()Ljava/lang/Object;", "Landroidx/compose/runtime/DerivedState$Record;", "t", "()Landroidx/compose/runtime/DerivedState$Record;", "currentRecord", "ResultRecord", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class DerivedState<T> extends StateObjectImpl implements androidx.compose.runtime.DerivedState<T> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function0 calculation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SnapshotMutationPolicy policy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ResultRecord first = new ResultRecord();

    /* JADX INFO: renamed from: androidx.compose.runtime.DerivedSnapshotState$ResultRecord */
    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0007\u0018\u0000 6*\u0004\b\u0001\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003:\u00017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00132\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001b\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR(\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00103\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0016\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001aR\u0014\u00105\u001a\u00028\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010,¨\u00068"}, m150671d2 = {"Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/DerivedState$Record;", "<init>", "()V", "value", "", "c", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/DerivedState;", "derivedState", "Landroidx/compose/runtime/snapshots/Snapshot;", "snapshot", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/runtime/DerivedState;Landroidx/compose/runtime/snapshots/Snapshot;)Z", "", "l", "(Landroidx/compose/runtime/DerivedState;Landroidx/compose/runtime/snapshots/Snapshot;)I", "I", "getValidSnapshotId", "()I", TtmlNode.TAG_P, "(I)V", "validSnapshotId", "getValidSnapshotWriteCount", CampaignEx.JSON_KEY_AD_Q, "validSnapshotWriteCount", "Landroidx/collection/ObjectIntMap;", "Landroidx/compose/runtime/snapshots/StateObject;", "e", "Landroidx/collection/ObjectIntMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/collection/ObjectIntMap;", "m", "(Landroidx/collection/ObjectIntMap;)V", "dependencies", "", "f", "Ljava/lang/Object;", "j", "()Ljava/lang/Object;", C13832nb.f102296q, "(Ljava/lang/Object;)V", "result", "g", "getResultHash", "o", "resultHash", "a", "currentValue", "h", "Companion", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class ResultRecord<T> extends StateRecord implements androidx.compose.runtime.DerivedState.Record<T> {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: i */
        public static final int f24742i = 8;

        /* JADX INFO: renamed from: j */
        private static final Object f24743j = new Object();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int validSnapshotId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int validSnapshotWriteCount;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private ObjectIntMap dependencies = ObjectIntMapKt.m2565a();

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private Object result = f24743j;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private int resultHash;

        /* JADX INFO: renamed from: androidx.compose.runtime.DerivedSnapshotState$ResultRecord$Companion, reason: from kotlin metadata */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord$Companion;", "", "<init>", "()V", "Unset", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Object m15213a() {
                return ResultRecord.f24743j;
            }
        }

        @Override // androidx.compose.runtime.DerivedState.Record
        /* JADX INFO: renamed from: a, reason: from getter */
        public Object getResult() {
            return this.result;
        }

        @Override // androidx.compose.runtime.DerivedState.Record
        /* JADX INFO: renamed from: b, reason: from getter */
        public ObjectIntMap getDependencies() {
            return this.dependencies;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        /* JADX INFO: renamed from: c */
        public void mo7979c(StateRecord value) {
            Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            ResultRecord resultRecord = (ResultRecord) value;
            m15208m(resultRecord.getDependencies());
            this.result = resultRecord.result;
            this.resultHash = resultRecord.resultHash;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        /* JADX INFO: renamed from: d */
        public StateRecord mo7980d() {
            return new ResultRecord();
        }

        /* JADX INFO: renamed from: j */
        public final Object m15205j() {
            return this.result;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m15206k(androidx.compose.runtime.DerivedState derivedState, Snapshot snapshot) {
            boolean z2;
            boolean z3;
            synchronized (SnapshotKt.m16713I()) {
                z2 = true;
                z3 = (this.validSnapshotId == snapshot.getId() && this.validSnapshotWriteCount == snapshot.getWriteCount()) ? false : true;
            }
            if (this.result == f24743j || (z3 && this.resultHash != m15207l(derivedState, snapshot))) {
                z2 = false;
            }
            if (z2 && z3) {
                synchronized (SnapshotKt.m16713I()) {
                    this.validSnapshotId = snapshot.getId();
                    this.validSnapshotWriteCount = snapshot.getWriteCount();
                    Unit unit = Unit.f175455a;
                }
            }
            return z2;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00a4 A[Catch: all -> 0x007c, LOOP:1: B:16:0x003c->B:38:0x00a4, LOOP_END, TryCatch #1 {all -> 0x007c, blocks: (B:13:0x002f, B:16:0x003c, B:18:0x004c, B:20:0x0058, B:22:0x0062, B:25:0x0071, B:27:0x0075, B:31:0x0086, B:30:0x007e, B:32:0x0094, B:40:0x00a8, B:38:0x00a4), top: B:62:0x002f }] */
        /* JADX WARN: Code duplicated, block: B:66:0x00a0 A[EDGE_INSN: B:66:0x00a0->B:36:0x00a0 BREAK  A[LOOP:1: B:16:0x003c->B:38:0x00a4], SYNTHETIC] */
        /* JADX INFO: renamed from: l */
        public final int m15207l(androidx.compose.runtime.DerivedState derivedState, Snapshot snapshot) {
            ObjectIntMap dependencies;
            int i3;
            synchronized (SnapshotKt.m16713I()) {
                dependencies = getDependencies();
            }
            char c3 = 7;
            if (!dependencies.m2564h()) {
                return 7;
            }
            MutableVector mutableVectorM15820c = SnapshotStateKt.m15820c();
            int size = mutableVectorM15820c.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM15820c.getContent();
                int i4 = 0;
                do {
                    ((DerivedStateObserver) content[i4]).mo15058b(derivedState);
                    i4++;
                } while (i4 < size);
            }
            try {
                Object[] objArr = dependencies.keys;
                int[] iArr = dependencies.values;
                long[] jArr = dependencies.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    int iM14853c = 7;
                    while (true) {
                        long j3 = jArr[i5];
                        if ((((~j3) << c3) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i5 != length) {
                                break;
                                break;
                            }
                            i5++;
                            c3 = 7;
                        } else {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j3 & 255) < 128) {
                                    int i8 = (i5 << 3) + i7;
                                    StateObject stateObject = (StateObject) objArr[i8];
                                    if (iArr[i8] == 1) {
                                        StateRecord stateRecordM15199A = stateObject instanceof DerivedState ? ((DerivedState) stateObject).m15199A(snapshot) : SnapshotKt.m16711G(stateObject.getFirstStateRecord(), snapshot);
                                        iM14853c = (((iM14853c * 31) + ActualJvm_jvmKt.m14853c(stateRecordM15199A)) * 31) + stateRecordM15199A.getSnapshotId();
                                    }
                                }
                                j3 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                            if (i5 != length) {
                                break;
                            }
                            i5++;
                            c3 = 7;
                        }
                    }
                    i3 = iM14853c;
                } else {
                    i3 = 7;
                }
                Unit unit = Unit.f175455a;
                int size2 = mutableVectorM15820c.getSize();
                if (size2 <= 0) {
                    return i3;
                }
                Object[] content2 = mutableVectorM15820c.getContent();
                int i9 = 0;
                do {
                    ((DerivedStateObserver) content2[i9]).mo15057a(derivedState);
                    i9++;
                } while (i9 < size2);
                return i3;
            } catch (Throwable th) {
                int size3 = mutableVectorM15820c.getSize();
                if (size3 > 0) {
                    Object[] content3 = mutableVectorM15820c.getContent();
                    int i10 = 0;
                    do {
                        ((DerivedStateObserver) content3[i10]).mo15057a(derivedState);
                        i10++;
                    } while (i10 < size3);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: m */
        public void m15208m(ObjectIntMap objectIntMap) {
            this.dependencies = objectIntMap;
        }

        /* JADX INFO: renamed from: n */
        public final void m15209n(Object obj) {
            this.result = obj;
        }

        /* JADX INFO: renamed from: o */
        public final void m15210o(int i3) {
            this.resultHash = i3;
        }

        /* JADX INFO: renamed from: p */
        public final void m15211p(int i3) {
            this.validSnapshotId = i3;
        }

        /* JADX INFO: renamed from: q */
        public final void m15212q(int i3) {
            this.validSnapshotWriteCount = i3;
        }
    }

    public DerivedState(Function0 function0, SnapshotMutationPolicy snapshotMutationPolicy) {
        this.calculation = function0;
        this.policy = snapshotMutationPolicy;
    }

    /* JADX INFO: renamed from: B */
    private final ResultRecord m15197B(ResultRecord readable, Snapshot snapshot, boolean forceDependencyReads, Function0 calculation) {
        Snapshot.Companion companion;
        SnapshotMutationPolicy policy;
        int i3;
        ResultRecord resultRecord = readable;
        if (!resultRecord.m15206k(this, snapshot)) {
            int i4 = 0;
            final MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap(0, 1, null);
            final IntRef intRef = (IntRef) SnapshotStateKt__DerivedStateKt.f25089a.m15858a();
            if (intRef == null) {
                intRef = new IntRef(0);
                SnapshotStateKt__DerivedStateKt.f25089a.m15859b(intRef);
            }
            final int element = intRef.getElement();
            MutableVector mutableVectorM15820c = SnapshotStateKt.m15820c();
            int size = mutableVectorM15820c.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM15820c.getContent();
                int i5 = 0;
                while (true) {
                    ((DerivedStateObserver) content[i5]).mo15058b(this);
                    int i6 = i5 + 1;
                    if (i6 >= size) {
                        break;
                    }
                    i5 = i6;
                }
            }
            try {
                intRef.m16526b(element + 1);
                Object objM16672h = Snapshot.INSTANCE.m16672h(new Function1<Object, Unit>() { // from class: androidx.compose.runtime.DerivedSnapshotState$currentRecord$result$1$1$result$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15214b(Object obj) {
                        if (obj == this.f24749g) {
                            throw new IllegalStateException("A derived state calculation cannot read itself");
                        }
                        if (obj instanceof StateObject) {
                            int element2 = intRef.getElement();
                            MutableObjectIntMap mutableObjectIntMap2 = mutableObjectIntMap;
                            mutableObjectIntMap2.m2477s(obj, Math.min(element2 - element, mutableObjectIntMap2.m2561e(obj, Integer.MAX_VALUE)));
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m15214b(obj);
                        return Unit.f175455a;
                    }
                }, null, calculation);
                intRef.m16526b(element);
                int size2 = mutableVectorM15820c.getSize();
                if (size2 > 0) {
                    Object[] content2 = mutableVectorM15820c.getContent();
                    do {
                        ((DerivedStateObserver) content2[i4]).mo15057a(this);
                        i4++;
                    } while (i4 < size2);
                }
                synchronized (SnapshotKt.m16713I()) {
                    try {
                        companion = Snapshot.INSTANCE;
                        Snapshot snapshotM16667c = companion.m16667c();
                        if (readable.m15205j() == ResultRecord.INSTANCE.m15213a() || (policy = getPolicy()) == null || !policy.mo8007a(objM16672h, readable.m15205j())) {
                            resultRecord = (ResultRecord) SnapshotKt.m16719O(this.first, this, snapshotM16667c);
                            resultRecord.m15208m(mutableObjectIntMap);
                            resultRecord.m15210o(resultRecord.m15207l(this, snapshotM16667c));
                            resultRecord.m15209n(objM16672h);
                        } else {
                            resultRecord.m15208m(mutableObjectIntMap);
                            resultRecord.m15210o(resultRecord.m15207l(this, snapshotM16667c));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                IntRef intRef2 = (IntRef) SnapshotStateKt__DerivedStateKt.f25089a.m15858a();
                if (intRef2 != null && intRef2.getElement() == 0) {
                    companion.m16671g();
                    synchronized (SnapshotKt.m16713I()) {
                        Snapshot snapshotM16667c2 = companion.m16667c();
                        resultRecord.m15211p(snapshotM16667c2.getId());
                        resultRecord.m15212q(snapshotM16667c2.getWriteCount());
                        Unit unit = Unit.f175455a;
                    }
                }
                return resultRecord;
            } catch (Throwable th2) {
                int size3 = mutableVectorM15820c.getSize();
                if (size3 > 0) {
                    Object[] content3 = mutableVectorM15820c.getContent();
                    do {
                        ((DerivedStateObserver) content3[i4]).mo15057a(this);
                        i4++;
                    } while (i4 < size3);
                }
                throw th2;
            }
        }
        if (forceDependencyReads) {
            MutableVector mutableVectorM15820c2 = SnapshotStateKt.m15820c();
            int size4 = mutableVectorM15820c2.getSize();
            if (size4 > 0) {
                Object[] content4 = mutableVectorM15820c2.getContent();
                int i7 = 0;
                do {
                    ((DerivedStateObserver) content4[i7]).mo15058b(this);
                    i7++;
                } while (i7 < size4);
            }
            try {
                ObjectIntMap dependencies = readable.getDependencies();
                IntRef intRef3 = (IntRef) SnapshotStateKt__DerivedStateKt.f25089a.m15858a();
                if (intRef3 == null) {
                    intRef3 = new IntRef(0);
                    SnapshotStateKt__DerivedStateKt.f25089a.m15859b(intRef3);
                }
                int element2 = intRef3.getElement();
                Object[] objArr = dependencies.keys;
                int[] iArr = dependencies.values;
                long[] jArr = dependencies.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j3 = jArr[i8];
                        long[] jArr2 = jArr;
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i9 = 8 - ((~(i8 - length)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((j3 & 255) < 128) {
                                    int i11 = (i8 << 3) + i10;
                                    StateObject stateObject = (StateObject) objArr[i11];
                                    intRef3.m16526b(element2 + iArr[i11]);
                                    Function1 readObserver = snapshot.getReadObserver();
                                    if (readObserver != null) {
                                        readObserver.invoke(stateObject);
                                    }
                                }
                                j3 >>= 8;
                            }
                            i3 = 1;
                            if (i9 != 8) {
                                break;
                            }
                        } else {
                            i3 = 1;
                        }
                        if (i8 == length) {
                            break;
                        }
                        i8 += i3;
                        jArr = jArr2;
                    }
                }
                intRef3.m16526b(element2);
                Unit unit2 = Unit.f175455a;
                int size5 = mutableVectorM15820c2.getSize();
                if (size5 > 0) {
                    Object[] content5 = mutableVectorM15820c2.getContent();
                    int i12 = 0;
                    do {
                        ((DerivedStateObserver) content5[i12]).mo15057a(this);
                        i12++;
                    } while (i12 < size5);
                }
            } catch (Throwable th3) {
                int size6 = mutableVectorM15820c2.getSize();
                if (size6 > 0) {
                    Object[] content6 = mutableVectorM15820c2.getContent();
                    int i13 = 0;
                    do {
                        ((DerivedStateObserver) content6[i13]).mo15057a(this);
                        i13++;
                    } while (i13 < size6);
                }
                throw th3;
            }
        }
        return resultRecord;
    }

    /* JADX INFO: renamed from: C */
    private final String m15198C() {
        ResultRecord resultRecord = (ResultRecord) SnapshotKt.m16710F(this.first);
        return resultRecord.m15206k(this, Snapshot.INSTANCE.m16667c()) ? String.valueOf(resultRecord.m15205j()) : "<Not calculated>";
    }

    /* JADX INFO: renamed from: A */
    public final StateRecord m15199A(Snapshot snapshot) {
        return m15197B((ResultRecord) SnapshotKt.m16711G(this.first, snapshot), snapshot, false, this.calculation);
    }

    @Override // androidx.compose.runtime.DerivedState
    /* JADX INFO: renamed from: d, reason: from getter */
    public SnapshotMutationPolicy getPolicy() {
        return this.policy;
    }

    @Override // androidx.compose.runtime.State
    public Object getValue() {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Function1 readObserver = companion.m16667c().getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(this);
        }
        Snapshot snapshotM16667c = companion.m16667c();
        return m15197B((ResultRecord) SnapshotKt.m16711G(this.first, snapshotM16667c), snapshotM16667c, true, this.calculation).m15205j();
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: h */
    public void mo7969h(StateRecord value) {
        Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.first = (ResultRecord) value;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: l */
    public StateRecord getFirstStateRecord() {
        return this.first;
    }

    @Override // androidx.compose.runtime.DerivedState
    /* JADX INFO: renamed from: t */
    public androidx.compose.runtime.DerivedState.Record mo15201t() {
        Snapshot snapshotM16667c = Snapshot.INSTANCE.m16667c();
        return m15197B((ResultRecord) SnapshotKt.m16711G(this.first, snapshotM16667c), snapshotM16667c, false, this.calculation);
    }

    public String toString() {
        return "DerivedState(value=" + m15198C() + ")@" + hashCode();
    }
}
