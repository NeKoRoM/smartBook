package com.google.firebase.database;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.SnapshotHolder;
import com.google.firebase.database.core.ValidationPath;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes13.dex */
public class MutableData {

    /* JADX INFO: renamed from: a */
    private final SnapshotHolder f89996a;

    /* JADX INFO: renamed from: b */
    private final Path f89997b;

    /* JADX INFO: renamed from: com.google.firebase.database.MutableData$1 */
    /* JADX INFO: loaded from: classes4.dex */
    class C118781 implements Iterable<MutableData> {
        @Override // java.lang.Iterable
        public Iterator<MutableData> iterator() {
            return new Iterator<MutableData>() { // from class: com.google.firebase.database.MutableData.1.1
                @Override // java.util.Iterator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public MutableData next() {
                    throw new NoSuchElementException();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return false;
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException("remove called on immutable collection");
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.MutableData$2 */
    /* JADX INFO: loaded from: classes4.dex */
    class C118792 implements Iterable<MutableData> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Iterator f89999b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ MutableData f90000c;

        @Override // java.lang.Iterable
        public Iterator<MutableData> iterator() {
            return new Iterator<MutableData>() { // from class: com.google.firebase.database.MutableData.2.1
                @Override // java.util.Iterator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public MutableData next() {
                    return new MutableData(C118792.this.f90000c.f89996a, C118792.this.f90000c.f89997b.m84188h(((NamedNode) C118792.this.f89999b.next()).m84866c()), null);
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return C118792.this.f89999b.hasNext();
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException("remove called on immutable collection");
                }
            };
        }
    }

    private MutableData(SnapshotHolder snapshotHolder, Path path) {
        this.f89996a = snapshotHolder;
        this.f89997b = path;
        ValidationPath.m84420g(path, m83725d());
    }

    /* synthetic */ MutableData(SnapshotHolder snapshotHolder, Path path, C118781 c118781) {
        this(snapshotHolder, path);
    }

    MutableData(Node node) {
        this(new SnapshotHolder(node), new Path(""));
    }

    /* JADX INFO: renamed from: c */
    Node m83724c() {
        return this.f89996a.m84311a(this.f89997b);
    }

    /* JADX INFO: renamed from: d */
    public Object m83725d() {
        return m83724c().getValue();
    }

    public boolean equals(Object obj) {
        if (obj instanceof MutableData) {
            MutableData mutableData = (MutableData) obj;
            if (this.f89996a.equals(mutableData.f89996a) && this.f89997b.equals(mutableData.f89997b)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        ChildKey childKeyM84192n = this.f89997b.m84192n();
        StringBuilder sb = new StringBuilder();
        sb.append("MutableData { key = ");
        sb.append(childKeyM84192n != null ? childKeyM84192n.m84779b() : "<none>");
        sb.append(", value = ");
        sb.append(this.f89996a.m84312b().mo84799k0(true));
        sb.append(" }");
        return sb.toString();
    }
}
