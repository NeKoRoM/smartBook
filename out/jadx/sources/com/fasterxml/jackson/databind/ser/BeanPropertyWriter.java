package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.p195io.SerializedString;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap;
import com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@JacksonStdImpl
public class BeanPropertyWriter extends PropertyWriter implements Serializable {

    /* JADX INFO: renamed from: v */
    public static final Object f71186v = JsonInclude.Include.NON_EMPTY;

    /* JADX INFO: renamed from: d */
    protected final SerializedString f71187d;

    /* JADX INFO: renamed from: f */
    protected final PropertyName f71188f;

    /* JADX INFO: renamed from: g */
    protected final JavaType f71189g;

    /* JADX INFO: renamed from: h */
    protected final JavaType f71190h;

    /* JADX INFO: renamed from: i */
    protected JavaType f71191i;

    /* JADX INFO: renamed from: j */
    protected final transient Annotations f71192j;

    /* JADX INFO: renamed from: k */
    protected final AnnotatedMember f71193k;

    /* JADX INFO: renamed from: l */
    protected transient Method f71194l;

    /* JADX INFO: renamed from: m */
    protected transient Field f71195m;

    /* JADX INFO: renamed from: n */
    protected JsonSerializer f71196n;

    /* JADX INFO: renamed from: o */
    protected JsonSerializer f71197o;

    /* JADX INFO: renamed from: p */
    protected TypeSerializer f71198p;

    /* JADX INFO: renamed from: q */
    protected transient PropertySerializerMap f71199q;

    /* JADX INFO: renamed from: r */
    protected final boolean f71200r;

    /* JADX INFO: renamed from: s */
    protected final Object f71201s;

    /* JADX INFO: renamed from: t */
    protected final Class[] f71202t;

    /* JADX INFO: renamed from: u */
    protected transient HashMap f71203u;

    public BeanPropertyWriter(BeanPropertyDefinition beanPropertyDefinition, AnnotatedMember annotatedMember, Annotations annotations, JavaType javaType, JsonSerializer jsonSerializer, TypeSerializer typeSerializer, JavaType javaType2, boolean z2, Object obj, Class[] clsArr) {
        super(beanPropertyDefinition);
        this.f71193k = annotatedMember;
        this.f71192j = annotations;
        this.f71187d = new SerializedString(beanPropertyDefinition.getName());
        this.f71188f = beanPropertyDefinition.mo64575y();
        this.f71189g = javaType;
        this.f71196n = jsonSerializer;
        this.f71199q = jsonSerializer == null ? PropertySerializerMap.m65116c() : null;
        this.f71198p = typeSerializer;
        this.f71190h = javaType2;
        if (annotatedMember instanceof AnnotatedField) {
            this.f71194l = null;
            this.f71195m = (Field) annotatedMember.mo64451n();
        } else if (annotatedMember instanceof AnnotatedMethod) {
            this.f71194l = (Method) annotatedMember.mo64451n();
            this.f71195m = null;
        } else {
            this.f71194l = null;
            this.f71195m = null;
        }
        this.f71200r = z2;
        this.f71201s = obj;
        this.f71197o = null;
        this.f71202t = clsArr;
    }

    protected BeanPropertyWriter(BeanPropertyWriter beanPropertyWriter) {
        this(beanPropertyWriter, beanPropertyWriter.f71187d);
    }

    protected BeanPropertyWriter(BeanPropertyWriter beanPropertyWriter, SerializedString serializedString) {
        super(beanPropertyWriter);
        this.f71187d = serializedString;
        this.f71188f = beanPropertyWriter.f71188f;
        this.f71193k = beanPropertyWriter.f71193k;
        this.f71192j = beanPropertyWriter.f71192j;
        this.f71189g = beanPropertyWriter.f71189g;
        this.f71194l = beanPropertyWriter.f71194l;
        this.f71195m = beanPropertyWriter.f71195m;
        this.f71196n = beanPropertyWriter.f71196n;
        this.f71197o = beanPropertyWriter.f71197o;
        if (beanPropertyWriter.f71203u != null) {
            this.f71203u = new HashMap(beanPropertyWriter.f71203u);
        }
        this.f71190h = beanPropertyWriter.f71190h;
        this.f71199q = beanPropertyWriter.f71199q;
        this.f71200r = beanPropertyWriter.f71200r;
        this.f71201s = beanPropertyWriter.f71201s;
        this.f71202t = beanPropertyWriter.f71202t;
        this.f71198p = beanPropertyWriter.f71198p;
        this.f71191i = beanPropertyWriter.f71191i;
    }

