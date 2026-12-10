package androidx.media3.extractor;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class Ac4Util {

    /* JADX INFO: renamed from: a */
    private static final int[] f43940a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, CommonGatewayClient.CODE_400, CommonGatewayClient.CODE_400, C13781a.f101803n};

    /* JADX INFO: loaded from: classes12.dex */
    public static final class SyncFrameInfo {

        /* JADX INFO: renamed from: a */
        public final int f43941a;

        /* JADX INFO: renamed from: b */
        public final int f43942b;

        /* JADX INFO: renamed from: c */
        public final int f43943c;

        /* JADX INFO: renamed from: d */
        public final int f43944d;

        /* JADX INFO: renamed from: e */
        public final int f43945e;

        private SyncFrameInfo(int i3, int i4, int i5, int i6, int i7) {
            this.f43941a = i3;
            this.f43943c = i4;
            this.f43942b = i5;
            this.f43944d = i6;
            this.f43945e = i7;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37175a(int i3, ParsableByteArray parsableByteArray) {
        parsableByteArray.m32848Q(7);
        byte[] bArrM32857e = parsableByteArray.m32857e();
        bArrM32857e[0] = -84;
        bArrM32857e[1] = 64;
        bArrM32857e[2] = -1;
        bArrM32857e[3] = -1;
        bArrM32857e[4] = (byte) ((i3 >> 16) & 255);
        bArrM32857e[5] = (byte) ((i3 >> 8) & 255);
        bArrM32857e[6] = (byte) (i3 & 255);
    }

    /* JADX INFO: renamed from: b */
    public static Format m37176b(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        parsableByteArray.m32853V(1);
        return new Format.Builder().m31897W(str).m31909i0("audio/ac4").m31885K(2).m31910j0(((parsableByteArray.m32839H() & 32) >> 5) == 1 ? 48000 : 44100).m31891Q(drmInitData).m31900Z(str2).m31882H();
    }

    /* JADX INFO: renamed from: c */
    public static int m37177c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return m37178d(new ParsableBitArray(bArr)).f43945e;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX INFO: renamed from: d */
    public static SyncFrameInfo m37178d(ParsableBitArray parsableBitArray) {
        int i3;
        int i4;
        int iM32816h = parsableBitArray.m32816h(16);
        int iM32816h2 = parsableBitArray.m32816h(16);
        if (iM32816h2 == 65535) {
            iM32816h2 = parsableBitArray.m32816h(24);
            i3 = 7;
        } else {
            i3 = 4;
        }
        int i5 = iM32816h2 + i3;
        if (iM32816h == 44097) {
            i5 += 2;
        }
        int i6 = i5;
        int iM32816h3 = parsableBitArray.m32816h(2);
        if (iM32816h3 == 3) {
            iM32816h3 += m37180f(parsableBitArray, 2);
        }
        int i7 = iM32816h3;
        int iM32816h4 = parsableBitArray.m32816h(10);
        if (parsableBitArray.m32815g() && parsableBitArray.m32816h(3) > 0) {
            parsableBitArray.m32826r(2);
        }
        int i8 = parsableBitArray.m32815g() ? 48000 : 44100;
        int iM32816h5 = parsableBitArray.m32816h(4);
        if (i8 == 44100 && iM32816h5 == 13) {
            i4 = f43940a[iM32816h5];
        } else if (i8 == 48000) {
            int[] iArr = f43940a;
            if (iM32816h5 < iArr.length) {
                int i9 = iArr[iM32816h5];
                int i10 = iM32816h4 % 5;
                if (i10 == 1) {
                    if (iM32816h5 != 3 || iM32816h5 == 8) {
                        i9++;
                    }
                } else if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4 && (iM32816h5 == 3 || iM32816h5 == 8 || iM32816h5 == 11)) {
                            i9++;
                        }
                    } else if (iM32816h5 != 3) {
                        i9++;
                    } else {
                        i9++;
                    }
                } else if (iM32816h5 == 8 || iM32816h5 == 11) {
                    i9++;
                }
                i4 = i9;
            } else {
                i4 = 0;
            }
        } else {
            i4 = 0;
        }
        return new SyncFrameInfo(i7, 2, i8, i6, i4);
    }

    /* JADX INFO: renamed from: e */
    public static int m37179e(byte[] bArr, int i3) {
        int i4 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i5 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i5 == 65535) {
            i5 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i4 = 4;
        }
        if (i3 == 44097) {
            i4 += 2;
        }
        return i5 + i4;
    }

    /* JADX INFO: renamed from: f */
    private static int m37180f(ParsableBitArray parsableBitArray, int i3) {
        int i4 = 0;
        while (true) {
            int iM32816h = i4 + parsableBitArray.m32816h(i3);
            if (!parsableBitArray.m32815g()) {
                return iM32816h;
            }
            i4 = (iM32816h + 1) << i3;
        }
    }
}
