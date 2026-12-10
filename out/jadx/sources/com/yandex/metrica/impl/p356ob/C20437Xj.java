package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xj */
/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"NewApi"})
public class C20437Xj implements InterfaceC21191zk<C20387Vj> {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"InlineApi"})
    private static final SparseArray<String> f146776d = new a();

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20759jk f146777a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20672ge f146778b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20672ge f146779c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xj$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a extends SparseArray<String> {
        a() {
            put(0, null);
            put(7, "1xRTT");
            put(4, "CDMA");
            put(2, "EDGE");
            put(14, "eHRPD");
            put(5, "EVDO rev.0");
            put(6, "EVDO rev.A");
            put(12, "EVDO rev.B");
            put(1, "GPRS");
            put(8, "HSDPA");
            put(10, "HSPA");
            put(15, "HSPA+");
            put(9, "HSUPA");
            put(11, "iDen");
            put(3, "UMTS");
            put(12, "EVDO rev.B");
            put(14, "eHRPD");
            put(13, "LTE");
            put(15, "HSPA+");
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xj$b */
    /* JADX INFO: loaded from: classes4.dex */
    class b implements InterfaceC20672ge {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20645fe f146780a;

        b(C20437Xj c20437Xj, C20645fe c20645fe) {
            this.f146780a = c20645fe;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20672ge
        /* JADX INFO: renamed from: a */
        public boolean mo131607a(@NonNull Context context) {
            this.f146780a.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xj$c */
    /* JADX INFO: loaded from: classes9.dex */
    class c implements InterfaceC20672ge {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20645fe f146781a;

        c(C20437Xj c20437Xj, C20645fe c20645fe) {
            this.f146781a = c20645fe;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20672ge
        /* JADX INFO: renamed from: a */
        public boolean mo131607a(@NonNull Context context) {
            return this.f146781a.m132115b(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xj$d */
    /* JADX INFO: loaded from: classes7.dex */
    class d implements InterfaceC20672ge {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20645fe f146782a;

        d(C20437Xj c20437Xj, C20645fe c20645fe) {
            this.f146782a = c20645fe;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20672ge
        /* JADX INFO: renamed from: a */
        public boolean mo131607a(@NonNull Context context) {
            return this.f146782a.m132114a(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xj$e */
    /* JADX INFO: loaded from: classes13.dex */
    class e implements InterfaceC20672ge {
        e(C20437Xj c20437Xj) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20672ge
        /* JADX INFO: renamed from: a */
        public boolean mo131607a(@NonNull Context context) {
            return true;
        }
    }

    public C20437Xj(@NonNull C20759jk c20759jk, @NonNull C20645fe c20645fe) {
        this.f146777a = c20759jk;
        if (C20345U2.m131417a(29)) {
            this.f146778b = new b(this, c20645fe);
            this.f146779c = new c(this, c20645fe);
        } else {
            this.f146778b = new d(this, c20645fe);
            this.f146779c = new e(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object m131606b() {
        CellLocation cellLocation;
        int lac;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        String networkOperatorName;
        String str = null;
        if (!this.f146777a.m132387c()) {
            return null;
        }
        C20387Vj.a aVar = new C20387Vj.a();
        TelephonyManager telephonyManagerM132390f = this.f146777a.m132390f();
        if (telephonyManagerM132390f != null) {
            try {
                if (!this.f146778b.mo131607a(this.f146777a.m132389e()) || (cellLocation = telephonyManagerM132390f.getCellLocation()) == null || -1 == (lac = ((GsmCellLocation) cellLocation).getLac())) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(lac);
                }
            } catch (Throwable unused) {
            }
        } else {
            numValueOf = null;
        }
        C20387Vj.a aVarM131543c = aVar.m131543c(numValueOf);
        TelephonyManager telephonyManagerM132390f2 = this.f146777a.m132390f();
        if (telephonyManagerM132390f2 != null) {
            try {
                String networkOperator = telephonyManagerM132390f2.getNetworkOperator();
                String strSubstring = !TextUtils.isEmpty(networkOperator) ? networkOperator.substring(0, 3) : null;
                if (TextUtils.isEmpty(strSubstring)) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = Integer.valueOf(Integer.parseInt(strSubstring));
                }
            } catch (Throwable unused2) {
            }
        } else {
            numValueOf2 = null;
        }
        C20387Vj.a aVarM131549i = aVarM131543c.m131549i(numValueOf2);
        TelephonyManager telephonyManagerM132390f3 = this.f146777a.m132390f();
        if (telephonyManagerM132390f3 != null) {
            try {
                String networkOperator2 = telephonyManagerM132390f3.getNetworkOperator();
                String strSubstring2 = !TextUtils.isEmpty(networkOperator2) ? networkOperator2.substring(3) : null;
                if (TextUtils.isEmpty(strSubstring2)) {
                    numValueOf3 = null;
                } else {
                    numValueOf3 = Integer.valueOf(Integer.parseInt(strSubstring2));
                }
            } catch (Throwable unused3) {
            }
        } else {
            numValueOf3 = null;
        }
        C20387Vj.a aVarM131550j = aVarM131549i.m131550j(numValueOf3);
        TelephonyManager telephonyManagerM132390f4 = this.f146777a.m132390f();
        if (telephonyManagerM132390f4 != null) {
            try {
                if (this.f146778b.mo131607a(this.f146777a.m132389e())) {
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) telephonyManagerM132390f4.getCellLocation();
                    int cid = gsmCellLocation != null ? gsmCellLocation.getCid() : 1;
                    if (-1 != cid) {
                        numValueOf4 = Integer.valueOf(cid);
                    } else {
                        numValueOf4 = null;
                    }
                } else {
                    numValueOf4 = null;
                }
            } catch (Throwable unused4) {
            }
        } else {
            numValueOf4 = null;
        }
        C20387Vj.a aVarM131541b = aVarM131550j.m131541b(numValueOf4);
        TelephonyManager telephonyManagerM132390f5 = this.f146777a.m132390f();
        if (telephonyManagerM132390f5 != null) {
            try {
                networkOperatorName = telephonyManagerM132390f5.getNetworkOperatorName();
            } catch (Throwable unused5) {
                networkOperatorName = null;
            }
        } else {
            networkOperatorName = null;
        }
        C20387Vj.a aVarM131542b = aVarM131541b.m131542b(networkOperatorName);
        TelephonyManager telephonyManagerM132390f6 = this.f146777a.m132390f();
        if (telephonyManagerM132390f6 != null) {
            try {
                str = this.f146779c.mo131607a(this.f146777a.m132389e()) ? (String) f146776d.get(telephonyManagerM132390f6.getNetworkType(), "unknown") : "unknown";
            } catch (Throwable unused6) {
            }
        }
        return new C20387Vj(aVarM131542b.m131539a(str != null ? str : "unknown").m131536a(0));
    }
}
