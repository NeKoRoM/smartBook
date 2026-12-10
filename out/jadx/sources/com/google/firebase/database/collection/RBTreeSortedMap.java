package com.google.firebase.database.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class RBTreeSortedMap<K, V> extends ImmutableSortedMap<K, V> {

    /* JADX INFO: renamed from: b */
    private LLRBNode f90109b;

    /* JADX INFO: renamed from: c */
    private Comparator f90110c;

    /* JADX INFO: loaded from: classes8.dex */
    private static class Builder<A, B, C> {

        /* JADX INFO: renamed from: a */
        private final List f90111a;

        /* JADX INFO: renamed from: b */
        private final Map f90112b;

        /* JADX INFO: renamed from: c */
        private final ImmutableSortedMap.Builder.KeyTranslator f90113c;

        /* JADX INFO: renamed from: d */
        private LLRBValueNode f90114d;

        /* JADX INFO: renamed from: e */
        private LLRBValueNode f90115e;

        /* JADX INFO: loaded from: classes10.dex */
        static class Base1_2 implements Iterable<BooleanChunk> {

            /* JADX INFO: renamed from: b */
            private long f90116b;

            /* JADX INFO: renamed from: c */
            private final int f90117c;

            public Base1_2(int i3) {
                int i4 = i3 + 1;
                int iFloor = (int) Math.floor(Math.log(i4) / Math.log(2.0d));
                this.f90117c = iFloor;
                this.f90116b = (((long) Math.pow(2.0d, iFloor)) - 1) & ((long) i4);
            }

            @Override // java.lang.Iterable
            public Iterator<BooleanChunk> iterator() {
                return new Iterator<BooleanChunk>() { // from class: com.google.firebase.database.collection.RBTreeSortedMap.Builder.Base1_2.1

                    /* JADX INFO: renamed from: b */
                    private int f90118b;

                    {
                        this.f90118b = Base1_2.this.f90117c - 1;
                    }

                    @Override // java.util.Iterator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public BooleanChunk next() {
                        long j3 = Base1_2.this.f90116b & ((long) (1 << this.f90118b));
                        BooleanChunk booleanChunk = new BooleanChunk();
                        booleanChunk.f90120a = j3 == 0;
                        booleanChunk.f90121b = (int) Math.pow(2.0d, this.f90118b);
                        this.f90118b--;
                        return booleanChunk;
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.f90118b >= 0;
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                    }
                };
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        static class BooleanChunk {

            /* JADX INFO: renamed from: a */
            public boolean f90120a;

            /* JADX INFO: renamed from: b */
            public int f90121b;

            BooleanChunk() {
            }
        }

        private Builder(List list, Map map, ImmutableSortedMap.Builder.KeyTranslator keyTranslator) {
            this.f90111a = list;
            this.f90112b = map;
            this.f90113c = keyTranslator;
        }

        /* JADX INFO: renamed from: a */
        private LLRBNode m83886a(int i3, int i4) {
            if (i4 == 0) {
                return LLRBEmptyNode.m83866h();
            }
            if (i4 == 1) {
                Object obj = this.f90111a.get(i3);
                return new LLRBBlackValueNode(obj, m83889d(obj), null, null);
            }
            int i5 = i4 / 2;
            int i6 = i3 + i5;
            LLRBNode lLRBNodeM83886a = m83886a(i3, i5);
            LLRBNode lLRBNodeM83886a2 = m83886a(i6 + 1, i5);
            Object obj2 = this.f90111a.get(i6);
            return new LLRBBlackValueNode(obj2, m83889d(obj2), lLRBNodeM83886a, lLRBNodeM83886a2);
        }

        /* JADX INFO: renamed from: b */
        public static RBTreeSortedMap m83887b(List list, Map map, ImmutableSortedMap.Builder.KeyTranslator keyTranslator, Comparator comparator) {
            Builder builder = new Builder(list, map, keyTranslator);
            Collections.sort(list, comparator);
            int size = list.size();
            for (BooleanChunk booleanChunk : new Base1_2(list.size())) {
                int i3 = booleanChunk.f90121b;
                size -= i3;
                if (booleanChunk.f90120a) {
                    builder.m83888c(LLRBNode.Color.BLACK, i3, size);
                } else {
                    builder.m83888c(LLRBNode.Color.BLACK, i3, size);
                    int i4 = booleanChunk.f90121b;
                    size -= i4;
                    builder.m83888c(LLRBNode.Color.RED, i4, size);
                }
            }
            LLRBNode lLRBNodeM83866h = builder.f90114d;
            if (lLRBNodeM83866h == null) {
                lLRBNodeM83866h = LLRBEmptyNode.m83866h();
            }
            return new RBTreeSortedMap(lLRBNodeM83866h, comparator);
        }

        /* JADX INFO: renamed from: c */
        private void m83888c(LLRBNode.Color color, int i3, int i4) {
            LLRBNode lLRBNodeM83886a = m83886a(i4 + 1, i3 - 1);
            Object obj = this.f90111a.get(i4);
            LLRBValueNode lLRBRedValueNode = color == LLRBNode.Color.RED ? new LLRBRedValueNode(obj, m83889d(obj), null, lLRBNodeM83886a) : new LLRBBlackValueNode(obj, m83889d(obj), null, lLRBNodeM83886a);
            if (this.f90114d == null) {
                this.f90114d = lLRBRedValueNode;
                this.f90115e = lLRBRedValueNode;
            } else {
                this.f90115e.mo83865s(lLRBRedValueNode);
                this.f90115e = lLRBRedValueNode;
            }
        }

        /* JADX INFO: renamed from: d */
        private Object m83889d(Object obj) {
            return this.f90112b.get(this.f90113c.mo83854a(obj));
        }
    }

    private RBTreeSortedMap(LLRBNode lLRBNode, Comparator comparator) {
        this.f90109b = lLRBNode;
        this.f90110c = comparator;
    }

    /* JADX INFO: renamed from: l */
    public static RBTreeSortedMap m83883l(List list, Map map, ImmutableSortedMap.Builder.KeyTranslator keyTranslator, Comparator comparator) {
        return Builder.m83887b(list, map, keyTranslator, comparator);
    }

    /* JADX INFO: renamed from: m */
    public static RBTreeSortedMap m83884m(Map map, Comparator comparator) {
        return Builder.m83887b(new ArrayList(map.keySet()), map, ImmutableSortedMap.Builder.m83852e(), comparator);
    }

    /* JADX INFO: renamed from: n */
    private LLRBNode m83885n(Object obj) {
        LLRBNode left = this.f90109b;
        while (!left.isEmpty()) {
            int iCompare = this.f90110c.compare(obj, left.getKey());
            if (iCompare < 0) {
                left = left.getLeft();
            } else {
                if (iCompare == 0) {
                    return left;
                }
                left = left.getRight();
            }
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: M0 */
    public Iterator mo83837M0() {
        return new ImmutableSortedMapIterator(this.f90109b, null, this.f90110c, true);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: a */
    public boolean mo83838a(Object obj) {
        return m83885n(obj) != null;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: b */
    public Object mo83839b(Object obj) {
        LLRBNode lLRBNodeM83885n = m83885n(obj);
        if (lLRBNodeM83885n != null) {
            return lLRBNodeM83885n.getValue();
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: d */
    public Comparator mo83840d() {
        return this.f90110c;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: e */
    public Object mo83841e() {
        return this.f90109b.mo83872g().getKey();
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: f */
    public Object mo83842f() {
        return this.f90109b.mo83871f().getKey();
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: g */
    public Object mo83843g(Object obj) {
        LLRBNode left = this.f90109b;
        LLRBNode lLRBNode = null;
        while (!left.isEmpty()) {
            int iCompare = this.f90110c.compare(obj, left.getKey());
            if (iCompare == 0) {
                if (left.getLeft().isEmpty()) {
                    if (lLRBNode != null) {
                        return lLRBNode.getKey();
                    }
                    return null;
                }
                LLRBNode left2 = left.getLeft();
                while (!left2.getRight().isEmpty()) {
                    left2 = left2.getRight();
                }
                return left2.getKey();
            }
            if (iCompare < 0) {
                left = left.getLeft();
            } else {
                lLRBNode = left;
                left = left.getRight();
            }
        }
        throw new IllegalArgumentException("Couldn't find predecessor key of non-present key: " + obj);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: h */
    public void mo83844h(LLRBNode.NodeVisitor nodeVisitor) {
        this.f90109b.mo83867a(nodeVisitor);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public boolean isEmpty() {
        return this.f90109b.isEmpty();
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap, java.lang.Iterable
    public Iterator iterator() {
        return new ImmutableSortedMapIterator(this.f90109b, null, this.f90110c, false);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: j */
    public ImmutableSortedMap mo83845j(Object obj, Object obj2) {
        return new RBTreeSortedMap(this.f90109b.mo83868c(obj, obj2, this.f90110c).mo83870e(null, null, LLRBNode.Color.BLACK, null, null), this.f90110c);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: k */
    public ImmutableSortedMap mo83846k(Object obj) {
        return !mo83838a(obj) ? this : new RBTreeSortedMap(this.f90109b.mo83869d(obj, this.f90110c).mo83870e(null, null, LLRBNode.Color.BLACK, null, null), this.f90110c);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public int size() {
        return this.f90109b.size();
    }
}
