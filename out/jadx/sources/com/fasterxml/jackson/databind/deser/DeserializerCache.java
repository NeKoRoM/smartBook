package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;
import com.fasterxml.jackson.databind.util.LRUMap;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes12.dex */
public final class DeserializerCache implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final LRUMap f70449b;

    /* JADX INFO: renamed from: c */
    protected final HashMap f70450c;

    public DeserializerCache() {
        this(2000);
    }

    public DeserializerCache(int i3) {
        this.f70450c = new HashMap(8);
        this.f70449b = new LRUMap(Math.min(64, i3 >> 2), i3);
    }

    /* JADX INFO: renamed from: i */
    private boolean m63801i(JavaType javaType) {
        if (!javaType.mo63101F()) {
            return false;
        }
        JavaType javaTypeMo63127m = javaType.mo63127m();
        if (javaTypeMo63127m == null || (javaTypeMo63127m.m63137w() == null && javaTypeMo63127m.m63136v() == null)) {
            return javaType.mo63107L() && javaType.mo63132r().m63137w() != null;
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    private Class m63802j(Object obj, String str, Class cls) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Class) {
            Class cls2 = (Class) obj;
            if (cls2 == cls || ClassUtil.m65491J(cls2)) {
                return null;
            }
            return cls2;
        }
        throw new IllegalStateException("AnnotationIntrospector." + str + "() returned value of type " + obj.getClass().getName() + ": expected type JsonSerializer or Class<JsonSerializer> instead");
    }

    /* JADX INFO: renamed from: q */
    private JavaType m63803q(DeserializationContext deserializationContext, Annotated annotated, JavaType javaType) {
        Object objMo62895f;
        JsonDeserializer jsonDeserializerMo63019E;
        JavaType javaTypeMo63132r;
        Object objMo62926w;
        KeyDeserializer keyDeserializerMo63085w0;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        if (annotationIntrospectorM63043Q == null) {
            return javaType;
        }
        if (javaType.mo63107L() && (javaTypeMo63132r = javaType.mo63132r()) != null && javaTypeMo63132r.m63137w() == null && (objMo62926w = annotationIntrospectorM63043Q.mo62926w(annotated)) != null && (keyDeserializerMo63085w0 = deserializationContext.mo63085w0(annotated, objMo62926w)) != null) {
            javaType = ((MapLikeType) javaType).mo65360g0(keyDeserializerMo63085w0);
        }
        JavaType javaTypeMo63127m = javaType.mo63127m();
        if (javaTypeMo63127m != null && javaTypeMo63127m.m63137w() == null && (objMo62895f = annotationIntrospectorM63043Q.mo62895f(annotated)) != null) {
            if (objMo62895f instanceof JsonDeserializer) {
                jsonDeserializerMo63019E = (JsonDeserializer) objMo62895f;
            } else {
                Class clsM63802j = m63802j(objMo62895f, "findContentDeserializer", JsonDeserializer.None.class);
                jsonDeserializerMo63019E = clsM63802j != null ? deserializationContext.mo63019E(annotated, clsM63802j) : null;
            }
            if (jsonDeserializerMo63019E != null) {
                javaType = javaType.mo63117V(jsonDeserializerMo63019E);
            }
        }
        return annotationIntrospectorM63043Q.mo62928x0(deserializationContext.mo62982m(), annotated, javaType);
    }

    /* JADX INFO: renamed from: a */
    protected JsonDeserializer m63804a(DeserializationContext deserializationContext, DeserializerFactory deserializerFactory, JavaType javaType) throws InvalidDefinitionException {
        JsonDeserializer jsonDeserializerM63806c;
        try {
            jsonDeserializerM63806c = m63806c(deserializationContext, deserializerFactory, javaType);
        } catch (IllegalArgumentException e3) {
            deserializationContext.mo62987r(javaType, ClassUtil.m65536o(e3));
            jsonDeserializerM63806c = null;
        }
        if (jsonDeserializerM63806c == null) {
            return null;
        }
        boolean z2 = !m63801i(javaType) && jsonDeserializerM63806c.isCachable();
        if (jsonDeserializerM63806c instanceof ResolvableDeserializer) {
            this.f70450c.put(javaType, jsonDeserializerM63806c);
            ((ResolvableDeserializer) jsonDeserializerM63806c).mo63682b(deserializationContext);
            this.f70450c.remove(javaType);
        }
        if (z2) {
            this.f70449b.m65599b(javaType, jsonDeserializerM63806c);
        }
        return jsonDeserializerM63806c;
    }

    /* JADX INFO: renamed from: b */
    protected JsonDeserializer m63805b(DeserializationContext deserializationContext, DeserializerFactory deserializerFactory, JavaType javaType) {
        JsonDeserializer jsonDeserializer;
        synchronized (this.f70450c) {
            try {
                JsonDeserializer jsonDeserializerM63808e = m63808e(javaType);
                if (jsonDeserializerM63808e != null) {
                    return jsonDeserializerM63808e;
                }
                int size = this.f70450c.size();
                if (size > 0 && (jsonDeserializer = (JsonDeserializer) this.f70450c.get(javaType)) != null) {
                    return jsonDeserializer;
                }
                try {
                    JsonDeserializer jsonDeserializerM63804a = m63804a(deserializationContext, deserializerFactory, javaType);
                    if (size == 0 && this.f70450c.size() > 0) {
                        this.f70450c.clear();
                    }
                    return jsonDeserializerM63804a;
                } catch (Throwable th) {
                    if (size == 0 && this.f70450c.size() > 0) {
                        this.f70450c.clear();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected JsonDeserializer m63806c(DeserializationContext deserializationContext, DeserializerFactory deserializerFactory, JavaType javaType) {
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        if (javaType.mo63097B() || javaType.mo63107L() || javaType.mo63099D()) {
            javaType = deserializerFactory.mo63606o(deserializationConfigMo62982m, javaType);
        }
        BeanDescription beanDescriptionM63004p0 = deserializationConfigMo62982m.m63004p0(javaType);
        JsonDeserializer jsonDeserializerM63813n = m63813n(deserializationContext, beanDescriptionM63004p0.mo62959s());
        if (jsonDeserializerM63813n != null) {
            return jsonDeserializerM63813n;
        }
        JavaType javaTypeM63803q = m63803q(deserializationContext, beanDescriptionM63004p0.mo62959s(), javaType);
        if (javaTypeM63803q != javaType) {
            beanDescriptionM63004p0 = deserializationConfigMo62982m.m63004p0(javaTypeM63803q);
            javaType = javaTypeM63803q;
        }
        Class clsMo62952l = beanDescriptionM63004p0.mo62952l();
        if (clsMo62952l != null) {
            return deserializerFactory.mo63729c(deserializationContext, javaType, beanDescriptionM63004p0, clsMo62952l);
        }
        Converter converterMo62946f = beanDescriptionM63004p0.mo62946f();
        if (converterMo62946f == null) {
            return m63807d(deserializationContext, deserializerFactory, javaType, beanDescriptionM63004p0);
        }
        JavaType javaTypeMo63984a = converterMo62946f.mo63984a(deserializationContext.mo62983n());
        if (!javaTypeMo63984a.m63096A(javaType.m63133s())) {
            beanDescriptionM63004p0 = deserializationConfigMo62982m.m63004p0(javaTypeMo63984a);
        }
        return new StdDelegatingDeserializer(converterMo62946f, javaTypeMo63984a, m63807d(deserializationContext, deserializerFactory, javaTypeMo63984a, beanDescriptionM63004p0));
    }

    /* JADX INFO: renamed from: d */
    protected JsonDeserializer m63807d(DeserializationContext deserializationContext, DeserializerFactory deserializerFactory, JavaType javaType, BeanDescription beanDescription) {
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        if (javaType.m63103H()) {
            return deserializerFactory.mo63591f(deserializationContext, javaType, beanDescription);
        }
        if (javaType.mo63101F()) {
            if (javaType.mo63098C()) {
                return deserializerFactory.mo63583a(deserializationContext, (ArrayType) javaType, beanDescription);
            }
            if (javaType.mo63107L() && beanDescription.mo62947g(null).m61773j() != JsonFormat.Shape.OBJECT) {
                MapLikeType mapLikeType = (MapLikeType) javaType;
                return mapLikeType instanceof MapType ? deserializerFactory.mo63595i(deserializationContext, (MapType) mapLikeType, beanDescription) : deserializerFactory.mo63597j(deserializationContext, mapLikeType, beanDescription);
            }
            if (javaType.mo63099D() && beanDescription.mo62947g(null).m61773j() != JsonFormat.Shape.OBJECT) {
                CollectionLikeType collectionLikeType = (CollectionLikeType) javaType;
                return collectionLikeType instanceof CollectionType ? deserializerFactory.mo63587d(deserializationContext, (CollectionType) collectionLikeType, beanDescription) : deserializerFactory.mo63589e(deserializationContext, collectionLikeType, beanDescription);
            }
        }
        if (javaType.mo62772c()) {
            return deserializerFactory.mo63599k(deserializationContext, (ReferenceType) javaType, beanDescription);
        }
        return JsonNode.class.isAssignableFrom(javaType.m63133s()) ? deserializerFactory.mo63602m(deserializationConfigMo62982m, javaType, beanDescription) : deserializerFactory.mo63728b(deserializationContext, javaType, beanDescription);
    }

    /* JADX INFO: renamed from: e */
    protected JsonDeserializer m63808e(JavaType javaType) {
        if (javaType == null) {
            throw new IllegalArgumentException("Null JavaType passed");
        }
        if (m63801i(javaType)) {
            return null;
        }
        return (JsonDeserializer) this.f70449b.get(javaType);
    }

    /* JADX INFO: renamed from: f */
    protected KeyDeserializer m63809f(DeserializationContext deserializationContext, JavaType javaType) {
        return (KeyDeserializer) deserializationContext.mo62987r(javaType, "Cannot find a (Map) Key deserializer for type " + javaType);
    }

    /* JADX INFO: renamed from: g */
    protected JsonDeserializer m63810g(DeserializationContext deserializationContext, JavaType javaType) {
        if (ClassUtil.m65492K(javaType.m63133s())) {
            return (JsonDeserializer) deserializationContext.mo62987r(javaType, "Cannot find a Value deserializer for type " + javaType);
        }
        return (JsonDeserializer) deserializationContext.mo62987r(javaType, "Cannot find a Value deserializer for abstract type " + javaType);
    }

    /* JADX INFO: renamed from: k */
    protected Converter m63811k(DeserializationContext deserializationContext, Annotated annotated) {
        Object objMo62908n = deserializationContext.m63043Q().mo62908n(annotated);
        if (objMo62908n == null) {
            return null;
        }
        return deserializationContext.m62981k(annotated, objMo62908n);
    }

    /* JADX INFO: renamed from: m */
    protected JsonDeserializer m63812m(DeserializationContext deserializationContext, Annotated annotated, JsonDeserializer jsonDeserializer) {
        Converter converterM63811k = m63811k(deserializationContext, annotated);
        return converterM63811k == null ? jsonDeserializer : new StdDelegatingDeserializer(converterM63811k, converterM63811k.mo63984a(deserializationContext.mo62983n()), jsonDeserializer);
    }

    /* JADX INFO: renamed from: n */
    protected JsonDeserializer m63813n(DeserializationContext deserializationContext, Annotated annotated) {
        Object objMo62910o = deserializationContext.m63043Q().mo62910o(annotated);
        if (objMo62910o == null) {
            return null;
        }
        return m63812m(deserializationContext, annotated, deserializationContext.mo63019E(annotated, objMo62910o));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public KeyDeserializer m63814o(DeserializationContext deserializationContext, DeserializerFactory deserializerFactory, JavaType javaType) {
        KeyDeserializer keyDeserializerMo63593g = deserializerFactory.mo63593g(deserializationContext, javaType);
        if (keyDeserializerMo63593g == 0) {
            return m63809f(deserializationContext, javaType);
        }
        if (keyDeserializerMo63593g instanceof ResolvableDeserializer) {
            ((ResolvableDeserializer) keyDeserializerMo63593g).mo63682b(deserializationContext);
        }
        return keyDeserializerMo63593g;
    }

    /* JADX INFO: renamed from: p */
    public JsonDeserializer m63815p(DeserializationContext deserializationContext, DeserializerFactory deserializerFactory, JavaType javaType) {
        JsonDeserializer jsonDeserializerM63808e = m63808e(javaType);
        if (jsonDeserializerM63808e != null) {
            return jsonDeserializerM63808e;
        }
        JsonDeserializer jsonDeserializerM63805b = m63805b(deserializationContext, deserializerFactory, javaType);
        return jsonDeserializerM63805b == null ? m63810g(deserializationContext, javaType) : jsonDeserializerM63805b;
    }
}
