package com.google.android.material.shadow;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class ShadowRenderer {

    /* JADX INFO: renamed from: i */
    private static final int[] f84245i = new int[3];

    /* JADX INFO: renamed from: j */
    private static final float[] f84246j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k */
    private static final int[] f84247k = new int[4];

    /* JADX INFO: renamed from: l */
    private static final float[] f84248l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a */
    private final Paint f84249a;

    /* JADX INFO: renamed from: b */
    private final Paint f84250b;

    /* JADX INFO: renamed from: c */
    private final Paint f84251c;

    /* JADX INFO: renamed from: d */
    private int f84252d;

    /* JADX INFO: renamed from: e */
    private int f84253e;

    /* JADX INFO: renamed from: f */
    private int f84254f;

    /* JADX INFO: renamed from: g */
    private final Path f84255g;

    /* JADX INFO: renamed from: h */
    private final Paint f84256h;

    public ShadowRenderer() {
        this(-16777216);
    }

    public ShadowRenderer(int i3) {
        this.f84255g = new Path();
        Paint paint = new Paint();
        this.f84256h = paint;
        this.f84249a = new Paint();
        m77507e(i3);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f84250b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f84251c = new Paint(paint2);
    }

    /* JADX INFO: renamed from: a */
    public void m77503a(Canvas canvas, Matrix matrix, RectF rectF, int i3, float f3, float f4) {
        boolean z2 = f4 < 0.0f;
        Path path = this.f84255g;
        if (z2) {
            int[] iArr = f84247k;
            iArr[0] = 0;
            iArr[1] = this.f84254f;
            iArr[2] = this.f84253e;
            iArr[3] = this.f84252d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f3, f4);
            path.close();
            float f5 = -i3;
            rectF.inset(f5, f5);
            int[] iArr2 = f84247k;
            iArr2[0] = 0;
            iArr2[1] = this.f84252d;
            iArr2[2] = this.f84253e;
            iArr2[3] = this.f84254f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f6 = 1.0f - (i3 / fWidth);
        float[] fArr = f84248l;
        fArr[1] = f6;
        fArr[2] = ((1.0f - f6) / 2.0f) + f6;
        this.f84250b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f84247k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z2) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f84256h);
        }
        canvas.drawArc(rectF, f3, f4, true, this.f84250b);
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    public void m77504b(Canvas canvas, Matrix matrix, RectF rectF, int i3) {
        rectF.bottom += i3;
        rectF.offset(0.0f, -i3);
        int[] iArr = f84245i;
        iArr[0] = this.f84254f;
        iArr[1] = this.f84253e;
        iArr[2] = this.f84252d;
        Paint paint = this.f84251c;
        float f3 = rectF.left;
        paint.setShader(new LinearGradient(f3, rectF.top, f3, rectF.bottom, iArr, f84246j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f84251c);
        canvas.restore();
    }

    /* JADX INFO: renamed from: c */
    public void m77505c(Canvas canvas, Matrix matrix, RectF rectF, int i3, float f3, float f4, float[] fArr) {
        if (f4 > 0.0f) {
            f3 += f4;
            f4 = -f4;
        }
        m77503a(canvas, matrix, rectF, i3, f3, f4);
        Path path = this.f84255g;
        path.rewind();
        path.moveTo(fArr[0], fArr[1]);
        path.arcTo(rectF, f3, f4);
        path.close();
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        canvas.drawPath(path, this.f84256h);
        canvas.drawPath(path, this.f84249a);
        canvas.restore();
    }

    /* JADX INFO: renamed from: d */
    public Paint m77506d() {
        return this.f84249a;
    }

    /* JADX INFO: renamed from: e */
    public void m77507e(int i3) {
        this.f84252d = ColorUtils.m27088o(i3, 68);
        this.f84253e = ColorUtils.m27088o(i3, 20);
        this.f84254f = ColorUtils.m27088o(i3, 0);
        this.f84249a.setColor(this.f84252d);
    }
}
