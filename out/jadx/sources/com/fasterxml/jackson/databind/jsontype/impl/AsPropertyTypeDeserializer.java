package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.JsonParserSequence;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.util.TokenBuffer;

/* JADX INFO: loaded from: classes14.dex */
public class AsPropertyTypeDeserializer extends AsArrayTypeDeserializer {

    /* JADX INFO: renamed from: k */
    protected final JsonTypeInfo.EnumC9477As f71056k;

    /* JADX INFO: renamed from: l */
    protected final String f71057l;

    public AsPropertyTypeDeserializer(JavaType javaType, TypeIdResolver typeIdResolver, String str, boolean z2, JavaType javaType2, JsonTypeInfo.EnumC9477As enumC9477As) {
        super(javaType, typeIdResolver, str, z2, javaType2);
        BeanProperty beanProperty = this.f71077d;
        this.f71057l = beanProperty == null ? String.format("missing type id property '%s'", this.f71079g) : String.format("missing type id property '%s' (for POJO property '%s')", this.f71079g, beanProperty.getName());
        this.f71056k = enumC9477As;
    }

    public AsPropertyTypeDeserializer(AsPropertyTypeDeserializer asPropertyTypeDeserializer, BeanProperty beanProperty) {
        super(asPropertyTypeDeserializer, beanProperty);
        BeanProperty beanProperty2 = this.f71077d;
        this.f71057l = beanProperty2 == null ? String.format("missing type id property '%s'", this.f71079g) : String.format("missing type id property '%s' (for POJO property '%s')", this.f71079g, beanProperty2.getName());
        this.f71056k = asPropertyTypeDeserializer.f71056k;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer, com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: c */
    public Object mo64782c(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return jsonParser.mo61993L0(JsonToken.START_ARRAY) ? super.mo64783d(jsonParser, deserializationContext) : mo64784e(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer, com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: e */
    public Object mo64784e(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonGenerationException {
        String strMo61987F0;
        Object objMo62041w0;
        if (jsonParser.mo62009e() && (objMo62041w0 = jsonParser.mo62041w0()) != null) {
            return m64845o(jsonParser, deserializationContext, objMo62041w0);
        }
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        TokenBuffer tokenBufferM63090z = null;
        if (jsonTokenMo62014i == JsonToken.START_OBJECT) {
            jsonTokenMo62014i = jsonParser.mo62019j1();
        } else if (jsonTokenMo62014i != JsonToken.FIELD_NAME) {
            return m64822z(jsonParser, deserializationContext, null, this.f71057l);
        }
        boolean zM63083v0 = deserializationContext.m63083v0(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            if ((strMo62011h.equals(this.f71079g) || (zM63083v0 && strMo62011h.equalsIgnoreCase(this.f71079g))) && (strMo61987F0 = jsonParser.mo61987F0()) != null) {
                return m64821y(jsonParser, deserializationContext, tokenBufferM63090z, strMo61987F0);
            }
            if (tokenBufferM63090z == null) {
                tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
            }
            tokenBufferM63090z.mo61903B0(strMo62011h);
            tokenBufferM63090z.m65669t2(jsonParser);
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        return m64822z(jsonParser, deserializationContext, tokenBufferM63090z, this.f71057l);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer, com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: g */
    public TypeDeserializer mo64786g(BeanProperty beanProperty) {
        return beanProperty == this.f71077d ? this : new AsPropertyTypeDeserializer(this, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer, com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: m */
    public JsonTypeInfo.EnumC9477As mo64790m() {
        return this.f71056k;
    }

    /* JADX INFO: renamed from: y */
    protected Object m64821y(JsonParser jsonParser, DeserializationContext deserializationContext, TokenBuffer tokenBuffer, String str) throws JsonGenerationException, JsonMappingException {
        JsonDeserializer jsonDeserializerM64847q = m64847q(deserializationContext, str);
        if (this.f71080h) {
            if (tokenBuffer == null) {
                tokenBuffer = deserializationContext.m63090z(jsonParser);
            }
            tokenBuffer.mo61903B0(jsonParser.mo62011h());
            tokenBuffer.mo61914K1(str);
        }
        if (tokenBuffer != null) {
            jsonParser.mo62010g();
            jsonParser = JsonParserSequence.m62809H1(false, tokenBuffer.m65666q2(jsonParser), jsonParser);
        }
        if (jsonParser.mo62014i() != JsonToken.END_OBJECT) {
            jsonParser.mo62019j1();
        }
        return jsonDeserializerM64847q.deserialize(jsonParser, deserializationContext);
    }

    /* JADX INFO: renamed from: z */
    protected Object m64822z(JsonParser jsonParser, DeserializationContext deserializationContext, TokenBuffer tokenBuffer, String str) {
        if (!mo64791n()) {
            Object objM64780a = TypeDeserializer.m64780a(jsonParser, deserializationContext, this.f71076c);
            if (objM64780a != null) {
                return objM64780a;
            }
            if (jsonParser.mo61999W0()) {
                return super.mo64782c(jsonParser, deserializationContext);
            }
            if (jsonParser.mo61993L0(JsonToken.VALUE_STRING) && deserializationContext.m63081u0(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) && jsonParser.mo62018j0().trim().isEmpty()) {
                return null;
            }
        }
        JsonDeserializer jsonDeserializerM64846p = m64846p(deserializationContext);
        if (jsonDeserializerM64846p == null) {
            JavaType javaTypeM64848r = m64848r(deserializationContext, str);
            if (javaTypeM64848r == null) {
                return null;
            }
            jsonDeserializerM64846p = deserializationContext.m63029J(javaTypeM64848r, this.f71077d);
        }
        if (tokenBuffer != null) {
            tokenBuffer.mo61968w0();
            jsonParser = tokenBuffer.m65666q2(jsonParser);
            jsonParser.mo62019j1();
        }
        return jsonDeserializerM64846p.deserialize(jsonParser, deserializationContext);
    }
}
