package androidx.cardview.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
class CardViewApi17Impl extends CardViewBaseImpl {
    @Override // androidx.cardview.widget.CardViewBaseImpl, androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: n */
    public void mo2131n() {
        RoundRectDrawableWithShadow.f3869r = new RoundRectDrawableWithShadow.RoundRectHelper() { // from class: androidx.cardview.widget.CardViewApi17Impl.1
            @Override // androidx.cardview.widget.RoundRectDrawableWithShadow.RoundRectHelper
            /* JADX INFO: renamed from: a */
            public void mo2132a(Canvas canvas, RectF rectF, float f3, Paint paint) {
                canvas.drawRoundRect(rectF, f3, f3, paint);
            }
        };
    }
}
