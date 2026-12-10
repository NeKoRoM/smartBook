package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes14.dex */
public class ListenComplete extends Operation {
    public ListenComplete(OperationSource operationSource, Path path) {
        super(Operation.OperationType.ListenComplete, operationSource, path);
        Utilities.m84588g(!operationSource.m84465d(), "Can't have a listen complete from a user source");
    }

    @Override // com.google.firebase.database.core.operation.Operation
    /* JADX INFO: renamed from: d */
    public Operation mo84454d(ChildKey childKey) {
        return this.f90584c.isEmpty() ? new ListenComplete(this.f90583b, Path.m84184m()) : new ListenComplete(this.f90583b, this.f90584c.m84194u());
    }

    public String toString() {
        return String.format("ListenComplete { path=%s, source=%s }", m84458a(), m84459b());
    }
}
