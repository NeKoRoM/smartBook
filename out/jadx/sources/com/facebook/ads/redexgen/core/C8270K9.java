package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.K9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8270K9 {
    public static byte[] A07;
    public static String[] A08 = {"gkSyaXwR", "2VU3Nz3voiV1lmdRee4U2QJOpqB0EmXx", "l2PJ1mhNLKomP6h8XAPCJTvwOfm7DNfm", "U14uMoZpedA5MoqMp8wF", "ZGFJtzG5houIZuhA5wVIi53yZAjLLlX2", "TKuU0S0TRmpOZ7a0gUh222TH0KiJMCsX", "Ntgwe7QRVjptK5Vt0gMbvLxTukJluaCr", "4nIPbhAhAn1Dg8Q4wgXTfE5Yoh5xfpBP"};
    public static final ThreadFactoryC8388M6 A09;
    public static final Executor A0A;
    public static final AtomicReference<InterfaceC8274KD> A0B;
    public long A00;
    public InterfaceC8269K8 A01;
    public Map<String, String> A02;
    public final C72212S A03;
    public final C9237Zs A04;
    public final C8271KA A05;
    public final String A06;

    public static String A05(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{112, 115, -101, 113, 106, -101, -97, 106, -32, -15, -17, -21, -19, -25, -16, -19, -23, -14, -8, 3, -10, -23, -11, -7, -23, -9, -8, 3, -19, -24, -126, -84, 89, -117, -121, 115, 89, -62, -61, -108, -70, -67, -64, -64, -108, -26, -39, -41, -39, -35, -22, -39, -40, -39, -6, -85, -47, -12, -9, -9, -85, -16, -3, -3, -6, -3, -85, -18, -6, -17, -16, -85, -26, -80, -2, -24, -85, -80, -2, -33, -35, -26, -35, -22, -31, -37, -57, -66, -51, -48, -56, -53, -60, 10, Ascii.f52493VT, -30, 5, 8, 8, -28, Ascii.f52493VT, Ascii.f52493VT, 7, -35, -33, -36, -29, -42, -47, -46};
    }

    static {
        A0A();
        A09 = new ThreadFactoryC8388M6();
        A0A = Executors.newCachedThreadPool(A09);
        A0B = new AtomicReference<>();
    }

    public C8270K9(C9237Zs c9237Zs) {
        this(c9237Zs, AbstractC72222T.A00(c9237Zs.A01()));
    }

    public C8270K9(C9237Zs c9237Zs, C72212S c72212s) {
        this.A00 = -1L;
        this.A04 = c9237Zs;
        this.A05 = C8271KA.A00();
        this.A06 = AbstractC8275KE.A01(c9237Zs);
        this.A03 = c72212s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C8997Vx A02(long j3, C8267K6 c8267k6) {
        return new C8997Vx(this, c8267k6, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        if (this.A04 == null || !C8762S8.A0A(this.A04)) {
            return;
        }
        C75638F c75638f = new C75638F(A05(8, 5, 102));
        c75638f.A05(1);
        this.A04.A07().AA0(A05(86, 7, 32), AbstractC75628E.A1x, c75638f);
    }

    private void A0B(int i3, String str) {
        String strA05 = A05(37, 16, 59);
        String strA06 = A05(0, 8, 1);
        String strA07 = A05(93, 10, 99);
        AbstractC8255Ju.A05(strA07, strA05, strA06);
        AbstractC8255Ju.A04(strA07, String.format(Locale.US, A05(53, 26, 82), Integer.valueOf(i3), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(C8242Jg c8242Jg) {
        if (this.A01 != null) {
            this.A01.ABs(c8242Jg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(C8242Jg c8242Jg) {
        ExecutorC8379Lx.A00(new C8995Vv(this, c8242Jg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0K(C8994Vu c8994Vu) {
        if (this.A01 != null) {
            this.A01.ADj(c8994Vu);
        } else {
            if (c8994Vu.A00() == null || c8994Vu.A00().A06() == null) {
                return;
            }
            C8303Kh.A00(this.A04).A0D(c8994Vu.A00().A06().toString(), c8994Vu.A00().A0B());
        }
    }

    private void A0L(C8994Vu c8994Vu) {
        InterfaceC75377p syncModule;
        ExecutorC8379Lx.A00(new C8996Vw(this, c8994Vu));
        if (C8187Im.A2R(this.A04) && (syncModule = this.A04.A05()) != null) {
            syncModule.A68();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(String str, long j3, C8267K6 c8267k6) {
        String str2;
        try {
            try {
                C8273KC c8273kcA06 = this.A05.A06(this.A04, str, j3);
                C75808W c75808wA00 = c8273kcA06.A00();
                if (c75808wA00 != null) {
                    C8187Im.A0T(this.A04).A2t(c75808wA00.A0A());
                    if (C8187Im.A0u(this.A04) && c75808wA00.A08() != null) {
                        AbstractC75898g.A04(this.A04.A01(), c75808wA00.A08());
                    }
                    if (C8187Im.A0v(this.A04) && c75808wA00.A0D() != null) {
                        AbstractC75898g.A05(this.A04.A01(), c75808wA00.A0D());
                    }
                    this.A04.A07().AAl();
                    this.A03.A0N(c75808wA00.A07());
                    AbstractC8266K5.A05(c75808wA00.A05().A0B(), c8267k6);
                    C8399MH.A01(this.A04, A0A, c75808wA00);
                    C75638F c75638f = new C75638F(A05(30, 7, 0) + C8346LQ.A02());
                    c75638f.A06(1);
                    c75638f.A0A(false);
                    this.A04.A07().AAa(A05(79, 7, 63), AbstractC75628E.A1W, c75638f);
                }
                switch (c8273kcA06.A01()) {
                    case A02:
                        C8994Vu c8994Vu = (C8994Vu) c8273kcA06;
                        if (c75808wA00 != null) {
                            if (c75808wA00.A05().A0E()) {
                                AbstractC8266K5.A07(str, c8267k6);
                            }
                            if (this.A02 != null) {
                                str2 = this.A02.get(A05(13, 17, 107));
                            } else {
                                str2 = null;
                            }
                            if (!TextUtils.isEmpty(c8273kcA06.A02()) && !TextUtils.isEmpty(str2)) {
                                this.A04.A02().AFp(this.A04, str2, c8273kcA06.A02());
                            }
                        }
                        this.A04.A0E().A3I(C8376Lu.A01(this.A00));
                        A0L(c8994Vu);
                        break;
                    case A03:
                        C8993Vt c8993Vt = (C8993Vt) c8273kcA06;
                        String strA04 = c8993Vt.A04();
                        AdErrorType adErrorTypeAdErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(c8993Vt.A03(), AdErrorType.ERROR_MESSAGE);
                        A0B(c8993Vt.A03(), strA04);
                        if (strA04 == null) {
                            strA04 = str;
                        }
                        this.A04.A0E().A3H(C8376Lu.A01(this.A00), adErrorTypeAdErrorTypeFromCode.getErrorCode(), strA04, adErrorTypeAdErrorTypeFromCode.isPublicError());
                        A0D(C8242Jg.A01(adErrorTypeAdErrorTypeFromCode, strA04));
                        break;
                    default:
                        AdErrorType adErrorType = AdErrorType.UNKNOWN_RESPONSE;
                        this.A04.A0E().A3H(C8376Lu.A01(this.A00), adErrorType.getErrorCode(), str, adErrorType.isPublicError());
                        A0D(C8242Jg.A01(adErrorType, str));
                        break;
                }
            } catch (Exception e3) {
                e = e3;
                String message = e.getMessage();
                AdErrorType adErrorType2 = AdErrorType.PARSER_FAILURE;
                this.A04.A0E().A3H(C8376Lu.A01(this.A00), adErrorType2.getErrorCode(), message, adErrorType2.isPublicError());
                A0D(C8242Jg.A01(adErrorType2, message));
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0N(String str, long j3, C8267K6 c8267k6) {
        A0A.execute(new C8998Vy(this, str, j3, c8267k6));
    }

    private boolean A0O(C8267K6 c8267k6) {
        String string = c8267k6.A06().toString();
        if (C8303Kh.A00(this.A04).A0F(string)) {
            return false;
        }
        int iA0A = C8303Kh.A00(this.A04).A0A(string);
        int storedAdsCount = C8187Im.A0H(this.A04);
        int iA09 = C8303Kh.A00(this.A04).A09(string);
        if (iA0A >= storedAdsCount || iA0A > iA09) {
            C8303Kh c8303KhA00 = C8303Kh.A00(this.A04);
            String type = c8267k6.A06().toString();
            Pair<String, String> pairA0B = c8303KhA00.A0B(type);
            if (pairA0B != null) {
                Object obj = pairA0B.second;
                String[] strArr = A08;
                String str = strArr[1];
                String str2 = strArr[4];
                int storedAdsCount2 = str.charAt(27);
                if (storedAdsCount2 == str2.charAt(27)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A08;
                strArr2[5] = "wxWvHA1chxzz72CPhzVDSI5kTKVxH7gh";
                strArr2[2] = "qa9WwGn6xu1bvFfukLGFlV7cMdAOaohF";
                if (obj != null && pairA0B.first != null) {
                    A0N(pairA0B.second.toString(), 0L, c8267k6);
                    return true;
                }
            }
        }
        return false;
    }

    public final void A0P(C8267K6 c8267k6) {
        this.A00 = System.currentTimeMillis();
        C75718N.A0B(this.A04);
        A0B.get();
        if (0 != 0) {
            throw new NullPointerException(A05(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, 7, 52));
        }
        if (C8187Im.A02(this.A04) > 0 && A0O(c8267k6)) {
            return;
        }
        if (AbstractC8266K5.A08(c8267k6)) {
            ExecutorC8390M8.A06.execute(new C9000W0(this));
            String strA02 = AbstractC8266K5.A02(c8267k6);
            if (strA02 != null) {
                this.A04.A0E().AHL();
                A0N(strA02, 0L, c8267k6);
                return;
            } else {
                AdErrorType error = AdErrorType.LOAD_TOO_FREQUENTLY;
                this.A04.A0E().A3H(C8376Lu.A01(this.A00), error.getErrorCode(), error.getDefaultErrorMessage(), error.isPublicError());
                A0D(C8242Jg.A01(error, null));
                return;
            }
        }
        A0A.execute(new C8999Vz(this, c8267k6));
    }

    public final void A0Q(InterfaceC8269K8 interfaceC8269K8) {
        this.A01 = interfaceC8269K8;
    }
}
