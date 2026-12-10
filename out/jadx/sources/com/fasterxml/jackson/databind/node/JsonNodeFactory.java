package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.util.RawValue;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes11.dex */
public class JsonNodeFactory implements Serializable, JsonNodeCreator {

    /* JADX INFO: renamed from: c */
    private static final JsonNodeFactory f71140c;

    /* JADX INFO: renamed from: d */
    private static final JsonNodeFactory f71141d;

    /* JADX INFO: renamed from: f */
    public static final JsonNodeFactory f71142f;

    /* JADX INFO: renamed from: b */
    private final boolean f71143b;

    static {
        JsonNodeFactory jsonNodeFactory = new JsonNodeFactory(false);
        f71140c = jsonNodeFactory;
        f71141d = new JsonNodeFactory(true);
        f71142f = jsonNodeFactory;
    }

    public JsonNodeFactory(boolean z2) {
        this.f71143b = z2;
    }

    /* JADX INFO: renamed from: a */
    public ArrayNode m64887a() {
        return new ArrayNode(this);
    }

    /* JADX INFO: renamed from: b */
    public BinaryNode m64888b(byte[] bArr) {
        return BinaryNode.m64877D(bArr);
    }

    /* JADX INFO: renamed from: c */
    public BooleanNode m64889c(boolean z2) {
        return z2 ? BooleanNode.m64879E() : BooleanNode.m64878D();
    }

    /* JADX INFO: renamed from: d */
    public JsonNode m64890d() {
        return MissingNode.m64903D();
    }

    /* JADX INFO: renamed from: e */
    public NullNode m64891e() {
        return NullNode.m64910D();
    }

    /* JADX INFO: renamed from: f */
    public NumericNode m64892f(double d3) {
        return DoubleNode.m64882I(d3);
    }

    /* JADX INFO: renamed from: g */
    public NumericNode m64893g(float f3) {
        return FloatNode.m64884I(f3);
    }

    /* JADX INFO: renamed from: i */
    public NumericNode m64894i(int i3) {
        return IntNode.m64885I(i3);
    }

    /* JADX INFO: renamed from: j */
    public NumericNode m64895j(long j3) {
        return LongNode.m64902I(j3);
    }

    /* JADX INFO: renamed from: k */
    public ValueNode m64896k(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return m64891e();
        }
        if (this.f71143b) {
            return DecimalNode.m64881I(bigDecimal);
        }
        if (bigDecimal.signum() == 0) {
            return DecimalNode.f71126c;
        }
        try {
            bigDecimal = AbstractC9519a.m64921a(bigDecimal);
        } catch (ArithmeticException unused) {
        }
        return DecimalNode.m64881I(bigDecimal);
    }

    /* JADX INFO: renamed from: m */
    public ValueNode m64897m(BigInteger bigInteger) {
        return bigInteger == null ? m64891e() : BigIntegerNode.m64872I(bigInteger);
    }

    /* JADX INFO: renamed from: n */
    public ObjectNode m64898n() {
        return new ObjectNode(this);
    }

    /* JADX INFO: renamed from: o */
    public ValueNode m64899o(Object obj) {
        return new POJONode(obj);
    }

    /* JADX INFO: renamed from: p */
    public ValueNode m64900p(RawValue rawValue) {
        return new POJONode(rawValue);
    }

    /* JADX INFO: renamed from: q */
    public TextNode m64901q(String str) {
        return TextNode.m64917E(str);
    }
}
