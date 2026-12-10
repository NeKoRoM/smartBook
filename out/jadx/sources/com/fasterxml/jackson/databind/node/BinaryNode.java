package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.Base64Variants;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class BinaryNode extends ValueNode {

    /* JADX INFO: renamed from: c */
    static final BinaryNode f71120c = new BinaryNode(new byte[0]);

    /* JADX INFO: renamed from: b */
    protected final byte[] f71121b;

    public BinaryNode(byte[] bArr) {
        this.f71121b = bArr;
    }

    /* JADX INFO: renamed from: D */
    public static BinaryNode m64877D(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return bArr.length == 0 ? f71120c : new BinaryNode(bArr);
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.VALUE_EMBEDDED_OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Base64Variant base64VariantM63509i = serializerProvider.mo62982m().m63509i();
        byte[] bArr = this.f71121b;
        jsonGenerator.mo61942i0(base64VariantM63509i, bArr, 0, bArr.length);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof BinaryNode)) {
            return Arrays.equals(((BinaryNode) obj).f71121b, this.f71121b);
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return Base64Variants.m61865a().m61850k(this.f71121b, false);
    }

    public int hashCode() {
        byte[] bArr = this.f71121b;
        if (bArr == null) {
            return -1;
        }
        return bArr.length;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: k */
    public byte[] mo63161k() {
        return this.f71121b;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: s */
    public JsonNodeType mo63166s() {
        return JsonNodeType.BINARY;
    }
}
