package com.flask.colorpicker.builder;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes2.dex */
public class PaintBuilder {

    /* JADX INFO: loaded from: classes11.dex */
    public static class PaintHolder {

        /* JADX INFO: renamed from: a */
        private Paint f72588a;

        private PaintHolder() {
            this.f72588a = new Paint(1);
        }

        /* JADX INFO: renamed from: a */
        public Paint m66543a() {
            return this.f72588a;
        }

        /* JADX INFO: renamed from: b */
        public PaintHolder m66544b(int i3) {
            this.f72588a.setColor(i3);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public PaintHolder m66545c(Shader shader) {
            this.f72588a.setShader(shader);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public PaintHolder m66546d(float f3) {
            this.f72588a.setStrokeWidth(f3);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public PaintHolder m66547e(Paint.Style style) {
            this.f72588a.setStyle(style);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public PaintHolder m66548f(PorterDuff.Mode mode) {
            this.f72588a.setXfermode(new PorterDuffXfermode(mode));
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Bitmap m66540a(int i3) {
        Paint paintM66543a = m66542c().m66543a();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int iRound = Math.round(i3 / 2.0f);
        for (int i4 = 0; i4 < 2; i4++) {
            int i5 = 0;
            while (i5 < 2) {
                if ((i4 + i5) % 2 == 0) {
                    paintM66543a.setColor(-1);
                } else {
                    paintM66543a.setColor(-3092272);
                }
                int i6 = i5 + 1;
                canvas.drawRect(i4 * iRound, i5 * iRound, (i4 + 1) * iRound, i6 * iRound, paintM66543a);
                i5 = i6;
            }
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static Shader m66541b(int i3) {
        Bitmap bitmapM66540a = m66540a(Math.max(8, (i3 / 2) * 2));
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        return new BitmapShader(bitmapM66540a, tileMode, tileMode);
    }

    /* JADX INFO: renamed from: c */
    public static PaintHolder m66542c() {
        return new PaintHolder();
    }
}
