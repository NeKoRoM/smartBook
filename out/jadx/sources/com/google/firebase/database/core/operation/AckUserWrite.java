package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes8.dex */
public class AckUserWrite extends Operation {

    /* JADX INFO: renamed from: d */
    private final boolean f90579d;

    /* JADX INFO: renamed from: e */
    private final ImmutableTree f90580e;

    public AckUserWrite(Path path, ImmutableTree immutableTree, boolean z2) {
        super(Operation.OperationType.AckUserWrite, OperationSource.f90590d, path);
        this.f90580e = immutableTree;
        this.f90579d = z2;
    }

    @Override // com.google.firebase.database.core.operation.Operation
    /* JADX INFO: renamed from: d */
    public Operation mo84454d(ChildKey childKey) {
        if (!this.f90584c.isEmpty()) {
            Utilities.m84588g(this.f90584c.m84192n().equals(childKey), "operationForChild called for unrelated child.");
            return new AckUserWrite(this.f90584c.m84194u(), this.f90580e, this.f90579d);
        }
        if (this.f90580e.getValue() == null) {
            return new AckUserWrite(Path.m84184m(), this.f90580e.m84557v(new Path(childKey)), this.f90579d);
        }
        Utilities.m84588g(this.f90580e.m84550l().isEmpty(), "affectedTree should not have overlapping affected paths.");
        return this;
    }

    /* JADX INFO: renamed from: e */
    public ImmutableTree m84455e() {
        return this.f90580e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m84456f() {
        return this.f90579d;
    }

    public String toString() {
        return String.format("AckUserWrite { path=%s, revert=%s, affectedTree=%s }", m84458a(), Boolean.valueOf(this.f90579d), this.f90580e);
    }
}
