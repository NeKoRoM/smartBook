package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
class FactoryBasedEnumDeserializer extends StdDeserializer<Object> implements ContextualDeserializer {

    /* JADX INFO: renamed from: g */
    protected final JavaType f70639g;

    /* JADX INFO: renamed from: h */
    protected final AnnotatedMethod f70640h;

    /* JADX INFO: renamed from: i */
    protected final JsonDeserializer f70641i;

    /* JADX INFO: renamed from: j */
    protected final ValueInstantiator f70642j;

    /* JADX INFO: renamed from: k */
    protected final SettableBeanProperty[] f70643k;

    /* JADX INFO: renamed from: l */
    protected final boolean f70644l;

    /* JADX INFO: renamed from: m */
    private transient PropertyBasedCreator f70645m;

    protected FactoryBasedEnumDeserializer(FactoryBasedEnumDeserializer factoryBasedEnumDeserializer, JsonDeserializer jsonDeserializer) {
        super(factoryBasedEnumDeserializer.f70716b);
        this.f70639g = factoryBasedEnumDeserializer.f70639g;
        this.f70640h = factoryBasedEnumDeserializer.f70640h;
        this.f70644l = factoryBasedEnumDeserializer.f70644l;
        this.f70642j = factoryBasedEnumDeserializer.f70642j;
        this.f70643k = factoryBasedEnumDeserializer.f70643k;
        this.f70641i = jsonDeserializer;
    }

    public FactoryBasedEnumDeserializer(Class cls, AnnotatedMethod annotatedMethod) {
        super(cls);
        this.f70640h = annotatedMethod;
        this.f70644l = false;
        this.f70639g = null;
        this.f70641i = null;
        this.f70642j = null;
        this.f70643k = null;
    }

    public FactoryBasedEnumDeserializer(Class cls, AnnotatedMethod annotatedMethod, JavaType javaType, ValueInstantiator valueInstantiator, SettableBeanProperty[] settableBeanPropertyArr) {
        super(cls);
        this.f70640h = annotatedMethod;
        this.f70644l = true;
        this.f70639g = (javaType.m63096A(String.class) || javaType.m63096A(CharSequence.class)) ? null : javaType;
        this.f70641i = null;
        this.f70642j = valueInstantiator;
        this.f70643k = settableBeanPropertyArr;
    }

    /* JADX INFO: renamed from: A0 */
    private Throwable m64109A0(Throwable th, DeserializationContext deserializationContext) throws IOException {
        Throwable thM65487F = ClassUtil.m65487F(th);
        ClassUtil.m65523h0(thM65487F);
        boolean z2 = deserializationContext == null || deserializationContext.m63081u0(DeserializationFeature.WRAP_EXCEPTIONS);
        if (thM65487F instanceof IOException) {
            if (!z2 || !(thM65487F instanceof JacksonException)) {
                throw ((IOException) thM65487F);
            }
        } else if (!z2) {
            ClassUtil.m65527j0(thM65487F);
        }
        return thM65487F;
    }

    /* JADX INFO: renamed from: B0 */
    protected Object m64110B0(Throwable th, Object obj, String str, DeserializationContext deserializationContext) throws JsonMappingException {
        throw JsonMappingException.m63149u(m64109A0(th, deserializationContext), obj, str);
    }

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        JavaType javaType;
        return (this.f70641i == null && (javaType = this.f70639g) != null && this.f70643k == null) ? new FactoryBasedEnumDeserializer(this, deserializationContext.m63029J(javaType, beanProperty)) : this;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws MismatchedInputException {
        Object objMo61987F0;
        JsonDeserializer jsonDeserializer = this.f70641i;
        if (jsonDeserializer != null) {
            objMo61987F0 = jsonDeserializer.deserialize(jsonParser, deserializationContext);
        } else {
            if (!this.f70644l) {
                jsonParser.mo61985B1();
                try {
                    return this.f70640h.mo64455r();
                } catch (Exception e3) {
                    return deserializationContext.m63062b0(this.f70716b, null, ClassUtil.m65529k0(e3));
                }
            }
            if (this.f70643k != null) {
                if (!jsonParser.mo62000X0()) {
                    JavaType javaTypeM64278s0 = m64278s0(deserializationContext);
                    deserializationContext.m63026H0(javaTypeM64278s0, "Input mismatch reading Enum %s: properties-based `@JsonCreator` (%s) expects JSON Object (JsonToken.START_OBJECT), got JsonToken.%s", ClassUtil.m65488G(javaTypeM64278s0), this.f70640h, jsonParser.mo62014i());
                }
                if (this.f70645m == null) {
                    this.f70645m = PropertyBasedCreator.m64001c(deserializationContext, this.f70642j, this.f70643k, deserializationContext.m63083v0(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
                }
                jsonParser.mo62019j1();
                return m64112z0(jsonParser, deserializationContext, this.f70645m);
            }
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i == null || jsonTokenMo62014i.m62070e()) {
                objMo61987F0 = jsonParser.mo61987F0();
            } else {
                jsonParser.mo61985B1();
                objMo61987F0 = "";
            }
        }
        try {
            return this.f70640h.m64486A(this.f70716b, objMo61987F0);
        } catch (Exception e4) {
            Throwable thM65529k0 = ClassUtil.m65529k0(e4);
            if ((thM65529k0 instanceof IllegalArgumentException) && deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            return deserializationContext.m63062b0(this.f70716b, objMo61987F0, thM65529k0);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return this.f70641i == null ? deserialize(jsonParser, deserializationContext) : typeDeserializer.mo64782c(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Enum;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: q0 */
    public ValueInstantiator mo63687q0() {
        return this.f70642j;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: y0 */
    protected final Object m64111y0(JsonParser jsonParser, DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) {
        try {
            return settableBeanProperty.m63847m(jsonParser, deserializationContext);
        } catch (Exception e3) {
            return m64110B0(e3, handledType(), settableBeanProperty.getName(), deserializationContext);
        }
    }

    /* JADX INFO: renamed from: z0 */
    protected Object m64112z0(JsonParser jsonParser, DeserializationContext deserializationContext, PropertyBasedCreator propertyBasedCreator) {
        PropertyValueBuffer propertyValueBufferM64004e = propertyBasedCreator.m64004e(jsonParser, deserializationContext, null);
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM64003d = propertyBasedCreator.m64003d(strMo62011h);
            if (!propertyValueBufferM64004e.m64019k(strMo62011h) || settableBeanPropertyM64003d != null) {
                if (settableBeanPropertyM64003d != null) {
                    propertyValueBufferM64004e.m64010b(settableBeanPropertyM64003d, m64111y0(jsonParser, deserializationContext, settableBeanPropertyM64003d));
                } else {
                    jsonParser.mo61985B1();
                }
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        return propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
    }
}
