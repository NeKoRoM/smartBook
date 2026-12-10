package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.ser.PropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.BeanUtil;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.IgnorePropertiesUtil;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
@JacksonStdImpl
public class MapSerializer extends ContainerSerializer<Map<?, ?>> implements ContextualSerializer {

    /* JADX INFO: renamed from: t */
    protected static final JavaType f71342t = TypeFactory.m65410R();

    /* JADX INFO: renamed from: u */
    public static final Object f71343u = JsonInclude.Include.NON_EMPTY;

    /* JADX INFO: renamed from: d */
    protected final BeanProperty f71344d;

    /* JADX INFO: renamed from: f */
    protected final boolean f71345f;

    /* JADX INFO: renamed from: g */
    protected final JavaType f71346g;

    /* JADX INFO: renamed from: h */
    protected final JavaType f71347h;

    /* JADX INFO: renamed from: i */
    protected JsonSerializer f71348i;

    /* JADX INFO: renamed from: j */
    protected JsonSerializer f71349j;

    /* JADX INFO: renamed from: k */
    protected final TypeSerializer f71350k;

    /* JADX INFO: renamed from: l */
    protected PropertySerializerMap f71351l;

    /* JADX INFO: renamed from: m */
    protected final Set f71352m;

    /* JADX INFO: renamed from: n */
    protected final Set f71353n;

    /* JADX INFO: renamed from: o */
    protected final Object f71354o;

    /* JADX INFO: renamed from: p */
    protected final Object f71355p;

    /* JADX INFO: renamed from: q */
    protected final boolean f71356q;

    /* JADX INFO: renamed from: r */
    protected final IgnorePropertiesUtil.Checker f71357r;

    /* JADX INFO: renamed from: s */
    protected final boolean f71358s;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ser.std.MapSerializer$1 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C95261 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71359a;

