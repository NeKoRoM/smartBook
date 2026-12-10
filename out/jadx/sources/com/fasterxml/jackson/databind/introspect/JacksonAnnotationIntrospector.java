package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;
import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonEnumDefaultValue;
import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIgnoreType;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonKey;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonMerge;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonRawValue;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeId;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.annotation.JsonAppend;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonTypeIdResolver;
import com.fasterxml.jackson.databind.annotation.JsonTypeResolver;
import com.fasterxml.jackson.databind.annotation.JsonValueInstantiator;
import com.fasterxml.jackson.databind.cfg.HandlerInstantiator;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.ext.Java7Support;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.impl.AttributePropertyWriter;
import com.fasterxml.jackson.databind.ser.std.RawSerializer;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;
import com.fasterxml.jackson.databind.util.LRUMap;
import com.fasterxml.jackson.databind.util.NameTransformer;
import com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class JacksonAnnotationIntrospector extends AnnotationIntrospector implements Serializable {

    /* JADX INFO: renamed from: d */
    private static final Class[] f70912d = {JsonSerialize.class, JsonView.class, JsonFormat.class, JsonTypeInfo.class, JsonRawValue.class, JsonUnwrapped.class, JsonBackReference.class, JsonManagedReference.class};

    /* JADX INFO: renamed from: f */
    private static final Class[] f70913f = {JsonDeserialize.class, JsonView.class, JsonFormat.class, JsonTypeInfo.class, JsonUnwrapped.class, JsonBackReference.class, JsonManagedReference.class, JsonMerge.class};

    /* JADX INFO: renamed from: g */
    private static final Java7Support f70914g;

    /* JADX INFO: renamed from: b */
    protected transient LRUMap f70915b = new LRUMap(48, 48);

    /* JADX INFO: renamed from: c */
    protected boolean f70916c = true;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector$1 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C94971 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70917a;

        static {
            int[] iArr = new int[JsonSerialize.Inclusion.values().length];
            f70917a = iArr;
            try {
                iArr[JsonSerialize.Inclusion.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70917a[JsonSerialize.Inclusion.NON_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70917a[JsonSerialize.Inclusion.NON_DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70917a[JsonSerialize.Inclusion.NON_EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70917a[JsonSerialize.Inclusion.DEFAULT_INCLUSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        Java7Support java7SupportM64388d;
        try {
            java7SupportM64388d = Java7Support.m64388d();
        } catch (Throwable unused) {
            java7SupportM64388d = null;
        }
        f70914g = java7SupportM64388d;
    }

    /* JADX INFO: renamed from: G0 */
    private JsonMappingException m64591G0(String str) {
        return new JsonMappingException(null, str);
    }

    /* JADX INFO: renamed from: H0 */
    private JsonMappingException m64592H0(Throwable th, String str) {
        return new JsonMappingException((Closeable) null, str, th);
    }

    /* JADX INFO: renamed from: J0 */
    private final Boolean m64593J0(Annotated annotated) {
        JsonPropertyOrder jsonPropertyOrder = (JsonPropertyOrder) m62885a(annotated, JsonPropertyOrder.class);
        if (jsonPropertyOrder == null || !jsonPropertyOrder.alphabetic()) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: M0 */
    private boolean m64594M0(JavaType javaType, Class cls) {
        if (javaType.m63108M()) {
            return javaType.m63096A(ClassUtil.m65511b0(cls));
        }
        return cls.isPrimitive() && cls == ClassUtil.m65511b0(javaType.m63133s());
    }

    /* JADX INFO: renamed from: N0 */
    private boolean m64595N0(Class cls, Class cls2) {
        if (cls.isPrimitive()) {
            return cls == ClassUtil.m65511b0(cls2);
        }
        return cls2.isPrimitive() && cls2 == ClassUtil.m65511b0(cls);
    }

    /* JADX INFO: renamed from: P0 */
    private JsonInclude.Value m64596P0(Annotated annotated, JsonInclude.Value value) {
        JsonSerialize jsonSerialize = (JsonSerialize) m62885a(annotated, JsonSerialize.class);
        if (jsonSerialize != null) {
            int i3 = C94971.f70917a[jsonSerialize.include().ordinal()];
            if (i3 == 1) {
                return value.m61807p(JsonInclude.Include.ALWAYS);
            }
            if (i3 == 2) {
                return value.m61807p(JsonInclude.Include.NON_NULL);
            }
            if (i3 == 3) {
                return value.m61807p(JsonInclude.Include.NON_DEFAULT);
            }
            if (i3 == 4) {
                return value.m61807p(JsonInclude.Include.NON_EMPTY);
            }
        }
        return value;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: A */
    public PropertyName mo62859A(Annotated annotated) {
        boolean z2;
        JsonGetter jsonGetter = (JsonGetter) m62885a(annotated, JsonGetter.class);
        if (jsonGetter != null) {
            String strValue = jsonGetter.value();
            if (!strValue.isEmpty()) {
                return PropertyName.m63329a(strValue);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        JsonProperty jsonProperty = (JsonProperty) m62885a(annotated, JsonProperty.class);
        if (jsonProperty != null) {
            String strNamespace = jsonProperty.namespace();
            return PropertyName.m63330b(jsonProperty.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
        }
        if (z2 || m62889c(annotated, f70912d)) {
            return PropertyName.f70171f;
        }
        return null;
    }

    /* JADX INFO: renamed from: A0 */
    protected Class m64597A0(Class cls) {
        if (cls == null || ClassUtil.m65491J(cls)) {
            return null;
        }
        return cls;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: B */
    public Object mo62860B(AnnotatedClass annotatedClass) {
        JsonNaming jsonNaming = (JsonNaming) m62885a(annotatedClass, JsonNaming.class);
        if (jsonNaming == null) {
            return null;
        }
        return jsonNaming.value();
    }

    /* JADX INFO: renamed from: B0 */
    protected Class m64598B0(Class cls, Class cls2) {
        Class clsM64597A0 = m64597A0(cls);
        if (clsM64597A0 == null || clsM64597A0 == cls2) {
            return null;
        }
        return clsM64597A0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: C */
    public Object mo62861C(Annotated annotated) {
        Class clsNullsUsing;
        JsonSerialize jsonSerialize = (JsonSerialize) m62885a(annotated, JsonSerialize.class);
        if (jsonSerialize == null || (clsNullsUsing = jsonSerialize.nullsUsing()) == JsonSerializer.None.class) {
            return null;
        }
        return clsNullsUsing;
    }

    /* JADX INFO: renamed from: C0 */
    protected StdTypeResolverBuilder m64599C0() {
        return StdTypeResolverBuilder.m64832r();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: D */
    public ObjectIdInfo mo62862D(Annotated annotated) {
        JsonIdentityInfo jsonIdentityInfo = (JsonIdentityInfo) m62885a(annotated, JsonIdentityInfo.class);
        if (jsonIdentityInfo == null || jsonIdentityInfo.generator() == ObjectIdGenerators.None.class) {
            return null;
        }
        return new ObjectIdInfo(PropertyName.m63329a(jsonIdentityInfo.property()), jsonIdentityInfo.scope(), jsonIdentityInfo.generator(), jsonIdentityInfo.resolver());
    }

    /* JADX INFO: renamed from: D0 */
    protected StdTypeResolverBuilder m64600D0() {
        return new StdTypeResolverBuilder();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: E */
    public ObjectIdInfo mo62863E(Annotated annotated, ObjectIdInfo objectIdInfo) {
        JsonIdentityReference jsonIdentityReference = (JsonIdentityReference) m62885a(annotated, JsonIdentityReference.class);
        if (jsonIdentityReference == null) {
            return objectIdInfo;
        }
        if (objectIdInfo == null) {
            objectIdInfo = ObjectIdInfo.m64616a();
        }
        return objectIdInfo.m64622g(jsonIdentityReference.alwaysAsId());
    }

    /* JADX INFO: renamed from: E0 */
    protected BeanPropertyWriter m64601E0(JsonAppend.Attr attr, MapperConfig mapperConfig, AnnotatedClass annotatedClass, JavaType javaType) {
        PropertyMetadata propertyMetadata = attr.required() ? PropertyMetadata.f70159j : PropertyMetadata.f70160k;
        String strValue = attr.value();
        PropertyName propertyNameM64606O0 = m64606O0(attr.propName(), attr.propNamespace());
        if (!propertyNameM64606O0.m63333e()) {
            propertyNameM64606O0 = PropertyName.m63329a(strValue);
        }
        return AttributePropertyWriter.m65076I(strValue, SimpleBeanPropertyDefinition.m65630I(mapperConfig, new VirtualAnnotatedMember(annotatedClass, annotatedClass.mo64414d(), strValue, javaType), propertyNameM64606O0, propertyMetadata, attr.include()), annotatedClass.m64426p(), javaType);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: F */
    public Class mo62864F(AnnotatedClass annotatedClass) {
        JsonDeserialize jsonDeserialize = (JsonDeserialize) m62885a(annotatedClass, JsonDeserialize.class);
        if (jsonDeserialize == null) {
            return null;
        }
        return m64597A0(jsonDeserialize.builder());
    }

    /* JADX INFO: renamed from: F0 */
    protected BeanPropertyWriter m64602F0(JsonAppend.Prop prop, MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
        PropertyMetadata propertyMetadata = prop.required() ? PropertyMetadata.f70159j : PropertyMetadata.f70160k;
        PropertyName propertyNameM64606O0 = m64606O0(prop.name(), prop.namespace());
        JavaType javaTypeM63506e = mapperConfig.m63506e(prop.type());
        SimpleBeanPropertyDefinition simpleBeanPropertyDefinitionM65630I = SimpleBeanPropertyDefinition.m65630I(mapperConfig, new VirtualAnnotatedMember(annotatedClass, annotatedClass.mo64414d(), propertyNameM64606O0.m63331c(), javaTypeM63506e), propertyNameM64606O0, propertyMetadata, prop.include());
        Class clsValue = prop.value();
        HandlerInstantiator handlerInstantiatorM63522w = mapperConfig.m63522w();
        VirtualBeanPropertyWriter virtualBeanPropertyWriterM63490l = handlerInstantiatorM63522w == null ? null : handlerInstantiatorM63522w.m63490l(mapperConfig, clsValue);
        if (virtualBeanPropertyWriterM63490l == null) {
            virtualBeanPropertyWriterM63490l = (VirtualBeanPropertyWriter) ClassUtil.m65530l(clsValue, mapperConfig.m63504b());
        }
        return virtualBeanPropertyWriterM63490l.mo65075H(mapperConfig, annotatedClass, simpleBeanPropertyDefinitionM65630I, javaTypeM63506e);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: G */
    public JsonPOJOBuilder.Value mo62865G(AnnotatedClass annotatedClass) {
        JsonPOJOBuilder jsonPOJOBuilder = (JsonPOJOBuilder) m62885a(annotatedClass, JsonPOJOBuilder.class);
        if (jsonPOJOBuilder == null) {
            return null;
        }
        return new JsonPOJOBuilder.Value(jsonPOJOBuilder);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: H */
    public JsonProperty.Access mo62866H(Annotated annotated) {
        JsonProperty jsonProperty = (JsonProperty) m62885a(annotated, JsonProperty.class);
        if (jsonProperty != null) {
            return jsonProperty.access();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: I */
    public List mo62867I(Annotated annotated) {
        JsonAlias jsonAlias = (JsonAlias) m62885a(annotated, JsonAlias.class);
        if (jsonAlias == null) {
            return null;
        }
        String[] strArrValue = jsonAlias.value();
        int length = strArrValue.length;
        if (length == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(length);
        for (String str : strArrValue) {
            arrayList.add(PropertyName.m63329a(str));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I0 */
    protected PropertyName m64603I0(Annotated annotated) {
        Java7Support java7Support;
        PropertyName propertyNameMo64389a;
        if (!(annotated instanceof AnnotatedParameter)) {
            return null;
        }
        AnnotatedParameter annotatedParameter = (AnnotatedParameter) annotated;
        if (annotatedParameter.m64500s() == null || (java7Support = f70914g) == null || (propertyNameMo64389a = java7Support.mo64389a(annotatedParameter)) == null) {
            return null;
        }
        return propertyNameMo64389a;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: J */
    public TypeResolverBuilder mo62868J(MapperConfig mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        if (javaType.mo63127m() != null) {
            return m64604K0(mapperConfig, annotatedMember, javaType);
        }
        throw new IllegalArgumentException("Must call method with a container or reference type (got " + javaType + ")");
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: K */
    public String mo62869K(Annotated annotated) {
        JsonProperty jsonProperty = (JsonProperty) m62885a(annotated, JsonProperty.class);
        if (jsonProperty == null) {
            return null;
        }
        String strDefaultValue = jsonProperty.defaultValue();
        if (strDefaultValue.isEmpty()) {
            return null;
        }
        return strDefaultValue;
    }

    /* JADX INFO: renamed from: K0 */
    protected TypeResolverBuilder m64604K0(MapperConfig mapperConfig, Annotated annotated, JavaType javaType) {
        TypeResolverBuilder typeResolverBuilderM64600D0;
        JsonTypeInfo jsonTypeInfo = (JsonTypeInfo) m62885a(annotated, JsonTypeInfo.class);
        JsonTypeResolver jsonTypeResolver = (JsonTypeResolver) m62885a(annotated, JsonTypeResolver.class);
        if (jsonTypeResolver != null) {
            if (jsonTypeInfo == null) {
                return null;
            }
            typeResolverBuilderM64600D0 = mapperConfig.m63503I(annotated, jsonTypeResolver.value());
        } else {
            if (jsonTypeInfo == null) {
                return null;
            }
            if (jsonTypeInfo.use() == JsonTypeInfo.EnumC9478Id.NONE) {
                return m64599C0();
            }
            typeResolverBuilderM64600D0 = m64600D0();
        }
        JsonTypeIdResolver jsonTypeIdResolver = (JsonTypeIdResolver) m62885a(annotated, JsonTypeIdResolver.class);
        TypeIdResolver typeIdResolverM63502H = jsonTypeIdResolver != null ? mapperConfig.m63502H(annotated, jsonTypeIdResolver.value()) : null;
        if (typeIdResolverM63502H != null) {
            typeIdResolverM63502H.mo64795d(javaType);
        }
        TypeResolverBuilder typeResolverBuilderMo64799c = typeResolverBuilderM64600D0.mo64799c(jsonTypeInfo.use(), typeIdResolverM63502H);
        JsonTypeInfo.EnumC9477As enumC9477AsInclude = jsonTypeInfo.include();
        if (enumC9477AsInclude == JsonTypeInfo.EnumC9477As.EXTERNAL_PROPERTY && (annotated instanceof AnnotatedClass)) {
            enumC9477AsInclude = JsonTypeInfo.EnumC9477As.PROPERTY;
        }
        TypeResolverBuilder typeResolverBuilderMo64800d = typeResolverBuilderMo64799c.mo64802g(enumC9477AsInclude).mo64800d(jsonTypeInfo.property());
        Class clsDefaultImpl = jsonTypeInfo.defaultImpl();
        if (clsDefaultImpl != JsonTypeInfo.None.class && !clsDefaultImpl.isAnnotation()) {
            typeResolverBuilderMo64800d = typeResolverBuilderMo64800d.mo64801e(clsDefaultImpl);
        }
        return typeResolverBuilderMo64800d.mo64798a(jsonTypeInfo.visible());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: L */
    public String mo62870L(Annotated annotated) {
        JsonPropertyDescription jsonPropertyDescription = (JsonPropertyDescription) m62885a(annotated, JsonPropertyDescription.class);
        if (jsonPropertyDescription == null) {
            return null;
        }
        return jsonPropertyDescription.value();
    }

    /* JADX INFO: renamed from: L0 */
    protected boolean m64605L0(Annotated annotated) {
        Boolean boolMo64390b;
        JsonIgnore jsonIgnore = (JsonIgnore) m62885a(annotated, JsonIgnore.class);
        if (jsonIgnore != null) {
            return jsonIgnore.value();
        }
        Java7Support java7Support = f70914g;
        if (java7Support == null || (boolMo64390b = java7Support.mo64390b(annotated)) == null) {
            return false;
        }
        return boolMo64390b.booleanValue();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: M */
    public JsonIgnoreProperties.Value mo62871M(MapperConfig mapperConfig, Annotated annotated) {
        JsonIgnoreProperties jsonIgnoreProperties = (JsonIgnoreProperties) m62885a(annotated, JsonIgnoreProperties.class);
        return jsonIgnoreProperties == null ? JsonIgnoreProperties.Value.m61787f() : JsonIgnoreProperties.Value.m61788j(jsonIgnoreProperties);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: N */
    public JsonIgnoreProperties.Value mo62872N(Annotated annotated) {
        return mo62871M(null, annotated);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: O */
    public JsonInclude.Value mo62873O(Annotated annotated) {
        JsonInclude jsonInclude = (JsonInclude) m62885a(annotated, JsonInclude.class);
        JsonInclude.Value valueM61796c = jsonInclude == null ? JsonInclude.Value.m61796c() : JsonInclude.Value.m61797d(jsonInclude);
        return valueM61796c.m61803i() == JsonInclude.Include.USE_DEFAULTS ? m64596P0(annotated, valueM61796c) : valueM61796c;
    }

    /* JADX INFO: renamed from: O0 */
    protected PropertyName m64606O0(String str, String str2) {
        if (str.isEmpty()) {
            return PropertyName.f70171f;
        }
        return (str2 == null || str2.isEmpty()) ? PropertyName.m63329a(str) : PropertyName.m63330b(str, str2);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: P */
    public JsonIncludeProperties.Value mo62874P(MapperConfig mapperConfig, Annotated annotated) {
        JsonIncludeProperties jsonIncludeProperties = (JsonIncludeProperties) m62885a(annotated, JsonIncludeProperties.class);
        return jsonIncludeProperties == null ? JsonIncludeProperties.Value.m61810c() : JsonIncludeProperties.Value.m61811d(jsonIncludeProperties);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: Q */
    public Integer mo62875Q(Annotated annotated) {
        int iIndex;
        JsonProperty jsonProperty = (JsonProperty) m62885a(annotated, JsonProperty.class);
        if (jsonProperty == null || (iIndex = jsonProperty.index()) == -1) {
            return null;
        }
        return Integer.valueOf(iIndex);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: R */
    public TypeResolverBuilder mo62876R(MapperConfig mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        if (javaType.mo63101F() || javaType.mo62772c()) {
            return null;
        }
        return m64604K0(mapperConfig, annotatedMember, javaType);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: S */
    public AnnotationIntrospector.ReferenceProperty mo62877S(AnnotatedMember annotatedMember) {
        JsonManagedReference jsonManagedReference = (JsonManagedReference) m62885a(annotatedMember, JsonManagedReference.class);
        if (jsonManagedReference != null) {
            return AnnotationIntrospector.ReferenceProperty.m62934e(jsonManagedReference.value());
        }
        JsonBackReference jsonBackReference = (JsonBackReference) m62885a(annotatedMember, JsonBackReference.class);
        if (jsonBackReference != null) {
            return AnnotationIntrospector.ReferenceProperty.m62933a(jsonBackReference.value());
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: T */
    public PropertyName mo62878T(MapperConfig mapperConfig, AnnotatedField annotatedField, PropertyName propertyName) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: U */
    public PropertyName mo62879U(AnnotatedClass annotatedClass) {
        JsonRootName jsonRootName = (JsonRootName) m62885a(annotatedClass, JsonRootName.class);
        if (jsonRootName == null) {
            return null;
        }
        String strNamespace = jsonRootName.namespace();
        return PropertyName.m63330b(jsonRootName.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: V */
    public Object mo62880V(AnnotatedMember annotatedMember) {
        JsonSerialize jsonSerialize = (JsonSerialize) m62885a(annotatedMember, JsonSerialize.class);
        if (jsonSerialize == null) {
            return null;
        }
        return m64598B0(jsonSerialize.contentConverter(), Converter.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: W */
    public Object mo62881W(Annotated annotated) {
        JsonSerialize jsonSerialize = (JsonSerialize) m62885a(annotated, JsonSerialize.class);
        if (jsonSerialize == null) {
            return null;
        }
        return m64598B0(jsonSerialize.converter(), Converter.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: X */
    public String[] mo62882X(AnnotatedClass annotatedClass) {
        JsonPropertyOrder jsonPropertyOrder = (JsonPropertyOrder) m62885a(annotatedClass, JsonPropertyOrder.class);
        if (jsonPropertyOrder == null) {
            return null;
        }
        return jsonPropertyOrder.value();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: Y */
    public Boolean mo62883Y(Annotated annotated) {
        return m64593J0(annotated);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: Z */
    public JsonSerialize.Typing mo62884Z(Annotated annotated) {
        JsonSerialize jsonSerialize = (JsonSerialize) m62885a(annotated, JsonSerialize.class);
        if (jsonSerialize == null) {
            return null;
        }
        return jsonSerialize.typing();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: a0 */
    public Object mo62886a0(Annotated annotated) {
        Class clsUsing;
        JsonSerialize jsonSerialize = (JsonSerialize) m62885a(annotated, JsonSerialize.class);
        if (jsonSerialize != null && (clsUsing = jsonSerialize.using()) != JsonSerializer.None.class) {
            return clsUsing;
        }
        JsonRawValue jsonRawValue = (JsonRawValue) m62885a(annotated, JsonRawValue.class);
        if (jsonRawValue == null || !jsonRawValue.value()) {
            return null;
        }
        return new RawSerializer(annotated.mo64414d());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: b0 */
    public JsonSetter.Value mo62888b0(Annotated annotated) {
        return JsonSetter.Value.m61817d((JsonSetter) m62885a(annotated, JsonSetter.class));
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: c0 */
    public List mo62890c0(Annotated annotated) {
        JsonSubTypes jsonSubTypes = (JsonSubTypes) m62885a(annotated, JsonSubTypes.class);
        if (jsonSubTypes == null) {
            return null;
        }
        JsonSubTypes.Type[] typeArrValue = jsonSubTypes.value();
        ArrayList arrayList = new ArrayList(typeArrValue.length);
        for (JsonSubTypes.Type type : typeArrValue) {
            arrayList.add(new NamedType(type.value(), type.name()));
            for (String str : type.names()) {
                arrayList.add(new NamedType(type.value(), str));
            }
        }
        return arrayList;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: d */
    public void mo62891d(MapperConfig mapperConfig, AnnotatedClass annotatedClass, List list) {
        JsonAppend jsonAppend = (JsonAppend) m62885a(annotatedClass, JsonAppend.class);
        if (jsonAppend == null) {
            return;
        }
        boolean zPrepend = jsonAppend.prepend();
        JsonAppend.Attr[] attrArrAttrs = jsonAppend.attrs();
        int length = attrArrAttrs.length;
        JavaType javaTypeM63506e = null;
        for (int i3 = 0; i3 < length; i3++) {
            if (javaTypeM63506e == null) {
                javaTypeM63506e = mapperConfig.m63506e(Object.class);
            }
            BeanPropertyWriter beanPropertyWriterM64601E0 = m64601E0(attrArrAttrs[i3], mapperConfig, annotatedClass, javaTypeM63506e);
            if (zPrepend) {
                list.add(i3, beanPropertyWriterM64601E0);
            } else {
                list.add(beanPropertyWriterM64601E0);
            }
        }
        JsonAppend.Prop[] propArrProps = jsonAppend.props();
        int length2 = propArrProps.length;
        for (int i4 = 0; i4 < length2; i4++) {
            BeanPropertyWriter beanPropertyWriterM64602F0 = m64602F0(propArrProps[i4], mapperConfig, annotatedClass);
            if (zPrepend) {
                list.add(i4, beanPropertyWriterM64602F0);
            } else {
                list.add(beanPropertyWriterM64602F0);
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: d0 */
    public String mo62892d0(AnnotatedClass annotatedClass) {
        JsonTypeName jsonTypeName = (JsonTypeName) m62885a(annotatedClass, JsonTypeName.class);
        if (jsonTypeName == null) {
            return null;
        }
        return jsonTypeName.value();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: e */
    public VisibilityChecker mo62893e(AnnotatedClass annotatedClass, VisibilityChecker visibilityChecker) {
        JsonAutoDetect jsonAutoDetect = (JsonAutoDetect) m62885a(annotatedClass, JsonAutoDetect.class);
        return jsonAutoDetect == null ? visibilityChecker : visibilityChecker.mo64728f(jsonAutoDetect);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: e0 */
    public TypeResolverBuilder mo62894e0(MapperConfig mapperConfig, AnnotatedClass annotatedClass, JavaType javaType) {
        return m64604K0(mapperConfig, annotatedClass, javaType);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: f */
    public Object mo62895f(Annotated annotated) {
        Class clsContentUsing;
        JsonDeserialize jsonDeserialize = (JsonDeserialize) m62885a(annotated, JsonDeserialize.class);
        if (jsonDeserialize == null || (clsContentUsing = jsonDeserialize.contentUsing()) == JsonDeserializer.None.class) {
            return null;
        }
        return clsContentUsing;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: f0 */
    public NameTransformer mo62896f0(AnnotatedMember annotatedMember) {
        JsonUnwrapped jsonUnwrapped = (JsonUnwrapped) m62885a(annotatedMember, JsonUnwrapped.class);
        if (jsonUnwrapped == null || !jsonUnwrapped.enabled()) {
            return null;
        }
        return NameTransformer.m65604b(jsonUnwrapped.prefix(), jsonUnwrapped.suffix());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: g */
    public Object mo62897g(Annotated annotated) {
        Class clsContentUsing;
        JsonSerialize jsonSerialize = (JsonSerialize) m62885a(annotated, JsonSerialize.class);
        if (jsonSerialize == null || (clsContentUsing = jsonSerialize.contentUsing()) == JsonSerializer.None.class) {
            return null;
        }
        return clsContentUsing;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: g0 */
    public Object mo62898g0(AnnotatedClass annotatedClass) {
        JsonValueInstantiator jsonValueInstantiator = (JsonValueInstantiator) m62885a(annotatedClass, JsonValueInstantiator.class);
        if (jsonValueInstantiator == null) {
            return null;
        }
        return jsonValueInstantiator.value();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: i */
    public JsonCreator.Mode mo62899i(MapperConfig mapperConfig, Annotated annotated) {
        Java7Support java7Support;
        Boolean boolMo64391c;
        JsonCreator jsonCreator = (JsonCreator) m62885a(annotated, JsonCreator.class);
        if (jsonCreator != null) {
            return jsonCreator.mode();
        }
        if (this.f70916c && mapperConfig.m63500F(MapperFeature.INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES) && (annotated instanceof AnnotatedConstructor) && (java7Support = f70914g) != null && (boolMo64391c = java7Support.mo64391c(annotated)) != null && boolMo64391c.booleanValue()) {
            return JsonCreator.Mode.PROPERTIES;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: i0 */
    public Class[] mo62900i0(Annotated annotated) {
        JsonView jsonView = (JsonView) m62885a(annotated, JsonView.class);
        if (jsonView == null) {
            return null;
        }
        return jsonView.value();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: j */
    public JsonCreator.Mode mo62901j(Annotated annotated) {
        JsonCreator jsonCreator = (JsonCreator) m62885a(annotated, JsonCreator.class);
        if (jsonCreator == null) {
            return null;
        }
        return jsonCreator.mode();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: k */
    public Enum mo62903k(Class cls) {
        return ClassUtil.m65544v(cls, JsonEnumDefaultValue.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: k0 */
    public Boolean mo62904k0(Annotated annotated) {
        JsonAnyGetter jsonAnyGetter = (JsonAnyGetter) m62885a(annotated, JsonAnyGetter.class);
        if (jsonAnyGetter == null) {
            return null;
        }
        return Boolean.valueOf(jsonAnyGetter.enabled());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: l0 */
    public boolean mo62905l0(AnnotatedMethod annotatedMethod) {
        return m62887b(annotatedMethod, JsonAnyGetter.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: m */
    public Object mo62906m(AnnotatedMember annotatedMember) {
        JsonDeserialize jsonDeserialize = (JsonDeserialize) m62885a(annotatedMember, JsonDeserialize.class);
        if (jsonDeserialize == null) {
            return null;
        }
        return m64598B0(jsonDeserialize.contentConverter(), Converter.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: m0 */
    public Boolean mo62907m0(Annotated annotated) {
        JsonAnySetter jsonAnySetter = (JsonAnySetter) m62885a(annotated, JsonAnySetter.class);
        if (jsonAnySetter == null) {
            return null;
        }
        return Boolean.valueOf(jsonAnySetter.enabled());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: n */
    public Object mo62908n(Annotated annotated) {
        JsonDeserialize jsonDeserialize = (JsonDeserialize) m62885a(annotated, JsonDeserialize.class);
        if (jsonDeserialize == null) {
            return null;
        }
        return m64598B0(jsonDeserialize.converter(), Converter.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: n0 */
    public Boolean mo62909n0(MapperConfig mapperConfig, Annotated annotated) {
        JsonKey jsonKey = (JsonKey) m62885a(annotated, JsonKey.class);
        if (jsonKey == null) {
            return null;
        }
        return Boolean.valueOf(jsonKey.value());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: o */
    public Object mo62910o(Annotated annotated) {
        Class clsUsing;
        JsonDeserialize jsonDeserialize = (JsonDeserialize) m62885a(annotated, JsonDeserialize.class);
        if (jsonDeserialize == null || (clsUsing = jsonDeserialize.using()) == JsonDeserializer.None.class) {
            return null;
        }
        return clsUsing;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: o0 */
    public Boolean mo62911o0(Annotated annotated) {
        JsonValue jsonValue = (JsonValue) m62885a(annotated, JsonValue.class);
        if (jsonValue == null) {
            return null;
        }
        return Boolean.valueOf(jsonValue.value());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: p */
    public void mo62912p(Class cls, Enum[] enumArr, String[][] strArr) {
        JsonAlias jsonAlias;
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && (jsonAlias = (JsonAlias) field.getAnnotation(JsonAlias.class)) != null) {
                String[] strArrValue = jsonAlias.value();
                if (strArrValue.length != 0) {
                    String name = field.getName();
                    int length = enumArr.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        if (name.equals(enumArr[i3].name())) {
                            strArr[i3] = strArrValue;
                        }
                    }
                }
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: p0 */
    public boolean mo62913p0(AnnotatedMethod annotatedMethod) {
        JsonValue jsonValue = (JsonValue) m62885a(annotatedMethod, JsonValue.class);
        return jsonValue != null && jsonValue.value();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: q */
    public String[] mo62914q(Class cls, Enum[] enumArr, String[] strArr) {
        JsonProperty jsonProperty;
        HashMap map = null;
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && (jsonProperty = (JsonProperty) field.getAnnotation(JsonProperty.class)) != null) {
                String strValue = jsonProperty.value();
                if (!strValue.isEmpty()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(field.getName(), strValue);
                }
            }
        }
        if (map != null) {
            int length = enumArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                String str = (String) map.get(enumArr[i3].name());
                if (str != null) {
                    strArr[i3] = str;
                }
            }
        }
        return strArr;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: q0 */
    public boolean mo62915q0(Annotated annotated) {
        Java7Support java7Support;
        Boolean boolMo64391c;
        JsonCreator jsonCreator = (JsonCreator) m62885a(annotated, JsonCreator.class);
        if (jsonCreator != null) {
            return jsonCreator.mode() != JsonCreator.Mode.DISABLED;
        }
        if (!this.f70916c || !(annotated instanceof AnnotatedConstructor) || (java7Support = f70914g) == null || (boolMo64391c = java7Support.mo64391c(annotated)) == null) {
            return false;
        }
        return boolMo64391c.booleanValue();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: r */
    public Object mo62916r(Annotated annotated) {
        JsonFilter jsonFilter = (JsonFilter) m62885a(annotated, JsonFilter.class);
        if (jsonFilter == null) {
            return null;
        }
        String strValue = jsonFilter.value();
        if (strValue.isEmpty()) {
            return null;
        }
        return strValue;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: r0 */
    public boolean mo62917r0(AnnotatedMember annotatedMember) {
        return m64605L0(annotatedMember);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: s */
    public JsonFormat.Value mo62918s(Annotated annotated) {
        JsonFormat jsonFormat = (JsonFormat) m62885a(annotated, JsonFormat.class);
        if (jsonFormat == null) {
            return null;
        }
        return JsonFormat.Value.m61767d(jsonFormat);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: s0 */
    public Boolean mo62919s0(AnnotatedMember annotatedMember) {
        JsonProperty jsonProperty = (JsonProperty) m62885a(annotatedMember, JsonProperty.class);
        if (jsonProperty != null) {
            return Boolean.valueOf(jsonProperty.required());
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: t */
    public String mo62920t(AnnotatedMember annotatedMember) {
        PropertyName propertyNameM64603I0 = m64603I0(annotatedMember);
        if (propertyNameM64603I0 == null) {
            return null;
        }
        return propertyNameM64603I0.m63331c();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: t0 */
    public boolean mo62921t0(Annotation annotation) {
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        Boolean boolValueOf = (Boolean) this.f70915b.get(clsAnnotationType);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(clsAnnotationType.getAnnotation(JacksonAnnotationsInside.class) != null);
            this.f70915b.putIfAbsent(clsAnnotationType, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: u */
    public JacksonInject.Value mo62922u(AnnotatedMember annotatedMember) {
        String name;
        JacksonInject jacksonInject = (JacksonInject) m62885a(annotatedMember, JacksonInject.class);
        if (jacksonInject == null) {
            return null;
        }
        JacksonInject.Value valueM61744d = JacksonInject.Value.m61744d(jacksonInject);
        if (valueM61744d.m61747g()) {
            return valueM61744d;
        }
        if (annotatedMember instanceof AnnotatedMethod) {
            AnnotatedMethod annotatedMethod = (AnnotatedMethod) annotatedMember;
            name = annotatedMethod.mo64458w() == 0 ? annotatedMember.mo64414d().getName() : annotatedMethod.mo64460y(0).getName();
        } else {
            name = annotatedMember.mo64414d().getName();
        }
        return valueM61744d.m61749j(name);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: u0 */
    public Boolean mo62923u0(AnnotatedClass annotatedClass) {
        JsonIgnoreType jsonIgnoreType = (JsonIgnoreType) m62885a(annotatedClass, JsonIgnoreType.class);
        if (jsonIgnoreType == null) {
            return null;
        }
        return Boolean.valueOf(jsonIgnoreType.value());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: v */
    public Object mo62924v(AnnotatedMember annotatedMember) {
        JacksonInject.Value valueMo62922u = mo62922u(annotatedMember);
        if (valueMo62922u == null) {
            return null;
        }
        return valueMo62922u.m61745e();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: v0 */
    public Boolean mo62925v0(AnnotatedMember annotatedMember) {
        return Boolean.valueOf(m62887b(annotatedMember, JsonTypeId.class));
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: w */
    public Object mo62926w(Annotated annotated) {
        Class clsKeyUsing;
        JsonDeserialize jsonDeserialize = (JsonDeserialize) m62885a(annotated, JsonDeserialize.class);
        if (jsonDeserialize == null || (clsKeyUsing = jsonDeserialize.keyUsing()) == KeyDeserializer.None.class) {
            return null;
        }
        return clsKeyUsing;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: x */
    public Object mo62927x(Annotated annotated) {
        Class clsKeyUsing;
        JsonSerialize jsonSerialize = (JsonSerialize) m62885a(annotated, JsonSerialize.class);
        if (jsonSerialize == null || (clsKeyUsing = jsonSerialize.keyUsing()) == JsonSerializer.None.class) {
            return null;
        }
        return clsKeyUsing;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: x0 */
    public JavaType mo62928x0(MapperConfig mapperConfig, Annotated annotated, JavaType javaType) throws JsonMappingException {
        TypeFactory typeFactoryM63496B = mapperConfig.m63496B();
        JsonDeserialize jsonDeserialize = (JsonDeserialize) m62885a(annotated, JsonDeserialize.class);
        Class clsM64597A0 = jsonDeserialize == null ? null : m64597A0(jsonDeserialize.m63414as());
        if (clsM64597A0 != null && !javaType.m63096A(clsM64597A0) && !m64594M0(javaType, clsM64597A0)) {
            try {
                javaType = typeFactoryM63496B.m65424H(javaType, clsM64597A0);
            } catch (IllegalArgumentException e3) {
                throw m64592H0(e3, String.format("Failed to narrow type %s with annotation (value %s), from '%s': %s", javaType, clsM64597A0.getName(), annotated.getName(), e3.getMessage()));
            }
        }
        if (javaType.mo63107L()) {
            JavaType javaTypeMo63132r = javaType.mo63132r();
            Class clsM64597A1 = jsonDeserialize == null ? null : m64597A0(jsonDeserialize.keyAs());
            if (clsM64597A1 != null && !m64594M0(javaTypeMo63132r, clsM64597A1)) {
                try {
                    javaType = ((MapLikeType) javaType).mo65359f0(typeFactoryM63496B.m65424H(javaTypeMo63132r, clsM64597A1));
                } catch (IllegalArgumentException e4) {
                    throw m64592H0(e4, String.format("Failed to narrow key type of %s with concrete-type annotation (value %s), from '%s': %s", javaType, clsM64597A1.getName(), annotated.getName(), e4.getMessage()));
                }
            }
        }
        JavaType javaTypeMo63127m = javaType.mo63127m();
        if (javaTypeMo63127m == null) {
            return javaType;
        }
        Class clsM64597A2 = jsonDeserialize != null ? m64597A0(jsonDeserialize.contentAs()) : null;
        if (clsM64597A2 == null || m64594M0(javaTypeMo63127m, clsM64597A2)) {
            return javaType;
        }
        try {
            return javaType.mo63115T(typeFactoryM63496B.m65424H(javaTypeMo63127m, clsM64597A2));
        } catch (IllegalArgumentException e5) {
            throw m64592H0(e5, String.format("Failed to narrow value type of %s with concrete-type annotation (value %s), from '%s': %s", javaType, clsM64597A2.getName(), annotated.getName(), e5.getMessage()));
        }
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: y */
    public Boolean mo62929y(Annotated annotated) {
        JsonMerge jsonMerge = (JsonMerge) m62885a(annotated, JsonMerge.class);
        if (jsonMerge == null) {
            return null;
        }
        return jsonMerge.value().m61840a();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: y0 */
    public JavaType mo62930y0(MapperConfig mapperConfig, Annotated annotated, JavaType javaType) throws JsonMappingException {
        JavaType javaTypeMo63119X;
        JavaType javaTypeMo63119X2;
        TypeFactory typeFactoryM63496B = mapperConfig.m63496B();
        JsonSerialize jsonSerialize = (JsonSerialize) m62885a(annotated, JsonSerialize.class);
        Class<?> clsM64597A0 = jsonSerialize == null ? null : m64597A0(jsonSerialize.m63415as());
        if (clsM64597A0 != null) {
            if (javaType.m63096A(clsM64597A0)) {
                javaType = javaType.mo63119X();
            } else {
                Class<?> clsM63133s = javaType.m63133s();
                try {
                    if (clsM64597A0.isAssignableFrom(clsM63133s)) {
                        javaType = typeFactoryM63496B.m65420D(javaType, clsM64597A0);
                    } else if (clsM63133s.isAssignableFrom(clsM64597A0)) {
                        javaType = typeFactoryM63496B.m65424H(javaType, clsM64597A0);
                    } else {
                        if (!m64595N0(clsM63133s, clsM64597A0)) {
                            throw m64591G0(String.format("Cannot refine serialization type %s into %s; types not related", javaType, clsM64597A0.getName()));
                        }
                        javaType = javaType.mo63119X();
                    }
                } catch (IllegalArgumentException e3) {
                    throw m64592H0(e3, String.format("Failed to widen type %s with annotation (value %s), from '%s': %s", javaType, clsM64597A0.getName(), annotated.getName(), e3.getMessage()));
                }
            }
        }
        if (javaType.mo63107L()) {
            JavaType javaTypeMo63132r = javaType.mo63132r();
            Class<?> clsM64597A1 = jsonSerialize == null ? null : m64597A0(jsonSerialize.keyAs());
            if (clsM64597A1 != null) {
                if (javaTypeMo63132r.m63096A(clsM64597A1)) {
                    javaTypeMo63119X2 = javaTypeMo63132r.mo63119X();
                } else {
                    Class<?> clsM63133s2 = javaTypeMo63132r.m63133s();
                    try {
                        if (clsM64597A1.isAssignableFrom(clsM63133s2)) {
                            javaTypeMo63119X2 = typeFactoryM63496B.m65420D(javaTypeMo63132r, clsM64597A1);
                        } else if (clsM63133s2.isAssignableFrom(clsM64597A1)) {
                            javaTypeMo63119X2 = typeFactoryM63496B.m65424H(javaTypeMo63132r, clsM64597A1);
                        } else {
                            if (!m64595N0(clsM63133s2, clsM64597A1)) {
                                throw m64591G0(String.format("Cannot refine serialization key type %s into %s; types not related", javaTypeMo63132r, clsM64597A1.getName()));
                            }
                            javaTypeMo63119X2 = javaTypeMo63132r.mo63119X();
                        }
                    } catch (IllegalArgumentException e4) {
                        throw m64592H0(e4, String.format("Failed to widen key type of %s with concrete-type annotation (value %s), from '%s': %s", javaType, clsM64597A1.getName(), annotated.getName(), e4.getMessage()));
                    }
                }
                javaType = ((MapLikeType) javaType).mo65359f0(javaTypeMo63119X2);
            }
        }
        JavaType javaTypeMo63127m = javaType.mo63127m();
        if (javaTypeMo63127m == null) {
            return javaType;
        }
        Class<?> clsM64597A2 = jsonSerialize != null ? m64597A0(jsonSerialize.contentAs()) : null;
        if (clsM64597A2 == null) {
            return javaType;
        }
        if (javaTypeMo63127m.m63096A(clsM64597A2)) {
            javaTypeMo63119X = javaTypeMo63127m.mo63119X();
        } else {
            Class<?> clsM63133s3 = javaTypeMo63127m.m63133s();
            try {
                if (clsM64597A2.isAssignableFrom(clsM63133s3)) {
                    javaTypeMo63119X = typeFactoryM63496B.m65420D(javaTypeMo63127m, clsM64597A2);
                } else if (clsM63133s3.isAssignableFrom(clsM64597A2)) {
                    javaTypeMo63119X = typeFactoryM63496B.m65424H(javaTypeMo63127m, clsM64597A2);
                } else {
                    if (!m64595N0(clsM63133s3, clsM64597A2)) {
                        throw m64591G0(String.format("Cannot refine serialization content type %s into %s; types not related", javaTypeMo63127m, clsM64597A2.getName()));
                    }
                    javaTypeMo63119X = javaTypeMo63127m.mo63119X();
                }
            } catch (IllegalArgumentException e5) {
                throw m64592H0(e5, String.format("Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from '%s': %s", javaType, clsM64597A2.getName(), annotated.getName(), e5.getMessage()));
            }
        }
        return javaType.mo63115T(javaTypeMo63119X);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: z */
    public PropertyName mo62931z(Annotated annotated) {
        boolean z2;
        JsonSetter jsonSetter = (JsonSetter) m62885a(annotated, JsonSetter.class);
        if (jsonSetter != null) {
            String strValue = jsonSetter.value();
            if (!strValue.isEmpty()) {
                return PropertyName.m63329a(strValue);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        JsonProperty jsonProperty = (JsonProperty) m62885a(annotated, JsonProperty.class);
        if (jsonProperty != null) {
            String strNamespace = jsonProperty.namespace();
            return PropertyName.m63330b(jsonProperty.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
        }
        if (z2 || m62889c(annotated, f70913f)) {
            return PropertyName.f70171f;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: z0 */
    public AnnotatedMethod mo62932z0(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, AnnotatedMethod annotatedMethod2) {
        Class clsMo64460y = annotatedMethod.mo64460y(0);
        Class clsMo64460y2 = annotatedMethod2.mo64460y(0);
        if (clsMo64460y.isPrimitive()) {
            if (clsMo64460y2.isPrimitive()) {
                return null;
            }
            return annotatedMethod;
        }
        if (clsMo64460y2.isPrimitive()) {
            return annotatedMethod2;
        }
        if (clsMo64460y == String.class) {
            if (clsMo64460y2 != String.class) {
                return annotatedMethod;
            }
        } else if (clsMo64460y2 == String.class) {
            return annotatedMethod2;
        }
        return null;
    }
}
