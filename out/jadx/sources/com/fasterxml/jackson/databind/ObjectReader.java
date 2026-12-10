package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.FormatSchema;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.core.Versioned;
import com.fasterxml.jackson.core.filter.FilteringParserDelegate;
import com.fasterxml.jackson.core.filter.TokenFilter;
import com.fasterxml.jackson.databind.deser.DataFormatReaders;
import com.fasterxml.jackson.databind.deser.DefaultDeserializationContext;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.node.TreeTraversingParser;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes11.dex */
public class ObjectReader extends ObjectCodec implements Versioned, Serializable {

    /* JADX INFO: renamed from: b */
    protected final DeserializationConfig f70130b;

    /* JADX INFO: renamed from: c */
    protected final DefaultDeserializationContext f70131c;

    /* JADX INFO: renamed from: d */
    protected final JsonFactory f70132d;

    /* JADX INFO: renamed from: f */
    protected final boolean f70133f;

    /* JADX INFO: renamed from: g */
    private final TokenFilter f70134g;

    /* JADX INFO: renamed from: h */
    protected final JavaType f70135h;

    /* JADX INFO: renamed from: i */
    protected final JsonDeserializer f70136i;

    /* JADX INFO: renamed from: j */
    protected final Object f70137j;

    /* JADX INFO: renamed from: k */
    protected final FormatSchema f70138k;

    /* JADX INFO: renamed from: l */
    protected final InjectableValues f70139l;

    /* JADX INFO: renamed from: m */
    protected final DataFormatReaders f70140m;

    /* JADX INFO: renamed from: n */
    protected final ConcurrentHashMap f70141n;

    /* JADX INFO: renamed from: o */
    protected transient JavaType f70142o;

    protected ObjectReader(ObjectMapper objectMapper, DeserializationConfig deserializationConfig, JavaType javaType, Object obj, FormatSchema formatSchema, InjectableValues injectableValues) {
        this.f70130b = deserializationConfig;
        this.f70131c = objectMapper.f70115n;
        this.f70141n = objectMapper.f70117p;
        this.f70132d = objectMapper.f70104b;
        this.f70135h = javaType;
        this.f70137j = obj;
        this.f70138k = formatSchema;
        this.f70139l = injectableValues;
        this.f70133f = deserializationConfig.m63008t0();
        this.f70136i = m63288p(javaType);
        this.f70140m = null;
        this.f70134g = null;
    }

    protected ObjectReader(ObjectReader objectReader, DeserializationConfig deserializationConfig, JavaType javaType, JsonDeserializer jsonDeserializer, Object obj, FormatSchema formatSchema, InjectableValues injectableValues, DataFormatReaders dataFormatReaders) {
        this.f70130b = deserializationConfig;
        this.f70131c = objectReader.f70131c;
        this.f70141n = objectReader.f70141n;
        this.f70132d = objectReader.f70132d;
        this.f70135h = javaType;
        this.f70136i = jsonDeserializer;
        this.f70137j = obj;
        this.f70138k = formatSchema;
        this.f70139l = injectableValues;
        this.f70133f = deserializationConfig.m63008t0();
        this.f70140m = dataFormatReaders;
        this.f70134g = objectReader.f70134g;
    }

    /* JADX INFO: renamed from: A */
    public Object m63274A(JsonParser jsonParser, Class cls) {
        m63278d(TtmlNode.TAG_P, jsonParser);
        return m63295w(cls).m63298z(jsonParser);
    }

    /* JADX INFO: renamed from: B */
    public Object m63275B(Reader reader) throws JsonParseException {
        if (this.f70140m != null) {
            m63289q(reader);
        }
        return m63280f(m63282i(m63293u(reader), false));
    }

    /* JADX INFO: renamed from: C */
    public JsonParser m63276C(TreeNode treeNode) {
        m63278d(C13832nb.f102296q, treeNode);
        return new TreeTraversingParser((JsonNode) treeNode, m63277D(null));
    }

