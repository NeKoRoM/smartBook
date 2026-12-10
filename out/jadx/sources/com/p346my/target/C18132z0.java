package com.p346my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.my.target.z0 */
/* JADX INFO: loaded from: classes10.dex */
public class C18132z0 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final int f129642a;

    /* JADX INFO: renamed from: b */
    public final BitmapDrawable f129643b;

    /* JADX INFO: renamed from: c */
    public final int f129644c;

    /* JADX INFO: renamed from: d */
    public final int f129645d;

    /* JADX INFO: renamed from: e */
    public final int f129646e;

    /* JADX INFO: renamed from: f */
    public final Rect f129647f;

    /* JADX INFO: renamed from: g */
    public final Rect f129648g;

    /* JADX INFO: renamed from: h */
    public final Rect f129649h;

    /* JADX INFO: renamed from: i */
    public final Rect f129650i;

    /* JADX INFO: renamed from: j */
    public a f129651j;

    /* JADX INFO: renamed from: k */
    public boolean f129652k;

    /* JADX INFO: renamed from: l */
    public boolean f129653l;

    /* JADX INFO: renamed from: m */
    public int f129654m;

    /* JADX INFO: renamed from: com.my.target.z0$a */
    /* JADX INFO: loaded from: classes11.dex */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo116539c();
    }

    public C18132z0(Context context) {
        super(context);
        this.f129647f = new Rect();
        this.f129648g = new Rect();
        this.f129649h = new Rect();
        this.f129650i = new Rect();
        this.f129654m = 8388661;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(AbstractC17803g0.m116819a(C17881ka.m117180e(context).m117183b(30)));
        this.f129643b = bitmapDrawable;
        bitmapDrawable.setState(FrameLayout.EMPTY_STATE_SET);
        bitmapDrawable.setCallback(this);
        this.f129642a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f129644c = C17881ka.m117156a(50, context);
        this.f129645d = C17881ka.m117156a(30, context);
        this.f129646e = C17881ka.m117156a(8, context);
        setWillNotDraw(false);
    }

    /* JADX INFO: renamed from: a */
    public final void m118380a() {
        playSoundEffect(0);
        a aVar = this.f129651j;
        if (aVar != null) {
            aVar.mo116539c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m118381a(int i3, Rect rect, Rect rect2) {
        Gravity.apply(this.f129654m, i3, i3, rect, rect2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m118382a(int i3, int i4, int i5) {
        Rect rect = this.f129648g;
        return i3 >= rect.left - i5 && i4 >= rect.top - i5 && i3 < rect.right + i5 && i4 < rect.bottom + i5;
    }

    /* JADX INFO: renamed from: b */
    public void m118383b(int i3, Rect rect, Rect rect2) {
        int i4 = this.f129645d;
        Gravity.apply(i3, i4, i4, rect, rect2);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f129652k) {
            this.f129652k = false;
            this.f129647f.set(0, 0, getWidth(), getHeight());
            m118381a(this.f129644c, this.f129647f, this.f129648g);
            this.f129650i.set(this.f129648g);
            Rect rect = this.f129650i;
            int i3 = this.f129646e;
            rect.inset(i3, i3);
            m118381a(this.f129645d, this.f129650i, this.f129649h);
            this.f129643b.setBounds(this.f129649h);
        }
        if (this.f129643b.isVisible()) {
            this.f129643b.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        return m118382a((int) motionEvent.getX(), (int) motionEvent.getY(), 0);
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.f129652k = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x2 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        if (!this.f129643b.isVisible() || !m118382a(x2, y2, this.f129642a)) {
            super.onTouchEvent(motionEvent);
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f129653l = true;
        } else if (action != 1) {
            if (action == 3) {
                this.f129653l = false;
            }
        } else if (this.f129653l) {
            m118380a();
            this.f129653l = false;
        }
        return true;
    }

    @VisibleForTesting
    public void setCloseBounds(@NonNull Rect rect) {
        this.f129648g.set(rect);
    }

    public void setCloseGravity(int i3) {
        this.f129654m = i3;
    }

    public void setCloseVisible(boolean z2) {
        C17881ka.m117165a(this, z2 ? "close_button" : "closeable_layout");
        if (this.f129643b.setVisible(z2, false)) {
            invalidate(this.f129648g);
        }
    }

    public void setOnCloseListener(@Nullable a aVar) {
        this.f129651j = aVar;
    }
}
