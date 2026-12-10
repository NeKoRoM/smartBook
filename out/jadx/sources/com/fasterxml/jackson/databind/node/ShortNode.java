package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p195io.NumberOutput;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class ShortNode extends NumericNode {

    /* JADX INFO: renamed from: b */
    protected final short f71170b;

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: B */
    public Number mo63157B() {
        return Short.valueOf(this.f71170b);
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: D */
    public boolean mo64873D() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: E */
    public boolean mo64874E() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: F */
    public int mo64875F() {
        return this.f71170b;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: H */
    public long mo64876H() {
        return this.f71170b;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: b */
    public JsonParser.NumberType mo62096b() {
        return JsonParser.NumberType.INT;
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.VALUE_NUMBER_INT;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61922V0(this.f71170b);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof ShortNode) && ((ShortNode) obj).f71170b == this.f71170b;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return NumberOutput.m62324w(this.f71170b);
    }

    public int hashCode() {
        return this.f71170b;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: j */
    public BigInteger mo63160j() {
        return BigInteger.valueOf(this.f71170b);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: m */
    public BigDecimal mo63162m() {
        return BigDecimal.valueOf(this.f71170b);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: n */
    public double mo63163n() {
        return this.f71170b;
    }
}
