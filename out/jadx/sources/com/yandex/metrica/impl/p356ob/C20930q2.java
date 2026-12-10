package com.yandex.metrica.impl.p356ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.yandex.metrica.Revenue;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q2 */
/* JADX INFO: loaded from: classes11.dex */
class C20930q2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Revenue f148487a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC20242Pn<String> f148488b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC20242Pn<String> f148489c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20242Pn<String> f148490d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20066Im f148491e;

    C20930q2(@NonNull Revenue revenue, @NonNull C20066Im c20066Im) {
        this.f148491e = c20066Im;
        this.f148487a = revenue;
        this.f148488b = new C20167Mn(30720, "revenue payload", c20066Im);
        this.f148489c = new C20217On(new C20167Mn(184320, "receipt data", c20066Im), "<truncated data was not sent, see METRIKALIB-4568>");
        this.f148490d = new C20217On(new C20192Nn(1000, "receipt signature", c20066Im), "<truncated data was not sent, see METRIKALIB-4568>");
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    Pair<byte[], Integer> m132792a() {
        C20483Zf c20483Zf = new C20483Zf();
        c20483Zf.f146917d = this.f148487a.currency.getCurrencyCode().getBytes();
        if (C20345U2.m131418a(this.f148487a.price)) {
            c20483Zf.f146916c = this.f148487a.price.doubleValue();
        }
        if (C20345U2.m131418a(this.f148487a.priceMicros)) {
            c20483Zf.f146921h = this.f148487a.priceMicros.longValue();
        }
        c20483Zf.f146918e = C20196O2.m130865d(new C20192Nn(200, "revenue productID", this.f148491e).mo130191a(this.f148487a.productID));
        Integer num = this.f148487a.quantity;
        if (num == null) {
            num = 1;
        }
        c20483Zf.f146915b = num.intValue();
        c20483Zf.f146919f = C20196O2.m130865d(this.f148488b.mo130191a(this.f148487a.payload));
        int length = 0;
        if (C20345U2.m131418a(this.f148487a.receipt)) {
            C20483Zf.a aVar = new C20483Zf.a();
            String strMo130191a = this.f148489c.mo130191a(this.f148487a.receipt.data);
            length = C20711i.m132253a(this.f148487a.receipt.data, strMo130191a) ? this.f148487a.receipt.data.length() : 0;
            String strMo130191a2 = this.f148490d.mo130191a(this.f148487a.receipt.signature);
            aVar.f146927b = C20196O2.m130865d(strMo130191a);
            aVar.f146928c = C20196O2.m130865d(strMo130191a2);
            c20483Zf.f146920g = aVar;
        }
        return new Pair<>(AbstractC20603e.m131990a(c20483Zf), Integer.valueOf(length));
    }
}