    protected BeanPropertyWriter(BeanPropertyWriter beanPropertyWriter, PropertyName propertyName) {
        super(beanPropertyWriter);
        this.f71187d = new SerializedString(propertyName.m63331c());
        this.f71188f = beanPropertyWriter.f71188f;
        this.f71192j = beanPropertyWriter.f71192j;
        this.f71189g = beanPropertyWriter.f71189g;
        this.f71193k = beanPropertyWriter.f71193k;
        this.f71194l = beanPropertyWriter.f71194l;
        this.f71195m = beanPropertyWriter.f71195m;
        this.f71196n = beanPropertyWriter.f71196n;
        this.f71197o = beanPropertyWriter.f71197o;
        if (beanPropertyWriter.f71203u != null) {
            this.f71203u = new HashMap(beanPropertyWriter.f71203u);
        }
        this.f71190h = beanPropertyWriter.f71190h;
        this.f71199q = beanPropertyWriter.f71199q;
        this.f71200r = beanPropertyWriter.f71200r;
        this.f71201s = beanPropertyWriter.f71201s;
        this.f71202t = beanPropertyWriter.f71202t;
        this.f71198p = beanPropertyWriter.f71198p;
        this.f71191i = beanPropertyWriter.f71191i;
    }

    /* JADX INFO: renamed from: A */
    public void m64963A(JavaType javaType) {
        this.f71191i = javaType;
    }

    /* JADX INFO: renamed from: B */
    public BeanPropertyWriter m64964B(NameTransformer nameTransformer) {
        return new UnwrappingBeanPropertyWriter(this, nameTransformer);
    }

    /* JADX INFO: renamed from: C */
    public boolean m64965C() {
        return this.f71200r;
    }

