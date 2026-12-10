package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.X1 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9063X1 implements InterfaceC8078Gz {
    public static byte[] A05;
    public static String[] A06 = {"aq4IliIWDDncC3AYch6yko", "K", "7WihoyLotnvTQHZz2idft8ZXTVKY4zx7", "gI1erRXXD147Xe9Gq10kF", "pKYfB4E7PRZj7oqyTjC", "XBwEDGx62tHxzBOzLhjigx6FF1XIbcg4", "Gmgd", "152cUSbY7JMQW"};
    public long A00;
    public Uri A01;
    public RandomAccessFile A02;
    public boolean A03;
    public final InterfaceC8100HL<? super C9063X1> A04;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 111);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Ascii.f52489SI};
    }

    static {
        A01();
    }

    public C9063X1() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HL != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.FileDataSource> */
    public C9063X1(InterfaceC8100HL<? super C9063X1> interfaceC8100HL) {
        this.A04 = interfaceC8100HL;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final Uri A8c() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final long AEE(C8082H3 c8082h3) throws IOException {
        try {
            this.A01 = c8082h3.A04;
            this.A02 = new RandomAccessFile(c8082h3.A04.getPath(), A00(0, 1, 46));
            this.A02.seek(c8082h3.A03);
            this.A00 = c8082h3.A02 == -1 ? this.A02.length() - c8082h3.A03 : c8082h3.A02;
            if (this.A00 >= 0) {
                this.A03 = true;
                if (this.A04 != null) {
                    InterfaceC8100HL<? super C9063X1> interfaceC8100HL = this.A04;
                    if (A06[3].length() == 0) {
                        throw new RuntimeException();
                    }
                    A06[4] = "kaTpwzrFHguK6C5ilEAmkkkNX";
                    interfaceC8100HL.ADs(this, c8082h3);
                }
                return this.A00;
            }
            throw new EOFException();
        } catch (IOException e3) {
            throw new C8085H6(e3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final void close() throws C8085H6 {
        this.A01 = null;
        try {
            try {
                if (this.A02 != null) {
                    this.A02.close();
                }
                this.A02 = null;
                if (this.A03) {
                    this.A03 = false;
                    if (this.A04 != null) {
                        this.A04.ADr(this);
                    }
                }
            } catch (IOException e3) {
                throw new C8085H6(e3);
            }
        } catch (Throwable th) {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                if (this.A04 != null) {
                    this.A04.ADr(this);
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 == 0) {
            return 0;
        }
        if (this.A00 == 0) {
            if (A06[3].length() == 0) {
                throw new RuntimeException();
            }
            A06[3] = "SS1vrryUNPm";
            return -1;
        }
        try {
            int i5 = this.A02.read(bArr, i3, (int) Math.min(this.A00, i4));
            if (i5 > 0) {
                this.A00 -= (long) i5;
                if (this.A04 != null) {
                    this.A04.ABS(this, i5);
                }
            }
            return i5;
        } catch (IOException e3) {
            throw new C8085H6(e3);
        }
    }
}
