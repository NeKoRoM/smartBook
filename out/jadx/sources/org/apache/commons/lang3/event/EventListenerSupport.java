package org.apache.commons.lang3.event;

import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class EventListenerSupport<L> implements Serializable {

    /* JADX INFO: renamed from: b */
    private List f185634b;

    /* JADX INFO: loaded from: classes3.dex */
    protected class ProxyInvocationHandler implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ EventListenerSupport f185635a;

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
            Iterator it = this.f185635a.f185634b.iterator();
            while (it.hasNext()) {
                method.invoke(it.next(), objArr);
            }
            return null;
        }
    }
}
