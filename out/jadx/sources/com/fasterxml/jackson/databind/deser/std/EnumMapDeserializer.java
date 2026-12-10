package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes14.dex */
public class EnumMapDeserializer extends ContainerDeserializerBase<EnumMap<?, ?>> implements ContextualDeserializer, ResolvableDeserializer {

    /* JADX INFO: renamed from: k */
    protected final Class f70627k;

    /* JADX INFO: renamed from: l */
    protected KeyDeserializer f70628l;

    /* JADX INFO: renamed from: m */
    protected JsonDeserializer f70629m;

    /* JADX INFO: renamed from: n */
    protected final TypeDeserializer f70630n;

    /* JADX INFO: renamed from: o */
    protected final ValueInstantiator f70631o;

    /* JADX INFO: renamed from: p */
    protected JsonDeserializer f70632p;

    /* JADX INFO: renamed from: q */
    protected PropertyBasedCreator f70633q;

    public EnumMapDeserializer(JavaType javaType, ValueInstantiator valueInstantiator, KeyDeserializer keyDeserializer, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer, NullValueProvider nullValueProvider) {
        super(javaType, nullValueProvider, (Boolean) null);
        this.f70627k = javaType.mo63132r().m63133s();
        this.f70628l = keyDeserializer;
        this.f70629m = jsonDeserializer;
        this.f70630n = typeDeserializer;
        this.f70631o = valueInstantiator;
    }

    protected EnumMapDeserializer(EnumMapDeserializer enumMapDeserializer, KeyDeserializer keyDeserializer, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer, NullValueProvider nullValueProvider) {
        super(enumMapDeserializer, nullValueProvider, enumMapDeserializer.f70612j);
        this.f70627k = enumMapDeserializer.f70627k;
        this.f70628l = keyDeserializer;
        this.f70629m = jsonDeserializer;
        this.f70630n = typeDeserializer;
        this.f70631o = enumMapDeserializer.f70631o;
        this.f70632p = enumMapDeserializer.f70632p;
        this.f70633q = enumMapDeserializer.f70633q;
    }

