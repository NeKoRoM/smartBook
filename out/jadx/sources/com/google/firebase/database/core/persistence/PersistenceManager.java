package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.snapshot.Node;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes13.dex */
public interface PersistenceManager {
    /* JADX INFO: renamed from: a */
    List mo84474a();

    /* JADX INFO: renamed from: b */
    void mo84475b();

    /* JADX INFO: renamed from: c */
    void mo84476c(long j3);

    /* JADX INFO: renamed from: d */
    void mo84477d(Path path, Node node, long j3);

    /* JADX INFO: renamed from: e */
    void mo84478e(Path path, CompoundWrite compoundWrite, long j3);

    /* JADX INFO: renamed from: f */
    void mo84479f(QuerySpec querySpec, Set set);

    /* JADX INFO: renamed from: g */
    Object mo84480g(Callable callable);

    /* JADX INFO: renamed from: h */
    void mo84481h(QuerySpec querySpec);

    /* JADX INFO: renamed from: i */
    void mo84482i(QuerySpec querySpec);

    /* JADX INFO: renamed from: j */
    void mo84483j(Path path, CompoundWrite compoundWrite);

    /* JADX INFO: renamed from: k */
    void mo84484k(QuerySpec querySpec, Node node);

    /* JADX INFO: renamed from: l */
    void mo84485l(Path path, CompoundWrite compoundWrite);

    /* JADX INFO: renamed from: m */
    CacheNode mo84486m(QuerySpec querySpec);

    /* JADX INFO: renamed from: n */
    void mo84487n(QuerySpec querySpec, Set set, Set set2);

    /* JADX INFO: renamed from: o */
    void mo84488o(QuerySpec querySpec);

    /* JADX INFO: renamed from: p */
    void mo84489p(Path path, Node node);
}
