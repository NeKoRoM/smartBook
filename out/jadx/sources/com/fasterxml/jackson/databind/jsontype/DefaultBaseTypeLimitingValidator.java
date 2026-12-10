package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.io.Closeable;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultBaseTypeLimitingValidator extends PolymorphicTypeValidator implements Serializable {

    /* JADX INFO: loaded from: classes.dex */
    private static final class UnsafeBaseTypes {

        /* JADX INFO: renamed from: b */
        public static final UnsafeBaseTypes f71041b = new UnsafeBaseTypes();

        /* JADX INFO: renamed from: a */
        private final Set f71042a;

        private UnsafeBaseTypes() {
            HashSet hashSet = new HashSet();
            this.f71042a = hashSet;
            hashSet.add(Object.class.getName());
            hashSet.add(Closeable.class.getName());
            hashSet.add(Serializable.class.getName());
            hashSet.add(AutoCloseable.class.getName());
            hashSet.add(Cloneable.class.getName());
            hashSet.add("java.util.logging.Handler");
            hashSet.add("javax.naming.Referenceable");
            hashSet.add("javax.sql.DataSource");
        }

        /* JADX INFO: renamed from: a */
        public boolean m64769a(Class cls) {
            return this.f71042a.contains(cls.getName());
        }
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    /* JADX INFO: renamed from: a */
    public PolymorphicTypeValidator.Validity mo64762a(MapperConfig mapperConfig, JavaType javaType) {
        return m64768e(mapperConfig, javaType) ? PolymorphicTypeValidator.Validity.DENIED : PolymorphicTypeValidator.Validity.INDETERMINATE;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    /* JADX INFO: renamed from: b */
    public PolymorphicTypeValidator.Validity mo64763b(MapperConfig mapperConfig, JavaType javaType, String str) {
        return PolymorphicTypeValidator.Validity.INDETERMINATE;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    /* JADX INFO: renamed from: c */
    public PolymorphicTypeValidator.Validity mo64764c(MapperConfig mapperConfig, JavaType javaType, JavaType javaType2) {
        return m64767d(mapperConfig, javaType, javaType2) ? PolymorphicTypeValidator.Validity.ALLOWED : PolymorphicTypeValidator.Validity.DENIED;
    }

    /* JADX INFO: renamed from: d */
    protected boolean m64767d(MapperConfig mapperConfig, JavaType javaType, JavaType javaType2) {
        return true;
    }

    /* JADX INFO: renamed from: e */
    protected boolean m64768e(MapperConfig mapperConfig, JavaType javaType) {
        return UnsafeBaseTypes.f71041b.m64769a(javaType.m63133s());
    }
}
