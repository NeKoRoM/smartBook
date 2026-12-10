package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes11.dex */
public abstract class TypeDeserializerBase extends TypeDeserializer implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final TypeIdResolver f71075b;

    /* JADX INFO: renamed from: c */
    protected final JavaType f71076c;

    /* JADX INFO: renamed from: d */
    protected final BeanProperty f71077d;

    /* JADX INFO: renamed from: f */
    protected final JavaType f71078f;

    /* JADX INFO: renamed from: g */
    protected final String f71079g;

    /* JADX INFO: renamed from: h */
    protected final boolean f71080h;

    /* JADX INFO: renamed from: i */
    protected final Map f71081i;

    /* JADX INFO: renamed from: j */
    protected JsonDeserializer f71082j;

    protected TypeDeserializerBase(JavaType javaType, TypeIdResolver typeIdResolver, String str, boolean z2, JavaType javaType2) {
        this.f71076c = javaType;
        this.f71075b = typeIdResolver;
        this.f71079g = ClassUtil.m65507Z(str);
        this.f71080h = z2;
        this.f71081i = new ConcurrentHashMap(16, 0.75f, 2);
        this.f71078f = javaType2;
        this.f71077d = null;
    }

    protected TypeDeserializerBase(TypeDeserializerBase typeDeserializerBase, BeanProperty beanProperty) {
        this.f71076c = typeDeserializerBase.f71076c;
        this.f71075b = typeDeserializerBase.f71075b;
        this.f71079g = typeDeserializerBase.f71079g;
        this.f71080h = typeDeserializerBase.f71080h;
        this.f71081i = typeDeserializerBase.f71081i;
        this.f71078f = typeDeserializerBase.f71078f;
        this.f71082j = typeDeserializerBase.f71082j;
        this.f71077d = beanProperty;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: i */
    public Class mo64787i() {
        return ClassUtil.m65515d0(this.f71078f);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: j */
    public final String mo64788j() {
        return this.f71079g;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: k */
    public TypeIdResolver mo64789k() {
        return this.f71075b;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: n */
    public boolean mo64791n() {
        return this.f71078f != null;
    }

    /* JADX INFO: renamed from: o */
    protected Object m64845o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws JsonMappingException {
        JsonDeserializer jsonDeserializerM64847q;
        if (obj == null) {
            jsonDeserializerM64847q = m64846p(deserializationContext);
            if (jsonDeserializerM64847q == null) {
                return deserializationContext.m63026H0(m64850t(), "No (native) type id found when one was expected for polymorphic type handling", new Object[0]);
            }
        } else {
            jsonDeserializerM64847q = m64847q(deserializationContext, obj instanceof String ? (String) obj : String.valueOf(obj));
        }
        return jsonDeserializerM64847q.deserialize(jsonParser, deserializationContext);
    }

    /* JADX INFO: renamed from: p */
    protected final JsonDeserializer m64846p(DeserializationContext deserializationContext) {
        JsonDeserializer jsonDeserializer;
        JavaType javaType = this.f71078f;
        if (javaType == null) {
            if (deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_INVALID_SUBTYPE)) {
                return null;
            }
            return NullifyingDeserializer.f70671g;
        }
        if (ClassUtil.m65491J(javaType.m63133s())) {
            return NullifyingDeserializer.f70671g;
        }
        synchronized (this.f71078f) {
            try {
                if (this.f71082j == null) {
                    this.f71082j = deserializationContext.m63029J(this.f71078f, this.f71077d);
                }
                jsonDeserializer = this.f71082j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: q */
    protected final JsonDeserializer m64847q(DeserializationContext deserializationContext, String str) throws JsonMappingException {
        JsonDeserializer jsonDeserializerM63029J;
        JsonDeserializer jsonDeserializerM64846p = (JsonDeserializer) this.f71081i.get(str);
        if (jsonDeserializerM64846p == null) {
            JavaType javaTypeMo64794c = this.f71075b.mo64794c(deserializationContext, str);
            if (javaTypeMo64794c == null) {
                jsonDeserializerM64846p = m64846p(deserializationContext);
                if (jsonDeserializerM64846p == null) {
                    JavaType javaTypeM64849s = m64849s(deserializationContext, str);
                    if (javaTypeM64849s == null) {
                        return NullifyingDeserializer.f70671g;
                    }
                    jsonDeserializerM63029J = deserializationContext.m63029J(javaTypeM64849s, this.f71077d);
                }
                this.f71081i.put(str, jsonDeserializerM64846p);
            } else {
                JavaType javaType = this.f71076c;
                if (javaType != null && javaType.getClass() == javaTypeMo64794c.getClass() && !javaTypeMo64794c.mo63139y()) {
                    try {
                        javaTypeMo64794c = deserializationContext.m63015C(this.f71076c, javaTypeMo64794c.m63133s());
                    } catch (IllegalArgumentException e3) {
                        throw deserializationContext.mo62984o(this.f71076c, str, e3.getMessage());
                    }
                }
                jsonDeserializerM63029J = deserializationContext.m63029J(javaTypeMo64794c, this.f71077d);
            }
            jsonDeserializerM64846p = jsonDeserializerM63029J;
            this.f71081i.put(str, jsonDeserializerM64846p);
        }
        return jsonDeserializerM64846p;
    }

    /* JADX INFO: renamed from: r */
    protected JavaType m64848r(DeserializationContext deserializationContext, String str) {
        return deserializationContext.m63064d0(this.f71076c, this.f71075b, str);
    }

    /* JADX INFO: renamed from: s */
    protected JavaType m64849s(DeserializationContext deserializationContext, String str) {
        String str2;
        String strMo64793b = this.f71075b.mo64793b();
        if (strMo64793b == null) {
            str2 = "type ids are not statically known";
        } else {
            str2 = "known type ids = " + strMo64793b;
        }
        BeanProperty beanProperty = this.f71077d;
        if (beanProperty != null) {
            str2 = String.format("%s (for POJO property '%s')", str2, beanProperty.getName());
        }
        return deserializationContext.m63072m0(this.f71076c, str, this.f71075b, str2);
    }

    /* JADX INFO: renamed from: t */
    public JavaType m64850t() {
        return this.f71076c;
    }

    public String toString() {
        return '[' + getClass().getName() + "; base-type:" + this.f71076c + "; id-resolver: " + this.f71075b + ']';
    }

    /* JADX INFO: renamed from: u */
    public String m64851u() {
        return this.f71076c.m63133s().getName();
    }
}
