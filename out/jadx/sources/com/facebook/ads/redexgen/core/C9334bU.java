package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bU */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9334bU implements InterfaceC72052C {
    public static byte[] A05;
    public static String[] A06 = {"41kFMkgYcMqjBdEAHWyZzQ9Q1YQDMkZo", "a1qrqbdzoLKte5dp2TdqsHV2Btmo8HIO", "VlRnhGghZyM7Xz", "WVmrs7jRPAo6ieNv", "abQhu9SgesOIRxLkCU6L7yAdrfeNFYXV", "iVqBhi5IkesALAcr", "e6wMTa30i0R6i9", "GTVyj1NjpD4uWxM1mBTnBnh1LH0X6W6g"};
    public final AbstractC9348bi A00;
    public final InterfaceC719320 A01;
    public final C9337bX A02;
    public final HandlerC720027 A03;
    public final C9237Zs A04;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{110, 75, Ascii.f52489SI, 64, 77, 69, 74, 76, 91, Ascii.f52489SI, 70, 92, Ascii.f52489SI, 65, 90, 67, 67, 9, Ascii.f52488RS, 5, Ascii.f52489SI, 7, Ascii.f52490SO, Ascii.DC4, Ascii.f52490SO, 19, Ascii.f52492US, Ascii.f52481EM, 10, Ascii.CAN, Ascii.DC4, 0, Ascii.f52490SO, Ascii.DC2, 47, 43, 40, Ascii.f52483FS, Ascii.f52480CR, 0, Ascii.f52482FF, 7, 10, Ascii.f52482FF, 39, Ascii.f52482FF, Ascii.f52484GS, Ascii.f52488RS, 6, Ascii.ESC, 2, 87, 80, 74, 65, 91, 76, 76, 81, 76, 65, 93, 81, 90, 91, 65, 85, 91, 71, Ascii.f52490SO, Ascii.f52480CR, Ascii.f52482FF, 5, Ascii.f52484GS, Ascii.f52493VT, Ascii.f52482FF, Ascii.DC4, 3, Ascii.f52490SO, Ascii.f52493VT, 6, 3, Ascii.SYN, Ascii.f52493VT, Ascii.f52480CR, Ascii.f52482FF, Ascii.f52484GS, Ascii.SYN, Ascii.f52493VT, Ascii.f52489SI, 7, Ascii.f52484GS, 9, 7, Ascii.ESC, 39, Ascii.f52489SI, Ascii.f52481EM, Ascii.f52481EM, Ascii.f52493VT, Ascii.f52480CR, Ascii.f52489SI, 80, 74, 118, 82, 72, 72, 82, 85, 92, Ascii.ESC, 89, 78, 85, 95, 87, 94, Ascii.ESC, 93, 84, 73, Ascii.ESC, 86, 94, 72, 72, 90, 92, 94, Ascii.NAK, 35, 36, 34, 47, 53, 34, 34, Utf8.REPLACEMENT_BYTE, 34, 47, 61, 53, 35, 35, 49, 55, 53, 47, 59, 53, 41, 72, 89, 64};
    }

    static {
        A01();
    }

    public C9334bU(C9237Zs c9237Zs, C9337bX c9337bX, InterfaceC719320 interfaceC719320, AbstractC9348bi abstractC9348bi, HandlerC720027 handlerC720027) {
        this.A04 = c9237Zs;
        this.A02 = c9337bX;
        this.A01 = interfaceC719320;
        this.A00 = abstractC9348bi;
        this.A03 = handlerC720027;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72052C
    public final Bundle A50(String str) {
        return AbstractC72122J.A02(str, this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72052C
    public final void A5S() {
        this.A03.A0F(1012, null);
        this.A03.A0C();
        this.A02.A0D(null);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72052C
    public final int A7h() {
        return 1010;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x00db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0111  */
    /* JADX WARN: Code duplicated, block: B:34:0x0125  */
    /* JADX WARN: Code duplicated, block: B:35:0x0128 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0129  */
    /* JADX WARN: Code duplicated, block: B:39:0x0139  */
    /* JADX WARN: Code duplicated, block: B:40:0x0143  */
    /* JADX WARN: Code duplicated, block: B:42:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.ads.redexgen.core.InterfaceC72052C
    public final void A8u(Message message) {
        int i3;
        String[] strArr;
        InterstitialAd interstitialAdA6E = this.A02.A6E();
        String strA00 = A00(152, 3, 89);
        if (interstitialAdA6E == null) {
            this.A04.A07().AA0(strA00, AbstractC75628E.A0K, new C75638F(A00(0, 17, 95)));
            return;
        }
        int i4 = message.what;
        String strA01 = A00(95, 9, 26);
        String strA02 = A00(104, 27, 75);
        String strA03 = A00(17, 17, 59);
        switch (i4) {
            case 10:
            case 1023:
                Bundle bundle = message.getData().getBundle(strA03);
                if (bundle != null) {
                    int i5 = bundle.getInt(A00(51, 18, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS));
                    String string = bundle.getString(A00(131, 21, 0));
                    AdError adError = new AdError(i5, string);
                    this.A01.AGQ(adError);
                    if (this.A02.A6I() != null) {
                        this.A02.A6I().onError(interstitialAdA6E, adError);
                    } else {
                        Log.e(A00(34, 17, 25), string);
                    }
                } else {
                    this.A01.AGM(EnumC71921z.A04);
                    this.A04.A07().AA0(strA00, AbstractC75628E.A0V, new C75638F(strA02, strA01 + message));
                }
                this.A02.A0D(null);
                return;
            case 1020:
                this.A01.AGV();
                Bundle bundle2 = message.getData().getBundle(strA03);
                if (bundle2 != null) {
                    this.A02.A0C(bundle2.getLong(A00(69, 26, 50)));
                } else {
                    this.A04.A07().AA0(strA00, AbstractC75628E.A0V, new C75638F(strA02, strA01 + message));
                }
                this.A02.A0D(null);
                break;
            case 1022:
                this.A01.AGf();
                break;
        }
        if (this.A02.A6I() == null) {
            return;
        }
        int i6 = message.what;
        String[] strArr2 = A06;
        if (strArr2[4].charAt(13) == strArr2[7].charAt(13)) {
            String[] strArr3 = A06;
            strArr3[1] = "311XYum1gU07qORRQ11S6l3eVKorNtDz";
            strArr3[0] = "91xN7y0ETPjwD6LsGrgnzhnoOTtOTKl3";
            switch (i6) {
                case 1020:
                    this.A02.A6I().onAdLoaded(interstitialAdA6E);
                    return;
                case 1021:
                    this.A02.A6I().onInterstitialDisplayed(interstitialAdA6E);
                    return;
                case 1022:
                    this.A02.A6I().onInterstitialDismissed(interstitialAdA6E);
                    return;
                case 1023:
                default:
                    if (this.A02.A04() == null) {
                        return;
                    }
                    i3 = message.what;
                    strArr = A06;
                    if (strArr[5].length() != strArr[3].length()) {
                        switch (i3) {
                            case 3000:
                                this.A02.A04().onRewardedAdCompleted();
                                return;
                            case 3001:
                                this.A02.A04().onRewardedAdServerSucceeded();
                                return;
                            case 3002:
                                this.A02.A04().onRewardedAdServerFailed();
                                return;
                            default:
                                return;
                        }
                    }
                    String[] strArr4 = A06;
                    strArr4[4] = "s5jamizIFVbotxZqKkKlcngcWbLxgQvF";
                    strArr4[7] = "aiBjTIjz8RGRWx4VpHoYFj9LDTOMQV9R";
                    switch (i3) {
                        case 3000:
                            this.A02.A04().onRewardedAdCompleted();
                            return;
                        case 3001:
                            this.A02.A04().onRewardedAdServerSucceeded();
                            return;
                        case 3002:
                            this.A02.A04().onRewardedAdServerFailed();
                            return;
                        default:
                            return;
                    }
                case 1024:
                    this.A02.A6I().onAdClicked(interstitialAdA6E);
                    return;
                case IronSourceError.ERROR_LOAD_FAILED_TIMEOUT /* 1025 */:
                    this.A02.A6I().onLoggingImpression(interstitialAdA6E);
                    return;
                case IronSourceError.ERROR_RV_LOAD_DURING_LOAD /* 1026 */:
                    boolean z2 = this.A02.A6I() instanceof InterstitialAdExtendedListener;
                    String[] strArr5 = A06;
                    if (strArr5[2].length() == strArr5[6].length()) {
                        String[] strArr6 = A06;
                        strArr6[2] = "qw7ApZ7ipfHbwj";
                        strArr6[6] = "LJsV5SavG50yIX";
                        if (z2) {
                            ((InterstitialAdExtendedListener) this.A02.A6I()).onInterstitialActivityDestroyed();
                        }
                        if (this.A02.A04() == null) {
                            return;
                        }
                        i3 = message.what;
                        strArr = A06;
                        if (strArr[5].length() != strArr[3].length()) {
                            switch (i3) {
                                case 3000:
                                    this.A02.A04().onRewardedAdCompleted();
                                    return;
                                case 3001:
                                    this.A02.A04().onRewardedAdServerSucceeded();
                                    return;
                                case 3002:
                                    this.A02.A04().onRewardedAdServerFailed();
                                    return;
                                default:
                                    return;
                            }
                        }
                        String[] strArr7 = A06;
                        strArr7[4] = "s5jamizIFVbotxZqKkKlcngcWbLxgQvF";
                        strArr7[7] = "aiBjTIjz8RGRWx4VpHoYFj9LDTOMQV9R";
                        switch (i3) {
                            case 3000:
                                this.A02.A04().onRewardedAdCompleted();
                                return;
                            case 3001:
                                this.A02.A04().onRewardedAdServerSucceeded();
                                return;
                            case 3002:
                                this.A02.A04().onRewardedAdServerFailed();
                                return;
                            default:
                                return;
                        }
                    }
                    break;
            }
        }
        throw new RuntimeException();
    }
}
