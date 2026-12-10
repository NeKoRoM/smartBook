package com.fasterxml.jackson.databind.deser.std;

import com.applovin.exoplayer2.common.base.Ascii;
import com.fasterxml.jackson.core.Base64Variants;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class UUIDDeserializer extends FromStringDeserializer<UUID> {

    /* JADX INFO: renamed from: g */
    static final int[] f70761g;

    static {
        int[] iArr = new int[127];
        f70761g = iArr;
        Arrays.fill(iArr, -1);
        for (int i3 = 0; i3 < 10; i3++) {
            f70761g[i3 + 48] = i3;
        }
        for (int i4 = 0; i4 < 6; i4++) {
            int[] iArr2 = f70761g;
            int i5 = i4 + 10;
            iArr2[i4 + 97] = i5;
            iArr2[i4 + 65] = i5;
        }
    }

    public UUIDDeserializer() {
        super(UUID.class);
    }

    /* JADX INFO: renamed from: H0 */
    private UUID m64333H0(String str, DeserializationContext deserializationContext) {
        return (UUID) deserializationContext.m63076q0(handledType(), str, "UUID has to be represented by standard 36-char representation", new Object[0]);
    }

    /* JADX INFO: renamed from: K0 */
    private UUID m64334K0(byte[] bArr, DeserializationContext deserializationContext) throws InvalidFormatException {
        if (bArr.length == 16) {
            return new UUID(m64336M0(bArr, 0), m64336M0(bArr, 8));
        }
        throw InvalidFormatException.m64365y(deserializationContext.m63059Y(), "Can only construct UUIDs from byte[16]; got " + bArr.length + " bytes", bArr, handledType());
    }

    /* JADX INFO: renamed from: L0 */
    private static int m64335L0(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | (bArr[i3] << Ascii.CAN) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: M0 */
    private static long m64336M0(byte[] bArr, int i3) {
        return ((((long) m64335L0(bArr, i3 + 4)) << 32) >>> 32) | (((long) m64335L0(bArr, i3)) << 32);
    }

    /* JADX INFO: renamed from: G0 */
    int m64337G0(String str, int i3, DeserializationContext deserializationContext, char c3) throws JsonMappingException {
        throw deserializationContext.m63054V0(str, handledType(), String.format("Non-hex character '%c' (value 0x%s), not valid for UUID String", Character.valueOf(c3), Integer.toHexString(c3)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public UUID mo64119y0(String str, DeserializationContext deserializationContext) {
        if (str.length() != 36) {
            return str.length() == 24 ? m64334K0(Base64Variants.m61865a().m61846f(str), deserializationContext) : m64333H0(str, deserializationContext);
        }
        if (str.charAt(8) != '-' || str.charAt(13) != '-' || str.charAt(18) != '-' || str.charAt(23) != '-') {
            m64333H0(str, deserializationContext);
        }
        return new UUID((((long) m64341O0(str, 0, deserializationContext)) << 32) + ((((long) m64342P0(str, 9, deserializationContext)) << 16) | ((long) m64342P0(str, 14, deserializationContext))), ((((long) m64341O0(str, 28, deserializationContext)) << 32) >>> 32) | (((long) (m64342P0(str, 24, deserializationContext) | (m64342P0(str, 19, deserializationContext) << 16))) << 32));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public UUID mo64120z0(Object obj, DeserializationContext deserializationContext) {
        return obj instanceof byte[] ? m64334K0((byte[]) obj, deserializationContext) : (UUID) super.mo64120z0(obj, deserializationContext);
    }

    /* JADX INFO: renamed from: N0 */
    int m64340N0(String str, int i3, DeserializationContext deserializationContext) {
        char cCharAt = str.charAt(i3);
        int i4 = i3 + 1;
        char cCharAt2 = str.charAt(i4);
        if (cCharAt <= 127 && cCharAt2 <= 127) {
            int[] iArr = f70761g;
            int i5 = iArr[cCharAt2] | (iArr[cCharAt] << 4);
            if (i5 >= 0) {
                return i5;
            }
        }
        return (cCharAt > 127 || f70761g[cCharAt] < 0) ? m64337G0(str, i3, deserializationContext, cCharAt) : m64337G0(str, i4, deserializationContext, cCharAt2);
    }

    /* JADX INFO: renamed from: O0 */
    int m64341O0(String str, int i3, DeserializationContext deserializationContext) {
        return (m64340N0(str, i3, deserializationContext) << 24) + (m64340N0(str, i3 + 2, deserializationContext) << 16) + (m64340N0(str, i3 + 4, deserializationContext) << 8) + m64340N0(str, i3 + 6, deserializationContext);
    }

    /* JADX INFO: renamed from: P0 */
    int m64342P0(String str, int i3, DeserializationContext deserializationContext) {
        return (m64340N0(str, i3, deserializationContext) << 8) + m64340N0(str, i3 + 2, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return new UUID(0L, 0L);
    }
}
