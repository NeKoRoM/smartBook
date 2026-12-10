package dagger.android;

import dagger.internal.DaggerCollections;
import dagger.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DispatchingAndroidInjector<T> implements AndroidInjector<T> {

    /* JADX INFO: renamed from: a */
    private final Map f162325a;

    public static final class InvalidInjectorBindingException extends RuntimeException {
        InvalidInjectorBindingException(String str, ClassCastException classCastException) {
            super(str, classCastException);
        }
    }

    DispatchingAndroidInjector(Map map, Map map2) {
        this.f162325a = m143723d(map, map2);
    }

    /* JADX INFO: renamed from: b */
    private String m143722b(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (this.f162325a.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        return arrayList.isEmpty() ? String.format("No injector factory bound for Class<%s>", obj.getClass().getCanonicalName()) : String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", obj.getClass().getCanonicalName(), arrayList);
    }

    /* JADX INFO: renamed from: d */
    private static Map m143723d(Map map, Map map2) {
        if (map.isEmpty()) {
            return map2;
        }
        LinkedHashMap linkedHashMapM143794c = DaggerCollections.m143794c(map.size() + map2.size());
        linkedHashMapM143794c.putAll(map2);
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMapM143794c.put(((Class) entry.getKey()).getName(), entry.getValue());
        }
        return Collections.unmodifiableMap(linkedHashMapM143794c);
    }

    @Override // dagger.android.AndroidInjector
    /* JADX INFO: renamed from: a */
    public void mo143715a(Object obj) {
        if (!m143724c(obj)) {
            throw new IllegalArgumentException(m143722b(obj));
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m143724c(Object obj) {
        Provider provider = (Provider) this.f162325a.get(obj.getClass().getName());
        if (provider == null) {
            return false;
        }
        AndroidInjector.Factory factory = (AndroidInjector.Factory) provider.get();
        try {
            ((AndroidInjector) Preconditions.m143819d(factory.mo143716a(obj), "%s.create(I) should not return null.", factory.getClass())).mo143715a(obj);
            return true;
        } catch (ClassCastException e3) {
            throw new InvalidInjectorBindingException(String.format("%s does not implement AndroidInjector.Factory<%s>", factory.getClass().getCanonicalName(), obj.getClass().getCanonicalName()), e3);
        }
    }
}