    /* JADX INFO: renamed from: D */
    public ObjectReader m63277D(Object obj) {
        if (obj == this.f70137j) {
            return this;
        }
        if (obj == null) {
            return m63287o(this, this.f70130b, this.f70135h, this.f70136i, null, this.f70138k, this.f70139l, this.f70140m);
        }
        JavaType javaTypeM63506e = this.f70135h;
        if (javaTypeM63506e == null) {
            javaTypeM63506e = this.f70130b.m63506e(obj.getClass());
        }
        return m63287o(this, this.f70130b, javaTypeM63506e, this.f70136i, obj, this.f70138k, this.f70139l, this.f70140m);
    }

    @Override // com.fasterxml.jackson.core.ObjectCodec
    /* JADX INFO: renamed from: a */
    public TreeNode mo62076a(JsonParser jsonParser) {
        m63278d(TtmlNode.TAG_P, jsonParser);
        return m63281g(jsonParser);
    }

    @Override // com.fasterxml.jackson.core.ObjectCodec
    /* JADX INFO: renamed from: b */
    public Object mo62077b(TreeNode treeNode, Class cls) throws JsonProcessingException {
        m63278d(C13832nb.f102296q, treeNode);
        try {
            return m63274A(m63276C(treeNode), cls);
        } catch (JsonProcessingException e3) {
            throw e3;
        } catch (IOException e4) {
            throw JsonMappingException.m63146o(e4);
        }
    }

    @Override // com.fasterxml.jackson.core.ObjectCodec
    /* JADX INFO: renamed from: c */
    public void mo62078c(JsonGenerator jsonGenerator, Object obj) {
        throw new UnsupportedOperationException("Not implemented for ObjectReader");
    }