        static {
            int[] iArr = new int[JsonInclude.Include.values().length];
            f71359a = iArr;
            try {
                iArr[JsonInclude.Include.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71359a[JsonInclude.Include.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71359a[JsonInclude.Include.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71359a[JsonInclude.Include.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71359a[JsonInclude.Include.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71359a[JsonInclude.Include.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    protected MapSerializer(MapSerializer mapSerializer, BeanProperty beanProperty, JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2, Set set, Set set2) {
        super(Map.class, false);
        set = (set == null || set.isEmpty()) ? null : set;
        this.f71352m = set;
        this.f71353n = set2;
        this.f71346g = mapSerializer.f71346g;
        this.f71347h = mapSerializer.f71347h;
        this.f71345f = mapSerializer.f71345f;
        this.f71350k = mapSerializer.f71350k;
        this.f71348i = jsonSerializer;
        this.f71349j = jsonSerializer2;
        this.f71351l = PropertySerializerMap.m65116c();
        this.f71344d = beanProperty;
        this.f71354o = mapSerializer.f71354o;
        this.f71358s = mapSerializer.f71358s;
        this.f71355p = mapSerializer.f71355p;
        this.f71356q = mapSerializer.f71356q;
        this.f71357r = IgnorePropertiesUtil.m65593a(set, set2);
    }

    protected MapSerializer(MapSerializer mapSerializer, TypeSerializer typeSerializer, Object obj, boolean z2) {
        super(Map.class, false);
        this.f71352m = mapSerializer.f71352m;
        this.f71353n = mapSerializer.f71353n;
        this.f71346g = mapSerializer.f71346g;
        this.f71347h = mapSerializer.f71347h;
        this.f71345f = mapSerializer.f71345f;
        this.f71350k = typeSerializer;
        this.f71348i = mapSerializer.f71348i;
        this.f71349j = mapSerializer.f71349j;
        this.f71351l = mapSerializer.f71351l;
        this.f71344d = mapSerializer.f71344d;
        this.f71354o = mapSerializer.f71354o;
        this.f71358s = mapSerializer.f71358s;
        this.f71355p = obj;
        this.f71356q = z2;
        this.f71357r = mapSerializer.f71357r;
    }

    protected MapSerializer(MapSerializer mapSerializer, Object obj, boolean z2) {
        super(Map.class, false);
        this.f71352m = mapSerializer.f71352m;
        this.f71353n = mapSerializer.f71353n;
        this.f71346g = mapSerializer.f71346g;
        this.f71347h = mapSerializer.f71347h;
        this.f71345f = mapSerializer.f71345f;
        this.f71350k = mapSerializer.f71350k;
        this.f71348i = mapSerializer.f71348i;
        this.f71349j = mapSerializer.f71349j;
        this.f71351l = PropertySerializerMap.m65116c();
        this.f71344d = mapSerializer.f71344d;
        this.f71354o = obj;
        this.f71358s = z2;
        this.f71355p = mapSerializer.f71355p;
        this.f71356q = mapSerializer.f71356q;
        this.f71357r = mapSerializer.f71357r;
    }

    protected MapSerializer(Set set, Set set2, JavaType javaType, JavaType javaType2, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2) {
        super(Map.class, false);
        set = (set == null || set.isEmpty()) ? null : set;
        this.f71352m = set;
        this.f71353n = set2;
        this.f71346g = javaType;
        this.f71347h = javaType2;
        this.f71345f = z2;
        this.f71350k = typeSerializer;
        this.f71348i = jsonSerializer;
        this.f71349j = jsonSerializer2;
        this.f71351l = PropertySerializerMap.m65116c();
        this.f71344d = null;
        this.f71354o = null;
        this.f71358s = false;
        this.f71355p = null;
        this.f71356q = false;
        this.f71357r = IgnorePropertiesUtil.m65593a(set, set2);
    }

    /* JADX INFO: renamed from: D */
    private final JsonSerializer m65219D(SerializerProvider serializerProvider, Object obj) {
        Class<?> cls = obj.getClass();
        JsonSerializer jsonSerializerMo65125j = this.f71351l.mo65125j(cls);
        if (jsonSerializerMo65125j != null) {
            return jsonSerializerMo65125j;
        }
        return this.f71347h.mo63139y() ? m65223B(this.f71351l, serializerProvider.m63360C(this.f71347h, cls), serializerProvider) : m65224C(this.f71351l, cls, serializerProvider);
    }

    /* JADX INFO: renamed from: I */
    public static MapSerializer m65220I(Set set, JavaType javaType, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2, Object obj) {
        return m65221J(set, null, javaType, z2, typeSerializer, jsonSerializer, jsonSerializer2, obj);
    }

    /* JADX INFO: renamed from: J */
    public static MapSerializer m65221J(Set set, Set set2, JavaType javaType, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2, Object obj) {
        JavaType javaTypeM65410R;
        JavaType javaType2;
        boolean z3;
        if (javaType == null) {
            javaType2 = f71342t;
            javaTypeM65410R = javaType2;
        } else {
            JavaType javaTypeMo63132r = javaType.mo63132r();
            javaTypeM65410R = javaType.m63096A(Properties.class) ? TypeFactory.m65410R() : javaType.mo63127m();
            javaType2 = javaTypeMo63132r;
        }
        boolean z4 = false;
        if (z2) {
            z3 = javaTypeM65410R.m63133s() == Object.class ? false : z2;
        } else {
            if (javaTypeM65410R != null && javaTypeM65410R.m63104I()) {
                z4 = true;
            }
            z3 = z4;
        }
        MapSerializer mapSerializer = new MapSerializer(set, set2, javaType2, javaTypeM65410R, z3, typeSerializer, jsonSerializer, jsonSerializer2);
        return obj != null ? mapSerializer.m65241W(obj) : mapSerializer;
    }

    /* JADX INFO: renamed from: A */
    protected void m65222A(String str) {
        ClassUtil.m65535n0(MapSerializer.class, this, str);
    }

    /* JADX INFO: renamed from: B */
    protected final JsonSerializer m65223B(PropertySerializerMap propertySerializerMap, JavaType javaType, SerializerProvider serializerProvider) {
        PropertySerializerMap.SerializerAndMapResult serializerAndMapResultM65122g = propertySerializerMap.m65122g(javaType, serializerProvider, this.f71344d);
        PropertySerializerMap propertySerializerMap2 = serializerAndMapResultM65122g.f71263b;
        if (propertySerializerMap != propertySerializerMap2) {
            this.f71351l = propertySerializerMap2;
        }
        return serializerAndMapResultM65122g.f71262a;
    }

    /* JADX INFO: renamed from: C */
    protected final JsonSerializer m65224C(PropertySerializerMap propertySerializerMap, Class cls, SerializerProvider serializerProvider) {
        PropertySerializerMap.SerializerAndMapResult serializerAndMapResultM65123h = propertySerializerMap.m65123h(cls, serializerProvider, this.f71344d);
        PropertySerializerMap propertySerializerMap2 = serializerAndMapResultM65123h.f71263b;
        if (propertySerializerMap != propertySerializerMap2) {
            this.f71351l = propertySerializerMap2;
        }
        return serializerAndMapResultM65123h.f71262a;
    }

    /* JADX INFO: renamed from: E */
    protected boolean m65225E(Map map) {
        return (map instanceof HashMap) && map.containsKey(null);
    }

    /* JADX INFO: renamed from: F */
    protected Map m65226F(Map map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (map instanceof SortedMap) {
            return map;
        }
        if (!m65225E(map)) {
            return new TreeMap(map);
        }
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                m65228H(jsonGenerator, serializerProvider, entry.getValue());
            } else {
                treeMap.put(key, entry.getValue());
            }
        }
        return treeMap;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public MapSerializer mo65038x(TypeSerializer typeSerializer) {
        if (this.f71350k == typeSerializer) {
            return this;
        }
        m65222A("_withValueTypeSerializer");
        return new MapSerializer(this, typeSerializer, this.f71355p, this.f71356q);
    }

    /* JADX INFO: renamed from: H */
    protected void m65228H(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, Object obj) throws IOException {
        JsonSerializer jsonSerializerM65219D;
        JsonSerializer jsonSerializerM63370M = serializerProvider.m63370M(this.f71346g, this.f71344d);
        if (obj != null) {
            jsonSerializerM65219D = this.f71349j;
            if (jsonSerializerM65219D == null) {
                jsonSerializerM65219D = m65219D(serializerProvider, obj);
            }
            Object obj2 = this.f71355p;
            if (obj2 == f71343u) {
                if (jsonSerializerM65219D.mo63177d(serializerProvider, obj)) {
                    return;
                }
            } else if (obj2 != null && obj2.equals(obj)) {
                return;
            }
        } else if (this.f71356q) {
            return;
        } else {
            jsonSerializerM65219D = serializerProvider.m63386c0();
        }
        try {
            jsonSerializerM63370M.mo63179f(null, jsonGenerator, serializerProvider);
            jsonSerializerM65219D.mo63179f(obj, jsonGenerator, serializerProvider);
        } catch (Exception e3) {
            m65319w(serializerProvider, e3, obj, "");
        }
    }

    /* JADX INFO: renamed from: K */
    public JavaType m65229K() {
        return this.f71347h;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, Map map) {
        if (map.isEmpty()) {
            return true;
        }
        Object obj = this.f71355p;
        if (obj == null && !this.f71356q) {
            return false;
        }
        JsonSerializer jsonSerializer = this.f71349j;
        boolean z2 = f71343u == obj;
        if (jsonSerializer != null) {
            for (Object obj2 : map.values()) {
                if (obj2 == null) {
                    if (!this.f71356q) {
                        return false;
                    }
                } else if (z2) {
                    if (!jsonSerializer.mo63177d(serializerProvider, obj2)) {
                        return false;
                    }
                } else if (obj == null || !obj.equals(map)) {
                    return false;
                }
            }
            return true;
        }
        for (Object obj3 : map.values()) {
            if (obj3 != null) {
                try {
                    JsonSerializer jsonSerializerM65219D = m65219D(serializerProvider, obj3);
                    if (z2) {
                        if (!jsonSerializerM65219D.mo63177d(serializerProvider, obj3)) {
                            return false;
                        }
                    } else if (obj == null || !obj.equals(map)) {
                        return false;
                    }
                } catch (DatabindException unused) {
                }
            } else if (!this.f71356q) {
                return false;
            }
        }
        return true;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void mo63179f(Map map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.mo61904B1(map);
        m65239U(map, jsonGenerator, serializerProvider);
        jsonGenerator.mo61968w0();
    }

    /* JADX INFO: renamed from: N */
    public void m65232N(Map map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        Object obj = null;
        if (this.f71350k != null) {
            m65237S(map, jsonGenerator, serializerProvider, null);
            return;
        }
        JsonSerializer jsonSerializer = this.f71348i;
        try {
            Object key = null;
            for (Map.Entry entry : map.entrySet()) {
                try {
                    Object value = entry.getValue();
                    key = entry.getKey();
                    if (key == null) {
                        serializerProvider.m63370M(this.f71346g, this.f71344d).mo63179f(null, jsonGenerator, serializerProvider);
                    } else {
                        IgnorePropertiesUtil.Checker checker = this.f71357r;
                        if (checker == null || !checker.m65597b(key)) {
                            jsonSerializer.mo63179f(key, jsonGenerator, serializerProvider);
                        }
                    }
                    if (value == null) {
                        serializerProvider.m63364G(jsonGenerator);
                    } else {
                        JsonSerializer jsonSerializerM65219D = this.f71349j;
                        if (jsonSerializerM65219D == null) {
                            jsonSerializerM65219D = m65219D(serializerProvider, value);
                        }
                        jsonSerializerM65219D.mo63179f(value, jsonGenerator, serializerProvider);
                    }
                } catch (Exception e3) {
                    e = e3;
                    obj = key;
                    m65319w(serializerProvider, e, map, String.valueOf(obj));
                    return;
                }
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: O */
    public void m65233O(Map map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, JsonSerializer jsonSerializer) throws IOException {
        JsonSerializer jsonSerializer2 = this.f71348i;
        TypeSerializer typeSerializer = this.f71350k;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            IgnorePropertiesUtil.Checker checker = this.f71357r;
            if (checker == null || !checker.m65597b(key)) {
                if (key == null) {
                    serializerProvider.m63370M(this.f71346g, this.f71344d).mo63179f(null, jsonGenerator, serializerProvider);
                } else {
                    jsonSerializer2.mo63179f(key, jsonGenerator, serializerProvider);
                }
                Object value = entry.getValue();
                if (value == null) {
                    serializerProvider.m63364G(jsonGenerator);
                } else if (typeSerializer == null) {
                    try {
                        jsonSerializer.mo63179f(value, jsonGenerator, serializerProvider);
                    } catch (Exception e3) {
                        m65319w(serializerProvider, e3, map, String.valueOf(key));
                    }
                } else {
                    jsonSerializer.mo63180g(value, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public void m65234P(SerializerProvider serializerProvider, JsonGenerator jsonGenerator, Object obj, Map map, PropertyFilter propertyFilter, Object obj2) throws IOException {
        JsonSerializer jsonSerializerM63386c0;
        MapProperty mapProperty = new MapProperty(this.f71350k, this.f71344d);
        boolean z2 = f71343u == obj2;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            IgnorePropertiesUtil.Checker checker = this.f71357r;
            if (checker == null || !checker.m65597b(key)) {
                JsonSerializer jsonSerializerM63370M = key == null ? serializerProvider.m63370M(this.f71346g, this.f71344d) : this.f71348i;
                Object value = entry.getValue();
                if (value != null) {
                    jsonSerializerM63386c0 = this.f71349j;
                    if (jsonSerializerM63386c0 == null) {
                        jsonSerializerM63386c0 = m65219D(serializerProvider, value);
                    }
                    if (z2) {
                        if (!jsonSerializerM63386c0.mo63177d(serializerProvider, value)) {
                            mapProperty.m65218j(key, value, jsonSerializerM63370M, jsonSerializerM63386c0);
                            propertyFilter.mo65059b(obj, jsonGenerator, serializerProvider, mapProperty);
                        }
                    } else if (obj2 == null || !obj2.equals(value)) {
                        mapProperty.m65218j(key, value, jsonSerializerM63370M, jsonSerializerM63386c0);
                        propertyFilter.mo65059b(obj, jsonGenerator, serializerProvider, mapProperty);
                    }
                } else if (!this.f71356q) {
                    jsonSerializerM63386c0 = serializerProvider.m63386c0();
                    mapProperty.m65218j(key, value, jsonSerializerM63370M, jsonSerializerM63386c0);
                    try {
                        propertyFilter.mo65059b(obj, jsonGenerator, serializerProvider, mapProperty);
                    } catch (Exception e3) {
                        m65319w(serializerProvider, e3, map, String.valueOf(key));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m65235Q(Map map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, PropertyFilter propertyFilter, Object obj) throws IOException {
        JsonSerializer jsonSerializerM63386c0;
        MapProperty mapProperty = new MapProperty(this.f71350k, this.f71344d);
        boolean z2 = f71343u == obj;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            IgnorePropertiesUtil.Checker checker = this.f71357r;
            if (checker == null || !checker.m65597b(key)) {
                JsonSerializer jsonSerializerM63370M = key == null ? serializerProvider.m63370M(this.f71346g, this.f71344d) : this.f71348i;
                Object value = entry.getValue();
                if (value != null) {
                    jsonSerializerM63386c0 = this.f71349j;
                    if (jsonSerializerM63386c0 == null) {
                        jsonSerializerM63386c0 = m65219D(serializerProvider, value);
                    }
                    if (z2) {
                        if (!jsonSerializerM63386c0.mo63177d(serializerProvider, value)) {
                            mapProperty.m65218j(key, value, jsonSerializerM63370M, jsonSerializerM63386c0);
                            propertyFilter.mo65059b(map, jsonGenerator, serializerProvider, mapProperty);
                        }
                    } else if (obj == null || !obj.equals(value)) {
                        mapProperty.m65218j(key, value, jsonSerializerM63370M, jsonSerializerM63386c0);
                        propertyFilter.mo65059b(map, jsonGenerator, serializerProvider, mapProperty);
                    }
                } else if (!this.f71356q) {
                    jsonSerializerM63386c0 = serializerProvider.m63386c0();
                    mapProperty.m65218j(key, value, jsonSerializerM63370M, jsonSerializerM63386c0);
                    try {
                        propertyFilter.mo65059b(map, jsonGenerator, serializerProvider, mapProperty);
                    } catch (Exception e3) {
                        m65319w(serializerProvider, e3, map, String.valueOf(key));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0069 A[EXC_TOP_SPLITTER, PHI: r5
      0x0069: PHI (r5v3 com.fasterxml.jackson.databind.JsonSerializer) = 
      (r5v2 com.fasterxml.jackson.databind.JsonSerializer)
      (r5v5 com.fasterxml.jackson.databind.JsonSerializer)
      (r5v5 com.fasterxml.jackson.databind.JsonSerializer)
      (r5v5 com.fasterxml.jackson.databind.JsonSerializer)
     binds: [B:27:0x004a, B:33:0x005d, B:35:0x0060, B:37:0x0066] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: R */
    public void m65236R(Map map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, Object obj) throws IOException {
        JsonSerializer jsonSerializerM63370M;
        JsonSerializer jsonSerializerM63386c0;
        if (this.f71350k != null) {
            m65237S(map, jsonGenerator, serializerProvider, obj);
            return;
        }
        boolean z2 = f71343u == obj;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                jsonSerializerM63370M = serializerProvider.m63370M(this.f71346g, this.f71344d);
            } else {
                IgnorePropertiesUtil.Checker checker = this.f71357r;
                if (checker == null || !checker.m65597b(key)) {
                    jsonSerializerM63370M = this.f71348i;
                }
            }
            Object value = entry.getValue();
            if (value != null) {
                jsonSerializerM63386c0 = this.f71349j;
                if (jsonSerializerM63386c0 == null) {
                    jsonSerializerM63386c0 = m65219D(serializerProvider, value);
                }
                if (z2) {
                    if (!jsonSerializerM63386c0.mo63177d(serializerProvider, value)) {
                        jsonSerializerM63370M.mo63179f(key, jsonGenerator, serializerProvider);
                        jsonSerializerM63386c0.mo63179f(value, jsonGenerator, serializerProvider);
                    }
                } else if (obj == null || !obj.equals(value)) {
                    jsonSerializerM63370M.mo63179f(key, jsonGenerator, serializerProvider);
                    jsonSerializerM63386c0.mo63179f(value, jsonGenerator, serializerProvider);
                }
            } else if (!this.f71356q) {
                jsonSerializerM63386c0 = serializerProvider.m63386c0();
                try {
                    jsonSerializerM63370M.mo63179f(key, jsonGenerator, serializerProvider);
                    jsonSerializerM63386c0.mo63179f(value, jsonGenerator, serializerProvider);
                } catch (Exception e3) {
                    m65319w(serializerProvider, e3, map, String.valueOf(key));
                }
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public void m65237S(Map map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, Object obj) throws IOException {
        JsonSerializer jsonSerializerM63370M;
        JsonSerializer jsonSerializerM63386c0;
        boolean z2 = f71343u == obj;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                jsonSerializerM63370M = serializerProvider.m63370M(this.f71346g, this.f71344d);
            } else {
                IgnorePropertiesUtil.Checker checker = this.f71357r;
                if (checker == null || !checker.m65597b(key)) {
                    jsonSerializerM63370M = this.f71348i;
                }
            }
            Object value = entry.getValue();
            if (value != null) {
                jsonSerializerM63386c0 = this.f71349j;
                if (jsonSerializerM63386c0 == null) {
                    jsonSerializerM63386c0 = m65219D(serializerProvider, value);
                }
                if (z2) {
                    if (!jsonSerializerM63386c0.mo63177d(serializerProvider, value)) {
                        jsonSerializerM63370M.mo63179f(key, jsonGenerator, serializerProvider);
                        jsonSerializerM63386c0.mo63180g(value, jsonGenerator, serializerProvider, this.f71350k);
                    }
                } else if (obj == null || !obj.equals(value)) {
                    jsonSerializerM63370M.mo63179f(key, jsonGenerator, serializerProvider);
                    jsonSerializerM63386c0.mo63180g(value, jsonGenerator, serializerProvider, this.f71350k);
                }
            } else if (!this.f71356q) {
                jsonSerializerM63386c0 = serializerProvider.m63386c0();
                jsonSerializerM63370M.mo63179f(key, jsonGenerator, serializerProvider);
                try {
                    jsonSerializerM63386c0.mo63180g(value, jsonGenerator, serializerProvider, this.f71350k);
                } catch (Exception e3) {
                    m65319w(serializerProvider, e3, map, String.valueOf(key));
                }
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public void mo63180g(Map map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        jsonGenerator.mo61966v(map);
        WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(map, JsonToken.START_OBJECT));
        m65239U(map, jsonGenerator, serializerProvider);
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
    }

    /* JADX INFO: renamed from: U */
    public void m65239U(Map map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        PropertyFilter propertyFilterM65316t;
        if (map.isEmpty()) {
            return;
        }
        if (this.f71358s || serializerProvider.m63399q0(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS)) {
            map = m65226F(map, jsonGenerator, serializerProvider);
        }
        Map map2 = map;
        Object obj = this.f71354o;
        if (obj != null && (propertyFilterM65316t = m65316t(serializerProvider, obj, map2)) != null) {
            m65235Q(map2, jsonGenerator, serializerProvider, propertyFilterM65316t, this.f71355p);
            return;
        }
        Object obj2 = this.f71355p;
        if (obj2 != null || this.f71356q) {
            m65236R(map2, jsonGenerator, serializerProvider, obj2);
            return;
        }
        JsonSerializer jsonSerializer = this.f71349j;
        if (jsonSerializer != null) {
            m65233O(map2, jsonGenerator, serializerProvider, jsonSerializer);
        } else {
            m65232N(map2, jsonGenerator, serializerProvider);
        }
    }

    /* JADX INFO: renamed from: V */
    public MapSerializer m65240V(Object obj, boolean z2) {
        if (obj == this.f71355p && z2 == this.f71356q) {
            return this;
        }
        m65222A("withContentInclusion");
        return new MapSerializer(this, this.f71350k, obj, z2);
    }

    /* JADX INFO: renamed from: W */
    public MapSerializer m65241W(Object obj) {
        if (this.f71354o == obj) {
            return this;
        }
        m65222A("withFilterId");
        return new MapSerializer(this, obj, this.f71358s);
    }

    /* JADX INFO: renamed from: X */
    public MapSerializer m65242X(BeanProperty beanProperty, JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2, Set set, Set set2, boolean z2) {
        m65222A("withResolved");
        MapSerializer mapSerializer = new MapSerializer(this, beanProperty, jsonSerializer, jsonSerializer2, set, set2);
        return z2 != mapSerializer.f71358s ? new MapSerializer(mapSerializer, this.f71354o, z2) : mapSerializer;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerMo63410x0;
        JsonSerializer jsonSerializerMo63410x1;
        Set set;
        Set set2;
        boolean zEquals;
        JsonInclude.Include includeM61801f;
        Object objMo62916r;
        Boolean boolM61769e;
        AnnotationIntrospector annotationIntrospectorM63383Z = serializerProvider.m63383Z();
        Object objM65478b = null;
        AnnotatedMember annotatedMemberMo62967a = beanProperty == null ? null : beanProperty.mo62967a();
        if (StdSerializer.m65308k(annotatedMemberMo62967a, annotationIntrospectorM63383Z)) {
            Object objMo62927x = annotationIntrospectorM63383Z.mo62927x(annotatedMemberMo62967a);
            jsonSerializerMo63410x0 = objMo62927x != null ? serializerProvider.mo63410x0(annotatedMemberMo62967a, objMo62927x) : null;
            Object objMo62897g = annotationIntrospectorM63383Z.mo62897g(annotatedMemberMo62967a);
            jsonSerializerMo63410x1 = objMo62897g != null ? serializerProvider.mo63410x0(annotatedMemberMo62967a, objMo62897g) : null;
        } else {
            jsonSerializerMo63410x0 = null;
            jsonSerializerMo63410x1 = null;
        }
        if (jsonSerializerMo63410x1 == null) {
            jsonSerializerMo63410x1 = this.f71349j;
        }
        JsonSerializer jsonSerializerM65311o = m65311o(serializerProvider, beanProperty, jsonSerializerMo63410x1);
        if (jsonSerializerM65311o == null && this.f71345f && !this.f71347h.m63106K()) {
            jsonSerializerM65311o = serializerProvider.m63366I(this.f71347h, beanProperty);
        }
        JsonSerializer jsonSerializer = jsonSerializerM65311o;
        if (jsonSerializerMo63410x0 == null) {
            jsonSerializerMo63410x0 = this.f71348i;
        }
        JsonSerializer jsonSerializerM63368K = jsonSerializerMo63410x0 == null ? serializerProvider.m63368K(this.f71346g, beanProperty) : serializerProvider.m63395m0(jsonSerializerMo63410x0, beanProperty);
        Set hashSet = this.f71352m;
        Set hashSet2 = this.f71353n;
        boolean zMo63397o0 = false;
        if (StdSerializer.m65308k(annotatedMemberMo62967a, annotationIntrospectorM63383Z)) {
            SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
            Set setM61791i = annotationIntrospectorM63383Z.mo62871M(serializationConfigMo62982m, annotatedMemberMo62967a).m61791i();
            if (StdSerializer.m65309m(setM61791i)) {
                hashSet = hashSet == null ? new HashSet() : new HashSet(hashSet);
                Iterator it = setM61791i.iterator();
                while (it.hasNext()) {
                    hashSet.add((String) it.next());
                }
            }
            Set setM61812e = annotationIntrospectorM63383Z.mo62874P(serializationConfigMo62982m, annotatedMemberMo62967a).m61812e();
            if (setM61812e != null) {
                hashSet2 = hashSet2 == null ? new HashSet() : new HashSet(hashSet2);
                Iterator it2 = setM61812e.iterator();
                while (it2.hasNext()) {
                    hashSet2.add((String) it2.next());
                }
            }
            zEquals = Boolean.TRUE.equals(annotationIntrospectorM63383Z.mo62883Y(annotatedMemberMo62967a));
            set = hashSet;
            set2 = hashSet2;
        } else {
            set = hashSet;
            set2 = hashSet2;
            zEquals = false;
        }
        JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, Map.class);
        MapSerializer mapSerializerM65242X = m65242X(beanProperty, jsonSerializerM63368K, jsonSerializer, set, set2, (valueM65314r == null || (boolM61769e = valueM65314r.m61769e(JsonFormat.Feature.WRITE_SORTED_MAP_ENTRIES)) == null) ? zEquals : boolM61769e.booleanValue());
        if (annotatedMemberMo62967a != null && (objMo62916r = annotationIntrospectorM63383Z.mo62916r(annotatedMemberMo62967a)) != null) {
            mapSerializerM65242X = mapSerializerM65242X.m65241W(objMo62916r);
        }
        JsonInclude.Value valueM65315s = m65315s(serializerProvider, beanProperty, Map.class);
        if (valueM65315s == null || (includeM61801f = valueM65315s.m61801f()) == JsonInclude.Include.USE_DEFAULTS) {
            return mapSerializerM65242X;
        }
        int i3 = C95261.f71359a[includeM61801f.ordinal()];
        if (i3 == 1) {
            objM65478b = BeanUtil.m65478b(this.f71347h);
            if (objM65478b != null && objM65478b.getClass().isArray()) {
                objM65478b = ArrayBuilders.m65460a(objM65478b);
            }
        } else if (i3 != 2) {
            if (i3 != 3) {
                if (i3 == 4) {
                    objM65478b = serializerProvider.mo63396n0(null, valueM65315s.m61800e());
                    if (objM65478b != null) {
                        zMo63397o0 = serializerProvider.mo63397o0(objM65478b);
                    }
                } else if (i3 == 5) {
                }
                return mapSerializerM65242X.m65240V(objM65478b, zMo63397o0);
            }
            objM65478b = f71343u;
        } else if (this.f71347h.mo62772c()) {
            objM65478b = f71343u;
        }
        zMo63397o0 = true;
        return mapSerializerM65242X.m65240V(objM65478b, zMo63397o0);
    }
}
