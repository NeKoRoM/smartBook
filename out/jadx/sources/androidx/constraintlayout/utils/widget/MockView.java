package androidx.constraintlayout.utils.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
public class MockView extends View {

    /* JADX INFO: renamed from: b */
    private Paint f33894b;

    /* JADX INFO: renamed from: c */
    private Paint f33895c;

    /* JADX INFO: renamed from: d */
    private Paint f33896d;

    /* JADX INFO: renamed from: f */
    private boolean f33897f;

    /* JADX INFO: renamed from: g */
    private boolean f33898g;

    /* JADX INFO: renamed from: h */
    protected String f33899h;

    /* JADX INFO: renamed from: i */
    private Rect f33900i;

    /* JADX INFO: renamed from: j */
    private int f33901j;

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f33897f) {
            width--;
            height--;
            float f3 = width;
            float f4 = height;
            canvas.drawLine(0.0f, 0.0f, f3, f4, this.f33894b);
            canvas.drawLine(0.0f, f4, f3, 0.0f, this.f33894b);
            canvas.drawLine(0.0f, 0.0f, f3, 0.0f, this.f33894b);
            canvas.drawLine(f3, 0.0f, f3, f4, this.f33894b);
            canvas.drawLine(f3, f4, 0.0f, f4, this.f33894b);
            canvas.drawLine(0.0f, f4, 0.0f, 0.0f, this.f33894b);
        }
        String str = this.f33899h;
        if (str == null || !this.f33898g) {
            return;
        }
        this.f33895c.getTextBounds(str, 0, str.length(), this.f33900i);
        float fWidth = (width - this.f33900i.width()) / 2.0f;
        float fHeight = ((height - this.f33900i.height()) / 2.0f) + this.f33900i.height();
        this.f33900i.offset((int) fWidth, (int) fHeight);
        Rect rect = this.f33900i;
        int i3 = rect.left;
        int i4 = this.f33901j;
        rect.set(i3 - i4, rect.top - i4, rect.right + i4, rect.bottom + i4);
        canvas.drawRect(this.f33900i, this.f33896d);
        canvas.drawText(this.f33899h, fWidth, fHeight, this.f33895c);
    }
}
