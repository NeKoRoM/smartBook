package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.RuntimeJsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.BeanUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;

/* JADX INFO: loaded from: classes9.dex */
public abstract class ReferenceTypeSerializer<T> extends StdSerializer<T> implements ContextualSerializer {

    /* JADX INFO: renamed from: m */
    public static final Object f71377m = JsonInclude.Include.NON_EMPTY;

    /* JADX INFO: renamed from: d */
    protected final JavaType f71378d;

    /* JADX INFO: renamed from: f */
    protected final BeanProperty f71379f;

    /* JADX INFO: renamed from: g */
    protected final TypeSerializer f71380g;

    /* JADX INFO: renamed from: h */
    protected final JsonSerializer f71381h;

    /* JADX INFO: renamed from: i */
    protected final NameTransformer f71382i;

    /* JADX INFO: renamed from: j */
    protected transient PropertySerializerMap f71383j;

    /* JADX INFO: renamed from: k */
    protected final Object f71384k;

    /* JADX INFO: renamed from: l */
    protected final boolean f71385l;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C95291 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71386a;

        static {
            int[] iArr = new int[JsonInclude.Include.values().length];
            f71386a = iArr;
            try {
                iArr[JsonInclude.Include.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71386a[JsonInclude.Include.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71386a[JsonInclude.Include.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71386a[JsonInclude.Include.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71386a[JsonInclude.Include.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71386a[JsonInclude.Include.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    protected ReferenceTypeSerializer(ReferenceTypeSerializer referenceTypeSerializer, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, NameTransformer nameTransformer, Object obj, boolean z2) {
        super(referenceTypeSerializer);
        this.f71378d = referenceTypeSerializer.f71378d;
        this.f71383j = PropertySerializerMap.m65116c();
        this.f71379f = beanProperty;
        this.f71380g = typeSerializer;
        this.f71381h = jsonSerializer;
        this.f71382i = nameTransformer;
        this.f71384k = obj;
        this.f71385l = z2;
    }

    public ReferenceTypeSerializer(ReferenceType referenceType, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        super(referenceType);
        this.f71378d = referenceType.mo62771b();
        this.f71379f = null;
        this.f71380g = typeSerializer;
        this.f71381h = jsonSerializer;
        this.f71382i = null;
        this.f71384k = null;
        this.f71385l = false;
        this.f71383j = PropertySerializerMap.m65116c();
    }

    /* JADX INFO: renamed from: x */
    private final JsonSerializer m65257x(SerializerProvider serializerProvider, Class cls) {
        JsonSerializer jsonSerializerMo65125j = this.f71383j.mo65125j(cls);
        if (jsonSerializerMo65125j != null) {
            return jsonSerializerMo65125j;
        }
        JsonSerializer jsonSerializerM63373P = this.f71378d.mo63139y() ? serializerProvider.m63373P(serializerProvider.m63360C(this.f71378d, cls), this.f71379f) : serializerProvider.m63374Q(cls, this.f71379f);
        NameTransformer nameTransformer = this.f71382i;
        if (nameTransformer != null) {
            jsonSerializerM63373P = jsonSerializerM63373P.mo63181i(nameTransformer);
        }
        JsonSerializer jsonSerializer = jsonSerializerM63373P;
        this.f71383j = this.f71383j.mo65124i(cls, jsonSerializer);
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: y */
    private final JsonSerializer m65258y(SerializerProvider serializerProvider, JavaType javaType, BeanProperty beanProperty) {
        return serializerProvider.m63373P(javaType, beanProperty);
    }

    /* JADX INFO: renamed from: A */
    protected abstract Object mo65158A(Object obj);

    /* JADX INFO: renamed from: B */
    protected abstract boolean mo65159B(Object obj);

    /* JADX INFO: renamed from: C */
    protected boolean m65259C(SerializerProvider serializerProvider, BeanProperty beanProperty, JavaType javaType) {
        if (javaType.m63106K()) {
            return false;
        }
        if (javaType.m63104I() || javaType.m63114S()) {
            return true;
        }
        AnnotationIntrospector annotationIntrospectorM63383Z = serializerProvider.m63383Z();
        if (annotationIntrospectorM63383Z != null && beanProperty != null && beanProperty.mo62967a() != null) {
            JsonSerialize.Typing typingMo62884Z = annotationIntrospectorM63383Z.mo62884Z(beanProperty.mo62967a());
            if (typingMo62884Z == JsonSerialize.Typing.STATIC) {
                return true;
            }
            if (typingMo62884Z == JsonSerialize.Typing.DYNAMIC) {
                return false;
            }
        }
        return serializerProvider.m63398p0(MapperFeature.USE_STATIC_TYPING);
    }

    /* JADX INFO: renamed from: D */
    public abstract ReferenceTypeSerializer mo65160D(Object obj, boolean z2);

    /* JADX INFO: renamed from: E */
    protected abstract ReferenceTypeSerializer mo65161E(BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, NameTransformer nameTransformer);

    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonInclude.Value valueMo62970d;
        JsonInclude.Include includeM61801f;
        Object objM65478b;
        TypeSerializer typeSerializerMo64804a = this.f71380g;
        if (typeSerializerMo64804a != null) {
            typeSerializerMo64804a = typeSerializerMo64804a.mo64804a(beanProperty);
        }
        JsonSerializer jsonSerializerM65310n = m65310n(serializerProvider, beanProperty);
        if (jsonSerializerM65310n == null) {
            jsonSerializerM65310n = this.f71381h;
            if (jsonSerializerM65310n != null) {
                jsonSerializerM65310n = serializerProvider.m63394l0(jsonSerializerM65310n, beanProperty);
            } else if (m65259C(serializerProvider, beanProperty, this.f71378d)) {
                jsonSerializerM65310n = m65258y(serializerProvider, this.f71378d, beanProperty);
            }
        }
        ReferenceTypeSerializer<T> referenceTypeSerializerMo65161E = (this.f71379f == beanProperty && this.f71380g == typeSerializerMo64804a && this.f71381h == jsonSerializerM65310n) ? this : mo65161E(beanProperty, typeSerializerMo64804a, jsonSerializerM65310n, this.f71382i);
        if (beanProperty == null || (valueMo62970d = beanProperty.mo62970d(serializerProvider.mo62982m(), mo63176c())) == null || (includeM61801f = valueMo62970d.m61801f()) == JsonInclude.Include.USE_DEFAULTS) {
            return referenceTypeSerializerMo65161E;
        }
        int i3 = C95291.f71386a[includeM61801f.ordinal()];
        boolean zMo63397o0 = true;
        if (i3 != 1) {
            objM65478b = null;
            if (i3 != 2) {
                if (i3 == 3) {
                    objM65478b = f71377m;
                } else if (i3 == 4) {
                    objM65478b = serializerProvider.mo63396n0(null, valueMo62970d.m61800e());
                    if (objM65478b != null) {
                        zMo63397o0 = serializerProvider.mo63397o0(objM65478b);
                    }
                } else if (i3 != 5) {
                    zMo63397o0 = false;
                }
            } else if (this.f71378d.mo62772c()) {
                objM65478b = f71377m;
            }
        } else {
            objM65478b = BeanUtil.m65478b(this.f71378d);
            if (objM65478b != null && objM65478b.getClass().isArray()) {
                objM65478b = ArrayBuilders.m65460a(objM65478b);
            }
        }
        return (this.f71384k == objM65478b && this.f71385l == zMo63397o0) ? referenceTypeSerializerMo65161E : referenceTypeSerializerMo65161E.mo65160D(objM65478b, zMo63397o0);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: d */
    public boolean mo63177d(SerializerProvider serializerProvider, Object obj) {
        if (!mo65159B(obj)) {
            return true;
        }
        Object objMo65165z = mo65165z(obj);
        if (objMo65165z == null) {
            return this.f71385l;
        }
        if (this.f71384k == null) {
            return false;
        }
        JsonSerializer jsonSerializerM65257x = this.f71381h;
        if (jsonSerializerM65257x == null) {
            try {
                jsonSerializerM65257x = m65257x(serializerProvider, objMo65165z.getClass());
            } catch (JsonMappingException e3) {
                throw new RuntimeJsonMappingException(e3);
            }
        }
        Object obj2 = this.f71384k;
        return obj2 == f71377m ? jsonSerializerM65257x.mo63177d(serializerProvider, objMo65165z) : obj2.equals(objMo65165z);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: e */
    public boolean mo63178e() {
        return this.f71382i != null;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Object objMo65158A = mo65158A(obj);
        if (objMo65158A == null) {
            if (this.f71382i == null) {
                serializerProvider.m63364G(jsonGenerator);
                return;
            }
            return;
        }
        JsonSerializer jsonSerializerM65257x = this.f71381h;
        if (jsonSerializerM65257x == null) {
            jsonSerializerM65257x = m65257x(serializerProvider, objMo65158A.getClass());
        }
        TypeSerializer typeSerializer = this.f71380g;
        if (typeSerializer != null) {
            jsonSerializerM65257x.mo63180g(objMo65158A, jsonGenerator, serializerProvider, typeSerializer);
        } else {
            jsonSerializerM65257x.mo63179f(objMo65158A, jsonGenerator, serializerProvider);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: g */
    public void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        Object objMo65158A = mo65158A(obj);
        if (objMo65158A == null) {
            if (this.f71382i == null) {
                serializerProvider.m63364G(jsonGenerator);
            }
        } else {
            JsonSerializer jsonSerializerM65257x = this.f71381h;
            if (jsonSerializerM65257x == null) {
                jsonSerializerM65257x = m65257x(serializerProvider, objMo65158A.getClass());
            }
            jsonSerializerM65257x.mo63180g(objMo65158A, jsonGenerator, serializerProvider, typeSerializer);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: i */
    public JsonSerializer mo63181i(NameTransformer nameTransformer) {
        JsonSerializer jsonSerializerMo63181i = this.f71381h;
        if (jsonSerializerMo63181i != null && (jsonSerializerMo63181i = jsonSerializerMo63181i.mo63181i(nameTransformer)) == this.f71381h) {
            return this;
        }
        NameTransformer nameTransformer2 = this.f71382i;
        if (nameTransformer2 != null) {
            nameTransformer = NameTransformer.m65603a(nameTransformer, nameTransformer2);
        }
        return (this.f71381h == jsonSerializerMo63181i && this.f71382i == nameTransformer) ? this : mo65161E(this.f71379f, this.f71380g, jsonSerializerMo63181i, nameTransformer);
    }

    /* JADX INFO: renamed from: z */
    protected abstract Object mo65165z(Object obj);
}
