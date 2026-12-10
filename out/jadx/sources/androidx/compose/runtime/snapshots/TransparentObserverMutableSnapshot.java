package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.ActualJvm_jvmKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u00172\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001b\u001a\u00020\u00012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u001d\u0010\u000eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0017H\u0010¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0017H\u0010¢\u0006\u0004\b\"\u0010!R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&RF\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010@VX\u0090\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b&\u0010-RF\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010@VX\u0090\u000e¢\u0006\u0012\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,\"\u0004\b0\u0010-R\u001a\u00104\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010+\u001a\u0004\b2\u00103R\u0014\u00107\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R$\u0010=\u001a\u0002082\u0006\u00109\u001a\u0002088V@PX\u0096\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b'\u0010<R$\u0010B\u001a\u00020>2\u0006\u00109\u001a\u00020>8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\b)\u0010AR4\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010C2\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010C8P@VX\u0090\u000e¢\u0006\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010J\u001a\u0002082\u0006\u00109\u001a\u0002088P@PX\u0090\u000e¢\u0006\f\u001a\u0004\bI\u0010;\"\u0004\b.\u0010<R\u0014\u0010M\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006N"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/TransparentObserverMutableSnapshot;", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "parentSnapshot", "Lkotlin/Function1;", "", "", "specifiedReadObserver", "specifiedWriteObserver", "", "mergeParentObservers", "ownsParentSnapshot", "<init>", "(Landroidx/compose/runtime/snapshots/MutableSnapshot;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZ)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "E", "()Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "Landroidx/compose/runtime/snapshots/StateObject;", "state", TtmlNode.TAG_P, "(Landroidx/compose/runtime/snapshots/StateObject;)V", "readObserver", "Landroidx/compose/runtime/snapshots/Snapshot;", "x", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "writeObserver", "S", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;", "o", "snapshot", "", "X", "(Landroidx/compose/runtime/snapshots/Snapshot;)Ljava/lang/Void;", "Y", "s", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "t", "Z", "u", "<set-?>", "v", "Lkotlin/jvm/functions/Function1;", "J", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "w", CampaignEx.JSON_KEY_AD_K, "a0", "", "W", "()J", "threadId", "V", "()Landroidx/compose/runtime/snapshots/MutableSnapshot;", "currentSnapshot", "", "value", "f", "()I", "(I)V", "id", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "g", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "invalid", "Landroidx/collection/MutableScatterSet;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Landroidx/collection/MutableScatterSet;", "R", "(Landroidx/collection/MutableScatterSet;)V", "modified", "j", "writeCount", "i", "()Z", "readOnly", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TransparentObserverMutableSnapshot extends MutableSnapshot {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final MutableSnapshot parentSnapshot;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final boolean mergeParentObservers;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final boolean ownsParentSnapshot;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private Function1 readObserver;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Function1 writeObserver;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final long threadId;

    public TransparentObserverMutableSnapshot(MutableSnapshot mutableSnapshot, Function1 function1, Function1 function2, boolean z2, boolean z3) {
        Function1 writeObserver;
        Function1 function1Mo16628h;
        super(0, SnapshotIdSet.INSTANCE.m16703a(), SnapshotKt.m16715K(function1, (mutableSnapshot == null || (function1Mo16628h = mutableSnapshot.getReadObserver()) == null) ? ((GlobalSnapshot) SnapshotKt.f25791j.get()).getReadObserver() : function1Mo16628h, z2), SnapshotKt.m16717M(function2, (mutableSnapshot == null || (writeObserver = mutableSnapshot.getWriteObserver()) == null) ? ((GlobalSnapshot) SnapshotKt.f25791j.get()).getWriteObserver() : writeObserver));
        this.parentSnapshot = mutableSnapshot;
        this.mergeParentObservers = z2;
        this.ownsParentSnapshot = z3;
        this.readObserver = super.getReadObserver();
        this.writeObserver = super.getWriteObserver();
        this.threadId = ActualJvm_jvmKt.m14851a();
    }

    /* JADX INFO: renamed from: V */
    private final MutableSnapshot m16882V() {
        MutableSnapshot mutableSnapshot = this.parentSnapshot;
        return mutableSnapshot == null ? (MutableSnapshot) SnapshotKt.f25791j.get() : mutableSnapshot;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    /* JADX INFO: renamed from: E */
    public SnapshotApplyResult mo16593E() {
        return m16882V().mo16593E();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    /* JADX INFO: renamed from: G */
    public MutableScatterSet getModified() {
        return m16882V().getModified();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: J, reason: from getter and merged with bridge method [inline-methods] */
    public Function1 getReadObserver() {
        return this.readObserver;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    /* JADX INFO: renamed from: R */
    public void mo16626R(MutableScatterSet mutableScatterSet) {
        SnapshotStateMapKt.m16816b();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    /* JADX INFO: renamed from: S */
    public MutableSnapshot mo16594S(Function1 readObserver, Function1 writeObserver) {
        Function1 function1M16716L = SnapshotKt.m16716L(readObserver, getReadObserver(), false, 4, null);
        Function1 function1M16717M = SnapshotKt.m16717M(writeObserver, getWriteObserver());
        return !this.mergeParentObservers ? new TransparentObserverMutableSnapshot(m16882V().mo16594S(null, function1M16717M), function1M16716L, function1M16717M, false, true) : m16882V().mo16594S(function1M16716L, function1M16717M);
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final long getThreadId() {
        return this.threadId;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Void mo16598m(Snapshot snapshot) {
        SnapshotStateMapKt.m16816b();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public Void mo16599n(Snapshot snapshot) {
        SnapshotStateMapKt.m16816b();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: Z */
    public void m16886Z(Function1 function1) {
        this.readObserver = function1;
    }

    /* JADX INFO: renamed from: a0 */
    public void m16887a0(Function1 function1) {
        this.writeObserver = function1;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: d */
    public void mo16597d() {
        MutableSnapshot mutableSnapshot;
        m16657t(true);
        if (!this.ownsParentSnapshot || (mutableSnapshot = this.parentSnapshot) == null) {
            return;
        }
        mutableSnapshot.mo16597d();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: f */
    public int getId() {
        return m16882V().getId();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: g */
    public SnapshotIdSet getInvalid() {
        return m16882V().getInvalid();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: i */
    public boolean mo16629i() {
        return m16882V().mo16629i();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: j */
    public int getWriteCount() {
        return m16882V().getWriteCount();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: k, reason: from getter */
    public Function1 getWriteObserver() {
        return this.writeObserver;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: o */
    public void mo16600o() {
        m16882V().mo16600o();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: p */
    public void mo16632p(StateObject state) {
        m16882V().mo16632p(state);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: u */
    public void mo16658u(int i3) {
        SnapshotStateMapKt.m16816b();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: v */
    public void mo16659v(SnapshotIdSet snapshotIdSet) {
        SnapshotStateMapKt.m16816b();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: w */
    public void mo16634w(int i3) {
        m16882V().mo16634w(i3);
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: x */
    public Snapshot mo16601x(Function1 readObserver) {
        Function1 function1M16716L = SnapshotKt.m16716L(readObserver, getReadObserver(), false, 4, null);
        return !this.mergeParentObservers ? SnapshotKt.m16708D(m16882V().mo16601x(null), function1M16716L, true) : m16882V().mo16601x(function1M16716L);
    }
}
