package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdResolver;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.StreamReadCapability;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer;
import com.fasterxml.jackson.databind.deser.DeserializationProblemHandler;
import com.fasterxml.jackson.databind.deser.DeserializerCache;
import com.fasterxml.jackson.databind.deser.DeserializerFactory;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import com.fasterxml.jackson.databind.deser.impl.TypeWrappedDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.exc.InvalidTypeIdException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import com.fasterxml.jackson.databind.exc.ValueInstantiationException;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.LinkedNode;
import com.fasterxml.jackson.databind.util.ObjectBuffer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes9.dex */
public abstract class DeserializationContext extends DatabindContext implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final DeserializerCache f70000b;

    /* JADX INFO: renamed from: c */
    protected final DeserializerFactory f70001c;

    /* JADX INFO: renamed from: d */
    protected final DeserializationConfig f70002d;

    /* JADX INFO: renamed from: f */
    protected final int f70003f;

    /* JADX INFO: renamed from: g */
    protected final JacksonFeatureSet f70004g;

    /* JADX INFO: renamed from: h */
    protected final Class f70005h;

    /* JADX INFO: renamed from: i */
    protected transient JsonParser f70006i;

    /* JADX INFO: renamed from: j */
    protected final InjectableValues f70007j;

    /* JADX INFO: renamed from: k */
    protected transient ArrayBuilders f70008k;

    /* JADX INFO: renamed from: l */
    protected transient ObjectBuffer f70009l;

    /* JADX INFO: renamed from: m */
    protected transient DateFormat f70010m;

    /* JADX INFO: renamed from: n */
    protected transient ContextAttributes f70011n;

    /* JADX INFO: renamed from: o */
    protected LinkedNode f70012o;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.DeserializationContext$1 */
    static /* synthetic */ class C94801 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70013a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f70013a = iArr;
            try {
                iArr[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70013a[JsonToken.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70013a[JsonToken.FIELD_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70013a[JsonToken.START_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70013a[JsonToken.END_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70013a[JsonToken.VALUE_FALSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70013a[JsonToken.VALUE_TRUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f70013a[JsonToken.VALUE_EMBEDDED_OBJECT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f70013a[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f70013a[JsonToken.VALUE_NUMBER_INT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f70013a[JsonToken.VALUE_STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f70013a[JsonToken.VALUE_NULL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f70013a[JsonToken.NOT_AVAILABLE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    protected DeserializationContext(DeserializationContext deserializationContext, DeserializationConfig deserializationConfig) {
        this.f70000b = deserializationContext.f70000b;
        this.f70001c = deserializationContext.f70001c;
        this.f70004g = null;
        this.f70002d = deserializationConfig;
        this.f70003f = deserializationConfig.m62999k0();
        this.f70005h = null;
        this.f70006i = null;
        this.f70007j = null;
        this.f70011n = null;
    }

    protected DeserializationContext(DeserializationContext deserializationContext, DeserializationConfig deserializationConfig, JsonParser jsonParser, InjectableValues injectableValues) {
        this.f70000b = deserializationContext.f70000b;
        this.f70001c = deserializationContext.f70001c;
        this.f70004g = jsonParser == null ? null : jsonParser.mo62012h0();
        this.f70002d = deserializationConfig;
        this.f70003f = deserializationConfig.m62999k0();
        this.f70005h = deserializationConfig.m63528N();
        this.f70006i = jsonParser;
        this.f70007j = injectableValues;
        this.f70011n = deserializationConfig.m63529O();
    }

    protected DeserializationContext(DeserializationContext deserializationContext, DeserializerFactory deserializerFactory) {
        this.f70000b = deserializationContext.f70000b;
        this.f70001c = deserializerFactory;
        this.f70002d = deserializationContext.f70002d;
        this.f70003f = deserializationContext.f70003f;
        this.f70004g = deserializationContext.f70004g;
        this.f70005h = deserializationContext.f70005h;
        this.f70006i = deserializationContext.f70006i;
        this.f70007j = deserializationContext.f70007j;
        this.f70011n = deserializationContext.f70011n;
    }

    protected DeserializationContext(DeserializerFactory deserializerFactory, DeserializerCache deserializerCache) {
        if (deserializerFactory == null) {
            throw new NullPointerException("Cannot pass null DeserializerFactory");
        }
        this.f70001c = deserializerFactory;
        this.f70000b = deserializerCache == null ? new DeserializerCache() : deserializerCache;
        this.f70003f = 0;
        this.f70004g = null;
        this.f70002d = null;
        this.f70007j = null;
        this.f70005h = null;
        this.f70011n = null;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m63011A() {
        return this.f70002d.m63504b();
    }

    /* JADX INFO: renamed from: A0 */
    public JsonNode m63012A0(JsonParser jsonParser) {
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == null && (jsonTokenMo62014i = jsonParser.mo62019j1()) == null) {
            return m63057X().m64890d();
        }
        return jsonTokenMo62014i == JsonToken.VALUE_NULL ? m63057X().m64891e() : (JsonNode) m63039O(this.f70002d.m63506e(JsonNode.class)).deserialize(jsonParser, this);
    }

    /* JADX INFO: renamed from: B */
    public Calendar m63013B(Date date) {
        Calendar calendar = Calendar.getInstance(m63060Z());
        calendar.setTime(date);
        return calendar;
    }

    /* JADX INFO: renamed from: B0 */
    public Object m63014B0(JsonParser jsonParser, JavaType javaType) {
        JsonDeserializer jsonDeserializerM63039O = m63039O(javaType);
        if (jsonDeserializerM63039O != null) {
            return jsonDeserializerM63039O.deserialize(jsonParser, this);
        }
        return mo62987r(javaType, "Could not find JsonDeserializer for type " + ClassUtil.m65488G(javaType));
    }

    /* JADX INFO: renamed from: C */
    public JavaType m63015C(JavaType javaType, Class cls) {
        return javaType.m63096A(cls) ? javaType : mo62982m().m63496B().m65425I(javaType, cls, false);
    }

    /* JADX INFO: renamed from: C0 */
    public Object m63016C0(JsonParser jsonParser, Class cls) {
        return m63014B0(jsonParser, mo62983n().m65427K(cls));
    }

    /* JADX INFO: renamed from: D */
    public final JavaType m63017D(Class cls) {
        if (cls == null) {
            return null;
        }
        return this.f70002d.m63506e(cls);
    }

    /* JADX INFO: renamed from: D0 */
    public Object m63018D0(JsonDeserializer jsonDeserializer, Class cls, Object obj, String str, Object... objArr) throws InvalidFormatException {
        throw InvalidFormatException.m64365y(m63059Y(), m62974b(str, objArr), obj, cls);
    }

    /* JADX INFO: renamed from: E */
    public abstract JsonDeserializer mo63019E(Annotated annotated, Object obj);

    /* JADX INFO: renamed from: E0 */
    public Object m63020E0(BeanDescription beanDescription, BeanPropertyDefinition beanPropertyDefinition, String str, Object... objArr) throws InvalidDefinitionException {
        throw InvalidDefinitionException.m64363x(this.f70006i, String.format("Invalid definition for property %s (of type %s): %s", ClassUtil.m65504W(beanPropertyDefinition), ClassUtil.m65505X(beanDescription.m62957q()), m62974b(str, objArr)), beanDescription, beanPropertyDefinition);
    }

    /* JADX INFO: renamed from: F */
    public String m63021F(JsonParser jsonParser, JsonDeserializer jsonDeserializer, Class cls) {
        return (String) m63069j0(cls, jsonParser);
    }

    /* JADX INFO: renamed from: F0 */
    public Object m63022F0(BeanDescription beanDescription, String str, Object... objArr) throws InvalidDefinitionException {
        throw InvalidDefinitionException.m64363x(this.f70006i, String.format("Invalid type definition for type %s: %s", ClassUtil.m65505X(beanDescription.m62957q()), m62974b(str, objArr)), beanDescription, null);
    }

    /* JADX INFO: renamed from: G */
    public Class m63023G(String str) {
        return mo62983n().m65428M(str);
    }

    /* JADX INFO: renamed from: G0 */
    public Object m63024G0(BeanProperty beanProperty, String str, Object... objArr) throws MismatchedInputException {
        AnnotatedMember annotatedMemberMo62967a;
        MismatchedInputException mismatchedInputExceptionM64368v = MismatchedInputException.m64368v(m63059Y(), beanProperty == null ? null : beanProperty.getType(), m62974b(str, objArr));
        if (beanProperty == null || (annotatedMemberMo62967a = beanProperty.mo62967a()) == null) {
            throw mismatchedInputExceptionM64368v;
        }
        mismatchedInputExceptionM64368v.mo62990e(annotatedMemberMo62967a.mo64450k(), beanProperty.getName());
        throw mismatchedInputExceptionM64368v;
    }

    /* JADX INFO: renamed from: H */
    public CoercionAction m63025H(LogicalType logicalType, Class cls, CoercionInputShape coercionInputShape) {
        return this.f70002d.m62995f0(logicalType, cls, coercionInputShape);
    }

    /* JADX INFO: renamed from: H0 */
    public Object m63026H0(JavaType javaType, String str, Object... objArr) throws MismatchedInputException {
        throw MismatchedInputException.m64368v(m63059Y(), javaType, m62974b(str, objArr));
    }

    /* JADX INFO: renamed from: I */
    public CoercionAction m63027I(LogicalType logicalType, Class cls, CoercionAction coercionAction) {
        return this.f70002d.m62996g0(logicalType, cls, coercionAction);
    }

    /* JADX INFO: renamed from: I0 */
    public Object m63028I0(JsonDeserializer jsonDeserializer, String str, Object... objArr) throws MismatchedInputException {
        throw MismatchedInputException.m64369w(m63059Y(), jsonDeserializer.handledType(), m62974b(str, objArr));
    }

    /* JADX INFO: renamed from: J */
    public final JsonDeserializer m63029J(JavaType javaType, BeanProperty beanProperty) {
        JsonDeserializer jsonDeserializerM63815p = this.f70000b.m63815p(this, this.f70001c, javaType);
        return jsonDeserializerM63815p != null ? m63066f0(jsonDeserializerM63815p, beanProperty, javaType) : jsonDeserializerM63815p;
    }

    /* JADX INFO: renamed from: J0 */
    public Object m63030J0(Class cls, String str, Object... objArr) throws MismatchedInputException {
        throw MismatchedInputException.m64369w(m63059Y(), cls, m62974b(str, objArr));
    }

    /* JADX INFO: renamed from: K */
    public final Object m63031K(Object obj, BeanProperty beanProperty, Object obj2) {
        InjectableValues injectableValues = this.f70007j;
        return injectableValues == null ? m62988s(ClassUtil.m65524i(obj), String.format("No 'injectableValues' configured, cannot inject value with id [%s]", obj)) : injectableValues.mo63095a(obj, this, beanProperty, obj2);
    }

    /* JADX INFO: renamed from: K0 */
    public Object m63032K0(JavaType javaType, String str, String str2, Object... objArr) {
        return m63034L0(javaType.m63133s(), str, str2, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public final KeyDeserializer m63033L(JavaType javaType, BeanProperty beanProperty) throws InvalidDefinitionException {
        KeyDeserializer keyDeserializerM63814o;
        try {
            keyDeserializerM63814o = this.f70000b.m63814o(this, this.f70001c, javaType);
        } catch (IllegalArgumentException e3) {
            mo62987r(javaType, ClassUtil.m65536o(e3));
            keyDeserializerM63814o = 0;
        }
        return keyDeserializerM63814o instanceof ContextualKeyDeserializer ? ((ContextualKeyDeserializer) keyDeserializerM63814o).m63762a(this, beanProperty) : keyDeserializerM63814o;
    }

    /* JADX INFO: renamed from: L0 */
    public Object m63034L0(Class cls, String str, String str2, Object... objArr) throws MismatchedInputException {
        MismatchedInputException mismatchedInputExceptionM64369w = MismatchedInputException.m64369w(m63059Y(), cls, m62974b(str2, objArr));
        if (str == null) {
            throw mismatchedInputExceptionM64369w;
        }
        mismatchedInputExceptionM64369w.mo62990e(cls, str);
        throw mismatchedInputExceptionM64369w;
    }

    /* JADX INFO: renamed from: M */
    public final JsonDeserializer m63035M(JavaType javaType) {
        return this.f70000b.m63815p(this, this.f70001c, javaType);
    }

    /* JADX INFO: renamed from: M0 */
    public Object m63036M0(Class cls, JsonParser jsonParser, JsonToken jsonToken) throws MismatchedInputException {
        throw MismatchedInputException.m64369w(jsonParser, cls, String.format("Trailing token (of type %s) found after value (bound as %s): not allowed as per `DeserializationFeature.FAIL_ON_TRAILING_TOKENS`", jsonToken, ClassUtil.m65505X(cls)));
    }

    /* JADX INFO: renamed from: N */
    public abstract ReadableObjectId mo63037N(Object obj, ObjectIdGenerator objectIdGenerator, ObjectIdResolver objectIdResolver);

    /* JADX INFO: renamed from: N0 */
    public Object m63038N0(ObjectIdReader objectIdReader, Object obj) {
        return m63024G0(objectIdReader.f70557h, String.format("No Object Id found for an instance of %s, to assign to property '%s'", ClassUtil.m65522h(obj), objectIdReader.f70553c), new Object[0]);
    }

    /* JADX INFO: renamed from: O */
    public final JsonDeserializer m63039O(JavaType javaType) {
        JsonDeserializer jsonDeserializerM63815p = this.f70000b.m63815p(this, this.f70001c, javaType);
        if (jsonDeserializerM63815p == null) {
            return null;
        }
        JsonDeserializer jsonDeserializerM63066f0 = m63066f0(jsonDeserializerM63815p, null, javaType);
        TypeDeserializer typeDeserializerMo63604n = this.f70001c.mo63604n(this.f70002d, javaType);
        return typeDeserializerMo63604n != null ? new TypeWrappedDeserializer(typeDeserializerMo63604n.mo64786g(null), jsonDeserializerM63066f0) : jsonDeserializerM63066f0;
    }

    /* JADX INFO: renamed from: O0 */
    public void m63040O0(JavaType javaType, JsonToken jsonToken, String str, Object... objArr) throws JsonMappingException {
        throw m63056W0(m63059Y(), javaType, jsonToken, m62974b(str, objArr));
    }

    /* JADX INFO: renamed from: P */
    public final Class m63041P() {
        return this.f70005h;
    }

    /* JADX INFO: renamed from: P0 */
    public void m63042P0(JsonDeserializer jsonDeserializer, JsonToken jsonToken, String str, Object... objArr) throws JsonMappingException {
        throw m63058X0(m63059Y(), jsonDeserializer.handledType(), jsonToken, m62974b(str, objArr));
    }

    /* JADX INFO: renamed from: Q */
    public final AnnotationIntrospector m63043Q() {
        return this.f70002d.m63508g();
    }

    /* JADX INFO: renamed from: Q0 */
    public void m63044Q0(Class cls, JsonToken jsonToken, String str, Object... objArr) throws JsonMappingException {
        throw m63058X0(m63059Y(), cls, jsonToken, m62974b(str, objArr));
    }

    /* JADX INFO: renamed from: R */
    public final ArrayBuilders m63045R() {
        if (this.f70008k == null) {
            this.f70008k = new ArrayBuilders();
        }
        return this.f70008k;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m63046R0(ObjectBuffer objectBuffer) {
        if (this.f70009l == null || objectBuffer.m65613h() >= this.f70009l.m65613h()) {
            this.f70009l = objectBuffer;
        }
    }

    /* JADX INFO: renamed from: S */
    public final Base64Variant m63047S() {
        return this.f70002d.m63509i();
    }

    /* JADX INFO: renamed from: S0 */
    public JsonMappingException m63048S0(Class cls, String str, String str2) {
        return InvalidFormatException.m64365y(this.f70006i, String.format("Cannot deserialize Map key of type %s from String %s: %s", ClassUtil.m65505X(cls), m62975c(str), str2), str, cls);
    }

    @Override // com.fasterxml.jackson.databind.DatabindContext
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public DeserializationConfig mo62982m() {
        return this.f70002d;
    }

    /* JADX INFO: renamed from: T0 */
    public JsonMappingException m63050T0(Object obj, Class cls) {
        return InvalidFormatException.m64365y(this.f70006i, String.format("Cannot deserialize value of type %s from native value (`JsonToken.VALUE_EMBEDDED_OBJECT`) of type %s: incompatible types", ClassUtil.m65505X(cls), ClassUtil.m65522h(obj)), obj, cls);
    }

    /* JADX INFO: renamed from: U */
    public final JsonFormat.Value m63051U(Class cls) {
        return this.f70002d.mo63516q(cls);
    }

    /* JADX INFO: renamed from: U0 */
    public JsonMappingException m63052U0(Number number, Class cls, String str) {
        return InvalidFormatException.m64365y(this.f70006i, String.format("Cannot deserialize value of type %s from number %s: %s", ClassUtil.m65505X(cls), String.valueOf(number), str), number, cls);
    }

    /* JADX INFO: renamed from: V */
    public final int m63053V() {
        return this.f70003f;
    }

    /* JADX INFO: renamed from: V0 */
    public JsonMappingException m63054V0(String str, Class cls, String str2) {
        return InvalidFormatException.m64365y(this.f70006i, String.format("Cannot deserialize value of type %s from String %s: %s", ClassUtil.m65505X(cls), m62975c(str), str2), str, cls);
    }

    /* JADX INFO: renamed from: W */
    public Locale m63055W() {
        return this.f70002d.m63523x();
    }

    /* JADX INFO: renamed from: W0 */
    public JsonMappingException m63056W0(JsonParser jsonParser, JavaType javaType, JsonToken jsonToken, String str) {
        return MismatchedInputException.m64368v(jsonParser, javaType, m62973a(String.format("Unexpected token (%s), expected %s", jsonParser.mo62014i(), jsonToken), str));
    }

    /* JADX INFO: renamed from: X */
    public final JsonNodeFactory m63057X() {
        return this.f70002d.m63000l0();
    }

    /* JADX INFO: renamed from: X0 */
    public JsonMappingException m63058X0(JsonParser jsonParser, Class cls, JsonToken jsonToken, String str) {
        return MismatchedInputException.m64369w(jsonParser, cls, m62973a(String.format("Unexpected token (%s), expected %s", jsonParser.mo62014i(), jsonToken), str));
    }

    /* JADX INFO: renamed from: Y */
    public final JsonParser m63059Y() {
        return this.f70006i;
    }

    /* JADX INFO: renamed from: Z */
    public TimeZone m63060Z() {
        return this.f70002d.m63495A();
    }

    /* JADX INFO: renamed from: a0 */
    public void m63061a0(JsonDeserializer jsonDeserializer) throws InvalidDefinitionException {
        if (m63083v0(MapperFeature.IGNORE_MERGE_FOR_UNMERGEABLE)) {
            return;
        }
        JavaType javaTypeM63017D = m63017D(jsonDeserializer.handledType());
        throw InvalidDefinitionException.m64364y(m63059Y(), String.format("Invalid configuration: values of type %s cannot be merged", ClassUtil.m65488G(javaTypeM63017D)), javaTypeM63017D);
    }

    /* JADX INFO: renamed from: b0 */
    public Object m63062b0(Class cls, Object obj, Throwable th) throws IOException {
        for (LinkedNode linkedNodeM63001m0 = this.f70002d.m63001m0(); linkedNodeM63001m0 != null; linkedNodeM63001m0 = linkedNodeM63001m0.m65601b()) {
            Object objM63789a = ((DeserializationProblemHandler) linkedNodeM63001m0.m65602c()).m63789a(this, cls, obj, th);
            if (objM63789a != DeserializationProblemHandler.f70448a) {
                if (m63082v(cls, objM63789a)) {
                    return objM63789a;
                }
                mo62987r(m63017D(cls), String.format("DeserializationProblemHandler.handleInstantiationProblem() for type %s returned value of type %s", ClassUtil.m65547y(cls), ClassUtil.m65522h(objM63789a)));
            }
        }
        ClassUtil.m65525i0(th);
        if (!m63081u0(DeserializationFeature.WRAP_EXCEPTIONS)) {
            ClassUtil.m65527j0(th);
        }
        throw m63078s0(cls, th);
    }

    /* JADX INFO: renamed from: c0 */
    public Object m63063c0(Class cls, ValueInstantiator valueInstantiator, JsonParser jsonParser, String str, Object... objArr) throws InvalidDefinitionException {
        if (jsonParser == null) {
            jsonParser = m63059Y();
        }
        String strM62974b = m62974b(str, objArr);
        for (LinkedNode linkedNodeM63001m0 = this.f70002d.m63001m0(); linkedNodeM63001m0 != null; linkedNodeM63001m0 = linkedNodeM63001m0.m65601b()) {
            Object objM63791c = ((DeserializationProblemHandler) linkedNodeM63001m0.m65602c()).m63791c(this, cls, valueInstantiator, jsonParser, strM62974b);
            if (objM63791c != DeserializationProblemHandler.f70448a) {
                if (m63082v(cls, objM63791c)) {
                    return objM63791c;
                }
                mo62987r(m63017D(cls), String.format("DeserializationProblemHandler.handleMissingInstantiator() for type %s returned value of type %s", ClassUtil.m65547y(cls), ClassUtil.m65547y(objM63791c)));
            }
        }
        if (valueInstantiator == null) {
            return m62988s(cls, String.format("Cannot construct instance of %s: %s", ClassUtil.m65505X(cls), strM62974b));
        }
        return !valueInstantiator.mo63882n() ? m62988s(cls, String.format("Cannot construct instance of %s (no Creators, like default constructor, exist): %s", ClassUtil.m65505X(cls), strM62974b)) : m63030J0(cls, String.format("Cannot construct instance of %s (although at least one Creator exists): %s", ClassUtil.m65505X(cls), strM62974b), new Object[0]);
    }

    /* JADX INFO: renamed from: d0 */
    public JavaType m63064d0(JavaType javaType, TypeIdResolver typeIdResolver, String str) throws JsonMappingException {
        for (LinkedNode linkedNodeM63001m0 = this.f70002d.m63001m0(); linkedNodeM63001m0 != null; linkedNodeM63001m0 = linkedNodeM63001m0.m65601b()) {
            JavaType javaTypeM63792d = ((DeserializationProblemHandler) linkedNodeM63001m0.m65602c()).m63792d(this, javaType, typeIdResolver, str);
            if (javaTypeM63792d != null) {
                if (javaTypeM63792d.m63096A(Void.class)) {
                    return null;
                }
                if (javaTypeM63792d.m63111P(javaType.m63133s())) {
                    return javaTypeM63792d;
                }
                throw mo62984o(javaType, null, "problem handler tried to resolve into non-subtype: " + ClassUtil.m65488G(javaTypeM63792d));
            }
        }
        throw m63089y0(javaType, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e0 */
    public JsonDeserializer m63065e0(JsonDeserializer jsonDeserializer, BeanProperty beanProperty, JavaType javaType) {
        boolean z2 = jsonDeserializer instanceof ContextualDeserializer;
        JsonDeserializer jsonDeserializer2 = jsonDeserializer;
        if (z2) {
            this.f70012o = new LinkedNode(javaType, this.f70012o);
            try {
                JsonDeserializer jsonDeserializerMo63554a = ((ContextualDeserializer) jsonDeserializer).mo63554a(this, beanProperty);
            } finally {
                this.f70012o = this.f70012o.m65601b();
            }
        }
        return jsonDeserializer2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f0 */
    public JsonDeserializer m63066f0(JsonDeserializer jsonDeserializer, BeanProperty beanProperty, JavaType javaType) {
        boolean z2 = jsonDeserializer instanceof ContextualDeserializer;
        JsonDeserializer jsonDeserializer2 = jsonDeserializer;
        if (z2) {
            this.f70012o = new LinkedNode(javaType, this.f70012o);
            try {
                JsonDeserializer jsonDeserializerMo63554a = ((ContextualDeserializer) jsonDeserializer).mo63554a(this, beanProperty);
            } finally {
                this.f70012o = this.f70012o.m65601b();
            }
        }
        return jsonDeserializer2;
    }

    /* JADX INFO: renamed from: g0 */
    public Object m63067g0(JavaType javaType, JsonParser jsonParser) {
        return m63068i0(javaType, jsonParser.mo62014i(), jsonParser, null, new Object[0]);
    }

    /* JADX INFO: renamed from: i0 */
    public Object m63068i0(JavaType javaType, JsonToken jsonToken, JsonParser jsonParser, String str, Object... objArr) throws MismatchedInputException, InvalidDefinitionException {
        String strM62974b = m62974b(str, objArr);
        for (LinkedNode linkedNodeM63001m0 = this.f70002d.m63001m0(); linkedNodeM63001m0 != null; linkedNodeM63001m0 = linkedNodeM63001m0.m65601b()) {
            Object objM63793e = ((DeserializationProblemHandler) linkedNodeM63001m0.m65602c()).m63793e(this, javaType, jsonToken, jsonParser, strM62974b);
            if (objM63793e != DeserializationProblemHandler.f70448a) {
                if (m63082v(javaType.m63133s(), objM63793e)) {
                    return objM63793e;
                }
                mo62987r(javaType, String.format("DeserializationProblemHandler.handleUnexpectedToken() for type %s returned value of type %s", ClassUtil.m65488G(javaType), ClassUtil.m65522h(objM63793e)));
            }
        }
        if (strM62974b == null) {
            String strM65488G = ClassUtil.m65488G(javaType);
            strM62974b = jsonToken == null ? String.format("Unexpected end-of-input when trying read value of type %s", strM65488G) : String.format("Cannot deserialize value of type %s from %s (token `JsonToken.%s`)", strM65488G, m63084w(jsonToken), jsonToken);
        }
        if (jsonToken != null && jsonToken.m62070e()) {
            jsonParser.mo62018j0();
        }
        m63026H0(javaType, strM62974b, new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public Object m63069j0(Class cls, JsonParser jsonParser) {
        return m63068i0(m63017D(cls), jsonParser.mo62014i(), jsonParser, null, new Object[0]);
    }

    /* JADX INFO: renamed from: k0 */
    public Object m63070k0(Class cls, JsonToken jsonToken, JsonParser jsonParser, String str, Object... objArr) {
        return m63068i0(m63017D(cls), jsonToken, jsonParser, str, objArr);
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m63071l0(JsonParser jsonParser, JsonDeserializer jsonDeserializer, Object obj, String str) throws UnrecognizedPropertyException {
        for (LinkedNode linkedNodeM63001m0 = this.f70002d.m63001m0(); linkedNodeM63001m0 != null; linkedNodeM63001m0 = linkedNodeM63001m0.m65601b()) {
            if (((DeserializationProblemHandler) linkedNodeM63001m0.m65602c()).m63795g(this, jsonParser, jsonDeserializer, obj, str)) {
                return true;
            }
        }
        if (m63081u0(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)) {
            throw UnrecognizedPropertyException.m64371y(this.f70006i, obj, str, jsonDeserializer == null ? null : jsonDeserializer.getKnownPropertyNames());
        }
        jsonParser.mo61985B1();
        return true;
    }

    /* JADX INFO: renamed from: m0 */
    public JavaType m63072m0(JavaType javaType, String str, TypeIdResolver typeIdResolver, String str2) throws JsonMappingException {
        for (LinkedNode linkedNodeM63001m0 = this.f70002d.m63001m0(); linkedNodeM63001m0 != null; linkedNodeM63001m0 = linkedNodeM63001m0.m65601b()) {
            JavaType javaTypeM63796h = ((DeserializationProblemHandler) linkedNodeM63001m0.m65602c()).m63796h(this, javaType, str, typeIdResolver, str2);
            if (javaTypeM63796h != null) {
                if (javaTypeM63796h.m63096A(Void.class)) {
                    return null;
                }
                if (javaTypeM63796h.m63111P(javaType.m63133s())) {
                    return javaTypeM63796h;
                }
                throw mo62984o(javaType, str, "problem handler tried to resolve into non-subtype: " + ClassUtil.m65488G(javaTypeM63796h));
            }
        }
        if (m63081u0(DeserializationFeature.FAIL_ON_INVALID_SUBTYPE)) {
            throw mo62984o(javaType, str, str2);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.DatabindContext
    /* JADX INFO: renamed from: n */
    public final TypeFactory mo62983n() {
        return this.f70002d.m63496B();
    }

    /* JADX INFO: renamed from: n0 */
    public Object m63073n0(Class cls, String str, String str2, Object... objArr) throws JsonMappingException {
        String strM62974b = m62974b(str2, objArr);
        for (LinkedNode linkedNodeM63001m0 = this.f70002d.m63001m0(); linkedNodeM63001m0 != null; linkedNodeM63001m0 = linkedNodeM63001m0.m65601b()) {
            Object objM63797i = ((DeserializationProblemHandler) linkedNodeM63001m0.m65602c()).m63797i(this, cls, str, strM62974b);
            if (objM63797i != DeserializationProblemHandler.f70448a) {
                if (objM63797i == null || cls.isInstance(objM63797i)) {
                    return objM63797i;
                }
                throw m63054V0(str, cls, String.format("DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s", ClassUtil.m65547y(cls), ClassUtil.m65547y(objM63797i)));
            }
        }
        throw m63048S0(cls, str, strM62974b);
    }

    @Override // com.fasterxml.jackson.databind.DatabindContext
    /* JADX INFO: renamed from: o */
    public JsonMappingException mo62984o(JavaType javaType, String str, String str2) {
        return InvalidTypeIdException.m64367y(this.f70006i, m62973a(String.format("Could not resolve type id '%s' as a subtype of %s", str, ClassUtil.m65488G(javaType)), str2), javaType, str);
    }

    /* JADX INFO: renamed from: o0 */
    public Object m63074o0(JavaType javaType, Object obj, JsonParser jsonParser) throws JsonMappingException {
        Class clsM63133s = javaType.m63133s();
        for (LinkedNode linkedNodeM63001m0 = this.f70002d.m63001m0(); linkedNodeM63001m0 != null; linkedNodeM63001m0 = linkedNodeM63001m0.m65601b()) {
            Object objM63798j = ((DeserializationProblemHandler) linkedNodeM63001m0.m65602c()).m63798j(this, javaType, obj, jsonParser);
            if (objM63798j != DeserializationProblemHandler.f70448a) {
                if (objM63798j == null || clsM63133s.isInstance(objM63798j)) {
                    return objM63798j;
                }
                throw JsonMappingException.m63143k(jsonParser, m62974b("DeserializationProblemHandler.handleWeirdNativeValue() for type %s returned value of type %s", ClassUtil.m65547y(javaType), ClassUtil.m65547y(objM63798j)));
            }
        }
        throw m63050T0(obj, clsM63133s);
    }

    /* JADX INFO: renamed from: p0 */
    public Object m63075p0(Class cls, Number number, String str, Object... objArr) throws JsonMappingException {
        String strM62974b = m62974b(str, objArr);
        for (LinkedNode linkedNodeM63001m0 = this.f70002d.m63001m0(); linkedNodeM63001m0 != null; linkedNodeM63001m0 = linkedNodeM63001m0.m65601b()) {
            Object objM63799k = ((DeserializationProblemHandler) linkedNodeM63001m0.m65602c()).m63799k(this, cls, number, strM62974b);
            if (objM63799k != DeserializationProblemHandler.f70448a) {
                if (m63082v(cls, objM63799k)) {
                    return objM63799k;
                }
                throw m63052U0(number, cls, m62974b("DeserializationProblemHandler.handleWeirdNumberValue() for type %s returned value of type %s", ClassUtil.m65547y(cls), ClassUtil.m65547y(objM63799k)));
            }
        }
        throw m63052U0(number, cls, strM62974b);
    }

    /* JADX INFO: renamed from: q0 */
    public Object m63076q0(Class cls, String str, String str2, Object... objArr) throws JsonMappingException {
        String strM62974b = m62974b(str2, objArr);
        for (LinkedNode linkedNodeM63001m0 = this.f70002d.m63001m0(); linkedNodeM63001m0 != null; linkedNodeM63001m0 = linkedNodeM63001m0.m65601b()) {
            Object objM63800l = ((DeserializationProblemHandler) linkedNodeM63001m0.m65602c()).m63800l(this, cls, str, strM62974b);
            if (objM63800l != DeserializationProblemHandler.f70448a) {
                if (m63082v(cls, objM63800l)) {
                    return objM63800l;
                }
                throw m63054V0(str, cls, String.format("DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s", ClassUtil.m65547y(cls), ClassUtil.m65547y(objM63800l)));
            }
        }
        throw m63054V0(str, cls, strM62974b);
    }

    @Override // com.fasterxml.jackson.databind.DatabindContext
    /* JADX INFO: renamed from: r */
    public Object mo62987r(JavaType javaType, String str) throws InvalidDefinitionException {
        throw InvalidDefinitionException.m64364y(this.f70006i, str, javaType);
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m63077r0(int i3) {
        return (i3 & this.f70003f) != 0;
    }

    /* JADX INFO: renamed from: s0 */
    public JsonMappingException m63078s0(Class cls, Throwable th) {
        String strM65536o;
        if (th == null) {
            strM65536o = "N/A";
        } else {
            strM65536o = ClassUtil.m65536o(th);
            if (strM65536o == null) {
                strM65536o = ClassUtil.m65505X(th.getClass());
            }
        }
        return ValueInstantiationException.m64372v(this.f70006i, String.format("Cannot construct instance of %s, problem: %s", ClassUtil.m65505X(cls), strM65536o), m63017D(cls), th);
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m63079t0(StreamReadCapability streamReadCapability) {
        return this.f70004g.m62807b(streamReadCapability);
    }

    /* JADX INFO: renamed from: u */
    protected DateFormat m63080u() {
        DateFormat dateFormat = this.f70010m;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f70002d.m63512m().clone();
        this.f70010m = dateFormat2;
        return dateFormat2;
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m63081u0(DeserializationFeature deserializationFeature) {
        return (deserializationFeature.mo63092a() & this.f70003f) != 0;
    }

    /* JADX INFO: renamed from: v */
    protected boolean m63082v(Class cls, Object obj) {
        if (obj == null || cls.isInstance(obj)) {
            return true;
        }
        return cls.isPrimitive() && ClassUtil.m65537o0(cls).isInstance(obj);
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m63083v0(MapperFeature mapperFeature) {
        return this.f70002d.m63500F(mapperFeature);
    }

    /* JADX INFO: renamed from: w */
    protected String m63084w(JsonToken jsonToken) {
        if (jsonToken == null) {
            return "<end of input>";
        }
        switch (C94801.f70013a[jsonToken.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return "Object value";
            case 4:
            case 5:
                return "Array value";
            case 6:
            case 7:
                return "Boolean value";
            case 8:
                return "Embedded Object";
            case 9:
                return "Floating-point value";
            case 10:
                return "Integer value";
            case 11:
                return "String value";
            case 12:
                return "Null value";
            default:
                return "[Unavailable value]";
        }
    }

    /* JADX INFO: renamed from: w0 */
    public abstract KeyDeserializer mo63085w0(Annotated annotated, Object obj);

    /* JADX INFO: renamed from: x */
    public TokenBuffer m63086x(JsonParser jsonParser) {
        TokenBuffer tokenBufferM63090z = m63090z(jsonParser);
        tokenBufferM63090z.m65669t2(jsonParser);
        return tokenBufferM63090z;
    }

    /* JADX INFO: renamed from: x0 */
    public final ObjectBuffer m63087x0() {
        ObjectBuffer objectBuffer = this.f70009l;
        if (objectBuffer == null) {
            return new ObjectBuffer();
        }
        this.f70009l = null;
        return objectBuffer;
    }

    /* JADX INFO: renamed from: y */
    public final TokenBuffer m63088y() {
        return m63090z(m63059Y());
    }

    /* JADX INFO: renamed from: y0 */
    public JsonMappingException m63089y0(JavaType javaType, String str) {
        return InvalidTypeIdException.m64367y(this.f70006i, m62973a(String.format("Could not resolve subtype of %s", javaType), str), javaType, null);
    }

    /* JADX INFO: renamed from: z */
    public TokenBuffer m63090z(JsonParser jsonParser) {
        return new TokenBuffer(jsonParser, this);
    }

    /* JADX INFO: renamed from: z0 */
    public Date m63091z0(String str) {
        try {
            return m63080u().parse(str);
        } catch (ParseException e3) {
            throw new IllegalArgumentException(String.format("Failed to parse Date value '%s': %s", str, ClassUtil.m65536o(e3)));
        }
    }
}
