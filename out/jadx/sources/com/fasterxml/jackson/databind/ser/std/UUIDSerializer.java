package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public class UUIDSerializer extends StdScalarSerializer<UUID> implements ContextualSerializer {

    /* JADX INFO: renamed from: f */
    static final char[] f71407f = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: d */
    protected final Boolean f71408d;

    public UUIDSerializer() {
        this(null);
    }

    protected UUIDSerializer(Boolean bool) {
        super(UUID.class);
        this.f71408d = bool;
    }

    /* JADX INFO: renamed from: A */
    private static final byte[] m65324A(UUID uuid) {
        byte[] bArr = new byte[16];
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        m65325x((int) (mostSignificantBits >> 32), bArr, 0);
        m65325x((int) mostSignificantBits, bArr, 4);
        m65325x((int) (leastSignificantBits >> 32), bArr, 8);
        m65325x((int) leastSignificantBits, bArr, 12);
        return bArr;
    }

    /* JADX INFO: renamed from: x */
    private static final void m65325x(int i3, byte[] bArr, int i4) {
        bArr[i4] = (byte) (i3 >> 24);
        bArr[i4 + 1] = (byte) (i3 >> 16);
        bArr[i4 + 2] = (byte) (i3 >> 8);
        bArr[i4 + 3] = (byte) i3;
    }

    /* JADX INFO: renamed from: y */
    private static void m65326y(int i3, char[] cArr, int i4) {
        m65327z(i3 >> 16, cArr, i4);
        m65327z(i3, cArr, i4 + 4);
    }

    /* JADX INFO: renamed from: z */
    private static void m65327z(int i3, char[] cArr, int i4) {
        char[] cArr2 = f71407f;
        cArr[i4] = cArr2[(i3 >> 12) & 15];
        cArr[i4 + 1] = cArr2[(i3 >> 8) & 15];
        cArr[i4 + 2] = cArr2[(i3 >> 4) & 15];
        cArr[i4 + 3] = cArr2[i3 & 15];
    }

    /* JADX INFO: renamed from: B */
    protected boolean m65328B(JsonGenerator jsonGenerator) {
        Boolean bool = this.f71408d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return !(jsonGenerator instanceof TokenBuffer) && jsonGenerator.mo61938h();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, UUID uuid) {
        return uuid.getLeastSignificantBits() == 0 && uuid.getMostSignificantBits() == 0;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void mo63179f(UUID uuid, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (m65328B(jsonGenerator)) {
            jsonGenerator.m61945j0(m65324A(uuid));
            return;
        }
        char[] cArr = new char[36];
        long mostSignificantBits = uuid.getMostSignificantBits();
        m65326y((int) (mostSignificantBits >> 32), cArr, 0);
        cArr[8] = '-';
        int i3 = (int) mostSignificantBits;
        m65327z(i3 >>> 16, cArr, 9);
        cArr[13] = '-';
        m65327z(i3, cArr, 14);
        cArr[18] = '-';
        long leastSignificantBits = uuid.getLeastSignificantBits();
        m65327z((int) (leastSignificantBits >>> 48), cArr, 19);
        cArr[23] = '-';
        m65327z((int) (leastSignificantBits >>> 32), cArr, 24);
        m65326y((int) leastSignificantBits, cArr, 28);
        jsonGenerator.mo61917O1(cArr, 0, 36);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        Boolean bool;
        JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, mo63176c());
        if (valueM65314r == null) {
            bool = null;
        } else {
            JsonFormat.Shape shapeM61773j = valueM65314r.m61773j();
            if (shapeM61773j == JsonFormat.Shape.BINARY) {
                bool = Boolean.TRUE;
            } else if (shapeM61773j == JsonFormat.Shape.STRING) {
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
        }
        return !Objects.equals(bool, this.f71408d) ? new UUIDSerializer(bool) : this;
    }
}
