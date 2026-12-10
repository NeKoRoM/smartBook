package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.api.AudienceNetworkRemoteServiceApi;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.J2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HandlerC8203J2 extends Handler {
    public static byte[] A03;
    public static String[] A04 = {"4udqyVbWZXJvSc0AlbflTWwfFOYrDaDf", "2YLZ8zu95yTf3T209", "2VJPb0Yp69Qd6undQokFBSWI7sS3NGkE", "Nq0QHebF7aCImjCS8", "WfWu3jj6ZslW8HMUv7JinXygwhejXyBb", "C4PEiJW5iwJTin2vYgbWRkUl1o", "sWvNSKALPWxj", "lJrPEKSWvzui7DJNo"};
    public static final String A05;
    public final Context A00;
    public final AudienceNetworkRemoteServiceApi.MessageHandler A01;
    public final C9037Wb A02;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 102);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        byte[] bArr = {-8, -16, -13, -6, -16, -14, -66, -53, -53, -56, -37, -59, -49, -37, -62, -47, -54, -54, -63, -56, -37, -56, -53, -61, -61, -63, -64, -13, -12, -14, -1, -31, -28, -1, -23, -28, -1, -21, -27, -7, 17, Ascii.DC2, Ascii.DLE, Ascii.f52484GS, 17, 3, Ascii.DLE, Ascii.DC4, 7, 1, 3, Ascii.f52484GS, 3, Ascii.SYN, Ascii.DC2, Ascii.DLE, -1, 17, -48, -47, -49, -36, -48, -62, -49, -45, -58, -64, -62, -36, -48, -63, -56, -36, -45, -62, -49, -48, -58, -52, -53};
        if (A04[5].length() == 23) {
            throw new RuntimeException();
        }
        A04[5] = "AJ3";
        A03 = bArr;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        PackageManager packageManager;
        if (AbstractC8286KQ.A02(this)) {
        }
        try {
            if (this.A01 == null || !this.A01.handleMessage(message)) {
                Messenger messenger = message.replyTo;
                if (message.what == 1) {
                    if (messenger != null) {
                        C9037Wb.A00().A07(2, null, A00(), messenger);
                        return;
                    }
                    return;
                }
                String string = message.getData().getString(A03(27, 13, 58));
                if (string == null) {
                    return;
                }
                C9237Zs c9237ZsA05 = C74135b.A05(this.A00, string);
                c9237ZsA05.A0E().AGR(message.getData().getBoolean(A03(6, 21, 22), false));
                String nameForUid = null;
                if (Build.VERSION.SDK_INT >= 21 && (packageManager = this.A00.getPackageManager()) != null) {
                    nameForUid = packageManager.getNameForUid(message.sendingUid);
                }
                if (nameForUid == null) {
                    if (messenger != null) {
                        C9037Wb.A00().A07(20, string, null, messenger);
                    }
                    c9237ZsA05.A0E().AFD();
                    return;
                }
                switch (message.what) {
                    case 1010:
                        if (messenger != null) {
                            C8200Iz c8200IzA04 = C9037Wb.A00().A04(string);
                            if (c8200IzA04 == null) {
                                c8200IzA04 = C9037Wb.A00().A05(string, messenger, nameForUid);
                            }
                            C9337bX c9337bXA04 = AbstractC72122J.A04(c9237ZsA05, message.getData(), nameForUid);
                            if (c8200IzA04.A00 == null) {
                                c8200IzA04.A00 = A01(c9337bXA04, string);
                            } else if (c8200IzA04.A00 instanceof C9341bb) {
                                ((C9341bb) c8200IzA04.A00).A0G(c9337bXA04.A0B(), c9337bXA04.A07());
                            }
                            C9037Wb.A00().A07(1011, string, A00(), messenger);
                            break;
                        }
                        break;
                    case 1012:
                    case 2002:
                        C9037Wb.A00().A08(string);
                        break;
                    case 2000:
                        if (messenger != null) {
                            C8200Iz c8200IzA05 = C9037Wb.A00().A04(string);
                            if (c8200IzA05 == null) {
                                c8200IzA05 = C9037Wb.A00().A05(string, messenger, nameForUid);
                            }
                            C9328bO c9328bOA05 = AbstractC72122J.A05(c9237ZsA05, message.getData(), nameForUid);
                            if (c8200IzA05.A00 == null) {
                                c8200IzA05.A00 = A02(c9328bOA05, string);
                            } else if (c8200IzA05.A00 instanceof C9338bY) {
                                ((C9338bY) c8200IzA05.A00).A0J(c9328bOA05.A05, c9328bOA05.A02, c9328bOA05.A08);
                            }
                            C9037Wb.A00().A07(2001, string, A00(), messenger);
                            break;
                        }
                        break;
                    case 2003:
                        InterfaceC719522 interfaceC719522A03 = C9037Wb.A00().A03(string);
                        if (interfaceC719522A03 instanceof C9338bY) {
                            RewardData rewardDataA01 = AbstractC72132K.A01(message.getData());
                            C9338bY c9338bY = (C9338bY) interfaceC719522A03;
                            if (rewardDataA01 != null) {
                                c9338bY.A0I(rewardDataA01);
                            }
                        }
                        break;
                    default:
                        break;
                }
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }

    static {
        A04();
        A05 = HandlerC8203J2.class.getSimpleName();
    }

    public HandlerC8203J2(Context context, AudienceNetworkRemoteServiceApi.MessageHandler messageHandler) {
        super(Looper.getMainLooper());
        this.A00 = context;
        this.A02 = C9037Wb.A00();
        this.A01 = messageHandler;
    }

    public static Bundle A00() {
        Bundle bundle = new Bundle();
        bundle.putString(A03(58, 23, 23), A03(0, 6, 92));
        bundle.putString(A03(40, 18, 88), new JSONObject().toString());
        return bundle;
    }

    private C9341bb A01(C9337bX c9337bX, String str) {
        C9341bb c9341bb = new C9341bb(c9337bX, this.A02, str);
        c9341bb.A0G(c9337bX.A0B(), c9337bX.A07());
        return c9341bb;
    }

    private C9338bY A02(C9328bO c9328bO, String str) {
        C9338bY c9338bY = new C9338bY(c9328bO, this.A02, str);
        c9338bY.A0J(c9328bO.A05, c9328bO.A02, c9328bO.A08);
        return c9338bY;
    }
}
