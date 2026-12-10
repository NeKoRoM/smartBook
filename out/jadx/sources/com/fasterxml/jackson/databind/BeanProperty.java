package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.Named;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public interface BeanProperty extends Named {

    /* JADX INFO: renamed from: o8 */
    public static final JsonFormat.Value f69983o8 = new JsonFormat.Value();

    /* JADX INFO: renamed from: p8 */
    public static final JsonInclude.Value f69984p8 = JsonInclude.Value.m61796c();

    /* JADX INFO: loaded from: classes7.dex */
    public static class Bogus implements BeanProperty {
        @Override // com.fasterxml.jackson.databind.BeanProperty
        /* JADX INFO: renamed from: a */
        public AnnotatedMember mo62967a() {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        /* JADX INFO: renamed from: b */
        public PropertyName mo62968b() {
            return PropertyName.f70172g;
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        /* JADX INFO: renamed from: c */
        public JsonFormat.Value mo62969c(MapperConfig mapperConfig, Class cls) {
            return JsonFormat.Value.m61765b();
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        /* JADX INFO: renamed from: d */
        public JsonInclude.Value mo62970d(MapperConfig mapperConfig, Class cls) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        public PropertyMetadata getMetadata() {
            return PropertyMetadata.f70161l;
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty, com.fasterxml.jackson.databind.util.Named
        public String getName() {
            return "";
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        public JavaType getType() {
            return TypeFactory.m65410R();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class Std implements BeanProperty, Serializable {

        /* JADX INFO: renamed from: b */
        protected final PropertyName f69985b;

        /* JADX INFO: renamed from: c */
        protected final JavaType f69986c;

        /* JADX INFO: renamed from: d */
        protected final PropertyName f69987d;

        /* JADX INFO: renamed from: f */
        protected final PropertyMetadata f69988f;

        /* JADX INFO: renamed from: g */
        protected final AnnotatedMember f69989g;

        public Std(PropertyName propertyName, JavaType javaType, PropertyName propertyName2, AnnotatedMember annotatedMember, PropertyMetadata propertyMetadata) {
            this.f69985b = propertyName;
            this.f69986c = javaType;
            this.f69987d = propertyName2;
            this.f69988f = propertyMetadata;
            this.f69989g = annotatedMember;
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        /* JADX INFO: renamed from: a */
        public AnnotatedMember mo62967a() {
            return this.f69989g;
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        /* JADX INFO: renamed from: b */
        public PropertyName mo62968b() {
            return this.f69985b;
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        /* JADX INFO: renamed from: c */
        public JsonFormat.Value mo62969c(MapperConfig mapperConfig, Class cls) {
            AnnotatedMember annotatedMember;
            JsonFormat.Value valueMo62918s;
            JsonFormat.Value valueMo63516q = mapperConfig.mo63516q(cls);
            AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63508g();
            return (annotationIntrospectorM63508g == null || (annotatedMember = this.f69989g) == null || (valueMo62918s = annotationIntrospectorM63508g.mo62918s(annotatedMember)) == null) ? valueMo63516q : valueMo63516q.m61781t(valueMo62918s);
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        /* JADX INFO: renamed from: d */
        public JsonInclude.Value mo62970d(MapperConfig mapperConfig, Class cls) {
            AnnotatedMember annotatedMember;
            JsonInclude.Value valueMo62873O;
            JsonInclude.Value valueMo63513n = mapperConfig.mo63513n(cls, this.f69986c.m63133s());
            AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63508g();
            return (annotationIntrospectorM63508g == null || (annotatedMember = this.f69989g) == null || (valueMo62873O = annotationIntrospectorM63508g.mo62873O(annotatedMember)) == null) ? valueMo63513n : valueMo63513n.m61806o(valueMo62873O);
        }

        /* JADX INFO: renamed from: e */
        public PropertyName m62971e() {
            return this.f69987d;
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        public PropertyMetadata getMetadata() {
            return this.f69988f;
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty, com.fasterxml.jackson.databind.util.Named
        public String getName() {
            return this.f69985b.m63331c();
        }

        @Override // com.fasterxml.jackson.databind.BeanProperty
        public JavaType getType() {
            return this.f69986c;
        }
    }

    /* JADX INFO: renamed from: a */
    AnnotatedMember mo62967a();

    /* JADX INFO: renamed from: b */
    PropertyName mo62968b();

    /* JADX INFO: renamed from: c */
    JsonFormat.Value mo62969c(MapperConfig mapperConfig, Class cls);

    /* JADX INFO: renamed from: d */
    JsonInclude.Value mo62970d(MapperConfig mapperConfig, Class cls);

    PropertyMetadata getMetadata();

    @Override // com.fasterxml.jackson.databind.util.Named
    String getName();

    JavaType getType();
}
