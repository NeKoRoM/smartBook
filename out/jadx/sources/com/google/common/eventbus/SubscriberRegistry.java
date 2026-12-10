package com.google.common.eventbus;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.primitives.Primitives;
import com.google.common.reflect.TypeToken;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
final class SubscriberRegistry {

    /* JADX INFO: renamed from: a */
    private static final LoadingCache f87508a = CacheBuilder.m79402q().m79419s().m79403a(new CacheLoader<Class<?>, ImmutableList<Method>>() { // from class: com.google.common.eventbus.SubscriberRegistry.1
        @Override // com.google.common.cache.CacheLoader
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ImmutableList mo79427a(Class cls) {
            return SubscriberRegistry.m81251b(cls);
        }
    });

    /* JADX INFO: renamed from: b */
    private static final LoadingCache f87509b = CacheBuilder.m79402q().m79419s().m79403a(new CacheLoader<Class<?>, ImmutableSet<Class<?>>>() { // from class: com.google.common.eventbus.SubscriberRegistry.2
        @Override // com.google.common.cache.CacheLoader
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ImmutableSet mo79427a(Class cls) {
            return ImmutableSet.m80311v(TypeToken.m81842p(cls).m81848o().mo81849M());
        }
    });

    /* JADX INFO: loaded from: classes2.dex */
    private static final class MethodIdentifier {

        /* JADX INFO: renamed from: a */
        private final String f87510a;

        /* JADX INFO: renamed from: b */
        private final List f87511b;

        MethodIdentifier(Method method) {
            this.f87510a = method.getName();
            this.f87511b = Arrays.asList(method.getParameterTypes());
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MethodIdentifier)) {
                return false;
            }
            MethodIdentifier methodIdentifier = (MethodIdentifier) obj;
            return this.f87510a.equals(methodIdentifier.f87510a) && this.f87511b.equals(methodIdentifier.f87511b);
        }

        public int hashCode() {
            return Objects.m79273b(this.f87510a, this.f87511b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static ImmutableList m81251b(Class cls) {
        Set setMo81849M = TypeToken.m81842p(cls).m81848o().mo81849M();
        HashMap mapM80659A = Maps.m80659A();
        Iterator it = setMo81849M.iterator();
        while (it.hasNext()) {
            for (Method method : ((Class) it.next()).getDeclaredMethods()) {
                if (method.isAnnotationPresent(Subscribe.class) && !method.isSynthetic()) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    Preconditions.m79297k(parameterTypes.length == 1, "Method %s has @Subscribe annotation but has %s parameters. Subscriber methods must have exactly 1 parameter.", method, parameterTypes.length);
                    Preconditions.m79299m(!parameterTypes[0].isPrimitive(), "@Subscribe method %s's parameter is %s. Subscriber methods cannot accept primitives. Consider changing the parameter to %s.", method, parameterTypes[0].getName(), Primitives.m81744b(parameterTypes[0]).getSimpleName());
                    MethodIdentifier methodIdentifier = new MethodIdentifier(method);
                    if (!mapM80659A.containsKey(methodIdentifier)) {
                        mapM80659A.put(methodIdentifier, method);
                    }
                }
            }
        }
        return ImmutableList.m80205u(mapM80659A.values());
    }
}
