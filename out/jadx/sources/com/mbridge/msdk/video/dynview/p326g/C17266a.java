package com.mbridge.msdk.video.dynview.p326g;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.g.a */
/* JADX INFO: loaded from: classes14.dex */
public final class C17266a extends ShapeDrawable {

    /* JADX INFO: renamed from: a */
    private int f126090a;

    /* JADX INFO: renamed from: b */
    private float f126091b;

    /* JADX INFO: renamed from: c */
    private float f126092c;

    /* JADX INFO: renamed from: d */
    private int f126093d;

    /* JADX INFO: renamed from: e */
    private int f126094e;

    /* JADX INFO: renamed from: f */
    private Bitmap f126095f;

    /* JADX INFO: renamed from: g */
    private Bitmap f126096g;

    /* JADX INFO: renamed from: h */
    private boolean f126097h;

    /* JADX INFO: renamed from: i */
    private Paint f126098i;

    /* JADX INFO: renamed from: j */
    private Matrix f126099j;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.g.a$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static class a implements b {

        /* JADX INFO: renamed from: a */
        private RectShape f126100a;

        /* JADX INFO: renamed from: b */
        private Bitmap f126101b;

        /* JADX INFO: renamed from: c */
        private Bitmap f126102c;

        /* JADX INFO: renamed from: d */
        private boolean f126103d;

        /* JADX INFO: renamed from: e */
        private int f126104e;

        /* JADX INFO: renamed from: f */
        private int f126105f;

        /* JADX INFO: renamed from: g */
        private int f126106g;

        /* JADX INFO: renamed from: h */
        private float f126107h;

        /* JADX INFO: renamed from: i */
        private float f126108i;

        private a() {
            this.f126105f = 100;
            this.f126106g = 10;
            this.f126100a = new RectShape();
        }

        /* JADX INFO: renamed from: a */
        public final b m115197a(float f3) {
            this.f126107h = f3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final b m115198a(int i3) {
            this.f126104e = i3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.p326g.C17266a.b
        /* JADX INFO: renamed from: a */
        public final b mo115199a(Bitmap bitmap) {
            this.f126101b = bitmap;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.p326g.C17266a.b
        /* JADX INFO: renamed from: a */
        public final b mo115200a(boolean z2) {
            this.f126103d = z2;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C17266a m115201a() {
            return new C17266a(this);
        }

        @Override // com.mbridge.msdk.video.dynview.p326g.C17266a.b
        /* JADX INFO: renamed from: b */
        public final b mo115202b(float f3) {
            this.f126108i = f3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.p326g.C17266a.b
        /* JADX INFO: renamed from: b */
        public final b mo115203b(Bitmap bitmap) {
            this.f126102c = bitmap;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.g.a$b */
    /* JADX INFO: loaded from: classes3.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        b mo115199a(Bitmap bitmap);

        /* JADX INFO: renamed from: a */
        b mo115200a(boolean z2);

        /* JADX INFO: renamed from: b */
        b mo115202b(float f3);

        /* JADX INFO: renamed from: b */
        b mo115203b(Bitmap bitmap);
    }

    private C17266a(a aVar) {
        super(aVar.f126100a);
        this.f126097h = false;
        this.f126095f = aVar.f126101b;
        this.f126096g = aVar.f126102c;
        this.f126097h = aVar.f126103d;
        this.f126090a = aVar.f126104e;
        this.f126093d = aVar.f126105f;
        this.f126094e = aVar.f126106g;
        this.f126091b = aVar.f126107h;
        this.f126092c = aVar.f126108i;
        Paint paint = new Paint();
        this.f126098i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f126098i.setAntiAlias(true);
        this.f126099j = new Matrix();
    }

    /* JADX INFO: renamed from: a */
    public static a m115185a() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    private void m115186a(Canvas canvas, Path path) {
        this.f126098i.setColor(Color.parseColor("#40EAEAEA"));
        canvas.drawPath(path, this.f126098i);
    }

    /* JADX INFO: renamed from: a */
    private void m115187a(Canvas canvas, Path path, Bitmap bitmap) {
        if (canvas == null || path == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            float fMax = Math.max(this.f126091b / bitmap.getWidth(), this.f126092c / bitmap.getHeight());
            if (this.f126099j == null) {
                this.f126099j = new Matrix();
            }
            this.f126099j.reset();
            this.f126099j.preScale(fMax, fMax);
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(this.f126099j);
        this.f126098i.setShader(bitmapShader);
        canvas.drawPath(path, this.f126098i);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f126090a == 1) {
            float f3 = this.f126092c / 2.0f;
            Path path = new Path();
            path.moveTo(0.0f, 0.0f);
            path.lineTo(0.0f, (this.f126093d + f3) - this.f126094e);
            path.lineTo(this.f126091b, (f3 - this.f126093d) - this.f126094e);
            path.lineTo(this.f126091b, 0.0f);
            if (this.f126097h) {
                try {
                    m115186a(canvas, path);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } else {
                Bitmap bitmap = this.f126095f;
                if (bitmap != null && !bitmap.isRecycled()) {
                    try {
                        m115187a(canvas, path, this.f126095f);
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
            }
            Path path2 = new Path();
            path2.moveTo(0.0f, this.f126093d + f3 + this.f126094e);
            path2.lineTo(0.0f, this.f126092c);
            path2.lineTo(this.f126091b, this.f126092c);
            path2.lineTo(this.f126091b, (f3 - this.f126093d) + this.f126094e);
            if (this.f126097h) {
                try {
                    m115186a(canvas, path2);
                    return;
                } catch (Exception e5) {
                    e5.printStackTrace();
                    return;
                }
            }
            Bitmap bitmap2 = this.f126096g;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                return;
            }
            try {
                m115187a(canvas, path2, this.f126096g);
                return;
            } catch (Exception e6) {
                e6.printStackTrace();
                return;
            }
        }
        float f4 = this.f126091b / 2.0f;
        Path path3 = new Path();
        path3.moveTo(0.0f, 0.0f);
        path3.lineTo(0.0f, this.f126092c);
        path3.lineTo((f4 - this.f126093d) - this.f126094e, this.f126092c);
        path3.lineTo((this.f126093d + f4) - this.f126094e, 0.0f);
        if (this.f126097h) {
            try {
                m115186a(canvas, path3);
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        } else {
            Bitmap bitmap3 = this.f126095f;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                try {
                    m115187a(canvas, path3, this.f126095f);
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
            }
        }
        Path path4 = new Path();
        path4.moveTo(this.f126093d + f4 + this.f126094e, 0.0f);
        path4.lineTo(this.f126091b, 0.0f);
        path4.lineTo(this.f126091b, this.f126092c);
        path4.lineTo((f4 - this.f126093d) + this.f126094e, this.f126092c);
        if (this.f126097h) {
            try {
                m115186a(canvas, path4);
                return;
            } catch (Exception e9) {
                e9.printStackTrace();
                return;
            }
        }
        Bitmap bitmap4 = this.f126096g;
        if (bitmap4 == null || bitmap4.isRecycled()) {
            return;
        }
        try {
            m115187a(canvas, path4, this.f126096g);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }
}
