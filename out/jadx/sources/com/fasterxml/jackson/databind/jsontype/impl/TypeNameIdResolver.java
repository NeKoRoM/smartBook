package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class TypeNameIdResolver extends TypeIdResolverBase {

    /* JADX INFO: renamed from: c */
    protected final MapperConfig f71085c;

    /* JADX INFO: renamed from: d */
    protected final ConcurrentHashMap f71086d;

    /* JADX INFO: renamed from: e */
    protected final Map f71087e;

    /* JADX INFO: renamed from: f */
    protected final boolean f71088f;

    protected TypeNameIdResolver(MapperConfig mapperConfig, JavaType javaType, ConcurrentHashMap concurrentHashMap, HashMap map) {
        super(javaType, mapperConfig.m63496B());
        this.f71085c = mapperConfig;
        this.f71086d = concurrentHashMap;
        this.f71087e = map;
        this.f71088f = mapperConfig.m63500F(MapperFeature.ACCEPT_CASE_INSENSITIVE_VALUES);
    }

    /* JADX INFO: renamed from: g */
    protected static String m64852g(Class cls) {
        String name = cls.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf < 0 ? name : name.substring(iLastIndexOf + 1);
    }

    /* JADX INFO: renamed from: i */
    public static TypeNameIdResolver m64853i(MapperConfig mapperConfig, JavaType javaType, Collection collection, boolean z2, boolean z3) {
        HashMap map;
        ConcurrentHashMap concurrentHashMap;
        if (z2 == z3) {
            throw new IllegalArgumentException();
        }
        if (z2) {
            concurrentHashMap = new ConcurrentHashMap();
            map = null;
        } else {
            map = new HashMap();
            concurrentHashMap = new ConcurrentHashMap(4);
        }
        boolean zM63500F = mapperConfig.m63500F(MapperFeature.ACCEPT_CASE_INSENSITIVE_VALUES);
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                NamedType namedType = (NamedType) it.next();
                Class clsM64770a = namedType.m64770a();
                String name = namedType.m64771b() ? namedType.getName() : m64852g(clsM64770a);
                if (z2) {
                    concurrentHashMap.put(clsM64770a.getName(), name);
                }
                if (z3) {
                    if (zM63500F) {
                        name = name.toLowerCase();
                    }
                    JavaType javaType2 = (JavaType) map.get(name);
                    if (javaType2 == null || !clsM64770a.isAssignableFrom(javaType2.m63133s())) {
                        map.put(name, mapperConfig.m63506e(clsM64770a));
                    }
                }
            }
        }
        return new TypeNameIdResolver(mapperConfig, javaType, concurrentHashMap, map);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: a */
    public String mo64792a(Object obj) {
        return m64855j(obj.getClass());
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase, com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: b */
    public String mo64793b() {
        TreeSet treeSet = new TreeSet();
        for (Map.Entry entry : this.f71087e.entrySet()) {
            if (((JavaType) entry.getValue()).mo63100E()) {
                treeSet.add(entry.getKey());
            }
        }
        return treeSet.toString();
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase, com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: c */
    public JavaType mo64794c(DatabindContext databindContext, String str) {
        return m64854h(str);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: e */
    public String mo64796e(Object obj, Class cls) {
        return obj == null ? m64855j(cls) : mo64792a(obj);
    }

    /* JADX INFO: renamed from: h */
    protected JavaType m64854h(String str) {
        if (this.f71088f) {
            str = str.toLowerCase();
        }
        return (JavaType) this.f71087e.get(str);
    }

    /* JADX INFO: renamed from: j */
    protected String m64855j(Class cls) {
        if (cls == null) {
            return null;
        }
        String name = cls.getName();
        String strM64852g = (String) this.f71086d.get(name);
        if (strM64852g == null) {
            Class clsM63133s = this.f71083a.m65427K(cls).m63133s();
            if (this.f71085c.m63499E()) {
                strM64852g = this.f71085c.m63508g().mo62892d0(this.f71085c.m63498D(clsM63133s).mo62959s());
            }
            if (strM64852g == null) {
                strM64852g = m64852g(clsM63133s);
            }
            this.f71086d.put(name, strM64852g);
        }
        return strM64852g;
    }

    public String toString() {
        return String.format("[%s; id-to-type=%s]", getClass().getName(), this.f71087e);
    }
}
