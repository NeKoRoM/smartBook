package com.group_ib.sdk;

import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;

/* JADX INFO: renamed from: com.group_ib.sdk.m0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C12567m0 implements InterfaceC12576o1 {

    /* JADX INFO: renamed from: b */
    public final MobileSdkService f94313b;

    /* JADX INFO: renamed from: c */
    public a f94314c = null;

    /* JADX INFO: renamed from: com.group_ib.sdk.m0$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static class a extends PhoneStateListener {

        /* JADX INFO: renamed from: a */
        public final C12567m0 f94315a;

        /* JADX INFO: renamed from: b */
        public boolean f94316b = false;

        /* JADX INFO: renamed from: c */
        public boolean f94317c = false;

        public a(C12567m0 c12567m0) {
            this.f94315a = c12567m0;
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCallForwardingIndicatorChanged(boolean z2) {
            boolean z3 = this.f94316b;
            if (!z3 || this.f94317c != z2) {
                if (!z3) {
                    this.f94316b = true;
                }
                this.f94317c = z2;
                C12568m1 c12568m1 = new C12568m1();
                c12568m1.put("CallForwarding", Boolean.valueOf(z2));
                this.f94315a.f94313b.m88973w(c12568m1, false);
                C12572n1.m89100n("UssdProvider", "onCallForwardingIndicatorChanged CFI=" + z2);
            }
            super.onCallForwardingIndicatorChanged(z2);
        }
    }

    public C12567m0(MobileSdkService mobileSdkService) {
        this.f94313b = mobileSdkService;
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        if (!C12548i0.m89048e(this.f94313b, "android.permission.READ_PHONE_STATE")) {
            C12572n1.m89100n("UssdProvider", "READ_PHONE_STATE permission NOT granted");
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f94313b.getSystemService("phone");
            if (this.f94314c == null) {
                this.f94314c = new a(this);
            }
            telephonyManager.listen(this.f94314c, 8);
        } catch (Exception e3) {
            C12572n1.m89095i("UssdProvider", "failed to send ussd command", e3);
        }
    }
}
