package com.google.firebase.database.core.persistence;

import android.util.Log;
import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes9.dex */
public class NoopPersistenceManager implements PersistenceManager {

    /* JADX INFO: renamed from: a */
    private boolean f90605a = false;

    /* JADX INFO: renamed from: q */
    private void m84490q() {
        Utilities.m84588g(this.f90605a, "Transaction expected to already be in progress.");
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: a */
    public List mo84474a() {
        return Collections.emptyList();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: b */
    public void mo84475b() {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: c */
    public void mo84476c(long j3) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: d */
    public void mo84477d(Path path, Node node, long j3) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: e */
    public void mo84478e(Path path, CompoundWrite compoundWrite, long j3) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: f */
    public void mo84479f(QuerySpec querySpec, Set set) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: g */
    public Object mo84480g(Callable callable) {
        Utilities.m84588g(!this.f90605a, "runInTransaction called when an existing transaction is already in progress.");
        this.f90605a = true;
        try {
            Object objCall = callable.call();
            this.f90605a = false;
            return objCall;
        } catch (Throwable th) {
            try {
                Log.e("NoopPersistenceManager", "Caught Throwable.", th);
                throw new RuntimeException(th);
            } catch (Throwable th2) {
                this.f90605a = false;
                throw th2;
            }
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: h */
    public void mo84481h(QuerySpec querySpec) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: i */
    public void mo84482i(QuerySpec querySpec) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: j */
    public void mo84483j(Path path, CompoundWrite compoundWrite) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: k */
    public void mo84484k(QuerySpec querySpec, Node node) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: l */
    public void mo84485l(Path path, CompoundWrite compoundWrite) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: m */
    public CacheNode mo84486m(QuerySpec querySpec) {
        return new CacheNode(IndexedNode.m84846e(EmptyNode.m84834k(), querySpec.m84691c()), false, false);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: n */
    public void mo84487n(QuerySpec querySpec, Set set, Set set2) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: o */
    public void mo84488o(QuerySpec querySpec) {
        m84490q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: p */
    public void mo84489p(Path path, Node node) {
        m84490q();
    }
}
