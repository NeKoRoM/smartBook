package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.collection.ScatterSetWrapperKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\t\b\u0017\u0018\u0000 52\u00020\u0001:\u0001dBE\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ?\u0010\u0012\u001a\u00020\u00002\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u000eJ%\u0010\u0018\u001a\u00020\u00012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\bH\u0010¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\bH\u0010¢\u0006\u0004\b\u001f\u0010\u000eJ\u000f\u0010 \u001a\u00020\bH\u0010¢\u0006\u0004\b \u0010\u000eJ5\u0010&\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0006\u0010%\u001a\u00020\u0004H\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\bH\u0000¢\u0006\u0004\b(\u0010\u000eJ\u0017\u0010)\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b+\u0010*J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0004H\u0000¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0010¢\u0006\u0004\b5\u00106R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0010X\u0090\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0010X\u0090\u0004¢\u0006\f\n\u0004\b;\u00108\u001a\u0004\b<\u0010:R\"\u0010B\u001a\u00020\u00028\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010*R:\u0010J\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010C2\u000e\u0010D\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010C8\u0010@VX\u0090\u000e¢\u0006\u0012\n\u0004\b?\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010Q\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010K8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010W\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u00102R\"\u0010[\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010X\u001a\u0004\b>\u0010Y\"\u0004\bZ\u0010/R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010>R\"\u0010b\u001a\u00020\\8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010_¨\u0006e"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/MutableSnapshot;", "Landroidx/compose/runtime/snapshots/Snapshot;", "", "id", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "writeObserver", "<init>", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()V", "U", "C", "P", "S", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;", "Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "E", "()Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "x", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "snapshot", "m", "(Landroidx/compose/runtime/snapshots/Snapshot;)V", C13832nb.f102296q, "o", "c", "r", "snapshotId", "", "Landroidx/compose/runtime/snapshots/StateRecord;", "optimisticMerges", "invalidSnapshots", "K", "(ILjava/util/Map;Landroidx/compose/runtime/snapshots/SnapshotIdSet;)Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "D", "L", "(I)V", "N", "", "handles", "O", "([I)V", "snapshots", "M", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "Landroidx/compose/runtime/snapshots/StateObject;", "state", TtmlNode.TAG_P, "(Landroidx/compose/runtime/snapshots/StateObject;)V", "g", "Lkotlin/jvm/functions/Function1;", "J", "()Lkotlin/jvm/functions/Function1;", "h", CampaignEx.JSON_KEY_AD_K, "i", "I", "j", "()I", "w", "writeCount", "Landroidx/collection/MutableScatterSet;", "<set-?>", "Landroidx/collection/MutableScatterSet;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Landroidx/collection/MutableScatterSet;", "R", "(Landroidx/collection/MutableScatterSet;)V", "modified", "", "Ljava/util/List;", "getMerged$runtime_release", "()Ljava/util/List;", "setMerged$runtime_release", "(Ljava/util/List;)V", "merged", "l", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "H", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "setPreviousIds$runtime_release", "previousIds", "[I", "()[I", "setPreviousPinnedSnapshots$runtime_release", "previousPinnedSnapshots", "", "Z", "F", "()Z", "Q", "(Z)V", "applied", "readOnly", "Companion", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class MutableSnapshot extends Snapshot {

    /* JADX INFO: renamed from: p */
    private static final Companion f25735p = new Companion(null);

    /* JADX INFO: renamed from: q */
    public static final int f25736q = 8;

    /* JADX INFO: renamed from: r */
    private static final int[] f25737r = new int[0];

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function1 readObserver;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Function1 writeObserver;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int writeCount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private MutableScatterSet modified;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private List merged;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private SnapshotIdSet previousIds;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int[] previousPinnedSnapshots;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int snapshots;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean applied;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/MutableSnapshot$Companion;", "", "()V", "EmptyIntArray", "", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public MutableSnapshot(int i3, SnapshotIdSet snapshotIdSet, Function1 function1, Function1 function2) {
        super(i3, snapshotIdSet, null);
        this.readObserver = function1;
        this.writeObserver = function2;
        this.previousIds = SnapshotIdSet.INSTANCE.m16703a();
        this.previousPinnedSnapshots = f25737r;
        this.snapshots = 1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0076 A[LOOP:0: B:7:0x001e->B:24:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0079 A[EDGE_INSN: B:28:0x0079->B:25:0x0079 BREAK  A[LOOP:0: B:7:0x001e->B:24:0x0076], SYNTHETIC] */
    /* JADX INFO: renamed from: C */
    private final void m16610C() {
        MutableScatterSet modified = getModified();
        if (modified != null) {
            m16612T();
            mo16626R(null);
            int id = getId();
            Object[] objArr = modified.elements;
            long[] jArr = modified.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j3 = jArr[i3];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j3) < 128) {
                                for (StateRecord firstStateRecord = ((StateObject) objArr[(i3 << 3) + i5]).getFirstStateRecord(); firstStateRecord != null; firstStateRecord = firstStateRecord.getNext()) {
                                    if (firstStateRecord.getSnapshotId() == id || CollectionsKt.m151126j0(this.previousIds, Integer.valueOf(firstStateRecord.getSnapshotId()))) {
                                        firstStateRecord.m16875h(0);
                                    }
                                }
                            }
                            j3 >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
        m16650b();
    }

    /* JADX INFO: renamed from: P */
    private final void m16611P() {
        int length = this.previousPinnedSnapshots.length;
        for (int i3 = 0; i3 < length; i3++) {
            SnapshotKt.m16729Y(this.previousPinnedSnapshots[i3]);
        }
    }

    /* JADX INFO: renamed from: T */
    private final void m16612T() {
        if (this.applied) {
            PreconditionsKt.m15369b("Unsupported operation on a snapshot that has been applied");
        }
    }

    /* JADX INFO: renamed from: U */
    private final void m16613U() {
        if (!this.applied || ((Snapshot) this).pinningTrackingHandle >= 0) {
            return;
        }
        PreconditionsKt.m15369b("Unsupported operation on a disposed or applied snapshot");
    }

    /* JADX INFO: renamed from: D */
    public final void m16614D() {
        m16621L(getId());
        Unit unit = Unit.f175455a;
        if (getApplied() || getDisposed()) {
            return;
        }
        int id = getId();
        synchronized (SnapshotKt.m16713I()) {
            int i3 = SnapshotKt.f25786e;
            SnapshotKt.f25786e = i3 + 1;
            mo16658u(i3);
            SnapshotKt.f25785d = SnapshotKt.f25785d.m16702n(getId());
        }
        mo16659v(SnapshotKt.m16764z(getInvalid(), id + 1, getId()));
    }

    /* JADX INFO: renamed from: E */
    public SnapshotApplyResult mo16593E() throws Throwable {
        MutableScatterSet modified;
        int i3;
        MutableScatterSet modified2 = getModified();
        Map mapM16722R = modified2 != null ? SnapshotKt.m16722R((MutableSnapshot) SnapshotKt.f25791j.get(), this, SnapshotKt.f25785d.m16698j(((GlobalSnapshot) SnapshotKt.f25791j.get()).getId())) : null;
        List listN = CollectionsKt.m151042n();
        synchronized (SnapshotKt.m16713I()) {
            try {
                SnapshotKt.m16744g0(this);
                if (modified2 == null || modified2.get_size() == 0) {
                    mo16627c();
                    GlobalSnapshot globalSnapshot = (GlobalSnapshot) SnapshotKt.f25791j.get();
                    SnapshotKt.m16732a0(globalSnapshot, SnapshotKt.f25782a);
                    modified = globalSnapshot.getModified();
                    if (modified == null || !modified.m2618f()) {
                        modified = null;
                    } else {
                        listN = SnapshotKt.f25789h;
                    }
                } else {
                    GlobalSnapshot globalSnapshot2 = (GlobalSnapshot) SnapshotKt.f25791j.get();
                    SnapshotApplyResult snapshotApplyResultM16620K = m16620K(SnapshotKt.f25786e, mapM16722R, SnapshotKt.f25785d.m16698j(globalSnapshot2.getId()));
                    if (!Intrinsics.m151739e(snapshotApplyResultM16620K, SnapshotApplyResult.Success.f25762a)) {
                        return snapshotApplyResultM16620K;
                    }
                    mo16627c();
                    SnapshotKt.m16732a0(globalSnapshot2, SnapshotKt.f25782a);
                    modified = globalSnapshot2.getModified();
                    mo16626R(null);
                    globalSnapshot2.mo16626R(null);
                    listN = SnapshotKt.f25789h;
                }
                Unit unit = Unit.f175455a;
                this.applied = true;
                if (modified != null) {
                    Set setM16094a = ScatterSetWrapperKt.m16094a(modified);
                    if (!setM16094a.isEmpty()) {
                        int size = listN.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            ((Function2) listN.get(i4)).invoke(setM16094a, this);
                        }
                    }
                }
                if (modified2 != null && modified2.m2618f()) {
                    Set setM16094a2 = ScatterSetWrapperKt.m16094a(modified2);
                    int size2 = listN.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        ((Function2) listN.get(i5)).invoke(setM16094a2, this);
                    }
                }
                synchronized (SnapshotKt.m16713I()) {
                    try {
                        mo16633r();
                        SnapshotKt.m16707C();
                        if (modified != null) {
                            try {
                                Object[] objArr = modified.elements;
                                long[] jArr = modified.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i6 = 0;
                                    while (true) {
                                        long j3 = jArr[i6];
                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                                            for (int i8 = 0; i8 < i7; i8++) {
                                                if ((j3 & 255) < 128) {
                                                    SnapshotKt.m16725U((StateObject) objArr[(i6 << 3) + i8]);
                                                }
                                                j3 >>= 8;
                                            }
                                            if (i7 != 8) {
                                                break;
                                            }
                                        }
                                        if (i6 == length) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                        if (modified2 != null) {
                            Object[] objArr2 = modified2.elements;
                            long[] jArr2 = modified2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i9 = 0;
                                while (true) {
                                    long j4 = jArr2[i9];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            if ((j4 & 255) < 128) {
                                                SnapshotKt.m16725U((StateObject) objArr2[(i9 << 3) + i11]);
                                            }
                                            j4 >>= 8;
                                        }
                                        i3 = 1;
                                        if (i10 != 8) {
                                            break;
                                        }
                                    } else {
                                        i3 = 1;
                                    }
                                    if (i9 == length2) {
                                        break;
                                    }
                                    i9 += i3;
                                }
                            }
                        }
                        List list = this.merged;
                        if (list != null) {
                            int size3 = list.size();
                            for (int i12 = 0; i12 < size3; i12++) {
                                SnapshotKt.m16725U((StateObject) list.get(i12));
                            }
                        }
                        this.merged = null;
                        Unit unit2 = Unit.f175455a;
                        return SnapshotApplyResult.Success.f25762a;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getApplied() {
        return this.applied;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public MutableScatterSet getModified() {
        return this.modified;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final SnapshotIdSet getPreviousIds() {
        return this.previousIds;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final int[] getPreviousPinnedSnapshots() {
        return this.previousPinnedSnapshots;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: J, reason: from getter */
    public Function1 getReadObserver() {
        return this.readObserver;
    }

    /* JADX INFO: renamed from: K */
    public final SnapshotApplyResult m16620K(int snapshotId, Map optimisticMerges, SnapshotIdSet invalidSnapshots) {
        MutableScatterSet mutableScatterSet;
        List listT0;
        SnapshotIdSet snapshotIdSet;
        Object[] objArr;
        long[] jArr;
        int i3;
        SnapshotIdSet snapshotIdSet2;
        MutableScatterSet mutableScatterSet2;
        Object[] objArr2;
        long[] jArr2;
        StateRecord stateRecordM16727W;
        StateRecord stateRecordMo7970k;
        SnapshotIdSet snapshotIdSetM16701m = getInvalid().m16702n(getId()).m16701m(this.previousIds);
        MutableScatterSet modified = getModified();
        Intrinsics.m151741g(modified);
        Object[] objArr3 = modified.elements;
        long[] jArr3 = modified.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr3.length - 2;
        ArrayList arrayList = null;
        if (length >= 0) {
            listT0 = null;
            int i4 = 0;
            while (true) {
                long j3 = jArr3[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j3 & 255) < 128) {
                            StateObject stateObject = (StateObject) objArr3[(i4 << 3) + i6];
                            StateRecord firstStateRecord = stateObject.getFirstStateRecord();
                            mutableScatterSet2 = modified;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            StateRecord stateRecordM16727W2 = SnapshotKt.m16727W(firstStateRecord, snapshotId, invalidSnapshots);
                            if (stateRecordM16727W2 == null || (stateRecordM16727W = SnapshotKt.m16727W(firstStateRecord, getId(), snapshotIdSetM16701m)) == null) {
                                snapshotIdSet2 = snapshotIdSetM16701m;
                            } else {
                                snapshotIdSet2 = snapshotIdSetM16701m;
                                if (stateRecordM16727W.getSnapshotId() != 1 && !Intrinsics.m151739e(stateRecordM16727W2, stateRecordM16727W)) {
                                    StateRecord stateRecordM16727W3 = SnapshotKt.m16727W(firstStateRecord, getId(), getInvalid());
                                    if (stateRecordM16727W3 == null) {
                                        SnapshotKt.m16726V();
                                        throw new KotlinNothingValueException();
                                    }
                                    if (optimisticMerges == null || (stateRecordMo7970k = (StateRecord) optimisticMerges.get(stateRecordM16727W2)) == null) {
                                        stateRecordMo7970k = stateObject.mo7970k(stateRecordM16727W, stateRecordM16727W2, stateRecordM16727W3);
                                    }
                                    if (stateRecordMo7970k == null) {
                                        return new SnapshotApplyResult.Failure(this);
                                    }
                                    if (!Intrinsics.m151739e(stateRecordMo7970k, stateRecordM16727W3)) {
                                        if (Intrinsics.m151739e(stateRecordMo7970k, stateRecordM16727W2)) {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(TuplesKt.m150704a(stateObject, stateRecordM16727W2.mo7980d()));
                                            if (listT0 == null) {
                                                listT0 = new ArrayList();
                                            }
                                            listT0.add(stateObject);
                                        } else {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(!Intrinsics.m151739e(stateRecordMo7970k, stateRecordM16727W) ? TuplesKt.m150704a(stateObject, stateRecordMo7970k) : TuplesKt.m150704a(stateObject, stateRecordM16727W.mo7980d()));
                                        }
                                    }
                                }
                            }
                        } else {
                            snapshotIdSet2 = snapshotIdSetM16701m;
                            mutableScatterSet2 = modified;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                        }
                        j3 >>= 8;
                        i6++;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        modified = mutableScatterSet2;
                        snapshotIdSetM16701m = snapshotIdSet2;
                    }
                    snapshotIdSet = snapshotIdSetM16701m;
                    mutableScatterSet = modified;
                    objArr = objArr3;
                    jArr = jArr3;
                    i3 = 1;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    snapshotIdSet = snapshotIdSetM16701m;
                    mutableScatterSet = modified;
                    objArr = objArr3;
                    jArr = jArr3;
                    i3 = 1;
                }
                if (i4 == length) {
                    break;
                }
                i4 += i3;
                objArr3 = objArr;
                jArr3 = jArr;
                modified = mutableScatterSet;
                snapshotIdSetM16701m = snapshotIdSet;
            }
        } else {
            mutableScatterSet = modified;
            listT0 = null;
        }
        if (arrayList != null) {
            m16614D();
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                Pair pair = (Pair) arrayList.get(i7);
                StateObject stateObject2 = (StateObject) pair.getFirst();
                StateRecord stateRecord = (StateRecord) pair.getSecond();
                stateRecord.m16875h(getId());
                synchronized (SnapshotKt.m16713I()) {
                    stateRecord.m16874g(stateObject2.getFirstStateRecord());
                    stateObject2.mo7969h(stateRecord);
                    Unit unit = Unit.f175455a;
                }
            }
        }
        if (listT0 != null) {
            int size2 = listT0.size();
            for (int i8 = 0; i8 < size2; i8++) {
                mutableScatterSet.m2546y((StateObject) listT0.get(i8));
            }
            List list = this.merged;
            if (list != null) {
                listT0 = CollectionsKt.m151106T0(list, listT0);
            }
            this.merged = listT0;
        }
        return SnapshotApplyResult.Success.f25762a;
    }

    /* JADX INFO: renamed from: L */
    public final void m16621L(int id) {
        synchronized (SnapshotKt.m16713I()) {
            this.previousIds = this.previousIds.m16702n(id);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m16622M(SnapshotIdSet snapshots) {
        synchronized (SnapshotKt.m16713I()) {
            this.previousIds = this.previousIds.m16701m(snapshots);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m16623N(int id) {
        if (id >= 0) {
            this.previousPinnedSnapshots = ArraysKt.m150852G(this.previousPinnedSnapshots, id);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m16624O(int[] handles) {
        if (handles.length == 0) {
            return;
        }
        int[] iArr = this.previousPinnedSnapshots;
        if (iArr.length != 0) {
            handles = ArraysKt.m150853H(iArr, handles);
        }
        this.previousPinnedSnapshots = handles;
    }

    /* JADX INFO: renamed from: Q */
    public final void m16625Q(boolean z2) {
        this.applied = z2;
    }

    /* JADX INFO: renamed from: R */
    public void mo16626R(MutableScatterSet mutableScatterSet) {
        this.modified = mutableScatterSet;
    }

    /* JADX INFO: renamed from: S */
    public MutableSnapshot mo16594S(Function1 readObserver, Function1 writeObserver) {
        NestedMutableSnapshot nestedMutableSnapshot;
        m16649B();
        m16613U();
        m16621L(getId());
        synchronized (SnapshotKt.m16713I()) {
            int i3 = SnapshotKt.f25786e;
            SnapshotKt.f25786e = i3 + 1;
            SnapshotKt.f25785d = SnapshotKt.f25785d.m16702n(i3);
            SnapshotIdSet invalid = getInvalid();
            mo16659v(invalid.m16702n(i3));
            nestedMutableSnapshot = new NestedMutableSnapshot(i3, SnapshotKt.m16764z(invalid, getId() + 1, i3), SnapshotKt.m16716L(readObserver, getReadObserver(), false, 4, null), SnapshotKt.m16717M(writeObserver, getWriteObserver()), this);
        }
        if (!getApplied() && !getDisposed()) {
            int id = getId();
            synchronized (SnapshotKt.m16713I()) {
                int i4 = SnapshotKt.f25786e;
                SnapshotKt.f25786e = i4 + 1;
                mo16658u(i4);
                SnapshotKt.f25785d = SnapshotKt.f25785d.m16702n(getId());
                Unit unit = Unit.f175455a;
            }
            mo16659v(SnapshotKt.m16764z(getInvalid(), id + 1, getId()));
        }
        return nestedMutableSnapshot;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: c */
    public void mo16627c() {
        SnapshotKt.f25785d = SnapshotKt.f25785d.m16698j(getId()).m16697h(this.previousIds);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: d */
    public void mo16597d() {
        if (getDisposed()) {
            return;
        }
        super.mo16597d();
        mo16599n(this);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: i */
    public boolean mo16629i() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getWriteCount() {
        return this.writeCount;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: k, reason: from getter */
    public Function1 getWriteObserver() {
        return this.writeObserver;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: m */
    public void mo16598m(Snapshot snapshot) {
        this.snapshots++;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: n */
    public void mo16599n(Snapshot snapshot) {
        if (!(this.snapshots > 0)) {
            PreconditionsKt.m15368a("no pending nested snapshots");
        }
        int i3 = this.snapshots - 1;
        this.snapshots = i3;
        if (i3 != 0 || this.applied) {
            return;
        }
        m16610C();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: o */
    public void mo16600o() {
        if (this.applied || getDisposed()) {
            return;
        }
        m16614D();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: p */
    public void mo16632p(StateObject state) {
        MutableScatterSet modified = getModified();
        if (modified == null) {
            modified = ScatterSetKt.m2622a();
            mo16626R(modified);
        }
        modified.m2535i(state);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: r */
    public void mo16633r() {
        m16611P();
        super.mo16633r();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: w */
    public void mo16634w(int i3) {
        this.writeCount = i3;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: x */
    public Snapshot mo16601x(Function1 readObserver) {
        NestedReadonlySnapshot nestedReadonlySnapshot;
        m16649B();
        m16613U();
        int id = getId();
        m16621L(getId());
        synchronized (SnapshotKt.m16713I()) {
            int i3 = SnapshotKt.f25786e;
            SnapshotKt.f25786e = i3 + 1;
            SnapshotKt.f25785d = SnapshotKt.f25785d.m16702n(i3);
            nestedReadonlySnapshot = new NestedReadonlySnapshot(i3, SnapshotKt.m16764z(getInvalid(), id + 1, i3), SnapshotKt.m16716L(readObserver, getReadObserver(), false, 4, null), this);
        }
        if (!getApplied() && !getDisposed()) {
            int id2 = getId();
            synchronized (SnapshotKt.m16713I()) {
                int i4 = SnapshotKt.f25786e;
                SnapshotKt.f25786e = i4 + 1;
                mo16658u(i4);
                SnapshotKt.f25785d = SnapshotKt.f25785d.m16702n(getId());
                Unit unit = Unit.f175455a;
            }
            mo16659v(SnapshotKt.m16764z(getInvalid(), id2 + 1, getId()));
        }
        return nestedReadonlySnapshot;
    }
}
