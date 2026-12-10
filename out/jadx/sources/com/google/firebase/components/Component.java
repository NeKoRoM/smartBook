package com.google.firebase.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public final class Component<T> {

    /* JADX INFO: renamed from: a */
    private final String f88923a;

    /* JADX INFO: renamed from: b */
    private final Set f88924b;

    /* JADX INFO: renamed from: c */
    private final Set f88925c;

    /* JADX INFO: renamed from: d */
    private final int f88926d;

    /* JADX INFO: renamed from: e */
    private final int f88927e;

    /* JADX INFO: renamed from: f */
    private final ComponentFactory f88928f;

    /* JADX INFO: renamed from: g */
    private final Set f88929g;

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder<T> {

        /* JADX INFO: renamed from: a */
        private String f88930a;

        /* JADX INFO: renamed from: b */
        private final Set f88931b;

        /* JADX INFO: renamed from: c */
        private final Set f88932c;

        /* JADX INFO: renamed from: d */
        private int f88933d;

        /* JADX INFO: renamed from: e */
        private int f88934e;

        /* JADX INFO: renamed from: f */
        private ComponentFactory f88935f;

        /* JADX INFO: renamed from: g */
        private final Set f88936g;

        private Builder(Qualified qualified, Qualified... qualifiedArr) {
            this.f88930a = null;
            HashSet hashSet = new HashSet();
            this.f88931b = hashSet;
            this.f88932c = new HashSet();
            this.f88933d = 0;
            this.f88934e = 0;
            this.f88936g = new HashSet();
            Preconditions.m82560c(qualified, "Null interface");
            hashSet.add(qualified);
            for (Qualified qualified2 : qualifiedArr) {
                Preconditions.m82560c(qualified2, "Null interface");
            }
            Collections.addAll(this.f88931b, qualifiedArr);
        }

        private Builder(Class cls, Class... clsArr) {
            this.f88930a = null;
            HashSet hashSet = new HashSet();
            this.f88931b = hashSet;
            this.f88932c = new HashSet();
            this.f88933d = 0;
            this.f88934e = 0;
            this.f88936g = new HashSet();
            Preconditions.m82560c(cls, "Null interface");
            hashSet.add(Qualified.m82563b(cls));
            for (Class cls2 : clsArr) {
                Preconditions.m82560c(cls2, "Null interface");
                this.f88931b.add(Qualified.m82563b(cls2));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public Builder m82462g() {
            this.f88934e = 1;
            return this;
        }

        /* JADX INFO: renamed from: i */
        private Builder m82463i(int i3) {
            Preconditions.m82561d(this.f88933d == 0, "Instantiation type has already been set.");
            this.f88933d = i3;
            return this;
        }

        /* JADX INFO: renamed from: j */
        private void m82464j(Qualified qualified) {
            Preconditions.m82558a(!this.f88931b.contains(qualified), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        /* JADX INFO: renamed from: b */
        public Builder m82465b(Dependency dependency) {
            Preconditions.m82560c(dependency, "Null dependency");
            m82464j(dependency.m82532c());
            this.f88932c.add(dependency);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m82466c() {
            return m82463i(1);
        }

        /* JADX INFO: renamed from: d */
        public Component m82467d() {
            Preconditions.m82561d(this.f88935f != null, "Missing required property: factory.");
            return new Component(this.f88930a, new HashSet(this.f88931b), new HashSet(this.f88932c), this.f88933d, this.f88934e, this.f88935f, this.f88936g);
        }

        /* JADX INFO: renamed from: e */
        public Builder m82468e() {
            return m82463i(2);
        }

        /* JADX INFO: renamed from: f */
        public Builder m82469f(ComponentFactory componentFactory) {
            this.f88935f = (ComponentFactory) Preconditions.m82560c(componentFactory, "Null factory");
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m82470h(String str) {
            this.f88930a = str;
            return this;
        }
    }

    private Component(String str, Set set, Set set2, int i3, int i4, ComponentFactory componentFactory, Set set3) {
        this.f88923a = str;
        this.f88924b = Collections.unmodifiableSet(set);
        this.f88925c = Collections.unmodifiableSet(set2);
        this.f88926d = i3;
        this.f88927e = i4;
        this.f88928f = componentFactory;
        this.f88929g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: renamed from: c */
    public static Builder m82443c(Qualified qualified) {
        return new Builder(qualified, new Qualified[0]);
    }

    /* JADX INFO: renamed from: d */
    public static Builder m82444d(Qualified qualified, Qualified... qualifiedArr) {
        return new Builder(qualified, qualifiedArr);
    }

    /* JADX INFO: renamed from: e */
    public static Builder m82445e(Class cls) {
        return new Builder(cls, new Class[0]);
    }

    /* JADX INFO: renamed from: f */
    public static Builder m82446f(Class cls, Class... clsArr) {
        return new Builder(cls, clsArr);
    }

    /* JADX INFO: renamed from: l */
    public static Component m82447l(final Object obj, Class cls) {
        return m82448m(cls).m82469f(new ComponentFactory() { // from class: com.google.firebase.components.a
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return Component.m82449q(obj, componentContainer);
            }
        }).m82467d();
    }

    /* JADX INFO: renamed from: m */
    public static Builder m82448m(Class cls) {
        return m82445e(cls).m82462g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Object m82449q(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static /* synthetic */ Object m82450r(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    /* JADX INFO: renamed from: s */
    public static Component m82451s(final Object obj, Class cls, Class... clsArr) {
        return m82446f(cls, clsArr).m82469f(new ComponentFactory() { // from class: com.google.firebase.components.b
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return Component.m82450r(obj, componentContainer);
            }
        }).m82467d();
    }

    /* JADX INFO: renamed from: g */
    public Set m82452g() {
        return this.f88925c;
    }

    /* JADX INFO: renamed from: h */
    public ComponentFactory m82453h() {
        return this.f88928f;
    }

    /* JADX INFO: renamed from: i */
    public String m82454i() {
        return this.f88923a;
    }

    /* JADX INFO: renamed from: j */
    public Set m82455j() {
        return this.f88924b;
    }

    /* JADX INFO: renamed from: k */
    public Set m82456k() {
        return this.f88929g;
    }

    /* JADX INFO: renamed from: n */
    public boolean m82457n() {
        return this.f88926d == 1;
    }

    /* JADX INFO: renamed from: o */
    public boolean m82458o() {
        return this.f88926d == 2;
    }

    /* JADX INFO: renamed from: p */
    public boolean m82459p() {
        return this.f88927e == 0;
    }

    /* JADX INFO: renamed from: t */
    public Component m82460t(ComponentFactory componentFactory) {
        return new Component(this.f88923a, this.f88924b, this.f88925c, this.f88926d, this.f88927e, componentFactory, this.f88929g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f88924b.toArray()) + ">{" + this.f88926d + ", type=" + this.f88927e + ", deps=" + Arrays.toString(this.f88925c.toArray()) + "}";
    }
}
