package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes13.dex */
public class DecimalNode extends NumericNode {

    /* JADX INFO: renamed from: c */
    public static final DecimalNode f71126c = new DecimalNode(BigDecimal.ZERO);

    /* JADX INFO: renamed from: d */
    private static final BigDecimal f71127d = BigDecimal.valueOf(-2147483648L);

    /* JADX INFO: renamed from: f */
    private static final BigDecimal f71128f = BigDecimal.valueOf(2147483647L);

    /* JADX INFO: renamed from: g */
    private static final BigDecimal f71129g = BigDecimal.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: h */
    private static final BigDecimal f71130h = BigDecimal.valueOf(Long.MAX_VALUE);

    /* JADX INFO: renamed from: b */
    protected final BigDecimal f71131b;

    public DecimalNode(BigDecimal bigDecimal) {
        this.f71131b = bigDecimal;
    }

    /* JADX INFO: renamed from: I */
    public static DecimalNode m64881I(BigDecimal bigDecimal) {
        return new DecimalNode(bigDecimal);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: B */
    public Number mo63157B() {
        return this.f71131b;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: D */
    public boolean mo64873D() {
        return this.f71131b.compareTo(f71127d) >= 0 && this.f71131b.compareTo(f71128f) <= 0;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: E */
    public boolean mo64874E() {
        return this.f71131b.compareTo(f71129g) >= 0 && this.f71131b.compareTo(f71130h) <= 0;
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: F */
    public int mo64875F() {
        return this.f71131b.intValue();
    }

    @Override // com.fasterxml.jackson.databind.node.NumericNode
    /* JADX INFO: renamed from: H */
    public long mo64876H() {
        return this.f71131b.longValue();
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: b */
    public JsonParser.NumberType mo62096b() {
        return JsonParser.NumberType.BIG_DECIMAL;
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61916M0(this.f71131b);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof DecimalNode) && ((DecimalNode) obj).f71131b.compareTo(this.f71131b) == 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return this.f71131b.toString();
    }

    public int hashCode() {
        return Double.valueOf(mo63163n()).hashCode();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: j */
    public BigInteger mo63160j() {
        return this.f71131b.toBigInteger();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: m */
    public BigDecimal mo63162m() {
        return this.f71131b;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: n */
    public double mo63163n() {
        return this.f71131b.doubleValue();
    }
}
