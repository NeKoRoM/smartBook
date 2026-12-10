package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Operation {

    /* JADX INFO: renamed from: a */
    protected final OperationType f90582a;

    /* JADX INFO: renamed from: b */
    protected final OperationSource f90583b;

    /* JADX INFO: renamed from: c */
    protected final Path f90584c;

    /* JADX INFO: loaded from: classes13.dex */
    public enum OperationType {
        Overwrite,
        Merge,
        AckUserWrite,
        ListenComplete
    }

    protected Operation(OperationType operationType, OperationSource operationSource, Path path) {
        this.f90582a = operationType;
        this.f90583b = operationSource;
        this.f90584c = path;
    }

    /* JADX INFO: renamed from: a */
    public Path m84458a() {
        return this.f90584c;
    }

    /* JADX INFO: renamed from: b */
    public OperationSource m84459b() {
        return this.f90583b;
    }

    /* JADX INFO: renamed from: c */
    public OperationType m84460c() {
        return this.f90582a;
    }

    /* JADX INFO: renamed from: d */
    public abstract Operation mo84454d(ChildKey childKey);
}
