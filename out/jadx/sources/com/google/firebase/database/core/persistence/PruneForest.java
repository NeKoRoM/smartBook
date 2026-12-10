package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Predicate;
import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes2.dex */
public class PruneForest {

    /* JADX INFO: renamed from: b */
    private static final Predicate f90606b = new Predicate<Boolean>() { // from class: com.google.firebase.database.core.persistence.PruneForest.1
        @Override // com.google.firebase.database.core.utilities.Predicate
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean evaluate(Boolean bool) {
            return !bool.booleanValue();
        }
    };

    /* JADX INFO: renamed from: c */
    private static final Predicate f90607c = new Predicate<Boolean>() { // from class: com.google.firebase.database.core.persistence.PruneForest.2
        @Override // com.google.firebase.database.core.utilities.Predicate
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean evaluate(Boolean bool) {
            return bool.booleanValue();
        }
    };

    /* JADX INFO: renamed from: d */
    private static final ImmutableTree f90608d = new ImmutableTree(Boolean.TRUE);

    /* JADX INFO: renamed from: e */
    private static final ImmutableTree f90609e = new ImmutableTree(Boolean.FALSE);

    /* JADX INFO: renamed from: a */
    private final ImmutableTree f90610a;

    public PruneForest() {
        this.f90610a = ImmutableTree.m84541b();
    }

    private PruneForest(ImmutableTree immutableTree) {
        this.f90610a = immutableTree;
    }

    /* JADX INFO: renamed from: a */
    public PruneForest m84491a(ChildKey childKey) {
        ImmutableTree immutableTreeM84549k = this.f90610a.m84549k(childKey);
        if (immutableTreeM84549k == null) {
            immutableTreeM84549k = new ImmutableTree((Boolean) this.f90610a.getValue());
        } else if (immutableTreeM84549k.getValue() == null && this.f90610a.getValue() != null) {
            immutableTreeM84549k = immutableTreeM84549k.m84555s(Path.m84184m(), (Boolean) this.f90610a.getValue());
        }
        return new PruneForest(immutableTreeM84549k);
    }

    /* JADX INFO: renamed from: b */
    public Object m84492b(Object obj, final ImmutableTree.TreeVisitor treeVisitor) {
        return this.f90610a.m84546g(obj, new ImmutableTree.TreeVisitor<Boolean, Object>() { // from class: com.google.firebase.database.core.persistence.PruneForest.3
            @Override // com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object mo83823a(Path path, Boolean bool, Object obj2) {
                return !bool.booleanValue() ? treeVisitor.mo83823a(path, null, obj2) : obj2;
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public PruneForest m84493c(Path path) {
        return this.f90610a.m84554p(path, f90606b) != null ? this : new PruneForest(this.f90610a.m84556u(path, f90609e));
    }

    /* JADX INFO: renamed from: d */
    public PruneForest m84494d(Path path) {
        if (this.f90610a.m84554p(path, f90606b) == null) {
            return this.f90610a.m84554p(path, f90607c) != null ? this : new PruneForest(this.f90610a.m84556u(path, f90608d));
        }
        throw new IllegalArgumentException("Can't prune path that was kept previously!");
    }

    /* JADX INFO: renamed from: e */
    public boolean m84495e() {
        return this.f90610a.m84543a(f90607c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PruneForest) && this.f90610a.equals(((PruneForest) obj).f90610a);
    }

    /* JADX INFO: renamed from: f */
    public boolean m84496f(Path path) {
        Boolean bool = (Boolean) this.f90610a.m84551m(path);
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public boolean m84497g(Path path) {
        Boolean bool = (Boolean) this.f90610a.m84551m(path);
        return bool != null && bool.booleanValue();
    }

    public int hashCode() {
        return this.f90610a.hashCode();
    }

    public String toString() {
        return "{PruneForest:" + this.f90610a.toString() + "}";
    }
}