    /* JADX INFO: renamed from: d */
    protected final void m63278d(String str, Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("argument \"%s\" is null", str));
        }
    }

    /* JADX INFO: renamed from: e */
    protected Object m63279e(JsonParser jsonParser, Object obj) throws JsonMappingException {
        DefaultDeserializationContext defaultDeserializationContextM63291s = m63291s(jsonParser);
        JsonToken jsonTokenM63285m = m63285m(defaultDeserializationContextM63291s, jsonParser);
        if (jsonTokenM63285m == JsonToken.VALUE_NULL) {
            if (obj == null) {
                obj = m63283j(defaultDeserializationContextM63291s).getNullValue(defaultDeserializationContextM63291s);
            }
        } else if (jsonTokenM63285m != JsonToken.END_ARRAY && jsonTokenM63285m != JsonToken.END_OBJECT) {
            obj = defaultDeserializationContextM63291s.m63786d1(jsonParser, this.f70135h, m63283j(defaultDeserializationContextM63291s), this.f70137j);
        }
        jsonParser.mo62010g();
        if (this.f70130b.m63007s0(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)) {
            m63290r(jsonParser, defaultDeserializationContextM63291s, this.f70135h);
        }
        return obj;
    }

    /* JADX INFO: renamed from: f */
    protected Object m63280f(JsonParser jsonParser) {
        Object objM63786d1;
        try {
            DefaultDeserializationContext defaultDeserializationContextM63291s = m63291s(jsonParser);
            JsonToken jsonTokenM63285m = m63285m(defaultDeserializationContextM63291s, jsonParser);
            if (jsonTokenM63285m == JsonToken.VALUE_NULL) {
                objM63786d1 = this.f70137j;
                if (objM63786d1 == null) {
                    objM63786d1 = m63283j(defaultDeserializationContextM63291s).getNullValue(defaultDeserializationContextM63291s);
                }
            } else {
                objM63786d1 = (jsonTokenM63285m == JsonToken.END_ARRAY || jsonTokenM63285m == JsonToken.END_OBJECT) ? this.f70137j : defaultDeserializationContextM63291s.m63786d1(jsonParser, this.f70135h, m63283j(defaultDeserializationContextM63291s), this.f70137j);
            }
            if (this.f70130b.m63007s0(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)) {
                m63290r(jsonParser, defaultDeserializationContextM63291s, this.f70135h);
            }
            if (jsonParser != null) {
                jsonParser.close();
            }
            return objM63786d1;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (jsonParser != null) {
                    try {
                        jsonParser.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    protected final JsonNode m63281g(JsonParser jsonParser) throws MismatchedInputException {
        Object obj = this.f70137j;
        if (obj != null) {
            return (JsonNode) m63279e(jsonParser, obj);
        }
        this.f70130b.m63002n0(jsonParser);
        FormatSchema formatSchema = this.f70138k;
        if (formatSchema != null) {
            jsonParser.mo61983A1(formatSchema);
        }
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == null && (jsonTokenMo62014i = jsonParser.mo62019j1()) == null) {
            return null;
        }
        DefaultDeserializationContext defaultDeserializationContextM63291s = m63291s(jsonParser);
        JsonNode jsonNodeM64891e = jsonTokenMo62014i == JsonToken.VALUE_NULL ? this.f70130b.m63000l0().m64891e() : (JsonNode) defaultDeserializationContextM63291s.m63786d1(jsonParser, m63286n(), m63284k(defaultDeserializationContextM63291s), null);
        jsonParser.mo62010g();
        if (this.f70130b.m63007s0(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)) {
            m63290r(jsonParser, defaultDeserializationContextM63291s, m63286n());
        }
        return jsonNodeM64891e;
    }

    /* JADX INFO: renamed from: i */
    protected JsonParser m63282i(JsonParser jsonParser, boolean z2) {
        return (this.f70134g == null || FilteringParserDelegate.class.isInstance(jsonParser)) ? jsonParser : new FilteringParserDelegate(jsonParser, this.f70134g, TokenFilter.Inclusion.ONLY_INCLUDE_ALL, z2);
    }

    /* JADX INFO: renamed from: j */
    protected JsonDeserializer m63283j(DeserializationContext deserializationContext) throws InvalidDefinitionException {
        JsonDeserializer jsonDeserializer = this.f70136i;
        if (jsonDeserializer != null) {
            return jsonDeserializer;
        }
        JavaType javaType = this.f70135h;
        if (javaType == null) {
            deserializationContext.mo62987r(null, "No value type configured for ObjectReader");
        }
        JsonDeserializer jsonDeserializer2 = (JsonDeserializer) this.f70141n.get(javaType);
        if (jsonDeserializer2 != null) {
            return jsonDeserializer2;
        }
        JsonDeserializer jsonDeserializerM63039O = deserializationContext.m63039O(javaType);
        if (jsonDeserializerM63039O == null) {
            deserializationContext.mo62987r(javaType, "Cannot find a deserializer for type " + javaType);
        }
        this.f70141n.put(javaType, jsonDeserializerM63039O);
        return jsonDeserializerM63039O;
    }

    /* JADX INFO: renamed from: k */
    protected JsonDeserializer m63284k(DeserializationContext deserializationContext) throws InvalidDefinitionException {
        JavaType javaTypeM63286n = m63286n();
        JsonDeserializer jsonDeserializerM63039O = (JsonDeserializer) this.f70141n.get(javaTypeM63286n);
        if (jsonDeserializerM63039O == null) {
            jsonDeserializerM63039O = deserializationContext.m63039O(javaTypeM63286n);
            if (jsonDeserializerM63039O == null) {
                deserializationContext.mo62987r(javaTypeM63286n, "Cannot find a deserializer for type " + javaTypeM63286n);
            }
            this.f70141n.put(javaTypeM63286n, jsonDeserializerM63039O);
        }
        return jsonDeserializerM63039O;
    }

    /* JADX INFO: renamed from: m */
    protected JsonToken m63285m(DeserializationContext deserializationContext, JsonParser jsonParser) throws MismatchedInputException {
        this.f70130b.m63003o0(jsonParser, this.f70138k);
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == null && (jsonTokenMo62014i = jsonParser.mo62019j1()) == null) {
            deserializationContext.m63026H0(this.f70135h, "No content to map due to end-of-input", new Object[0]);
        }
        return jsonTokenMo62014i;
    }

    /* JADX INFO: renamed from: n */
    protected final JavaType m63286n() {
        JavaType javaType = this.f70142o;
        if (javaType != null) {
            return javaType;
        }
        JavaType javaTypeM65427K = m63297y().m65427K(JsonNode.class);
        this.f70142o = javaTypeM65427K;
        return javaTypeM65427K;
    }

    /* JADX INFO: renamed from: o */
    protected ObjectReader m63287o(ObjectReader objectReader, DeserializationConfig deserializationConfig, JavaType javaType, JsonDeserializer jsonDeserializer, Object obj, FormatSchema formatSchema, InjectableValues injectableValues, DataFormatReaders dataFormatReaders) {
        return new ObjectReader(objectReader, deserializationConfig, javaType, jsonDeserializer, obj, formatSchema, injectableValues, dataFormatReaders);
    }

    /* JADX INFO: renamed from: p */
    protected JsonDeserializer m63288p(JavaType javaType) {
        if (javaType == null || !this.f70130b.m63007s0(DeserializationFeature.EAGER_DESERIALIZER_FETCH)) {
            return null;
        }
        JsonDeserializer jsonDeserializerM63039O = (JsonDeserializer) this.f70141n.get(javaType);
        if (jsonDeserializerM63039O == null) {
            try {
                jsonDeserializerM63039O = m63292t().m63039O(javaType);
                if (jsonDeserializerM63039O != null) {
                    this.f70141n.put(javaType, jsonDeserializerM63039O);
                }
            } catch (JacksonException unused) {
            }
        }
        return jsonDeserializerM63039O;
    }

    /* JADX INFO: renamed from: q */
    protected void m63289q(Object obj) throws JsonParseException {
        throw new JsonParseException(null, "Cannot use source of type " + obj.getClass().getName() + " with format auto-detection: must be byte- not char-based");
    }

    /* JADX INFO: renamed from: r */
    protected final void m63290r(JsonParser jsonParser, DeserializationContext deserializationContext, JavaType javaType) throws MismatchedInputException {
        Object obj;
        JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
        if (jsonTokenMo62019j1 != null) {
            Class<?> clsM65515d0 = ClassUtil.m65515d0(javaType);
            if (clsM65515d0 == null && (obj = this.f70137j) != null) {
                clsM65515d0 = obj.getClass();
            }
            deserializationContext.m63036M0(clsM65515d0, jsonParser, jsonTokenMo62019j1);
        }
    }

    /* JADX INFO: renamed from: s */
    protected DefaultDeserializationContext m63291s(JsonParser jsonParser) {
        return this.f70131c.mo63784b1(this.f70130b, jsonParser, this.f70139l);
    }

    /* JADX INFO: renamed from: t */
    protected DefaultDeserializationContext m63292t() {
        return this.f70131c.mo63783a1(this.f70130b);
    }

    /* JADX INFO: renamed from: u */
    public JsonParser m63293u(Reader reader) {
        m63278d("r", reader);
        return this.f70130b.m63003o0(this.f70132d.m61891u(reader), this.f70138k);
    }

    /* JADX INFO: renamed from: v */
    public ObjectReader m63294v(JavaType javaType) {
        if (javaType != null && javaType.equals(this.f70135h)) {
            return this;
        }
        JsonDeserializer jsonDeserializerM63288p = m63288p(javaType);
        DataFormatReaders dataFormatReadersM63780a = this.f70140m;
        if (dataFormatReadersM63780a != null) {
            dataFormatReadersM63780a = dataFormatReadersM63780a.m63780a(javaType);
        }
        return m63287o(this, this.f70130b, javaType, jsonDeserializerM63288p, this.f70137j, this.f70138k, this.f70139l, dataFormatReadersM63780a);
    }

    /* JADX INFO: renamed from: w */
    public ObjectReader m63295w(Class cls) {
        return m63294v(this.f70130b.m63506e(cls));
    }

    /* JADX INFO: renamed from: x */
    public JsonFactory m63296x() {
        return this.f70132d;
    }

    /* JADX INFO: renamed from: y */
    public TypeFactory m63297y() {
        return this.f70130b.m63496B();
    }

    /* JADX INFO: renamed from: z */
    public Object m63298z(JsonParser jsonParser) {
        m63278d(TtmlNode.TAG_P, jsonParser);
        return m63279e(jsonParser, this.f70137j);
    }
}
