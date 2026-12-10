package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.JsonParserSequence;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class AsArrayTypeDeserializer extends TypeDeserializerBase implements Serializable {
    public AsArrayTypeDeserializer(JavaType javaType, TypeIdResolver typeIdResolver, String str, boolean z2, JavaType javaType2) {
        super(javaType, typeIdResolver, str, z2, javaType2);
    }

    public AsArrayTypeDeserializer(AsArrayTypeDeserializer asArrayTypeDeserializer, BeanProperty beanProperty) {
        super(asArrayTypeDeserializer, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: c */
    public Object mo64782c(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return m64812v(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: d */
    public Object mo64783d(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return m64812v(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: e */
    public Object mo64784e(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return m64812v(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: f */
    public Object mo64785f(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return m64812v(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: g */
    public TypeDeserializer mo64786g(BeanProperty beanProperty) {
        return beanProperty == this.f71077d ? this : new AsArrayTypeDeserializer(this, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: m */
    public JsonTypeInfo.EnumC9477As mo64790m() {
        return JsonTypeInfo.EnumC9477As.WRAPPER_ARRAY;
    }

    /* JADX INFO: renamed from: v */
    protected Object m64812v(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonGenerationException, JsonMappingException {
        Object objMo62041w0;
        if (jsonParser.mo62009e() && (objMo62041w0 = jsonParser.mo62041w0()) != null) {
            return m64845o(jsonParser, deserializationContext, objMo62041w0);
        }
        boolean zMo61999W0 = jsonParser.mo61999W0();
        String strM64813w = m64813w(jsonParser, deserializationContext);
        JsonDeserializer jsonDeserializerM64847q = m64847q(deserializationContext, strM64813w);
        if (this.f71080h && !mo64814x() && jsonParser.mo61993L0(JsonToken.START_OBJECT)) {
            TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
            tokenBufferM63090z.mo61902A1();
            tokenBufferM63090z.mo61903B0(this.f71079g);
            tokenBufferM63090z.mo61914K1(strM64813w);
            jsonParser.mo62010g();
            jsonParser = JsonParserSequence.m62809H1(false, tokenBufferM63090z.m65666q2(jsonParser), jsonParser);
            jsonParser.mo62019j1();
        }
        if (zMo61999W0 && jsonParser.mo62014i() == JsonToken.END_ARRAY) {
            return jsonDeserializerM64847q.getNullValue(deserializationContext);
        }
        Object objDeserialize = jsonDeserializerM64847q.deserialize(jsonParser, deserializationContext);
        if (zMo61999W0) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonToken jsonToken = JsonToken.END_ARRAY;
            if (jsonTokenMo62019j1 != jsonToken) {
                deserializationContext.m63040O0(m64850t(), jsonToken, "expected closing END_ARRAY after type information and deserialized value", new Object[0]);
            }
        }
        return objDeserialize;
    }

    /* JADX INFO: renamed from: w */
    protected String m64813w(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        if (jsonParser.mo61999W0()) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            if (jsonTokenMo62019j1 != jsonToken) {
                deserializationContext.m63040O0(m64850t(), jsonToken, "need JSON String that contains type id (for subtype of %s)", m64851u());
                return null;
            }
            String strMo62018j0 = jsonParser.mo62018j0();
            jsonParser.mo62019j1();
            return strMo62018j0;
        }
        if (this.f71078f != null) {
            return this.f71075b.mo64797f();
        }
        deserializationContext.m63040O0(m64850t(), JsonToken.START_ARRAY, "need JSON Array to contain As.WRAPPER_ARRAY type information for class " + m64851u(), new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: x */
    protected boolean mo64814x() {
        return false;
    }
}
