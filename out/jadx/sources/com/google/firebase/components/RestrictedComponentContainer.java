package com.google.firebase.components;

import com.google.firebase.events.Publisher;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class RestrictedComponentContainer implements ComponentContainer {

    /* JADX INFO: renamed from: a */
    private final Set f88977a;

    /* JADX INFO: renamed from: b */
    private final Set f88978b;

    /* JADX INFO: renamed from: c */
    private final Set f88979c;

    /* JADX INFO: renamed from: d */
    private final Set f88980d;

    /* JADX INFO: renamed from: e */
    private final Set f88981e;

    /* JADX INFO: renamed from: f */
    private final Set f88982f;

    /* JADX INFO: renamed from: g */
    private final ComponentContainer f88983g;

    private static class RestrictedPublisher implements Publisher {

        /* JADX INFO: renamed from: a */
        private final Set f88984a;

        /* JADX INFO: renamed from: b */
        private final Publisher f88985b;

        public RestrictedPublisher(Set set, Publisher publisher) {
            this.f88984a = set;
            this.f88985b = publisher;
        }
    }

    RestrictedComponentContainer(Component component, ComponentContainer componentContainer) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (Dependency dependency : component.m82452g()) {
            if (dependency.m82534e()) {
                if (dependency.m82536g()) {
                    hashSet4.add(dependency.m82532c());
                } else {
                    hashSet.add(dependency.m82532c());
                }
            } else if (dependency.m82533d()) {
                hashSet3.add(dependency.m82532c());
            } else if (dependency.m82536g()) {
                hashSet5.add(dependency.m82532c());
            } else {
                hashSet2.add(dependency.m82532c());
            }
        }
        if (!component.m82456k().isEmpty()) {
            hashSet.add(Qualified.m82563b(Publisher.class));
        }
        this.f88977a = Collections.unmodifiableSet(hashSet);
        this.f88978b = Collections.unmodifiableSet(hashSet2);
        this.f88979c = Collections.unmodifiableSet(hashSet3);
        this.f88980d = Collections.unmodifiableSet(hashSet4);
        this.f88981e = Collections.unmodifiableSet(hashSet5);
        this.f88982f = component.m82456k();
        this.f88983g = componentContainer;
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: a */
    public Object mo82471a(Class cls) {
        if (!this.f88977a.contains(Qualified.m82563b(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objMo82471a = this.f88983g.mo82471a(cls);
        return !cls.equals(Publisher.class) ? objMo82471a : new RestrictedPublisher(this.f88982f, (Publisher) objMo82471a);
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Set mo82472b(Class cls) {
        return AbstractC11726c.m82569f(this, cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: c */
    public Provider mo82473c(Class cls) {
        return mo82475e(Qualified.m82563b(cls));
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: d */
    public Deferred mo82474d(Qualified qualified) {
        if (this.f88979c.contains(qualified)) {
            return this.f88983g.mo82474d(qualified);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", qualified));
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: e */
    public Provider mo82475e(Qualified qualified) {
        if (this.f88978b.contains(qualified)) {
            return this.f88983g.mo82475e(qualified);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", qualified));
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: f */
    public Set mo82476f(Qualified qualified) {
        if (this.f88980d.contains(qualified)) {
            return this.f88983g.mo82476f(qualified);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", qualified));
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: g */
    public Provider mo82477g(Qualified qualified) {
        if (this.f88981e.contains(qualified)) {
            return this.f88983g.mo82477g(qualified);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", qualified));
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: h */
    public Object mo82478h(Qualified qualified) {
        if (this.f88977a.contains(qualified)) {
            return this.f88983g.mo82478h(qualified);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", qualified));
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: i */
    public Deferred mo82479i(Class cls) {
        return mo82474d(Qualified.m82563b(cls));
    }
}
