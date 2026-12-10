package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.SnapshotThreadLocal;
import androidx.compose.runtime.WeakReference;
import androidx.compose.runtime.collection.ScatterSetWrapperKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000¢\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\u0013\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001aS\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aI\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a@\u0010!\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u001d\u001a\u00020\n2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b!\u0010\"\u001a8\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001c2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010&\u001a<\u0010'\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u00020\n2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010+\u001a'\u0010.\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/\u001a'\u00102\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\u0006\u0010)\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b2\u00103\u001a3\u00105\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001c*\u0002002\u0006\u00104\u001a\u00028\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b5\u00106\u001a#\u00109\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:\u001a\u000f\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=\u001a\u0019\u0010>\u001a\u0004\u0018\u0001002\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b\u001c\u0010@\u001a\u000f\u0010A\u001a\u00020\u0007H\u0002¢\u0006\u0004\bA\u0010&\u001a\u0017\u0010B\u001a\u00020\u00072\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\bB\u0010C\u001a-\u0010D\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u0002072\u0006\u0010)\u001a\u00020\nH\u0001¢\u0006\u0004\bD\u0010E\u001a5\u0010G\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u0002072\u0006\u0010)\u001a\u00020\n2\u0006\u0010F\u001a\u00028\u0000H\u0000¢\u0006\u0004\bG\u0010H\u001a-\u0010I\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u0002072\u0006\u0010)\u001a\u00020\nH\u0000¢\u0006\u0004\bI\u0010E\u001a-\u0010J\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u0002072\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\bJ\u0010E\u001a%\u0010K\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u000207H\u0000¢\u0006\u0004\bK\u0010:\u001a\u001f\u0010L\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\bL\u0010M\u001a5\u0010R\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u000200\u0018\u00010Q2\u0006\u0010,\u001a\u00020N2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\u0002H\u0002¢\u0006\u0004\bR\u0010S\u001a\u000f\u0010T\u001a\u00020;H\u0002¢\u0006\u0004\bT\u0010=\u001a)\u0010U\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u0002002\u0006\u00104\u001a\u00028\u00002\u0006\u0010)\u001a\u00020\nH\u0001¢\u0006\u0004\bU\u0010V\u001a!\u0010W\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u0002002\u0006\u00104\u001a\u00028\u0000H\u0001¢\u0006\u0004\bW\u0010X\u001a#\u0010[\u001a\u00020\u0002*\u00020\u00022\u0006\u0010Y\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\u0000H\u0000¢\u0006\u0004\b[\u0010\\\"/\u0010_\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^\"\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\n0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b\" \u0010i\u001a\u00020\u000f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bd\u0010e\u0012\u0004\bh\u0010&\u001a\u0004\bf\u0010g\"\u0016\u0010l\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010k\"\u0016\u0010n\u001a\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010f\"\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010q\"\u001a\u0010v\u001a\b\u0012\u0004\u0012\u0002070s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010u\"4\u0010|\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0y\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070x0w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{\"(\u0010~\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u000e0w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010{\">\u0010\u0085\u0001\u001a)\u0012\u000f\u0012\r \u0081\u0001*\u0005\u0018\u00010\u0080\u00010\u0080\u00010\u007fj\u0014\u0012\u000f\u0012\r \u0081\u0001*\u0005\u0018\u00010\u0080\u00010\u0080\u0001`\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001\"%\u0010\u008a\u0001\u001a\u00020\n8\u0000X\u0081\u0004¢\u0006\u0016\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u0012\u0005\b\u0089\u0001\u0010&\u001a\u0005\b\u0088\u0001\u0010\f\"\u001a\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u008f\u0001"}, m150671d2 = {"", "id", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "invalid", "c0", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;)I", "handle", "", "Y", "(I)V", "Landroidx/compose/runtime/snapshots/Snapshot;", "H", "()Landroidx/compose/runtime/snapshots/Snapshot;", "previousSnapshot", "Lkotlin/Function1;", "", "readObserver", "", "ownsPreviousSnapshot", "D", "(Landroidx/compose/runtime/snapshots/Snapshot;Lkotlin/jvm/functions/Function1;Z)Landroidx/compose/runtime/snapshots/Snapshot;", "parentObserver", "mergeReadObserver", "K", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lkotlin/jvm/functions/Function1;", "writeObserver", "M", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "previousGlobalSnapshot", "Lkotlin/ParameterName;", "name", "block", "a0", "(Landroidx/compose/runtime/snapshots/Snapshot;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "A", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "B", "()V", "b0", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "snapshot", "g0", "(Landroidx/compose/runtime/snapshots/Snapshot;)V", "currentSnapshot", "candidateSnapshot", "e0", "(IILandroidx/compose/runtime/snapshots/SnapshotIdSet;)Z", "Landroidx/compose/runtime/snapshots/StateRecord;", "data", "f0", "(Landroidx/compose/runtime/snapshots/StateRecord;ILandroidx/compose/runtime/snapshots/SnapshotIdSet;)Z", "r", "W", "(Landroidx/compose/runtime/snapshots/StateRecord;ILandroidx/compose/runtime/snapshots/SnapshotIdSet;)Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/snapshots/StateObject;", "state", "X", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateObject;)Landroidx/compose/runtime/snapshots/StateRecord;", "", "V", "()Ljava/lang/Void;", "d0", "(Landroidx/compose/runtime/snapshots/StateObject;)Landroidx/compose/runtime/snapshots/StateRecord;", "(Landroidx/compose/runtime/snapshots/StateObject;)Z", "C", "U", "(Landroidx/compose/runtime/snapshots/StateObject;)V", "h0", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateObject;Landroidx/compose/runtime/snapshots/Snapshot;)Landroidx/compose/runtime/snapshots/StateRecord;", "candidate", "S", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateObject;Landroidx/compose/runtime/snapshots/Snapshot;Landroidx/compose/runtime/snapshots/StateRecord;)Landroidx/compose/runtime/snapshots/StateRecord;", "O", "P", "N", "Q", "(Landroidx/compose/runtime/snapshots/Snapshot;Landroidx/compose/runtime/snapshots/StateObject;)V", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "applyingSnapshot", "invalidSnapshots", "", "R", "(Landroidx/compose/runtime/snapshots/MutableSnapshot;Landroidx/compose/runtime/snapshots/MutableSnapshot;Landroidx/compose/runtime/snapshots/SnapshotIdSet;)Ljava/util/Map;", "Z", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/Snapshot;)Landroidx/compose/runtime/snapshots/StateRecord;", "F", "(Landroidx/compose/runtime/snapshots/StateRecord;)Landroidx/compose/runtime/snapshots/StateRecord;", "from", "until", "z", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;II)Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "a", "Lkotlin/jvm/functions/Function1;", "emptyLambda", "Landroidx/compose/runtime/SnapshotThreadLocal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/SnapshotThreadLocal;", "threadSnapshot", "c", "Ljava/lang/Object;", "I", "()Ljava/lang/Object;", "getLock$annotations", "lock", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "openSnapshots", "e", "nextSnapshotId", "Landroidx/compose/runtime/snapshots/SnapshotDoubleIndexHeap;", "f", "Landroidx/compose/runtime/snapshots/SnapshotDoubleIndexHeap;", "pinningTable", "Landroidx/compose/runtime/snapshots/SnapshotWeakSet;", "g", "Landroidx/compose/runtime/snapshots/SnapshotWeakSet;", "extraStateObjects", "", "Lkotlin/Function2;", "", "h", "Ljava/util/List;", "applyObservers", "i", "globalWriteObservers", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/snapshots/GlobalSnapshot;", "kotlin.jvm.PlatformType", "Landroidx/compose/runtime/AtomicReference;", "j", "Ljava/util/concurrent/atomic/AtomicReference;", "currentGlobalSnapshot", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/runtime/snapshots/Snapshot;", "J", "getSnapshotInitializer$annotations", "snapshotInitializer", "Landroidx/compose/runtime/AtomicInt;", "l", "Landroidx/compose/runtime/AtomicInt;", "pendingApplyObserverCount", "runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SnapshotKt {

    /* JADX INFO: renamed from: a */
    private static final Function1 f25782a = new Function1<SnapshotIdSet, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1
        /* JADX INFO: renamed from: b */
        public final void m16766b(SnapshotIdSet snapshotIdSet) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m16766b((SnapshotIdSet) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: b */
    private static final SnapshotThreadLocal f25783b = new SnapshotThreadLocal();

    /* JADX INFO: renamed from: c */
    private static final Object f25784c = new Object();

    /* JADX INFO: renamed from: d */
    private static SnapshotIdSet f25785d;

    /* JADX INFO: renamed from: e */
    private static int f25786e;

    /* JADX INFO: renamed from: f */
    private static final SnapshotDoubleIndexHeap f25787f;

    /* JADX INFO: renamed from: g */
    private static final SnapshotWeakSet f25788g;

    /* JADX INFO: renamed from: h */
    private static List f25789h;

    /* JADX INFO: renamed from: i */
    private static List f25790i;

    /* JADX INFO: renamed from: j */
    private static final AtomicReference f25791j;

    /* JADX INFO: renamed from: k */
    private static final Snapshot f25792k;

    /* JADX INFO: renamed from: l */
    private static AtomicInt f25793l;

    static {
        SnapshotIdSet.Companion companion = SnapshotIdSet.INSTANCE;
        f25785d = companion.m16703a();
        f25786e = 2;
        f25787f = new SnapshotDoubleIndexHeap();
        f25788g = new SnapshotWeakSet();
        f25789h = CollectionsKt.m151042n();
        f25790i = CollectionsKt.m151042n();
        int i3 = f25786e;
        f25786e = i3 + 1;
        GlobalSnapshot globalSnapshot = new GlobalSnapshot(i3, companion.m16703a());
        f25785d = f25785d.m16702n(globalSnapshot.getId());
        AtomicReference atomicReference = new AtomicReference(globalSnapshot);
        f25791j = atomicReference;
        f25792k = (Snapshot) atomicReference.get();
        f25793l = new AtomicInt(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8 A[Catch: all -> 0x009f, LOOP:1: B:30:0x006f->B:42:0x00a8, LOOP_END, TryCatch #2 {all -> 0x009f, blocks: (B:25:0x0060, B:27:0x0065, B:30:0x006f, B:32:0x007f, B:34:0x008b, B:36:0x0094, B:39:0x00a1, B:42:0x00a8, B:43:0x00aa), top: B:54:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa A[EDGE_INSN: B:58:0x00aa->B:43:0x00aa BREAK  A[LOOP:1: B:30:0x006f->B:42:0x00a8], SYNTHETIC] */
    /* JADX INFO: renamed from: A */
    public static final Object m16705A(Function1 function1) {
        Object obj;
        MutableScatterSet mutableScatterSetMo16616G;
        Object objM16732a0;
        Snapshot snapshot = f25792k;
        Intrinsics.m151742h(snapshot, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (m16713I()) {
            try {
                obj = f25791j.get();
                mutableScatterSetMo16616G = ((GlobalSnapshot) obj).mo16616G();
                if (mutableScatterSetMo16616G != null) {
                    f25793l.m14864a(1);
                }
                objM16732a0 = m16732a0((Snapshot) obj, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (mutableScatterSetMo16616G != null) {
            try {
                List list = f25789h;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((Function2) list.get(i3)).invoke(ScatterSetWrapperKt.m16094a(mutableScatterSetMo16616G), obj);
                }
                f25793l.m14864a(-1);
            } catch (Throwable th2) {
                f25793l.m14864a(-1);
                throw th2;
            }
        }
        synchronized (m16713I()) {
            try {
                m16707C();
                if (mutableScatterSetMo16616G != null) {
                    Object[] objArr = mutableScatterSetMo16616G.elements;
                    long[] jArr = mutableScatterSetMo16616G.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i4 = 0;
                        while (true) {
                            long j3 = jArr[i4];
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i4 != length) {
                                    break;
                                    break;
                                }
                                i4++;
                            } else {
                                int i5 = 8 - ((~(i4 - length)) >>> 31);
                                for (int i6 = 0; i6 < i5; i6++) {
                                    if ((255 & j3) < 128) {
                                        m16725U((StateObject) objArr[(i4 << 3) + i6]);
                                    }
                                    j3 >>= 8;
                                }
                                if (i5 != 8) {
                                    break;
                                }
                                if (i4 != length) {
                                    break;
                                }
                                i4++;
                            }
                        }
                    }
                    Unit unit = Unit.f175455a;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return objM16732a0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final void m16706B() {
        m16705A(new Function1<SnapshotIdSet, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$advanceGlobalSnapshot$3
            /* JADX INFO: renamed from: b */
            public final void m16765b(SnapshotIdSet snapshotIdSet) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m16765b((SnapshotIdSet) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final void m16707C() {
        SnapshotWeakSet snapshotWeakSet = f25788g;
        int iM16858e = snapshotWeakSet.getSize();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= iM16858e) {
                break;
            }
            WeakReference weakReference = snapshotWeakSet.getValues()[i3];
            Object obj = weakReference != null ? weakReference.get() : null;
            if (obj != null && m16724T((StateObject) obj)) {
                if (i4 != i3) {
                    snapshotWeakSet.getValues()[i4] = weakReference;
                    snapshotWeakSet.getHashes()[i4] = snapshotWeakSet.getHashes()[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < iM16858e; i5++) {
            snapshotWeakSet.getValues()[i5] = null;
            snapshotWeakSet.getHashes()[i5] = 0;
        }
        if (i4 != iM16858e) {
            snapshotWeakSet.m16860g(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final Snapshot m16708D(Snapshot snapshot, Function1 function1, boolean z2) {
        boolean z3 = snapshot instanceof MutableSnapshot;
        if (z3 || snapshot == null) {
            return new TransparentObserverMutableSnapshot(z3 ? (MutableSnapshot) snapshot : null, function1, null, false, z2);
        }
        return new TransparentObserverSnapshot(snapshot, function1, false, z2);
    }

    /* JADX INFO: renamed from: E */
    static /* synthetic */ Snapshot m16709E(Snapshot snapshot, Function1 function1, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = null;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return m16708D(snapshot, function1, z2);
    }

    /* JADX INFO: renamed from: F */
    public static final StateRecord m16710F(StateRecord stateRecord) {
        StateRecord stateRecordM16727W;
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16667c = companion.m16667c();
        StateRecord stateRecordM16727W2 = m16727W(stateRecord, snapshotM16667c.getId(), snapshotM16667c.getInvalid());
        if (stateRecordM16727W2 != null) {
            return stateRecordM16727W2;
        }
        synchronized (m16713I()) {
            Snapshot snapshotM16667c2 = companion.m16667c();
            stateRecordM16727W = m16727W(stateRecord, snapshotM16667c2.getId(), snapshotM16667c2.getInvalid());
        }
        if (stateRecordM16727W != null) {
            return stateRecordM16727W;
        }
        m16726V();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: G */
    public static final StateRecord m16711G(StateRecord stateRecord, Snapshot snapshot) {
        StateRecord stateRecordM16727W = m16727W(stateRecord, snapshot.getId(), snapshot.getInvalid());
        if (stateRecordM16727W != null) {
            return stateRecordM16727W;
        }
        m16726V();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: H */
    public static final Snapshot m16712H() {
        Snapshot snapshot = (Snapshot) f25783b.m15858a();
        return snapshot == null ? (Snapshot) f25791j.get() : snapshot;
    }

    /* JADX INFO: renamed from: I */
    public static final Object m16713I() {
        return f25784c;
    }

    /* JADX INFO: renamed from: J */
    public static final Snapshot m16714J() {
        return f25792k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Function1 m16715K(final Function1 function1, final Function1 function2, boolean z2) {
        if (!z2) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$mergedReadObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m16767b(Object obj) {
                function1.invoke(obj);
                function2.invoke(obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m16767b(obj);
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: L */
    static /* synthetic */ Function1 m16716L(Function1 function1, Function1 function2, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        return m16715K(function1, function2, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final Function1 m16717M(final Function1 function1, final Function1 function2) {
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$mergedWriteObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m16768b(Object obj) {
                function1.invoke(obj);
                function2.invoke(obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m16768b(obj);
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: N */
    public static final StateRecord m16718N(StateRecord stateRecord, StateObject stateObject) {
        StateRecord stateRecordM16738d0 = m16738d0(stateObject);
        if (stateRecordM16738d0 != null) {
            stateRecordM16738d0.m16875h(Integer.MAX_VALUE);
            return stateRecordM16738d0;
        }
        StateRecord stateRecordMo7980d = stateRecord.mo7980d();
        stateRecordMo7980d.m16875h(Integer.MAX_VALUE);
        stateRecordMo7980d.m16874g(stateObject.getFirstStateRecord());
        Intrinsics.m151742h(stateRecordMo7980d, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked$lambda$16");
        stateObject.mo7969h(stateRecordMo7980d);
        Intrinsics.m151742h(stateRecordMo7980d, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        return stateRecordMo7980d;
    }

    /* JADX INFO: renamed from: O */
    public static final StateRecord m16719O(StateRecord stateRecord, StateObject stateObject, Snapshot snapshot) {
        StateRecord stateRecordM16720P;
        synchronized (m16713I()) {
            stateRecordM16720P = m16720P(stateRecord, stateObject, snapshot);
        }
        return stateRecordM16720P;
    }

    /* JADX INFO: renamed from: P */
    private static final StateRecord m16720P(StateRecord stateRecord, StateObject stateObject, Snapshot snapshot) {
        StateRecord stateRecordM16718N = m16718N(stateRecord, stateObject);
        stateRecordM16718N.mo7979c(stateRecord);
        stateRecordM16718N.m16875h(snapshot.getId());
        return stateRecordM16718N;
    }

    /* JADX INFO: renamed from: Q */
    public static final void m16721Q(Snapshot snapshot, StateObject stateObject) {
        snapshot.mo16634w(snapshot.mo16630j() + 1);
        Function1 function1Mo16631k = snapshot.getWriteObserver();
        if (function1Mo16631k != null) {
            function1Mo16631k.invoke(stateObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Map m16722R(MutableSnapshot mutableSnapshot, MutableSnapshot mutableSnapshot2, SnapshotIdSet snapshotIdSet) {
        long[] jArr;
        int i3;
        HashMap map;
        HashMap map2;
        StateRecord stateRecordM16727W;
        MutableScatterSet mutableScatterSetMo16616G = mutableSnapshot2.mo16616G();
        int id = mutableSnapshot.getId();
        HashMap map3 = null;
        if (mutableScatterSetMo16616G == null) {
            return null;
        }
        SnapshotIdSet snapshotIdSetM16701m = mutableSnapshot2.getInvalid().m16702n(mutableSnapshot2.getId()).m16701m(mutableSnapshot2.m16617H());
        Object[] objArr = mutableScatterSetMo16616G.elements;
        long[] jArr2 = mutableScatterSetMo16616G.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr2.length - 2;
        if (length >= 0) {
            HashMap map4 = null;
            int i4 = 0;
            while (true) {
                long j3 = jArr2[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j3) < 128) {
                            StateObject stateObject = (StateObject) objArr[(i4 << 3) + i6];
                            StateRecord stateRecordMo7971l = stateObject.getFirstStateRecord();
                            StateRecord stateRecordM16727W2 = m16727W(stateRecordMo7971l, id, snapshotIdSet);
                            if (stateRecordM16727W2 != null && (stateRecordM16727W = m16727W(stateRecordMo7971l, id, snapshotIdSetM16701m)) != null && !Intrinsics.m151739e(stateRecordM16727W2, stateRecordM16727W)) {
                                StateRecord stateRecordM16727W3 = m16727W(stateRecordMo7971l, mutableSnapshot2.getId(), mutableSnapshot2.getInvalid());
                                if (stateRecordM16727W3 == null) {
                                    m16726V();
                                    throw new KotlinNothingValueException();
                                }
                                StateRecord stateRecordMo7970k = stateObject.mo7970k(stateRecordM16727W, stateRecordM16727W2, stateRecordM16727W3);
                                if (stateRecordMo7970k == null) {
                                    return null;
                                }
                                if (map4 == null) {
                                    map4 = new HashMap();
                                }
                                map4.put(stateRecordM16727W2, stateRecordMo7970k);
                                map4 = map4;
                            }
                            map2 = null;
                        } else {
                            jArr2 = jArr2;
                            id = id;
                            map2 = map3;
                        }
                        j3 >>= 8;
                        i6++;
                        map3 = map2;
                        jArr2 = jArr2;
                        id = id;
                    }
                    jArr = jArr2;
                    i3 = id;
                    map = map3;
                    if (i5 != 8) {
                        return map4;
                    }
                } else {
                    jArr = jArr2;
                    i3 = id;
                    map = map3;
                }
                if (i4 != length) {
                    i4++;
                    map3 = map;
                    jArr2 = jArr;
                    id = i3;
                } else {
                    map3 = map4;
                }
            }
        }
        return map3;
    }

    /* JADX INFO: renamed from: S */
    public static final StateRecord m16723S(StateRecord stateRecord, StateObject stateObject, Snapshot snapshot, StateRecord stateRecord2) {
        StateRecord stateRecordM16718N;
        if (snapshot.mo16629i()) {
            snapshot.mo16632p(stateObject);
        }
        int id = snapshot.getId();
        if (stateRecord2.getSnapshotId() == id) {
            return stateRecord2;
        }
        synchronized (m16713I()) {
            stateRecordM16718N = m16718N(stateRecord, stateObject);
        }
        stateRecordM16718N.m16875h(id);
        if (stateRecord2.getSnapshotId() != 1) {
            snapshot.mo16632p(stateObject);
        }
        return stateRecordM16718N;
    }

    /* JADX INFO: renamed from: T */
    private static final boolean m16724T(StateObject stateObject) {
        StateRecord stateRecord;
        int iM16690e = f25787f.m16690e(f25786e);
        StateRecord stateRecord2 = null;
        StateRecord stateRecordMo7971l = null;
        int i3 = 0;
        for (StateRecord stateRecordMo7971l2 = stateObject.getFirstStateRecord(); stateRecordMo7971l2 != null; stateRecordMo7971l2 = stateRecordMo7971l2.getNext()) {
            int snapshotId = stateRecordMo7971l2.getSnapshotId();
            if (snapshotId != 0) {
                if (snapshotId >= iM16690e) {
                    i3++;
                } else if (stateRecord2 == null) {
                    i3++;
                    stateRecord2 = stateRecordMo7971l2;
                } else {
                    if (stateRecordMo7971l2.getSnapshotId() < stateRecord2.getSnapshotId()) {
                        stateRecord = stateRecord2;
                        stateRecord2 = stateRecordMo7971l2;
                    } else {
                        stateRecord = stateRecordMo7971l2;
                    }
                    if (stateRecordMo7971l == null) {
                        stateRecordMo7971l = stateObject.getFirstStateRecord();
                        StateRecord stateRecord3 = stateRecordMo7971l;
                        while (true) {
                            if (stateRecordMo7971l == null) {
                                stateRecordMo7971l = stateRecord3;
                                break;
                            }
                            if (stateRecordMo7971l.getSnapshotId() >= iM16690e) {
                                break;
                            }
                            if (stateRecord3.getSnapshotId() < stateRecordMo7971l.getSnapshotId()) {
                                stateRecord3 = stateRecordMo7971l;
                            }
                            stateRecordMo7971l = stateRecordMo7971l.getNext();
                        }
                    }
                    stateRecord2.m16875h(0);
                    stateRecord2.mo7979c(stateRecordMo7971l);
                    stateRecord2 = stateRecord;
                }
            }
        }
        return i3 > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final void m16725U(StateObject stateObject) {
        if (m16724T(stateObject)) {
            f25788g.m16856a(stateObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final Void m16726V() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final StateRecord m16727W(StateRecord stateRecord, int i3, SnapshotIdSet snapshotIdSet) {
        StateRecord stateRecord2 = null;
        while (stateRecord != null) {
            if (m16742f0(stateRecord, i3, snapshotIdSet) && (stateRecord2 == null || stateRecord2.getSnapshotId() < stateRecord.getSnapshotId())) {
                stateRecord2 = stateRecord;
            }
            stateRecord = stateRecord.getNext();
        }
        if (stateRecord2 != null) {
            return stateRecord2;
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    public static final StateRecord m16728X(StateRecord stateRecord, StateObject stateObject) {
        StateRecord stateRecordM16727W;
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16667c = companion.m16667c();
        Function1 function1Mo16628h = snapshotM16667c.mo16628h();
        if (function1Mo16628h != null) {
            function1Mo16628h.invoke(stateObject);
        }
        StateRecord stateRecordM16727W2 = m16727W(stateRecord, snapshotM16667c.getId(), snapshotM16667c.getInvalid());
        if (stateRecordM16727W2 != null) {
            return stateRecordM16727W2;
        }
        synchronized (m16713I()) {
            Snapshot snapshotM16667c2 = companion.m16667c();
            StateRecord stateRecordMo7971l = stateObject.getFirstStateRecord();
            Intrinsics.m151742h(stateRecordMo7971l, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            stateRecordM16727W = m16727W(stateRecordMo7971l, snapshotM16667c2.getId(), snapshotM16667c2.getInvalid());
            if (stateRecordM16727W == null) {
                m16726V();
                throw new KotlinNothingValueException();
            }
        }
        return stateRecordM16727W;
    }

    /* JADX INFO: renamed from: Y */
    public static final void m16729Y(int i3) {
        f25787f.m16691f(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final Void m16730Z() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final Object m16732a0(Snapshot snapshot, Function1 function1) {
        Object objInvoke = function1.invoke(f25785d.m16698j(snapshot.getId()));
        synchronized (m16713I()) {
            int i3 = f25786e;
            f25786e = i3 + 1;
            f25785d = f25785d.m16698j(snapshot.getId());
            f25791j.set(new GlobalSnapshot(i3, f25785d));
            snapshot.mo16597d();
            f25785d = f25785d.m16702n(i3);
            Unit unit = Unit.f175455a;
        }
        return objInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final Snapshot m16734b0(final Function1 function1) {
        return (Snapshot) m16705A(new Function1<SnapshotIdSet, Snapshot>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$takeNewSnapshot$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Snapshot invoke(SnapshotIdSet snapshotIdSet) {
                Snapshot snapshot = (Snapshot) function1.invoke(snapshotIdSet);
                synchronized (SnapshotKt.m16713I()) {
                    SnapshotKt.f25785d = SnapshotKt.f25785d.m16702n(snapshot.getId());
                    Unit unit = Unit.f175455a;
                }
                return snapshot;
            }
        });
    }

    /* JADX INFO: renamed from: c0 */
    public static final int m16736c0(int i3, SnapshotIdSet snapshotIdSet) {
        int iM16689a;
        int iM16700l = snapshotIdSet.m16700l(i3);
        synchronized (m16713I()) {
            iM16689a = f25787f.m16689a(iM16700l);
        }
        return iM16689a;
    }

    /* JADX INFO: renamed from: d0 */
    private static final StateRecord m16738d0(StateObject stateObject) {
        int iM16690e = f25787f.m16690e(f25786e) - 1;
        SnapshotIdSet snapshotIdSetM16703a = SnapshotIdSet.INSTANCE.m16703a();
        StateRecord stateRecord = null;
        for (StateRecord stateRecordMo7971l = stateObject.getFirstStateRecord(); stateRecordMo7971l != null; stateRecordMo7971l = stateRecordMo7971l.getNext()) {
            if (stateRecordMo7971l.getSnapshotId() == 0) {
                return stateRecordMo7971l;
            }
            if (m16742f0(stateRecordMo7971l, iM16690e, snapshotIdSetM16703a)) {
                if (stateRecord != null) {
                    return stateRecordMo7971l.getSnapshotId() < stateRecord.getSnapshotId() ? stateRecordMo7971l : stateRecord;
                }
                stateRecord = stateRecordMo7971l;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    private static final boolean m16740e0(int i3, int i4, SnapshotIdSet snapshotIdSet) {
        return (i4 == 0 || i4 > i3 || snapshotIdSet.m16699k(i4)) ? false : true;
    }

    /* JADX INFO: renamed from: f0 */
    private static final boolean m16742f0(StateRecord stateRecord, int i3, SnapshotIdSet snapshotIdSet) {
        return m16740e0(i3, stateRecord.getSnapshotId(), snapshotIdSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final void m16744g0(Snapshot snapshot) {
        int iM16690e;
        if (f25785d.m16699k(snapshot.getId())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Snapshot is not open: id=");
        sb.append(snapshot.getId());
        sb.append(", disposed=");
        sb.append(snapshot.getDisposed());
        sb.append(", applied=");
        MutableSnapshot mutableSnapshot = snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null;
        sb.append(mutableSnapshot != null ? Boolean.valueOf(mutableSnapshot.m16615F()) : "read-only");
        sb.append(", lowestPin=");
        synchronized (m16713I()) {
            iM16690e = f25787f.m16690e(-1);
        }
        sb.append(iM16690e);
        throw new IllegalStateException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: h0 */
    public static final StateRecord m16746h0(StateRecord stateRecord, StateObject stateObject, Snapshot snapshot) {
        StateRecord stateRecordM16727W;
        if (snapshot.mo16629i()) {
            snapshot.mo16632p(stateObject);
        }
        int id = snapshot.getId();
        StateRecord stateRecordM16727W2 = m16727W(stateRecord, id, snapshot.getInvalid());
        if (stateRecordM16727W2 == null) {
            m16726V();
            throw new KotlinNothingValueException();
        }
        if (stateRecordM16727W2.getSnapshotId() == snapshot.getId()) {
            return stateRecordM16727W2;
        }
        synchronized (m16713I()) {
            stateRecordM16727W = m16727W(stateObject.getFirstStateRecord(), id, snapshot.getInvalid());
            if (stateRecordM16727W == null) {
                m16726V();
                throw new KotlinNothingValueException();
            }
            if (stateRecordM16727W.getSnapshotId() != id) {
                stateRecordM16727W = m16720P(stateRecordM16727W, stateObject, snapshot);
            }
        }
        Intrinsics.m151742h(stateRecordM16727W, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.writableRecord");
        if (stateRecordM16727W2.getSnapshotId() != 1) {
            snapshot.mo16632p(stateObject);
        }
        return stateRecordM16727W;
    }

    /* JADX INFO: renamed from: z */
    public static final SnapshotIdSet m16764z(SnapshotIdSet snapshotIdSet, int i3, int i4) {
        while (i3 < i4) {
            snapshotIdSet = snapshotIdSet.m16702n(i3);
            i3++;
        }
        return snapshotIdSet;
    }
}
