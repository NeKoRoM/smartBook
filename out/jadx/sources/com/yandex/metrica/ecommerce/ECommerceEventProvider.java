package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.C19855Ab;
import com.yandex.metrica.impl.p356ob.C19880Bb;
import com.yandex.metrica.impl.p356ob.C19905Cb;
import com.yandex.metrica.impl.p356ob.C19955Eb;
import com.yandex.metrica.impl.p356ob.C20005Gb;
import com.yandex.metrica.impl.p356ob.C20030Hb;
import com.yandex.metrica.impl.p356ob.C20055Ib;
import com.yandex.metrica.impl.p356ob.C20080Jb;
import com.yandex.metrica.impl.p356ob.C20105Kb;
import com.yandex.metrica.impl.p356ob.C20696hb;
import com.yandex.metrica.impl.p356ob.C20831mb;
import com.yandex.metrica.impl.p356ob.C21074vb;
import com.yandex.metrica.impl.p356ob.C21101wb;
import com.yandex.metrica.impl.p356ob.C21128xb;
import com.yandex.metrica.impl.p356ob.C21182zb;

/* JADX INFO: loaded from: classes.dex */
public class ECommerceEventProvider {
    @NonNull
    public ECommerceEvent addCartItemEvent(@NonNull ECommerceCartItem eCommerceCartItem) {
        return new C21182zb(4, new C19855Ab(eCommerceCartItem), new C20696hb());
    }

    @NonNull
    public ECommerceEvent beginCheckoutEvent(@NonNull ECommerceOrder eCommerceOrder) {
        return new C19880Bb(6, new C19905Cb(eCommerceOrder), new C20831mb());
    }

    @NonNull
    public ECommerceEvent purchaseEvent(@NonNull ECommerceOrder eCommerceOrder) {
        return new C19880Bb(7, new C19905Cb(eCommerceOrder), new C20831mb());
    }

    @NonNull
    public ECommerceEvent removeCartItemEvent(@NonNull ECommerceCartItem eCommerceCartItem) {
        return new C21182zb(5, new C19855Ab(eCommerceCartItem), new C20696hb());
    }

    @NonNull
    public ECommerceEvent showProductCardEvent(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommerceScreen eCommerceScreen) {
        return new C20055Ib(new C19955Eb(eCommerceProduct), new C20030Hb(eCommerceScreen), new C21074vb());
    }

    @NonNull
    public ECommerceEvent showProductDetailsEvent(@NonNull ECommerceProduct eCommerceProduct, @Nullable ECommerceReferrer eCommerceReferrer) {
        return new C20080Jb(new C19955Eb(eCommerceProduct), eCommerceReferrer == null ? null : new C20005Gb(eCommerceReferrer), new C21101wb());
    }

    @NonNull
    public ECommerceEvent showScreenEvent(@NonNull ECommerceScreen eCommerceScreen) {
        return new C20105Kb(new C20030Hb(eCommerceScreen), new C21128xb());
    }
}
