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
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2A */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HandlerC72032A extends Handler {
    public static byte[] A08;
    public static String[] A09 = {"huWs6nyYMzfxZtpl5l", "fgwmKB6Qyc6FtxfQKB9IkKk97cCBhoPq", "Jv452jFQqMHbXRCew", "VJzjxvVEvnwAHRNG0UVfEBBm35lAgOcC", "2O55YLspBlua8aaDjHW6JYUsijhI69vr", "eg8WpOT66b5I3PrsSw6YGr9", "zIsMPTJraAXX1U7X8ddpQ67iDmaNCfrq", "78M1aKJi48odvK"};
    public Messenger A00;
    public InterfaceC8355LZ A01;
    public boolean A02;
    public final ServiceConnection A03;
    public final Handler A04;
    public final Messenger A05;
    public final C9236Zr A06;
    public final AbstractRunnableC8294KY A07;

    public static String A05(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A08 = new byte[]{-102, -83, -85, -83, -79, -66, -83, -84, 104, -80, -87, -74, -84, -69, -80, -87, -77, -83, 104, -82, -87, -79, -76, -83, -84, 116, 104, -85, -73, -84, -83, -126, 104, -116, -115, -117, -104, -119, 122, 124, -124, 122, -128, 126, -104, 122, -123, -117, 126, 122, 125, -110, -104, 126, -111, -126, -116, -115, -116, -104, -124, 126, -110, 0, 1, -1, Ascii.f52482FF, -3, -18, -16, -8, -18, -12, -14, Ascii.f52482FF, -10, -5, 0, 1, -18, -7, -7, -14, -15, Ascii.f52482FF, -8, -14, 6, -28, -27, -29, -16, -31, -46, -44, -36, -46, -40, -42, -16, -36, -42, -22};
    }

    static {
        A06();
    }

    public HandlerC72032A(C9236Zr c9236Zr) {
        super(Looper.getMainLooper());
        this.A04 = new Handler(Looper.getMainLooper());
        this.A03 = new ServiceConnection() { // from class: com.facebook.ads.redexgen.X.29
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                this.A00.A04.removeCallbacks(this.A00.A07);
                this.A00.A00 = new Messenger(iBinder);
                if (!AbstractC8190Ip.A07(this.A00.A06)) {
                    return;
                }
                this.A00.A07(this.A00.A00);
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                this.A00.A09();
            }
        };
        this.A06 = c9236Zr;
        this.A05 = new Messenger(this);
        this.A07 = new C9331bR(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(Messenger messenger) {
        Message messageObtain = Message.obtain((Handler) null, 1);
        messageObtain.replyTo = this.A05;
        messageObtain.setData(AbstractC72122J.A00(this.A06));
        try {
            messenger.send(messageObtain);
        } catch (RemoteException unused) {
        }
    }

    public final void A09() {
        if (this.A02) {
            this.A02 = false;
            this.A06.unbindService(this.A03);
            this.A00 = null;
        }
    }

    public final void A0A(String str, InterfaceC8355LZ interfaceC8355LZ, int i3) {
        if (this.A02) {
            this.A01 = interfaceC8355LZ;
            Message messageObtain = Message.obtain((Handler) null, i3);
            messageObtain.replyTo = this.A05;
            if (str != null) {
                Bundle bundle = new Bundle();
                bundle.putString(A05(88, 15, 88), str);
                messageObtain.setData(bundle);
            }
            try {
                if (this.A00 != null) {
                    this.A00.send(messageObtain);
                }
            } catch (RemoteException unused) {
            }
        }
    }

    public final void A0B(boolean z2) {
        this.A02 = C720128.A04(this.A06, z2, this.A03);
        if (this.A02) {
            Handler handler = this.A04;
            AbstractRunnableC8294KY abstractRunnableC8294KY = this.A07;
            if (A09[6].charAt(31) != 'q') {
                throw new RuntimeException();
            }
            A09[2] = "62SHD49IwhaYJMd1y";
            handler.postDelayed(abstractRunnableC8294KY, AbstractC8190Ip.A01(this.A06));
            return;
        }
        AbstractC75888f.A04(this.A06);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (message.what == 2) {
                C720128.A02(this.A06, message);
                return;
            }
            if (message.what == 20 || message.what == 40 || message.what == 30) {
                if (message.what == 20) {
                    AbstractC8190Ip.A06(this.A06);
                }
                String str = A05(0, 33, 15) + message.what;
                AbstractC75888f.A04(this.A06);
                return;
            }
            if (message.what == 4) {
                Bundle data = message.getData();
                if (this.A01 != null) {
                    boolean z2 = data.getBoolean(A05(33, 30, 0), false);
                    String strA05 = A05(88, 15, 88);
                    if (z2) {
                        this.A01.ACu(data.getString(strA05));
                    } else if (data.getBoolean(A05(63, 25, 116), false)) {
                        this.A01.ACv(data.getString(strA05));
                    }
                }
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
