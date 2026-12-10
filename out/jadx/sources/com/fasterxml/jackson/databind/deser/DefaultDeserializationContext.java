package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdResolver;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.InjectableValues;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.cfg.HandlerInstantiator;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DefaultDeserializationContext extends DeserializationContext implements Serializable {

    /* JADX INFO: renamed from: p */
    protected transient LinkedHashMap f70446p;

    /* JADX INFO: renamed from: q */
    private List f70447q;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Impl extends DefaultDeserializationContext {
        private Impl(Impl impl, DeserializationConfig deserializationConfig) {
            super(impl, deserializationConfig);
        }

        private Impl(Impl impl, DeserializationConfig deserializationConfig, JsonParser jsonParser, InjectableValues injectableValues) {
            super(impl, deserializationConfig, jsonParser, injectableValues);
        }

        private Impl(Impl impl, DeserializerFactory deserializerFactory) {
            super(impl, deserializerFactory);
        }

        public Impl(DeserializerFactory deserializerFactory) {
            super(deserializerFactory, (DeserializerCache) null);
        }

        @Override // com.fasterxml.jackson.databind.deser.DefaultDeserializationContext
        /* JADX INFO: renamed from: a1 */
        public DefaultDeserializationContext mo63783a1(DeserializationConfig deserializationConfig) {
            return new Impl(this, deserializationConfig);
        }

        @Override // com.fasterxml.jackson.databind.deser.DefaultDeserializationContext
        /* JADX INFO: renamed from: b1 */
        public DefaultDeserializationContext mo63784b1(DeserializationConfig deserializationConfig, JsonParser jsonParser, InjectableValues injectableValues) {
            return new Impl(this, deserializationConfig, jsonParser, injectableValues);
        }

        @Override // com.fasterxml.jackson.databind.deser.DefaultDeserializationContext
        /* JADX INFO: renamed from: f1 */
        public DefaultDeserializationContext mo63788f1(DeserializerFactory deserializerFactory) {
            return new Impl(this, deserializerFactory);
        }
    }

    protected DefaultDeserializationContext(DefaultDeserializationContext defaultDeserializationContext, DeserializationConfig deserializationConfig) {
        super(defaultDeserializationContext, deserializationConfig);
    }

    protected DefaultDeserializationContext(DefaultDeserializationContext defaultDeserializationContext, DeserializationConfig deserializationConfig, JsonParser jsonParser, InjectableValues injectableValues) {
        super(defaultDeserializationContext, deserializationConfig, jsonParser, injectableValues);
    }

    protected DefaultDeserializationContext(DefaultDeserializationContext defaultDeserializationContext, DeserializerFactory deserializerFactory) {
        super(defaultDeserializationContext, deserializerFactory);
    }

    protected DefaultDeserializationContext(DeserializerFactory deserializerFactory, DeserializerCache deserializerCache) {
        super(deserializerFactory, deserializerCache);
    }

    @Override // com.fasterxml.jackson.databind.DeserializationContext
    /* JADX INFO: renamed from: E */
    public JsonDeserializer mo63019E(Annotated annotated, Object obj) {
        JsonDeserializer jsonDeserializer;
        if (obj == null) {
            return null;
        }
        if (obj instanceof JsonDeserializer) {
            jsonDeserializer = (JsonDeserializer) obj;
        } else {
            if (!(obj instanceof Class)) {
                throw new IllegalStateException("AnnotationIntrospector returned deserializer definition of type " + obj.getClass().getName() + "; expected type JsonDeserializer or Class<JsonDeserializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == JsonDeserializer.None.class || ClassUtil.m65491J(cls)) {
                return null;
            }
            if (!JsonDeserializer.class.isAssignableFrom(cls)) {
                throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonDeserializer>");
            }
            HandlerInstantiator handlerInstantiatorM63522w = this.f70002d.m63522w();
            JsonDeserializer jsonDeserializerM63480b = handlerInstantiatorM63522w != null ? handlerInstantiatorM63522w.m63480b(this.f70002d, annotated, cls) : null;
            jsonDeserializer = jsonDeserializerM63480b == null ? (JsonDeserializer) ClassUtil.m65530l(cls, this.f70002d.m63504b()) : jsonDeserializerM63480b;
        }
        if (jsonDeserializer instanceof ResolvableDeserializer) {
            ((ResolvableDeserializer) jsonDeserializer).mo63682b(this);
        }
        return jsonDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.DeserializationContext
    /* JADX INFO: renamed from: N */
    public ReadableObjectId mo63037N(Object obj, ObjectIdGenerator objectIdGenerator, ObjectIdResolver objectIdResolver) {
        ObjectIdResolver objectIdResolverMo61837c = null;
        if (obj == null) {
            return null;
        }
        ObjectIdGenerator.IdKey idKeyMo61828f = objectIdGenerator.mo61828f(obj);
        LinkedHashMap linkedHashMap = this.f70446p;
        if (linkedHashMap == null) {
            this.f70446p = new LinkedHashMap();
        } else {
            ReadableObjectId readableObjectId = (ReadableObjectId) linkedHashMap.get(idKeyMo61828f);
            if (readableObjectId != null) {
                return readableObjectId;
            }
        }
        List<ObjectIdResolver> list = this.f70447q;
        if (list != null) {
            for (ObjectIdResolver objectIdResolver2 : list) {
                if (objectIdResolver2.mo61838d(objectIdResolver)) {
                    objectIdResolverMo61837c = objectIdResolver2;
                    break;
                }
            }
        } else {
            this.f70447q = new ArrayList(8);
        }
        if (objectIdResolverMo61837c == null) {
            objectIdResolverMo61837c = objectIdResolver.mo61837c(this);
            this.f70447q.add(objectIdResolverMo61837c);
        }
        ReadableObjectId readableObjectIdM63785c1 = m63785c1(idKeyMo61828f);
        readableObjectIdM63785c1.m64026g(objectIdResolverMo61837c);
        this.f70446p.put(idKeyMo61828f, readableObjectIdM63785c1);
        return readableObjectIdM63785c1;
    }

    /* JADX INFO: renamed from: Y0 */
    protected Object m63781Y0(JsonParser jsonParser, JavaType javaType, JsonDeserializer jsonDeserializer, Object obj) throws JsonMappingException {
        String strM63331c = this.f70002d.m63526L(javaType).m63331c();
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        JsonToken jsonToken = JsonToken.START_OBJECT;
        if (jsonTokenMo62014i != jsonToken) {
            m63040O0(javaType, jsonToken, "Current token not START_OBJECT (needed to unwrap root name %s), but %s", ClassUtil.m65503V(strM63331c), jsonParser.mo62014i());
        }
        JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonTokenMo62019j1 != jsonToken2) {
            m63040O0(javaType, jsonToken2, "Current token not FIELD_NAME (to contain expected root name %s), but %s", ClassUtil.m65503V(strM63331c), jsonParser.mo62014i());
        }
        String strMo62011h = jsonParser.mo62011h();
        if (!strM63331c.equals(strMo62011h)) {
            m63032K0(javaType, strMo62011h, "Root name (%s) does not match expected (%s) for type %s", ClassUtil.m65503V(strMo62011h), ClassUtil.m65503V(strM63331c), ClassUtil.m65488G(javaType));
        }
        jsonParser.mo62019j1();
        Object objDeserialize = obj == null ? jsonDeserializer.deserialize(jsonParser, this) : jsonDeserializer.deserialize(jsonParser, this, obj);
        JsonToken jsonTokenMo62019j2 = jsonParser.mo62019j1();
        JsonToken jsonToken3 = JsonToken.END_OBJECT;
        if (jsonTokenMo62019j2 != jsonToken3) {
            m63040O0(javaType, jsonToken3, "Current token not END_OBJECT (to match wrapper object with root name %s), but %s", ClassUtil.m65503V(strM63331c), jsonParser.mo62014i());
        }
        return objDeserialize;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m63782Z0() throws UnresolvedForwardReference {
        if (this.f70446p != null && m63081u0(DeserializationFeature.FAIL_ON_UNRESOLVED_OBJECT_IDS)) {
            Iterator it = this.f70446p.entrySet().iterator();
            UnresolvedForwardReference unresolvedForwardReferenceM63862z = null;
            while (it.hasNext()) {
                ReadableObjectId readableObjectId = (ReadableObjectId) ((Map.Entry) it.next()).getValue();
                if (readableObjectId.m64023d() && !m63787e1(readableObjectId)) {
                    if (unresolvedForwardReferenceM63862z == null) {
                        unresolvedForwardReferenceM63862z = new UnresolvedForwardReference(m63059Y(), "Unresolved forward references for: ").m63862z();
                    }
                    Object obj = readableObjectId.m64022c().f69339d;
                    Iterator itM64024e = readableObjectId.m64024e();
                    while (itM64024e.hasNext()) {
                        ReadableObjectId.Referring referring = (ReadableObjectId.Referring) itM64024e.next();
                        unresolvedForwardReferenceM63862z.m63858v(obj, referring.m64028a(), referring.m64029b());
                    }
                }
            }
            if (unresolvedForwardReferenceM63862z != null) {
                throw unresolvedForwardReferenceM63862z;
            }
        }
    }

    /* JADX INFO: renamed from: a1 */
    public abstract DefaultDeserializationContext mo63783a1(DeserializationConfig deserializationConfig);

    /* JADX INFO: renamed from: b1 */
    public abstract DefaultDeserializationContext mo63784b1(DeserializationConfig deserializationConfig, JsonParser jsonParser, InjectableValues injectableValues);

    /* JADX INFO: renamed from: c1 */
    protected ReadableObjectId m63785c1(ObjectIdGenerator.IdKey idKey) {
        return new ReadableObjectId(idKey);
    }

    /* JADX INFO: renamed from: d1 */
    public Object m63786d1(JsonParser jsonParser, JavaType javaType, JsonDeserializer jsonDeserializer, Object obj) {
        if (this.f70002d.m63008t0()) {
            return m63781Y0(jsonParser, javaType, jsonDeserializer, obj);
        }
        return obj == null ? jsonDeserializer.deserialize(jsonParser, this) : jsonDeserializer.deserialize(jsonParser, this, obj);
    }

    /* JADX INFO: renamed from: e1 */
    protected boolean m63787e1(ReadableObjectId readableObjectId) {
        return readableObjectId.m64027h(this);
    }

    /* JADX INFO: renamed from: f1 */
    public abstract DefaultDeserializationContext mo63788f1(DeserializerFactory deserializerFactory);

    @Override // com.fasterxml.jackson.databind.DeserializationContext
    /* JADX INFO: renamed from: w0 */
    public final KeyDeserializer mo63085w0(Annotated annotated, Object obj) {
        KeyDeserializer keyDeserializer;
        if (obj == null) {
            return null;
        }
        if (obj instanceof KeyDeserializer) {
            keyDeserializer = (KeyDeserializer) obj;
        } else {
            if (!(obj instanceof Class)) {
                throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + obj.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == KeyDeserializer.None.class || ClassUtil.m65491J(cls)) {
                return null;
            }
            if (!KeyDeserializer.class.isAssignableFrom(cls)) {
                throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<KeyDeserializer>");
            }
            HandlerInstantiator handlerInstantiatorM63522w = this.f70002d.m63522w();
            KeyDeserializer keyDeserializerM63482d = handlerInstantiatorM63522w != null ? handlerInstantiatorM63522w.m63482d(this.f70002d, annotated, cls) : null;
            keyDeserializer = keyDeserializerM63482d == null ? (KeyDeserializer) ClassUtil.m65530l(cls, this.f70002d.m63504b()) : keyDeserializerM63482d;
        }
        if (keyDeserializer instanceof ResolvableDeserializer) {
            ((ResolvableDeserializer) keyDeserializer).mo63682b(this);
        }
        return keyDeserializer;
    }
}
