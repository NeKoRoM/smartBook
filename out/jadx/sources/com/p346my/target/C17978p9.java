package com.p346my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

/* JADX INFO: renamed from: com.my.target.p9 */
/* JADX INFO: loaded from: classes8.dex */
public class C17978p9 extends View {

    /* JADX INFO: renamed from: a */
    public static final Paint f128816a;

    /* JADX INFO: renamed from: b */
    public static final Path f128817b;

    static {
        Paint paint = new Paint();
        f128816a = paint;
        f128817b = new Path();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
    }

    public C17978p9(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public static Path m117605a(float f3) {
        Path path = f128817b;
        path.reset();
        path.setFillType(Path.FillType.EVEN_ODD);
        float f4 = 0.45f * f3;
        double d3 = f3;
        float f5 = f3 * 2.0f;
        path.moveTo((float) ((Math.sin(0.0d) * d3) + d3), f5 - ((float) ((Math.cos(0.0d) * d3) + d3)));
        double d4 = f4;
        path.lineTo((float) ((Math.sin(0.6283185307179586d) * d4) + d3), f5 - ((float) ((Math.cos(0.6283185307179586d) * d4) + d3)));
        for (int i3 = 1; i3 < 5; i3++) {
            Path path2 = f128817b;
            double d5 = ((double) i3) * 1.2566370614359172d;
            path2.lineTo((float) ((Math.sin(d5) * d3) + d3), f5 - ((float) ((Math.cos(d5) * d3) + d3)));
            double d6 = d5 + 0.6283185307179586d;
            path2.lineTo((float) ((Math.sin(d6) * d4) + d3), f5 - ((float) ((Math.cos(d6) * d4) + d3)));
        }
        Path path3 = f128817b;
        path3.close();
        return path3;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (measuredHeight == 0.0f) {
            return;
        }
        canvas.drawPath(m117605a(measuredHeight), f128816a);
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int iMin = Math.min(View.MeasureSpec.getSize(i3), View.MeasureSpec.getSize(i3));
        setMeasuredDimension(iMin, iMin);
    }

    public void setColor(int i3) {
        f128816a.setColor(i3);
        invalidate();
    }
}
