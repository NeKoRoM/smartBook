package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p195io.NumberOutput;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class LongNode extends NumericNode {

    /* JADX INFO: renamed from: b */
    protected final long f71154b;

    public LongNode(long j3) {
        this.f71154b = j3;
    }

    /* JADX INFO: renamed from: I */
    public static LongNode m64902I(long j3) {
        return new LongNode(j3);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: B */
    public Number mo63157B() {
        return Long.valueOf(this.f71154b);
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: D */
    public boolean mo64873D() {
        long j3 = this.f71154b;
        return j3 >= -2147483648L && j3 <= 2147483647L;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: E */
    public boolean mo64874E() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: F */
    public int mo64875F() {
        return (int) this.f71154b;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: H */
    public long mo64876H() {
        return this.f71154b;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: b */
    public JsonParser.NumberType mo62096b() {
        return JsonParser.NumberType.LONG;
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.VALUE_NUMBER_INT;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61913K0(this.f71154b);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof LongNode) && ((LongNode) obj).f71154b == this.f71154b;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return NumberOutput.m62325x(this.f71154b);
    }

    public int hashCode() {
        long j3 = this.f71154b;
        return ((int) j3) ^ ((int) (j3 >> 32));
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: j */
    public BigInteger mo63160j() {
        return BigInteger.valueOf(this.f71154b);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: m */
    public BigDecimal mo63162m() {
        return BigDecimal.valueOf(this.f71154b);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: n */
    public double mo63163n() {
        return this.f71154b;
    }
}
