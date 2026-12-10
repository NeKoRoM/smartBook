package com.google.firebase.components;

import android.util.Log;
import androidx.compose.animation.core.AbstractC0565k;
import com.google.firebase.dynamicloading.ComponentLoader;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes9.dex */
public class ComponentRuntime implements ComponentContainer, ComponentLoader {

    /* JADX INFO: renamed from: i */
    private static final Provider f88941i = new Provider() { // from class: com.google.firebase.components.f
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return Collections.emptySet();
        }
    };

    /* JADX INFO: renamed from: a */
    private final Map f88942a;

    /* JADX INFO: renamed from: b */
    private final Map f88943b;

    /* JADX INFO: renamed from: c */
    private final Map f88944c;

    /* JADX INFO: renamed from: d */
    private final List f88945d;

    /* JADX INFO: renamed from: e */
    private Set f88946e;

    /* JADX INFO: renamed from: f */
    private final EventBus f88947f;

    /* JADX INFO: renamed from: g */
    private final AtomicReference f88948g;

    /* JADX INFO: renamed from: h */
    private final ComponentRegistrarProcessor f88949h;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final Executor f88950a;

        /* JADX INFO: renamed from: b */
        private final List f88951b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private final List f88952c = new ArrayList();

        /* JADX INFO: renamed from: d */
        private ComponentRegistrarProcessor f88953d = ComponentRegistrarProcessor.f88940a;

        Builder(Executor executor) {
            this.f88950a = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ ComponentRegistrar m82505f(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        /* JADX INFO: renamed from: b */
        public Builder m82506b(Component component) {
            this.f88952c.add(component);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m82507c(final ComponentRegistrar componentRegistrar) {
            this.f88951b.add(new Provider() { // from class: com.google.firebase.components.j
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    return ComponentRuntime.Builder.m82505f(componentRegistrar);
                }
            });
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m82508d(Collection collection) {
            this.f88951b.addAll(collection);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public ComponentRuntime m82509e() {
            return new ComponentRuntime(this.f88950a, this.f88951b, this.f88952c, this.f88953d);
        }

        /* JADX INFO: renamed from: g */
        public Builder m82510g(ComponentRegistrarProcessor componentRegistrarProcessor) {
            this.f88953d = componentRegistrarProcessor;
            return this;
        }
    }

    private ComponentRuntime(Executor executor, Iterable iterable, Collection collection, ComponentRegistrarProcessor componentRegistrarProcessor) {
        this.f88942a = new HashMap();
        this.f88943b = new HashMap();
        this.f88944c = new HashMap();
        this.f88946e = new HashSet();
        this.f88948g = new AtomicReference();
        EventBus eventBus = new EventBus(executor);
        this.f88947f = eventBus;
        this.f88949h = componentRegistrarProcessor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Component.m82451s(eventBus, EventBus.class, Subscriber.class, Publisher.class));
        arrayList.add(Component.m82451s(this, ComponentLoader.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Component component = (Component) it.next();
            if (component != null) {
                arrayList.add(component);
            }
        }
        this.f88945d = m82495q(iterable);
        m82493n(arrayList);
    }

    /* JADX INFO: renamed from: m */
    public static Builder m82492m(Executor executor) {
        return new Builder(executor);
    }

    /* JADX INFO: renamed from: n */
    private void m82493n(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f88945d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((Provider) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f88949h.mo82488a(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException e3) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e3);
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                for (Object obj : ((Component) it2.next()).m82455j().toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f88946e.contains(obj.toString())) {
                            it2.remove();
                            break;
                        }
                        this.f88946e.add(obj.toString());
                    }
                }
            }
            if (this.f88942a.isEmpty()) {
                CycleDetector.m82511a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f88942a.keySet());
                arrayList2.addAll(list);
                CycleDetector.m82511a(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final Component component = (Component) it3.next();
                this.f88942a.put(component, new Lazy(new Provider() { // from class: com.google.firebase.components.g
                    @Override // com.google.firebase.inject.Provider
                    public final Object get() {
                        return this.f88989a.m82496r(component);
                    }
                }));
            }
            arrayList.addAll(m82501w(list));
            arrayList.addAll(m82502x());
            m82500v();
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        m82499u();
    }

    /* JADX INFO: renamed from: o */
    private void m82494o(Map map, boolean z2) {
        for (Map.Entry entry : map.entrySet()) {
            Component component = (Component) entry.getKey();
            Provider provider = (Provider) entry.getValue();
            if (component.m82457n() || (component.m82458o() && z2)) {
                provider.get();
            }
        }
        this.f88947f.m82542d();
    }

    /* JADX INFO: renamed from: q */
    private static List m82495q(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ Object m82496r(Component component) {
        return component.m82453h().create(new RestrictedComponentContainer(component, this));
    }

    /* JADX INFO: renamed from: u */
    private void m82499u() {
        Boolean bool = (Boolean) this.f88948g.get();
        if (bool != null) {
            m82494o(this.f88942a, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: v */
    private void m82500v() {
        for (Component component : this.f88942a.keySet()) {
            for (Dependency dependency : component.m82452g()) {
                if (dependency.m82536g() && !this.f88944c.containsKey(dependency.m82532c())) {
                    this.f88944c.put(dependency.m82532c(), LazySet.m82544b(Collections.emptySet()));
                } else if (this.f88943b.containsKey(dependency.m82532c())) {
                    continue;
                } else {
                    if (dependency.m82535f()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", component, dependency.m82532c()));
                    }
                    if (!dependency.m82536g()) {
                        this.f88943b.put(dependency.m82532c(), OptionalProvider.m82551e());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private List m82501w(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Component component = (Component) it.next();
            if (component.m82459p()) {
                final Provider provider = (Provider) this.f88942a.get(component);
                for (Qualified qualified : component.m82455j()) {
                    if (this.f88943b.containsKey(qualified)) {
                        final OptionalProvider optionalProvider = (OptionalProvider) ((Provider) this.f88943b.get(qualified));
                        arrayList.add(new Runnable() { // from class: com.google.firebase.components.h
                            @Override // java.lang.Runnable
                            public final void run() {
                                optionalProvider.m82557j(provider);
                            }
                        });
                    } else {
                        this.f88943b.put(qualified, provider);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    private List m82502x() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f88942a.entrySet()) {
            Component component = (Component) entry.getKey();
            if (!component.m82459p()) {
                Provider provider = (Provider) entry.getValue();
                for (Qualified qualified : component.m82455j()) {
                    if (!map.containsKey(qualified)) {
                        map.put(qualified, new HashSet());
                    }
                    ((Set) map.get(qualified)).add(provider);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f88944c.containsKey(entry2.getKey())) {
                final LazySet lazySet = (LazySet) this.f88944c.get(entry2.getKey());
                for (final Provider provider2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: com.google.firebase.components.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            lazySet.m82546a(provider2);
                        }
                    });
                }
            } else {
                this.f88944c.put((Qualified) entry2.getKey(), LazySet.m82544b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object mo82471a(Class cls) {
        return AbstractC11726c.m82565b(this, cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Set mo82472b(Class cls) {
        return AbstractC11726c.m82569f(this, cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: c */
    public /* synthetic */ Provider mo82473c(Class cls) {
        return AbstractC11726c.m82567d(this, cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: d */
    public Deferred mo82474d(Qualified qualified) {
        Provider providerMo82475e = mo82475e(qualified);
        if (providerMo82475e == null) {
            return OptionalProvider.m82551e();
        }
        return providerMo82475e instanceof OptionalProvider ? (OptionalProvider) providerMo82475e : OptionalProvider.m82555i(providerMo82475e);
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: e */
    public synchronized Provider mo82475e(Qualified qualified) {
        Preconditions.m82560c(qualified, "Null interface requested.");
        return (Provider) this.f88943b.get(qualified);
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: f */
    public /* synthetic */ Set mo82476f(Qualified qualified) {
        return AbstractC11726c.m82568e(this, qualified);
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: g */
    public synchronized Provider mo82477g(Qualified qualified) {
        LazySet lazySet = (LazySet) this.f88944c.get(qualified);
        if (lazySet != null) {
            return lazySet;
        }
        return f88941i;
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object mo82478h(Qualified qualified) {
        return AbstractC11726c.m82564a(this, qualified);
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* JADX INFO: renamed from: i */
    public /* synthetic */ Deferred mo82479i(Class cls) {
        return AbstractC11726c.m82566c(this, cls);
    }

    /* JADX INFO: renamed from: p */
    public void m82503p(boolean z2) {
        HashMap map;
        if (AbstractC0565k.m3758a(this.f88948g, null, Boolean.valueOf(z2))) {
            synchronized (this) {
                map = new HashMap(this.f88942a);
            }
            m82494o(map, z2);
        }
    }
}