    /* JADX INFO: renamed from: D */
    public boolean m64966D(PropertyName propertyName) {
        PropertyName propertyName2 = this.f71188f;
        if (propertyName2 != null) {
            return propertyName2.equals(propertyName);
        }
        return propertyName.m63334f(this.f71187d.getValue()) && !propertyName.m63332d();
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: a */
    public AnnotatedMember mo62967a() {
        return this.f71193k;
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: b */
    public PropertyName mo62968b() {
        return new PropertyName(this.f71187d.getValue());
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter
    /* JADX INFO: renamed from: g */
    public void mo64967g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Method method = this.f71194l;
        Object objInvoke = method == null ? this.f71195m.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
            if (this.f71197o != null) {
                jsonGenerator.mo61974z0(this.f71187d);
                this.f71197o.mo63179f(null, jsonGenerator, serializerProvider);
                return;
            }
            return;
        }
        JsonSerializer jsonSerializerMo64969j = this.f71196n;
        if (jsonSerializerMo64969j == null) {
            Class<?> cls = objInvoke.getClass();
            PropertySerializerMap propertySerializerMap = this.f71199q;
            JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
            jsonSerializerMo64969j = jsonSerializerMo65125j == null ? mo64969j(propertySerializerMap, cls, serializerProvider) : jsonSerializerMo65125j;
        }
        Object obj2 = this.f71201s;
        if (obj2 != null) {
            if (f71186v == obj2) {
                if (jsonSerializerMo64969j.mo63177d(serializerProvider, objInvoke)) {
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                return;
            }
        }
        if (objInvoke == obj && m64970k(obj, jsonGenerator, serializerProvider, jsonSerializerMo64969j)) {
            return;
        }
        jsonGenerator.mo61974z0(this.f71187d);
        TypeSerializer typeSerializer = this.f71198p;
        if (typeSerializer == null) {
            jsonSerializerMo64969j.mo63179f(objInvoke, jsonGenerator, serializerProvider);
        } else {
            jsonSerializerMo64969j.mo63180g(objInvoke, jsonGenerator, serializerProvider, typeSerializer);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter, com.fasterxml.jackson.databind.BeanProperty, com.fasterxml.jackson.databind.util.Named
    public String getName() {
        return this.f71187d.getValue();
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    public JavaType getType() {
        return this.f71189g;
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter
    /* JADX INFO: renamed from: i */
    public void mo64968i(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (jsonGenerator.mo61937g()) {
            return;
        }
        jsonGenerator.mo61940h1(this.f71187d.getValue());
    }

    /* JADX INFO: renamed from: j */
    protected JsonSerializer mo64969j(PropertySerializerMap propertySerializerMap, Class cls, SerializerProvider serializerProvider) {
        JavaType javaType = this.f71191i;
        PropertySerializerMap.SerializerAndMapResult serializerAndMapResultM65120e = javaType != null ? propertySerializerMap.m65120e(serializerProvider.m63360C(javaType, cls), serializerProvider, this) : propertySerializerMap.m65121f(cls, serializerProvider, this);
        PropertySerializerMap propertySerializerMap2 = serializerAndMapResultM65120e.f71263b;
        if (propertySerializerMap != propertySerializerMap2) {
            this.f71199q = propertySerializerMap2;
        }
        return serializerAndMapResultM65120e.f71262a;
    }

    /* JADX INFO: renamed from: k */
    protected boolean m64970k(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, JsonSerializer jsonSerializer) throws InvalidDefinitionException {
        if (jsonSerializer.mo63182j()) {
            return false;
        }
        if (serializerProvider.m63399q0(SerializationFeature.FAIL_ON_SELF_REFERENCES)) {
            if (!(jsonSerializer instanceof BeanSerializerBase)) {
                return false;
            }
            serializerProvider.mo62987r(getType(), "Direct self-reference leading to cycle");
            return false;
        }
        if (!serializerProvider.m63399q0(SerializationFeature.WRITE_SELF_REFERENCES_AS_NULL)) {
            return false;
        }
        if (this.f71197o == null) {
            return true;
        }
        if (!jsonGenerator.mo61956p().m62061f()) {
            jsonGenerator.mo61974z0(this.f71187d);
        }
        this.f71197o.mo63179f(null, jsonGenerator, serializerProvider);
        return true;
    }

    /* JADX INFO: renamed from: m */
    protected BeanPropertyWriter m64971m(PropertyName propertyName) {
        return new BeanPropertyWriter(this, propertyName);
    }

    /* JADX INFO: renamed from: n */
    public void mo64972n(JsonSerializer jsonSerializer) {
        JsonSerializer jsonSerializer2 = this.f71197o;
        if (jsonSerializer2 != null && jsonSerializer2 != jsonSerializer) {
            throw new IllegalStateException(String.format("Cannot override _nullSerializer: had a %s, trying to set to %s", ClassUtil.m65522h(this.f71197o), ClassUtil.m65522h(jsonSerializer)));
        }
        this.f71197o = jsonSerializer;
    }

    /* JADX INFO: renamed from: o */
    public void mo64973o(JsonSerializer jsonSerializer) {
        JsonSerializer jsonSerializer2 = this.f71196n;
        if (jsonSerializer2 != null && jsonSerializer2 != jsonSerializer) {
            throw new IllegalStateException(String.format("Cannot override _serializer: had a %s, trying to set to %s", ClassUtil.m65522h(this.f71196n), ClassUtil.m65522h(jsonSerializer)));
        }
        this.f71196n = jsonSerializer;
    }

    /* JADX INFO: renamed from: p */
    public void m64974p(TypeSerializer typeSerializer) {
        this.f71198p = typeSerializer;
    }

    /* JADX INFO: renamed from: q */
    public void m64975q(SerializationConfig serializationConfig) {
        this.f71193k.m64483i(serializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    /* JADX INFO: renamed from: r */
    public final Object m64976r(Object obj) {
        Method method = this.f71194l;
        return method == null ? this.f71195m.get(obj) : method.invoke(obj, null);
    }

    /* JADX INFO: renamed from: s */
    public JavaType m64977s() {
        return this.f71190h;
    }

    /* JADX INFO: renamed from: t */
    public TypeSerializer m64978t() {
        return this.f71198p;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append("property '");
        sb.append(getName());
        sb.append("' (");
        if (this.f71194l != null) {
            sb.append("via method ");
            sb.append(this.f71194l.getDeclaringClass().getName());
            sb.append("#");
            sb.append(this.f71194l.getName());
        } else if (this.f71195m != null) {
            sb.append("field \"");
            sb.append(this.f71195m.getDeclaringClass().getName());
            sb.append("#");
            sb.append(this.f71195m.getName());
        } else {
            sb.append("virtual");
        }
        if (this.f71196n == null) {
            sb.append(", no static serializer");
        } else {
            sb.append(", static serializer of type " + this.f71196n.getClass().getName());
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public Class[] m64979u() {
        return this.f71202t;
    }

    /* JADX INFO: renamed from: v */
    public boolean m64980v() {
        return this.f71197o != null;
    }

    /* JADX INFO: renamed from: w */
    public boolean m64981w() {
        return this.f71196n != null;
    }

    /* JADX INFO: renamed from: x */
    public BeanPropertyWriter mo64982x(NameTransformer nameTransformer) {
        String strMo65605c = nameTransformer.mo65605c(this.f71187d.getValue());
        return strMo65605c.equals(this.f71187d.toString()) ? this : m64971m(PropertyName.m63329a(strMo65605c));
    }

    /* JADX INFO: renamed from: y */
    public void mo64983y(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Method method = this.f71194l;
        Object objInvoke = method == null ? this.f71195m.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
            JsonSerializer jsonSerializer = this.f71197o;
            if (jsonSerializer != null) {
                jsonSerializer.mo63179f(null, jsonGenerator, serializerProvider);
                return;
            } else {
                jsonGenerator.mo61906D0();
                return;
            }
        }
        JsonSerializer jsonSerializerMo64969j = this.f71196n;
        if (jsonSerializerMo64969j == null) {
            Class<?> cls = objInvoke.getClass();
            PropertySerializerMap propertySerializerMap = this.f71199q;
            JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
            jsonSerializerMo64969j = jsonSerializerMo65125j == null ? mo64969j(propertySerializerMap, cls, serializerProvider) : jsonSerializerMo65125j;
        }
        Object obj2 = this.f71201s;
        if (obj2 != null) {
            if (f71186v == obj2) {
                if (jsonSerializerMo64969j.mo63177d(serializerProvider, objInvoke)) {
                    m64984z(obj, jsonGenerator, serializerProvider);
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                m64984z(obj, jsonGenerator, serializerProvider);
                return;
            }
        }
        if (objInvoke == obj && m64970k(obj, jsonGenerator, serializerProvider, jsonSerializerMo64969j)) {
            return;
        }
        TypeSerializer typeSerializer = this.f71198p;
        if (typeSerializer == null) {
            jsonSerializerMo64969j.mo63179f(objInvoke, jsonGenerator, serializerProvider);
        } else {
            jsonSerializerMo64969j.mo63180g(objInvoke, jsonGenerator, serializerProvider, typeSerializer);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m64984z(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        JsonSerializer jsonSerializer = this.f71197o;
        if (jsonSerializer != null) {
            jsonSerializer.mo63179f(null, jsonGenerator, serializerProvider);
        } else {
            jsonGenerator.mo61906D0();
        }
    }
}
