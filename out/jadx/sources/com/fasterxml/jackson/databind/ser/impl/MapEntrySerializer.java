package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.BeanUtil;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@JacksonStdImpl
public class MapEntrySerializer extends ContainerSerializer<Map.Entry<?, ?>> implements ContextualSerializer {

    /* JADX INFO: renamed from: p */
    public static final Object f71235p = JsonInclude.Include.NON_EMPTY;

    /* JADX INFO: renamed from: d */
    protected final BeanProperty f71236d;

    /* JADX INFO: renamed from: f */
    protected final boolean f71237f;

    /* JADX INFO: renamed from: g */
    protected final JavaType f71238g;

    /* JADX INFO: renamed from: h */
    protected final JavaType f71239h;

    /* JADX INFO: renamed from: i */
    protected final JavaType f71240i;

    /* JADX INFO: renamed from: j */
    protected JsonSerializer f71241j;

    /* JADX INFO: renamed from: k */
    protected JsonSerializer f71242k;

    /* JADX INFO: renamed from: l */
    protected final TypeSerializer f71243l;

    /* JADX INFO: renamed from: m */
    protected PropertySerializerMap f71244m;

    /* JADX INFO: renamed from: n */
    protected final Object f71245n;

    /* JADX INFO: renamed from: o */
    protected final boolean f71246o;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer$1 */
    static /* synthetic */ class C95221 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71247a;

