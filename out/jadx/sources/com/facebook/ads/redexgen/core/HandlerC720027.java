package com.facebook.ads.redexgen.core;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.27 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HandlerC720027 extends Handler {
    public static byte[] A0A;
    public Messenger A00;
    public boolean A01;
    public boolean A02;
    public final ServiceConnection A03;
    public final Handler A04;
    public final Messenger A05;
    public final AbstractC9348bi A06;
    public final C9237Zs A07;
    public final C9236Zr A08;
    public final AbstractRunnableC8294KY A09;

    static {
        A07();
    }

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 86);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0A = new byte[]{-22, -17, -11, 0, -13, -9, 0, -30, -15, -15, 0, -16, -13, -22, -26, -17, -11, -30, -11, -22, -16, -17, 0, -20, -26, -6, -55, -36, -28, -26, -21, -36, -105, -22, -36, -23, -19, -32, -38, -36, -105, -36, -23, -23, -26, -23, -91, -53, -52, -54, -41, -71, -68, -41, -63, -68, -41, -61, -67, -47, -49, -62, -66, -48, -83, -46, -55, -66};
    }

    public HandlerC720027(C9237Zs c9237Zs, AbstractC9348bi abstractC9348bi) {
        super(Looper.getMainLooper());
        this.A04 = new Handler(Looper.getMainLooper());
        this.A03 = new ServiceConnection() { // from class: com.facebook.ads.redexgen.X.26
            public static String[] A01 = {"5NfIE0YcA1j7k4kI09Qd", "GOyJyQVDSAttzLj2dwW1R", "UEE9UjADaku6tgIVG7TE", "AlbuaripePsmIRlIONJuvTINhX", "hDpBwlS77lkTDgpWlwn57aFtHcNJW0B1", "G5FnfniCDoZltv23hjG8RcIHEgm214hW", "K1Tu", "8SU16w9FmjIzUCDhhEyMBCCw6KqJKOI3"};

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                this.A00.A07.A0E().AFO();
                this.A00.A04.removeCallbacks(this.A00.A09);
                if (iBinder != null) {
                    this.A00.A00 = new Messenger(iBinder);
                    if (this.A00.A02) {
                        this.A00.A02 = false;
                        this.A00.A06.A06();
                        return;
                    }
                    return;
                }
                this.A00.A07.A0E().AFQ();
                HandlerC720027 handlerC720027 = this.A00;
                if (A01[3].length() != 26) {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[0] = "klTZBPtNd5GFvPmgAP3f";
                strArr[2] = "mBOUVEJ7kKkpCLxr10ij";
                handlerC720027.A06();
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                this.A00.A07.A0E().AFP();
                if (!this.A00.A01) {
                    return;
                }
                this.A00.A06();
            }
        };
        this.A07 = c9237Zs;
        this.A08 = c9237Zs.A01();
        this.A05 = new Messenger(this);
        this.A06 = abstractC9348bi;
        this.A09 = new C9333bT(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (this.A01) {
            A0C();
            this.A00 = null;
        }
        this.A06.A09();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06() {
        this.A00 = null;
        A0C();
        if (this.A06.A03().A6J() == EnumC71921z.A06 || this.A06.A03().A6K() == EnumC71921z.A07) {
            this.A07.A0E().AFF();
            this.A06.A0B(10, AdErrorType.INTERNAL_ERROR, null);
        } else {
            if (this.A06.A03().A6J() != EnumC71921z.A05) {
                return;
            }
            this.A07.A0E().AFL();
            this.A06.A03().AGQ(new AdError(AdError.REMOTE_ADS_SERVICE_ERROR, A04(26, 21, 33)));
        }
    }

    private void A08(Messenger messenger, int i3, Bundle bundle) throws RemoteException {
        Message messageObtain = Message.obtain((Handler) null, i3);
        messageObtain.replyTo = this.A05;
        if (bundle != null) {
            messageObtain.setData(bundle);
        }
        messageObtain.getData().putString(A04(47, 13, 34), this.A06.A04());
        messenger.send(messageObtain);
    }

    public static void A0B(C9237Zs c9237Zs) {
        c9237Zs.A0E().AF9();
        InterfaceC75277f interfaceC75277fA0F = c9237Zs.A0F();
        if (interfaceC75277fA0F != null && interfaceC75277fA0F.A6I() != null && interfaceC75277fA0F.A6E() != null) {
            interfaceC75277fA0F.A6I().onError(interfaceC75277fA0F.A6E(), AdError.AD_PRESENTATION_ERROR);
        }
    }

    public final void A0C() {
        if (this.A01) {
            this.A07.A0E().AFW();
            this.A01 = false;
            this.A08.unbindService(this.A03);
        }
    }

    public final void A0D(C9237Zs c9237Zs, int i3) {
        this.A07.A0E().AFV();
        AdActivityIntent adActivityIntentA04 = C8312Kq.A04(c9237Zs);
        adActivityIntentA04.putExtra(A04(60, 8, 3), EnumC8277KG.A0E);
        adActivityIntentA04.putExtra(A04(47, 13, 34), this.A06.A04());
        adActivityIntentA04.putExtra(A04(0, 26, 75), i3);
        try {
            if (!C8312Kq.A0E(c9237Zs, adActivityIntentA04)) {
                A0B(c9237Zs);
            }
        } catch (C8310Ko unused) {
            A0B(c9237Zs);
        }
    }

    public final void A0E(boolean z2) {
        this.A01 = C720128.A04(this.A08, z2, this.A03);
        if (this.A01) {
            this.A07.A0E().AFB();
            this.A04.postDelayed(this.A09, AbstractC8190Ip.A00(this.A08));
        } else {
            this.A07.A0E().AFJ();
            this.A02 = false;
            this.A06.A09();
        }
    }

    public final boolean A0F(int i3, Bundle bundle) {
        try {
            Messenger service = this.A00;
            if (service != null) {
                A08(service, i3, bundle);
                return true;
            }
            return false;
        } catch (RemoteException e3) {
            A0C();
            this.A07.A0E().AFE(e3);
            return false;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (message.what == 3) {
                return;
            }
            if (message.what == 20 || message.what == 30 || message.what == 40) {
                if (message.what == 20) {
                    this.A07.A0E().AFS();
                    AbstractC8190Ip.A06(this.A08);
                } else {
                    this.A07.A0E().AFR();
                }
                A05();
                return;
            }
            String adId = message.getData().getString(A04(47, 13, 34));
            if (!this.A06.A04().equals(adId)) {
                this.A07.A0E().AFX();
            } else if (message.what == 2001 || message.what == 1011) {
                C720128.A02(this.A08, message);
            } else {
                this.A07.A0E().AFK(message.what);
                this.A06.A0C(message);
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