    /* JADX INFO: renamed from: A0 */
    public EnumMap m64098A0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String strMo62011h;
        Object objDeserialize;
        PropertyBasedCreator propertyBasedCreator = this.f70633q;
        PropertyValueBuffer propertyValueBufferM64004e = propertyBasedCreator.m64004e(jsonParser, deserializationContext, null);
        if (jsonParser.mo62000X0()) {
            strMo62011h = jsonParser.mo62013h1();
        } else {
            strMo62011h = jsonParser.mo61993L0(JsonToken.FIELD_NAME) ? jsonParser.mo62011h() : null;
        }
        while (strMo62011h != null) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM64003d = propertyBasedCreator.m64003d(strMo62011h);
            if (settableBeanPropertyM64003d == null) {
                Enum r5 = (Enum) this.f70628l.mo63183a(strMo62011h, deserializationContext);
                if (r5 != null) {
                    try {
                        if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                            TypeDeserializer typeDeserializer = this.f70630n;
                            objDeserialize = typeDeserializer == null ? this.f70629m.deserialize(jsonParser, deserializationContext) : this.f70629m.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                        } else if (!this.f70611i) {
                            objDeserialize = this.f70610h.getNullValue(deserializationContext);
                        }
                        propertyValueBufferM64004e.m64012d(r5, objDeserialize);
                    } catch (Exception e3) {
                        m64076z0(deserializationContext, e3, this.f70609g.m63133s(), strMo62011h);
                        return null;
                    }
                } else {
                    if (!deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                        return (EnumMap) deserializationContext.m63076q0(this.f70627k, strMo62011h, "value not one of declared Enum instance names for %s", this.f70609g.mo63132r());
                    }
                    jsonParser.mo62019j1();
                    jsonParser.mo61985B1();
                }
            } else if (propertyValueBufferM64004e.m64010b(settableBeanPropertyM64003d, settableBeanPropertyM64003d.m63847m(jsonParser, deserializationContext))) {
                jsonParser.mo62019j1();
                try {
                    return deserialize(jsonParser, deserializationContext, (EnumMap) propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e));
                } catch (Exception e4) {
                    return (EnumMap) m64076z0(deserializationContext, e4, this.f70609g.m63133s(), strMo62011h);
                }
            }
            strMo62011h = jsonParser.mo62013h1();
        }
        try {
            return (EnumMap) propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
        } catch (Exception e5) {
            m64076z0(deserializationContext, e5, this.f70609g.m63133s(), strMo62011h);
            return null;
        }
    }

    /* JADX INFO: renamed from: B0 */
    protected EnumMap m64099B0(DeserializationContext deserializationContext) {
        ValueInstantiator valueInstantiator = this.f70631o;
        if (valueInstantiator == null) {
            return new EnumMap(this.f70627k);
        }
        try {
            return !valueInstantiator.mo63880k() ? (EnumMap) deserializationContext.m63063c0(handledType(), mo63687q0(), null, "no default constructor found", new Object[0]) : (EnumMap) this.f70631o.mo63894z(deserializationContext);
        } catch (IOException e3) {
            return (EnumMap) ClassUtil.m65521g0(deserializationContext, e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public EnumMap deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (this.f70633q != null) {
            return m64098A0(jsonParser, deserializationContext);
        }
        JsonDeserializer jsonDeserializer = this.f70632p;
        if (jsonDeserializer != null) {
            return (EnumMap) this.f70631o.mo63863A(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext));
        }
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j != 1 && iMo62017j != 2) {
            if (iMo62017j == 3) {
                return (EnumMap) mo63645p(jsonParser, deserializationContext);
            }
            if (iMo62017j != 5) {
                return iMo62017j != 6 ? (EnumMap) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser) : (EnumMap) m64276r(jsonParser, deserializationContext);
            }
        }
        return deserialize(jsonParser, deserializationContext, m64099B0(deserializationContext));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public EnumMap deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, EnumMap enumMap) throws JsonMappingException {
        String strMo62011h;
        Object objDeserialize;
        jsonParser.mo62044x1(enumMap);
        JsonDeserializer jsonDeserializer = this.f70629m;
        TypeDeserializer typeDeserializer = this.f70630n;
        if (jsonParser.mo62000X0()) {
            strMo62011h = jsonParser.mo62013h1();
        } else {
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            JsonToken jsonToken = JsonToken.FIELD_NAME;
            if (jsonTokenMo62014i != jsonToken) {
                if (jsonTokenMo62014i == JsonToken.END_OBJECT) {
                    return enumMap;
                }
                deserializationContext.m63042P0(this, jsonToken, null, new Object[0]);
            }
            strMo62011h = jsonParser.mo62011h();
        }
        while (strMo62011h != null) {
            Enum r4 = (Enum) this.f70628l.mo63183a(strMo62011h, deserializationContext);
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            if (r4 != null) {
                try {
                    if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                        objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                    } else if (!this.f70611i) {
                        objDeserialize = this.f70610h.getNullValue(deserializationContext);
                    }
                    enumMap.put(r4, objDeserialize);
                } catch (Exception e3) {
                    return (EnumMap) m64076z0(deserializationContext, e3, enumMap, strMo62011h);
                }
            } else {
                if (!deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                    return (EnumMap) deserializationContext.m63076q0(this.f70627k, strMo62011h, "value not one of declared Enum instance names for %s", this.f70609g.mo63132r());
                }
                jsonParser.mo61985B1();
            }
            strMo62011h = jsonParser.mo62013h1();
        }
        return enumMap;
    }

    /* JADX INFO: renamed from: E0 */
    public EnumMapDeserializer m64102E0(KeyDeserializer keyDeserializer, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer, NullValueProvider nullValueProvider) {
        return (keyDeserializer == this.f70628l && nullValueProvider == this.f70610h && jsonDeserializer == this.f70629m && typeDeserializer == this.f70630n) ? this : new EnumMapDeserializer(this, keyDeserializer, jsonDeserializer, typeDeserializer, nullValueProvider);
    }

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) throws InvalidDefinitionException {
        KeyDeserializer keyDeserializerM63033L = this.f70628l;
        if (keyDeserializerM63033L == null) {
            keyDeserializerM63033L = deserializationContext.m63033L(this.f70609g.mo63132r(), beanProperty);
        }
        JsonDeserializer jsonDeserializer = this.f70629m;
        JavaType javaTypeMo63127m = this.f70609g.mo63127m();
        JsonDeserializer jsonDeserializerM63029J = jsonDeserializer == null ? deserializationContext.m63029J(javaTypeMo63127m, beanProperty) : deserializationContext.m63066f0(jsonDeserializer, beanProperty, javaTypeMo63127m);
        TypeDeserializer typeDeserializerMo64786g = this.f70630n;
        if (typeDeserializerMo64786g != null) {
            typeDeserializerMo64786g = typeDeserializerMo64786g.mo64786g(beanProperty);
        }
        return m64102E0(keyDeserializerM63033L, jsonDeserializerM63029J, typeDeserializerMo64786g, m64264j0(deserializationContext, beanProperty, jsonDeserializerM63029J));
    }

    @Override // com.fasterxml.jackson.databind.deser.ResolvableDeserializer
    /* JADX INFO: renamed from: b */
    public void mo63682b(DeserializationContext deserializationContext) throws InvalidDefinitionException {
        ValueInstantiator valueInstantiator = this.f70631o;
        if (valueInstantiator != null) {
            if (valueInstantiator.mo63881m()) {
                JavaType javaTypeMo63868F = this.f70631o.mo63868F(deserializationContext.mo62982m());
                if (javaTypeMo63868F == null) {
                    JavaType javaType = this.f70609g;
                    deserializationContext.mo62987r(javaType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", javaType, this.f70631o.getClass().getName()));
                }
                this.f70632p = m64269m0(deserializationContext, javaTypeMo63868F, null);
                return;
            }
            if (!this.f70631o.mo63879j()) {
                if (this.f70631o.mo63877g()) {
                    this.f70633q = PropertyBasedCreator.m64001c(deserializationContext, this.f70631o, this.f70631o.mo63869G(deserializationContext.mo62982m()), deserializationContext.m63083v0(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
                }
            } else {
                JavaType javaTypeMo63865C = this.f70631o.mo63865C(deserializationContext.mo62982m());
                if (javaTypeMo63865C == null) {
                    JavaType javaType2 = this.f70609g;
                    deserializationContext.mo62987r(javaType2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", javaType2, this.f70631o.getClass().getName()));
                }
                this.f70632p = m64269m0(deserializationContext, javaTypeMo63865C, null);
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.mo64784e(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return m64099B0(deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return this.f70629m == null && this.f70628l == null && this.f70630n == null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Map;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: q0 */
    public ValueInstantiator mo63687q0() {
        return this.f70631o;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    /* JADX INFO: renamed from: y0 */
    public JsonDeserializer mo64072y0() {
        return this.f70629m;
    }
}
