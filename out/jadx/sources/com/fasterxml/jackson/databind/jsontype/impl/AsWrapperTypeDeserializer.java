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

/* JADX INFO: loaded from: classes3.dex */
public class AsWrapperTypeDeserializer extends TypeDeserializerBase implements Serializable {
    public AsWrapperTypeDeserializer(JavaType javaType, TypeIdResolver typeIdResolver, String str, boolean z2, JavaType javaType2) {
        super(javaType, typeIdResolver, str, z2, javaType2);
    }

    protected AsWrapperTypeDeserializer(AsWrapperTypeDeserializer asWrapperTypeDeserializer, BeanProperty beanProperty) {
        super(asWrapperTypeDeserializer, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: c */
    public Object mo64782c(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return m64823v(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: d */
    public Object mo64783d(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return m64823v(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: e */
    public Object mo64784e(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return m64823v(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: f */
    public Object mo64785f(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return m64823v(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: g */
    public TypeDeserializer mo64786g(BeanProperty beanProperty) {
        return beanProperty == this.f71077d ? this : new AsWrapperTypeDeserializer(this, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: m */
    public JsonTypeInfo.EnumC9477As mo64790m() {
        return JsonTypeInfo.EnumC9477As.WRAPPER_OBJECT;
    }

    /* JADX INFO: renamed from: v */
    protected Object m64823v(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonGenerationException, JsonMappingException {
        Object objMo62041w0;
        if (jsonParser.mo62009e() && (objMo62041w0 = jsonParser.mo62041w0()) != null) {
            return m64845o(jsonParser, deserializationContext, objMo62041w0);
        }
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        JsonToken jsonToken = JsonToken.START_OBJECT;
        if (jsonTokenMo62014i == jsonToken) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonToken jsonToken2 = JsonToken.FIELD_NAME;
            if (jsonTokenMo62019j1 != jsonToken2) {
                deserializationContext.m63040O0(m64850t(), jsonToken2, "need JSON String that contains type id (for subtype of " + m64851u() + ")", new Object[0]);
            }
        } else if (jsonTokenMo62014i != JsonToken.FIELD_NAME) {
            deserializationContext.m63040O0(m64850t(), jsonToken, "need JSON Object to contain As.WRAPPER_OBJECT type information for class " + m64851u(), new Object[0]);
        }
        String strMo62018j0 = jsonParser.mo62018j0();
        JsonDeserializer jsonDeserializerM64847q = m64847q(deserializationContext, strMo62018j0);
        jsonParser.mo62019j1();
        if (this.f71080h && jsonParser.mo61993L0(jsonToken)) {
            TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
            tokenBufferM63090z.mo61902A1();
            tokenBufferM63090z.mo61903B0(this.f71079g);
            tokenBufferM63090z.mo61914K1(strMo62018j0);
            jsonParser.mo62010g();
            jsonParser = JsonParserSequence.m62809H1(false, tokenBufferM63090z.m65666q2(jsonParser), jsonParser);
            jsonParser.mo62019j1();
        }
        Object objDeserialize = jsonDeserializerM64847q.deserialize(jsonParser, deserializationContext);
        JsonToken jsonTokenMo62019j2 = jsonParser.mo62019j1();
        JsonToken jsonToken3 = JsonToken.END_OBJECT;
        if (jsonTokenMo62019j2 != jsonToken3) {
            deserializationContext.m63040O0(m64850t(), jsonToken3, "expected closing END_OBJECT after type information and deserialized value", new Object[0]);
        }
        return objDeserialize;
    }
}
