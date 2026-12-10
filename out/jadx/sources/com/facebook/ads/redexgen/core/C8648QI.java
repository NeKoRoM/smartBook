package com.facebook.ads.redexgen.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.QI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8648QI extends RelativeLayout {
    public final Paint A00;
    public final RectF A01;

    public C8648QI(C9237Zs c9237Zs, String str) {
        super(c9237Zs);
        float f3 = c9237Zs.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(c9237Zs);
        textView.setTextColor(-16777216);
        textView.setTextSize(16.0f);
        textView.setText(str);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        setGravity(17);
        float density = 6.0f * f3;
        int i3 = (int) density;
        textView.setPadding(i3, i3, i3, i3);
        addView(textView);
        this.A00 = new Paint();
        this.A00.setStyle(Paint.Style.FILL);
        this.A00.setColor(-1);
        this.A01 = new RectF();
        AbstractC8385M3.A0M(this, 0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f3 = getContext().getResources().getDisplayMetrics().density;
        this.A01.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(this.A01, f3 * 10.0f, 10.0f * f3, this.A00);
        super.onDraw(canvas);
    }
}
