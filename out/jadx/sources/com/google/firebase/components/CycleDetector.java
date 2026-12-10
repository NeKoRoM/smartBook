package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class CycleDetector {

    private static class ComponentNode {

        /* JADX INFO: renamed from: a */
        private final Component f88954a;

        /* JADX INFO: renamed from: b */
        private final Set f88955b = new HashSet();

        /* JADX INFO: renamed from: c */
        private final Set f88956c = new HashSet();

        ComponentNode(Component component) {
            this.f88954a = component;
        }

        /* JADX INFO: renamed from: a */
        void m82514a(ComponentNode componentNode) {
            this.f88955b.add(componentNode);
        }

        /* JADX INFO: renamed from: b */
        void m82515b(ComponentNode componentNode) {
            this.f88956c.add(componentNode);
        }

        /* JADX INFO: renamed from: c */
        Component m82516c() {
            return this.f88954a;
        }

        /* JADX INFO: renamed from: d */
        Set m82517d() {
            return this.f88955b;
        }

        /* JADX INFO: renamed from: e */
        boolean m82518e() {
            return this.f88955b.isEmpty();
        }

        /* JADX INFO: renamed from: f */
        boolean m82519f() {
            return this.f88956c.isEmpty();
        }

        /* JADX INFO: renamed from: g */
        void m82520g(ComponentNode componentNode) {
            this.f88956c.remove(componentNode);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class Dep {

        /* JADX INFO: renamed from: a */
        private final Qualified f88957a;

        /* JADX INFO: renamed from: b */
        private final boolean f88958b;

        private Dep(Qualified qualified, boolean z2) {
            this.f88957a = qualified;
            this.f88958b = z2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Dep)) {
                return false;
            }
            Dep dep = (Dep) obj;
            return dep.f88957a.equals(this.f88957a) && dep.f88958b == this.f88958b;
        }

        public int hashCode() {
            return ((this.f88957a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f88958b).hashCode();
        }
    }

    /* JADX INFO: renamed from: a */
    static void m82511a(List list) {
        Set<ComponentNode> setM82513c = m82513c(list);
        Set setM82512b = m82512b(setM82513c);
        int i3 = 0;
        while (!setM82512b.isEmpty()) {
            ComponentNode componentNode = (ComponentNode) setM82512b.iterator().next();
            setM82512b.remove(componentNode);
            i3++;
            for (ComponentNode componentNode2 : componentNode.m82517d()) {
                componentNode2.m82520g(componentNode);
                if (componentNode2.m82519f()) {
                    setM82512b.add(componentNode2);
                }
            }
        }
        if (i3 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ComponentNode componentNode3 : setM82513c) {
            if (!componentNode3.m82519f() && !componentNode3.m82518e()) {
                arrayList.add(componentNode3.m82516c());
            }
        }
        throw new DependencyCycleException(arrayList);
    }

    /* JADX INFO: renamed from: b */
    private static Set m82512b(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ComponentNode componentNode = (ComponentNode) it.next();
            if (componentNode.m82519f()) {
                hashSet.add(componentNode);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: c */
    private static Set m82513c(List list) {
        Set<ComponentNode> set;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (ComponentNode componentNode : (Set) it2.next()) {
                        for (Dependency dependency : componentNode.m82516c().m82452g()) {
                            if (dependency.m82534e() && (set = (Set) map.get(new Dep(dependency.m82532c(), dependency.m82536g()))) != null) {
                                for (ComponentNode componentNode2 : set) {
                                    componentNode.m82514a(componentNode2);
                                    componentNode2.m82515b(componentNode);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            Component component = (Component) it.next();
            ComponentNode componentNode3 = new ComponentNode(component);
            for (Qualified qualified : component.m82455j()) {
                Dep dep = new Dep(qualified, !component.m82459p());
                if (!map.containsKey(dep)) {
                    map.put(dep, new HashSet());
                }
                Set set2 = (Set) map.get(dep);
                if (!set2.isEmpty() && !dep.f88958b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", qualified));
                }
                set2.add(componentNode3);
            }
        }
    }
}
