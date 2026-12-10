package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.NumberLimits;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public final class JsonPrimitive extends JsonElement {

    /* JADX INFO: renamed from: b */
    private final Object f92667b;

    public JsonPrimitive(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f92667b = bool;
    }

    public JsonPrimitive(Number number) {
        Objects.requireNonNull(number);
        this.f92667b = number;
    }

    public JsonPrimitive(String str) {
        Objects.requireNonNull(str);
        this.f92667b = str;
    }

    /* JADX INFO: renamed from: w */
    private static boolean m87136w(JsonPrimitive jsonPrimitive) {
        Object obj = jsonPrimitive.f92667b;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: b */
    public int mo87117b() {
        return m87143x() ? m87141u().intValue() : Integer.parseInt(mo87119h());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || JsonPrimitive.class != obj.getClass()) {
            return false;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
        if (this.f92667b == null) {
            return jsonPrimitive.f92667b == null;
        }
        if (m87136w(this) && m87136w(jsonPrimitive)) {
            if ((this.f92667b instanceof BigInteger) || (jsonPrimitive.f92667b instanceof BigInteger)) {
                return m87138o().equals(jsonPrimitive.m87138o());
            }
            return m87141u().longValue() == jsonPrimitive.m87141u().longValue();
        }
        Object obj2 = this.f92667b;
        if (obj2 instanceof Number) {
            Object obj3 = jsonPrimitive.f92667b;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return m87137n().compareTo(jsonPrimitive.m87137n()) == 0;
                }
                double dM87140s = m87140s();
                double dM87140s2 = jsonPrimitive.m87140s();
                if (dM87140s != dM87140s2) {
                    return Double.isNaN(dM87140s) && Double.isNaN(dM87140s2);
                }
                return true;
            }
        }
        return obj2.equals(jsonPrimitive.f92667b);
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: g */
    public long mo87118g() {
        return m87143x() ? m87141u().longValue() : Long.parseLong(mo87119h());
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: h */
    public String mo87119h() {
        Object obj = this.f92667b;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (m87143x()) {
            return m87141u().toString();
        }
        if (m87142v()) {
            return ((Boolean) this.f92667b).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f92667b.getClass());
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f92667b == null) {
            return 31;
        }
        if (m87136w(this)) {
            jDoubleToLongBits = m87141u().longValue();
        } else {
            Object obj = this.f92667b;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(m87141u().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    /* JADX INFO: renamed from: n */
    public BigDecimal m87137n() {
        Object obj = this.f92667b;
        return obj instanceof BigDecimal ? (BigDecimal) obj : NumberLimits.m87217b(mo87119h());
    }

    /* JADX INFO: renamed from: o */
    public BigInteger m87138o() {
        Object obj = this.f92667b;
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        return m87136w(this) ? BigInteger.valueOf(m87141u().longValue()) : NumberLimits.m87218c(mo87119h());
    }

    /* JADX INFO: renamed from: p */
    public boolean m87139p() {
        return m87142v() ? ((Boolean) this.f92667b).booleanValue() : Boolean.parseBoolean(mo87119h());
    }

    /* JADX INFO: renamed from: s */
    public double m87140s() {
        return m87143x() ? m87141u().doubleValue() : Double.parseDouble(mo87119h());
    }

    /* JADX INFO: renamed from: u */
    public Number m87141u() {
        Object obj = this.f92667b;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new LazilyParsedNumber((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    /* JADX INFO: renamed from: v */
    public boolean m87142v() {
        return this.f92667b instanceof Boolean;
    }

    /* JADX INFO: renamed from: x */
    public boolean m87143x() {
        return this.f92667b instanceof Number;
    }

    /* JADX INFO: renamed from: y */
    public boolean m87144y() {
        return this.f92667b instanceof String;
    }
}
