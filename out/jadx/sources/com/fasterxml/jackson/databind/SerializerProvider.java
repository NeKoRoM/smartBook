package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.InvalidTypeIdException;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.ResolvableSerializer;
import com.fasterxml.jackson.databind.ser.SerializerCache;
import com.fasterxml.jackson.databind.ser.SerializerFactory;
import com.fasterxml.jackson.databind.ser.impl.FailingSerializer;
import com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap;
import com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer;
import com.fasterxml.jackson.databind.ser.impl.UnknownSerializer;
import com.fasterxml.jackson.databind.ser.impl.WritableObjectId;
import com.fasterxml.jackson.databind.ser.std.NullSerializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SerializerProvider extends DatabindContext {

    /* JADX INFO: renamed from: o */
    public static final JsonSerializer f70233o = new FailingSerializer("Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)");

    /* JADX INFO: renamed from: p */
    protected static final JsonSerializer f70234p = new UnknownSerializer();

    /* JADX INFO: renamed from: b */
    protected final SerializationConfig f70235b;

    /* JADX INFO: renamed from: c */
    protected final Class f70236c;

    /* JADX INFO: renamed from: d */
    protected final SerializerFactory f70237d;

    /* JADX INFO: renamed from: f */
    protected final SerializerCache f70238f;

    /* JADX INFO: renamed from: g */
    protected transient ContextAttributes f70239g;

    /* JADX INFO: renamed from: h */
    protected JsonSerializer f70240h;

    /* JADX INFO: renamed from: i */
    protected JsonSerializer f70241i;

    /* JADX INFO: renamed from: j */
    protected JsonSerializer f70242j;

    /* JADX INFO: renamed from: k */
    protected JsonSerializer f70243k;

    /* JADX INFO: renamed from: l */
    protected final ReadOnlyClassToSerializerMap f70244l;

    /* JADX INFO: renamed from: m */
    protected DateFormat f70245m;

    /* JADX INFO: renamed from: n */
    protected final boolean f70246n;

    public SerializerProvider() {
        this.f70240h = f70234p;
        this.f70242j = NullSerializer.f71360d;
        this.f70243k = f70233o;
        this.f70235b = null;
        this.f70237d = null;
        this.f70238f = new SerializerCache();
        this.f70244l = null;
        this.f70236c = null;
        this.f70239g = null;
        this.f70246n = true;
    }

    protected SerializerProvider(SerializerProvider serializerProvider, SerializationConfig serializationConfig, SerializerFactory serializerFactory) {
        this.f70240h = f70234p;
        this.f70242j = NullSerializer.f71360d;
        JsonSerializer jsonSerializer = f70233o;
        this.f70243k = jsonSerializer;
        this.f70237d = serializerFactory;
        this.f70235b = serializationConfig;
        SerializerCache serializerCache = serializerProvider.f70238f;
        this.f70238f = serializerCache;
        this.f70240h = serializerProvider.f70240h;
        this.f70241i = serializerProvider.f70241i;
        JsonSerializer jsonSerializer2 = serializerProvider.f70242j;
        this.f70242j = jsonSerializer2;
        this.f70243k = serializerProvider.f70243k;
        this.f70246n = jsonSerializer2 == jsonSerializer;
        this.f70236c = serializationConfig.m63528N();
        this.f70239g = serializationConfig.m63529O();
        this.f70244l = serializerCache.m65066f();
    }

    /* JADX INFO: renamed from: A */
    protected void m63358A(Object obj, JavaType javaType) throws InvalidDefinitionException {
        if (javaType.m63108M() && ClassUtil.m65537o0(javaType.m63133s()).isAssignableFrom(obj.getClass())) {
            return;
        }
        mo62987r(javaType, String.format("Incompatible types: declared root type (%s) vs %s", javaType, ClassUtil.m65522h(obj)));
    }

    /* JADX INFO: renamed from: B */
    public final boolean m63359B() {
        return this.f70235b.m63504b();
    }

    /* JADX INFO: renamed from: C */
    public JavaType m63360C(JavaType javaType, Class cls) {
        return javaType.m63096A(cls) ? javaType : mo62982m().m63496B().m65425I(javaType, cls, true);
    }

    /* JADX INFO: renamed from: D */
    public void m63361D(long j3, JsonGenerator jsonGenerator) {
        if (m63399q0(SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            jsonGenerator.mo61903B0(String.valueOf(j3));
        } else {
            jsonGenerator.mo61903B0(m63409x().format(new Date(j3)));
        }
    }

    /* JADX INFO: renamed from: E */
    public void m63362E(Date date, JsonGenerator jsonGenerator) {
        if (m63399q0(SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            jsonGenerator.mo61903B0(String.valueOf(date.getTime()));
        } else {
            jsonGenerator.mo61903B0(m63409x().format(date));
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m63363F(Date date, JsonGenerator jsonGenerator) {
        if (m63399q0(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)) {
            jsonGenerator.mo61913K0(date.getTime());
        } else {
            jsonGenerator.mo61914K1(m63409x().format(date));
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m63364G(JsonGenerator jsonGenerator) {
        if (this.f70246n) {
            jsonGenerator.mo61906D0();
        } else {
            this.f70242j.mo63179f(null, jsonGenerator, this);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m63365H(Object obj, JsonGenerator jsonGenerator) {
        if (obj != null) {
            m63377T(obj.getClass(), true, null).mo63179f(obj, jsonGenerator, this);
        } else if (this.f70246n) {
            jsonGenerator.mo61906D0();
        } else {
            this.f70242j.mo63179f(null, jsonGenerator, this);
        }
    }

    /* JADX INFO: renamed from: I */
    public JsonSerializer m63366I(JavaType javaType, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM65130e = this.f70244l.m65130e(javaType);
        return (jsonSerializerM65130e == null && (jsonSerializerM65130e = this.f70238f.m65069i(javaType)) == null && (jsonSerializerM65130e = m63403u(javaType)) == null) ? m63393k0(javaType.m63133s()) : m63395m0(jsonSerializerM65130e, beanProperty);
    }

    /* JADX INFO: renamed from: J */
    public JsonSerializer m63367J(Class cls, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM65131f = this.f70244l.m65131f(cls);
        return (jsonSerializerM65131f == null && (jsonSerializerM65131f = this.f70238f.m65070j(cls)) == null && (jsonSerializerM65131f = this.f70238f.m65069i(this.f70235b.m63506e(cls))) == null && (jsonSerializerM65131f = m63405v(cls)) == null) ? m63393k0(cls) : m63395m0(jsonSerializerM65131f, beanProperty);
    }

    /* JADX INFO: renamed from: K */
    public JsonSerializer m63368K(JavaType javaType, BeanProperty beanProperty) {
        return m63411y(this.f70237d.mo64940b(this, javaType, this.f70241i), beanProperty);
    }

    /* JADX INFO: renamed from: L */
    public JsonSerializer m63369L(Class cls, BeanProperty beanProperty) {
        return m63368K(this.f70235b.m63506e(cls), beanProperty);
    }

    /* JADX INFO: renamed from: M */
    public JsonSerializer m63370M(JavaType javaType, BeanProperty beanProperty) {
        return this.f70243k;
    }

    /* JADX INFO: renamed from: N */
    public JsonSerializer m63371N(BeanProperty beanProperty) {
        return this.f70242j;
    }

    /* JADX INFO: renamed from: O */
    public abstract WritableObjectId mo63372O(Object obj, ObjectIdGenerator objectIdGenerator);

    /* JADX INFO: renamed from: P */
    public JsonSerializer m63373P(JavaType javaType, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM65130e = this.f70244l.m65130e(javaType);
        return (jsonSerializerM65130e == null && (jsonSerializerM65130e = this.f70238f.m65069i(javaType)) == null && (jsonSerializerM65130e = m63403u(javaType)) == null) ? m63393k0(javaType.m63133s()) : m63394l0(jsonSerializerM65130e, beanProperty);
    }

    /* JADX INFO: renamed from: Q */
    public JsonSerializer m63374Q(Class cls, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM65131f = this.f70244l.m65131f(cls);
        return (jsonSerializerM65131f == null && (jsonSerializerM65131f = this.f70238f.m65070j(cls)) == null && (jsonSerializerM65131f = this.f70238f.m65069i(this.f70235b.m63506e(cls))) == null && (jsonSerializerM65131f = m63405v(cls)) == null) ? m63393k0(cls) : m63394l0(jsonSerializerM65131f, beanProperty);
    }

    /* JADX INFO: renamed from: R */
    public TypeSerializer m63375R(JavaType javaType) {
        return this.f70237d.mo64941d(this.f70235b, javaType);
    }

    /* JADX INFO: renamed from: S */
    public JsonSerializer m63376S(JavaType javaType, boolean z2, BeanProperty beanProperty) throws JsonMappingException {
        JsonSerializer jsonSerializerM65128c = this.f70244l.m65128c(javaType);
        if (jsonSerializerM65128c != null) {
            return jsonSerializerM65128c;
        }
        JsonSerializer jsonSerializerM65067g = this.f70238f.m65067g(javaType);
        if (jsonSerializerM65067g != null) {
            return jsonSerializerM65067g;
        }
        JsonSerializer jsonSerializerM63379V = m63379V(javaType, beanProperty);
        TypeSerializer typeSerializerMo64941d = this.f70237d.mo64941d(this.f70235b, javaType);
        if (typeSerializerMo64941d != null) {
            jsonSerializerM63379V = new TypeWrappedSerializer(typeSerializerMo64941d.mo64804a(beanProperty), jsonSerializerM63379V);
        }
        if (z2) {
            this.f70238f.m65064d(javaType, jsonSerializerM63379V);
        }
        return jsonSerializerM63379V;
    }

    /* JADX INFO: renamed from: T */
    public JsonSerializer m63377T(Class cls, boolean z2, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM65129d = this.f70244l.m65129d(cls);
        if (jsonSerializerM65129d != null) {
            return jsonSerializerM65129d;
        }
        JsonSerializer jsonSerializerM65068h = this.f70238f.m65068h(cls);
        if (jsonSerializerM65068h != null) {
            return jsonSerializerM65068h;
        }
        JsonSerializer jsonSerializerM63381X = m63381X(cls, beanProperty);
        SerializerFactory serializerFactory = this.f70237d;
        SerializationConfig serializationConfig = this.f70235b;
        TypeSerializer typeSerializerMo64941d = serializerFactory.mo64941d(serializationConfig, serializationConfig.m63506e(cls));
        if (typeSerializerMo64941d != null) {
            jsonSerializerM63381X = new TypeWrappedSerializer(typeSerializerMo64941d.mo64804a(beanProperty), jsonSerializerM63381X);
        }
        if (z2) {
            this.f70238f.m65065e(cls, jsonSerializerM63381X);
        }
        return jsonSerializerM63381X;
    }

    /* JADX INFO: renamed from: U */
    public JsonSerializer m63378U(JavaType javaType) throws JsonMappingException {
        JsonSerializer jsonSerializerM65130e = this.f70244l.m65130e(javaType);
        if (jsonSerializerM65130e != null) {
            return jsonSerializerM65130e;
        }
        JsonSerializer jsonSerializerM65069i = this.f70238f.m65069i(javaType);
        if (jsonSerializerM65069i != null) {
            return jsonSerializerM65069i;
        }
        JsonSerializer jsonSerializerM63403u = m63403u(javaType);
        return jsonSerializerM63403u == null ? m63393k0(javaType.m63133s()) : jsonSerializerM63403u;
    }

    /* JADX INFO: renamed from: V */
    public JsonSerializer m63379V(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        if (javaType == null) {
            m63406v0("Null passed for `valueType` of `findValueSerializer()`", new Object[0]);
        }
        JsonSerializer jsonSerializerM65130e = this.f70244l.m65130e(javaType);
        return (jsonSerializerM65130e == null && (jsonSerializerM65130e = this.f70238f.m65069i(javaType)) == null && (jsonSerializerM65130e = m63403u(javaType)) == null) ? m63393k0(javaType.m63133s()) : m63395m0(jsonSerializerM65130e, beanProperty);
    }

    /* JADX INFO: renamed from: W */
    public JsonSerializer m63380W(Class cls) throws InvalidDefinitionException {
        JsonSerializer jsonSerializerM65131f = this.f70244l.m65131f(cls);
        if (jsonSerializerM65131f != null) {
            return jsonSerializerM65131f;
        }
        JsonSerializer jsonSerializerM65070j = this.f70238f.m65070j(cls);
        if (jsonSerializerM65070j != null) {
            return jsonSerializerM65070j;
        }
        JsonSerializer jsonSerializerM65069i = this.f70238f.m65069i(this.f70235b.m63506e(cls));
        if (jsonSerializerM65069i != null) {
            return jsonSerializerM65069i;
        }
        JsonSerializer jsonSerializerM63405v = m63405v(cls);
        return jsonSerializerM63405v == null ? m63393k0(cls) : jsonSerializerM63405v;
    }

    /* JADX INFO: renamed from: X */
    public JsonSerializer m63381X(Class cls, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM65131f = this.f70244l.m65131f(cls);
        return (jsonSerializerM65131f == null && (jsonSerializerM65131f = this.f70238f.m65070j(cls)) == null && (jsonSerializerM65131f = this.f70238f.m65069i(this.f70235b.m63506e(cls))) == null && (jsonSerializerM65131f = m63405v(cls)) == null) ? m63393k0(cls) : m63395m0(jsonSerializerM65131f, beanProperty);
    }

    /* JADX INFO: renamed from: Y */
    public final Class m63382Y() {
        return this.f70236c;
    }

    /* JADX INFO: renamed from: Z */
    public final AnnotationIntrospector m63383Z() {
        return this.f70235b.m63508g();
    }

    /* JADX INFO: renamed from: a0 */
    public Object m63384a0(Object obj) {
        return this.f70239g.mo63461a(obj);
    }

    @Override // com.fasterxml.jackson.databind.DatabindContext
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final SerializationConfig mo62982m() {
        return this.f70235b;
    }

    /* JADX INFO: renamed from: c0 */
    public JsonSerializer m63386c0() {
        return this.f70242j;
    }

    /* JADX INFO: renamed from: d0 */
    public final JsonFormat.Value m63387d0(Class cls) {
        return this.f70235b.mo63516q(cls);
    }

    /* JADX INFO: renamed from: e0 */
    public final JsonInclude.Value m63388e0(Class cls) {
        return this.f70235b.mo63517r(cls);
    }

    /* JADX INFO: renamed from: f0 */
    public final FilterProvider m63389f0() {
        return this.f70235b.m63351i0();
    }

    /* JADX INFO: renamed from: g0 */
    public JsonGenerator mo63390g0() {
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public Locale m63391i0() {
        return this.f70235b.m63523x();
    }

    /* JADX INFO: renamed from: j0 */
    public TimeZone m63392j0() {
        return this.f70235b.m63495A();
    }

    /* JADX INFO: renamed from: k0 */
    public JsonSerializer m63393k0(Class cls) {
        return cls == Object.class ? this.f70240h : new UnknownSerializer(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l0 */
    public JsonSerializer m63394l0(JsonSerializer jsonSerializer, BeanProperty beanProperty) {
        return (jsonSerializer == 0 || !(jsonSerializer instanceof ContextualSerializer)) ? jsonSerializer : ((ContextualSerializer) jsonSerializer).mo64376b(this, beanProperty);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m0 */
    public JsonSerializer m63395m0(JsonSerializer jsonSerializer, BeanProperty beanProperty) {
        return (jsonSerializer == 0 || !(jsonSerializer instanceof ContextualSerializer)) ? jsonSerializer : ((ContextualSerializer) jsonSerializer).mo64376b(this, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.DatabindContext
    /* JADX INFO: renamed from: n */
    public final TypeFactory mo62983n() {
        return this.f70235b.m63496B();
    }

    /* JADX INFO: renamed from: n0 */
    public abstract Object mo63396n0(BeanPropertyDefinition beanPropertyDefinition, Class cls);

    @Override // com.fasterxml.jackson.databind.DatabindContext
    /* JADX INFO: renamed from: o */
    public JsonMappingException mo62984o(JavaType javaType, String str, String str2) {
        return InvalidTypeIdException.m64367y(null, m62973a(String.format("Could not resolve type id '%s' as a subtype of %s", str, ClassUtil.m65488G(javaType)), str2), javaType, str);
    }

    /* JADX INFO: renamed from: o0 */
    public abstract boolean mo63397o0(Object obj);

    /* JADX INFO: renamed from: p0 */
    public final boolean m63398p0(MapperFeature mapperFeature) {
        return this.f70235b.m63500F(mapperFeature);
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m63399q0(SerializationFeature serializationFeature) {
        return this.f70235b.m63354l0(serializationFeature);
    }

    @Override // com.fasterxml.jackson.databind.DatabindContext
    /* JADX INFO: renamed from: r */
    public Object mo62987r(JavaType javaType, String str) throws InvalidDefinitionException {
        throw InvalidDefinitionException.m64362w(mo63390g0(), str, javaType);
    }

    /* JADX INFO: renamed from: r0 */
    public JsonMappingException m63400r0(String str, Object... objArr) {
        return JsonMappingException.m63141i(mo63390g0(), m62974b(str, objArr));
    }

    /* JADX INFO: renamed from: s0 */
    public Object m63401s0(Class cls, String str, Throwable th) throws JsonMappingException {
        throw InvalidDefinitionException.m64362w(mo63390g0(), str, m62980j(cls)).m63154r(th);
    }

    /* JADX INFO: renamed from: t0 */
    public Object m63402t0(BeanDescription beanDescription, BeanPropertyDefinition beanPropertyDefinition, String str, Object... objArr) throws InvalidDefinitionException {
        throw InvalidDefinitionException.m64361v(mo63390g0(), String.format("Invalid definition for property %s (of type %s): %s", beanPropertyDefinition != null ? m62975c(beanPropertyDefinition.getName()) : "N/A", beanDescription != null ? ClassUtil.m65505X(beanDescription.m62957q()) : "N/A", m62974b(str, objArr)), beanDescription, beanPropertyDefinition);
    }

    /* JADX INFO: renamed from: u */
    protected JsonSerializer m63403u(JavaType javaType) throws JsonMappingException {
        JsonSerializer jsonSerializerM63407w;
        try {
            jsonSerializerM63407w = m63407w(javaType);
        } catch (IllegalArgumentException e3) {
            m63408w0(e3, ClassUtil.m65536o(e3), new Object[0]);
            jsonSerializerM63407w = null;
        }
        if (jsonSerializerM63407w != null) {
            this.f70238f.m65062b(javaType, jsonSerializerM63407w, this);
        }
        return jsonSerializerM63407w;
    }

    /* JADX INFO: renamed from: u0 */
    public Object m63404u0(BeanDescription beanDescription, String str, Object... objArr) throws InvalidDefinitionException {
        throw InvalidDefinitionException.m64361v(mo63390g0(), String.format("Invalid type definition for type %s: %s", beanDescription != null ? ClassUtil.m65505X(beanDescription.m62957q()) : "N/A", m62974b(str, objArr)), beanDescription, null);
    }

    /* JADX INFO: renamed from: v */
    protected JsonSerializer m63405v(Class cls) throws InvalidDefinitionException {
        JsonSerializer jsonSerializerM63407w;
        JavaType javaTypeM63506e = this.f70235b.m63506e(cls);
        try {
            jsonSerializerM63407w = m63407w(javaTypeM63506e);
        } catch (IllegalArgumentException e3) {
            mo62987r(javaTypeM63506e, ClassUtil.m65536o(e3));
            jsonSerializerM63407w = null;
        }
        if (jsonSerializerM63407w != null) {
            this.f70238f.m65063c(cls, javaTypeM63506e, jsonSerializerM63407w, this);
        }
        return jsonSerializerM63407w;
    }

    /* JADX INFO: renamed from: v0 */
    public void m63406v0(String str, Object... objArr) throws JsonMappingException {
        throw m63400r0(str, objArr);
    }

    /* JADX INFO: renamed from: w */
    protected JsonSerializer m63407w(JavaType javaType) {
        return this.f70237d.mo65021c(this, javaType);
    }

    /* JADX INFO: renamed from: w0 */
    public void m63408w0(Throwable th, String str, Object... objArr) throws JsonMappingException {
        throw JsonMappingException.m63142j(mo63390g0(), m62974b(str, objArr), th);
    }

    /* JADX INFO: renamed from: x */
    protected final DateFormat m63409x() {
        DateFormat dateFormat = this.f70245m;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f70235b.m63512m().clone();
        this.f70245m = dateFormat2;
        return dateFormat2;
    }

    /* JADX INFO: renamed from: x0 */
    public abstract JsonSerializer mo63410x0(Annotated annotated, Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y */
    protected JsonSerializer m63411y(JsonSerializer jsonSerializer, BeanProperty beanProperty) {
        if (jsonSerializer instanceof ResolvableSerializer) {
            ((ResolvableSerializer) jsonSerializer).mo65060a(this);
        }
        return m63395m0(jsonSerializer, beanProperty);
    }

    /* JADX INFO: renamed from: y0 */
    public SerializerProvider m63412y0(Object obj, Object obj2) {
        this.f70239g = this.f70239g.mo63462c(obj, obj2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    protected JsonSerializer m63413z(JsonSerializer jsonSerializer) {
        if (jsonSerializer instanceof ResolvableSerializer) {
            ((ResolvableSerializer) jsonSerializer).mo65060a(this);
        }
        return jsonSerializer;
    }
}
