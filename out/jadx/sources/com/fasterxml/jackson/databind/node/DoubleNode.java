package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p195io.NumberOutput;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class DoubleNode extends NumericNode {

    /* JADX INFO: renamed from: b */
    protected final double f71132b;

    public DoubleNode(double d3) {
        this.f71132b = d3;
    }

    /* JADX INFO: renamed from: I */
    public static DoubleNode m64882I(double d3) {
        return new DoubleNode(d3);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: B */
    public Number mo63157B() {
        return Double.valueOf(this.f71132b);
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: D */
    public boolean mo64873D() {
        double d3 = this.f71132b;
        return d3 >= -2.147483648E9d && d3 <= 2.147483647E9d;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: E */
    public boolean mo64874E() {
        double d3 = this.f71132b;
        return d3 >= -9.223372036854776E18d && d3 <= 9.223372036854776E18d;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: F */
    public int mo64875F() {
        return (int) this.f71132b;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: G */
    public boolean mo64883G() {
        return Double.isNaN(this.f71132b) || Double.isInfinite(this.f71132b);
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: H */
    public long mo64876H() {
        return (long) this.f71132b;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: b */
    public JsonParser.NumberType mo62096b() {
        return JsonParser.NumberType.DOUBLE;
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61907F0(this.f71132b);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof DoubleNode)) {
            return Double.compare(this.f71132b, ((DoubleNode) obj).f71132b) == 0;
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return NumberOutput.m62322u(this.f71132b);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f71132b);
        return ((int) jDoubleToLongBits) ^ ((int) (jDoubleToLongBits >> 32));
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: j */
    public BigInteger mo63160j() {
        return mo63162m().toBigInteger();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: m */
    public BigDecimal mo63162m() {
        return BigDecimal.valueOf(this.f71132b);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: n */
    public double mo63163n() {
        return this.f71132b;
    }
}
