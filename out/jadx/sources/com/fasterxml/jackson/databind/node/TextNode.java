package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.Base64Variants;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;

/* JADX INFO: loaded from: classes10.dex */
public class TextNode extends ValueNode {

    /* JADX INFO: renamed from: c */
    static final TextNode f71171c = new TextNode("");

    /* JADX INFO: renamed from: b */
    protected final String f71172b;

    public TextNode(String str) {
        this.f71172b = str;
    }

    /* JADX INFO: renamed from: E */
    public static TextNode m64917E(String str) {
        if (str == null) {
            return null;
        }
        return str.isEmpty() ? f71171c : new TextNode(str);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: C */
    public String mo63158C() {
        return this.f71172b;
    }

    /* JADX INFO: renamed from: D */
    public byte[] m64918D(Base64Variant base64Variant) throws InvalidFormatException {
        String strTrim = this.f71172b.trim();
        ByteArrayBuilder byteArrayBuilder = new ByteArrayBuilder(Math.max(16, Math.min(65536, ((strTrim.length() >> 2) * 3) + 4)));
        try {
            base64Variant.m61845e(strTrim, byteArrayBuilder);
            return byteArrayBuilder.m62800n();
        } catch (IllegalArgumentException e3) {
            throw InvalidFormatException.m64365y(null, String.format("Cannot access contents of TextNode as binary due to broken Base64 encoding: %s", e3.getMessage()), strTrim, byte[].class);
        }
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.VALUE_STRING;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        String str = this.f71172b;
        if (str == null) {
            jsonGenerator.mo61906D0();
        } else {
            jsonGenerator.mo61914K1(str);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TextNode)) {
            return ((TextNode) obj).f71172b.equals(this.f71172b);
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return this.f71172b;
    }

    public int hashCode() {
        return this.f71172b.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: k */
    public byte[] mo63161k() {
        return m64918D(Base64Variants.m61865a());
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: s */
    public JsonNodeType mo63166s() {
        return JsonNodeType.STRING;
    }
}
