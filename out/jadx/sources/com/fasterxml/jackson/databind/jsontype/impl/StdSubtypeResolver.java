package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.jsontype.SubtypeResolver;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class StdSubtypeResolver extends SubtypeResolver implements Serializable {

    /* JADX INFO: renamed from: b */
    protected LinkedHashSet f71063b;

    @Override // com.fasterxml.jackson.databind.jsontype.SubtypeResolver
    /* JADX INFO: renamed from: c */
    public Collection mo64775c(MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
        AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63508g();
        HashMap map = new HashMap();
        if (this.f71063b != null) {
            Class clsMo64414d = annotatedClass.mo64414d();
            for (NamedType namedType : this.f71063b) {
                if (clsMo64414d.isAssignableFrom(namedType.m64770a())) {
                    m64829i(AnnotatedClassResolver.m64443m(mapperConfig, namedType.m64770a()), namedType, mapperConfig, annotationIntrospectorM63508g, map);
                }
            }
        }
        m64829i(annotatedClass, new NamedType(annotatedClass.mo64414d(), null), mapperConfig, annotationIntrospectorM63508g, map);
        return new ArrayList(map.values());
    }

    @Override // com.fasterxml.jackson.databind.jsontype.SubtypeResolver
    /* JADX INFO: renamed from: d */
    public Collection mo64776d(MapperConfig mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        Class clsMo64414d;
        List<NamedType> listMo62890c0;
        AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63508g();
        if (javaType != null) {
            clsMo64414d = javaType.m63133s();
        } else {
            if (annotatedMember == null) {
                throw new IllegalArgumentException("Both property and base type are nulls");
            }
            clsMo64414d = annotatedMember.mo64414d();
        }
        HashMap map = new HashMap();
        LinkedHashSet<NamedType> linkedHashSet = this.f71063b;
        if (linkedHashSet != null) {
            for (NamedType namedType : linkedHashSet) {
                if (clsMo64414d.isAssignableFrom(namedType.m64770a())) {
                    m64829i(AnnotatedClassResolver.m64443m(mapperConfig, namedType.m64770a()), namedType, mapperConfig, annotationIntrospectorM63508g, map);
                }
            }
        }
        if (annotatedMember != null && (listMo62890c0 = annotationIntrospectorM63508g.mo62890c0(annotatedMember)) != null) {
            for (NamedType namedType2 : listMo62890c0) {
                m64829i(AnnotatedClassResolver.m64443m(mapperConfig, namedType2.m64770a()), namedType2, mapperConfig, annotationIntrospectorM63508g, map);
            }
        }
        m64829i(AnnotatedClassResolver.m64443m(mapperConfig, clsMo64414d), new NamedType(clsMo64414d, null), mapperConfig, annotationIntrospectorM63508g, map);
        return new ArrayList(map.values());
    }

    @Override // com.fasterxml.jackson.databind.jsontype.SubtypeResolver
    /* JADX INFO: renamed from: e */
    public Collection mo64777e(MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
        Class clsMo64414d = annotatedClass.mo64414d();
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m64830j(annotatedClass, new NamedType(clsMo64414d, null), mapperConfig, hashSet, linkedHashMap);
        LinkedHashSet<NamedType> linkedHashSet = this.f71063b;
        if (linkedHashSet != null) {
            for (NamedType namedType : linkedHashSet) {
                if (clsMo64414d.isAssignableFrom(namedType.m64770a())) {
                    m64830j(AnnotatedClassResolver.m64443m(mapperConfig, namedType.m64770a()), namedType, mapperConfig, hashSet, linkedHashMap);
                }
            }
        }
        return m64831k(clsMo64414d, hashSet, linkedHashMap);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.SubtypeResolver
    /* JADX INFO: renamed from: f */
    public Collection mo64778f(MapperConfig mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        List<NamedType> listMo62890c0;
        AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63508g();
        Class clsM63133s = javaType.m63133s();
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m64830j(AnnotatedClassResolver.m64443m(mapperConfig, clsM63133s), new NamedType(clsM63133s, null), mapperConfig, hashSet, linkedHashMap);
        if (annotatedMember != null && (listMo62890c0 = annotationIntrospectorM63508g.mo62890c0(annotatedMember)) != null) {
            for (NamedType namedType : listMo62890c0) {
                m64830j(AnnotatedClassResolver.m64443m(mapperConfig, namedType.m64770a()), namedType, mapperConfig, hashSet, linkedHashMap);
            }
        }
        LinkedHashSet<NamedType> linkedHashSet = this.f71063b;
        if (linkedHashSet != null) {
            for (NamedType namedType2 : linkedHashSet) {
                if (clsM63133s.isAssignableFrom(namedType2.m64770a())) {
                    m64830j(AnnotatedClassResolver.m64443m(mapperConfig, namedType2.m64770a()), namedType2, mapperConfig, hashSet, linkedHashMap);
                }
            }
        }
        return m64831k(clsM63133s, hashSet, linkedHashMap);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.SubtypeResolver
    /* JADX INFO: renamed from: g */
    public void mo64779g(NamedType... namedTypeArr) {
        if (this.f71063b == null) {
            this.f71063b = new LinkedHashSet();
        }
        for (NamedType namedType : namedTypeArr) {
            this.f71063b.add(namedType);
        }
    }

    /* JADX INFO: renamed from: i */
    protected void m64829i(AnnotatedClass annotatedClass, NamedType namedType, MapperConfig mapperConfig, AnnotationIntrospector annotationIntrospector, HashMap map) {
        String strMo62892d0;
        if (!namedType.m64771b() && (strMo62892d0 = annotationIntrospector.mo62892d0(annotatedClass)) != null) {
            namedType = new NamedType(namedType.m64770a(), strMo62892d0);
        }
        NamedType namedType2 = new NamedType(namedType.m64770a());
        if (map.containsKey(namedType2)) {
            if (!namedType.m64771b() || ((NamedType) map.get(namedType2)).m64771b()) {
                return;
            }
            map.put(namedType2, namedType);
            return;
        }
        map.put(namedType2, namedType);
        List<NamedType> listMo62890c0 = annotationIntrospector.mo62890c0(annotatedClass);
        if (listMo62890c0 == null || listMo62890c0.isEmpty()) {
            return;
        }
        for (NamedType namedType3 : listMo62890c0) {
            m64829i(AnnotatedClassResolver.m64443m(mapperConfig, namedType3.m64770a()), namedType3, mapperConfig, annotationIntrospector, map);
        }
    }

    /* JADX INFO: renamed from: j */
    protected void m64830j(AnnotatedClass annotatedClass, NamedType namedType, MapperConfig mapperConfig, Set set, Map map) {
        List<NamedType> listMo62890c0;
        String strMo62892d0;
        AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63508g();
        if (!namedType.m64771b() && (strMo62892d0 = annotationIntrospectorM63508g.mo62892d0(annotatedClass)) != null) {
            namedType = new NamedType(namedType.m64770a(), strMo62892d0);
        }
        if (namedType.m64771b()) {
            map.put(namedType.getName(), namedType);
        }
        if (!set.add(namedType.m64770a()) || (listMo62890c0 = annotationIntrospectorM63508g.mo62890c0(annotatedClass)) == null || listMo62890c0.isEmpty()) {
            return;
        }
        for (NamedType namedType2 : listMo62890c0) {
            m64830j(AnnotatedClassResolver.m64443m(mapperConfig, namedType2.m64770a()), namedType2, mapperConfig, set, map);
        }
    }

    /* JADX INFO: renamed from: k */
    protected Collection m64831k(Class cls, Set set, Map map) {
        ArrayList arrayList = new ArrayList(map.values());
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            set.remove(((NamedType) it.next()).m64770a());
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            Class cls2 = (Class) it2.next();
            if (cls2 != cls || !Modifier.isAbstract(cls2.getModifiers())) {
                arrayList.add(new NamedType(cls2));
            }
        }
        return arrayList;
    }
}
