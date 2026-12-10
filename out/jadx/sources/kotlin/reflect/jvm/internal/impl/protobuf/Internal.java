package kotlin.reflect.jvm.internal.impl.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class Internal {

    /* JADX INFO: renamed from: a */
    public static final byte[] f178942a;

    /* JADX INFO: renamed from: b */
    public static final ByteBuffer f178943b;

    /* JADX INFO: loaded from: classes9.dex */
    public interface EnumLite {
        int getNumber();
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface EnumLiteMap<T extends EnumLite> {
        EnumLite findValueByNumber(int i3);
    }

    static {
        byte[] bArr = new byte[0];
        f178942a = bArr;
        f178943b = ByteBuffer.wrap(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m155946a(byte[] bArr) {
        return Utf8.m156029e(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static String m155947b(byte[] bArr) {
        try {
            return new String(bArr, C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException("UTF-8 not supported?", e3);
        }
    }
}
