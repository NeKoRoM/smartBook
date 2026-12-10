package com.google.firebase.database.core.utilities;

import com.google.firebase.database.collection.ImmutableSortedMap;
import com.google.firebase.database.collection.StandardComparator;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import com.json.C14170v8;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class ImmutableTree<T> implements Iterable<Map.Entry<Path, T>> {

    /* JADX INFO: renamed from: d */
    private static final ImmutableSortedMap f90634d;

    /* JADX INFO: renamed from: f */
    private static final ImmutableTree f90635f;

    /* JADX INFO: renamed from: b */
    private final Object f90636b;

    /* JADX INFO: renamed from: c */
    private final ImmutableSortedMap f90637c;

    /* JADX INFO: loaded from: classes7.dex */
    public interface TreeVisitor<T, R> {
        /* JADX INFO: renamed from: a */
        Object mo83823a(Path path, Object obj, Object obj2);
    }

    static {
        ImmutableSortedMap immutableSortedMapM83850c = ImmutableSortedMap.Builder.m83850c(StandardComparator.m83893b(ChildKey.class));
        f90634d = immutableSortedMapM83850c;
        f90635f = new ImmutableTree(null, immutableSortedMapM83850c);
    }

    public ImmutableTree(Object obj) {
        this(obj, f90634d);
    }

    public ImmutableTree(Object obj, ImmutableSortedMap immutableSortedMap) {
        this.f90636b = obj;
        this.f90637c = immutableSortedMap;
    }

    /* JADX INFO: renamed from: b */
    public static ImmutableTree m84541b() {
        return f90635f;
    }

    /* JADX INFO: renamed from: f */
    private Object m84542f(Path path, TreeVisitor treeVisitor, Object obj) {
        for (Map.Entry entry : this.f90637c) {
            obj = ((ImmutableTree) entry.getValue()).m84542f(path.m84188h((ChildKey) entry.getKey()), treeVisitor, obj);
        }
        Object obj2 = this.f90636b;
        return obj2 != null ? treeVisitor.mo83823a(path, obj2, obj) : obj;
    }

    /* JADX INFO: renamed from: a */
    public boolean m84543a(Predicate predicate) {
        Object obj = this.f90636b;
        if (obj != null && predicate.evaluate(obj)) {
            return true;
        }
        Iterator it = this.f90637c.iterator();
        while (it.hasNext()) {
            if (((ImmutableTree) ((Map.Entry) it.next()).getValue()).m84543a(predicate)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public Path m84544d(Path path, Predicate predicate) {
        Path pathM84544d;
        Object obj = this.f90636b;
        if (obj != null && predicate.evaluate(obj)) {
            return Path.m84184m();
        }
        if (path.isEmpty()) {
            return null;
        }
        ChildKey childKeyM84192n = path.m84192n();
        ImmutableTree immutableTree = (ImmutableTree) this.f90637c.mo83839b(childKeyM84192n);
        if (immutableTree == null || (pathM84544d = immutableTree.m84544d(path.m84194u(), predicate)) == null) {
            return null;
        }
        return new Path(childKeyM84192n).m84187g(pathM84544d);
    }

    /* JADX INFO: renamed from: e */
    public Path m84545e(Path path) {
        return m84544d(path, Predicate.f90648a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ImmutableTree.class != obj.getClass()) {
            return false;
        }
        ImmutableTree immutableTree = (ImmutableTree) obj;
        ImmutableSortedMap immutableSortedMap = this.f90637c;
        if (immutableSortedMap == null ? immutableTree.f90637c != null : !immutableSortedMap.equals(immutableTree.f90637c)) {
            return false;
        }
        Object obj2 = this.f90636b;
        Object obj3 = immutableTree.f90636b;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    /* JADX INFO: renamed from: g */
    public Object m84546g(Object obj, TreeVisitor treeVisitor) {
        return m84542f(Path.m84184m(), treeVisitor, obj);
    }

    public Object getValue() {
        return this.f90636b;
    }

    /* JADX INFO: renamed from: h */
    public void m84547h(TreeVisitor treeVisitor) {
        m84542f(Path.m84184m(), treeVisitor, null);
    }

    public int hashCode() {
        Object obj = this.f90636b;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        ImmutableSortedMap immutableSortedMap = this.f90637c;
        return iHashCode + (immutableSortedMap != null ? immutableSortedMap.hashCode() : 0);
    }

    public boolean isEmpty() {
        return this.f90636b == null && this.f90637c.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        final ArrayList arrayList = new ArrayList();
        m84547h(new TreeVisitor<T, Void>() { // from class: com.google.firebase.database.core.utilities.ImmutableTree.2
            @Override // com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void mo83823a(Path path, Object obj, Void r4) {
                arrayList.add(new AbstractMap.SimpleImmutableEntry(path, obj));
                return null;
            }
        });
        return arrayList.iterator();
    }

    /* JADX INFO: renamed from: j */
    public Object m84548j(Path path) {
        if (path.isEmpty()) {
            return this.f90636b;
        }
        ImmutableTree immutableTree = (ImmutableTree) this.f90637c.mo83839b(path.m84192n());
        if (immutableTree != null) {
            return immutableTree.m84548j(path.m84194u());
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public ImmutableTree m84549k(ChildKey childKey) {
        ImmutableTree immutableTree = (ImmutableTree) this.f90637c.mo83839b(childKey);
        return immutableTree != null ? immutableTree : m84541b();
    }

    /* JADX INFO: renamed from: l */
    public ImmutableSortedMap m84550l() {
        return this.f90637c;
    }

    /* JADX INFO: renamed from: m */
    public Object m84551m(Path path) {
        return m84552n(path, Predicate.f90648a);
    }

    /* JADX INFO: renamed from: n */
    public Object m84552n(Path path, Predicate predicate) {
        Object obj = this.f90636b;
        Object obj2 = (obj == null || !predicate.evaluate(obj)) ? null : this.f90636b;
        Iterator<ChildKey> it = path.iterator();
        ImmutableTree<T> immutableTree = this;
        while (it.hasNext()) {
            immutableTree = (ImmutableTree) immutableTree.f90637c.mo83839b(it.next());
            if (immutableTree == null) {
                return obj2;
            }
            Object obj3 = immutableTree.f90636b;
            if (obj3 != null && predicate.evaluate(obj3)) {
                obj2 = immutableTree.f90636b;
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: o */
    public ImmutableTree m84553o(Path path) {
        if (path.isEmpty()) {
            return this.f90637c.isEmpty() ? m84541b() : new ImmutableTree(null, this.f90637c);
        }
        ChildKey childKeyM84192n = path.m84192n();
        ImmutableTree immutableTree = (ImmutableTree) this.f90637c.mo83839b(childKeyM84192n);
        if (immutableTree == null) {
            return this;
        }
        ImmutableTree immutableTreeM84553o = immutableTree.m84553o(path.m84194u());
        ImmutableSortedMap immutableSortedMapMo83846k = immutableTreeM84553o.isEmpty() ? this.f90637c.mo83846k(childKeyM84192n) : this.f90637c.mo83845j(childKeyM84192n, immutableTreeM84553o);
        return (this.f90636b == null && immutableSortedMapMo83846k.isEmpty()) ? m84541b() : new ImmutableTree(this.f90636b, immutableSortedMapMo83846k);
    }

    /* JADX INFO: renamed from: p */
    public Object m84554p(Path path, Predicate predicate) {
        Object obj = this.f90636b;
        if (obj != null && predicate.evaluate(obj)) {
            return this.f90636b;
        }
        Iterator<ChildKey> it = path.iterator();
        ImmutableTree<T> immutableTree = this;
        while (it.hasNext()) {
            immutableTree = (ImmutableTree) immutableTree.f90637c.mo83839b(it.next());
            if (immutableTree == null) {
                return null;
            }
            Object obj2 = immutableTree.f90636b;
            if (obj2 != null && predicate.evaluate(obj2)) {
                return immutableTree.f90636b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public ImmutableTree m84555s(Path path, Object obj) {
        if (path.isEmpty()) {
            return new ImmutableTree(obj, this.f90637c);
        }
        ChildKey childKeyM84192n = path.m84192n();
        ImmutableTree immutableTreeM84541b = (ImmutableTree) this.f90637c.mo83839b(childKeyM84192n);
        if (immutableTreeM84541b == null) {
            immutableTreeM84541b = m84541b();
        }
        return new ImmutableTree(this.f90636b, this.f90637c.mo83845j(childKeyM84192n, immutableTreeM84541b.m84555s(path.m84194u(), obj)));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ImmutableTree { value=");
        sb.append(getValue());
        sb.append(", children={");
        for (Map.Entry entry : this.f90637c) {
            sb.append(((ChildKey) entry.getKey()).m84779b());
            sb.append(C14170v8.i.f104242b);
            sb.append(entry.getValue());
        }
        sb.append("} }");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public ImmutableTree m84556u(Path path, ImmutableTree immutableTree) {
        if (path.isEmpty()) {
            return immutableTree;
        }
        ChildKey childKeyM84192n = path.m84192n();
        ImmutableTree immutableTreeM84541b = (ImmutableTree) this.f90637c.mo83839b(childKeyM84192n);
        if (immutableTreeM84541b == null) {
            immutableTreeM84541b = m84541b();
        }
        ImmutableTree immutableTreeM84556u = immutableTreeM84541b.m84556u(path.m84194u(), immutableTree);
        return new ImmutableTree(this.f90636b, immutableTreeM84556u.isEmpty() ? this.f90637c.mo83846k(childKeyM84192n) : this.f90637c.mo83845j(childKeyM84192n, immutableTreeM84556u));
    }

    /* JADX INFO: renamed from: v */
    public ImmutableTree m84557v(Path path) {
        if (path.isEmpty()) {
            return this;
        }
        ImmutableTree immutableTree = (ImmutableTree) this.f90637c.mo83839b(path.m84192n());
        return immutableTree != null ? immutableTree.m84557v(path.m84194u()) : m84541b();
    }

    /* JADX INFO: renamed from: w */
    public Collection m84558w() {
        final ArrayList arrayList = new ArrayList();
        m84547h(new TreeVisitor<T, Void>() { // from class: com.google.firebase.database.core.utilities.ImmutableTree.1
            @Override // com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void mo83823a(Path path, Object obj, Void r3) {
                arrayList.add(obj);
                return null;
            }
        });
        return arrayList;
    }
}
