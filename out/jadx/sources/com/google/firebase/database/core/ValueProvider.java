package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes11.dex */
abstract class ValueProvider {

    /* JADX INFO: loaded from: classes.dex */
    public static class DeferredValueProvider extends ValueProvider {

        /* JADX INFO: renamed from: a */
        private final SyncTree f90549a;

        /* JADX INFO: renamed from: b */
        private final Path f90550b;

        DeferredValueProvider(SyncTree syncTree, Path path) {
            this.f90549a = syncTree;
            this.f90550b = path;
        }

        @Override // com.google.firebase.database.core.ValueProvider
        /* JADX INFO: renamed from: a */
        public ValueProvider mo84422a(ChildKey childKey) {
            return new DeferredValueProvider(this.f90549a, this.f90550b.m84188h(childKey));
        }

        @Override // com.google.firebase.database.core.ValueProvider
        /* JADX INFO: renamed from: b */
        public Node mo84423b() {
            return this.f90549a.m84370J(this.f90550b, new ArrayList());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class ExistingValueProvider extends ValueProvider {

        /* JADX INFO: renamed from: a */
        private final Node f90551a;

        ExistingValueProvider(Node node) {
            this.f90551a = node;
        }

        @Override // com.google.firebase.database.core.ValueProvider
        /* JADX INFO: renamed from: a */
        public ValueProvider mo84422a(ChildKey childKey) {
            return new ExistingValueProvider(this.f90551a.mo84793b0(childKey));
        }

        @Override // com.google.firebase.database.core.ValueProvider
        /* JADX INFO: renamed from: b */
        public Node mo84423b() {
            return this.f90551a;
        }
    }

    ValueProvider() {
    }

    /* JADX INFO: renamed from: a */
    public abstract ValueProvider mo84422a(ChildKey childKey);

    /* JADX INFO: renamed from: b */
    public abstract Node mo84423b();
}
