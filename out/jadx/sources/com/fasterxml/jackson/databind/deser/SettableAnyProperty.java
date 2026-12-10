package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.json.C14170v8;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class SettableAnyProperty implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final BeanProperty f70452b;

    /* JADX INFO: renamed from: c */
    protected final AnnotatedMember f70453c;

    /* JADX INFO: renamed from: d */
    final boolean f70454d;

    /* JADX INFO: renamed from: f */
    protected final JavaType f70455f;

    /* JADX INFO: renamed from: g */
    protected JsonDeserializer f70456g;

    /* JADX INFO: renamed from: h */
    protected final TypeDeserializer f70457h;

    /* JADX INFO: renamed from: i */
    protected final KeyDeserializer f70458i;

    private static class AnySetterReferring extends ReadableObjectId.Referring {

        /* JADX INFO: renamed from: c */
        private final SettableAnyProperty f70459c;

        /* JADX INFO: renamed from: d */
        private final Object f70460d;

        /* JADX INFO: renamed from: e */
        private final String f70461e;

        public AnySetterReferring(SettableAnyProperty settableAnyProperty, UnresolvedForwardReference unresolvedForwardReference, Class cls, Object obj, String str) {
            super(unresolvedForwardReference, cls);
            this.f70459c = settableAnyProperty;
            this.f70460d = obj;
            this.f70461e = str;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.ReadableObjectId.Referring
        /* JADX INFO: renamed from: c */
        public void mo63655c(Object obj, Object obj2) throws IOException {
            if (m64030d(obj)) {
                this.f70459c.m63834j(this.f70460d, this.f70461e, obj2);
                return;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj.toString() + "] that wasn't previously registered.");
        }
    }

    public SettableAnyProperty(BeanProperty beanProperty, AnnotatedMember annotatedMember, JavaType javaType, KeyDeserializer keyDeserializer, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer) {
        this.f70452b = beanProperty;
        this.f70453c = annotatedMember;
        this.f70455f = javaType;
        this.f70456g = jsonDeserializer;
        this.f70457h = typeDeserializer;
        this.f70458i = keyDeserializer;
        this.f70454d = annotatedMember instanceof AnnotatedField;
    }

    /* JADX INFO: renamed from: e */
    private String m63826e() {
        return this.f70453c.mo64450k().getName();
    }

    /* JADX INFO: renamed from: a */
    protected void m63827a(Exception exc, Object obj, Object obj2) throws IOException {
        if (!(exc instanceof IllegalArgumentException)) {
            ClassUtil.m65525i0(exc);
            ClassUtil.m65527j0(exc);
            Throwable thM65487F = ClassUtil.m65487F(exc);
            throw new JsonMappingException((Closeable) null, ClassUtil.m65536o(thM65487F), thM65487F);
        }
        String strM65522h = ClassUtil.m65522h(obj2);
        StringBuilder sb = new StringBuilder("Problem deserializing \"any\" property '");
        sb.append(obj);
        sb.append("' of class " + m63826e() + " (expected type: ");
        sb.append(this.f70455f);
        sb.append("; actual type: ");
        sb.append(strM65522h);
        sb.append(")");
        String strM65536o = ClassUtil.m65536o(exc);
        if (strM65536o != null) {
            sb.append(", problem: ");
            sb.append(strM65536o);
        } else {
            sb.append(" (no error message provided)");
        }
        throw new JsonMappingException((Closeable) null, sb.toString(), exc);
    }

    /* JADX INFO: renamed from: b */
    public Object m63828b(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
            return this.f70456g.getNullValue(deserializationContext);
        }
        TypeDeserializer typeDeserializer = this.f70457h;
        return typeDeserializer != null ? this.f70456g.deserializeWithType(jsonParser, deserializationContext, typeDeserializer) : this.f70456g.deserialize(jsonParser, deserializationContext);
    }

    /* JADX INFO: renamed from: c */
    public final void m63829c(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) throws IOException {
        try {
            KeyDeserializer keyDeserializer = this.f70458i;
            m63834j(obj, keyDeserializer == null ? str : keyDeserializer.mo63183a(str, deserializationContext), m63828b(jsonParser, deserializationContext));
        } catch (UnresolvedForwardReference e3) {
            if (this.f70456g.getObjectIdReader() == null) {
                throw JsonMappingException.m63144m(jsonParser, "Unresolved forward reference but no identity info.", e3);
            }
            e3.m63860x().m64020a(new AnySetterReferring(this, e3, this.f70455f.m63133s(), obj, str));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m63830d(DeserializationConfig deserializationConfig) {
        this.f70453c.m64483i(deserializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    /* JADX INFO: renamed from: f */
    public BeanProperty m63831f() {
        return this.f70452b;
    }

    /* JADX INFO: renamed from: g */
    public JavaType m63832g() {
        return this.f70455f;
    }

    /* JADX INFO: renamed from: i */
    public boolean m63833i() {
        return this.f70456g != null;
    }

    /* JADX INFO: renamed from: j */
    public void m63834j(Object obj, Object obj2, Object obj3) throws IOException {
        try {
            if (this.f70454d) {
                Map map = (Map) ((AnnotatedField) this.f70453c).mo64452o(obj);
                if (map != null) {
                    map.put(obj2, obj3);
                }
            } else {
                ((AnnotatedMethod) this.f70453c).m64486A(obj, obj2, obj3);
            }
        } catch (Exception e3) {
            m63827a(e3, obj2, obj3);
        }
    }

    /* JADX INFO: renamed from: k */
    public SettableAnyProperty m63835k(JsonDeserializer jsonDeserializer) {
        return new SettableAnyProperty(this.f70452b, this.f70453c, this.f70455f, this.f70458i, jsonDeserializer, this.f70457h);
    }

    public String toString() {
        return "[any property on class " + m63826e() + C14170v8.i.f104248e;
    }
}
