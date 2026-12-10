package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.annotation.NoClass;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public class StdTypeResolverBuilder implements TypeResolverBuilder<StdTypeResolverBuilder> {

    /* JADX INFO: renamed from: b */
    protected JsonTypeInfo.EnumC9478Id f71064b;

    /* JADX INFO: renamed from: c */
    protected JsonTypeInfo.EnumC9477As f71065c;

    /* JADX INFO: renamed from: d */
    protected String f71066d;

    /* JADX INFO: renamed from: f */
    protected boolean f71067f;

    /* JADX INFO: renamed from: g */
    protected Class f71068g;

    /* JADX INFO: renamed from: h */
    protected TypeIdResolver f71069h;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C95171 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71070a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f71071b;

        static {
            int[] iArr = new int[JsonTypeInfo.EnumC9478Id.values().length];
            f71071b = iArr;
            try {
                iArr[JsonTypeInfo.EnumC9478Id.DEDUCTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71071b[JsonTypeInfo.EnumC9478Id.CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71071b[JsonTypeInfo.EnumC9478Id.MINIMAL_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71071b[JsonTypeInfo.EnumC9478Id.NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71071b[JsonTypeInfo.EnumC9478Id.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71071b[JsonTypeInfo.EnumC9478Id.CUSTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[JsonTypeInfo.EnumC9477As.values().length];
            f71070a = iArr2;
            try {
                iArr2[JsonTypeInfo.EnumC9477As.WRAPPER_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f71070a[JsonTypeInfo.EnumC9477As.PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f71070a[JsonTypeInfo.EnumC9477As.WRAPPER_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f71070a[JsonTypeInfo.EnumC9477As.EXTERNAL_PROPERTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f71070a[JsonTypeInfo.EnumC9477As.EXISTING_PROPERTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public StdTypeResolverBuilder() {
        this.f71067f = false;
    }

    protected StdTypeResolverBuilder(StdTypeResolverBuilder stdTypeResolverBuilder, Class cls) {
        this.f71067f = false;
        this.f71064b = stdTypeResolverBuilder.f71064b;
        this.f71065c = stdTypeResolverBuilder.f71065c;
        this.f71066d = stdTypeResolverBuilder.f71066d;
        this.f71067f = stdTypeResolverBuilder.f71067f;
        this.f71069h = stdTypeResolverBuilder.f71069h;
        this.f71068g = cls;
    }

    /* JADX INFO: renamed from: r */
    public static StdTypeResolverBuilder m64832r() {
        return new StdTypeResolverBuilder().mo64799c(JsonTypeInfo.EnumC9478Id.NONE, null);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
    /* JADX INFO: renamed from: b */
    public TypeDeserializer mo63267b(DeserializationConfig deserializationConfig, JavaType javaType, Collection collection) {
        if (this.f71064b == JsonTypeInfo.EnumC9478Id.NONE) {
            return null;
        }
        if (javaType.m63108M() && !m64833k(deserializationConfig, javaType)) {
            return null;
        }
        TypeIdResolver typeIdResolverM64836o = m64836o(deserializationConfig, javaType, m64842w(deserializationConfig, javaType), collection, false, true);
        JavaType javaTypeM64835n = m64835n(deserializationConfig, javaType);
        if (this.f71064b == JsonTypeInfo.EnumC9478Id.DEDUCTION) {
            return new AsDeductionTypeDeserializer(javaType, typeIdResolverM64836o, javaTypeM64835n, deserializationConfig, collection);
        }
        int i3 = C95171.f71070a[this.f71065c.ordinal()];
        if (i3 == 1) {
            return new AsArrayTypeDeserializer(javaType, typeIdResolverM64836o, this.f71066d, this.f71067f, javaTypeM64835n);
        }
        if (i3 != 2) {
            if (i3 == 3) {
                return new AsWrapperTypeDeserializer(javaType, typeIdResolverM64836o, this.f71066d, this.f71067f, javaTypeM64835n);
            }
            if (i3 == 4) {
                return new AsExternalTypeDeserializer(javaType, typeIdResolverM64836o, this.f71066d, this.f71067f, javaTypeM64835n);
            }
            if (i3 != 5) {
                throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.f71065c);
            }
        }
        return new AsPropertyTypeDeserializer(javaType, typeIdResolverM64836o, this.f71066d, this.f71067f, javaTypeM64835n, this.f71065c);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
    /* JADX INFO: renamed from: f */
    public TypeSerializer mo63268f(SerializationConfig serializationConfig, JavaType javaType, Collection collection) {
        if (this.f71064b == JsonTypeInfo.EnumC9478Id.NONE) {
            return null;
        }
        if (javaType.m63108M() && !m64833k(serializationConfig, javaType)) {
            return null;
        }
        TypeIdResolver typeIdResolverM64836o = m64836o(serializationConfig, javaType, mo63270t(serializationConfig), collection, true, false);
        if (this.f71064b == JsonTypeInfo.EnumC9478Id.DEDUCTION) {
            return new AsExistingPropertyTypeSerializer(typeIdResolverM64836o, null, this.f71066d);
        }
        int i3 = C95171.f71070a[this.f71065c.ordinal()];
        if (i3 == 1) {
            return new AsArrayTypeSerializer(typeIdResolverM64836o, null);
        }
        if (i3 == 2) {
            return new AsPropertyTypeSerializer(typeIdResolverM64836o, null, this.f71066d);
        }
        if (i3 == 3) {
            return new AsWrapperTypeSerializer(typeIdResolverM64836o, null);
        }
        if (i3 == 4) {
            return new AsExternalTypeSerializer(typeIdResolverM64836o, null, this.f71066d);
        }
        if (i3 == 5) {
            return new AsExistingPropertyTypeSerializer(typeIdResolverM64836o, null, this.f71066d);
        }
        throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.f71065c);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
    /* JADX INFO: renamed from: j */
    public Class mo64803j() {
        return this.f71068g;
    }

    /* JADX INFO: renamed from: k */
    protected boolean m64833k(MapperConfig mapperConfig, JavaType javaType) {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public StdTypeResolverBuilder mo64801e(Class cls) {
        this.f71068g = cls;
        return this;
    }

    /* JADX INFO: renamed from: n */
    protected JavaType m64835n(DeserializationConfig deserializationConfig, JavaType javaType) {
        Class cls = this.f71068g;
        if (cls != null) {
            if (cls == Void.class || cls == NoClass.class) {
                return deserializationConfig.m63496B().m65427K(this.f71068g);
            }
            if (javaType.m63096A(cls)) {
                return javaType;
            }
            if (javaType.m63112Q(this.f71068g)) {
                return deserializationConfig.m63496B().m65424H(javaType, this.f71068g);
            }
            if (javaType.m63096A(this.f71068g)) {
                return javaType;
            }
        }
        if (!deserializationConfig.m63500F(MapperFeature.USE_BASE_TYPE_AS_DEFAULT_IMPL) || javaType.mo63097B()) {
            return null;
        }
        return javaType;
    }

    /* JADX INFO: renamed from: o */
    protected TypeIdResolver m64836o(MapperConfig mapperConfig, JavaType javaType, PolymorphicTypeValidator polymorphicTypeValidator, Collection collection, boolean z2, boolean z3) {
        TypeIdResolver typeIdResolver = this.f71069h;
        if (typeIdResolver != null) {
            return typeIdResolver;
        }
        JsonTypeInfo.EnumC9478Id enumC9478Id = this.f71064b;
        if (enumC9478Id == null) {
            throw new IllegalStateException("Cannot build, 'init()' not yet called");
        }
        int i3 = C95171.f71071b[enumC9478Id.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return ClassNameIdResolver.m64825i(javaType, mapperConfig, polymorphicTypeValidator);
        }
        if (i3 == 3) {
            return MinimalClassNameIdResolver.m64828j(javaType, mapperConfig, polymorphicTypeValidator);
        }
        if (i3 == 4) {
            return TypeNameIdResolver.m64853i(mapperConfig, javaType, collection, z2, z3);
        }
        if (i3 == 5) {
            return null;
        }
        throw new IllegalStateException("Do not know how to construct standard type id resolver for idType: " + this.f71064b);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public StdTypeResolverBuilder mo64802g(JsonTypeInfo.EnumC9477As enumC9477As) {
        if (enumC9477As == null) {
            throw new IllegalArgumentException("includeAs cannot be null");
        }
        this.f71065c = enumC9477As;
        return this;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public StdTypeResolverBuilder mo64799c(JsonTypeInfo.EnumC9478Id enumC9478Id, TypeIdResolver typeIdResolver) {
        if (enumC9478Id == null) {
            throw new IllegalArgumentException("idType cannot be null");
        }
        this.f71064b = enumC9478Id;
        this.f71069h = typeIdResolver;
        this.f71066d = enumC9478Id.m61822a();
        return this;
    }

    /* JADX INFO: renamed from: s */
    protected PolymorphicTypeValidator m64839s(MapperConfig mapperConfig, JavaType javaType, PolymorphicTypeValidator polymorphicTypeValidator) {
        throw new IllegalArgumentException(String.format("Configured `PolymorphicTypeValidator` (of type %s) denied resolution of all subtypes of base type %s", ClassUtil.m65522h(polymorphicTypeValidator), ClassUtil.m65522h(javaType.m63133s())));
    }

    /* JADX INFO: renamed from: t */
    public PolymorphicTypeValidator mo63270t(MapperConfig mapperConfig) {
        return mapperConfig.m63524y();
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public StdTypeResolverBuilder mo64798a(boolean z2) {
        this.f71067f = z2;
        return this;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public StdTypeResolverBuilder mo64800d(String str) {
        if (str == null || str.isEmpty()) {
            str = this.f71064b.m61822a();
        }
        this.f71066d = str;
        return this;
    }

    /* JADX INFO: renamed from: w */
    protected PolymorphicTypeValidator m64842w(MapperConfig mapperConfig, JavaType javaType) {
        PolymorphicTypeValidator polymorphicTypeValidatorMo63270t = mo63270t(mapperConfig);
        JsonTypeInfo.EnumC9478Id enumC9478Id = this.f71064b;
        if (enumC9478Id == JsonTypeInfo.EnumC9478Id.CLASS || enumC9478Id == JsonTypeInfo.EnumC9478Id.MINIMAL_CLASS) {
            PolymorphicTypeValidator.Validity validityMo64762a = polymorphicTypeValidatorMo63270t.mo64762a(mapperConfig, javaType);
            if (validityMo64762a == PolymorphicTypeValidator.Validity.DENIED) {
                return m64839s(mapperConfig, javaType, polymorphicTypeValidatorMo63270t);
            }
            if (validityMo64762a == PolymorphicTypeValidator.Validity.ALLOWED) {
                return LaissezFaireSubTypeValidator.f71060b;
            }
        }
        return polymorphicTypeValidatorMo63270t;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
    /* JADX INFO: renamed from: x */
    public StdTypeResolverBuilder mo63271x(Class cls) {
        if (this.f71068g == cls) {
            return this;
        }
        ClassUtil.m65535n0(StdTypeResolverBuilder.class, this, "withDefaultImpl");
        return new StdTypeResolverBuilder(this, cls);
    }
}
