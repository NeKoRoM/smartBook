package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.android.gms.drive.MetadataChangeSet;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bi */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9348bi implements InterfaceC72112I {
    public static byte[] A06;
    public final InterfaceC719320 A00;
    public final HandlerC720027 A01;
    public final C9237Zs A02;
    public final Handler A03;
    public final String A04;
    public final InterfaceC72052C A05;

    static {
        A02();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A06 = new byte[]{-104, -85, -92, -102, -94, -101, -75, -101, -82, -86, -88, -105, -87, -75, -95, -101, -81, -25, -20, -14, -3, -29, -16, -16, -19, -16, -3, -31, -19, -30, -29, -3, -23, -29, -9, -6, -5, -7, 6, -24, -21, 6, -16, -21, 6, -14, -20, 0, Ascii.NAK, Ascii.SYN, Ascii.DC4, 33, 7, Ascii.DC4, Ascii.DC4, 17, Ascii.DC4, 33, Ascii.f52489SI, 7, Ascii.NAK, Ascii.NAK, 3, 9, 7, 33, Ascii.f52480CR, 7, Ascii.ESC};
    }

    public abstract void A08();

    public abstract void A09();

    public AbstractC9348bi(C9237Zs c9237Zs, String str, InterfaceC72062D interfaceC72062D) {
        this.A02 = c9237Zs;
        this.A04 = str;
        DynamicLoaderFactory.makeLoader(this.A02).getInitApi().onAdLoadInvoked(this.A02);
        this.A00 = new C9351bl(c9237Zs, this);
        this.A01 = new HandlerC720027(c9237Zs, this);
        this.A03 = new Handler(Looper.getMainLooper());
        this.A05 = interfaceC72062D.A52(this.A00, this, this.A01);
    }

    public final InterfaceC719320 A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A04;
    }

    public final void A05() {
        if (this.A01.A01) {
            this.A02.A0E().AFI();
            A06();
        } else {
            this.A02.A0E().AFA();
            this.A01.A02 = true;
            this.A01.A0E(AbstractC8190Ip.A02.get());
        }
    }

    public final void A06() {
        this.A02.A0E().AFN();
        if (!this.A01.A0F(this.A05.A7h(), this.A05.A50(this.A04))) {
            A09();
            this.A02.A0E().AFG();
        }
    }

    public final void A07() {
        if (!C8187Im.A0r(this.A02)) {
            return;
        }
        ExecutorC8379Lx.A00(new C9349bj(this));
    }

    public final void A0A(int i3) {
        this.A01.A0D(this.A02, i3);
    }

    public final void A0B(int i3, AdErrorType adErrorType, String str) {
        Bundle bundle = new Bundle();
        String strA01 = A01(48, 21, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
        if (str != null) {
            bundle.putString(strA01, str);
        } else {
            bundle.putString(strA01, adErrorType.getDefaultErrorMessage());
        }
        bundle.putInt(A01(17, 18, 88), adErrorType.getErrorCode());
        ACk(i3, this.A04, bundle);
    }

    public final void A0C(Message message) {
        this.A05.A8u(message);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72112I
    public final void ACk(int i3, String str, Bundle bundle) {
        Message messageObtain = Message.obtain((Handler) null, i3);
        messageObtain.getData().putString(A01(35, 13, 97), str);
        if (bundle != null) {
            messageObtain.getData().putBundle(A01(0, 17, 16), bundle);
        }
        Runnable callbackApiRunnable = new C9350bk(this, messageObtain);
        this.A03.post(callbackApiRunnable);
    }
}
