package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.cfg.ConfigFeature;
import com.fasterxml.jackson.databind.cfg.MapperConfigBase;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.SimpleMixInResolver;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.jsontype.SubtypeResolver;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.RootNameLookup;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MapperConfigBase<CFG extends ConfigFeature, T extends MapperConfigBase<CFG, T>> extends MapperConfig<T> implements Serializable {

    /* JADX INFO: renamed from: n */
    protected static final ConfigOverride f70345n = ConfigOverride.m63438a();

    /* JADX INFO: renamed from: o */
    private static final long f70346o = MapperFeature.m63184c();

    /* JADX INFO: renamed from: p */
    private static final long f70347p = (((MapperFeature.AUTO_DETECT_FIELDS.m63186e() | MapperFeature.AUTO_DETECT_GETTERS.m63186e()) | MapperFeature.AUTO_DETECT_IS_GETTERS.m63186e()) | MapperFeature.AUTO_DETECT_SETTERS.m63186e()) | MapperFeature.AUTO_DETECT_CREATORS.m63186e();

    /* JADX INFO: renamed from: g */
    protected final SimpleMixInResolver f70348g;

    /* JADX INFO: renamed from: h */
    protected final SubtypeResolver f70349h;

    /* JADX INFO: renamed from: i */
    protected final PropertyName f70350i;

    /* JADX INFO: renamed from: j */
    protected final Class f70351j;

    /* JADX INFO: renamed from: k */
    protected final ContextAttributes f70352k;

    /* JADX INFO: renamed from: l */
    protected final RootNameLookup f70353l;

    /* JADX INFO: renamed from: m */
    protected final ConfigOverrides f70354m;

    protected MapperConfigBase(BaseSettings baseSettings, SubtypeResolver subtypeResolver, SimpleMixInResolver simpleMixInResolver, RootNameLookup rootNameLookup, ConfigOverrides configOverrides) {
        super(baseSettings, f70346o);
        this.f70348g = simpleMixInResolver;
        this.f70349h = subtypeResolver;
        this.f70353l = rootNameLookup;
        this.f70350i = null;
        this.f70351j = null;
        this.f70352k = ContextAttributes.m63460b();
        this.f70354m = configOverrides;
    }

    protected MapperConfigBase(MapperConfigBase mapperConfigBase, long j3) {
        super(mapperConfigBase, j3);
        this.f70348g = mapperConfigBase.f70348g;
        this.f70349h = mapperConfigBase.f70349h;
        this.f70353l = mapperConfigBase.f70353l;
        this.f70350i = mapperConfigBase.f70350i;
        this.f70351j = mapperConfigBase.f70351j;
        this.f70352k = mapperConfigBase.f70352k;
        this.f70354m = mapperConfigBase.f70354m;
    }

    protected MapperConfigBase(MapperConfigBase mapperConfigBase, BaseSettings baseSettings) {
        super(mapperConfigBase, baseSettings);
        this.f70348g = mapperConfigBase.f70348g;
        this.f70349h = mapperConfigBase.f70349h;
        this.f70353l = mapperConfigBase.f70353l;
        this.f70350i = mapperConfigBase.f70350i;
        this.f70351j = mapperConfigBase.f70351j;
        this.f70352k = mapperConfigBase.f70352k;
        this.f70354m = mapperConfigBase.f70354m;
    }

    /* JADX INFO: renamed from: J */
    protected abstract MapperConfigBase mo62991J(BaseSettings baseSettings);

    /* JADX INFO: renamed from: K */
    protected abstract MapperConfigBase mo62992K(long j3);

    /* JADX INFO: renamed from: L */
    public PropertyName m63526L(JavaType javaType) {
        PropertyName propertyName = this.f70350i;
        return propertyName != null ? propertyName : this.f70353l.m65627a(javaType, this);
    }

    /* JADX INFO: renamed from: M */
    public PropertyName m63527M(Class cls) {
        PropertyName propertyName = this.f70350i;
        return propertyName != null ? propertyName : this.f70353l.m65628b(cls, this);
    }

    /* JADX INFO: renamed from: N */
    public final Class m63528N() {
        return this.f70351j;
    }

    /* JADX INFO: renamed from: O */
    public final ContextAttributes m63529O() {
        return this.f70352k;
    }

    /* JADX INFO: renamed from: P */
    public Boolean m63530P(Class cls) {
        Boolean boolM63444g;
        ConfigOverride configOverrideM63448b = this.f70354m.m63448b(cls);
        return (configOverrideM63448b == null || (boolM63444g = configOverrideM63448b.m63444g()) == null) ? this.f70354m.m63450d() : boolM63444g;
    }

    /* JADX INFO: renamed from: Q */
    public final JsonIgnoreProperties.Value m63531Q(Class cls) {
        JsonIgnoreProperties.Value valueM63440c;
        ConfigOverride configOverrideM63448b = this.f70354m.m63448b(cls);
        if (configOverrideM63448b == null || (valueM63440c = configOverrideM63448b.m63440c()) == null) {
            return null;
        }
        return valueM63440c;
    }

    /* JADX INFO: renamed from: R */
    public final JsonIgnoreProperties.Value m63532R(Class cls, AnnotatedClass annotatedClass) {
        AnnotationIntrospector annotationIntrospectorM63508g = m63508g();
        return JsonIgnoreProperties.Value.m61789m(annotationIntrospectorM63508g == null ? null : annotationIntrospectorM63508g.mo62871M(this, annotatedClass), m63531Q(cls));
    }

    /* JADX INFO: renamed from: S */
    public final JsonInclude.Value m63533S() {
        return this.f70354m.m63449c();
    }

    /* JADX INFO: renamed from: T */
    public final JsonIncludeProperties.Value m63534T(Class cls, AnnotatedClass annotatedClass) {
        AnnotationIntrospector annotationIntrospectorM63508g = m63508g();
        if (annotationIntrospectorM63508g == null) {
            return null;
        }
        return annotationIntrospectorM63508g.mo62874P(this, annotatedClass);
    }

    /* JADX INFO: renamed from: U */
    public final VisibilityChecker m63535U() {
        VisibilityChecker visibilityCheckerM63452f = this.f70354m.m63452f();
        long j3 = this.f70343b;
        long j4 = f70347p;
        if ((j3 & j4) == j4) {
            return visibilityCheckerM63452f;
        }
        if (!m63500F(MapperFeature.AUTO_DETECT_FIELDS)) {
            visibilityCheckerM63452f = visibilityCheckerM63452f.mo64732k(JsonAutoDetect.Visibility.NONE);
        }
        if (!m63500F(MapperFeature.AUTO_DETECT_GETTERS)) {
            visibilityCheckerM63452f = visibilityCheckerM63452f.mo64730i(JsonAutoDetect.Visibility.NONE);
        }
        if (!m63500F(MapperFeature.AUTO_DETECT_IS_GETTERS)) {
            visibilityCheckerM63452f = visibilityCheckerM63452f.mo64729g(JsonAutoDetect.Visibility.NONE);
        }
        if (!m63500F(MapperFeature.AUTO_DETECT_SETTERS)) {
            visibilityCheckerM63452f = visibilityCheckerM63452f.mo64735o(JsonAutoDetect.Visibility.NONE);
        }
        return !m63500F(MapperFeature.AUTO_DETECT_CREATORS) ? visibilityCheckerM63452f.mo64726d(JsonAutoDetect.Visibility.NONE) : visibilityCheckerM63452f;
    }

    /* JADX INFO: renamed from: V */
    public final PropertyName m63536V() {
        return this.f70350i;
    }

    /* JADX INFO: renamed from: W */
    public final SubtypeResolver m63537W() {
        return this.f70349h;
    }

    /* JADX INFO: renamed from: X */
    public final MapperConfigBase m63538X(AnnotationIntrospector annotationIntrospector) {
        return mo62991J(this.f70344c.m63428o(annotationIntrospector));
    }

    /* JADX INFO: renamed from: Y */
    public final MapperConfigBase m63539Y(PropertyNamingStrategy propertyNamingStrategy) {
        return mo62991J(this.f70344c.m63432s(propertyNamingStrategy));
    }

    /* JADX INFO: renamed from: Z */
    public final MapperConfigBase m63540Z(MapperFeature... mapperFeatureArr) {
        long jM63186e = this.f70343b;
        for (MapperFeature mapperFeature : mapperFeatureArr) {
            jM63186e |= mapperFeature.m63186e();
        }
        return jM63186e == this.f70343b ? this : mo62992K(jM63186e);
    }

    @Override // com.fasterxml.jackson.databind.introspect.ClassIntrospector.MixInResolver
    /* JADX INFO: renamed from: a */
    public final Class mo63541a(Class cls) {
        return this.f70348g.mo63541a(cls);
    }

    /* JADX INFO: renamed from: a0 */
    public final MapperConfigBase m63542a0(AnnotationIntrospector annotationIntrospector) {
        return mo62991J(this.f70344c.m63429p(annotationIntrospector));
    }

    /* JADX INFO: renamed from: b0 */
    public final MapperConfigBase m63543b0(AnnotationIntrospector annotationIntrospector) {
        return mo62991J(this.f70344c.m63431r(annotationIntrospector));
    }

    /* JADX INFO: renamed from: c0 */
    public final MapperConfigBase m63544c0(MapperFeature... mapperFeatureArr) {
        long j3 = this.f70343b;
        for (MapperFeature mapperFeature : mapperFeatureArr) {
            j3 &= ~mapperFeature.m63186e();
        }
        return j3 == this.f70343b ? this : mo62992K(j3);
    }

    @Override // com.fasterxml.jackson.databind.cfg.MapperConfig
    /* JADX INFO: renamed from: k */
    public final ConfigOverride mo63511k(Class cls) {
        ConfigOverride configOverrideM63448b = this.f70354m.m63448b(cls);
        return configOverrideM63448b == null ? f70345n : configOverrideM63448b;
    }

    @Override // com.fasterxml.jackson.databind.cfg.MapperConfig
    /* JADX INFO: renamed from: n */
    public final JsonInclude.Value mo63513n(Class cls, Class cls2) {
        JsonInclude.Value valueM63442e = mo63511k(cls2).m63442e();
        JsonInclude.Value valueMo63517r = mo63517r(cls);
        return valueMo63517r == null ? valueM63442e : valueMo63517r.m61806o(valueM63442e);
    }

    @Override // com.fasterxml.jackson.databind.cfg.MapperConfig
    /* JADX INFO: renamed from: p */
    public Boolean mo63515p() {
        return this.f70354m.m63450d();
    }

    @Override // com.fasterxml.jackson.databind.cfg.MapperConfig
    /* JADX INFO: renamed from: q */
    public final JsonFormat.Value mo63516q(Class cls) {
        return this.f70354m.m63447a(cls);
    }

    @Override // com.fasterxml.jackson.databind.cfg.MapperConfig
    /* JADX INFO: renamed from: r */
    public final JsonInclude.Value mo63517r(Class cls) {
        JsonInclude.Value valueM63441d = mo63511k(cls).m63441d();
        JsonInclude.Value valueM63533S = m63533S();
        return valueM63533S == null ? valueM63441d : valueM63533S.m61806o(valueM63441d);
    }

    @Override // com.fasterxml.jackson.databind.cfg.MapperConfig
    /* JADX INFO: renamed from: t */
    public final JsonSetter.Value mo63519t() {
        return this.f70354m.m63451e();
    }

    @Override // com.fasterxml.jackson.databind.cfg.MapperConfig
    /* JADX INFO: renamed from: v */
    public final VisibilityChecker mo63521v(Class cls, AnnotatedClass annotatedClass) {
        VisibilityChecker visibilityCheckerM64737r = ClassUtil.m65494M(cls) ? VisibilityChecker.Std.m64737r() : m63535U();
        AnnotationIntrospector annotationIntrospectorM63508g = m63508g();
        if (annotationIntrospectorM63508g != null) {
            visibilityCheckerM64737r = annotationIntrospectorM63508g.mo62893e(annotatedClass, visibilityCheckerM64737r);
        }
        ConfigOverride configOverrideM63448b = this.f70354m.m63448b(cls);
        return configOverrideM63448b != null ? visibilityCheckerM64737r.mo64723a(configOverrideM63448b.m63446j()) : visibilityCheckerM64737r;
    }
}
