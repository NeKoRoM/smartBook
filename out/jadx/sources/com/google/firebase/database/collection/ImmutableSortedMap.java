package com.google.firebase.database.collection;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImmutableSortedMap<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: loaded from: classes8.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private static final KeyTranslator f90086a = new KeyTranslator() { // from class: com.google.firebase.database.collection.a
            @Override // com.google.firebase.database.collection.ImmutableSortedMap.Builder.KeyTranslator
            /* JADX INFO: renamed from: a */
            public final Object mo83854a(Object obj) {
                return ImmutableSortedMap.Builder.m83853f(obj);
            }
        };

        /* JADX INFO: loaded from: classes6.dex */
        public interface KeyTranslator<C, D> {
            /* JADX INFO: renamed from: a */
            Object mo83854a(Object obj);
        }

        /* JADX INFO: renamed from: b */
        public static ImmutableSortedMap m83849b(List list, Map map, KeyTranslator keyTranslator, Comparator comparator) {
            return list.size() < 25 ? ArraySortedMap.m83830o(list, map, keyTranslator, comparator) : RBTreeSortedMap.m83883l(list, map, keyTranslator, comparator);
        }

        /* JADX INFO: renamed from: c */
        public static ImmutableSortedMap m83850c(Comparator comparator) {
            return new ArraySortedMap(comparator);
        }

        /* JADX INFO: renamed from: d */
        public static ImmutableSortedMap m83851d(Map map, Comparator comparator) {
            return map.size() < 25 ? ArraySortedMap.m83833u(map, comparator) : RBTreeSortedMap.m83884m(map, comparator);
        }

        /* JADX INFO: renamed from: e */
        public static KeyTranslator m83852e() {
            return f90086a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ Object m83853f(Object obj) {
            return obj;
        }
    }

    /* JADX INFO: renamed from: M0 */
    public abstract Iterator mo83837M0();

    /* JADX INFO: renamed from: a */
    public abstract boolean mo83838a(Object obj);

    /* JADX INFO: renamed from: b */
    public abstract Object mo83839b(Object obj);

    /* JADX INFO: renamed from: d */
    public abstract Comparator mo83840d();

    /* JADX INFO: renamed from: e */
    public abstract Object mo83841e();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImmutableSortedMap)) {
            return false;
        }
        ImmutableSortedMap immutableSortedMap = (ImmutableSortedMap) obj;
        if (!mo83840d().equals(immutableSortedMap.mo83840d()) || size() != immutableSortedMap.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = immutableSortedMap.iterator();
        while (it.hasNext()) {
            if (!((Map.Entry) it.next()).equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract Object mo83842f();

    /* JADX INFO: renamed from: g */
    public abstract Object mo83843g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract void mo83844h(LLRBNode.NodeVisitor nodeVisitor);

    public int hashCode() {
        int iHashCode = mo83840d().hashCode();
        Iterator it = iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    public abstract boolean isEmpty();

    @Override // java.lang.Iterable
    public abstract Iterator iterator();

    /* JADX INFO: renamed from: j */
    public abstract ImmutableSortedMap mo83845j(Object obj, Object obj2);

    /* JADX INFO: renamed from: k */
    public abstract ImmutableSortedMap mo83846k(Object obj);

    public abstract int size();

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        Iterator it = iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (z2) {
                z2 = false;
            } else {
                sb.append(", ");
            }
            sb.append("(");
            sb.append(entry.getKey());
            sb.append("=>");
            sb.append(entry.getValue());
            sb.append(")");
        }
        sb.append("};");
        return sb.toString();
    }
}
