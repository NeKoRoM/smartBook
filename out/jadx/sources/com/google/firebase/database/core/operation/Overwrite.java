package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes5.dex */
public class Overwrite extends Operation {

    /* JADX INFO: renamed from: d */
    private final Node f90598d;

    public Overwrite(OperationSource operationSource, Path path, Node node) {
        super(Operation.OperationType.Overwrite, operationSource, path);
        this.f90598d = node;
    }

    @Override // com.google.firebase.database.core.operation.Operation
    /* JADX INFO: renamed from: d */
    public Operation mo84454d(ChildKey childKey) {
        return this.f90584c.isEmpty() ? new Overwrite(this.f90583b, Path.m84184m(), this.f90598d.mo84793b0(childKey)) : new Overwrite(this.f90583b, this.f90584c.m84194u(), this.f90598d);
    }

    /* JADX INFO: renamed from: e */
    public Node m84468e() {
        return this.f90598d;
    }

    public String toString() {
        return String.format("Overwrite { path=%s, source=%s, snapshot=%s }", m84458a(), m84459b(), this.f90598d);
    }
}
