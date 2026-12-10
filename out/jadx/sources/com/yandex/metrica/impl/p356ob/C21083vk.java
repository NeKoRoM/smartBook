package com.yandex.metrica.impl.p356ob;

import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vk */
/* JADX INFO: loaded from: classes6.dex */
public class C21083vk implements InterfaceC21191zk<List<C21056uk>> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20759jk f149093a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20645fe f149094b;

    C21083vk(@NonNull C20759jk c20759jk, @NonNull C20645fe c20645fe) {
        this.f149093a = c20759jk;
        this.f149094b = c20645fe;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX INFO: renamed from: a */
    private C21056uk m133293a() {
        Integer numValueOf;
        Integer numValueOf2;
        Boolean boolValueOf;
        TelephonyManager telephonyManagerM132390f = this.f149093a.m132390f();
        String simOperatorName = null;
        if (telephonyManagerM132390f != null) {
            try {
                String simOperator = telephonyManagerM132390f.getSimOperator();
                String strSubstring = !TextUtils.isEmpty(simOperator) ? simOperator.substring(0, 3) : null;
                numValueOf = TextUtils.isEmpty(strSubstring) ? null : Integer.valueOf(Integer.parseInt(strSubstring));
            } catch (Throwable unused) {
            }
        }
        TelephonyManager telephonyManagerM132390f2 = this.f149093a.m132390f();
        if (telephonyManagerM132390f2 != null) {
            try {
                String simOperator2 = telephonyManagerM132390f2.getSimOperator();
                String strSubstring2 = !TextUtils.isEmpty(simOperator2) ? simOperator2.substring(3) : null;
                numValueOf2 = TextUtils.isEmpty(strSubstring2) ? null : Integer.valueOf(Integer.parseInt(strSubstring2));
            } catch (Throwable unused2) {
            }
        }
        TelephonyManager telephonyManagerM132390f3 = this.f149093a.m132390f();
        Boolean bool = Boolean.FALSE;
        if (telephonyManagerM132390f3 != null) {
            try {
                if (this.f149094b.m132115b(this.f149093a.m132389e())) {
                    boolValueOf = Boolean.valueOf(telephonyManagerM132390f3.isNetworkRoaming());
                } else {
                    boolValueOf = null;
                }
            } catch (Throwable unused3) {
            }
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            bool = boolValueOf;
        }
        boolean zBooleanValue = bool.booleanValue();
        TelephonyManager telephonyManagerM132390f4 = this.f149093a.m132390f();
        if (telephonyManagerM132390f4 != null) {
            try {
                simOperatorName = telephonyManagerM132390f4.getSimOperatorName();
            } catch (Throwable unused4) {
            }
        }
        return new C21056uk(numValueOf, numValueOf2, zBooleanValue, simOperatorName);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Object m133295b() {
        ArrayList arrayList = new ArrayList();
        if (this.f149093a.m132388d()) {
            if (C20345U2.m131417a(23)) {
                if (this.f149094b.m132115b(this.f149093a.m132389e())) {
                    arrayList.addAll(C21110wk.m133346a(this.f149093a.m132389e()));
                }
                if (arrayList.size() == 0) {
                    arrayList.add(m133293a());
                }
            } else {
                arrayList.add(m133293a());
            }
        }
        return arrayList;
    }
}
