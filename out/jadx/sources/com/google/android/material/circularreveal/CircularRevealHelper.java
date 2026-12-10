package com.google.android.material.circularreveal;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.math.MathUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class CircularRevealHelper {

    /* JADX INFO: renamed from: j */
    public static final int f82883j = 2;

    /* JADX INFO: renamed from: a */
    private final Delegate f82884a;

    /* JADX INFO: renamed from: b */
    private final View f82885b;

    /* JADX INFO: renamed from: c */
    private final Path f82886c;

    /* JADX INFO: renamed from: d */
    private final Paint f82887d;

    /* JADX INFO: renamed from: e */
    private final Paint f82888e;

    /* JADX INFO: renamed from: f */
    private CircularRevealWidget.RevealInfo f82889f;

    /* JADX INFO: renamed from: g */
    private Drawable f82890g;

    /* JADX INFO: renamed from: h */
    private boolean f82891h;

    /* JADX INFO: renamed from: i */
    private boolean f82892i;

    public interface Delegate {
        /* JADX INFO: renamed from: b */
        void mo75813b(Canvas canvas);

        /* JADX INFO: renamed from: c */
        boolean mo75814c();
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Strategy {
    }

    /* JADX INFO: renamed from: d */
    private void m75816d(Canvas canvas) {
        if (m75820o()) {
            Rect bounds = this.f82890g.getBounds();
            float fWidth = this.f82889f.f82899a - (bounds.width() / 2.0f);
            float fHeight = this.f82889f.f82900b - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.f82890g.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    /* JADX INFO: renamed from: g */
    private float m75817g(CircularRevealWidget.RevealInfo revealInfo) {
        return MathUtils.m77068b(revealInfo.f82899a, revealInfo.f82900b, 0.0f, 0.0f, this.f82885b.getWidth(), this.f82885b.getHeight());
    }

    /* JADX INFO: renamed from: i */
    private void m75818i() {
        if (f82883j == 1) {
            this.f82886c.rewind();
            CircularRevealWidget.RevealInfo revealInfo = this.f82889f;
            if (revealInfo != null) {
                this.f82886c.addCircle(revealInfo.f82899a, revealInfo.f82900b, revealInfo.f82901c, Path.Direction.CW);
            }
        }
        this.f82885b.invalidate();
    }

    /* JADX INFO: renamed from: n */
    private boolean m75819n() {
        CircularRevealWidget.RevealInfo revealInfo = this.f82889f;
        boolean z2 = revealInfo == null || revealInfo.m75837a();
        if (f82883j == 0) {
            return !z2 && this.f82892i;
        }
        return !z2;
    }

    /* JADX INFO: renamed from: o */
    private boolean m75820o() {
        return (this.f82891h || this.f82890g == null || this.f82889f == null) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    private boolean m75821p() {
        return (this.f82891h || Color.alpha(this.f82888e.getColor()) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public void m75822a() {
        if (f82883j == 0) {
            this.f82891h = true;
            this.f82892i = false;
            this.f82885b.buildDrawingCache();
            Bitmap drawingCache = this.f82885b.getDrawingCache();
            if (drawingCache == null && this.f82885b.getWidth() != 0 && this.f82885b.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.f82885b.getWidth(), this.f82885b.getHeight(), Bitmap.Config.ARGB_8888);
                this.f82885b.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.f82887d;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.f82891h = false;
            this.f82892i = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m75823b() {
        if (f82883j == 0) {
            this.f82892i = false;
            this.f82885b.destroyDrawingCache();
            this.f82887d.setShader(null);
            this.f82885b.invalidate();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m75824c(Canvas canvas) {
        if (m75819n()) {
            int i3 = f82883j;
            if (i3 == 0) {
                CircularRevealWidget.RevealInfo revealInfo = this.f82889f;
                canvas.drawCircle(revealInfo.f82899a, revealInfo.f82900b, revealInfo.f82901c, this.f82887d);
                if (m75821p()) {
                    CircularRevealWidget.RevealInfo revealInfo2 = this.f82889f;
                    canvas.drawCircle(revealInfo2.f82899a, revealInfo2.f82900b, revealInfo2.f82901c, this.f82888e);
                }
            } else if (i3 == 1) {
                int iSave = canvas.save();
                canvas.clipPath(this.f82886c);
                this.f82884a.mo75813b(canvas);
                if (m75821p()) {
                    canvas.drawRect(0.0f, 0.0f, this.f82885b.getWidth(), this.f82885b.getHeight(), this.f82888e);
                }
                canvas.restoreToCount(iSave);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("Unsupported strategy " + i3);
                }
                this.f82884a.mo75813b(canvas);
                if (m75821p()) {
                    canvas.drawRect(0.0f, 0.0f, this.f82885b.getWidth(), this.f82885b.getHeight(), this.f82888e);
                }
            }
        } else {
            this.f82884a.mo75813b(canvas);
            if (m75821p()) {
                canvas.drawRect(0.0f, 0.0f, this.f82885b.getWidth(), this.f82885b.getHeight(), this.f82888e);
            }
        }
        m75816d(canvas);
    }

    /* JADX INFO: renamed from: e */
    public Drawable m75825e() {
        return this.f82890g;
    }

    /* JADX INFO: renamed from: f */
    public int m75826f() {
        return this.f82888e.getColor();
    }

    /* JADX INFO: renamed from: h */
    public CircularRevealWidget.RevealInfo m75827h() {
        CircularRevealWidget.RevealInfo revealInfo = this.f82889f;
        if (revealInfo == null) {
            return null;
        }
        CircularRevealWidget.RevealInfo revealInfo2 = new CircularRevealWidget.RevealInfo(revealInfo);
        if (revealInfo2.m75837a()) {
            revealInfo2.f82901c = m75817g(revealInfo2);
        }
        return revealInfo2;
    }

    /* JADX INFO: renamed from: j */
    public boolean m75828j() {
        return this.f82884a.mo75814c() && !m75819n();
    }

    /* JADX INFO: renamed from: k */
    public void m75829k(Drawable drawable) {
        this.f82890g = drawable;
        this.f82885b.invalidate();
    }

    /* JADX INFO: renamed from: l */
    public void m75830l(int i3) {
        this.f82888e.setColor(i3);
        this.f82885b.invalidate();
    }

    /* JADX INFO: renamed from: m */
    public void m75831m(CircularRevealWidget.RevealInfo revealInfo) {
        if (revealInfo == null) {
            this.f82889f = null;
        } else {
            CircularRevealWidget.RevealInfo revealInfo2 = this.f82889f;
            if (revealInfo2 == null) {
                this.f82889f = new CircularRevealWidget.RevealInfo(revealInfo);
            } else {
                revealInfo2.m75839c(revealInfo);
            }
            if (MathUtils.m77069c(revealInfo.f82901c, m75817g(revealInfo), 1.0E-4f)) {
                this.f82889f.f82901c = Float.MAX_VALUE;
            }
        }
        m75818i();
    }
}
