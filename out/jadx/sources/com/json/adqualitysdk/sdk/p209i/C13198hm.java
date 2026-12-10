package com.json.adqualitysdk.sdk.p209i;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hm */
/* JADX INFO: loaded from: classes5.dex */
public final class C13198hm {

    /* JADX INFO: renamed from: ﻐ */
    private C13198hm f98436;

    /* JADX INFO: renamed from: ﾒ */
    private C13085dh f98437;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hm$e */
    /* JADX INFO: loaded from: classes11.dex */
    static class e {

        /* JADX INFO: renamed from: ﻛ */
        private int f98438;

        /* JADX INFO: renamed from: ﾇ */
        private C13199hn f98439;

        private e() {
        }

        /* synthetic */ e(byte b3) {
            this();
        }

        /* JADX INFO: renamed from: ﾇ */
        public final C13199hn m92709() {
            return this.f98439;
        }

        /* JADX INFO: renamed from: ﾇ */
        public final void m92710(C13199hn c13199hn) {
            this.f98439 = c13199hn;
            this.f98438 = c13199hn.m92721();
        }

        /* JADX INFO: renamed from: ﾒ */
        public final boolean m92711(Method method) {
            if (this.f98439 == null || (method.getModifiers() & this.f98439.m92663()) != this.f98439.m92663() || (method.getModifiers() & this.f98439.m92660()) != 0 || this.f98439.m92722().contains(method.getReturnType())) {
                return false;
            }
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (this.f98439.m92718() != -1 && this.f98439.m92718() != parameterTypes.length) {
                return false;
            }
            List<Class> listM92719 = this.f98439.m92719();
            if (listM92719 != null) {
                if (listM92719.size() != parameterTypes.length) {
                    return false;
                }
                for (int i3 = 0; i3 < listM92719.size(); i3++) {
                    if (!listM92719.get(i3).equals(parameterTypes[i3])) {
                        return false;
                    }
                }
            }
            if (this.f98439.m92723() != null ? this.f98439.m92720() ? method.getReturnType().equals(this.f98439.m92723()) : this.f98439.m92723().isAssignableFrom(method.getReturnType()) : true) {
                int i4 = this.f98438;
                if (i4 == 0) {
                    return true;
                }
                this.f98438 = i4 - 1;
            }
            return false;
        }
    }

    public C13198hm() {
    }

    public C13198hm(C13085dh c13085dh, C13198hm c13198hm) {
        this.f98437 = c13085dh;
        this.f98436 = c13198hm;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m92698(Class cls, e eVar, List<Method> list) {
        C13199hn c13199hnM92709 = eVar.m92709();
        for (Method method : (c13199hnM92709 == null || !c13199hnM92709.m92659()) ? Arrays.asList(cls.getDeclaredMethods()) : m92701(cls, c13199hnM92709.m92659(), c13199hnM92709.m92662())) {
            if (eVar.m92711(method)) {
                list.add(method);
            }
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static Method m92699(Class cls, C13199hn c13199hn) {
        ArrayList arrayList = new ArrayList();
        m92702(cls, c13199hn, arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Method) arrayList.get(0);
    }

    /* JADX INFO: renamed from: ﾒ */
    public static List<Method> m92700(Class cls, C13199hn c13199hn) {
        ArrayList arrayList = new ArrayList();
        m92702(cls, c13199hn, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static List<Method> m92701(Class cls, boolean z2, int i3) {
        Method[] methodArrM93240 = new Method[0];
        if (cls != null) {
            methodArrM93240 = C13266ka.m93240(cls.getDeclaredMethods(), cls.getMethods());
            if (!z2) {
                return Arrays.asList(methodArrM93240);
            }
            Class superclass = cls.getSuperclass();
            for (int i4 = 0; superclass != null && i4 != i3; i4++) {
                methodArrM93240 = C13266ka.m93240(C13266ka.m93240(methodArrM93240, superclass.getDeclaredMethods()), superclass.getMethods());
                superclass = superclass.getSuperclass();
            }
        }
        return Arrays.asList(methodArrM93240);
    }

    /* JADX INFO: renamed from: ﾒ */
    private static void m92702(Class cls, C13199hn c13199hn, List<Method> list) {
        e eVar = new e((byte) 0);
        eVar.m92710(c13199hn);
        m92698(cls, eVar, list);
    }

    /* JADX INFO: renamed from: ﻐ */
    public final List<C13084dg> m92703() {
        ArrayList arrayList = new ArrayList(this.f98437.m92394());
        C13198hm c13198hm = this.f98436;
        if (c13198hm != null) {
            arrayList.addAll(c13198hm.m92703());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ｋ */
    public final C13093dp m92704(String str) {
        C13093dp c13093dp;
        C13198hm c13198hm = this;
        do {
            c13093dp = c13198hm.f98437.m92397().get(str);
            if (c13093dp != null) {
                break;
            }
            c13198hm = c13198hm.f98436;
        } while (c13198hm != null);
        return c13093dp;
    }

    /* JADX INFO: renamed from: ｋ */
    public final List<String> m92705() {
        ArrayList arrayList = new ArrayList(this.f98437.m92400());
        C13198hm c13198hm = this.f98436;
        if (c13198hm != null) {
            arrayList.addAll(c13198hm.m92705());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final C13088dk m92706(String str) {
        C13088dk c13088dk;
        C13198hm c13198hm = this;
        do {
            c13088dk = c13198hm.f98437.m92395().get(str);
            if (c13088dk != null) {
                break;
            }
            c13198hm = c13198hm.f98436;
        } while (c13198hm != null);
        return c13088dk;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final C13198hm m92707() {
        return this.f98436;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final String m92708() {
        return this.f98437.m92396();
    }
}
