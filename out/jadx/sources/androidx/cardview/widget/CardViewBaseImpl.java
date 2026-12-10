package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
class CardViewBaseImpl implements CardViewImpl {

    /* JADX INFO: renamed from: a */
    final RectF f3855a;

    /* JADX INFO: renamed from: p */
    private RoundRectDrawableWithShadow m2148p(Context context, ColorStateList colorStateList, float f3, float f4, float f5) {
        return new RoundRectDrawableWithShadow(context.getResources(), colorStateList, f3, f4, f5);
    }

    /* JADX INFO: renamed from: q */
    private RoundRectDrawableWithShadow m2149q(CardViewDelegate cardViewDelegate) {
        return (RoundRectDrawableWithShadow) cardViewDelegate.mo2128e();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: a */
    public float mo2134a(CardViewDelegate cardViewDelegate) {
        return m2149q(cardViewDelegate).m2168g();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: b */
    public float mo2135b(CardViewDelegate cardViewDelegate) {
        return m2149q(cardViewDelegate).m2170i();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: c */
    public float mo2136c(CardViewDelegate cardViewDelegate) {
        return m2149q(cardViewDelegate).m2171j();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: d */
    public float mo2137d(CardViewDelegate cardViewDelegate) {
        return m2149q(cardViewDelegate).m2173l();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: e */
    public void mo2138e(CardViewDelegate cardViewDelegate) {
        Rect rect = new Rect();
        m2149q(cardViewDelegate).m2169h(rect);
        cardViewDelegate.mo2126c((int) Math.ceil(mo2139f(cardViewDelegate)), (int) Math.ceil(mo2136c(cardViewDelegate)));
        cardViewDelegate.mo2124a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: f */
    public float mo2139f(CardViewDelegate cardViewDelegate) {
        return m2149q(cardViewDelegate).m2172k();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: g */
    public void mo2140g(CardViewDelegate cardViewDelegate, float f3) {
        m2149q(cardViewDelegate).m2177q(f3);
        mo2138e(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: h */
    public void mo2141h(CardViewDelegate cardViewDelegate, float f3) {
        m2149q(cardViewDelegate).m2176p(f3);
        mo2138e(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: i */
    public void mo2142i(CardViewDelegate cardViewDelegate, float f3) {
        m2149q(cardViewDelegate).m2178r(f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: j */
    public ColorStateList mo2143j(CardViewDelegate cardViewDelegate) {
        return m2149q(cardViewDelegate).m2167f();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: k */
    public void mo2144k(CardViewDelegate cardViewDelegate) {
        m2149q(cardViewDelegate).m2174m(cardViewDelegate.mo2129f());
        mo2138e(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: l */
    public void mo2145l(CardViewDelegate cardViewDelegate, Context context, ColorStateList colorStateList, float f3, float f4, float f5) {
        RoundRectDrawableWithShadow roundRectDrawableWithShadowM2148p = m2148p(context, colorStateList, f3, f4, f5);
        roundRectDrawableWithShadowM2148p.m2174m(cardViewDelegate.mo2129f());
        cardViewDelegate.mo2127d(roundRectDrawableWithShadowM2148p);
        mo2138e(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: m */
    public void mo2146m(CardViewDelegate cardViewDelegate) {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: n */
    public void mo2131n() {
        RoundRectDrawableWithShadow.f3869r = new RoundRectDrawableWithShadow.RoundRectHelper() { // from class: androidx.cardview.widget.CardViewBaseImpl.1
            @Override // androidx.cardview.widget.RoundRectDrawableWithShadow.RoundRectHelper
            /* JADX INFO: renamed from: a */
            public void mo2132a(Canvas canvas, RectF rectF, float f3, Paint paint) {
                float f4 = 2.0f * f3;
                float fWidth = (rectF.width() - f4) - 1.0f;
                float fHeight = (rectF.height() - f4) - 1.0f;
                if (f3 >= 1.0f) {
                    float f5 = f3 + 0.5f;
                    float f6 = -f5;
                    CardViewBaseImpl.this.f3855a.set(f6, f6, f5, f5);
                    int iSave = canvas.save();
                    canvas.translate(rectF.left + f5, rectF.top + f5);
                    canvas.drawArc(CardViewBaseImpl.this.f3855a, 180.0f, 90.0f, true, paint);
                    canvas.translate(fWidth, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f3855a, 180.0f, 90.0f, true, paint);
                    canvas.translate(fHeight, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f3855a, 180.0f, 90.0f, true, paint);
                    canvas.translate(fWidth, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f3855a, 180.0f, 90.0f, true, paint);
                    canvas.restoreToCount(iSave);
                    float f7 = (rectF.left + f5) - 1.0f;
                    float f8 = rectF.top;
                    canvas.drawRect(f7, f8, (rectF.right - f5) + 1.0f, f8 + f5, paint);
                    float f9 = (rectF.left + f5) - 1.0f;
                    float f10 = rectF.bottom;
                    canvas.drawRect(f9, f10 - f5, (rectF.right - f5) + 1.0f, f10, paint);
                }
                canvas.drawRect(rectF.left, rectF.top + f3, rectF.right, rectF.bottom - f3, paint);
            }
        };
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: o */
    public void mo2147o(CardViewDelegate cardViewDelegate, ColorStateList colorStateList) {
        m2149q(cardViewDelegate).m2175o(colorStateList);
    }
}
