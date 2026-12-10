package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.annotation.ObjectIdResolver;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AbstractDeserializer extends JsonDeserializer<Object> implements ContextualDeserializer, Serializable {

    /* JADX INFO: renamed from: b */
    protected final JavaType f70361b;

    /* JADX INFO: renamed from: c */
    protected final ObjectIdReader f70362c;

    /* JADX INFO: renamed from: d */
    protected final Map f70363d;

    /* JADX INFO: renamed from: f */
    protected transient Map f70364f;

    /* JADX INFO: renamed from: g */
    protected final boolean f70365g;

    /* JADX INFO: renamed from: h */
    protected final boolean f70366h;

    /* JADX INFO: renamed from: i */
    protected final boolean f70367i;

    /* JADX INFO: renamed from: j */
    protected final boolean f70368j;

    protected AbstractDeserializer(BeanDescription beanDescription) {
        JavaType javaTypeM62966z = beanDescription.m62966z();
        this.f70361b = javaTypeM62966z;
        this.f70362c = null;
        this.f70363d = null;
        Class clsM63133s = javaTypeM62966z.m63133s();
        this.f70365g = clsM63133s.isAssignableFrom(String.class);
        boolean z2 = true;
        this.f70366h = clsM63133s == Boolean.TYPE || clsM63133s.isAssignableFrom(Boolean.class);
        this.f70367i = clsM63133s == Integer.TYPE || clsM63133s.isAssignableFrom(Integer.class);
        if (clsM63133s != Double.TYPE && !clsM63133s.isAssignableFrom(Double.class)) {
            z2 = false;
        }
        this.f70368j = z2;
    }

    protected AbstractDeserializer(AbstractDeserializer abstractDeserializer, ObjectIdReader objectIdReader, Map map) {
        this.f70361b = abstractDeserializer.f70361b;
        this.f70363d = abstractDeserializer.f70363d;
        this.f70365g = abstractDeserializer.f70365g;
        this.f70366h = abstractDeserializer.f70366h;
        this.f70367i = abstractDeserializer.f70367i;
        this.f70368j = abstractDeserializer.f70368j;
        this.f70362c = objectIdReader;
        this.f70364f = map;
    }

    public AbstractDeserializer(BeanDeserializerBuilder beanDeserializerBuilder, BeanDescription beanDescription, Map map, Map map2) {
        JavaType javaTypeM62966z = beanDescription.m62966z();
        this.f70361b = javaTypeM62966z;
        this.f70362c = beanDeserializerBuilder.m63713t();
        this.f70363d = map;
        this.f70364f = map2;
        Class clsM63133s = javaTypeM62966z.m63133s();
        this.f70365g = clsM63133s.isAssignableFrom(String.class);
        boolean z2 = true;
        this.f70366h = clsM63133s == Boolean.TYPE || clsM63133s.isAssignableFrom(Boolean.class);
        this.f70367i = clsM63133s == Integer.TYPE || clsM63133s.isAssignableFrom(Integer.class);
        if (clsM63133s != Double.TYPE && !clsM63133s.isAssignableFrom(Double.class)) {
            z2 = false;
        }
        this.f70368j = z2;
    }

    /* JADX INFO: renamed from: e */
    public static AbstractDeserializer m63553e(BeanDescription beanDescription) {
        return new AbstractDeserializer(beanDescription);
    }

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) throws InvalidDefinitionException {
        AnnotatedMember annotatedMemberMo62967a;
        ObjectIdInfo objectIdInfoMo62862D;
        ObjectIdGenerator objectIdGeneratorM62985p;
        JavaType type;
        SettableBeanProperty settableBeanProperty;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        if (beanProperty == null || annotationIntrospectorM63043Q == null || (annotatedMemberMo62967a = beanProperty.mo62967a()) == null || (objectIdInfoMo62862D = annotationIntrospectorM63043Q.mo62862D(annotatedMemberMo62967a)) == null) {
            return this.f70364f == null ? this : new AbstractDeserializer(this, this.f70362c, null);
        }
        ObjectIdResolver objectIdResolverM62986q = deserializationContext.m62986q(annotatedMemberMo62967a, objectIdInfoMo62862D);
        ObjectIdInfo objectIdInfoMo62863E = annotationIntrospectorM63043Q.mo62863E(annotatedMemberMo62967a, objectIdInfoMo62862D);
        Class clsM64618c = objectIdInfoMo62863E.m64618c();
        if (clsM64618c == ObjectIdGenerators.PropertyGenerator.class) {
            PropertyName propertyNameM64619d = objectIdInfoMo62863E.m64619d();
            Map map = this.f70364f;
            SettableBeanProperty settableBeanProperty2 = map == null ? null : (SettableBeanProperty) map.get(propertyNameM64619d.m63331c());
            if (settableBeanProperty2 == null) {
                deserializationContext.mo62987r(this.f70361b, String.format("Invalid Object Id definition for %s: cannot find property with name %s", ClassUtil.m65505X(handledType()), ClassUtil.m65502U(propertyNameM64619d)));
            }
            type = settableBeanProperty2.getType();
            objectIdGeneratorM62985p = new PropertyBasedObjectIdGenerator(objectIdInfoMo62863E.m64621f());
            settableBeanProperty = settableBeanProperty2;
        } else {
            objectIdResolverM62986q = deserializationContext.m62986q(annotatedMemberMo62967a, objectIdInfoMo62863E);
            JavaType javaType = deserializationContext.mo62983n().m65429N(deserializationContext.m63017D(clsM64618c), ObjectIdGenerator.class)[0];
            objectIdGeneratorM62985p = deserializationContext.m62985p(annotatedMemberMo62967a, objectIdInfoMo62863E);
            type = javaType;
            settableBeanProperty = null;
        }
        return new AbstractDeserializer(this, ObjectIdReader.m63994a(type, objectIdInfoMo62863E.m64619d(), objectIdGeneratorM62985p, deserializationContext.m63039O(type), settableBeanProperty, objectIdResolverM62986q), null);
    }

    /* JADX INFO: renamed from: c */
    protected Object m63555c(JsonParser jsonParser, DeserializationContext deserializationContext) throws UnresolvedForwardReference {
        Object objM63999f = this.f70362c.m63999f(jsonParser, deserializationContext);
        ObjectIdReader objectIdReader = this.f70362c;
        ReadableObjectId readableObjectIdMo63037N = deserializationContext.mo63037N(objM63999f, objectIdReader.f70554d, objectIdReader.f70555f);
        Object objM64025f = readableObjectIdMo63037N.m64025f();
        if (objM64025f != null) {
            return objM64025f;
        }
        throw new UnresolvedForwardReference(jsonParser, "Could not resolve Object Id [" + objM63999f + "] -- unresolved forward-reference?", jsonParser.mo62030q(), readableObjectIdMo63037N);
    }

    /* JADX INFO: renamed from: d */
    protected Object m63556d(JsonParser jsonParser, DeserializationContext deserializationContext) {
        switch (jsonParser.mo62017j()) {
            case 6:
                if (this.f70365g) {
                    return jsonParser.mo62018j0();
                }
                return null;
            case 7:
                if (this.f70367i) {
                    return Integer.valueOf(jsonParser.mo61990J());
                }
                return null;
            case 8:
                if (this.f70368j) {
                    return Double.valueOf(jsonParser.mo62039v());
                }
                return null;
            case 9:
                if (this.f70366h) {
                    return Boolean.TRUE;
                }
                return null;
            case 10:
                if (this.f70366h) {
                    return Boolean.FALSE;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return deserializationContext.m63063c0(this.f70361b.m63133s(), new ValueInstantiator.Base(this.f70361b), jsonParser, "abstract types either need to be mapped to concrete types, have custom deserializer, or contain additional type information", new Object[0]);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        JsonToken jsonTokenMo62014i;
        if (this.f70362c != null && (jsonTokenMo62014i = jsonParser.mo62014i()) != null) {
            if (jsonTokenMo62014i.m62070e()) {
                return m63555c(jsonParser, deserializationContext);
            }
            if (jsonTokenMo62014i == JsonToken.START_OBJECT) {
                jsonTokenMo62014i = jsonParser.mo62019j1();
            }
            if (jsonTokenMo62014i == JsonToken.FIELD_NAME && this.f70362c.m63998e() && this.f70362c.m63997d(jsonParser.mo62011h(), jsonParser)) {
                return m63555c(jsonParser, deserializationContext);
            }
        }
        Object objM63556d = m63556d(jsonParser, deserializationContext);
        return objM63556d != null ? objM63556d : typeDeserializer.mo64784e(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public SettableBeanProperty findBackReference(String str) {
        Map map = this.f70363d;
        if (map == null) {
            return null;
        }
        return (SettableBeanProperty) map.get(str);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public ObjectIdReader getObjectIdReader() {
        return this.f70362c;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Class handledType() {
        return this.f70361b.m63133s();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.POJO;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return null;
    }
}
