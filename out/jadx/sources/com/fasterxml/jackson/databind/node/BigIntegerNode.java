package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes10.dex */
public class BigIntegerNode extends NumericNode {

    /* JADX INFO: renamed from: c */
    private static final BigInteger f71115c = BigInteger.valueOf(-2147483648L);

    /* JADX INFO: renamed from: d */
    private static final BigInteger f71116d = BigInteger.valueOf(2147483647L);

    /* JADX INFO: renamed from: f */
    private static final BigInteger f71117f = BigInteger.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: g */
    private static final BigInteger f71118g = BigInteger.valueOf(Long.MAX_VALUE);

    /* JADX INFO: renamed from: b */
    protected final BigInteger f71119b;

    public BigIntegerNode(BigInteger bigInteger) {
        this.f71119b = bigInteger;
    }

    /* JADX INFO: renamed from: I */
    public static BigIntegerNode m64872I(BigInteger bigInteger) {
        return new BigIntegerNode(bigInteger);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: B */
    public Number mo63157B() {
        return this.f71119b;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: D */
    public boolean mo64873D() {
        return this.f71119b.compareTo(f71115c) >= 0 && this.f71119b.compareTo(f71116d) <= 0;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: E */
    public boolean mo64874E() {
        return this.f71119b.compareTo(f71117f) >= 0 && this.f71119b.compareTo(f71118g) <= 0;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: F */
    public int mo64875F() {
        return this.f71119b.intValue();
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: H */
    public long mo64876H() {
        return this.f71119b.longValue();
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: b */
    public JsonParser.NumberType mo62096b() {
        return JsonParser.NumberType.BIG_INTEGER;
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.VALUE_NUMBER_INT;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61921U0(this.f71119b);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof BigIntegerNode)) {
            return ((BigIntegerNode) obj).f71119b.equals(this.f71119b);
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return this.f71119b.toString();
    }

    public int hashCode() {
        return this.f71119b.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: j */
    public BigInteger mo63160j() {
        return this.f71119b;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: m */
    public BigDecimal mo63162m() {
        return new BigDecimal(this.f71119b);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: n */
    public double mo63163n() {
        return this.f71119b.doubleValue();
    }
}
