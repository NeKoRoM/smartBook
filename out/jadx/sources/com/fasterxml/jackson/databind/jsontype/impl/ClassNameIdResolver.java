package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.util.EnumMap;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes.dex */
public class ClassNameIdResolver extends TypeIdResolverBase {

    /* JADX INFO: renamed from: c */
    protected final PolymorphicTypeValidator f71059c;

    public ClassNameIdResolver(JavaType javaType, TypeFactory typeFactory, PolymorphicTypeValidator polymorphicTypeValidator) {
        super(javaType, typeFactory);
        this.f71059c = polymorphicTypeValidator;
    }

    /* JADX INFO: renamed from: i */
    public static ClassNameIdResolver m64825i(JavaType javaType, MapperConfig mapperConfig, PolymorphicTypeValidator polymorphicTypeValidator) {
        return new ClassNameIdResolver(javaType, mapperConfig.m63496B(), polymorphicTypeValidator);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: a */
    public String mo64792a(Object obj) {
        return m64826g(obj, obj.getClass(), this.f71083a);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase, com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: b */
    public String mo64793b() {
        return "class name used as type id";
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase, com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: c */
    public JavaType mo64794c(DatabindContext databindContext, String str) {
        return mo64827h(str, databindContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: e */
    public String mo64796e(Object obj, Class cls) {
        return m64826g(obj, cls, this.f71083a);
    }

    /* JADX INFO: renamed from: g */
    protected String m64826g(Object obj, Class cls, TypeFactory typeFactory) {
        if (ClassUtil.m65493L(cls) && !cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        String name = cls.getName();
        if (!name.startsWith("java.util.")) {
            return (name.indexOf(36) < 0 || ClassUtil.m65486E(cls) == null || ClassUtil.m65486E(this.f71084b.m63133s()) != null) ? name : this.f71084b.m63133s().getName();
        }
        if (obj instanceof EnumSet) {
            return typeFactory.m65418B(EnumSet.class, ClassUtil.m65543u((EnumSet) obj)).mo62773d();
        }
        return obj instanceof EnumMap ? typeFactory.m65422F(EnumMap.class, ClassUtil.m65542t((EnumMap) obj), Object.class).mo62773d() : name;
    }

    /* JADX INFO: renamed from: h */
    protected JavaType mo64827h(String str, DatabindContext databindContext) throws JsonMappingException {
        JavaType javaTypeM62989t = databindContext.m62989t(this.f71084b, str, this.f71059c);
        return (javaTypeM62989t == null && (databindContext instanceof DeserializationContext)) ? ((DeserializationContext) databindContext).m63072m0(this.f71084b, str, this, "no such class found") : javaTypeM62989t;
    }
}
