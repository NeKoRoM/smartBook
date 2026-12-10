package com.google.firebase.database;

import com.google.firebase.database.core.utilities.encoding.CustomClassMapper;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class DataSnapshot {

    /* JADX INFO: renamed from: a */
    private final IndexedNode f89933a;

    /* JADX INFO: renamed from: b */
    private final DatabaseReference f89934b;

    /* JADX INFO: renamed from: com.google.firebase.database.DataSnapshot$1 */
    class C118671 implements Iterable<DataSnapshot> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Iterator f89935b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ DataSnapshot f89936c;

        @Override // java.lang.Iterable
        public Iterator<DataSnapshot> iterator() {
            return new Iterator<DataSnapshot>() { // from class: com.google.firebase.database.DataSnapshot.1.1
                @Override // java.util.Iterator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public DataSnapshot next() {
                    NamedNode namedNode = (NamedNode) C118671.this.f89935b.next();
                    return new DataSnapshot(C118671.this.f89936c.f89934b.m83703l(namedNode.m84866c().m84779b()), IndexedNode.m84845d(namedNode.m84867d()));
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return C118671.this.f89935b.hasNext();
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException("remove called on immutable collection");
                }
            };
        }
    }

    DataSnapshot(DatabaseReference databaseReference, IndexedNode indexedNode) {
        this.f89933a = indexedNode;
        this.f89934b = databaseReference;
    }

    /* JADX INFO: renamed from: b */
    public boolean m83677b() {
        return !this.f89933a.m84850h().isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public String m83678c() {
        return this.f89934b.m83704m();
    }

    /* JADX INFO: renamed from: d */
    public DatabaseReference m83679d() {
        return this.f89934b;
    }

    /* JADX INFO: renamed from: e */
    public Object m83680e(Class cls) {
        return CustomClassMapper.m84611i(this.f89933a.m84850h().getValue(), cls);
    }

    /* JADX INFO: renamed from: f */
    public Object m83681f(boolean z2) {
        return this.f89933a.m84850h().mo84799k0(z2);
    }

    public String toString() {
        return "DataSnapshot { key = " + this.f89934b.m83704m() + ", value = " + this.f89933a.m84850h().mo84799k0(true) + " }";
    }
}
