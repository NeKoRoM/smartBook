package com.yandex.metrica.impl.p356ob;

import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sj */
/* JADX INFO: loaded from: classes14.dex */
public class C20312Sj implements InterfaceC21191zk<Integer> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20759jk f146287a;

    C20312Sj(@NonNull C20759jk c20759jk) {
        this.f146287a = c20759jk;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    @NonNull
    /* JADX INFO: renamed from: a */
    public Object m131311a() {
        int i3;
        Integer numValueOf;
        if (this.f146287a.m132387c()) {
            TelephonyManager telephonyManagerM132390f = this.f146287a.m132390f();
            if (telephonyManagerM132390f != null) {
                try {
                    numValueOf = Integer.valueOf(telephonyManagerM132390f.getCallState());
                } catch (Throwable unused) {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            int iIntValue = (numValueOf != null ? numValueOf : Integer.MIN_VALUE).intValue();
            i3 = 1;
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    i3 = 2;
                } else if (iIntValue != 2) {
                    i3 = 0;
                } else {
                    i3 = 3;
                }
            }
        } else {
            i3 = 0;
        }
        return Integer.valueOf(i3);
    }
}
