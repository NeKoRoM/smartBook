package org.apache.commons.p422io.input;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes9.dex */
public class ClassLoaderObjectInputStream extends ObjectInputStream {

    /* JADX INFO: renamed from: b */
    private final ClassLoader f184927b;

    @Override // java.io.ObjectInputStream
    protected Class resolveClass(ObjectStreamClass objectStreamClass) {
        try {
            return Class.forName(objectStreamClass.getName(), false, this.f184927b);
        } catch (ClassNotFoundException unused) {
            return super.resolveClass(objectStreamClass);
        }
    }

    @Override // java.io.ObjectInputStream
    protected Class resolveProxyClass(String[] strArr) {
        Class[] clsArr = new Class[strArr.length];
        for (int i3 = 0; i3 < strArr.length; i3++) {
            clsArr[i3] = Class.forName(strArr[i3], false, this.f184927b);
        }
        try {
            return Proxy.getProxyClass(this.f184927b, clsArr);
        } catch (IllegalArgumentException unused) {
            return super.resolveProxyClass(strArr);
        }
    }
}
