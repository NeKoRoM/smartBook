package androidx.media3.common.util;

import android.util.Pair;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class CodecSpecificDataUtil {

    /* JADX INFO: renamed from: a */
    private static final byte[] f39841a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    private static final String[] f39842b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: a */
    public static String m32671a(int i3, int i4, int i5) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* JADX INFO: renamed from: b */
    public static List m32672b(boolean z2) {
        return Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
    }

    /* JADX INFO: renamed from: c */
    public static String m32673c(int i3, boolean z2, int i4, int i5, int[] iArr, int i6) {
        StringBuilder sb = new StringBuilder(Util.m32927C("hvc1.%s%d.%X.%c%d", f39842b[i3], Integer.valueOf(i4), Integer.valueOf(i5), Character.valueOf(z2 ? 'H' : 'L'), Integer.valueOf(i6)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i7 = 0; i7 < length; i7++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i7])));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m32674d(byte[] bArr, int i3, int i4) {
        byte[] bArr2 = f39841a;
        byte[] bArr3 = new byte[bArr2.length + i4];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i3, bArr3, bArr2.length, i4);
        return bArr3;
    }

    /* JADX INFO: renamed from: e */
    public static Pair m32675e(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        parsableByteArray.m32852U(9);
        int iM32839H = parsableByteArray.m32839H();
        parsableByteArray.m32852U(20);
        return Pair.create(Integer.valueOf(parsableByteArray.m32843L()), Integer.valueOf(iM32839H));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m32676f(List list) {
        return list.size() == 1 && ((byte[]) list.get(0)).length == 1 && ((byte[]) list.get(0))[0] == 1;
    }
}
