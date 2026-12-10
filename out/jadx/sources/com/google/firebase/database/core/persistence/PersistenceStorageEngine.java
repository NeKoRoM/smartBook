package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.Node;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface PersistenceStorageEngine {
    /* JADX INFO: renamed from: B */
    void mo83801B();

    /* JADX INFO: renamed from: D */
    void mo83802D();

    /* JADX INFO: renamed from: a */
    List mo83803a();

    /* JADX INFO: renamed from: b */
    void mo83804b();

    /* JADX INFO: renamed from: c */
    void mo83805c(long j3);

    /* JADX INFO: renamed from: d */
    void mo83806d(Path path, Node node, long j3);

    /* JADX INFO: renamed from: e */
    void mo83807e(Path path, CompoundWrite compoundWrite, long j3);

    /* JADX INFO: renamed from: f */
    void mo83808f(Path path, Node node);

    /* JADX INFO: renamed from: g */
    Set mo83809g(long j3);

    /* JADX INFO: renamed from: h */
    void mo83810h(long j3, Set set, Set set2);

    /* JADX INFO: renamed from: i */
    void mo83811i(long j3);

    /* JADX INFO: renamed from: j */
    void mo83812j(Path path, CompoundWrite compoundWrite);

    /* JADX INFO: renamed from: k */
    Set mo83813k(Set set);

    /* JADX INFO: renamed from: l */
    void mo83814l(long j3);

    /* JADX INFO: renamed from: m */
    void mo83815m(TrackedQuery trackedQuery);

    /* JADX INFO: renamed from: n */
    long mo83816n();

    /* JADX INFO: renamed from: o */
    void mo83817o(Path path, PruneForest pruneForest);

    /* JADX INFO: renamed from: p */
    Node mo83818p(Path path);

    /* JADX INFO: renamed from: q */
    void mo83819q(long j3, Set set);

    /* JADX INFO: renamed from: r */
    void mo83820r(Path path, Node node);

    /* JADX INFO: renamed from: s */
    List mo83821s();

    /* JADX INFO: renamed from: z */
    void mo83822z();
}
