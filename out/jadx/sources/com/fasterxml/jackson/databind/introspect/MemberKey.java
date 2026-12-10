package com.fasterxml.jackson.databind.introspect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class MemberKey {

    /* JADX INFO: renamed from: c */
    static final Class[] f70918c = new Class[0];

    /* JADX INFO: renamed from: a */
    final String f70919a;

    /* JADX INFO: renamed from: b */
    final Class[] f70920b;

    public MemberKey(String str, Class[] clsArr) {
        this.f70919a = str;
        this.f70920b = clsArr == null ? f70918c : clsArr;
    }

    public MemberKey(Constructor constructor) {
        this("", constructor.getParameterTypes());
    }

    public MemberKey(Method method) {
        this(method.getName(), method.getParameterTypes());
    }

    /* JADX INFO: renamed from: a */
    public int m64607a() {
        return this.f70920b.length;
    }

    /* JADX INFO: renamed from: b */
    public String m64608b() {
        return this.f70919a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != MemberKey.class) {
            return false;
        }
        MemberKey memberKey = (MemberKey) obj;
        if (!this.f70919a.equals(memberKey.f70919a)) {
            return false;
        }
        Class[] clsArr = memberKey.f70920b;
        int length = this.f70920b.length;
        if (clsArr.length != length) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (clsArr[i3] != this.f70920b[i3]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.f70919a.hashCode() + this.f70920b.length;
    }

    public String toString() {
        return this.f70919a + "(" + this.f70920b.length + "-args)";
    }
}
