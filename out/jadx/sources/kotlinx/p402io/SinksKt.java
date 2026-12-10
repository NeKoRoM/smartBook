package kotlinx.p402io;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, m150671d2 = {"", "a", "[B", "HEX_DIGIT_BYTES", "kotlinx-io-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SinksKt {

    /* JADX INFO: renamed from: a */
    private static final byte[] f182522a;

    static {
        byte[] bArr = new byte[16];
        int i3 = 0;
        while (i3 < 16) {
            bArr[i3] = (byte) ((i3 < 10 ? 48 : 87) + i3);
            i3++;
        }
        f182522a = bArr;
    }
}
