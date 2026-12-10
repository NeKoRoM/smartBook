package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
class CardViewApi21Impl implements CardViewImpl {
    CardViewApi21Impl() {
    }

    /* JADX INFO: renamed from: p */
    private RoundRectDrawable m2133p(CardViewDelegate cardViewDelegate) {
        return (RoundRectDrawable) cardViewDelegate.mo2128e();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: a */
    public float mo2134a(CardViewDelegate cardViewDelegate) {
        return m2133p(cardViewDelegate).m2155d();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: b */
    public float mo2135b(CardViewDelegate cardViewDelegate) {
        return m2133p(cardViewDelegate).m2154c();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: c */
    public float mo2136c(CardViewDelegate cardViewDelegate) {
        return mo2134a(cardViewDelegate) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: d */
    public float mo2137d(CardViewDelegate cardViewDelegate) {
        return cardViewDelegate.mo2130g().getElevation();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: e */
    public void mo2138e(CardViewDelegate cardViewDelegate) {
        if (!cardViewDelegate.mo2125b()) {
            cardViewDelegate.mo2124a(0, 0, 0, 0);
            return;
        }
        float fMo2135b = mo2135b(cardViewDelegate);
        float fMo2134a = mo2134a(cardViewDelegate);
        int iCeil = (int) Math.ceil(RoundRectDrawableWithShadow.m2161c(fMo2135b, fMo2134a, cardViewDelegate.mo2129f()));
        int iCeil2 = (int) Math.ceil(RoundRectDrawableWithShadow.m2162d(fMo2135b, fMo2134a, cardViewDelegate.mo2129f()));
        cardViewDelegate.mo2124a(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: f */
    public float mo2139f(CardViewDelegate cardViewDelegate) {
        return mo2134a(cardViewDelegate) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: g */
    public void mo2140g(CardViewDelegate cardViewDelegate, float f3) {
        m2133p(cardViewDelegate).m2157g(f3, cardViewDelegate.mo2125b(), cardViewDelegate.mo2129f());
        mo2138e(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: h */
    public void mo2141h(CardViewDelegate cardViewDelegate, float f3) {
        m2133p(cardViewDelegate).m2158h(f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: i */
    public void mo2142i(CardViewDelegate cardViewDelegate, float f3) {
        cardViewDelegate.mo2130g().setElevation(f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: j */
    public ColorStateList mo2143j(CardViewDelegate cardViewDelegate) {
        return m2133p(cardViewDelegate).m2153b();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: k */
    public void mo2144k(CardViewDelegate cardViewDelegate) {
        mo2140g(cardViewDelegate, mo2135b(cardViewDelegate));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: l */
    public void mo2145l(CardViewDelegate cardViewDelegate, Context context, ColorStateList colorStateList, float f3, float f4, float f5) {
        cardViewDelegate.mo2127d(new RoundRectDrawable(colorStateList, f3));
        View viewMo2130g = cardViewDelegate.mo2130g();
        viewMo2130g.setClipToOutline(true);
        viewMo2130g.setElevation(f4);
        mo2140g(cardViewDelegate, f5);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: m */
    public void mo2146m(CardViewDelegate cardViewDelegate) {
        mo2140g(cardViewDelegate, mo2135b(cardViewDelegate));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: n */
    public void mo2131n() {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: o */
    public void mo2147o(CardViewDelegate cardViewDelegate, ColorStateList colorStateList) {
        m2133p(cardViewDelegate).m2156f(colorStateList);
    }
}
