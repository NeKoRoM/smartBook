package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.FormatSchema;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.cfg.BaseSettings;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionConfigs;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.cfg.ConfigOverrides;
import com.fasterxml.jackson.databind.cfg.ConstructorDetector;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.cfg.MapperConfigBase;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.SimpleMixInResolver;
import com.fasterxml.jackson.databind.jsontype.SubtypeResolver;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.LinkedNode;
import com.fasterxml.jackson.databind.util.RootNameLookup;
import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class DeserializationConfig extends MapperConfigBase<DeserializationFeature, DeserializationConfig> implements Serializable {

    /* JADX INFO: renamed from: z */
    private static final int f69990z = MapperConfig.m63494c(DeserializationFeature.class);

    /* JADX INFO: renamed from: q */
    protected final LinkedNode f69991q;

    /* JADX INFO: renamed from: r */
    protected final JsonNodeFactory f69992r;

    /* JADX INFO: renamed from: s */
    protected final CoercionConfigs f69993s;

    /* JADX INFO: renamed from: t */
    protected final ConstructorDetector f69994t;

    /* JADX INFO: renamed from: u */
    protected final int f69995u;

    /* JADX INFO: renamed from: v */
    protected final int f69996v;

    /* JADX INFO: renamed from: w */
    protected final int f69997w;

    /* JADX INFO: renamed from: x */
    protected final int f69998x;

    /* JADX INFO: renamed from: y */
    protected final int f69999y;

    private DeserializationConfig(DeserializationConfig deserializationConfig, long j3, int i3, int i4, int i5, int i6, int i7) {
        super(deserializationConfig, j3);
        this.f69995u = i3;
        this.f69991q = deserializationConfig.f69991q;
        this.f69992r = deserializationConfig.f69992r;
        this.f69993s = deserializationConfig.f69993s;
        this.f69994t = deserializationConfig.f69994t;
        this.f69996v = i4;
        this.f69997w = i5;
        this.f69998x = i6;
        this.f69999y = i7;
    }

    private DeserializationConfig(DeserializationConfig deserializationConfig, BaseSettings baseSettings) {
        super(deserializationConfig, baseSettings);
        this.f69995u = deserializationConfig.f69995u;
        this.f69991q = deserializationConfig.f69991q;
        this.f69992r = deserializationConfig.f69992r;
        this.f69993s = deserializationConfig.f69993s;
        this.f69994t = deserializationConfig.f69994t;
        this.f69996v = deserializationConfig.f69996v;
        this.f69997w = deserializationConfig.f69997w;
        this.f69998x = deserializationConfig.f69998x;
        this.f69999y = deserializationConfig.f69999y;
    }

    public DeserializationConfig(BaseSettings baseSettings, SubtypeResolver subtypeResolver, SimpleMixInResolver simpleMixInResolver, RootNameLookup rootNameLookup, ConfigOverrides configOverrides, CoercionConfigs coercionConfigs) {
        super(baseSettings, subtypeResolver, simpleMixInResolver, rootNameLookup, configOverrides);
        this.f69995u = f69990z;
        this.f69991q = null;
        this.f69992r = JsonNodeFactory.f71142f;
        this.f69994t = null;
        this.f69993s = coercionConfigs;
        this.f69996v = 0;
        this.f69997w = 0;
        this.f69998x = 0;
        this.f69999y = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.cfg.MapperConfigBase
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final DeserializationConfig mo62991J(BaseSettings baseSettings) {
        return this.f70344c == baseSettings ? this : new DeserializationConfig(this, baseSettings);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.cfg.MapperConfigBase
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final DeserializationConfig mo62992K(long j3) {
        return new DeserializationConfig(this, j3, this.f69995u, this.f69996v, this.f69997w, this.f69998x, this.f69999y);
    }

    /* JADX INFO: renamed from: f0 */
    public CoercionAction m62995f0(LogicalType logicalType, Class cls, CoercionInputShape coercionInputShape) {
        return this.f69993s.m63436b(this, logicalType, cls, coercionInputShape);
    }

    /* JADX INFO: renamed from: g0 */
    public CoercionAction m62996g0(LogicalType logicalType, Class cls, CoercionAction coercionAction) {
        return this.f69993s.m63437c(this, logicalType, cls, coercionAction);
    }

    /* JADX INFO: renamed from: i0 */
    public TypeDeserializer m62997i0(JavaType javaType) {
        Collection collectionMo64777e;
        AnnotatedClass annotatedClassMo62959s = m63498D(javaType.m63133s()).mo62959s();
        TypeResolverBuilder typeResolverBuilderMo62894e0 = m63508g().mo62894e0(this, annotatedClassMo62959s, javaType);
        if (typeResolverBuilderMo62894e0 == null) {
            typeResolverBuilderMo62894e0 = m63520u(javaType);
            collectionMo64777e = null;
            if (typeResolverBuilderMo62894e0 == null) {
                return null;
            }
        } else {
            collectionMo64777e = m63537W().mo64777e(this, annotatedClassMo62959s);
        }
        return typeResolverBuilderMo62894e0.mo63267b(this, javaType, collectionMo64777e);
    }

    /* JADX INFO: renamed from: j0 */
    public ConstructorDetector m62998j0() {
        ConstructorDetector constructorDetector = this.f69994t;
        return constructorDetector == null ? ConstructorDetector.f70312f : constructorDetector;
    }

    /* JADX INFO: renamed from: k0 */
    public final int m62999k0() {
        return this.f69995u;
    }

    /* JADX INFO: renamed from: l0 */
    public final JsonNodeFactory m63000l0() {
        return this.f69992r;
    }

    /* JADX INFO: renamed from: m0 */
    public LinkedNode m63001m0() {
        return this.f69991q;
    }

    /* JADX INFO: renamed from: n0 */
    public JsonParser m63002n0(JsonParser jsonParser) {
        int i3 = this.f69997w;
        if (i3 != 0) {
            jsonParser.mo62028o1(this.f69996v, i3);
        }
        int i4 = this.f69999y;
        if (i4 != 0) {
            jsonParser.mo62026m1(this.f69998x, i4);
        }
        return jsonParser;
    }

    /* JADX INFO: renamed from: o0 */
    public JsonParser m63003o0(JsonParser jsonParser, FormatSchema formatSchema) {
        int i3 = this.f69997w;
        if (i3 != 0) {
            jsonParser.mo62028o1(this.f69996v, i3);
        }
        int i4 = this.f69999y;
        if (i4 != 0) {
            jsonParser.mo62026m1(this.f69998x, i4);
        }
        if (formatSchema != null) {
            jsonParser.mo61983A1(formatSchema);
        }
        return jsonParser;
    }

    /* JADX INFO: renamed from: p0 */
    public BeanDescription m63004p0(JavaType javaType) {
        return m63510j().mo64534c(this, javaType, this);
    }

    /* JADX INFO: renamed from: q0 */
    public BeanDescription m63005q0(JavaType javaType, BeanDescription beanDescription) {
        return m63510j().mo64535d(this, javaType, this, beanDescription);
    }

    /* JADX INFO: renamed from: r0 */
    public BeanDescription m63006r0(JavaType javaType) {
        return m63510j().mo64533b(this, javaType, this);
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m63007s0(DeserializationFeature deserializationFeature) {
        return (deserializationFeature.mo63092a() & this.f69995u) != 0;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m63008t0() {
        PropertyName propertyName = this.f70350i;
        return propertyName != null ? !propertyName.m63336i() : m63007s0(DeserializationFeature.UNWRAP_ROOT_VALUE);
    }

    /* JADX INFO: renamed from: u0 */
    public DeserializationConfig m63009u0(DeserializationFeature deserializationFeature) {
        int iMo63092a = this.f69995u | deserializationFeature.mo63092a();
        return iMo63092a == this.f69995u ? this : new DeserializationConfig(this, this.f70343b, iMo63092a, this.f69996v, this.f69997w, this.f69998x, this.f69999y);
    }

    /* JADX INFO: renamed from: v0 */
    public DeserializationConfig m63010v0(DeserializationFeature deserializationFeature) {
        int i3 = this.f69995u & (~deserializationFeature.mo63092a());
        return i3 == this.f69995u ? this : new DeserializationConfig(this, this.f70343b, i3, this.f69996v, this.f69997w, this.f69998x, this.f69999y);
    }
}
