package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes11.dex */
public class Merge extends Operation {

    /* JADX INFO: renamed from: d */
    private final CompoundWrite f90581d;

    public Merge(OperationSource operationSource, Path path, CompoundWrite compoundWrite) {
        super(Operation.OperationType.Merge, operationSource, path);
        this.f90581d = compoundWrite;
    }

    @Override // com.google.firebase.database.core.operation.Operation
    /* JADX INFO: renamed from: d */
    public Operation mo84454d(ChildKey childKey) {
        if (!this.f90584c.isEmpty()) {
            if (this.f90584c.m84192n().equals(childKey)) {
                return new Merge(this.f90583b, this.f90584c.m84194u(), this.f90581d);
            }
            return null;
        }
        CompoundWrite compoundWriteM84122g = this.f90581d.m84122g(new Path(childKey));
        if (compoundWriteM84122g.isEmpty()) {
            return null;
        }
        return compoundWriteM84122g.m84129u() != null ? new Overwrite(this.f90583b, Path.m84184m(), compoundWriteM84122g.m84129u()) : new Merge(this.f90583b, Path.m84184m(), compoundWriteM84122g);
    }

    /* JADX INFO: renamed from: e */
    public CompoundWrite m84457e() {
        return this.f90581d;
    }

    public String toString() {
        return String.format("Merge { path=%s, source=%s, children=%s }", m84458a(), m84459b(), this.f90581d);
    }
}
