package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.ActualJvm_jvmKt;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 22\u00020\u0001:\u0001DB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\u00002\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0000H\u0011¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000H\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0010J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0000H ¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0000H ¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H ¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH ¢\u0006\u0004\b\u001d\u0010\nJ\u000f\u0010\u001e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001e\u0010\nJ\u000f\u0010\u001f\u001a\u00020\bH\u0010¢\u0006\u0004\b\u001f\u0010\nJ\u000f\u0010 \u001a\u00020\bH\u0010¢\u0006\u0004\b \u0010\nJ\u000f\u0010!\u001a\u00020\bH\u0000¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\bH\u0000¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\u0002H\u0000¢\u0006\u0004\b#\u0010$R\"\u0010\u0005\u001a\u00020\u00048\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010,\u001a\u0004\b-\u0010$\"\u0004\b.\u0010/R\"\u00106\u001a\u0002008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00108\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\t\u0010,\u0012\u0004\b7\u0010\nR$\u0010<\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00028P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b:\u0010$\"\u0004\b;\u0010/R\u0014\u0010>\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u00103R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b8 X¡\u0004¢\u0006\f\u0012\u0004\bA\u0010\n\u001a\u0004\b?\u0010@R\"\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b8 X \u0004¢\u0006\u0006\u001a\u0004\bB\u0010@\u0082\u0001\u0004EFGH¨\u0006I"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/Snapshot;", "", "", "id", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "invalid", "<init>", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "Lkotlin/Function1;", "readObserver", "x", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "l", "()Landroidx/compose/runtime/snapshots/Snapshot;", "snapshot", "s", "(Landroidx/compose/runtime/snapshots/Snapshot;)V", "z", "oldSnapshot", "A", "m", C13832nb.f102296q, "Landroidx/compose/runtime/snapshots/StateObject;", "state", TtmlNode.TAG_P, "(Landroidx/compose/runtime/snapshots/StateObject;)V", "o", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "r", "B", CampaignEx.JSON_KEY_AD_Q, "y", "()I", "a", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "g", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "v", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "<set-?>", "I", "f", "u", "(I)V", "", "Z", "e", "()Z", "t", "(Z)V", "disposed", "getPinningTrackingHandle$annotations", "pinningTrackingHandle", "value", "j", "w", "writeCount", "i", "readOnly", "h", "()Lkotlin/jvm/functions/Function1;", "getReadObserver$annotations", CampaignEx.JSON_KEY_AD_K, "writeObserver", "Companion", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "Landroidx/compose/runtime/snapshots/NestedReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/ReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/TransparentObserverSnapshot;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class Snapshot {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    public static final int f25756f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private SnapshotIdSet invalid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int id;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean disposed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int pinningTrackingHandle;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ=\u0010\f\u001a\u00020\u000b2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJQ\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0018\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\u00020\u001c2\u001e\u0010\u0017\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u001c2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u0003J\r\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010\u0003R\u0011\u0010%\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001c\u0010,\u001a\u0004\u0018\u00010\u00078@X\u0081\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0003\u001a\u0004\b*\u0010$¨\u0006-"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/Snapshot$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "", "readObserver", "Landroidx/compose/runtime/snapshots/Snapshot;", CampaignEx.JSON_KEY_AD_Q, "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "writeObserver", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", TtmlNode.TAG_P, "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function0;", "block", "h", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "previous", "f", "(Landroidx/compose/runtime/snapshots/Snapshot;)Landroidx/compose/runtime/snapshots/Snapshot;", "nonObservable", "observer", C13832nb.f102296q, "(Landroidx/compose/runtime/snapshots/Snapshot;Landroidx/compose/runtime/snapshots/Snapshot;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "", "Landroidx/compose/runtime/snapshots/ObserverHandle;", "j", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/snapshots/ObserverHandle;", "l", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/ObserverHandle;", "g", "o", "c", "()Landroidx/compose/runtime/snapshots/Snapshot;", "current", "", "e", "()Z", "isInSnapshot", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getCurrentThreadSnapshot$annotations", "currentThreadSnapshot", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: i */
        public static /* synthetic */ Object m16664i(Companion companion, Function1 function1, Function1 function2, Function0 function0, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                function1 = null;
            }
            if ((i3 & 2) != 0) {
                function2 = null;
            }
            return companion.m16672h(function1, function2, function0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final void m16665k(Function2 function2) {
            synchronized (SnapshotKt.m16713I()) {
                SnapshotKt.f25789h = CollectionsKt.m151103Q0(SnapshotKt.f25789h, function2);
                Unit unit = Unit.f175455a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final void m16666m(Function1 function1) {
            synchronized (SnapshotKt.m16713I()) {
                SnapshotKt.f25790i = CollectionsKt.m151103Q0(SnapshotKt.f25790i, function1);
                Unit unit = Unit.f175455a;
            }
            SnapshotKt.m16706B();
        }

        /* JADX INFO: renamed from: c */
        public final Snapshot m16667c() {
            return SnapshotKt.m16712H();
        }

        /* JADX INFO: renamed from: d */
        public final Snapshot m16668d() {
            return (Snapshot) SnapshotKt.f25783b.m15858a();
        }

        /* JADX INFO: renamed from: e */
        public final boolean m16669e() {
            return SnapshotKt.f25783b.m15858a() != null;
        }

        /* JADX INFO: renamed from: f */
        public final Snapshot m16670f(Snapshot previous) {
            if (previous instanceof TransparentObserverMutableSnapshot) {
                TransparentObserverMutableSnapshot transparentObserverMutableSnapshot = (TransparentObserverMutableSnapshot) previous;
                if (transparentObserverMutableSnapshot.getThreadId() == ActualJvm_jvmKt.m14851a()) {
                    transparentObserverMutableSnapshot.m16886Z(null);
                    return previous;
                }
            }
            if (previous instanceof TransparentObserverSnapshot) {
                TransparentObserverSnapshot transparentObserverSnapshot = (TransparentObserverSnapshot) previous;
                if (transparentObserverSnapshot.m16890E() == ActualJvm_jvmKt.m14851a()) {
                    transparentObserverSnapshot.m16893H(null);
                    return previous;
                }
            }
            Snapshot snapshotM16709E = SnapshotKt.m16709E(previous, null, false, 6, null);
            snapshotM16709E.m16654l();
            return snapshotM16709E;
        }

        /* JADX INFO: renamed from: g */
        public final void m16671g() {
            SnapshotKt.m16712H().mo16600o();
        }

        /* JADX INFO: renamed from: h */
        public final Object m16672h(Function1 readObserver, Function1 writeObserver, Function0 block) {
            Snapshot transparentObserverMutableSnapshot;
            if (readObserver == null && writeObserver == null) {
                return block.invoke();
            }
            Snapshot snapshot = (Snapshot) SnapshotKt.f25783b.m15858a();
            if (snapshot instanceof TransparentObserverMutableSnapshot) {
                TransparentObserverMutableSnapshot transparentObserverMutableSnapshot2 = (TransparentObserverMutableSnapshot) snapshot;
                if (transparentObserverMutableSnapshot2.getThreadId() == ActualJvm_jvmKt.m14851a()) {
                    Function1 function1Mo16619J = transparentObserverMutableSnapshot2.mo16628h();
                    Function1 function1Mo16631k = transparentObserverMutableSnapshot2.getWriteObserver();
                    try {
                        ((TransparentObserverMutableSnapshot) snapshot).m16886Z(SnapshotKt.m16716L(readObserver, function1Mo16619J, false, 4, null));
                        ((TransparentObserverMutableSnapshot) snapshot).m16887a0(SnapshotKt.m16717M(writeObserver, function1Mo16631k));
                        return block.invoke();
                    } finally {
                        transparentObserverMutableSnapshot2.m16886Z(function1Mo16619J);
                        transparentObserverMutableSnapshot2.m16887a0(function1Mo16631k);
                    }
                }
            }
            if (snapshot == null || (snapshot instanceof MutableSnapshot)) {
                transparentObserverMutableSnapshot = new TransparentObserverMutableSnapshot(snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null, readObserver, writeObserver, true, false);
            } else {
                if (readObserver == null) {
                    return block.invoke();
                }
                transparentObserverMutableSnapshot = snapshot.mo16601x(readObserver);
            }
            try {
                Snapshot snapshotM16654l = transparentObserverMutableSnapshot.m16654l();
                try {
                    Object objInvoke = block.invoke();
                    transparentObserverMutableSnapshot.m16656s(snapshotM16654l);
                    transparentObserverMutableSnapshot.mo16597d();
                    return objInvoke;
                } catch (Throwable th) {
                    transparentObserverMutableSnapshot.m16656s(snapshotM16654l);
                    throw th;
                }
            } catch (Throwable th2) {
                transparentObserverMutableSnapshot.mo16597d();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: j */
        public final ObserverHandle m16673j(final Function2 observer) {
            SnapshotKt.m16705A(SnapshotKt.f25782a);
            synchronized (SnapshotKt.m16713I()) {
                SnapshotKt.f25789h = CollectionsKt.m151107U0(SnapshotKt.f25789h, observer);
                Unit unit = Unit.f175455a;
            }
            return new ObserverHandle() { // from class: androidx.compose.runtime.snapshots.a
                @Override // androidx.compose.runtime.snapshots.ObserverHandle
                public final void dispose() {
                    Snapshot.Companion.m16665k(observer);
                }
            };
        }

        /* JADX INFO: renamed from: l */
        public final ObserverHandle m16674l(final Function1 observer) {
            synchronized (SnapshotKt.m16713I()) {
                SnapshotKt.f25790i = CollectionsKt.m151107U0(SnapshotKt.f25790i, observer);
                Unit unit = Unit.f175455a;
            }
            SnapshotKt.m16706B();
            return new ObserverHandle() { // from class: androidx.compose.runtime.snapshots.b
                @Override // androidx.compose.runtime.snapshots.ObserverHandle
                public final void dispose() {
                    Snapshot.Companion.m16666m(observer);
                }
            };
        }

        /* JADX INFO: renamed from: n */
        public final void m16675n(Snapshot previous, Snapshot nonObservable, Function1 observer) {
            if (previous != nonObservable) {
                nonObservable.m16656s(previous);
                nonObservable.mo16597d();
            } else if (previous instanceof TransparentObserverMutableSnapshot) {
                ((TransparentObserverMutableSnapshot) previous).m16886Z(observer);
            } else {
                if (previous instanceof TransparentObserverSnapshot) {
                    ((TransparentObserverSnapshot) previous).m16893H(observer);
                    return;
                }
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + previous).toString());
            }
        }

        /* JADX INFO: renamed from: o */
        public final void m16676o() {
            boolean z2;
            synchronized (SnapshotKt.m16713I()) {
                MutableScatterSet mutableScatterSetMo16616G = ((GlobalSnapshot) SnapshotKt.f25791j.get()).mo16616G();
                z2 = false;
                if (mutableScatterSetMo16616G != null && mutableScatterSetMo16616G.m2618f()) {
                    z2 = true;
                }
            }
            if (z2) {
                SnapshotKt.m16706B();
            }
        }

        /* JADX INFO: renamed from: p */
        public final MutableSnapshot m16677p(Function1 readObserver, Function1 writeObserver) {
            MutableSnapshot mutableSnapshotMo16594S;
            Snapshot snapshotM16712H = SnapshotKt.m16712H();
            MutableSnapshot mutableSnapshot = snapshotM16712H instanceof MutableSnapshot ? (MutableSnapshot) snapshotM16712H : null;
            if (mutableSnapshot == null || (mutableSnapshotMo16594S = mutableSnapshot.mo16594S(readObserver, writeObserver)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return mutableSnapshotMo16594S;
        }

        /* JADX INFO: renamed from: q */
        public final Snapshot m16678q(Function1 readObserver) {
            return SnapshotKt.m16712H().mo16601x(readObserver);
        }
    }

    private Snapshot(int i3, SnapshotIdSet snapshotIdSet) {
        this.invalid = snapshotIdSet;
        this.id = i3;
        this.pinningTrackingHandle = i3 != 0 ? SnapshotKt.m16736c0(i3, getInvalid()) : -1;
    }

    public /* synthetic */ Snapshot(int i3, SnapshotIdSet snapshotIdSet, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, snapshotIdSet);
    }

    /* JADX INFO: renamed from: A */
    public final void m16648A(Snapshot oldSnapshot) {
        if (!(SnapshotKt.f25783b.m15858a() == this)) {
            PreconditionsKt.m15369b("Cannot leave snapshot; " + this + " is not the current snapshot");
        }
        m16656s(oldSnapshot);
    }

    /* JADX INFO: renamed from: B */
    public final void m16649B() {
        if (this.disposed) {
            PreconditionsKt.m15368a("Cannot use a disposed snapshot");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m16650b() {
        synchronized (SnapshotKt.m16713I()) {
            mo16627c();
            mo16633r();
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo16627c() {
        SnapshotKt.f25785d = SnapshotKt.f25785d.m16698j(getId());
    }

    /* JADX INFO: renamed from: d */
    public void mo16597d() {
        this.disposed = true;
        synchronized (SnapshotKt.m16713I()) {
            m16655q();
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getDisposed() {
        return this.disposed;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public SnapshotIdSet getInvalid() {
        return this.invalid;
    }

    /* JADX INFO: renamed from: h */
    public abstract Function1 mo16628h();

    /* JADX INFO: renamed from: i */
    public abstract boolean mo16629i();

    /* JADX INFO: renamed from: j */
    public int mo16630j() {
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public abstract Function1 getWriteObserver();

    /* JADX INFO: renamed from: l */
    public Snapshot m16654l() {
        Snapshot snapshot = (Snapshot) SnapshotKt.f25783b.m15858a();
        SnapshotKt.f25783b.m15859b(this);
        return snapshot;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo16598m(Snapshot snapshot);

    /* JADX INFO: renamed from: n */
    public abstract void mo16599n(Snapshot snapshot);

    /* JADX INFO: renamed from: o */
    public abstract void mo16600o();

    /* JADX INFO: renamed from: p */
    public abstract void mo16632p(StateObject state);

    /* JADX INFO: renamed from: q */
    public final void m16655q() {
        int i3 = this.pinningTrackingHandle;
        if (i3 >= 0) {
            SnapshotKt.m16729Y(i3);
            this.pinningTrackingHandle = -1;
        }
    }

    /* JADX INFO: renamed from: r */
    public void mo16633r() {
        m16655q();
    }

    /* JADX INFO: renamed from: s */
    public void m16656s(Snapshot snapshot) {
        SnapshotKt.f25783b.m15859b(snapshot);
    }

    /* JADX INFO: renamed from: t */
    public final void m16657t(boolean z2) {
        this.disposed = z2;
    }

    /* JADX INFO: renamed from: u */
    public void mo16658u(int i3) {
        this.id = i3;
    }

    /* JADX INFO: renamed from: v */
    public void mo16659v(SnapshotIdSet snapshotIdSet) {
        this.invalid = snapshotIdSet;
    }

    /* JADX INFO: renamed from: w */
    public void mo16634w(int i3) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    /* JADX INFO: renamed from: x */
    public abstract Snapshot mo16601x(Function1 readObserver);

    /* JADX INFO: renamed from: y */
    public final int m16660y() {
        int i3 = this.pinningTrackingHandle;
        this.pinningTrackingHandle = -1;
        return i3;
    }

    /* JADX INFO: renamed from: z */
    public final Snapshot m16661z() {
        return m16654l();
    }
}
