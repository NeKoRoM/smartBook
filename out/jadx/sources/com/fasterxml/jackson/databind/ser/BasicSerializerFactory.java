package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializable;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig;
import com.fasterxml.jackson.databind.ext.OptionalHandlerFactory;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.BasicBeanDescription;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.impl.IndexedListSerializer;
import com.fasterxml.jackson.databind.ser.impl.IndexedStringListSerializer;
import com.fasterxml.jackson.databind.ser.impl.IteratorSerializer;
import com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer;
import com.fasterxml.jackson.databind.ser.impl.StringArraySerializer;
import com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer;
import com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer;
import com.fasterxml.jackson.databind.ser.std.BooleanSerializer;
import com.fasterxml.jackson.databind.ser.std.ByteBufferSerializer;
import com.fasterxml.jackson.databind.ser.std.CalendarSerializer;
import com.fasterxml.jackson.databind.ser.std.CollectionSerializer;
import com.fasterxml.jackson.databind.ser.std.DateSerializer;
import com.fasterxml.jackson.databind.ser.std.EnumSerializer;
import com.fasterxml.jackson.databind.ser.std.EnumSetSerializer;
import com.fasterxml.jackson.databind.ser.std.InetAddressSerializer;
import com.fasterxml.jackson.databind.ser.std.InetSocketAddressSerializer;
import com.fasterxml.jackson.databind.ser.std.IterableSerializer;
import com.fasterxml.jackson.databind.ser.std.JsonValueSerializer;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers;
import com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer;
import com.fasterxml.jackson.databind.ser.std.SerializableSerializer;
import com.fasterxml.jackson.databind.ser.std.StdArraySerializers;
import com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer;
import com.fasterxml.jackson.databind.ser.std.StdJdkSerializers;
import com.fasterxml.jackson.databind.ser.std.StdKeySerializers;
import com.fasterxml.jackson.databind.ser.std.StringSerializer;
import com.fasterxml.jackson.databind.ser.std.TimeZoneSerializer;
import com.fasterxml.jackson.databind.ser.std.ToEmptyObjectSerializer;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.databind.ser.std.TokenBufferSerializer;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.BeanUtil;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BasicSerializerFactory extends SerializerFactory implements Serializable {

    /* JADX INFO: renamed from: c */
    protected static final HashMap f71181c;

    /* JADX INFO: renamed from: d */
    protected static final HashMap f71182d;

    /* JADX INFO: renamed from: b */
    protected final SerializerFactoryConfig f71183b;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1 */
    static /* synthetic */ class C95201 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71184a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f71185b;

        static {
            int[] iArr = new int[JsonInclude.Include.values().length];
            f71185b = iArr;
            try {
                iArr[JsonInclude.Include.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71185b[JsonInclude.Include.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71185b[JsonInclude.Include.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71185b[JsonInclude.Include.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71185b[JsonInclude.Include.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71185b[JsonInclude.Include.USE_DEFAULTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[JsonFormat.Shape.values().length];
            f71184a = iArr2;
            try {
                iArr2[JsonFormat.Shape.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f71184a[JsonFormat.Shape.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f71184a[JsonFormat.Shape.ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put(String.class.getName(), new StringSerializer());
        ToStringSerializer toStringSerializer = ToStringSerializer.f71406d;
        map2.put(StringBuffer.class.getName(), toStringSerializer);
        map2.put(StringBuilder.class.getName(), toStringSerializer);
        map2.put(Character.class.getName(), toStringSerializer);
        map2.put(Character.TYPE.getName(), toStringSerializer);
        NumberSerializers.m65247a(map2);
        map2.put(Boolean.TYPE.getName(), new BooleanSerializer(true));
        map2.put(Boolean.class.getName(), new BooleanSerializer(false));
        map2.put(BigInteger.class.getName(), new NumberSerializer(BigInteger.class));
        map2.put(BigDecimal.class.getName(), new NumberSerializer(BigDecimal.class));
        map2.put(Calendar.class.getName(), CalendarSerializer.f71318h);
        map2.put(Date.class.getName(), DateSerializer.f71319h);
        for (Map.Entry entry : StdJdkSerializers.m65300a()) {
            Object value = entry.getValue();
            if (value instanceof JsonSerializer) {
                map2.put(((Class) entry.getKey()).getName(), (JsonSerializer) value);
            } else {
                map.put(((Class) entry.getKey()).getName(), (Class) value);
            }
        }
        map.put(TokenBuffer.class.getName(), TokenBufferSerializer.class);
        f71181c = map2;
        f71182d = map;
    }

    protected BasicSerializerFactory(SerializerFactoryConfig serializerFactoryConfig) {
        this.f71183b = serializerFactoryConfig == null ? new SerializerFactoryConfig() : serializerFactoryConfig;
    }

    /* JADX INFO: renamed from: A */
    protected Converter m64926A(SerializerProvider serializerProvider, Annotated annotated) {
        Object objMo62881W = serializerProvider.m63383Z().mo62881W(annotated);
        if (objMo62881W == null) {
            return null;
        }
        return serializerProvider.m62981k(annotated, objMo62881W);
    }

    /* JADX INFO: renamed from: B */
    protected JsonSerializer m64927B(SerializerProvider serializerProvider, Annotated annotated, JsonSerializer jsonSerializer) {
        Converter converterM64926A = m64926A(serializerProvider, annotated);
        return converterM64926A == null ? jsonSerializer : new StdDelegatingSerializer(converterM64926A, converterM64926A.mo63985b(serializerProvider.mo62983n()), jsonSerializer);
    }

    /* JADX INFO: renamed from: C */
    protected Object m64928C(SerializationConfig serializationConfig, BeanDescription beanDescription) {
        return serializationConfig.m63508g().mo62916r(beanDescription.mo62959s());
    }

    /* JADX INFO: renamed from: D */
    protected JsonSerializer m64929D(SerializerProvider serializerProvider, JavaType javaType, BeanDescription beanDescription, boolean z2) {
        return OptionalHandlerFactory.f70798h.m64400c(serializerProvider.mo62982m(), javaType, beanDescription);
    }

    /* JADX INFO: renamed from: E */
    public JsonSerializer m64930E(SerializerProvider serializerProvider, ReferenceType referenceType, BeanDescription beanDescription, boolean z2) {
        JavaType javaTypeMo63127m = referenceType.mo63127m();
        TypeSerializer typeSerializerMo64941d = (TypeSerializer) javaTypeMo63127m.m63136v();
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        if (typeSerializerMo64941d == null) {
            typeSerializerMo64941d = mo64941d(serializationConfigMo62982m, javaTypeMo63127m);
        }
        TypeSerializer typeSerializer = typeSerializerMo64941d;
        JsonSerializer jsonSerializer = (JsonSerializer) javaTypeMo63127m.m63137w();
        Iterator it = mo64961z().iterator();
        while (it.hasNext()) {
            JsonSerializer jsonSerializerMo65071a = ((Serializers) it.next()).mo65071a(serializationConfigMo62982m, referenceType, beanDescription, typeSerializer, jsonSerializer);
            if (jsonSerializerMo65071a != null) {
                return jsonSerializerMo65071a;
            }
        }
        if (referenceType.m63111P(AtomicReference.class)) {
            return m64950o(serializerProvider, referenceType, beanDescription, z2, typeSerializer, jsonSerializer);
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    protected final JsonSerializer m64931F(SerializationConfig serializationConfig, JavaType javaType, BeanDescription beanDescription, boolean z2) {
        Class clsM63133s = javaType.m63133s();
        if (Iterator.class.isAssignableFrom(clsM63133s)) {
            JavaType[] javaTypeArrM65429N = serializationConfig.m63496B().m65429N(javaType, Iterator.class);
            return m64958w(serializationConfig, javaType, beanDescription, z2, (javaTypeArrM65429N == null || javaTypeArrM65429N.length != 1) ? TypeFactory.m65410R() : javaTypeArrM65429N[0]);
        }
        if (Iterable.class.isAssignableFrom(clsM63133s)) {
            JavaType[] javaTypeArrM65429N2 = serializationConfig.m63496B().m65429N(javaType, Iterable.class);
            return m64957v(serializationConfig, javaType, beanDescription, z2, (javaTypeArrM65429N2 == null || javaTypeArrM65429N2.length != 1) ? TypeFactory.m65410R() : javaTypeArrM65429N2[0]);
        }
        if (CharSequence.class.isAssignableFrom(clsM63133s)) {
            return ToStringSerializer.f71406d;
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    protected final JsonSerializer m64932G(SerializerProvider serializerProvider, JavaType javaType, BeanDescription beanDescription) {
        if (JsonSerializable.class.isAssignableFrom(javaType.m63133s())) {
            return SerializableSerializer.f71387d;
        }
        AnnotatedMember annotatedMemberMo62950j = beanDescription.mo62950j();
        if (annotatedMemberMo62950j == null) {
            return null;
        }
        if (serializerProvider.m63359B()) {
            ClassUtil.m65520g(annotatedMemberMo62950j.mo64451n(), serializerProvider.m63398p0(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        JavaType javaTypeMo64415e = annotatedMemberMo62950j.mo64415e();
        JsonSerializer jsonSerializerM64935J = m64935J(serializerProvider, annotatedMemberMo62950j);
        if (jsonSerializerM64935J == null) {
            jsonSerializerM64935J = (JsonSerializer) javaTypeMo64415e.m63137w();
        }
        TypeSerializer typeSerializerMo64941d = (TypeSerializer) javaTypeMo64415e.m63136v();
        if (typeSerializerMo64941d == null) {
            typeSerializerMo64941d = mo64941d(serializerProvider.mo62982m(), javaTypeMo64415e);
        }
        return new JsonValueSerializer(annotatedMemberMo62950j, typeSerializerMo64941d, jsonSerializerM64935J);
    }

    /* JADX INFO: renamed from: H */
    protected final JsonSerializer m64933H(JavaType javaType, SerializationConfig serializationConfig, BeanDescription beanDescription, boolean z2) {
        Class cls;
        String name = javaType.m63133s().getName();
        JsonSerializer jsonSerializer = (JsonSerializer) f71181c.get(name);
        return (jsonSerializer != null || (cls = (Class) f71182d.get(name)) == null) ? jsonSerializer : (JsonSerializer) ClassUtil.m65530l(cls, false);
    }

    /* JADX INFO: renamed from: I */
    protected final JsonSerializer m64934I(SerializerProvider serializerProvider, JavaType javaType, BeanDescription beanDescription, boolean z2) {
        if (javaType.m63103H()) {
            return m64954s(serializerProvider.mo62982m(), javaType, beanDescription);
        }
        Class clsM63133s = javaType.m63133s();
        JsonSerializer jsonSerializerM64929D = m64929D(serializerProvider, javaType, beanDescription, z2);
        if (jsonSerializerM64929D != null) {
            return jsonSerializerM64929D;
        }
        if (Calendar.class.isAssignableFrom(clsM63133s)) {
            return CalendarSerializer.f71318h;
        }
        if (Date.class.isAssignableFrom(clsM63133s)) {
            return DateSerializer.f71319h;
        }
        if (Map.Entry.class.isAssignableFrom(clsM63133s)) {
            JavaType javaTypeMo63125j = javaType.mo63125j(Map.Entry.class);
            return m64959x(serializerProvider, javaType, beanDescription, z2, javaTypeMo63125j.m63124i(0), javaTypeMo63125j.m63124i(1));
        }
        if (ByteBuffer.class.isAssignableFrom(clsM63133s)) {
            return new ByteBufferSerializer();
        }
        if (InetAddress.class.isAssignableFrom(clsM63133s)) {
            return new InetAddressSerializer();
        }
        if (InetSocketAddress.class.isAssignableFrom(clsM63133s)) {
            return new InetSocketAddressSerializer();
        }
        if (TimeZone.class.isAssignableFrom(clsM63133s)) {
            return new TimeZoneSerializer();
        }
        if (Charset.class.isAssignableFrom(clsM63133s)) {
            return ToStringSerializer.f71406d;
        }
        if (!Number.class.isAssignableFrom(clsM63133s)) {
            if (ClassLoader.class.isAssignableFrom(clsM63133s)) {
                return new ToEmptyObjectSerializer(javaType);
            }
            return null;
        }
        int i3 = C95201.f71184a[beanDescription.mo62947g(null).m61773j().ordinal()];
        if (i3 == 1) {
            return ToStringSerializer.f71406d;
        }
        if (i3 == 2 || i3 == 3) {
            return null;
        }
        return NumberSerializer.f71361f;
    }

    /* JADX INFO: renamed from: J */
    protected JsonSerializer m64935J(SerializerProvider serializerProvider, Annotated annotated) {
        Object objMo62886a0 = serializerProvider.m63383Z().mo62886a0(annotated);
        if (objMo62886a0 == null) {
            return null;
        }
        return m64927B(serializerProvider, annotated, serializerProvider.mo63410x0(annotated, objMo62886a0));
    }

    /* JADX INFO: renamed from: K */
    protected boolean m64936K(Class cls) {
        return RandomAccess.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: L */
    protected boolean m64937L(SerializationConfig serializationConfig, BeanDescription beanDescription, TypeSerializer typeSerializer) {
        if (typeSerializer != null) {
            return false;
        }
        JsonSerialize.Typing typingMo62884Z = serializationConfig.m63508g().mo62884Z(beanDescription.mo62959s());
        if (typingMo62884Z == null || typingMo62884Z == JsonSerialize.Typing.DEFAULT_TYPING) {
            return serializationConfig.m63500F(MapperFeature.USE_STATIC_TYPING);
        }
        return typingMo62884Z == JsonSerialize.Typing.STATIC;
    }

    /* JADX INFO: renamed from: M */
    public abstract SerializerFactory mo64938M(SerializerFactoryConfig serializerFactoryConfig);

    @Override // com.fasterxml.jackson.databind.ser.SerializerFactory
    /* JADX INFO: renamed from: a */
    public JsonSerializer mo64939a(SerializationConfig serializationConfig, JavaType javaType, JsonSerializer jsonSerializer) {
        BeanDescription beanDescriptionM63353k0 = serializationConfig.m63353k0(javaType);
        JsonSerializer jsonSerializerMo64374b = null;
        if (this.f71183b.m63545a()) {
            Iterator it = this.f71183b.m63547c().iterator();
            while (it.hasNext() && (jsonSerializerMo64374b = ((Serializers) it.next()).mo64374b(serializationConfig, javaType, beanDescriptionM63353k0)) == null) {
            }
        }
        if (jsonSerializerMo64374b != null) {
            jsonSerializer = jsonSerializerMo64374b;
        } else if (jsonSerializer == null && (jsonSerializer = StdKeySerializers.m65305b(serializationConfig, javaType.m63133s(), false)) == null) {
            jsonSerializer = StdKeySerializers.m65304a(serializationConfig, javaType.m63133s());
        }
        if (this.f71183b.m63546b()) {
            Iterator it2 = this.f71183b.m63548d().iterator();
            while (it2.hasNext()) {
                jsonSerializer = ((BeanSerializerModifier) it2.next()).m65032f(serializationConfig, javaType, beanDescriptionM63353k0, jsonSerializer);
            }
        }
        return jsonSerializer;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007f A[PHI: r2
      0x007f: PHI (r2v7 com.fasterxml.jackson.databind.JsonSerializer) = (r2v6 com.fasterxml.jackson.databind.JsonSerializer), (r2v9 com.fasterxml.jackson.databind.JsonSerializer) binds: [B:13:0x003a, B:16:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.fasterxml.jackson.databind.ser.SerializerFactory
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64940b(SerializerProvider serializerProvider, JavaType javaType, JsonSerializer jsonSerializer) {
        JsonSerializer jsonSerializerMo64374b;
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        BeanDescription beanDescriptionM63353k0 = serializationConfigMo62982m.m63353k0(javaType);
        if (this.f71183b.m63545a()) {
            Iterator it = this.f71183b.m63547c().iterator();
            jsonSerializerMo64374b = null;
            while (it.hasNext() && (jsonSerializerMo64374b = ((Serializers) it.next()).mo64374b(serializationConfigMo62982m, javaType, beanDescriptionM63353k0)) == null) {
            }
        } else {
            jsonSerializerMo64374b = null;
        }
        if (jsonSerializerMo64374b == null) {
            JsonSerializer jsonSerializerM64948m = m64948m(serializerProvider, beanDescriptionM63353k0.mo62959s());
            if (jsonSerializerM64948m != null) {
                jsonSerializer = jsonSerializerM64948m;
            } else if (jsonSerializer == null) {
                jsonSerializerM64948m = StdKeySerializers.m65305b(serializationConfigMo62982m, javaType.m63133s(), false);
                if (jsonSerializerM64948m == null) {
                    AnnotatedMember annotatedMemberMo62949i = beanDescriptionM63353k0.mo62949i();
                    if (annotatedMemberMo62949i == null) {
                        annotatedMemberMo62949i = beanDescriptionM63353k0.mo62950j();
                    }
                    if (annotatedMemberMo62949i != null) {
                        JsonSerializer jsonSerializerMo64940b = mo64940b(serializerProvider, annotatedMemberMo62949i.mo64415e(), jsonSerializer);
                        if (serializationConfigMo62982m.m63504b()) {
                            ClassUtil.m65520g(annotatedMemberMo62949i.mo64451n(), serializationConfigMo62982m.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                        }
                        jsonSerializer = new JsonValueSerializer(annotatedMemberMo62949i, null, jsonSerializerMo64940b);
                    } else {
                        jsonSerializer = StdKeySerializers.m65304a(serializationConfigMo62982m, javaType.m63133s());
                    }
                } else {
                    jsonSerializer = jsonSerializerM64948m;
                }
            }
        } else {
            jsonSerializer = jsonSerializerMo64374b;
        }
        if (this.f71183b.m63546b()) {
            Iterator it2 = this.f71183b.m63548d().iterator();
            while (it2.hasNext()) {
                jsonSerializer = ((BeanSerializerModifier) it2.next()).m65032f(serializationConfigMo62982m, javaType, beanDescriptionM63353k0, jsonSerializer);
            }
        }
        return jsonSerializer;
    }

    @Override // com.fasterxml.jackson.databind.ser.SerializerFactory
    /* JADX INFO: renamed from: d */
    public TypeSerializer mo64941d(SerializationConfig serializationConfig, JavaType javaType) {
        Collection collectionMo64775c;
        AnnotatedClass annotatedClassMo62959s = serializationConfig.m63498D(javaType.m63133s()).mo62959s();
        TypeResolverBuilder typeResolverBuilderMo62894e0 = serializationConfig.m63508g().mo62894e0(serializationConfig, annotatedClassMo62959s, javaType);
        if (typeResolverBuilderMo62894e0 == null) {
            typeResolverBuilderMo62894e0 = serializationConfig.m63520u(javaType);
            collectionMo64775c = null;
        } else {
            collectionMo64775c = serializationConfig.m63537W().mo64775c(serializationConfig, annotatedClassMo62959s);
        }
        if (typeResolverBuilderMo62894e0 == null) {
            return null;
        }
        return typeResolverBuilderMo62894e0.mo63268f(serializationConfig, javaType, collectionMo64775c);
    }

    @Override // com.fasterxml.jackson.databind.ser.SerializerFactory
    /* JADX INFO: renamed from: e */
    public final SerializerFactory mo64942e(Serializers serializers) {
        return mo64938M(this.f71183b.m63550f(serializers));
    }

    @Override // com.fasterxml.jackson.databind.ser.SerializerFactory
    /* JADX INFO: renamed from: f */
    public final SerializerFactory mo64943f(Serializers serializers) {
        return mo64938M(this.f71183b.m63551g(serializers));
    }

    @Override // com.fasterxml.jackson.databind.ser.SerializerFactory
    /* JADX INFO: renamed from: g */
    public final SerializerFactory mo64944g(BeanSerializerModifier beanSerializerModifier) {
        return mo64938M(this.f71183b.m63552i(beanSerializerModifier));
    }

    /* JADX INFO: renamed from: i */
    protected MapSerializer m64945i(SerializerProvider serializerProvider, BeanDescription beanDescription, MapSerializer mapSerializer) {
        JavaType javaTypeM65229K = mapSerializer.m65229K();
        JsonInclude.Value valueM64947k = m64947k(serializerProvider, beanDescription, javaTypeM65229K, Map.class);
        JsonInclude.Include includeM61801f = valueM64947k == null ? JsonInclude.Include.USE_DEFAULTS : valueM64947k.m61801f();
        Object objM65478b = null;
        boolean zMo63397o0 = true;
        if (includeM61801f == JsonInclude.Include.USE_DEFAULTS || includeM61801f == JsonInclude.Include.ALWAYS) {
            return !serializerProvider.m63399q0(SerializationFeature.WRITE_NULL_MAP_VALUES) ? mapSerializer.m65240V(null, true) : mapSerializer;
        }
        int i3 = C95201.f71185b[includeM61801f.ordinal()];
        if (i3 == 1) {
            objM65478b = BeanUtil.m65478b(javaTypeM65229K);
            if (objM65478b != null && objM65478b.getClass().isArray()) {
                objM65478b = ArrayBuilders.m65460a(objM65478b);
            }
        } else if (i3 != 2) {
            if (i3 == 3) {
                objM65478b = MapSerializer.f71343u;
            } else if (i3 == 4 && (objM65478b = serializerProvider.mo63396n0(null, valueM64947k.m61800e())) != null) {
                zMo63397o0 = serializerProvider.mo63397o0(objM65478b);
            }
        } else if (javaTypeM65229K.mo62772c()) {
            objM65478b = MapSerializer.f71343u;
        }
        return mapSerializer.m65240V(objM65478b, zMo63397o0);
    }

    /* JADX INFO: renamed from: j */
    protected JsonSerializer m64946j(SerializerProvider serializerProvider, Annotated annotated) {
        Object objMo62897g = serializerProvider.m63383Z().mo62897g(annotated);
        if (objMo62897g != null) {
            return serializerProvider.mo63410x0(annotated, objMo62897g);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    protected JsonInclude.Value m64947k(SerializerProvider serializerProvider, BeanDescription beanDescription, JavaType javaType, Class cls) {
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        JsonInclude.Value valueM63518s = serializationConfigMo62982m.m63518s(cls, beanDescription.mo62955o(serializationConfigMo62982m.m63533S()));
        JsonInclude.Value valueM63518s2 = serializationConfigMo62982m.m63518s(javaType.m63133s(), null);
        if (valueM63518s2 == null) {
            return valueM63518s;
        }
        int i3 = C95201.f71185b[valueM63518s2.m61803i().ordinal()];
        if (i3 != 4) {
            return i3 != 6 ? valueM63518s.m61805n(valueM63518s2.m61803i()) : valueM63518s;
        }
        return valueM63518s.m61804m(valueM63518s2.m61800e());
    }

    /* JADX INFO: renamed from: m */
    protected JsonSerializer m64948m(SerializerProvider serializerProvider, Annotated annotated) {
        Object objMo62927x = serializerProvider.m63383Z().mo62927x(annotated);
        if (objMo62927x != null) {
            return serializerProvider.mo63410x0(annotated, objMo62927x);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    protected JsonSerializer m64949n(SerializerProvider serializerProvider, ArrayType arrayType, BeanDescription beanDescription, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        Iterator it = mo64961z().iterator();
        JsonSerializer jsonSerializerM65028b = null;
        while (it.hasNext() && (jsonSerializerM65028b = ((Serializers) it.next()).mo64867f(serializationConfigMo62982m, arrayType, beanDescription, typeSerializer, jsonSerializer)) == null) {
        }
        if (jsonSerializerM65028b == null) {
            Class clsM63133s = arrayType.m63133s();
            if (jsonSerializer == null || ClassUtil.m65496O(jsonSerializer)) {
                jsonSerializerM65028b = String[].class == clsM63133s ? StringArraySerializer.f71284i : StdArraySerializers.m65268a(clsM63133s);
            }
            if (jsonSerializerM65028b == null) {
                jsonSerializerM65028b = new ObjectArraySerializer(arrayType.mo63127m(), z2, typeSerializer, jsonSerializer);
            }
        }
        if (this.f71183b.m63546b()) {
            Iterator it2 = this.f71183b.m63548d().iterator();
            while (it2.hasNext()) {
                jsonSerializerM65028b = ((BeanSerializerModifier) it2.next()).m65028b(serializationConfigMo62982m, arrayType, beanDescription, jsonSerializerM65028b);
            }
        }
        return jsonSerializerM65028b;
    }

    /* JADX INFO: renamed from: o */
    protected JsonSerializer m64950o(SerializerProvider serializerProvider, ReferenceType referenceType, BeanDescription beanDescription, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        boolean zMo63397o0;
        JavaType javaTypeMo62771b = referenceType.mo62771b();
        JsonInclude.Value valueM64947k = m64947k(serializerProvider, beanDescription, javaTypeMo62771b, AtomicReference.class);
        JsonInclude.Include includeM61801f = valueM64947k == null ? JsonInclude.Include.USE_DEFAULTS : valueM64947k.m61801f();
        Object objM65478b = null;
        if (includeM61801f == JsonInclude.Include.USE_DEFAULTS || includeM61801f == JsonInclude.Include.ALWAYS) {
            zMo63397o0 = false;
        } else {
            int i3 = C95201.f71185b[includeM61801f.ordinal()];
            zMo63397o0 = true;
            if (i3 == 1) {
                objM65478b = BeanUtil.m65478b(javaTypeMo62771b);
                if (objM65478b != null && objM65478b.getClass().isArray()) {
                    objM65478b = ArrayBuilders.m65460a(objM65478b);
                }
            } else if (i3 != 2) {
                if (i3 == 3) {
                    objM65478b = MapSerializer.f71343u;
                } else if (i3 == 4 && (objM65478b = serializerProvider.mo63396n0(null, valueM64947k.m61800e())) != null) {
                    zMo63397o0 = serializerProvider.mo63397o0(objM65478b);
                }
            } else if (javaTypeMo62771b.mo62772c()) {
                objM65478b = MapSerializer.f71343u;
            }
        }
        return new AtomicReferenceSerializer(referenceType, z2, typeSerializer, jsonSerializer).mo65160D(objM65478b, zMo63397o0);
    }

    /* JADX INFO: renamed from: p */
    protected JsonSerializer m64951p(SerializerProvider serializerProvider, CollectionType collectionType, BeanDescription beanDescription, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        JsonSerializer jsonSerializerM64956u;
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        Iterator it = mo64961z().iterator();
        JsonSerializer jsonSerializerM65030d = null;
        while (it.hasNext() && (jsonSerializerM65030d = ((Serializers) it.next()).mo64868g(serializationConfigMo62982m, collectionType, beanDescription, typeSerializer, jsonSerializer)) == null) {
        }
        if (jsonSerializerM65030d == null && (jsonSerializerM65030d = m64932G(serializerProvider, collectionType, beanDescription)) == null) {
            if (beanDescription.mo62947g(null).m61773j() == JsonFormat.Shape.OBJECT) {
                return null;
            }
            Class clsM63133s = collectionType.m63133s();
            if (EnumSet.class.isAssignableFrom(clsM63133s)) {
                JavaType javaTypeMo63127m = collectionType.mo63127m();
                jsonSerializerM65030d = m64955t(javaTypeMo63127m.m63102G() ? javaTypeMo63127m : null);
            } else {
                Class clsM63133s2 = collectionType.mo63127m().m63133s();
                if (m64936K(clsM63133s)) {
                    if (clsM63133s2 != String.class) {
                        jsonSerializerM64956u = m64956u(collectionType.mo63127m(), z2, typeSerializer, jsonSerializer);
                    } else if (ClassUtil.m65496O(jsonSerializer)) {
                        jsonSerializerM64956u = IndexedStringListSerializer.f71234f;
                    }
                    jsonSerializerM65030d = jsonSerializerM64956u;
                } else if (clsM63133s2 == String.class && ClassUtil.m65496O(jsonSerializer)) {
                    jsonSerializerM64956u = StringCollectionSerializer.f71286f;
                    jsonSerializerM65030d = jsonSerializerM64956u;
                }
                if (jsonSerializerM65030d == null) {
                    jsonSerializerM65030d = m64952q(collectionType.mo63127m(), z2, typeSerializer, jsonSerializer);
                }
            }
        }
        if (this.f71183b.m63546b()) {
            Iterator it2 = this.f71183b.m63548d().iterator();
            while (it2.hasNext()) {
                jsonSerializerM65030d = ((BeanSerializerModifier) it2.next()).m65030d(serializationConfigMo62982m, collectionType, beanDescription, jsonSerializerM65030d);
            }
        }
        return jsonSerializerM65030d;
    }

    /* JADX INFO: renamed from: q */
    public ContainerSerializer m64952q(JavaType javaType, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        return new CollectionSerializer(javaType, z2, typeSerializer, jsonSerializer);
    }

    /* JADX INFO: renamed from: r */
    protected JsonSerializer m64953r(SerializerProvider serializerProvider, JavaType javaType, BeanDescription beanDescription, boolean z2) {
        BeanDescription beanDescription2;
        BeanDescription beanDescription3 = beanDescription;
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        boolean z3 = (z2 || !javaType.m63114S() || (javaType.mo63101F() && javaType.mo63127m().m63106K())) ? z2 : true;
        TypeSerializer typeSerializerMo64941d = mo64941d(serializationConfigMo62982m, javaType.mo63127m());
        boolean z4 = typeSerializerMo64941d != null ? false : z3;
        JsonSerializer jsonSerializerM64946j = m64946j(serializerProvider, beanDescription.mo62959s());
        JsonSerializer jsonSerializerM65029c = null;
        if (javaType.mo63107L()) {
            MapLikeType mapLikeType = (MapLikeType) javaType;
            JsonSerializer jsonSerializerM64948m = m64948m(serializerProvider, beanDescription.mo62959s());
            if (mapLikeType instanceof MapType) {
                return m64960y(serializerProvider, (MapType) mapLikeType, beanDescription, z4, jsonSerializerM64948m, typeSerializerMo64941d, jsonSerializerM64946j);
            }
            Iterator it = mo64961z().iterator();
            while (it.hasNext() && (jsonSerializerM65029c = ((Serializers) it.next()).mo64865d(serializationConfigMo62982m, mapLikeType, beanDescription, jsonSerializerM64948m, typeSerializerMo64941d, jsonSerializerM64946j)) == null) {
            }
            if (jsonSerializerM65029c == null) {
                jsonSerializerM65029c = m64932G(serializerProvider, javaType, beanDescription);
            }
            if (jsonSerializerM65029c != null && this.f71183b.m63546b()) {
                Iterator it2 = this.f71183b.m63548d().iterator();
                while (it2.hasNext()) {
                    jsonSerializerM65029c = ((BeanSerializerModifier) it2.next()).m65033g(serializationConfigMo62982m, mapLikeType, beanDescription3, jsonSerializerM65029c);
                }
            }
            return jsonSerializerM65029c;
        }
        if (!javaType.mo63099D()) {
            if (javaType.mo63098C()) {
                return m64949n(serializerProvider, (ArrayType) javaType, beanDescription, z4, typeSerializerMo64941d, jsonSerializerM64946j);
            }
            return null;
        }
        CollectionLikeType collectionLikeType = (CollectionLikeType) javaType;
        if (collectionLikeType instanceof CollectionType) {
            return m64951p(serializerProvider, (CollectionType) collectionLikeType, beanDescription, z4, typeSerializerMo64941d, jsonSerializerM64946j);
        }
        Iterator it3 = mo64961z().iterator();
        while (true) {
            if (!it3.hasNext()) {
                beanDescription2 = beanDescription3;
                break;
            }
            beanDescription2 = beanDescription3;
            jsonSerializerM65029c = ((Serializers) it3.next()).mo64864c(serializationConfigMo62982m, collectionLikeType, beanDescription, typeSerializerMo64941d, jsonSerializerM64946j);
            if (jsonSerializerM65029c != null) {
                break;
            }
            beanDescription3 = beanDescription2;
        }
        if (jsonSerializerM65029c == null) {
            jsonSerializerM65029c = m64932G(serializerProvider, javaType, beanDescription);
        }
        if (jsonSerializerM65029c != null && this.f71183b.m63546b()) {
            Iterator it4 = this.f71183b.m63548d().iterator();
            while (it4.hasNext()) {
                jsonSerializerM65029c = ((BeanSerializerModifier) it4.next()).m65029c(serializationConfigMo62982m, collectionLikeType, beanDescription2, jsonSerializerM65029c);
            }
        }
        return jsonSerializerM65029c;
    }

    /* JADX INFO: renamed from: s */
    protected JsonSerializer m64954s(SerializationConfig serializationConfig, JavaType javaType, BeanDescription beanDescription) {
        JsonFormat.Value valueMo62947g = beanDescription.mo62947g(null);
        if (valueMo62947g.m61773j() == JsonFormat.Shape.OBJECT) {
            ((BasicBeanDescription) beanDescription).m64531N("declaringClass");
            return null;
        }
        JsonSerializer jsonSerializerM65195z = EnumSerializer.m65195z(javaType.m63133s(), serializationConfig, beanDescription, valueMo62947g);
        if (this.f71183b.m63546b()) {
            Iterator it = this.f71183b.m63548d().iterator();
            while (it.hasNext()) {
                jsonSerializerM65195z = ((BeanSerializerModifier) it.next()).m65031e(serializationConfig, javaType, beanDescription, jsonSerializerM65195z);
            }
        }
        return jsonSerializerM65195z;
    }

    /* JADX INFO: renamed from: t */
    public JsonSerializer m64955t(JavaType javaType) {
        return new EnumSetSerializer(javaType);
    }

    /* JADX INFO: renamed from: u */
    public ContainerSerializer m64956u(JavaType javaType, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        return new IndexedListSerializer(javaType, z2, typeSerializer, jsonSerializer);
    }

    /* JADX INFO: renamed from: v */
    protected JsonSerializer m64957v(SerializationConfig serializationConfig, JavaType javaType, BeanDescription beanDescription, boolean z2, JavaType javaType2) {
        return new IterableSerializer(javaType2, z2, mo64941d(serializationConfig, javaType2));
    }

    /* JADX INFO: renamed from: w */
    protected JsonSerializer m64958w(SerializationConfig serializationConfig, JavaType javaType, BeanDescription beanDescription, boolean z2, JavaType javaType2) {
        return new IteratorSerializer(javaType2, z2, mo64941d(serializationConfig, javaType2));
    }

    /* JADX INFO: renamed from: x */
    protected JsonSerializer m64959x(SerializerProvider serializerProvider, JavaType javaType, BeanDescription beanDescription, boolean z2, JavaType javaType2, JavaType javaType3) {
        Object objM65478b = null;
        if (JsonFormat.Value.m61768r(beanDescription.mo62947g(null), serializerProvider.m63387d0(Map.Entry.class)).m61773j() == JsonFormat.Shape.OBJECT) {
            return null;
        }
        MapEntrySerializer mapEntrySerializer = new MapEntrySerializer(javaType3, javaType2, javaType3, z2, mo64941d(serializerProvider.mo62982m(), javaType3), null);
        JavaType javaTypeM65106C = mapEntrySerializer.m65106C();
        JsonInclude.Value valueM64947k = m64947k(serializerProvider, beanDescription, javaTypeM65106C, Map.Entry.class);
        JsonInclude.Include includeM61801f = valueM64947k == null ? JsonInclude.Include.USE_DEFAULTS : valueM64947k.m61801f();
        if (includeM61801f == JsonInclude.Include.USE_DEFAULTS || includeM61801f == JsonInclude.Include.ALWAYS) {
            return mapEntrySerializer;
        }
        int i3 = C95201.f71185b[includeM61801f.ordinal()];
        boolean zMo63397o0 = true;
        if (i3 == 1) {
            objM65478b = BeanUtil.m65478b(javaTypeM65106C);
            if (objM65478b != null && objM65478b.getClass().isArray()) {
                objM65478b = ArrayBuilders.m65460a(objM65478b);
            }
        } else if (i3 != 2) {
            if (i3 == 3) {
                objM65478b = MapSerializer.f71343u;
            } else if (i3 == 4 && (objM65478b = serializerProvider.mo63396n0(null, valueM64947k.m61800e())) != null) {
                zMo63397o0 = serializerProvider.mo63397o0(objM65478b);
            }
        } else if (javaTypeM65106C.mo62772c()) {
            objM65478b = MapSerializer.f71343u;
        }
        return mapEntrySerializer.m65111H(objM65478b, zMo63397o0);
    }

    /* JADX INFO: renamed from: y */
    protected JsonSerializer m64960y(SerializerProvider serializerProvider, MapType mapType, BeanDescription beanDescription, boolean z2, JsonSerializer jsonSerializer, TypeSerializer typeSerializer, JsonSerializer jsonSerializer2) {
        if (beanDescription.mo62947g(null).m61773j() == JsonFormat.Shape.OBJECT) {
            return null;
        }
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        Iterator it = mo64961z().iterator();
        JsonSerializer jsonSerializerM65034h = null;
        while (it.hasNext() && (jsonSerializerM65034h = ((Serializers) it.next()).mo64866e(serializationConfigMo62982m, mapType, beanDescription, jsonSerializer, typeSerializer, jsonSerializer2)) == null) {
        }
        if (jsonSerializerM65034h == null && (jsonSerializerM65034h = m64932G(serializerProvider, mapType, beanDescription)) == null) {
            Object objM64928C = m64928C(serializationConfigMo62982m, beanDescription);
            JsonIgnoreProperties.Value valueM63532R = serializationConfigMo62982m.m63532R(Map.class, beanDescription.mo62959s());
            Set setM61791i = valueM63532R == null ? null : valueM63532R.m61791i();
            JsonIncludeProperties.Value valueM63534T = serializationConfigMo62982m.m63534T(Map.class, beanDescription.mo62959s());
            jsonSerializerM65034h = m64945i(serializerProvider, beanDescription, MapSerializer.m65221J(setM61791i, valueM63534T != null ? valueM63534T.m61812e() : null, mapType, z2, typeSerializer, jsonSerializer, jsonSerializer2, objM64928C));
        }
        if (this.f71183b.m63546b()) {
            Iterator it2 = this.f71183b.m63548d().iterator();
            while (it2.hasNext()) {
                jsonSerializerM65034h = ((BeanSerializerModifier) it2.next()).m65034h(serializationConfigMo62982m, mapType, beanDescription, jsonSerializerM65034h);
            }
        }
        return jsonSerializerM65034h;
    }

    /* JADX INFO: renamed from: z */
    protected abstract Iterable mo64961z();
}
