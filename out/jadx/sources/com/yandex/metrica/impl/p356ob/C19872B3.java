package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.billing_interface.C19804c;
import com.yandex.metrica.billing_interface.C19805d;
import com.yandex.metrica.billing_interface.EnumC19806e;
import java.util.Currency;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.B3 */
/* JADX INFO: loaded from: classes11.dex */
public class C19872B3 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19805d f144876a;

    public C19872B3(@NonNull C19805d c19805d) {
        this.f144876a = c19805d;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20483Zf.b.C28384b m130092a(@NonNull C19804c c19804c) {
        C20483Zf.b.C28384b c28384b = new C20483Zf.b.C28384b();
        c28384b.f146936b = c19804c.f144667a;
        int iOrdinal = c19804c.f144668b.ordinal();
        int i3 = 1;
        if (iOrdinal != 1) {
            i3 = 2;
            if (iOrdinal != 2) {
                i3 = 3;
                if (iOrdinal != 3) {
                    i3 = 4;
                    if (iOrdinal != 4) {
                        i3 = 0;
                    }
                }
            }
        }
        c28384b.f146937c = i3;
        return c28384b;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public byte[] m130093a() {
        String currencyCode;
        C19805d c19805d = this.f144876a;
        C20483Zf c20483Zf = new C20483Zf();
        c20483Zf.f146915b = c19805d.f144677c;
        c20483Zf.f146921h = c19805d.f144678d;
        try {
            currencyCode = Currency.getInstance(c19805d.f144679e).getCurrencyCode();
        } catch (Throwable unused) {
            currencyCode = "";
        }
        c20483Zf.f146917d = currencyCode.getBytes();
        c20483Zf.f146918e = c19805d.f144676b.getBytes();
        C20483Zf.a aVar = new C20483Zf.a();
        aVar.f146927b = c19805d.f144688n.getBytes();
        aVar.f146928c = c19805d.f144684j.getBytes();
        c20483Zf.f146920g = aVar;
        c20483Zf.f146922i = true;
        c20483Zf.f146923j = 1;
        c20483Zf.f146924k = c19805d.f144675a.ordinal() == 1 ? 2 : 1;
        C20483Zf.c cVar = new C20483Zf.c();
        cVar.f146938b = c19805d.f144685k.getBytes();
        cVar.f146939c = TimeUnit.MILLISECONDS.toSeconds(c19805d.f144686l);
        c20483Zf.f146925l = cVar;
        if (c19805d.f144675a == EnumC19806e.SUBS) {
            C20483Zf.b bVar = new C20483Zf.b();
            bVar.f146929b = c19805d.f144687m;
            C19804c c19804c = c19805d.f144683i;
            if (c19804c != null) {
                bVar.f146930c = m130092a(c19804c);
            }
            C20483Zf.b.a aVar2 = new C20483Zf.b.a();
            aVar2.f146932b = c19805d.f144680f;
            C19804c c19804c2 = c19805d.f144681g;
            if (c19804c2 != null) {
                aVar2.f146933c = m130092a(c19804c2);
            }
            aVar2.f146934d = c19805d.f144682h;
            bVar.f146931d = aVar2;
            c20483Zf.f146926m = bVar;
        }
        return AbstractC20603e.m131990a(c20483Zf);
    }
}
