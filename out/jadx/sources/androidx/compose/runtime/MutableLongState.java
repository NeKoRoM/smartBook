package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.runtime.SnapshotMutableLongStateImpl, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001#B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006$"}, m150671d2 = {"Landroidx/compose/runtime/SnapshotMutableLongStateImpl;", "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/MutableLongState;", "Landroidx/compose/runtime/snapshots/SnapshotMutableState;", "", "value", "<init>", "(J)V", "Landroidx/compose/runtime/snapshots/StateRecord;", "", "h", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "previous", "current", "applied", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;)Landroidx/compose/runtime/snapshots/StateRecord;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/SnapshotMutableLongStateImpl$LongStateStateRecord;", "c", "Landroidx/compose/runtime/SnapshotMutableLongStateImpl$LongStateStateRecord;", "next", "l", "()Landroidx/compose/runtime/snapshots/StateRecord;", "firstStateRecord", "e", "()J", "r", "longValue", "Landroidx/compose/runtime/SnapshotMutationPolicy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "policy", "LongStateStateRecord", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class MutableLongState extends StateObjectImpl implements androidx.compose.runtime.MutableLongState, SnapshotMutableState<Long> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private LongStateStateRecord next;

    /* JADX INFO: renamed from: androidx.compose.runtime.SnapshotMutableLongStateImpl$LongStateStateRecord */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/runtime/SnapshotMutableLongStateImpl$LongStateStateRecord;", "Landroidx/compose/runtime/snapshots/StateRecord;", "", "value", "<init>", "(J)V", "", "c", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/snapshots/StateRecord;", "J", "i", "()J", "j", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class LongStateStateRecord extends StateRecord {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private long value;

        public LongStateStateRecord(long j3) {
            this.value = j3;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        /* JADX INFO: renamed from: c */
        public void mo7979c(StateRecord value) {
            Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
            this.value = ((LongStateStateRecord) value).value;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        /* JADX INFO: renamed from: d */
        public StateRecord mo7980d() {
            return new LongStateStateRecord(this.value);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final long getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: j */
        public final void m15813j(long j3) {
            this.value = j3;
        }
    }

    public MutableLongState(long j3) {
        LongStateStateRecord longStateStateRecord = new LongStateStateRecord(j3);
        if (Snapshot.INSTANCE.m16669e()) {
            LongStateStateRecord longStateStateRecord2 = new LongStateStateRecord(j3);
            longStateStateRecord2.m16875h(1);
            longStateStateRecord.m16874g(longStateStateRecord2);
        }
        this.next = longStateStateRecord;
    }

    @Override // androidx.compose.runtime.MutableLongState
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo15328b(long j3) {
        AbstractC1404g.m16454c(this, j3);
    }

    @Override // androidx.compose.runtime.snapshots.SnapshotMutableState
    /* JADX INFO: renamed from: d */
    public SnapshotMutationPolicy getPolicy() {
        return SnapshotStateKt.m15834q();
    }

    @Override // androidx.compose.runtime.MutableLongState, androidx.compose.runtime.LongState
    /* JADX INFO: renamed from: e */
    public long mo15284e() {
        return ((LongStateStateRecord) SnapshotKt.m16728X(this.next, this)).getValue();
    }

    @Override // androidx.compose.runtime.MutableLongState, androidx.compose.runtime.State
    public /* synthetic */ Long getValue() {
        return AbstractC1404g.m16452a(this);
    }

    @Override // androidx.compose.runtime.State
    public /* bridge */ /* synthetic */ Object getValue() {
        return getValue();
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: h */
    public void mo7969h(StateRecord value) {
        Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.next = (LongStateStateRecord) value;
    }

    @Override // androidx.compose.runtime.snapshots.StateObjectImpl, androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: k */
    public StateRecord mo7970k(StateRecord previous, StateRecord current, StateRecord applied) {
        Intrinsics.m151742h(current, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        Intrinsics.m151742h(applied, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        if (((LongStateStateRecord) current).getValue() == ((LongStateStateRecord) applied).getValue()) {
            return current;
        }
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: l */
    public StateRecord getFirstStateRecord() {
        return this.next;
    }

    @Override // androidx.compose.runtime.MutableLongState
    /* JADX INFO: renamed from: r */
    public void mo15329r(long j3) {
        Snapshot snapshotM16667c;
        LongStateStateRecord longStateStateRecord = (LongStateStateRecord) SnapshotKt.m16710F(this.next);
        if (longStateStateRecord.getValue() != j3) {
            LongStateStateRecord longStateStateRecord2 = this.next;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                ((LongStateStateRecord) SnapshotKt.m16723S(longStateStateRecord2, this, snapshotM16667c, longStateStateRecord)).m15813j(j3);
                Unit unit = Unit.f175455a;
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        }
    }

    @Override // androidx.compose.runtime.MutableState
    public /* bridge */ /* synthetic */ void setValue(Object obj) {
        mo15328b(((Number) obj).longValue());
    }

    public String toString() {
        return "MutableLongState(value=" + ((LongStateStateRecord) SnapshotKt.m16710F(this.next)).getValue() + ")@" + hashCode();
    }
}
