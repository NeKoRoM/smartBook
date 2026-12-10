package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX WARN: Unexpected interfaces in signature: [com.facebook.ads.internal.util.common.Stateful<android.os.Bundle>] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9324bK {
    public static byte[] A03;
    public final C72202R A00;
    public final InterfaceC8682Qq A01;
    public final List<C9323bJ> A02;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-11, -10, -29, -10, -21, -11, -10, -21, -27, -11, -60, -75, -61, -60, -61};
    }

    public C9324bK(List<AbstractC72182P> list, Bundle bundle, InterfaceC8682Qq interfaceC8682Qq) {
        this.A02 = new ArrayList(list.size());
        this.A01 = interfaceC8682Qq;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(A00(10, 5, 76));
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.A02.add(new C9323bJ(list.get(i3), (Bundle) parcelableArrayList.get(i3)));
        }
        this.A00 = (C72202R) AbstractC8362Lg.A00(bundle.getByteArray(A00(0, 10, WebSocketProtocol.PAYLOAD_SHORT)));
    }

    public C9324bK(List<AbstractC72182P> list, InterfaceC8682Qq interfaceC8682Qq) {
        this.A02 = new ArrayList(list.size());
        this.A01 = interfaceC8682Qq;
        Iterator<AbstractC72182P> it = list.iterator();
        while (it.hasNext()) {
            this.A02.add(new C9323bJ(it.next()));
        }
        this.A00 = new C72202R();
    }

    public final Bundle A02() {
        Bundle bundle = new Bundle();
        bundle.putByteArray(A00(0, 10, WebSocketProtocol.PAYLOAD_SHORT), AbstractC8362Lg.A01(this.A00));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.A02.size());
        Iterator<C9323bJ> it = this.A02.iterator();
        while (it.hasNext()) {
            Bundle bundle2 = it.next().A05();
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(A00(10, 5, 76), arrayList);
        return bundle;
    }

    public final C72202R A03() {
        return this.A00;
    }

    public final void A04() {
        this.A00.A03();
        Iterator<C9323bJ> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A06();
        }
    }

    public final void A05() {
        this.A00.A02();
    }

    public final void A06(double d3, double d4) {
        if (d4 >= 0.0d) {
            this.A00.A05(d3, d4);
        }
        double dA8i = this.A01.A8i();
        this.A00.A04(d3, dA8i);
        Iterator<C9323bJ> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A07(d3, dA8i);
        }
    }
}
