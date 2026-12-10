package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/SnapshotMapValueSet;", "K", "V", "Landroidx/compose/runtime/snapshots/SnapshotMapSet;", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "map", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateMap;)V", "element", "", "f", "(Ljava/lang/Object;)Ljava/lang/Void;", "", "elements", "g", "(Ljava/util/Collection;)Ljava/lang/Void;", "Landroidx/compose/runtime/snapshots/StateMapMutableValuesIterator;", "h", "()Landroidx/compose/runtime/snapshots/StateMapMutableValuesIterator;", "", "remove", "(Ljava/lang/Object;)Z", "removeAll", "(Ljava/util/Collection;)Z", "retainAll", "contains", "containsAll", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class SnapshotMapValueSet<K, V> extends SnapshotMapSet<K, V, V> {
    public SnapshotMapValueSet(SnapshotStateMap snapshotStateMap) {
        super(snapshotStateMap);
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return ((Boolean) m16779f(obj)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        return ((Boolean) m16780g(collection)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object element) {
        return getMap().containsValue(element);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection elements) {
        Collection collection = elements;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!getMap().containsValue(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public Void m16779f(Object element) {
        SnapshotStateMapKt.m16816b();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: g */
    public Void m16780g(Collection elements) {
        SnapshotStateMapKt.m16816b();
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public StateMapMutableValuesIterator iterator() {
        return new StateMapMutableValuesIterator(getMap(), ((ImmutableSet) getMap().m16807f().getMap().entrySet()).iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object element) {
        return getMap().m16810j(element);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection elements) {
        PersistentMap persistentMapM16811i;
        int iM16812j;
        boolean z2;
        Snapshot snapshotM16667c;
        Set setT1 = CollectionsKt.m151147t1(elements);
        SnapshotStateMap snapshotStateMapM16777b = getMap();
        boolean z3 = false;
        do {
            synchronized (SnapshotStateMapKt.f25816a) {
                StateRecord stateRecordMo7971l = snapshotStateMapM16777b.getFirstStateRecord();
                Intrinsics.m151742h(stateRecordMo7971l, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.m16710F((SnapshotStateMap.StateMapStateRecord) stateRecordMo7971l);
                persistentMapM16811i = stateMapStateRecord.getMap();
                iM16812j = stateMapStateRecord.getModification();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(persistentMapM16811i);
            PersistentMap.Builder builderMo16217p = persistentMapM16811i.mo16217p();
            Iterator it = snapshotStateMapM16777b.entrySet().iterator();
            while (true) {
                z2 = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (setT1.contains(entry.getValue())) {
                    builderMo16217p.remove(entry.getKey());
                    z3 = true;
                }
            }
            Unit unit2 = Unit.f175455a;
            PersistentMap persistentMapBuild = builderMo16217p.build();
            if (Intrinsics.m151739e(persistentMapBuild, persistentMapM16811i)) {
                break;
            }
            StateRecord stateRecordMo7971l2 = snapshotStateMapM16777b.getFirstStateRecord();
            Intrinsics.m151742h(stateRecordMo7971l2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            SnapshotStateMap.StateMapStateRecord stateMapStateRecord2 = (SnapshotStateMap.StateMapStateRecord) stateRecordMo7971l2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord3 = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.m16746h0(stateMapStateRecord2, snapshotStateMapM16777b, snapshotM16667c);
                synchronized (SnapshotStateMapKt.f25816a) {
                    if (stateMapStateRecord3.getModification() == iM16812j) {
                        stateMapStateRecord3.m16813k(persistentMapBuild);
                        stateMapStateRecord3.m16814l(stateMapStateRecord3.getModification() + 1);
                    } else {
                        z2 = false;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, snapshotStateMapM16777b);
        } while (!z2);
        return z3;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection elements) {
        PersistentMap persistentMapM16811i;
        int iM16812j;
        boolean z2;
        Snapshot snapshotM16667c;
        Set setT1 = CollectionsKt.m151147t1(elements);
        SnapshotStateMap snapshotStateMapM16777b = getMap();
        boolean z3 = false;
        do {
            synchronized (SnapshotStateMapKt.f25816a) {
                StateRecord stateRecordMo7971l = snapshotStateMapM16777b.getFirstStateRecord();
                Intrinsics.m151742h(stateRecordMo7971l, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.m16710F((SnapshotStateMap.StateMapStateRecord) stateRecordMo7971l);
                persistentMapM16811i = stateMapStateRecord.getMap();
                iM16812j = stateMapStateRecord.getModification();
                Unit unit = Unit.f175455a;
            }
            Intrinsics.m151741g(persistentMapM16811i);
            PersistentMap.Builder builderMo16217p = persistentMapM16811i.mo16217p();
            Iterator it = snapshotStateMapM16777b.entrySet().iterator();
            while (true) {
                z2 = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (!setT1.contains(entry.getValue())) {
                    builderMo16217p.remove(entry.getKey());
                    z3 = true;
                }
            }
            Unit unit2 = Unit.f175455a;
            PersistentMap persistentMapBuild = builderMo16217p.build();
            if (Intrinsics.m151739e(persistentMapBuild, persistentMapM16811i)) {
                break;
            }
            StateRecord stateRecordMo7971l2 = snapshotStateMapM16777b.getFirstStateRecord();
            Intrinsics.m151742h(stateRecordMo7971l2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            SnapshotStateMap.StateMapStateRecord stateMapStateRecord2 = (SnapshotStateMap.StateMapStateRecord) stateRecordMo7971l2;
            SnapshotKt.m16714J();
            synchronized (SnapshotKt.m16713I()) {
                snapshotM16667c = Snapshot.INSTANCE.m16667c();
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord3 = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.m16746h0(stateMapStateRecord2, snapshotStateMapM16777b, snapshotM16667c);
                synchronized (SnapshotStateMapKt.f25816a) {
                    if (stateMapStateRecord3.getModification() == iM16812j) {
                        stateMapStateRecord3.m16813k(persistentMapBuild);
                        stateMapStateRecord3.m16814l(stateMapStateRecord3.getModification() + 1);
                    } else {
                        z2 = false;
                    }
                }
            }
            SnapshotKt.m16721Q(snapshotM16667c, snapshotStateMapM16777b);
        } while (!z2);
        return z3;
    }
}
