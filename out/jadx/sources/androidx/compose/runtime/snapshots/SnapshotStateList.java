package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010+\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u0005:\u0001PB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0096\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b$\u0010\u001eJ\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010(J%\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u0019H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b0\u0010\u0014J\u001f\u00100\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b0\u00101J%\u00102\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b2\u00103J\u001d\u00102\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b2\u0010\u0018J\u000f\u00104\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u0010\u0007J\u0017\u00105\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b5\u0010\u0014J\u001d\u00106\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b6\u0010\u0018J\u0017\u00107\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b7\u0010\u001cJ\u001d\u00108\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b8\u0010\u0018J \u00109\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u0019¢\u0006\u0004\b;\u0010<J-\u0010?\u001a\u00020\u00192\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010=\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u0019H\u0000¢\u0006\u0004\b?\u0010@R$\u0010F\u001a\u00020\r2\u0006\u0010A\u001a\u00020\r8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020\u00198@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR \u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000J8@X\u0080\u0004¢\u0006\f\u0012\u0004\bL\u0010\u0007\u001a\u0004\bB\u0010KR\u0014\u0010O\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010H¨\u0006Q"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/snapshots/StateObject;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "<init>", "()V", "Lkotlin/Function1;", "", "block", "g", "(Lkotlin/jvm/functions/Function1;)Z", "Landroidx/compose/runtime/snapshots/StateRecord;", "value", "", "h", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "element", "contains", "(Ljava/lang/Object;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "", "index", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "add", "(ILjava/lang/Object;)V", "addAll", "(ILjava/util/Collection;)Z", "clear", "remove", "removeAll", "j", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "m", "(II)V", "start", TtmlNode.END, C13832nb.f102296q, "(Ljava/util/Collection;II)I", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/snapshots/StateRecord;", "l", "()Landroidx/compose/runtime/snapshots/StateRecord;", "firstStateRecord", "f", "()I", "structure", "Landroidx/compose/runtime/snapshots/SnapshotStateList$StateListStateRecord;", "()Landroidx/compose/runtime/snapshots/SnapshotStateList$StateListStateRecord;", "getReadable$runtime_release$annotations", "readable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "size", "StateListStateRecord", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class SnapshotStateList<T> implements StateObject, List<T>, RandomAccess, KMutableList {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private StateRecord firstStateRecord;

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0006R\"\u0010\u0017\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList$StateListStateRecord;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "list", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;)V", "value", "", "c", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "i", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "l", "", "I", "j", "()I", "m", "(I)V", "modification", "e", CampaignEx.JSON_KEY_AD_K, C13832nb.f102296q, "structuralChange", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class StateListStateRecord<T> extends StateRecord {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private PersistentList list;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int modification;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int structuralChange;

        public StateListStateRecord(PersistentList persistentList) {
            this.list = persistentList;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        /* JADX INFO: renamed from: c */
        public void mo7979c(StateRecord value) {
            synchronized (SnapshotStateListKt.f25809a) {
                Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
                this.list = ((StateListStateRecord) value).list;
                this.modification = ((StateListStateRecord) value).modification;
                this.structuralChange = ((StateListStateRecord) value).structuralChange;
                Unit unit = Unit.f175455a;
            }
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        /* JADX INFO: renamed from: d */
        public StateRecord mo7980d() {
            return new StateListStateRecord(this.list);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final PersistentList getList() {
            return this.list;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getModification() {
            return this.modification;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getStructuralChange() {
            return this.structuralChange;
        }

        /* JADX INFO: renamed from: l */
        public final void m16792l(PersistentList persistentList) {
            this.list = persistentList;
        }

        /* JADX INFO: renamed from: m */
        public final void m16793m(int i3) {
            this.modification = i3;
        }

        /* JADX INFO: renamed from: n */
        public final void m16794n(int i3) {
            this.structuralChange = i3;
        }
    }

    public SnapshotStateList() {
        PersistentList persistentListM16113b = ExtensionsKt.m16113b();
        StateListStateRecord stateListStateRecord = new StateListStateRecord(persistentListM16113b);
        if (Snapshot.INSTANCE.m16669e()) {
            StateListStateRecord stateListStateRecord2 = new StateListStateRecord(persistentListM16113b);
            stateListStateRecord2.m16875h(1);
            stateListStateRecord.m16874g(stateListStateRecord2);
        }
        this.firstStateRecord = stateListStateRecord;
    }

    /* JADX INFO: renamed from: g */
    private final boolean m16782g(Function1 block) {
        int modification;
        PersistentList list;
        Object objInvoke;
        Snapshot snapshotM16667c;
        boolean z2;
        do {
            synchronized (SnapshotStateListKt.f25809a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord);
                modification = stateListStateRecord.getModification();
                list = stateListStateRecord.getList();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(list);
            PersistentList.Builder builder = list.builder();
            objInvoke = block.invoke(builder);
            PersistentList persistentListBuild = builder.build();
            if (Intrinsics.m151739e(persistentListBuild, list)) {
                break;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateListKt.f25809a) {
                    if (stateListStateRecord3.getModification() == modification) {
                        stateListStateRecord3.m16792l(persistentListBuild);
                        z2 = true;
                        stateListStateRecord3.m16793m(stateListStateRecord3.getModification() + 1);
                        stateListStateRecord3.m16794n(stateListStateRecord3.getStructuralChange() + 1);
                    } else {
                        z2 = false;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
        return ((Boolean) objInvoke).booleanValue();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0079 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void add(int index, Object element) {
        int modification;
        PersistentList list;
        Snapshot snapshotM16667c;
        boolean z2;
        do {
            synchronized (SnapshotStateListKt.f25809a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord);
                modification = stateListStateRecord.getModification();
                list = stateListStateRecord.getList();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(list);
            PersistentList persistentListAdd = list.add(index, element);
            if (Intrinsics.m151739e(persistentListAdd, list)) {
                return;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateListKt.f25809a) {
                    try {
                        if (stateListStateRecord3.getModification() == modification) {
                            stateListStateRecord3.m16792l(persistentListAdd);
                            z2 = true;
                            stateListStateRecord3.m16794n(stateListStateRecord3.getStructuralChange() + 1);
                            stateListStateRecord3.m16793m(stateListStateRecord3.getModification() + 1);
                        } else {
                            z2 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x007b */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean add(Object element) {
        int modification;
        PersistentList list;
        boolean z2;
        Snapshot snapshotM16667c;
        do {
            synchronized (SnapshotStateListKt.f25809a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord);
                modification = stateListStateRecord.getModification();
                list = stateListStateRecord.getList();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(list);
            PersistentList persistentListAdd = list.add(element);
            z2 = false;
            if (Intrinsics.m151739e(persistentListAdd, list)) {
                return false;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateListKt.f25809a) {
                    try {
                        if (stateListStateRecord3.getModification() == modification) {
                            stateListStateRecord3.m16792l(persistentListAdd);
                            stateListStateRecord3.m16794n(stateListStateRecord3.getStructuralChange() + 1);
                            stateListStateRecord3.m16793m(stateListStateRecord3.getModification() + 1);
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(final int index, final Collection elements) {
        return m16782g(new Function1<List<T>, Boolean>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateList.addAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List list) {
                return Boolean.valueOf(list.addAll(index, elements));
            }
        });
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x007b */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean addAll(Collection elements) {
        int modification;
        PersistentList list;
        boolean z2;
        Snapshot snapshotM16667c;
        do {
            synchronized (SnapshotStateListKt.f25809a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord);
                modification = stateListStateRecord.getModification();
                list = stateListStateRecord.getList();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(list);
            PersistentList persistentListAddAll = list.addAll(elements);
            z2 = false;
            if (Intrinsics.m151739e(persistentListAddAll, list)) {
                return false;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateListKt.f25809a) {
                    try {
                        if (stateListStateRecord3.getModification() == modification) {
                            stateListStateRecord3.m16792l(persistentListAddAll);
                            stateListStateRecord3.m16794n(stateListStateRecord3.getStructuralChange() + 1);
                            stateListStateRecord3.m16793m(stateListStateRecord3.getModification() + 1);
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final StateListStateRecord m16783b() {
        StateRecord firstStateRecord = getFirstStateRecord();
        Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (StateListStateRecord) SnapshotKt.m16728X((StateListStateRecord) firstStateRecord, this);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        Snapshot snapshotM16667c;
        StateRecord firstStateRecord = getFirstStateRecord();
        Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        StateListStateRecord stateListStateRecord = (StateListStateRecord) firstStateRecord;
        SnapshotKt.m16714J();
        synchronized (SnapshotKt.m16713I()) {
            snapshotM16667c = Snapshot.INSTANCE.m16667c();
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord, this, snapshotM16667c);
            synchronized (SnapshotStateListKt.f25809a) {
                stateListStateRecord2.m16792l(ExtensionsKt.m16113b());
                stateListStateRecord2.m16793m(stateListStateRecord2.getModification() + 1);
                stateListStateRecord2.m16794n(stateListStateRecord2.getStructuralChange() + 1);
            }
        }
        SnapshotKt.m16721Q(snapshotM16667c, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object element) {
        return m16783b().getList().contains(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection elements) {
        return m16783b().getList().containsAll(elements);
    }

    /* JADX INFO: renamed from: d */
    public int m16784d() {
        return m16783b().getList().size();
    }

    /* JADX INFO: renamed from: f */
    public final int m16785f() {
        StateRecord firstStateRecord = getFirstStateRecord();
        Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord)).getStructuralChange();
    }

    @Override // java.util.List
    public Object get(int index) {
        return m16783b().getList().get(index);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: h */
    public void mo7969h(StateRecord value) {
        value.m16874g(getFirstStateRecord());
        Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        this.firstStateRecord = (StateListStateRecord) value;
    }

    @Override // java.util.List
    public int indexOf(Object element) {
        return m16783b().getList().indexOf(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return m16783b().getList().isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    /* JADX INFO: renamed from: j */
    public Object m16786j(int index) {
        int modification;
        PersistentList list;
        Snapshot snapshotM16667c;
        boolean z2;
        Object obj = get(index);
        do {
            synchronized (SnapshotStateListKt.f25809a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord);
                modification = stateListStateRecord.getModification();
                list = stateListStateRecord.getList();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(list);
            PersistentList persistentListMo16116Z0 = list.mo16116Z0(index);
            if (Intrinsics.m151739e(persistentListMo16116Z0, list)) {
                break;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateListKt.f25809a) {
                    if (stateListStateRecord3.getModification() == modification) {
                        stateListStateRecord3.m16792l(persistentListMo16116Z0);
                        z2 = true;
                        stateListStateRecord3.m16794n(stateListStateRecord3.getStructuralChange() + 1);
                        stateListStateRecord3.m16793m(stateListStateRecord3.getModification() + 1);
                    } else {
                        z2 = false;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
        return obj;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: k */
    public /* synthetic */ StateRecord mo7970k(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        return AbstractC1433c.m16894a(this, stateRecord, stateRecord2, stateRecord3);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: l, reason: from getter */
    public StateRecord getFirstStateRecord() {
        return this.firstStateRecord;
    }

    @Override // java.util.List
    public int lastIndexOf(Object element) {
        return m16783b().getList().lastIndexOf(element);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new StateListIterator(this, 0);
    }

    @Override // java.util.List
    public ListIterator listIterator(int index) {
        return new StateListIterator(this, index);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0083 */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m16787m(int fromIndex, int toIndex) {
        int modification;
        PersistentList list;
        Snapshot snapshotM16667c;
        boolean z2;
        do {
            synchronized (SnapshotStateListKt.f25809a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord);
                modification = stateListStateRecord.getModification();
                list = stateListStateRecord.getList();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(list);
            PersistentList.Builder builder = list.builder();
            builder.subList(fromIndex, toIndex).clear();
            PersistentList persistentListBuild = builder.build();
            if (Intrinsics.m151739e(persistentListBuild, list)) {
                return;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateListKt.f25809a) {
                    try {
                        if (stateListStateRecord3.getModification() == modification) {
                            stateListStateRecord3.m16792l(persistentListBuild);
                            z2 = true;
                            stateListStateRecord3.m16793m(stateListStateRecord3.getModification() + 1);
                            stateListStateRecord3.m16794n(stateListStateRecord3.getStructuralChange() + 1);
                        } else {
                            z2 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
    }

    /* JADX INFO: renamed from: n */
    public final int m16788n(Collection elements, int start, int end) {
        int modification;
        PersistentList list;
        Snapshot snapshotM16667c;
        boolean z2;
        int size = size();
        do {
            synchronized (SnapshotStateListKt.f25809a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord);
                modification = stateListStateRecord.getModification();
                list = stateListStateRecord.getList();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(list);
            PersistentList.Builder builder = list.builder();
            builder.subList(start, end).retainAll(elements);
            PersistentList persistentListBuild = builder.build();
            if (Intrinsics.m151739e(persistentListBuild, list)) {
                break;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateListKt.f25809a) {
                    if (stateListStateRecord3.getModification() == modification) {
                        stateListStateRecord3.m16792l(persistentListBuild);
                        z2 = true;
                        stateListStateRecord3.m16793m(stateListStateRecord3.getModification() + 1);
                        stateListStateRecord3.m16794n(stateListStateRecord3.getStructuralChange() + 1);
                    } else {
                        z2 = false;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
        return size - size();
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i3) {
        return m16786j(i3);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x007b */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean remove(Object element) {
        int modification;
        PersistentList list;
        boolean z2;
        Snapshot snapshotM16667c;
        do {
            synchronized (SnapshotStateListKt.f25809a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord);
                modification = stateListStateRecord.getModification();
                list = stateListStateRecord.getList();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(list);
            PersistentList persistentListRemove = list.remove(element);
            z2 = false;
            if (Intrinsics.m151739e(persistentListRemove, list)) {
                return false;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateListKt.f25809a) {
                    try {
                        if (stateListStateRecord3.getModification() == modification) {
                            stateListStateRecord3.m16792l(persistentListRemove);
                            stateListStateRecord3.m16794n(stateListStateRecord3.getStructuralChange() + 1);
                            stateListStateRecord3.m16793m(stateListStateRecord3.getModification() + 1);
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
        return true;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x007b */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean removeAll(Collection elements) {
        int modification;
        PersistentList list;
        boolean z2;
        Snapshot snapshotM16667c;
        do {
            synchronized (SnapshotStateListKt.f25809a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord);
                modification = stateListStateRecord.getModification();
                list = stateListStateRecord.getList();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(list);
            PersistentList persistentListRemoveAll = list.removeAll(elements);
            z2 = false;
            if (Intrinsics.m151739e(persistentListRemoveAll, list)) {
                return false;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateListKt.f25809a) {
                    try {
                        if (stateListStateRecord3.getModification() == modification) {
                            stateListStateRecord3.m16792l(persistentListRemoveAll);
                            stateListStateRecord3.m16794n(stateListStateRecord3.getStructuralChange() + 1);
                            stateListStateRecord3.m16793m(stateListStateRecord3.getModification() + 1);
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(final Collection elements) {
        return m16782g(new Function1<List<T>, Boolean>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateList.retainAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List list) {
                return Boolean.valueOf(list.retainAll(elements));
            }
        });
    }

    @Override // java.util.List
    public Object set(int index, Object element) {
        int modification;
        PersistentList list;
        Snapshot snapshotM16667c;
        boolean z2;
        Object obj = get(index);
        do {
            synchronized (SnapshotStateListKt.f25809a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord);
                modification = stateListStateRecord.getModification();
                list = stateListStateRecord.getList();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(list);
            PersistentList persistentList = list.set(index, element);
            if (Intrinsics.m151739e(persistentList, list)) {
                break;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.m16746h0(stateListStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateListKt.f25809a) {
                    if (stateListStateRecord3.getModification() == modification) {
                        stateListStateRecord3.m16792l(persistentList);
                        z2 = true;
                        stateListStateRecord3.m16793m(stateListStateRecord3.getModification() + 1);
                    } else {
                        z2 = false;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return m16784d();
    }

    @Override // java.util.List
    public List subList(int fromIndex, int toIndex) {
        if (!(fromIndex >= 0 && fromIndex <= toIndex && toIndex <= size())) {
            PreconditionsKt.m15368a("fromIndex or toIndex are out of bounds");
        }
        return new SubList(this, fromIndex, toIndex);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.m151725a(this);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return CollectionToArray.m151726b(this, objArr);
    }

    public String toString() {
        StateRecord firstStateRecord = getFirstStateRecord();
        Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((StateListStateRecord) SnapshotKt.m16710F((StateListStateRecord) firstStateRecord)).getList() + ")@" + hashCode();
    }
}
