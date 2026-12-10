package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.AccessPattern;
import java.util.EnumSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class EnumSetDeserializer extends StdDeserializer<EnumSet<?>> implements ContextualDeserializer {

    /* JADX INFO: renamed from: g */
    protected final JavaType f70634g;

    /* JADX INFO: renamed from: h */
    protected JsonDeserializer f70635h;

    /* JADX INFO: renamed from: i */
    protected final NullValueProvider f70636i;

    /* JADX INFO: renamed from: j */
    protected final boolean f70637j;

    /* JADX INFO: renamed from: k */
    protected final Boolean f70638k;

    public EnumSetDeserializer(JavaType javaType, JsonDeserializer jsonDeserializer) {
        super(EnumSet.class);
        this.f70634g = javaType;
        if (javaType.m63103H()) {
            this.f70635h = jsonDeserializer;
            this.f70638k = null;
            this.f70636i = null;
            this.f70637j = false;
            return;
        }
        throw new IllegalArgumentException("Type " + javaType + " not Java Enum type");
    }

    protected EnumSetDeserializer(EnumSetDeserializer enumSetDeserializer, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider, Boolean bool) {
        super(enumSetDeserializer);
        this.f70634g = enumSetDeserializer.f70634g;
        this.f70635h = jsonDeserializer;
        this.f70636i = nullValueProvider;
        this.f70637j = NullsConstantProvider.m63988b(nullValueProvider);
        this.f70638k = bool;
    }

    /* JADX INFO: renamed from: z0 */
    private EnumSet m64103z0() {
        return EnumSet.noneOf(this.f70634g.m63133s());
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public EnumSet deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        EnumSet enumSetM64103z0 = m64103z0();
        return !jsonParser.mo61999W0() ? m64106C0(jsonParser, deserializationContext, enumSetM64103z0) : m64108y0(jsonParser, deserializationContext, enumSetM64103z0);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public EnumSet deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, EnumSet enumSet) {
        return !jsonParser.mo61999W0() ? m64106C0(jsonParser, deserializationContext, enumSet) : m64108y0(jsonParser, deserializationContext, enumSet);
    }

    /* JADX INFO: renamed from: C0 */
    protected EnumSet m64106C0(JsonParser jsonParser, DeserializationContext deserializationContext, EnumSet enumSet) throws JsonMappingException {
        Boolean bool = this.f70638k;
        if (bool != Boolean.TRUE && (bool != null || !deserializationContext.m63081u0(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return (EnumSet) deserializationContext.m63069j0(EnumSet.class, jsonParser);
        }
        if (jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
            return (EnumSet) deserializationContext.m63067g0(this.f70634g, jsonParser);
        }
        try {
            Enum r3 = (Enum) this.f70635h.deserialize(jsonParser, deserializationContext);
            if (r3 != null) {
                enumSet.add(r3);
            }
            return enumSet;
        } catch (Exception e3) {
            throw JsonMappingException.m63148t(e3, enumSet, enumSet.size());
        }
    }

    /* JADX INFO: renamed from: D0 */
    public EnumSetDeserializer m64107D0(JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider, Boolean bool) {
        return (Objects.equals(this.f70638k, bool) && this.f70635h == jsonDeserializer && this.f70636i == jsonDeserializer) ? this : new EnumSetDeserializer(this, jsonDeserializer, nullValueProvider, bool);
    }

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        Boolean boolM64271n0 = m64271n0(deserializationContext, beanProperty, EnumSet.class, JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        JsonDeserializer jsonDeserializer = this.f70635h;
        JsonDeserializer jsonDeserializerM63029J = jsonDeserializer == null ? deserializationContext.m63029J(this.f70634g, beanProperty) : deserializationContext.m63066f0(jsonDeserializer, beanProperty, this.f70634g);
        return m64107D0(jsonDeserializerM63029J, m64264j0(deserializationContext, beanProperty, jsonDeserializerM63029J), boolM64271n0);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.mo64783d(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.DYNAMIC;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return m64103z0();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return this.f70634g.m63137w() == null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Collection;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: y0 */
    protected final EnumSet m64108y0(JsonParser jsonParser, DeserializationContext deserializationContext, EnumSet enumSet) throws JsonMappingException {
        Enum r2;
        while (true) {
            try {
                JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                    return enumSet;
                }
                if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                    r2 = (Enum) this.f70635h.deserialize(jsonParser, deserializationContext);
                } else if (!this.f70637j) {
                    r2 = (Enum) this.f70636i.getNullValue(deserializationContext);
                }
                if (r2 != null) {
                    enumSet.add(r2);
                }
            } catch (Exception e3) {
                throw JsonMappingException.m63148t(e3, enumSet, enumSet.size());
            }
        }
    }
}
