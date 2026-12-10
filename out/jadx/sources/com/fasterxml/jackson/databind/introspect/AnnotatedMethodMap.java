package com.fasterxml.jackson.databind.introspect;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class AnnotatedMethodMap implements Iterable<AnnotatedMethod> {

    /* JADX INFO: renamed from: b */
    protected Map f70854b;

    public AnnotatedMethodMap() {
    }

    public AnnotatedMethodMap(Map map) {
        this.f70854b = map;
    }

    /* JADX INFO: renamed from: a */
    public AnnotatedMethod m64498a(String str, Class[] clsArr) {
        Map map = this.f70854b;
        if (map == null) {
            return null;
        }
        return (AnnotatedMethod) map.get(new MemberKey(str, clsArr));
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotatedMethod> iterator() {
        Map map = this.f70854b;
        return map == null ? Collections.emptyIterator() : map.values().iterator();
    }
}