        static {
            int[] iArr = new int[JsonInclude.Include.values().length];
            f71247a = iArr;
            try {
                iArr[JsonInclude.Include.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71247a[JsonInclude.Include.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71247a[JsonInclude.Include.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71247a[JsonInclude.Include.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71247a[JsonInclude.Include.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71247a[JsonInclude.Include.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public MapEntrySerializer(JavaType javaType, JavaType javaType2, JavaType javaType3, boolean z2, TypeSerializer typeSerializer, BeanProperty beanProperty) {
        super(javaType);
        this.f71238g = javaType;
        this.f71239h = javaType2;
        this.f71240i = javaType3;
        this.f71237f = z2;
        this.f71243l = typeSerializer;
        this.f71236d = beanProperty;
        this.f71244m = PropertySerializerMap.m65116c();
        this.f71245n = null;
        this.f71246o = false;
    }

    protected MapEntrySerializer(MapEntrySerializer mapEntrySerializer, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2, Object obj, boolean z2) {
        super(Map.class, false);
        this.f71238g = mapEntrySerializer.f71238g;
        this.f71239h = mapEntrySerializer.f71239h;
        this.f71240i = mapEntrySerializer.f71240i;
        this.f71237f = mapEntrySerializer.f71237f;
        this.f71243l = mapEntrySerializer.f71243l;
        this.f71241j = jsonSerializer;
        this.f71242k = jsonSerializer2;
        this.f71244m = PropertySerializerMap.m65116c();
        this.f71236d = mapEntrySerializer.f71236d;
        this.f71245n = obj;
        this.f71246o = z2;
    }

    /* JADX INFO: renamed from: A */
    protected final JsonSerializer m65104A(PropertySerializerMap propertySerializerMap, JavaType javaType, SerializerProvider serializerProvider) {
        PropertySerializerMap.SerializerAndMapResult serializerAndMapResultM65122g = propertySerializerMap.m65122g(javaType, serializerProvider, this.f71236d);
        PropertySerializerMap propertySerializerMap2 = serializerAndMapResultM65122g.f71263b;
        if (propertySerializerMap != propertySerializerMap2) {
            this.f71244m = propertySerializerMap2;
        }
        return serializerAndMapResultM65122g.f71262a;
    }

    /* JADX INFO: renamed from: B */
    protected final JsonSerializer m65105B(PropertySerializerMap propertySerializerMap, Class cls, SerializerProvider serializerProvider) {
        PropertySerializerMap.SerializerAndMapResult serializerAndMapResultM65123h = propertySerializerMap.m65123h(cls, serializerProvider, this.f71236d);
        PropertySerializerMap propertySerializerMap2 = serializerAndMapResultM65123h.f71263b;
        if (propertySerializerMap != propertySerializerMap2) {
            this.f71244m = propertySerializerMap2;
        }
        return serializerAndMapResultM65123h.f71262a;
    }

    /* JADX INFO: renamed from: C */
    public JavaType m65106C() {
        return this.f71240i;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, Map.Entry entry) {
        Object value = entry.getValue();
        if (value == null) {
            return this.f71246o;
        }
        if (this.f71245n == null) {
            return false;
        }
        JsonSerializer jsonSerializerM65105B = this.f71242k;
        if (jsonSerializerM65105B == null) {
            Class<?> cls = value.getClass();
            JsonSerializer jsonSerializerMo65125j = this.f71244m.mo65125j(cls);
            if (jsonSerializerMo65125j == null) {
                try {
                    jsonSerializerM65105B = m65105B(this.f71244m, cls, serializerProvider);
                } catch (JsonMappingException unused) {
                    return false;
                }
            } else {
                jsonSerializerM65105B = jsonSerializerMo65125j;
            }
        }
        Object obj = this.f71245n;
        return obj == f71235p ? jsonSerializerM65105B.mo63177d(serializerProvider, value) : obj.equals(value);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo63179f(Map.Entry entry, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.mo61904B1(entry);
        m65109F(entry, jsonGenerator, serializerProvider);
        jsonGenerator.mo61968w0();
    }

    /* JADX INFO: renamed from: F */
    protected void m65109F(Map.Entry entry, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        JsonSerializer jsonSerializerM65104A;
        TypeSerializer typeSerializer = this.f71243l;
        Object key = entry.getKey();
        JsonSerializer jsonSerializerM63370M = key == null ? serializerProvider.m63370M(this.f71239h, this.f71236d) : this.f71241j;
        Object value = entry.getValue();
        if (value != null) {
            jsonSerializerM65104A = this.f71242k;
            if (jsonSerializerM65104A == null) {
                Class<?> cls = value.getClass();
                JsonSerializer jsonSerializerMo65125j = this.f71244m.mo65125j(cls);
                if (jsonSerializerMo65125j == null) {
                    jsonSerializerM65104A = this.f71240i.mo63139y() ? m65104A(this.f71244m, serializerProvider.m63360C(this.f71240i, cls), serializerProvider) : m65105B(this.f71244m, cls, serializerProvider);
                } else {
                    jsonSerializerM65104A = jsonSerializerMo65125j;
                }
            }
            Object obj = this.f71245n;
            if (obj != null && ((obj == f71235p && jsonSerializerM65104A.mo63177d(serializerProvider, value)) || this.f71245n.equals(value))) {
                return;
            }
        } else if (this.f71246o) {
            return;
        } else {
            jsonSerializerM65104A = serializerProvider.m63386c0();
        }
        jsonSerializerM63370M.mo63179f(key, jsonGenerator, serializerProvider);
        try {
            if (typeSerializer == null) {
                jsonSerializerM65104A.mo63179f(value, jsonGenerator, serializerProvider);
            } else {
                jsonSerializerM65104A.mo63180g(value, jsonGenerator, serializerProvider, typeSerializer);
            }
        } catch (Exception e3) {
            m65319w(serializerProvider, e3, entry, "" + key);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo63180g(Map.Entry entry, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        jsonGenerator.mo61966v(entry);
        WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(entry, JsonToken.START_OBJECT));
        m65109F(entry, jsonGenerator, serializerProvider);
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
    }

    /* JADX INFO: renamed from: H */
    public MapEntrySerializer m65111H(Object obj, boolean z2) {
        return (this.f71245n == obj && this.f71246o == z2) ? this : new MapEntrySerializer(this, this.f71236d, this.f71243l, this.f71241j, this.f71242k, obj, z2);
    }

    /* JADX INFO: renamed from: I */
    public MapEntrySerializer m65112I(BeanProperty beanProperty, JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2, Object obj, boolean z2) {
        return new MapEntrySerializer(this, beanProperty, this.f71243l, jsonSerializer, jsonSerializer2, obj, z2);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerMo63410x0;
        JsonSerializer jsonSerializerMo63410x1;
        Object obj;
        boolean zMo63397o0;
        JsonInclude.Value valueMo62970d;
        JsonInclude.Include includeM61801f;
        AnnotationIntrospector annotationIntrospectorM63383Z = serializerProvider.m63383Z();
        Object objM65478b = null;
        AnnotatedMember annotatedMemberMo62967a = beanProperty == null ? null : beanProperty.mo62967a();
        if (annotatedMemberMo62967a == null || annotationIntrospectorM63383Z == null) {
            jsonSerializerMo63410x0 = null;
            jsonSerializerMo63410x1 = null;
        } else {
            Object objMo62927x = annotationIntrospectorM63383Z.mo62927x(annotatedMemberMo62967a);
            jsonSerializerMo63410x1 = objMo62927x != null ? serializerProvider.mo63410x0(annotatedMemberMo62967a, objMo62927x) : null;
            Object objMo62897g = annotationIntrospectorM63383Z.mo62897g(annotatedMemberMo62967a);
            jsonSerializerMo63410x0 = objMo62897g != null ? serializerProvider.mo63410x0(annotatedMemberMo62967a, objMo62897g) : null;
        }
        if (jsonSerializerMo63410x0 == null) {
            jsonSerializerMo63410x0 = this.f71242k;
        }
        JsonSerializer jsonSerializerM65311o = m65311o(serializerProvider, beanProperty, jsonSerializerMo63410x0);
        if (jsonSerializerM65311o == null && this.f71237f && !this.f71240i.m63106K()) {
            jsonSerializerM65311o = serializerProvider.m63366I(this.f71240i, beanProperty);
        }
        JsonSerializer jsonSerializer = jsonSerializerM65311o;
        if (jsonSerializerMo63410x1 == null) {
            jsonSerializerMo63410x1 = this.f71241j;
        }
        JsonSerializer jsonSerializerM63368K = jsonSerializerMo63410x1 == null ? serializerProvider.m63368K(this.f71239h, beanProperty) : serializerProvider.m63395m0(jsonSerializerMo63410x1, beanProperty);
        Object obj2 = this.f71245n;
        boolean z2 = this.f71246o;
        if (beanProperty == null || (valueMo62970d = beanProperty.mo62970d(serializerProvider.mo62982m(), null)) == null || (includeM61801f = valueMo62970d.m61801f()) == JsonInclude.Include.USE_DEFAULTS) {
            obj = obj2;
            zMo63397o0 = z2;
        } else {
            int i3 = C95221.f71247a[includeM61801f.ordinal()];
            if (i3 == 1) {
                objM65478b = BeanUtil.m65478b(this.f71240i);
                if (objM65478b != null && objM65478b.getClass().isArray()) {
                    objM65478b = ArrayBuilders.m65460a(objM65478b);
                }
            } else if (i3 != 2) {
                if (i3 == 3) {
                    objM65478b = f71235p;
                } else if (i3 == 4) {
                    objM65478b = serializerProvider.mo63396n0(null, valueMo62970d.m61800e());
                    if (objM65478b != null) {
                        zMo63397o0 = serializerProvider.mo63397o0(objM65478b);
                        obj = objM65478b;
                    }
                } else if (i3 != 5) {
                    obj = null;
                    zMo63397o0 = false;
                }
            } else if (this.f71240i.mo62772c()) {
                objM65478b = f71235p;
            }
            obj = objM65478b;
            zMo63397o0 = true;
        }
        return m65112I(beanProperty, jsonSerializerM63368K, jsonSerializer, obj, zMo63397o0);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: x */
    public ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
        return new MapEntrySerializer(this, this.f71236d, typeSerializer, this.f71241j, this.f71242k, this.f71245n, this.f71246o);
    }
}
