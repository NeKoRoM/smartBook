package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.threeten.p424bp.chrono.HijrahDate;

/* JADX INFO: loaded from: classes5.dex */
@JacksonStdImpl
public class NumberSerializer extends StdScalarSerializer<Number> implements ContextualSerializer {

    /* JADX INFO: renamed from: f */
    public static final NumberSerializer f71361f = new NumberSerializer(Number.class);

    /* JADX INFO: renamed from: d */
    protected final boolean f71362d;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ser.std.NumberSerializer$1 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C95271 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71363a;

        static {
            int[] iArr = new int[JsonFormat.Shape.values().length];
            f71363a = iArr;
            try {
                iArr[JsonFormat.Shape.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class BigDecimalAsStringSerializer extends ToStringSerializerBase {

        /* JADX INFO: renamed from: d */
        static final BigDecimalAsStringSerializer f71364d = new BigDecimalAsStringSerializer();

        public BigDecimalAsStringSerializer() {
            super(BigDecimal.class);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ToStringSerializerBase, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: d */
        public boolean mo63177d(SerializerProvider serializerProvider, Object obj) {
            return false;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ToStringSerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws JsonMappingException {
            String string;
            if (jsonGenerator.mo61958r(JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN)) {
                BigDecimal bigDecimal = (BigDecimal) obj;
                if (!m65246y(jsonGenerator, bigDecimal)) {
                    serializerProvider.m63406v0(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(bigDecimal.scale()), Integer.valueOf(HijrahDate.MAX_VALUE_OF_ERA), Integer.valueOf(HijrahDate.MAX_VALUE_OF_ERA)), new Object[0]);
                }
                string = bigDecimal.toPlainString();
            } else {
                string = obj.toString();
            }
            jsonGenerator.mo61914K1(string);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ToStringSerializerBase
        /* JADX INFO: renamed from: x */
        public String mo65245x(Object obj) {
            throw new IllegalStateException();
        }

        /* JADX INFO: renamed from: y */
        protected boolean m65246y(JsonGenerator jsonGenerator, BigDecimal bigDecimal) {
            int iScale = bigDecimal.scale();
            return iScale >= -9999 && iScale <= 9999;
        }
    }

    public NumberSerializer(Class cls) {
        super(cls, false);
        this.f71362d = cls == BigInteger.class;
    }

    /* JADX INFO: renamed from: x */
    public static JsonSerializer m65243x() {
        return BigDecimalAsStringSerializer.f71364d;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, mo63176c());
        if (valueM65314r == null || C95271.f71363a[valueM65314r.m61773j().ordinal()] != 1) {
            return this;
        }
        return mo63176c() == BigDecimal.class ? m65243x() : ToStringSerializer.f71406d;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo63179f(Number number, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (number instanceof BigDecimal) {
            jsonGenerator.mo61916M0((BigDecimal) number);
            return;
        }
        if (number instanceof BigInteger) {
            jsonGenerator.mo61921U0((BigInteger) number);
            return;
        }
        if (number instanceof Long) {
            jsonGenerator.mo61913K0(number.longValue());
            return;
        }
        if (number instanceof Double) {
            jsonGenerator.mo61907F0(number.doubleValue());
            return;
        }
        if (number instanceof Float) {
            jsonGenerator.mo61908G0(number.floatValue());
        } else if ((number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            jsonGenerator.mo61909H0(number.intValue());
        } else {
            jsonGenerator.mo61915L0(number.toString());
        }
    }
}
