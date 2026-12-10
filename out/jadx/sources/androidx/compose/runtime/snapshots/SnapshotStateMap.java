package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.Stable;
import androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0007\n\u0002\u0010\u001f\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001?B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0006J!\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\t2\u0014\u0010\u001c\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010\u0012J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\b\u001a\u00028\u0001H\u0000¢\u0006\u0004\b \u0010\u000fR$\u0010&\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R,\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010(0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R \u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b\"\u0010,R \u00105\u001a\b\u0012\u0004\u0012\u00028\u0001008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010:\u001a\u0002068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u00108R&\u0010>\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010;8@X\u0080\u0004¢\u0006\f\u0012\u0004\b=\u0010\u0006\u001a\u0004\b1\u0010<¨\u0006@"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "K", "V", "Landroidx/compose/runtime/snapshots/StateObject;", "", "<init>", "()V", "Landroidx/compose/runtime/snapshots/StateRecord;", "value", "", "h", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", C14170v8.h.f104159W, "", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "", "toString", "()Ljava/lang/String;", "clear", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "from", "putAll", "(Ljava/util/Map;)V", "remove", "j", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/snapshots/StateRecord;", "l", "()Landroidx/compose/runtime/snapshots/StateRecord;", "firstStateRecord", "", "", "c", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "entries", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "keys", "", "f", "Ljava/util/Collection;", "i", "()Ljava/util/Collection;", "values", "", "g", "()I", "size", "modification", "Landroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord;", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord;", "getReadable$runtime_release$annotations", "readable", "StateMapStateRecord", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class SnapshotStateMap<K, V> implements StateObject, Map<K, V>, KMutableMap {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private StateRecord firstStateRecord;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Set entries;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Set keys;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Collection values;

    /* JADX INFO: loaded from: classes10.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001d\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR.\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0007R\"\u0010\u0018\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord;", "K", "V", "Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "map", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;)V", "value", "", "c", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "i", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", CampaignEx.JSON_KEY_AD_K, "", "I", "j", "()I", "l", "(I)V", "modification", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class StateMapStateRecord<K, V> extends StateRecord {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private PersistentMap map;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int modification;

        public StateMapStateRecord(PersistentMap persistentMap) {
            this.map = persistentMap;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        /* JADX INFO: renamed from: c */
        public void mo7979c(StateRecord value) {
            Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
            StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) value;
            synchronized (SnapshotStateMapKt.f25816a) {
                this.map = stateMapStateRecord.map;
                this.modification = stateMapStateRecord.modification;
                Unit unit = Unit.f175455a;
            }
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        /* JADX INFO: renamed from: d */
        public StateRecord mo7980d() {
            return new StateMapStateRecord(this.map);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final PersistentMap getMap() {
            return this.map;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getModification() {
            return this.modification;
        }

        /* JADX INFO: renamed from: k */
        public final void m16813k(PersistentMap persistentMap) {
            this.map = persistentMap;
        }

        /* JADX INFO: renamed from: l */
        public final void m16814l(int i3) {
            this.modification = i3;
        }
    }

    public SnapshotStateMap() {
        PersistentMap persistentMapM16112a = ExtensionsKt.m16112a();
        StateMapStateRecord stateMapStateRecord = new StateMapStateRecord(persistentMapM16112a);
        if (Snapshot.INSTANCE.m16669e()) {
            StateMapStateRecord stateMapStateRecord2 = new StateMapStateRecord(persistentMapM16112a);
            stateMapStateRecord2.m16875h(1);
            stateMapStateRecord.m16874g(stateMapStateRecord2);
        }
        this.firstStateRecord = stateMapStateRecord;
        this.entries = new SnapshotMapEntrySet(this);
        this.keys = new SnapshotMapKeySet(this);
        this.values = new SnapshotMapValueSet(this);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public Set getEntries() {
        return this.entries;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public Set getKeys() {
        return this.keys;
    }

    @Override // java.util.Map
    public void clear() {
        Snapshot snapshotM16667c;
        StateRecord firstStateRecord = getFirstStateRecord();
        Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) SnapshotKt.m16710F((StateMapStateRecord) firstStateRecord);
        stateMapStateRecord.getMap();
        PersistentMap persistentMapM16112a = ExtensionsKt.m16112a();
        if (persistentMapM16112a != stateMapStateRecord.getMap()) {
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateMapStateRecord stateMapStateRecord3 = (StateMapStateRecord) SnapshotKt.m16746h0(stateMapStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateMapKt.f25816a) {
                    stateMapStateRecord3.m16813k(persistentMapM16112a);
                    stateMapStateRecord3.m16814l(stateMapStateRecord3.getModification() + 1);
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return m16807f().getMap().containsKey(key);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return m16807f().getMap().containsValue(value);
    }

    /* JADX INFO: renamed from: d */
    public final int m16806d() {
        return m16807f().getModification();
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return getEntries();
    }

    /* JADX INFO: renamed from: f */
    public final StateMapStateRecord m16807f() {
        StateRecord firstStateRecord = getFirstStateRecord();
        Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (StateMapStateRecord) SnapshotKt.m16728X((StateMapStateRecord) firstStateRecord, this);
    }

    /* JADX INFO: renamed from: g */
    public int m16808g() {
        return m16807f().getMap().size();
    }

    @Override // java.util.Map
    public Object get(Object key) {
        return m16807f().getMap().get(key);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: h */
    public void mo7969h(StateRecord value) {
        Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.firstStateRecord = (StateMapStateRecord) value;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public Collection getValues() {
        return this.values;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return m16807f().getMap().isEmpty();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m16810j(Object value) {
        Object next;
        Iterator it = entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((Map.Entry) next).getValue(), value));
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return false;
        }
        remove(entry.getKey());
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: k */
    public /* synthetic */ StateRecord mo7970k(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        return AbstractC1433c.m16894a(this, stateRecord, stateRecord2, stateRecord3);
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return getKeys();
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: l, reason: from getter */
    public StateRecord getFirstStateRecord() {
        return this.firstStateRecord;
    }

    @Override // java.util.Map
    public Object put(Object key, Object value) {
        PersistentMap map;
        int modification;
        V vPut;
        Snapshot snapshotM16667c;
        boolean z2;
        do {
            synchronized (SnapshotStateMapKt.f25816a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) SnapshotKt.m16710F((StateMapStateRecord) firstStateRecord);
                map = stateMapStateRecord.getMap();
                modification = stateMapStateRecord.getModification();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(map);
            PersistentMap.Builder builderMo16217p = map.mo16217p();
            vPut = builderMo16217p.put(key, value);
            PersistentMap persistentMapBuild = builderMo16217p.build();
            if (Intrinsics.m151739e(persistentMapBuild, map)) {
                break;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateMapStateRecord stateMapStateRecord3 = (StateMapStateRecord) SnapshotKt.m16746h0(stateMapStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateMapKt.f25816a) {
                    if (stateMapStateRecord3.getModification() == modification) {
                        stateMapStateRecord3.m16813k(persistentMapBuild);
                        z2 = true;
                        stateMapStateRecord3.m16814l(stateMapStateRecord3.getModification() + 1);
                    } else {
                        z2 = false;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
        return vPut;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0077 */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void putAll(Map from) {
        PersistentMap map;
        int modification;
        Snapshot snapshotM16667c;
        boolean z2;
        do {
            synchronized (SnapshotStateMapKt.f25816a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) SnapshotKt.m16710F((StateMapStateRecord) firstStateRecord);
                map = stateMapStateRecord.getMap();
                modification = stateMapStateRecord.getModification();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(map);
            PersistentMap.Builder builderMo16217p = map.mo16217p();
            builderMo16217p.putAll(from);
            PersistentMap persistentMapBuild = builderMo16217p.build();
            if (Intrinsics.m151739e(persistentMapBuild, map)) {
                return;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateMapStateRecord stateMapStateRecord3 = (StateMapStateRecord) SnapshotKt.m16746h0(stateMapStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateMapKt.f25816a) {
                    try {
                        if (stateMapStateRecord3.getModification() == modification) {
                            stateMapStateRecord3.m16813k(persistentMapBuild);
                            z2 = true;
                            stateMapStateRecord3.m16814l(stateMapStateRecord3.getModification() + 1);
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

    @Override // java.util.Map
    public Object remove(Object key) {
        PersistentMap map;
        int modification;
        V vRemove;
        Snapshot snapshotM16667c;
        boolean z2;
        do {
            synchronized (SnapshotStateMapKt.f25816a) {
                StateRecord firstStateRecord = getFirstStateRecord();
                Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) SnapshotKt.m16710F((StateMapStateRecord) firstStateRecord);
                map = stateMapStateRecord.getMap();
                modification = stateMapStateRecord.getModification();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(map);
            PersistentMap.Builder builderMo16217p = map.mo16217p();
            vRemove = builderMo16217p.remove(key);
            PersistentMap persistentMapBuild = builderMo16217p.build();
            if (Intrinsics.m151739e(persistentMapBuild, map)) {
                break;
            }
            StateRecord firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m151742h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) firstStateRecord2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                StateMapStateRecord stateMapStateRecord3 = (StateMapStateRecord) SnapshotKt.m16746h0(stateMapStateRecord2, this, snapshotM16667c);
                synchronized (SnapshotStateMapKt.f25816a) {
                    if (stateMapStateRecord3.getModification() == modification) {
                        stateMapStateRecord3.m16813k(persistentMapBuild);
                        z2 = true;
                        stateMapStateRecord3.m16814l(stateMapStateRecord3.getModification() + 1);
                    } else {
                        z2 = false;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, this);
        } while (!z2);
        return vRemove;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m16808g();
    }

    public String toString() {
        StateRecord firstStateRecord = getFirstStateRecord();
        Intrinsics.m151742h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((StateMapStateRecord) SnapshotKt.m16710F((StateMapStateRecord) firstStateRecord)).getMap() + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return getValues();
    }
}
