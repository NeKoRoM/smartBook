package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.cfg.HandlerInstantiator;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.impl.WritableObjectId;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.json.C14170v8;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class DefaultSerializerProvider extends SerializerProvider implements Serializable {

    /* JADX INFO: renamed from: q */
    protected transient Map f71214q;

    /* JADX INFO: renamed from: r */
    protected transient ArrayList f71215r;

    /* JADX INFO: renamed from: s */
    protected transient JsonGenerator f71216s;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Impl extends DefaultSerializerProvider {
        public Impl() {
        }

        protected Impl(SerializerProvider serializerProvider, SerializationConfig serializationConfig, SerializerFactory serializerFactory) {
            super(serializerProvider, serializationConfig, serializerFactory);
        }

        @Override // com.fasterxml.jackson.databind.ser.DefaultSerializerProvider
        /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
        public Impl mo65045E0(SerializationConfig serializationConfig, SerializerFactory serializerFactory) {
            return new Impl(this, serializationConfig, serializerFactory);
        }
    }

    protected DefaultSerializerProvider() {
    }

    protected DefaultSerializerProvider(SerializerProvider serializerProvider, SerializationConfig serializationConfig, SerializerFactory serializerFactory) {
        super(serializerProvider, serializationConfig, serializerFactory);
    }

    /* JADX INFO: renamed from: A0 */
    private final void m65041A0(JsonGenerator jsonGenerator, Object obj, JsonSerializer jsonSerializer) throws IOException {
        try {
            jsonSerializer.mo63179f(obj, jsonGenerator, this);
        } catch (Exception e3) {
            throw m65043D0(jsonGenerator, e3);
        }
    }

    /* JADX INFO: renamed from: B0 */
    private final void m65042B0(JsonGenerator jsonGenerator, Object obj, JsonSerializer jsonSerializer, PropertyName propertyName) throws IOException {
        try {
            jsonGenerator.mo61902A1();
            jsonGenerator.mo61974z0(propertyName.m63337j(this.f70235b));
            jsonSerializer.mo63179f(obj, jsonGenerator, this);
            jsonGenerator.mo61968w0();
        } catch (Exception e3) {
            throw m65043D0(jsonGenerator, e3);
        }
    }

    /* JADX INFO: renamed from: D0 */
    private IOException m65043D0(JsonGenerator jsonGenerator, Exception exc) {
        if (exc instanceof IOException) {
            return (IOException) exc;
        }
        String strM65536o = ClassUtil.m65536o(exc);
        if (strM65536o == null) {
            strM65536o = "[no message for " + exc.getClass().getName() + C14170v8.i.f104248e;
        }
        return new JsonMappingException(jsonGenerator, strM65536o, exc);
    }

    /* JADX INFO: renamed from: C0 */
    protected void m65044C0(JsonGenerator jsonGenerator) throws IOException {
        try {
            m63386c0().mo63179f(null, jsonGenerator, this);
        } catch (Exception e3) {
            throw m65043D0(jsonGenerator, e3);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public abstract DefaultSerializerProvider mo65045E0(SerializationConfig serializationConfig, SerializerFactory serializerFactory);

    /* JADX INFO: renamed from: F0 */
    public void m65046F0(JsonGenerator jsonGenerator, Object obj, JavaType javaType, JsonSerializer jsonSerializer, TypeSerializer typeSerializer) throws IOException {
        boolean zM63354l0;
        this.f71216s = jsonGenerator;
        if (obj == null) {
            m65044C0(jsonGenerator);
            return;
        }
        if (javaType != null && !javaType.m63133s().isAssignableFrom(obj.getClass())) {
            m63358A(obj, javaType);
        }
        if (jsonSerializer == null) {
            jsonSerializer = (javaType == null || !javaType.mo63101F()) ? m63381X(obj.getClass(), null) : m63379V(javaType, null);
        }
        PropertyName propertyNameM63536V = this.f70235b.m63536V();
        if (propertyNameM63536V == null) {
            zM63354l0 = this.f70235b.m63354l0(SerializationFeature.WRAP_ROOT_VALUE);
            if (zM63354l0) {
                jsonGenerator.mo61902A1();
                jsonGenerator.mo61974z0(this.f70235b.m63527M(obj.getClass()).m63337j(this.f70235b));
            }
        } else if (propertyNameM63536V.m63336i()) {
            zM63354l0 = false;
        } else {
            jsonGenerator.mo61902A1();
            jsonGenerator.mo61903B0(propertyNameM63536V.m63331c());
            zM63354l0 = true;
        }
        try {
            jsonSerializer.mo63180g(obj, jsonGenerator, this, typeSerializer);
            if (zM63354l0) {
                jsonGenerator.mo61968w0();
            }
        } catch (Exception e3) {
            throw m65043D0(jsonGenerator, e3);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public void m65047G0(JsonGenerator jsonGenerator, Object obj) {
        this.f71216s = jsonGenerator;
        if (obj == null) {
            m65044C0(jsonGenerator);
            return;
        }
        Class<?> cls = obj.getClass();
        JsonSerializer jsonSerializerM63377T = m63377T(cls, true, null);
        PropertyName propertyNameM63536V = this.f70235b.m63536V();
        if (propertyNameM63536V == null) {
            if (this.f70235b.m63354l0(SerializationFeature.WRAP_ROOT_VALUE)) {
                m65042B0(jsonGenerator, obj, jsonSerializerM63377T, this.f70235b.m63527M(cls));
                return;
            }
        } else if (!propertyNameM63536V.m63336i()) {
            m65042B0(jsonGenerator, obj, jsonSerializerM63377T, propertyNameM63536V);
            return;
        }
        m65041A0(jsonGenerator, obj, jsonSerializerM63377T);
    }

    /* JADX INFO: renamed from: H0 */
    public void m65048H0(JsonGenerator jsonGenerator, Object obj, JavaType javaType) throws IOException {
        this.f71216s = jsonGenerator;
        if (obj == null) {
            m65044C0(jsonGenerator);
            return;
        }
        if (!javaType.m63133s().isAssignableFrom(obj.getClass())) {
            m63358A(obj, javaType);
        }
        JsonSerializer jsonSerializerM63376S = m63376S(javaType, true, null);
        PropertyName propertyNameM63536V = this.f70235b.m63536V();
        if (propertyNameM63536V == null) {
            if (this.f70235b.m63354l0(SerializationFeature.WRAP_ROOT_VALUE)) {
                m65042B0(jsonGenerator, obj, jsonSerializerM63376S, this.f70235b.m63526L(javaType));
                return;
            }
        } else if (!propertyNameM63536V.m63336i()) {
            m65042B0(jsonGenerator, obj, jsonSerializerM63376S, propertyNameM63536V);
            return;
        }
        m65041A0(jsonGenerator, obj, jsonSerializerM63376S);
    }

    /* JADX INFO: renamed from: I0 */
    public void m65049I0(JsonGenerator jsonGenerator, Object obj, JavaType javaType, JsonSerializer jsonSerializer) throws IOException {
        this.f71216s = jsonGenerator;
        if (obj == null) {
            m65044C0(jsonGenerator);
            return;
        }
        if (javaType != null && !javaType.m63133s().isAssignableFrom(obj.getClass())) {
            m63358A(obj, javaType);
        }
        if (jsonSerializer == null) {
            jsonSerializer = m63376S(javaType, true, null);
        }
        PropertyName propertyNameM63536V = this.f70235b.m63536V();
        if (propertyNameM63536V == null) {
            if (this.f70235b.m63354l0(SerializationFeature.WRAP_ROOT_VALUE)) {
                m65042B0(jsonGenerator, obj, jsonSerializer, javaType == null ? this.f70235b.m63527M(obj.getClass()) : this.f70235b.m63526L(javaType));
                return;
            }
        } else if (!propertyNameM63536V.m63336i()) {
            m65042B0(jsonGenerator, obj, jsonSerializer, propertyNameM63536V);
            return;
        }
        m65041A0(jsonGenerator, obj, jsonSerializer);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    @Override // com.fasterxml.jackson.databind.SerializerProvider
    /* JADX INFO: renamed from: O */
    public WritableObjectId mo63372O(Object obj, ObjectIdGenerator objectIdGenerator) {
        ObjectIdGenerator objectIdGeneratorMo61830i;
        Map map = this.f71214q;
        if (map == null) {
            this.f71214q = m65050z0();
        } else {
            WritableObjectId writableObjectId = (WritableObjectId) map.get(obj);
            if (writableObjectId != null) {
                return writableObjectId;
            }
        }
        ArrayList arrayList = this.f71215r;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    objectIdGeneratorMo61830i = (ObjectIdGenerator) this.f71215r.get(i3);
                    if (objectIdGeneratorMo61830i.mo61823a(objectIdGenerator)) {
                        break;
                    }
                    i3++;
                }
            }
            if (objectIdGeneratorMo61830i == null) {
                objectIdGeneratorMo61830i = objectIdGenerator.mo61830i(this);
                this.f71215r.add(objectIdGeneratorMo61830i);
            }
            WritableObjectId writableObjectId2 = new WritableObjectId(objectIdGeneratorMo61830i);
            this.f71214q.put(obj, writableObjectId2);
            return writableObjectId2;
        }
        this.f71215r = new ArrayList(8);
        objectIdGeneratorMo61830i = null;
        if (objectIdGeneratorMo61830i == null) {
            objectIdGeneratorMo61830i = objectIdGenerator.mo61830i(this);
            this.f71215r.add(objectIdGeneratorMo61830i);
        }
        WritableObjectId writableObjectId3 = new WritableObjectId(objectIdGeneratorMo61830i);
        this.f71214q.put(obj, writableObjectId3);
        return writableObjectId3;
    }

    @Override // com.fasterxml.jackson.databind.SerializerProvider
    /* JADX INFO: renamed from: g0 */
    public JsonGenerator mo63390g0() {
        return this.f71216s;
    }

    @Override // com.fasterxml.jackson.databind.SerializerProvider
    /* JADX INFO: renamed from: n0 */
    public Object mo63396n0(BeanPropertyDefinition beanPropertyDefinition, Class cls) {
        if (cls == null) {
            return null;
        }
        HandlerInstantiator handlerInstantiatorM63522w = this.f70235b.m63522w();
        Object objM63481c = handlerInstantiatorM63522w != null ? handlerInstantiatorM63522w.m63481c(this.f70235b, beanPropertyDefinition, cls) : null;
        return objM63481c == null ? ClassUtil.m65530l(cls, this.f70235b.m63504b()) : objM63481c;
    }

    @Override // com.fasterxml.jackson.databind.SerializerProvider
    /* JADX INFO: renamed from: o0 */
    public boolean mo63397o0(Object obj) throws JsonMappingException {
        if (obj == null) {
            return true;
        }
        try {
            return obj.equals(null);
        } catch (Throwable th) {
            m63401s0(obj.getClass(), String.format("Problem determining whether filter of type '%s' should filter out `null` values: (%s) %s", obj.getClass().getName(), th.getClass().getName(), ClassUtil.m65536o(th)), th);
            return false;
        }
    }

    @Override // com.fasterxml.jackson.databind.SerializerProvider
    /* JADX INFO: renamed from: x0 */
    public JsonSerializer mo63410x0(Annotated annotated, Object obj) throws InvalidDefinitionException {
        JsonSerializer jsonSerializer;
        if (obj == null) {
            return null;
        }
        if (obj instanceof JsonSerializer) {
            jsonSerializer = (JsonSerializer) obj;
        } else {
            if (!(obj instanceof Class)) {
                mo62987r(annotated.mo64415e(), "AnnotationIntrospector returned serializer definition of type " + obj.getClass().getName() + "; expected type JsonSerializer or Class<JsonSerializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == JsonSerializer.None.class || ClassUtil.m65491J(cls)) {
                return null;
            }
            if (!JsonSerializer.class.isAssignableFrom(cls)) {
                mo62987r(annotated.mo64415e(), "AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonSerializer>");
            }
            HandlerInstantiator handlerInstantiatorM63522w = this.f70235b.m63522w();
            JsonSerializer jsonSerializerM63486h = handlerInstantiatorM63522w != null ? handlerInstantiatorM63522w.m63486h(this.f70235b, annotated, cls) : null;
            jsonSerializer = jsonSerializerM63486h == null ? (JsonSerializer) ClassUtil.m65530l(cls, this.f70235b.m63504b()) : jsonSerializerM63486h;
        }
        return m63413z(jsonSerializer);
    }

    /* JADX INFO: renamed from: z0 */
    protected Map m65050z0() {
        return m63399q0(SerializationFeature.USE_EQUALITY_FOR_OBJECT_ID) ? new HashMap() : new IdentityHashMap();
    }
}
