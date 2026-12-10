package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.Base64Variants;
import com.fasterxml.jackson.core.FormatSchema;
import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.core.Versioned;
import com.fasterxml.jackson.core.p195io.SegmentedStringWriter;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.cfg.BaseSettings;
import com.fasterxml.jackson.databind.cfg.CoercionConfigs;
import com.fasterxml.jackson.databind.cfg.ConfigOverrides;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.deser.BeanDeserializerFactory;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.deser.DefaultDeserializationContext;
import com.fasterxml.jackson.databind.deser.DeserializerFactory;
import com.fasterxml.jackson.databind.deser.Deserializers;
import com.fasterxml.jackson.databind.deser.KeyDeserializers;
import com.fasterxml.jackson.databind.deser.ValueInstantiators;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.introspect.BasicClassIntrospector;
import com.fasterxml.jackson.databind.introspect.ClassIntrospector;
import com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy;
import com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector;
import com.fasterxml.jackson.databind.introspect.SimpleMixInResolver;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import com.fasterxml.jackson.databind.jsontype.SubtypeResolver;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver;
import com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.POJONode;
import com.fasterxml.jackson.databind.node.TreeTraversingParser;
import com.fasterxml.jackson.databind.ser.BeanSerializerFactory;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import com.fasterxml.jackson.databind.ser.DefaultSerializerProvider;
import com.fasterxml.jackson.databind.ser.SerializerFactory;
import com.fasterxml.jackson.databind.ser.Serializers;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.RootNameLookup;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.Writer;
import java.lang.reflect.Type;
import java.security.PrivilegedAction;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ObjectMapper extends ObjectCodec implements Versioned, Serializable {

    /* JADX INFO: renamed from: q */
    protected static final AnnotationIntrospector f70102q;

    /* JADX INFO: renamed from: r */
    protected static final BaseSettings f70103r;

    /* JADX INFO: renamed from: b */
    protected final JsonFactory f70104b;

    /* JADX INFO: renamed from: c */
    protected TypeFactory f70105c;

    /* JADX INFO: renamed from: d */
    protected InjectableValues f70106d;

    /* JADX INFO: renamed from: f */
    protected SubtypeResolver f70107f;

    /* JADX INFO: renamed from: g */
    protected final ConfigOverrides f70108g;

    /* JADX INFO: renamed from: h */
    protected final CoercionConfigs f70109h;

    /* JADX INFO: renamed from: i */
    protected SimpleMixInResolver f70110i;

    /* JADX INFO: renamed from: j */
    protected SerializationConfig f70111j;

    /* JADX INFO: renamed from: k */
    protected DefaultSerializerProvider f70112k;

    /* JADX INFO: renamed from: l */
    protected SerializerFactory f70113l;

    /* JADX INFO: renamed from: m */
    protected DeserializationConfig f70114m;

    /* JADX INFO: renamed from: n */
    protected DefaultDeserializationContext f70115n;

    /* JADX INFO: renamed from: o */
    protected Set f70116o;

    /* JADX INFO: renamed from: p */
    protected final ConcurrentHashMap f70117p;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ObjectMapper$2 */
    /* JADX INFO: loaded from: classes14.dex */
    final class C94832 implements PrivilegedAction<ServiceLoader<Object>> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ClassLoader f70119a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Class f70120b;

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServiceLoader run() {
            ClassLoader classLoader = this.f70119a;
            return classLoader == null ? ServiceLoader.load(this.f70120b) : ServiceLoader.load(this.f70120b, classLoader);
        }
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ObjectMapper$3 */
    static /* synthetic */ class C94843 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70121a;

        static {
            int[] iArr = new int[DefaultTyping.values().length];
            f70121a = iArr;
            try {
                iArr[DefaultTyping.NON_CONCRETE_AND_ARRAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70121a[DefaultTyping.OBJECT_AND_NON_CONCRETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70121a[DefaultTyping.NON_FINAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70121a[DefaultTyping.EVERYTHING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70121a[DefaultTyping.JAVA_LANG_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class DefaultTypeResolverBuilder extends StdTypeResolverBuilder implements Serializable {

        /* JADX INFO: renamed from: i */
        protected final DefaultTyping f70122i;

        /* JADX INFO: renamed from: j */
        protected final PolymorphicTypeValidator f70123j;

        protected DefaultTypeResolverBuilder(DefaultTypeResolverBuilder defaultTypeResolverBuilder, Class cls) {
            super(defaultTypeResolverBuilder, cls);
            this.f70122i = defaultTypeResolverBuilder.f70122i;
            this.f70123j = defaultTypeResolverBuilder.f70123j;
        }

        @Override // com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder, com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
        /* JADX INFO: renamed from: b */
        public TypeDeserializer mo63267b(DeserializationConfig deserializationConfig, JavaType javaType, Collection collection) {
            if (m63272y(javaType)) {
                return super.mo63267b(deserializationConfig, javaType, collection);
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder, com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder
        /* JADX INFO: renamed from: f */
        public TypeSerializer mo63268f(SerializationConfig serializationConfig, JavaType javaType, Collection collection) {
            if (m63272y(javaType)) {
                return super.mo63268f(serializationConfig, javaType, collection);
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder
        /* JADX INFO: renamed from: t */
        public PolymorphicTypeValidator mo63270t(MapperConfig mapperConfig) {
            return this.f70123j;
        }

        /* JADX INFO: renamed from: y */
        public boolean m63272y(JavaType javaType) {
            if (javaType.m63108M()) {
                return false;
            }
            int i3 = C94843.f70121a[this.f70122i.ordinal()];
            if (i3 == 1) {
                while (javaType.mo63098C()) {
                    javaType = javaType.mo63127m();
                }
            } else if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        return javaType.m63106K();
                    }
                    return true;
                }
                while (javaType.mo63098C()) {
                    javaType = javaType.mo63127m();
                }
                while (javaType.mo62772c()) {
                    javaType = javaType.mo62771b();
                }
                return (javaType.m63104I() || TreeNode.class.isAssignableFrom(javaType.m63133s())) ? false : true;
            }
            while (javaType.mo62772c()) {
                javaType = javaType.mo62771b();
            }
            return javaType.m63106K() || !(javaType.mo63100E() || TreeNode.class.isAssignableFrom(javaType.m63133s()));
        }

        @Override // com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DefaultTypeResolverBuilder mo63271x(Class cls) {
            if (this.f71068g == cls) {
                return this;
            }
            ClassUtil.m65535n0(DefaultTypeResolverBuilder.class, this, "withDefaultImpl");
            return new DefaultTypeResolverBuilder(this, cls);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public enum DefaultTyping {
        JAVA_LANG_OBJECT,
        OBJECT_AND_NON_CONCRETE,
        NON_CONCRETE_AND_ARRAYS,
        NON_FINAL,
        EVERYTHING
    }

    static {
        JacksonAnnotationIntrospector jacksonAnnotationIntrospector = new JacksonAnnotationIntrospector();
        f70102q = jacksonAnnotationIntrospector;
        f70103r = new BaseSettings(null, jacksonAnnotationIntrospector, null, TypeFactory.m65409L(), null, StdDateFormat.f71581o, null, Locale.getDefault(), null, Base64Variants.m61865a(), LaissezFaireSubTypeValidator.f71060b, new DefaultAccessorNamingStrategy.Provider());
    }

    public ObjectMapper() {
        this(null, null, null);
    }

    public ObjectMapper(JsonFactory jsonFactory) {
        this(jsonFactory, null, null);
    }

    public ObjectMapper(JsonFactory jsonFactory, DefaultSerializerProvider defaultSerializerProvider, DefaultDeserializationContext defaultDeserializationContext) {
        this.f70117p = new ConcurrentHashMap(64, 0.6f, 2);
        if (jsonFactory == null) {
            this.f70104b = new MappingJsonFactory(this);
        } else {
            this.f70104b = jsonFactory;
            if (jsonFactory.mo61893w() == null) {
                jsonFactory.m61896z(this);
            }
        }
        this.f70107f = new StdSubtypeResolver();
        RootNameLookup rootNameLookup = new RootNameLookup();
        this.f70105c = TypeFactory.m65409L();
        SimpleMixInResolver simpleMixInResolver = new SimpleMixInResolver(null);
        this.f70110i = simpleMixInResolver;
        BaseSettings baseSettingsM63430q = f70103r.m63430q(m63217B());
        ConfigOverrides configOverrides = new ConfigOverrides();
        this.f70108g = configOverrides;
        CoercionConfigs coercionConfigs = new CoercionConfigs();
        this.f70109h = coercionConfigs;
        this.f70111j = new SerializationConfig(baseSettingsM63430q, this.f70107f, simpleMixInResolver, rootNameLookup, configOverrides);
        this.f70114m = new DeserializationConfig(baseSettingsM63430q, this.f70107f, simpleMixInResolver, rootNameLookup, configOverrides, coercionConfigs);
        boolean zM61895y = this.f70104b.m61895y();
        SerializationConfig serializationConfig = this.f70111j;
        MapperFeature mapperFeature = MapperFeature.SORT_PROPERTIES_ALPHABETICALLY;
        if (serializationConfig.m63500F(mapperFeature) ^ zM61895y) {
            m63261v(mapperFeature, zM61895y);
        }
        this.f70112k = defaultSerializerProvider == null ? new DefaultSerializerProvider.Impl() : defaultSerializerProvider;
        this.f70115n = defaultDeserializationContext == null ? new DefaultDeserializationContext.Impl(BeanDeserializerFactory.f70433m) : defaultDeserializationContext;
        this.f70113l = BeanSerializerFactory.f71213f;
    }

    /* JADX INFO: renamed from: q */
    private final void m63214q(JsonGenerator jsonGenerator, Object obj, SerializationConfig serializationConfig) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            m63256o(serializationConfig).m65047G0(jsonGenerator, obj);
            try {
                closeable.close();
                jsonGenerator.close();
            } catch (Exception e3) {
                e = e3;
                closeable = null;
                ClassUtil.m65526j(jsonGenerator, closeable, e);
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m63215r(JsonGenerator jsonGenerator, Object obj, SerializationConfig serializationConfig) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            m63256o(serializationConfig).m65047G0(jsonGenerator, obj);
            if (serializationConfig.m63354l0(SerializationFeature.FLUSH_AFTER_WRITE_VALUE)) {
                jsonGenerator.flush();
            }
            closeable.close();
        } catch (Exception e3) {
            ClassUtil.m65526j(null, closeable, e3);
        }
    }

    /* JADX INFO: renamed from: A */
    public JsonGenerator m63216A(Writer writer) {
        m63245d("w", writer);
        JsonGenerator jsonGeneratorM61889s = this.f70104b.m61889s(writer);
        this.f70111j.m63352j0(jsonGeneratorM61889s);
        return jsonGeneratorM61889s;
    }

    /* JADX INFO: renamed from: B */
    protected ClassIntrospector m63217B() {
        return new BasicClassIntrospector();
    }

    /* JADX INFO: renamed from: C */
    public ObjectMapper m63218C(DeserializationFeature deserializationFeature) {
        this.f70114m = this.f70114m.m63009u0(deserializationFeature);
        return this;
    }

    /* JADX INFO: renamed from: D */
    public DeserializationConfig m63219D() {
        return this.f70114m;
    }

    /* JADX INFO: renamed from: E */
    public JsonNodeFactory m63220E() {
        return this.f70114m.m63000l0();
    }

    /* JADX INFO: renamed from: F */
    public SerializationConfig m63221F() {
        return this.f70111j;
    }

    /* JADX INFO: renamed from: G */
    public SubtypeResolver m63222G() {
        return this.f70107f;
    }

    /* JADX INFO: renamed from: H */
    public TypeFactory m63223H() {
        return this.f70105c;
    }

    /* JADX INFO: renamed from: I */
    public boolean m63224I(DeserializationFeature deserializationFeature) {
        return this.f70114m.m63007s0(deserializationFeature);
    }

    /* JADX INFO: renamed from: J */
    public boolean m63225J(MapperFeature mapperFeature) {
        return this.f70111j.m63500F(mapperFeature);
    }

    /* JADX INFO: renamed from: K */
    public JsonNode m63226K(String str) throws JsonProcessingException {
        m63245d("content", str);
        try {
            return m63254m(this.f70104b.m61892v(str));
        } catch (JsonProcessingException e3) {
            throw e3;
        } catch (IOException e4) {
            throw JsonMappingException.m63146o(e4);
        }
    }

    /* JADX INFO: renamed from: L */
    public Object m63227L(JsonParser jsonParser, Class cls) {
        m63245d(TtmlNode.TAG_P, jsonParser);
        return m63255n(m63219D(), jsonParser, this.f70105c.m65427K(cls));
    }

    /* JADX INFO: renamed from: M */
    public Object m63228M(InputStream inputStream, Class cls) {
        m63245d("src", inputStream);
        return m63253k(this.f70104b.m61890t(inputStream), this.f70105c.m65427K(cls));
    }

    /* JADX INFO: renamed from: N */
    public Object m63229N(String str, TypeReference typeReference) {
        m63245d("content", str);
        return m63230O(str, this.f70105c.m65426J(typeReference));
    }

    /* JADX INFO: renamed from: O */
    public Object m63230O(String str, JavaType javaType) throws JsonProcessingException {
        m63245d("content", str);
        try {
            return m63253k(this.f70104b.m61892v(str), javaType);
        } catch (JsonProcessingException e3) {
            throw e3;
        } catch (IOException e4) {
            throw JsonMappingException.m63146o(e4);
        }
    }

    /* JADX INFO: renamed from: P */
    public Object m63231P(String str, Class cls) {
        m63245d("content", str);
        return m63230O(str, this.f70105c.m65427K(cls));
    }

    /* JADX INFO: renamed from: Q */
    public ObjectReader m63232Q(JavaType javaType) {
        return m63250g(m63219D(), javaType, null, null, this.f70106d);
    }

    /* JADX INFO: renamed from: R */
    public ObjectReader m63233R(Class cls) {
        return m63250g(m63219D(), this.f70105c.m65427K(cls), null, null, this.f70106d);
    }

    /* JADX INFO: renamed from: S */
    public ObjectMapper m63234S(Module module) {
        Object objMo63196c;
        m63245d("module", module);
        if (module.mo63195b() == null) {
            throw new IllegalArgumentException("Module without defined name");
        }
        if (module.mo63198e() == null) {
            throw new IllegalArgumentException("Module without defined version");
        }
        Iterator it = module.m63194a().iterator();
        while (it.hasNext()) {
            m63234S((Module) it.next());
        }
        if (m63225J(MapperFeature.IGNORE_DUPLICATE_MODULE_REGISTRATIONS) && (objMo63196c = module.mo63196c()) != null) {
            if (this.f70116o == null) {
                this.f70116o = new LinkedHashSet();
            }
            if (!this.f70116o.add(objMo63196c)) {
                return this;
            }
        }
        module.mo63197d(new Module.SetupContext() { // from class: com.fasterxml.jackson.databind.ObjectMapper.1
            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: a */
            public void mo63199a(AbstractTypeResolver abstractTypeResolver) {
                DeserializerFactory deserializerFactoryMo63607p = ObjectMapper.this.f70115n.f70001c.mo63607p(abstractTypeResolver);
                ObjectMapper objectMapper = ObjectMapper.this;
                objectMapper.f70115n = objectMapper.f70115n.mo63788f1(deserializerFactoryMo63607p);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: b */
            public void mo63200b(Serializers serializers) {
                ObjectMapper objectMapper = ObjectMapper.this;
                objectMapper.f70113l = objectMapper.f70113l.mo64943f(serializers);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: c */
            public void mo63201c(Deserializers deserializers) {
                DeserializerFactory deserializerFactoryMo63608q = ObjectMapper.this.f70115n.f70001c.mo63608q(deserializers);
                ObjectMapper objectMapper = ObjectMapper.this;
                objectMapper.f70115n = objectMapper.f70115n.mo63788f1(deserializerFactoryMo63608q);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: d */
            public void mo63202d(ValueInstantiators valueInstantiators) {
                DeserializerFactory deserializerFactoryMo63611t = ObjectMapper.this.f70115n.f70001c.mo63611t(valueInstantiators);
                ObjectMapper objectMapper = ObjectMapper.this;
                objectMapper.f70115n = objectMapper.f70115n.mo63788f1(deserializerFactoryMo63611t);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: e */
            public void mo63203e(AnnotationIntrospector annotationIntrospector) {
                ObjectMapper objectMapper = ObjectMapper.this;
                objectMapper.f70114m = (DeserializationConfig) objectMapper.f70114m.m63543b0(annotationIntrospector);
                ObjectMapper objectMapper2 = ObjectMapper.this;
                objectMapper2.f70111j = (SerializationConfig) objectMapper2.f70111j.m63543b0(annotationIntrospector);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: f */
            public boolean mo63204f(MapperFeature mapperFeature) {
                return ObjectMapper.this.m63225J(mapperFeature);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: g */
            public void mo63205g(KeyDeserializers keyDeserializers) {
                DeserializerFactory deserializerFactoryMo63609r = ObjectMapper.this.f70115n.f70001c.mo63609r(keyDeserializers);
                ObjectMapper objectMapper = ObjectMapper.this;
                objectMapper.f70115n = objectMapper.f70115n.mo63788f1(deserializerFactoryMo63609r);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: h */
            public void mo63206h(NamedType... namedTypeArr) {
                ObjectMapper.this.m63235T(namedTypeArr);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: i */
            public void mo63207i(Serializers serializers) {
                ObjectMapper objectMapper = ObjectMapper.this;
                objectMapper.f70113l = objectMapper.f70113l.mo64942e(serializers);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: j */
            public void mo63208j(AnnotationIntrospector annotationIntrospector) {
                ObjectMapper objectMapper = ObjectMapper.this;
                objectMapper.f70114m = (DeserializationConfig) objectMapper.f70114m.m63542a0(annotationIntrospector);
                ObjectMapper objectMapper2 = ObjectMapper.this;
                objectMapper2.f70111j = (SerializationConfig) objectMapper2.f70111j.m63542a0(annotationIntrospector);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: k */
            public boolean mo63209k(DeserializationFeature deserializationFeature) {
                return ObjectMapper.this.m63224I(deserializationFeature);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: l */
            public void mo63210l(Class cls, Class cls2) {
                ObjectMapper.this.m63259t(cls, cls2);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: m */
            public void mo63211m(BeanSerializerModifier beanSerializerModifier) {
                ObjectMapper objectMapper = ObjectMapper.this;
                objectMapper.f70113l = objectMapper.f70113l.mo64944g(beanSerializerModifier);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: n */
            public void mo63212n(BeanDeserializerModifier beanDeserializerModifier) {
                DeserializerFactory deserializerFactoryMo63610s = ObjectMapper.this.f70115n.f70001c.mo63610s(beanDeserializerModifier);
                ObjectMapper objectMapper = ObjectMapper.this;
                objectMapper.f70115n = objectMapper.f70115n.mo63788f1(deserializerFactoryMo63610s);
            }

            @Override // com.fasterxml.jackson.databind.Module.SetupContext
            /* JADX INFO: renamed from: o */
            public void mo63213o(PropertyNamingStrategy propertyNamingStrategy) {
                ObjectMapper.this.m63239X(propertyNamingStrategy);
            }
        });
        return this;
    }

    /* JADX INFO: renamed from: T */
    public void m63235T(NamedType... namedTypeArr) {
        m63222G().mo64779g(namedTypeArr);
    }

    /* JADX INFO: renamed from: U */
    public ObjectMapper m63236U(AnnotationIntrospector annotationIntrospector) {
        this.f70111j = (SerializationConfig) this.f70111j.m63538X(annotationIntrospector);
        this.f70114m = (DeserializationConfig) this.f70114m.m63538X(annotationIntrospector);
        return this;
    }

    /* JADX INFO: renamed from: V */
    public ObjectMapper m63237V(JsonInclude.Value value) {
        this.f70108g.m63453g(value);
        return this;
    }

    /* JADX INFO: renamed from: W */
    public ObjectMapper m63238W(JsonInclude.Value value) {
        return m63237V(value);
    }

    /* JADX INFO: renamed from: X */
    public ObjectMapper m63239X(PropertyNamingStrategy propertyNamingStrategy) {
        this.f70111j = (SerializationConfig) this.f70111j.m63539Y(propertyNamingStrategy);
        this.f70114m = (DeserializationConfig) this.f70114m.m63539Y(propertyNamingStrategy);
        return this;
    }

    /* JADX INFO: renamed from: Y */
    public ObjectMapper m63240Y(JsonInclude.Include include) {
        m63238W(JsonInclude.Value.m61794a(include, include));
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public ObjectMapper m63241Z(PropertyAccessor propertyAccessor, JsonAutoDetect.Visibility visibility) {
        this.f70108g.m63454i(this.f70108g.m63452f().mo64727e(propertyAccessor, visibility));
        return this;
    }

    @Override // com.fasterxml.jackson.core.ObjectCodec
    /* JADX INFO: renamed from: a */
    public TreeNode mo62076a(JsonParser jsonParser) {
        m63245d(TtmlNode.TAG_P, jsonParser);
        DeserializationConfig deserializationConfigM63219D = m63219D();
        if (jsonParser.mo62014i() == null && jsonParser.mo62019j1() == null) {
            return null;
        }
        JsonNode jsonNode = (JsonNode) m63255n(deserializationConfigM63219D, jsonParser, m63263x(JsonNode.class));
        return jsonNode == null ? m63220E().m64891e() : jsonNode;
    }

    /* JADX INFO: renamed from: a0 */
    public JsonParser m63242a0(TreeNode treeNode) {
        m63245d(C13832nb.f102296q, treeNode);
        return new TreeTraversingParser((JsonNode) treeNode, this);
    }

    @Override // com.fasterxml.jackson.core.ObjectCodec
    /* JADX INFO: renamed from: b */
    public Object mo62077b(TreeNode treeNode, Class cls) throws JsonProcessingException {
        Object objM64916E;
        if (treeNode == null) {
            return null;
        }
        try {
            if (TreeNode.class.isAssignableFrom(cls) && cls.isAssignableFrom(treeNode.getClass())) {
                return treeNode;
            }
            return (treeNode.mo62097d() == JsonToken.VALUE_EMBEDDED_OBJECT && (treeNode instanceof POJONode) && ((objM64916E = ((POJONode) treeNode).m64916E()) == null || cls.isInstance(objM64916E))) ? objM64916E : m63227L(m63242a0(treeNode), cls);
        } catch (JsonProcessingException e3) {
            throw e3;
        } catch (IOException e4) {
            throw new IllegalArgumentException(e4.getMessage(), e4);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m63243b0(OutputStream outputStream, Object obj) throws IOException {
        m63258s(m63265z(outputStream, JsonEncoding.UTF8), obj);
    }

    @Override // com.fasterxml.jackson.core.ObjectCodec
    /* JADX INFO: renamed from: c */
    public void mo62078c(JsonGenerator jsonGenerator, Object obj) throws IOException {
        m63245d("g", jsonGenerator);
        SerializationConfig serializationConfigM63221F = m63221F();
        if (serializationConfigM63221F.m63354l0(SerializationFeature.INDENT_OUTPUT) && jsonGenerator.mo61957q() == null) {
            jsonGenerator.mo61911J(serializationConfigM63221F.m63349f0());
        }
        if (serializationConfigM63221F.m63354l0(SerializationFeature.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            m63215r(jsonGenerator, obj, serializationConfigM63221F);
            return;
        }
        m63256o(serializationConfigM63221F).m65047G0(jsonGenerator, obj);
        if (serializationConfigM63221F.m63354l0(SerializationFeature.FLUSH_AFTER_WRITE_VALUE)) {
            jsonGenerator.flush();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public String m63244c0(Object obj) throws JsonProcessingException {
        SegmentedStringWriter segmentedStringWriter = new SegmentedStringWriter(this.f70104b.m61885o());
        try {
            m63258s(m63216A(segmentedStringWriter), obj);
            return segmentedStringWriter.m62328a();
        } catch (JsonProcessingException e3) {
            throw e3;
        } catch (IOException e4) {
            throw JsonMappingException.m63146o(e4);
        }
    }

    /* JADX INFO: renamed from: d */
    protected final void m63245d(String str, Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("argument \"%s\" is null", str));
        }
    }

    /* JADX INFO: renamed from: d0 */
    public ObjectWriter m63246d0() {
        return m63251i(m63221F());
    }

    /* JADX INFO: renamed from: e */
    protected JsonDeserializer m63247e(DeserializationContext deserializationContext, JavaType javaType) {
        JsonDeserializer jsonDeserializer = (JsonDeserializer) this.f70117p.get(javaType);
        if (jsonDeserializer != null) {
            return jsonDeserializer;
        }
        JsonDeserializer jsonDeserializerM63039O = deserializationContext.m63039O(javaType);
        if (jsonDeserializerM63039O != null) {
            this.f70117p.put(javaType, jsonDeserializerM63039O);
            return jsonDeserializerM63039O;
        }
        return (JsonDeserializer) deserializationContext.mo62987r(javaType, "Cannot find a deserializer for type " + javaType);
    }

    /* JADX INFO: renamed from: e0 */
    public ObjectWriter m63248e0(JavaType javaType) {
        return m63252j(m63221F(), javaType, null);
    }

    /* JADX INFO: renamed from: f */
    protected JsonToken m63249f(JsonParser jsonParser, JavaType javaType) throws MismatchedInputException {
        this.f70114m.m63002n0(jsonParser);
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == null && (jsonTokenMo62014i = jsonParser.mo62019j1()) == null) {
            throw MismatchedInputException.m64368v(jsonParser, javaType, "No content to map due to end-of-input");
        }
        return jsonTokenMo62014i;
    }

    /* JADX INFO: renamed from: g */
    protected ObjectReader m63250g(DeserializationConfig deserializationConfig, JavaType javaType, Object obj, FormatSchema formatSchema, InjectableValues injectableValues) {
        return new ObjectReader(this, deserializationConfig, javaType, obj, formatSchema, injectableValues);
    }

    /* JADX INFO: renamed from: i */
    protected ObjectWriter m63251i(SerializationConfig serializationConfig) {
        return new ObjectWriter(this, serializationConfig);
    }

    /* JADX INFO: renamed from: j */
    protected ObjectWriter m63252j(SerializationConfig serializationConfig, JavaType javaType, PrettyPrinter prettyPrinter) {
        return new ObjectWriter(this, serializationConfig, javaType, prettyPrinter);
    }

    /* JADX INFO: renamed from: k */
    protected Object m63253k(JsonParser jsonParser, JavaType javaType) {
        Object objM63786d1;
        try {
            DeserializationConfig deserializationConfigM63219D = m63219D();
            DefaultDeserializationContext defaultDeserializationContextM63264y = m63264y(jsonParser, deserializationConfigM63219D);
            JsonToken jsonTokenM63249f = m63249f(jsonParser, javaType);
            if (jsonTokenM63249f == JsonToken.VALUE_NULL) {
                objM63786d1 = m63247e(defaultDeserializationContextM63264y, javaType).getNullValue(defaultDeserializationContextM63264y);
            } else if (jsonTokenM63249f == JsonToken.END_ARRAY || jsonTokenM63249f == JsonToken.END_OBJECT) {
                objM63786d1 = null;
            } else {
                objM63786d1 = defaultDeserializationContextM63264y.m63786d1(jsonParser, javaType, m63247e(defaultDeserializationContextM63264y, javaType), null);
                defaultDeserializationContextM63264y.m63782Z0();
            }
            if (deserializationConfigM63219D.m63007s0(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)) {
                m63257p(jsonParser, defaultDeserializationContextM63264y, javaType);
            }
            if (jsonParser != null) {
                jsonParser.close();
            }
            return objM63786d1;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (jsonParser != null) {
                    try {
                        jsonParser.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    protected JsonNode m63254m(JsonParser jsonParser) {
        try {
            JavaType javaTypeM63263x = m63263x(JsonNode.class);
            DeserializationConfig deserializationConfigM63219D = m63219D();
            deserializationConfigM63219D.m63002n0(jsonParser);
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i == null && (jsonTokenMo62014i = jsonParser.mo62019j1()) == null) {
                JsonNode jsonNodeM64890d = deserializationConfigM63219D.m63000l0().m64890d();
                jsonParser.close();
                return jsonNodeM64890d;
            }
            DefaultDeserializationContext defaultDeserializationContextM63264y = m63264y(jsonParser, deserializationConfigM63219D);
            JsonNode jsonNodeM64891e = jsonTokenMo62014i == JsonToken.VALUE_NULL ? deserializationConfigM63219D.m63000l0().m64891e() : (JsonNode) defaultDeserializationContextM63264y.m63786d1(jsonParser, javaTypeM63263x, m63247e(defaultDeserializationContextM63264y, javaTypeM63263x), null);
            if (deserializationConfigM63219D.m63007s0(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)) {
                m63257p(jsonParser, defaultDeserializationContextM63264y, javaTypeM63263x);
            }
            jsonParser.close();
            return jsonNodeM64891e;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (jsonParser != null) {
                    try {
                        jsonParser.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    protected Object m63255n(DeserializationConfig deserializationConfig, JsonParser jsonParser, JavaType javaType) throws JsonMappingException {
        Object objM63786d1;
        JsonToken jsonTokenM63249f = m63249f(jsonParser, javaType);
        DefaultDeserializationContext defaultDeserializationContextM63264y = m63264y(jsonParser, deserializationConfig);
        if (jsonTokenM63249f == JsonToken.VALUE_NULL) {
            objM63786d1 = m63247e(defaultDeserializationContextM63264y, javaType).getNullValue(defaultDeserializationContextM63264y);
        } else {
            objM63786d1 = (jsonTokenM63249f == JsonToken.END_ARRAY || jsonTokenM63249f == JsonToken.END_OBJECT) ? null : defaultDeserializationContextM63264y.m63786d1(jsonParser, javaType, m63247e(defaultDeserializationContextM63264y, javaType), null);
        }
        jsonParser.mo62010g();
        if (deserializationConfig.m63007s0(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)) {
            m63257p(jsonParser, defaultDeserializationContextM63264y, javaType);
        }
        return objM63786d1;
    }

    /* JADX INFO: renamed from: o */
    protected DefaultSerializerProvider m63256o(SerializationConfig serializationConfig) {
        return this.f70112k.mo65045E0(serializationConfig, this.f70113l);
    }

    /* JADX INFO: renamed from: p */
    protected final void m63257p(JsonParser jsonParser, DeserializationContext deserializationContext, JavaType javaType) throws MismatchedInputException {
        JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
        if (jsonTokenMo62019j1 != null) {
            deserializationContext.m63036M0(ClassUtil.m65515d0(javaType), jsonParser, jsonTokenMo62019j1);
        }
    }

    /* JADX INFO: renamed from: s */
    protected final void m63258s(JsonGenerator jsonGenerator, Object obj) throws IOException {
        SerializationConfig serializationConfigM63221F = m63221F();
        if (serializationConfigM63221F.m63354l0(SerializationFeature.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            m63214q(jsonGenerator, obj, serializationConfigM63221F);
            return;
        }
        try {
            m63256o(serializationConfigM63221F).m65047G0(jsonGenerator, obj);
            jsonGenerator.close();
        } catch (Exception e3) {
            ClassUtil.m65528k(jsonGenerator, e3);
        }
    }

    /* JADX INFO: renamed from: t */
    public ObjectMapper m63259t(Class cls, Class cls2) {
        this.f70110i.m64720b(cls, cls2);
        return this;
    }

    /* JADX INFO: renamed from: u */
    public ObjectMapper m63260u(DeserializationFeature deserializationFeature, boolean z2) {
        this.f70114m = z2 ? this.f70114m.m63009u0(deserializationFeature) : this.f70114m.m63010v0(deserializationFeature);
        return this;
    }

    /* JADX INFO: renamed from: v */
    public ObjectMapper m63261v(MapperFeature mapperFeature, boolean z2) {
        this.f70111j = (SerializationConfig) (z2 ? this.f70111j.m63540Z(mapperFeature) : this.f70111j.m63544c0(mapperFeature));
        this.f70114m = (DeserializationConfig) (z2 ? this.f70114m.m63540Z(mapperFeature) : this.f70114m.m63544c0(mapperFeature));
        return this;
    }

    /* JADX INFO: renamed from: w */
    public ObjectMapper m63262w(SerializationFeature serializationFeature, boolean z2) {
        this.f70111j = z2 ? this.f70111j.m63355m0(serializationFeature) : this.f70111j.m63356n0(serializationFeature);
        return this;
    }

    /* JADX INFO: renamed from: x */
    public JavaType m63263x(Type type) {
        m63245d("t", type);
        return this.f70105c.m65427K(type);
    }

    /* JADX INFO: renamed from: y */
    protected DefaultDeserializationContext m63264y(JsonParser jsonParser, DeserializationConfig deserializationConfig) {
        return this.f70115n.mo63784b1(deserializationConfig, jsonParser, this.f70106d);
    }

    /* JADX INFO: renamed from: z */
    public JsonGenerator m63265z(OutputStream outputStream, JsonEncoding jsonEncoding) {
        m63245d("out", outputStream);
        JsonGenerator jsonGeneratorM61888r = this.f70104b.m61888r(outputStream, jsonEncoding);
        this.f70111j.m63352j0(jsonGeneratorM61888r);
        return jsonGeneratorM61888r;
    }
}
