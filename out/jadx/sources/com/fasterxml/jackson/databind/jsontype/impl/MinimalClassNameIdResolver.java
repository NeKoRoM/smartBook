package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import com.fasterxml.jackson.databind.type.TypeFactory;

/* JADX INFO: loaded from: classes5.dex */
public class MinimalClassNameIdResolver extends ClassNameIdResolver {

    /* JADX INFO: renamed from: d */
    protected final String f71061d;

    /* JADX INFO: renamed from: e */
    protected final String f71062e;

    protected MinimalClassNameIdResolver(JavaType javaType, TypeFactory typeFactory, PolymorphicTypeValidator polymorphicTypeValidator) {
        super(javaType, typeFactory, polymorphicTypeValidator);
        String name = javaType.m63133s().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            this.f71061d = "";
            this.f71062e = ".";
        } else {
            this.f71062e = name.substring(0, iLastIndexOf + 1);
            this.f71061d = name.substring(0, iLastIndexOf);
        }
    }

    /* JADX INFO: renamed from: j */
    public static MinimalClassNameIdResolver m64828j(JavaType javaType, MapperConfig mapperConfig, PolymorphicTypeValidator polymorphicTypeValidator) {
        return new MinimalClassNameIdResolver(javaType, mapperConfig.m63496B(), polymorphicTypeValidator);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver, com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: a */
    public String mo64792a(Object obj) {
        String name = obj.getClass().getName();
        return name.startsWith(this.f71062e) ? name.substring(this.f71062e.length() - 1) : name;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver
    /* JADX INFO: renamed from: h */
    protected JavaType mo64827h(String str, DatabindContext databindContext) {
        if (str.startsWith(".")) {
            StringBuilder sb = new StringBuilder(str.length() + this.f71061d.length());
            if (this.f71061d.isEmpty()) {
                sb.append(str.substring(1));
            } else {
                sb.append(this.f71061d);
                sb.append(str);
            }
            str = sb.toString();
        }
        return super.mo64827h(str, databindContext);
    }
}
