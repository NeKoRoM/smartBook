package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.RW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8724RW {
    public static C8724RW A09;
    public static byte[] A0A;
    public static final DownloadAction.Deserializer[] A0B;
    public C7927EL A00;
    public InterfaceC8104HP A01;
    public File A02;
    public boolean A03;
    public final C9236Zr A06;
    public final Handler A04 = new Handler(Looper.getMainLooper());
    public final SparseArray<C8722RU> A05 = new SparseArray<>();
    public final Runnable A08 = new RunnableC8721RT(this);
    public final InterfaceC7922EE A07 = new C8368Lm(this);

    public static String A07(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 5);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A0A = new byte[]{Ascii.f52493VT, 105, 82, 95, 78, 88, 17, Ascii.f52493VT, 55, 117, 110, 99, 114, 100, 55, Ascii.f52492US, 52, 44, 53, 55, 52, 58, Utf8.REPLACEMENT_BYTE, 62, Utf8.REPLACEMENT_BYTE, 117, 123, 8, 47, 58, 47, 62, 97, 123, 70, 113, 113, 108, 113, 45, 35, 80, 119, 98, 119, 102, 57, 35, 85, 96, 114, 106, 72, 77, 71, 94, 4, 72, 74, 93, 64, 70, 71, 90, 60, 57, 51, 42, 112, 57, 50, 42, 51, 49, 50, 60, 57, 46, Ascii.SUB, Ascii.f52492US, 8, 89, 91, 89, 82, 95};
    }

    static {
        A0C();
        A0B = new DownloadAction.Deserializer[]{C9101Xd.A02};
    }

    public C8724RW(C9236Zr c9236Zr, C7927EL c7927el) {
        this.A06 = c9236Zr;
        if (c7927el != null) {
            this.A00 = c7927el;
            c7927el.A0R(this.A07);
        }
        A01().A0Q();
    }

    private synchronized C7927EL A01() {
        if (this.A00 == null) {
            this.A00 = new C7927EL(new C7929EQ(A03(), A02()), 10, 5, new File(A06(), A07(52, 12, 44)), A0B);
            this.A00.A0R(this.A07);
        }
        return this.A00;
    }

    private C731641 A02() {
        return new C731641(A07(78, 3, WebSocketProtocol.PAYLOAD_SHORT), null);
    }

    private final synchronized InterfaceC8104HP A03() {
        if (this.A01 == null) {
            this.A01 = new C9047Wl(new File(A06(), A07(64, 14, 88)), new C7826CY(C8187Im.A0R(this.A06)));
        }
        return this.A01;
    }

    public static C9050Wo A04(C9066X4 c9066x4, InterfaceC8104HP interfaceC8104HP) {
        return new C9050Wo(interfaceC8104HP, c9066x4, new C9062X0(), null, 2, null);
    }

    public static synchronized C8724RW A05(C9236Zr c9236Zr) {
        if (A09 == null) {
            A09 = new C8724RW(c9236Zr, null);
        }
        return A09;
    }

    private File A06() {
        if (this.A02 == null) {
            this.A02 = this.A06.getCacheDir();
        }
        return this.A02;
    }

    public static String A08(C9236Zr c9236Zr, Uri uri) {
        try {
            if (!C8187Im.A1m(c9236Zr)) {
                return null;
            }
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
        } catch (URISyntaxException e3) {
            c9236Zr.A07().AA0(A07(81, 5, 63), AbstractC75628E.A0u, new C75638F(e3));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        for (C7926EK c7926ek : A01().A0T()) {
            int taskId = c7926ek.A02;
            C8722RU c8722ru = this.A05.get(taskId);
            if (c8722ru != null) {
                int i3 = c7926ek.A01;
                if (i3 == 2 || c7926ek.A03 > c8722ru.A00) {
                    String str = A07(15, 19, 94) + i3 + A07(0, 8, 46) + c7926ek.A03;
                    c8722ru.A01.ABm(c8722ru.A02);
                    this.A05.remove(taskId);
                } else if (i3 == 4 || i3 == 3) {
                    String str2 = A07(34, 14, 6) + i3;
                    c8722ru.A01.ABu(c7926ek.A05);
                    this.A05.remove(taskId);
                }
            }
            String str3 = A07(48, 4, 4) + taskId + A07(8, 7, 18) + c7926ek.A03;
        }
    }

    private void A0A() {
        if (!this.A03) {
            this.A03 = true;
            this.A04.post(this.A08);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B() {
        this.A04.removeCallbacks(this.A08);
        this.A03 = false;
    }

    public final C9050Wo A0F(Context context) {
        return A04(new C9066X4(context, (InterfaceC8100HL<? super InterfaceC8078Gz>) null, A02()), A03());
    }

    public final void A0G(Uri uri, InterfaceC8723RV interfaceC8723RV, long j3) {
        String strA08 = A08(this.A06, uri);
        if (strA08 == null) {
            strA08 = uri.toString();
        }
        boolean zA0H = A0H(strA08);
        this.A05.put(A01().A0P(new C9101Xd(uri, false, null, strA08)), new C8722RU(interfaceC8723RV, j3, zA0H, null));
        A0A();
    }

    public final boolean A0H(String str) {
        return A03().A6e(str, 0L, 1L) > 0;
    }
}
