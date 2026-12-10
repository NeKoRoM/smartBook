package org.apache.commons.lang3.event;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Set;
import org.apache.commons.lang3.reflect.MethodUtils;

/* JADX INFO: loaded from: classes13.dex */
public class EventUtils {

    /* JADX INFO: loaded from: classes9.dex */
    private static class EventBindingInvocationHandler implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        private final Object f185636a;

        /* JADX INFO: renamed from: b */
        private final String f185637b;

        /* JADX INFO: renamed from: c */
        private final Set f185638c;

        /* JADX INFO: renamed from: a */
        private boolean m163316a(Method method) {
            return MethodUtils.m163360g(this.f185636a.getClass(), this.f185637b, method.getParameterTypes()) != null;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (this.f185638c.isEmpty() || this.f185638c.contains(method.getName())) {
                return m163316a(method) ? MethodUtils.m163368o(this.f185636a, this.f185637b, objArr) : MethodUtils.m163367n(this.f185636a, this.f185637b);
            }
            return null;
        }
    }
}
