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
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
@JacksonStdImpl
public final class StringCollectionDeserializer extends ContainerDeserializerBase<Collection<String>> implements ContextualDeserializer {

    /* JADX INFO: renamed from: k */
    protected final JsonDeserializer f70757k;

    /* JADX INFO: renamed from: l */
    protected final ValueInstantiator f70758l;

    /* JADX INFO: renamed from: m */
    protected final JsonDeserializer f70759m;

    public StringCollectionDeserializer(JavaType javaType, JsonDeserializer jsonDeserializer, ValueInstantiator valueInstantiator) {
        this(javaType, valueInstantiator, null, jsonDeserializer, jsonDeserializer, null);
    }

    protected StringCollectionDeserializer(JavaType javaType, ValueInstantiator valueInstantiator, JsonDeserializer jsonDeserializer, JsonDeserializer jsonDeserializer2, NullValueProvider nullValueProvider, Boolean bool) {
        super(javaType, nullValueProvider, bool);
        this.f70757k = jsonDeserializer2;
        this.f70758l = valueInstantiator;
        this.f70759m = jsonDeserializer;
    }

    /* JADX INFO: renamed from: C0 */
    private Collection m64325C0(JsonParser jsonParser, DeserializationContext deserializationContext, Collection collection, JsonDeserializer jsonDeserializer) throws JsonMappingException {
        String str;
        while (true) {
            try {
                if (jsonParser.mo62016i1() == null) {
                    JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
                    if (jsonTokenMo62014i == JsonToken.END_ARRAY) {
                        return collection;
                    }
                    if (jsonTokenMo62014i != JsonToken.VALUE_NULL) {
                        str = (String) jsonDeserializer.deserialize(jsonParser, deserializationContext);
                    } else if (!this.f70611i) {
                        str = (String) this.f70610h.getNullValue(deserializationContext);
                    }
                } else {
                    str = (String) jsonDeserializer.deserialize(jsonParser, deserializationContext);
                }
                collection.add(str);
            } catch (Exception e3) {
                throw JsonMappingException.m63148t(e3, collection, collection.size());
            }
        }
    }

    /* JADX INFO: renamed from: D0 */
    private final Collection m64326D0(JsonParser jsonParser, DeserializationContext deserializationContext, Collection collection) throws JsonMappingException {
        String strM64252c0;
        Boolean bool = this.f70612j;
        if (bool != Boolean.TRUE && (bool != null || !deserializationContext.m63081u0(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return jsonParser.mo61993L0(JsonToken.VALUE_STRING) ? (Collection) m64276r(jsonParser, deserializationContext) : (Collection) deserializationContext.m63067g0(this.f70609g, jsonParser);
        }
        JsonDeserializer jsonDeserializer = this.f70757k;
        if (jsonParser.mo62014i() != JsonToken.VALUE_NULL) {
            try {
                strM64252c0 = jsonDeserializer == null ? m64252c0(jsonParser, deserializationContext) : (String) jsonDeserializer.deserialize(jsonParser, deserializationContext);
            } catch (Exception e3) {
                throw JsonMappingException.m63148t(e3, collection, collection.size());
            }
        } else {
            if (this.f70611i) {
                return collection;
            }
            strM64252c0 = (String) this.f70610h.getNullValue(deserializationContext);
        }
        collection.add(strM64252c0);
        return collection;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public Collection deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonDeserializer jsonDeserializer = this.f70759m;
        return jsonDeserializer != null ? (Collection) this.f70758l.mo63863A(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext)) : deserialize(jsonParser, deserializationContext, (Collection) this.f70758l.mo63894z(deserializationContext));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public Collection deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Collection collection) throws JsonMappingException {
        String strM64252c0;
        if (!jsonParser.mo61999W0()) {
            return m64326D0(jsonParser, deserializationContext, collection);
        }
        JsonDeserializer jsonDeserializer = this.f70757k;
        if (jsonDeserializer != null) {
            return m64325C0(jsonParser, deserializationContext, collection, jsonDeserializer);
        }
        while (true) {
            try {
                String strMo62016i1 = jsonParser.mo62016i1();
                if (strMo62016i1 != null) {
                    collection.add(strMo62016i1);
                } else {
                    JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
                    if (jsonTokenMo62014i == JsonToken.END_ARRAY) {
                        return collection;
                    }
                    if (jsonTokenMo62014i != JsonToken.VALUE_NULL) {
                        strM64252c0 = m64252c0(jsonParser, deserializationContext);
                    } else if (!this.f70611i) {
                        strM64252c0 = (String) this.f70610h.getNullValue(deserializationContext);
                    }
                    collection.add(strM64252c0);
                }
            } catch (Exception e3) {
                throw JsonMappingException.m63148t(e3, collection, collection.size());
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    protected StringCollectionDeserializer m64329E0(JsonDeserializer jsonDeserializer, JsonDeserializer jsonDeserializer2, NullValueProvider nullValueProvider, Boolean bool) {
        return (Objects.equals(this.f70612j, bool) && this.f70610h == nullValueProvider && this.f70757k == jsonDeserializer2 && this.f70759m == jsonDeserializer) ? this : new StringCollectionDeserializer(this.f70609g, this.f70758l, jsonDeserializer, jsonDeserializer2, nullValueProvider, bool);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        JsonDeserializer jsonDeserializerM64269m0;
        JsonDeserializer jsonDeserializerM63066f0;
        ValueInstantiator valueInstantiator = this.f70758l;
        if (valueInstantiator == null) {
            jsonDeserializerM64269m0 = null;
        } else if (valueInstantiator.mo63864B() != null) {
            jsonDeserializerM64269m0 = m64269m0(deserializationContext, this.f70758l.mo63865C(deserializationContext.mo62982m()), beanProperty);
        } else if (this.f70758l.mo63867E() != null) {
            jsonDeserializerM64269m0 = m64269m0(deserializationContext, this.f70758l.mo63868F(deserializationContext.mo62982m()), beanProperty);
        } else {
            jsonDeserializerM64269m0 = null;
        }
        JsonDeserializer jsonDeserializer = this.f70757k;
        JavaType javaTypeMo63127m = this.f70609g.mo63127m();
        if (jsonDeserializer == null) {
            jsonDeserializerM63066f0 = m64267l0(deserializationContext, beanProperty, jsonDeserializer);
            if (jsonDeserializerM63066f0 == null) {
                jsonDeserializerM63066f0 = deserializationContext.m63029J(javaTypeMo63127m, beanProperty);
            }
        } else {
            jsonDeserializerM63066f0 = deserializationContext.m63066f0(jsonDeserializer, beanProperty, javaTypeMo63127m);
        }
        return m64329E0(jsonDeserializerM64269m0, m64285w0(jsonDeserializerM63066f0) ? null : jsonDeserializerM63066f0, m64264j0(deserializationContext, beanProperty, jsonDeserializerM63066f0), m64271n0(deserializationContext, beanProperty, Collection.class, JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY));
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.mo64783d(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return this.f70757k == null && this.f70759m == null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Collection;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: q0 */
    public ValueInstantiator mo63687q0() {
        return this.f70758l;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    /* JADX INFO: renamed from: y0 */
    public JsonDeserializer mo64072y0() {
        return this.f70757k;
    }
}
