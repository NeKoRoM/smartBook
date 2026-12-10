package com.facebook.ads.internal.exoplayer2.thirdparty.offline;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.redexgen.core.C7916E4;
import com.facebook.ads.redexgen.core.C7929EQ;
import com.facebook.ads.redexgen.core.InterfaceC7928EP;
import com.json.InterfaceC13347c3;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class DownloadAction {
    public static byte[] A05;
    public final int A00;
    public final Uri A01;
    public final String A02;
    public final boolean A03;
    public final byte[] A04;

    static {
        A02();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 26);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{81, 93, 34, 3, 76, 8, 9, Ascii.f52492US, 9, Ascii.f52488RS, 5, Ascii.f52480CR, 0, 5, Ascii.SYN, 9, Ascii.f52488RS, 76, 10, 3, Ascii.f52481EM, 2, 8, 76, 10, 3, Ascii.f52488RS, 86};
    }

    public abstract InterfaceC7928EP A07(C7929EQ c7929eq);

    public abstract void A08(DataOutputStream dataOutputStream) throws IOException;

    public abstract boolean A09(DownloadAction downloadAction);

    public static abstract class Deserializer {
        public final int A00;
        public final String A01;

        public abstract DownloadAction A01(int i3, DataInputStream dataInputStream) throws IOException;

        public Deserializer(String str, int i3) {
            this.A01 = str;
            this.A00 = i3;
        }
    }

    public DownloadAction(String str, int i3, Uri uri, boolean z2, byte[] bArr) {
        this.A02 = str;
        this.A00 = i3;
        this.A01 = uri;
        this.A03 = z2;
        this.A04 = bArr == null ? new byte[0] : bArr;
    }

    public static DownloadAction A00(Deserializer[] deserializerArr, InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        String utf = dataInputStream.readUTF();
        int i3 = dataInputStream.readInt();
        for (Deserializer deserializer : deserializerArr) {
            if (utf.equals(deserializer.A01) && deserializer.A00 >= i3) {
                return deserializer.A01(i3, dataInputStream);
            }
        }
        String type = A01(2, 26, 118) + utf + A01(0, 2, InterfaceC13347c3.d.b.f99513d) + i3;
        throw new C7916E4(type);
    }

    public static void A03(DownloadAction downloadAction, OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeUTF(downloadAction.A02);
        dataOutputStream.writeInt(downloadAction.A00);
        downloadAction.A08(dataOutputStream);
        dataOutputStream.flush();
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DownloadAction downloadAction = (DownloadAction) obj;
        return this.A02.equals(downloadAction.A02) && this.A00 == downloadAction.A00 && this.A01.equals(downloadAction.A01) && this.A03 == downloadAction.A03 && Arrays.equals(this.A04, downloadAction.A04);
    }

    public int hashCode() {
        return (((this.A01.hashCode() * 31) + (this.A03 ? 1 : 0)) * 31) + Arrays.hashCode(this.A04);
    }
}
