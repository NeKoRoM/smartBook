package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@JacksonStdImpl
public class CollectionDeserializer extends ContainerDeserializerBase<Collection<Object>> implements ContextualDeserializer {

    /* JADX INFO: renamed from: k */
    protected final JsonDeserializer f70600k;

    /* JADX INFO: renamed from: l */
    protected final TypeDeserializer f70601l;

    /* JADX INFO: renamed from: m */
    protected final ValueInstantiator f70602m;

    /* JADX INFO: renamed from: n */
    protected final JsonDeserializer f70603n;

    /* JADX INFO: loaded from: classes.dex */
    private static final class CollectionReferring extends ReadableObjectId.Referring {

        /* JADX INFO: renamed from: c */
        private final CollectionReferringAccumulator f70604c;

        /* JADX INFO: renamed from: d */
        public final List f70605d;

        CollectionReferring(CollectionReferringAccumulator collectionReferringAccumulator, UnresolvedForwardReference unresolvedForwardReference, Class cls) {
            super(unresolvedForwardReference, cls);
            this.f70605d = new ArrayList();
            this.f70604c = collectionReferringAccumulator;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.ReadableObjectId.Referring
        /* JADX INFO: renamed from: c */
        public void mo63655c(Object obj, Object obj2) {
            this.f70604c.m64075c(obj, obj2);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class CollectionReferringAccumulator {

        /* JADX INFO: renamed from: a */
        private final Class f70606a;

        /* JADX INFO: renamed from: b */
        private final Collection f70607b;

        /* JADX INFO: renamed from: c */
        private List f70608c = new ArrayList();

        public CollectionReferringAccumulator(Class cls, Collection collection) {
            this.f70606a = cls;
            this.f70607b = collection;
        }

        /* JADX INFO: renamed from: a */
        public void m64073a(Object obj) {
            if (this.f70608c.isEmpty()) {
                this.f70607b.add(obj);
            } else {
                List list = this.f70608c;
                ((CollectionReferring) list.get(list.size() - 1)).f70605d.add(obj);
            }
        }

        /* JADX INFO: renamed from: b */
        public ReadableObjectId.Referring m64074b(UnresolvedForwardReference unresolvedForwardReference) {
            CollectionReferring collectionReferring = new CollectionReferring(this, unresolvedForwardReference, this.f70606a);
            this.f70608c.add(collectionReferring);
            return collectionReferring;
        }

        /* JADX INFO: renamed from: c */
        public void m64075c(Object obj, Object obj2) {
            Iterator it = this.f70608c.iterator();
            Collection collection = this.f70607b;
            while (it.hasNext()) {
                CollectionReferring collectionReferring = (CollectionReferring) it.next();
                if (collectionReferring.m64030d(obj)) {
                    it.remove();
                    collection.add(obj2);
                    collection.addAll(collectionReferring.f70605d);
                    return;
                }
                collection = collectionReferring.f70605d;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public CollectionDeserializer(JavaType javaType, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer, ValueInstantiator valueInstantiator) {
        this(javaType, jsonDeserializer, typeDeserializer, valueInstantiator, null, null, null);
    }

    protected CollectionDeserializer(JavaType javaType, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer, ValueInstantiator valueInstantiator, JsonDeserializer jsonDeserializer2, NullValueProvider nullValueProvider, Boolean bool) {
        super(javaType, nullValueProvider, bool);
        this.f70600k = jsonDeserializer;
        this.f70601l = typeDeserializer;
        this.f70602m = valueInstantiator;
        this.f70603n = jsonDeserializer2;
    }

    /* JADX INFO: renamed from: A0 */
    protected Collection mo64036A0(JsonParser jsonParser, DeserializationContext deserializationContext, Collection collection) throws JsonMappingException {
        Object objDeserialize;
        jsonParser.mo62044x1(collection);
        JsonDeserializer jsonDeserializer = this.f70600k;
        if (jsonDeserializer.getObjectIdReader() != null) {
            return m64067C0(jsonParser, deserializationContext, collection);
        }
        TypeDeserializer typeDeserializer = this.f70601l;
        while (true) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                return collection;
            }
            try {
                if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                    objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                } else if (!this.f70611i) {
                    objDeserialize = this.f70610h.getNullValue(deserializationContext);
                }
                collection.add(objDeserialize);
            } catch (Exception e3) {
                if (deserializationContext != null && !deserializationContext.m63081u0(DeserializationFeature.WRAP_EXCEPTIONS)) {
                    ClassUtil.m65527j0(e3);
                }
                throw JsonMappingException.m63148t(e3, collection, collection.size());
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    protected Collection m64066B0(JsonParser jsonParser, DeserializationContext deserializationContext, String str) throws InvalidFormatException {
        Class clsHandledType = handledType();
        if (str.isEmpty()) {
            CoercionAction coercionActionM64253d = m64253d(deserializationContext, deserializationContext.m63025H(logicalType(), clsHandledType, CoercionInputShape.EmptyString), clsHandledType, str, "empty String (\"\")");
            if (coercionActionM64253d != null) {
                return (Collection) m64275q(jsonParser, deserializationContext, coercionActionM64253d, clsHandledType, "empty String (\"\")");
            }
        } else if (StdDeserializer.m64225z(str)) {
            return (Collection) m64275q(jsonParser, deserializationContext, deserializationContext.m63027I(logicalType(), clsHandledType, CoercionAction.Fail), clsHandledType, "blank String (all whitespace)");
        }
        return m64071H0(jsonParser, deserializationContext, mo64037E0(deserializationContext));
    }

    /* JADX INFO: renamed from: C0 */
    protected Collection m64067C0(JsonParser jsonParser, DeserializationContext deserializationContext, Collection collection) throws JsonMappingException {
        Object objDeserialize;
        if (!jsonParser.mo61999W0()) {
            return m64071H0(jsonParser, deserializationContext, collection);
        }
        jsonParser.mo62044x1(collection);
        JsonDeserializer jsonDeserializer = this.f70600k;
        TypeDeserializer typeDeserializer = this.f70601l;
        CollectionReferringAccumulator collectionReferringAccumulator = new CollectionReferringAccumulator(this.f70609g.mo63127m().m63133s(), collection);
        while (true) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                return collection;
            }
            try {
                if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                    objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                } else if (!this.f70611i) {
                    objDeserialize = this.f70610h.getNullValue(deserializationContext);
                }
                collectionReferringAccumulator.m64073a(objDeserialize);
            } catch (UnresolvedForwardReference e3) {
                e3.m63860x().m64020a(collectionReferringAccumulator.m64074b(e3));
            } catch (Exception e4) {
                if (deserializationContext != null && !deserializationContext.m63081u0(DeserializationFeature.WRAP_EXCEPTIONS)) {
                    ClassUtil.m65527j0(e4);
                }
                throw JsonMappingException.m63148t(e4, collection, collection.size());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public CollectionDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) throws InvalidDefinitionException {
        JsonDeserializer jsonDeserializerM64269m0;
        ValueInstantiator valueInstantiator = this.f70602m;
        if (valueInstantiator == null) {
            jsonDeserializerM64269m0 = null;
        } else if (valueInstantiator.mo63881m()) {
            JavaType javaTypeMo63868F = this.f70602m.mo63868F(deserializationContext.mo62982m());
            if (javaTypeMo63868F == null) {
                JavaType javaType = this.f70609g;
                deserializationContext.mo62987r(javaType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", javaType, this.f70602m.getClass().getName()));
            }
            jsonDeserializerM64269m0 = m64269m0(deserializationContext, javaTypeMo63868F, beanProperty);
        } else if (this.f70602m.mo63879j()) {
            JavaType javaTypeMo63865C = this.f70602m.mo63865C(deserializationContext.mo62982m());
            if (javaTypeMo63865C == null) {
                JavaType javaType2 = this.f70609g;
                deserializationContext.mo62987r(javaType2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", javaType2, this.f70602m.getClass().getName()));
            }
            jsonDeserializerM64269m0 = m64269m0(deserializationContext, javaTypeMo63865C, beanProperty);
        } else {
            jsonDeserializerM64269m0 = null;
        }
        JsonDeserializer jsonDeserializer = jsonDeserializerM64269m0;
        Boolean boolM64271n0 = m64271n0(deserializationContext, beanProperty, Collection.class, JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        JsonDeserializer jsonDeserializerM64267l0 = m64267l0(deserializationContext, beanProperty, this.f70600k);
        JavaType javaTypeMo63127m = this.f70609g.mo63127m();
        JsonDeserializer jsonDeserializerM63029J = jsonDeserializerM64267l0 == null ? deserializationContext.m63029J(javaTypeMo63127m, beanProperty) : deserializationContext.m63066f0(jsonDeserializerM64267l0, beanProperty, javaTypeMo63127m);
        TypeDeserializer typeDeserializerMo64786g = this.f70601l;
        if (typeDeserializerMo64786g != null) {
            typeDeserializerMo64786g = typeDeserializerMo64786g.mo64786g(beanProperty);
        }
        TypeDeserializer typeDeserializer = typeDeserializerMo64786g;
        NullValueProvider nullValueProviderM64264j0 = m64264j0(deserializationContext, beanProperty, jsonDeserializerM63029J);
        return (Objects.equals(boolM64271n0, this.f70612j) && nullValueProviderM64264j0 == this.f70610h && jsonDeserializer == this.f70603n && jsonDeserializerM63029J == this.f70600k && typeDeserializer == this.f70601l) ? this : mo64038I0(jsonDeserializer, jsonDeserializerM63029J, typeDeserializer, nullValueProviderM64264j0, boolM64271n0);
    }

    /* JADX INFO: renamed from: E0 */
    protected Collection mo64037E0(DeserializationContext deserializationContext) {
        return (Collection) this.f70602m.mo63894z(deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public Collection deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonDeserializer jsonDeserializer = this.f70603n;
        if (jsonDeserializer != null) {
            return (Collection) this.f70602m.mo63863A(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext));
        }
        if (jsonParser.mo61999W0()) {
            return mo64036A0(jsonParser, deserializationContext, mo64037E0(deserializationContext));
        }
        return jsonParser.mo61993L0(JsonToken.VALUE_STRING) ? m64066B0(jsonParser, deserializationContext, jsonParser.mo62018j0()) : m64071H0(jsonParser, deserializationContext, mo64037E0(deserializationContext));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public Collection deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Collection collection) {
        return jsonParser.mo61999W0() ? mo64036A0(jsonParser, deserializationContext, collection) : m64071H0(jsonParser, deserializationContext, collection);
    }

    /* JADX INFO: renamed from: H0 */
    protected final Collection m64071H0(JsonParser jsonParser, DeserializationContext deserializationContext, Collection collection) throws JsonMappingException {
        Object objDeserialize;
        Boolean bool = this.f70612j;
        if (bool != Boolean.TRUE && (bool != null || !deserializationContext.m63081u0(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return (Collection) deserializationContext.m63067g0(this.f70609g, jsonParser);
        }
        JsonDeserializer jsonDeserializer = this.f70600k;
        TypeDeserializer typeDeserializer = this.f70601l;
        try {
            if (!jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
                objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
            } else {
                if (this.f70611i) {
                    return collection;
                }
                objDeserialize = this.f70610h.getNullValue(deserializationContext);
            }
            collection.add(objDeserialize);
            return collection;
        } catch (Exception e3) {
            if (!deserializationContext.m63081u0(DeserializationFeature.WRAP_EXCEPTIONS)) {
                ClassUtil.m65527j0(e3);
            }
            throw JsonMappingException.m63148t(e3, Object.class, collection.size());
        }
    }

    /* JADX INFO: renamed from: I0 */
    protected CollectionDeserializer mo64038I0(JsonDeserializer jsonDeserializer, JsonDeserializer jsonDeserializer2, TypeDeserializer typeDeserializer, NullValueProvider nullValueProvider, Boolean bool) {
        return new CollectionDeserializer(this.f70609g, jsonDeserializer2, typeDeserializer, this.f70602m, jsonDeserializer, nullValueProvider, bool);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.mo64783d(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return this.f70600k == null && this.f70601l == null && this.f70603n == null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Collection;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: q0 */
    public ValueInstantiator mo63687q0() {
        return this.f70602m;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    /* JADX INFO: renamed from: y0 */
    public JsonDeserializer mo64072y0() {
        return this.f70600k;
    }
}
