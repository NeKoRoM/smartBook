package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.p195io.SerializedString;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.ClassIntrospector;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.jsontype.DefaultBaseTypeLimitingValidator;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MapperConfig<T extends MapperConfig<T>> implements ClassIntrospector.MixInResolver, Serializable {

    /* JADX INFO: renamed from: d */
    protected static final JsonInclude.Value f70341d = JsonInclude.Value.m61796c();

    /* JADX INFO: renamed from: f */
    protected static final JsonFormat.Value f70342f = JsonFormat.Value.m61765b();

    /* JADX INFO: renamed from: b */
    protected final long f70343b;

    /* JADX INFO: renamed from: c */
    protected final BaseSettings f70344c;

    protected MapperConfig(BaseSettings baseSettings, long j3) {
        this.f70344c = baseSettings;
        this.f70343b = j3;
    }

    protected MapperConfig(MapperConfig mapperConfig, long j3) {
        this.f70344c = mapperConfig.f70344c;
        this.f70343b = j3;
    }

    protected MapperConfig(MapperConfig mapperConfig, BaseSettings baseSettings) {
        this.f70344c = baseSettings;
        this.f70343b = mapperConfig.f70343b;
    }

    /* JADX INFO: renamed from: c */
    public static int m63494c(Class cls) {
        int iMo63092a = 0;
        for (Object obj : (Enum[]) cls.getEnumConstants()) {
            ConfigFeature configFeature = (ConfigFeature) obj;
            if (configFeature.mo63093b()) {
                iMo63092a |= configFeature.mo63092a();
            }
        }
        return iMo63092a;
    }

    /* JADX INFO: renamed from: A */
    public final TimeZone m63495A() {
        return this.f70344c.m63425k();
    }

    /* JADX INFO: renamed from: B */
    public final TypeFactory m63496B() {
        return this.f70344c.m63426m();
    }

    /* JADX INFO: renamed from: C */
    public BeanDescription m63497C(JavaType javaType) {
        return m63510j().mo64532a(this, javaType, this);
    }

    /* JADX INFO: renamed from: D */
    public BeanDescription m63498D(Class cls) {
        return m63497C(m63506e(cls));
    }

    /* JADX INFO: renamed from: E */
    public final boolean m63499E() {
        return m63500F(MapperFeature.USE_ANNOTATIONS);
    }

    /* JADX INFO: renamed from: F */
    public final boolean m63500F(MapperFeature mapperFeature) {
        return mapperFeature.m63185d(this.f70343b);
    }

    /* JADX INFO: renamed from: G */
    public final boolean m63501G() {
        return m63500F(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY);
    }

    /* JADX INFO: renamed from: H */
    public TypeIdResolver m63502H(Annotated annotated, Class cls) {
        TypeIdResolver typeIdResolverM63487i;
        HandlerInstantiator handlerInstantiatorM63522w = m63522w();
        return (handlerInstantiatorM63522w == null || (typeIdResolverM63487i = handlerInstantiatorM63522w.m63487i(this, annotated, cls)) == null) ? (TypeIdResolver) ClassUtil.m65530l(cls, m63504b()) : typeIdResolverM63487i;
    }

    /* JADX INFO: renamed from: I */
    public TypeResolverBuilder m63503I(Annotated annotated, Class cls) {
        TypeResolverBuilder typeResolverBuilderM63488j;
        HandlerInstantiator handlerInstantiatorM63522w = m63522w();
        return (handlerInstantiatorM63522w == null || (typeResolverBuilderM63488j = handlerInstantiatorM63522w.m63488j(this, annotated, cls)) == null) ? (TypeResolverBuilder) ClassUtil.m65530l(cls, m63504b()) : typeResolverBuilderM63488j;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m63504b() {
        return m63500F(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS);
    }

    /* JADX INFO: renamed from: d */
    public SerializableString m63505d(String str) {
        return new SerializedString(str);
    }

    /* JADX INFO: renamed from: e */
    public final JavaType m63506e(Class cls) {
        return m63496B().m65427K(cls);
    }

    /* JADX INFO: renamed from: f */
    public final AccessorNamingStrategy.Provider m63507f() {
        return this.f70344c.m63416a();
    }

    /* JADX INFO: renamed from: g */
    public AnnotationIntrospector m63508g() {
        return m63500F(MapperFeature.USE_ANNOTATIONS) ? this.f70344c.m63417b() : NopAnnotationIntrospector.f70921b;
    }

    /* JADX INFO: renamed from: i */
    public Base64Variant m63509i() {
        return this.f70344c.m63418c();
    }

    /* JADX INFO: renamed from: j */
    public ClassIntrospector m63510j() {
        return this.f70344c.m63419d();
    }

    /* JADX INFO: renamed from: k */
    public abstract ConfigOverride mo63511k(Class cls);

    /* JADX INFO: renamed from: m */
    public final DateFormat m63512m() {
        return this.f70344c.m63420e();
    }

    /* JADX INFO: renamed from: n */
    public abstract JsonInclude.Value mo63513n(Class cls, Class cls2);

    /* JADX INFO: renamed from: o */
    public JsonInclude.Value m63514o(Class cls, Class cls2, JsonInclude.Value value) {
        return JsonInclude.Value.m61799k(value, mo63511k(cls).m63441d(), mo63511k(cls2).m63442e());
    }

    /* JADX INFO: renamed from: p */
    public abstract Boolean mo63515p();

    /* JADX INFO: renamed from: q */
    public abstract JsonFormat.Value mo63516q(Class cls);

    /* JADX INFO: renamed from: r */
    public abstract JsonInclude.Value mo63517r(Class cls);

    /* JADX INFO: renamed from: s */
    public JsonInclude.Value m63518s(Class cls, JsonInclude.Value value) {
        JsonInclude.Value valueM63441d = mo63511k(cls).m63441d();
        return valueM63441d != null ? valueM63441d : value;
    }

    /* JADX INFO: renamed from: t */
    public abstract JsonSetter.Value mo63519t();

    /* JADX INFO: renamed from: u */
    public final TypeResolverBuilder m63520u(JavaType javaType) {
        return this.f70344c.m63427n();
    }

    /* JADX INFO: renamed from: v */
    public abstract VisibilityChecker mo63521v(Class cls, AnnotatedClass annotatedClass);

    /* JADX INFO: renamed from: w */
    public final HandlerInstantiator m63522w() {
        return this.f70344c.m63421f();
    }

    /* JADX INFO: renamed from: x */
    public final Locale m63523x() {
        return this.f70344c.m63422g();
    }

    /* JADX INFO: renamed from: y */
    public PolymorphicTypeValidator m63524y() {
        PolymorphicTypeValidator polymorphicTypeValidatorM63423i = this.f70344c.m63423i();
        return (polymorphicTypeValidatorM63423i == LaissezFaireSubTypeValidator.f71060b && m63500F(MapperFeature.BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES)) ? new DefaultBaseTypeLimitingValidator() : polymorphicTypeValidatorM63423i;
    }

    /* JADX INFO: renamed from: z */
    public final PropertyNamingStrategy m63525z() {
        return this.f70344c.m63424j();
    }
}
