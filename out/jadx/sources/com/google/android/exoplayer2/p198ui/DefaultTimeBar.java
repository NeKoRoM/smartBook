package com.google.android.exoplayer2.p198ui;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class DefaultTimeBar extends View implements TimeBar {

    /* JADX INFO: renamed from: A */
    private final Point f79513A;

    /* JADX INFO: renamed from: B */
    private final float f79514B;

    /* JADX INFO: renamed from: C */
    private int f79515C;

    /* JADX INFO: renamed from: D */
    private long f79516D;

    /* JADX INFO: renamed from: E */
    private int f79517E;

    /* JADX INFO: renamed from: F */
    private Rect f79518F;

    /* JADX INFO: renamed from: G */
    private ValueAnimator f79519G;

    /* JADX INFO: renamed from: H */
    private float f79520H;

    /* JADX INFO: renamed from: I */
    private boolean f79521I;

    /* JADX INFO: renamed from: J */
    private boolean f79522J;

    /* JADX INFO: renamed from: K */
    private long f79523K;

    /* JADX INFO: renamed from: L */
    private long f79524L;

    /* JADX INFO: renamed from: M */
    private long f79525M;

    /* JADX INFO: renamed from: N */
    private long f79526N;

    /* JADX INFO: renamed from: O */
    private int f79527O;

    /* JADX INFO: renamed from: P */
    private long[] f79528P;

    /* JADX INFO: renamed from: Q */
    private boolean[] f79529Q;

    /* JADX INFO: renamed from: b */
    private final Rect f79530b;

    /* JADX INFO: renamed from: c */
    private final Rect f79531c;

    /* JADX INFO: renamed from: d */
    private final Rect f79532d;

    /* JADX INFO: renamed from: f */
    private final Rect f79533f;

    /* JADX INFO: renamed from: g */
    private final Paint f79534g;

    /* JADX INFO: renamed from: h */
    private final Paint f79535h;

    /* JADX INFO: renamed from: i */
    private final Paint f79536i;

    /* JADX INFO: renamed from: j */
    private final Paint f79537j;

    /* JADX INFO: renamed from: k */
    private final Paint f79538k;

    /* JADX INFO: renamed from: l */
    private final Paint f79539l;

    /* JADX INFO: renamed from: m */
    private final Drawable f79540m;

    /* JADX INFO: renamed from: n */
    private final int f79541n;

    /* JADX INFO: renamed from: o */
    private final int f79542o;

    /* JADX INFO: renamed from: p */
    private final int f79543p;

    /* JADX INFO: renamed from: q */
    private final int f79544q;

    /* JADX INFO: renamed from: r */
    private final int f79545r;

    /* JADX INFO: renamed from: s */
    private final int f79546s;

    /* JADX INFO: renamed from: t */
    private final int f79547t;

    /* JADX INFO: renamed from: u */
    private final int f79548u;

    /* JADX INFO: renamed from: v */
    private final int f79549v;

    /* JADX INFO: renamed from: w */
    private final StringBuilder f79550w;

    /* JADX INFO: renamed from: x */
    private final Formatter f79551x;

    /* JADX INFO: renamed from: y */
    private final Runnable f79552y;

    /* JADX INFO: renamed from: z */
    private final CopyOnWriteArraySet f79553z;

    /* JADX INFO: renamed from: b */
    private void m72866b(Canvas canvas) {
        int i3;
        if (this.f79524L <= 0) {
            return;
        }
        Rect rect = this.f79533f;
        int iM74050q = Util.m74050q(rect.right, rect.left, this.f79531c.right);
        int iCenterY = this.f79533f.centerY();
        Drawable drawable = this.f79540m;
        if (drawable == null) {
            if (this.f79522J || isFocused()) {
                i3 = this.f79547t;
            } else {
                i3 = isEnabled() ? this.f79545r : this.f79546s;
            }
            canvas.drawCircle(iM74050q, iCenterY, (int) ((i3 * this.f79520H) / 2.0f), this.f79539l);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f79520H)) / 2;
        int intrinsicHeight = ((int) (this.f79540m.getIntrinsicHeight() * this.f79520H)) / 2;
        this.f79540m.setBounds(iM74050q - intrinsicWidth, iCenterY - intrinsicHeight, iM74050q + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f79540m.draw(canvas);
    }

    /* JADX INFO: renamed from: c */
    private void m72867c(Canvas canvas) {
        int iHeight = this.f79531c.height();
        int iCenterY = this.f79531c.centerY() - (iHeight / 2);
        int i3 = iHeight + iCenterY;
        if (this.f79524L <= 0) {
            Rect rect = this.f79531c;
            canvas.drawRect(rect.left, iCenterY, rect.right, i3, this.f79536i);
            return;
        }
        Rect rect2 = this.f79532d;
        int i4 = rect2.left;
        int i5 = rect2.right;
        int iMax = Math.max(Math.max(this.f79531c.left, i5), this.f79533f.right);
        int i6 = this.f79531c.right;
        if (iMax < i6) {
            canvas.drawRect(iMax, iCenterY, i6, i3, this.f79536i);
        }
        int iMax2 = Math.max(i4, this.f79533f.right);
        if (i5 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i5, i3, this.f79535h);
        }
        if (this.f79533f.width() > 0) {
            Rect rect3 = this.f79533f;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i3, this.f79534g);
        }
        if (this.f79527O == 0) {
            return;
        }
        long[] jArr = (long[]) Assertions.m73586e(this.f79528P);
        boolean[] zArr = (boolean[]) Assertions.m73586e(this.f79529Q);
        int i7 = this.f79544q / 2;
        for (int i8 = 0; i8 < this.f79527O; i8++) {
            int iWidth = ((int) ((((long) this.f79531c.width()) * Util.m74052r(jArr[i8], 0L, this.f79524L)) / this.f79524L)) - i7;
            Rect rect4 = this.f79531c;
            int iMin = rect4.left + Math.min(rect4.width() - this.f79544q, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.f79544q, i3, zArr[i8] ? this.f79538k : this.f79537j);
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m72868e(float f3, float f4) {
        return this.f79530b.contains((int) f3, (int) f4);
    }

    /* JADX INFO: renamed from: f */
    private void m72869f(float f3) {
        Rect rect = this.f79533f;
        Rect rect2 = this.f79531c;
        rect.right = Util.m74050q((int) f3, rect2.left, rect2.right);
    }

    /* JADX INFO: renamed from: g */
    private static int m72870g(float f3, int i3) {
        return (int) (i3 / f3);
    }

    private long getPositionIncrement() {
        long j3 = this.f79516D;
        if (j3 != C16907C.TIME_UNSET) {
            return j3;
        }
        long j4 = this.f79524L;
        if (j4 == C16907C.TIME_UNSET) {
            return 0L;
        }
        return j4 / ((long) this.f79515C);
    }

    private String getProgressText() {
        return Util.m74019d0(this.f79550w, this.f79551x, this.f79525M);
    }

    private long getScrubberPosition() {
        if (this.f79531c.width() <= 0 || this.f79524L == C16907C.TIME_UNSET) {
            return 0L;
        }
        return (((long) this.f79533f.width()) * this.f79524L) / ((long) this.f79531c.width());
    }

    /* JADX INFO: renamed from: h */
    private Point m72871h(MotionEvent motionEvent) {
        this.f79513A.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f79513A;
    }

    /* JADX INFO: renamed from: i */
    private boolean m72872i(long j3) {
        long j4 = this.f79524L;
        if (j4 <= 0) {
            return false;
        }
        long j5 = this.f79522J ? this.f79523K : this.f79525M;
        long jM74052r = Util.m74052r(j5 + j3, 0L, j4);
        if (jM74052r == j5) {
            return false;
        }
        if (this.f79522J) {
            m72879q(jM74052r);
        } else {
            m72875m(jM74052r);
        }
        m72877o();
        return true;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m72873j(Drawable drawable, int i3) {
        return Util.f80617a >= 23 && drawable.setLayoutDirection(i3);
    }

    /* JADX INFO: renamed from: k */
    private void m72874k(int i3, int i4) {
        Rect rect = this.f79518F;
        if (rect != null && rect.width() == i3 && this.f79518F.height() == i4) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i3, i4);
        this.f79518F = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    /* JADX INFO: renamed from: m */
    private void m72875m(long j3) {
        this.f79523K = j3;
        this.f79522J = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.f79553z.iterator();
        while (it.hasNext()) {
            ((TimeBar.OnScrubListener) it.next()).mo72935s(this, j3);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m72876n(boolean z2) {
        removeCallbacks(this.f79552y);
        this.f79522J = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.f79553z.iterator();
        while (it.hasNext()) {
            ((TimeBar.OnScrubListener) it.next()).mo72933l(this, this.f79523K, z2);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m72877o() {
        this.f79532d.set(this.f79531c);
        this.f79533f.set(this.f79531c);
        long j3 = this.f79522J ? this.f79523K : this.f79525M;
        if (this.f79524L > 0) {
            int iWidth = (int) ((((long) this.f79531c.width()) * this.f79526N) / this.f79524L);
            Rect rect = this.f79532d;
            Rect rect2 = this.f79531c;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f79531c.width()) * j3) / this.f79524L);
            Rect rect3 = this.f79533f;
            Rect rect4 = this.f79531c;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f79532d;
            int i3 = this.f79531c.left;
            rect5.right = i3;
            this.f79533f.right = i3;
        }
        invalidate(this.f79530b);
    }

    /* JADX INFO: renamed from: p */
    private void m72878p() {
        Drawable drawable = this.f79540m;
        if (drawable != null && drawable.isStateful() && this.f79540m.setState(getDrawableState())) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: q */
    private void m72879q(long j3) {
        if (this.f79523K == j3) {
            return;
        }
        this.f79523K = j3;
        Iterator it = this.f79553z.iterator();
        while (it.hasNext()) {
            ((TimeBar.OnScrubListener) it.next()).mo72934r(this, j3);
        }
    }

    @Override // com.google.android.exoplayer2.p198ui.TimeBar
    /* JADX INFO: renamed from: a */
    public void mo72880a(long[] jArr, boolean[] zArr, int i3) {
        Assertions.m73582a(i3 == 0 || !(jArr == null || zArr == null));
        this.f79527O = i3;
        this.f79528P = jArr;
        this.f79529Q = zArr;
        m72877o();
    }

    /* JADX INFO: renamed from: d */
    public void m72881d(long j3) {
        if (this.f79519G.isStarted()) {
            this.f79519G.cancel();
        }
        this.f79519G.setFloatValues(this.f79520H, 0.0f);
        this.f79519G.setDuration(j3);
        this.f79519G.start();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m72878p();
    }

    @Override // com.google.android.exoplayer2.p198ui.TimeBar
    public long getPreferredUpdateDelay() {
        int iM72870g = m72870g(this.f79514B, this.f79531c.width());
        if (iM72870g != 0) {
            long j3 = this.f79524L;
            if (j3 != 0 && j3 != C16907C.TIME_UNSET) {
                return j3 / ((long) iM72870g);
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f79540m;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m72882l(long j3) {
        if (this.f79519G.isStarted()) {
            this.f79519G.cancel();
        }
        this.f79521I = false;
        this.f79519G.setFloatValues(this.f79520H, 1.0f);
        this.f79519G.setDuration(j3);
        this.f79519G.start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m72867c(canvas);
        m72866b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z2, int i3, Rect rect) {
        super.onFocusChanged(z2, i3, rect);
        if (!this.f79522J || z2) {
            return;
        }
        m72876n(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f79524L <= 0) {
            return;
        }
        if (Util.f80617a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(Segment.SIZE);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i3 != 66) {
                switch (i3) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (m72872i(positionIncrement)) {
                            removeCallbacks(this.f79552y);
                            postDelayed(this.f79552y, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (m72872i(positionIncrement)) {
                            removeCallbacks(this.f79552y);
                            postDelayed(this.f79552y, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.f79522J) {
                            m72876n(false);
                            return true;
                        }
                        break;
                }
            } else if (this.f79522J) {
                m72876n(false);
                return true;
            }
        }
        return super.onKeyDown(i3, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int paddingBottom;
        int iMax;
        int i7 = i5 - i3;
        int i8 = i6 - i4;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i7 - getPaddingRight();
        int i9 = this.f79521I ? 0 : this.f79548u;
        if (this.f79543p == 1) {
            paddingBottom = (i8 - getPaddingBottom()) - this.f79542o;
            int paddingBottom2 = i8 - getPaddingBottom();
            int i10 = this.f79541n;
            iMax = (paddingBottom2 - i10) - Math.max(i9 - (i10 / 2), 0);
        } else {
            paddingBottom = (i8 - this.f79542o) / 2;
            iMax = (i8 - this.f79541n) / 2;
        }
        this.f79530b.set(paddingLeft, paddingBottom, paddingRight, this.f79542o + paddingBottom);
        Rect rect = this.f79531c;
        Rect rect2 = this.f79530b;
        rect.set(rect2.left + i9, iMax, rect2.right - i9, this.f79541n + iMax);
        if (Util.f80617a >= 29) {
            m72874k(i7, i8);
        }
        m72877o();
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode == 0) {
            size = this.f79542o;
        } else if (mode != 1073741824) {
            size = Math.min(this.f79542o, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i3), size);
        m72878p();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
        Drawable drawable = this.f79540m;
        if (drawable == null || !m72873j(drawable, i3)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.f79524L > 0) {
            Point pointM72871h = m72871h(motionEvent);
            int i3 = pointM72871h.x;
            int i4 = pointM72871h.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f3 = i3;
                if (m72868e(f3, i4)) {
                    m72869f(f3);
                    m72875m(getScrubberPosition());
                    m72877o();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.f79522J) {
                    m72876n(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.f79522J) {
                        m72876n(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.f79522J) {
                if (i4 < this.f79549v) {
                    int i5 = this.f79517E;
                    m72869f(i5 + ((i3 - i5) / 3));
                } else {
                    this.f79517E = i3;
                    m72869f(i3);
                }
                m72879q(getScrubberPosition());
                m72877o();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i3, Bundle bundle) {
        if (super.performAccessibilityAction(i3, bundle)) {
            return true;
        }
        if (this.f79524L <= 0) {
            return false;
        }
        if (i3 == 8192) {
            if (m72872i(-getPositionIncrement())) {
                m72876n(false);
            }
        } else {
            if (i3 != 4096) {
                return false;
            }
            if (m72872i(getPositionIncrement())) {
                m72876n(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(@ColorInt int i3) {
        this.f79537j.setColor(i3);
        invalidate(this.f79530b);
    }

    public void setBufferedColor(@ColorInt int i3) {
        this.f79535h.setColor(i3);
        invalidate(this.f79530b);
    }

    @Override // com.google.android.exoplayer2.p198ui.TimeBar
    public void setBufferedPosition(long j3) {
        if (this.f79526N == j3) {
            return;
        }
        this.f79526N = j3;
        m72877o();
    }

    @Override // com.google.android.exoplayer2.p198ui.TimeBar
    public void setDuration(long j3) {
        if (this.f79524L == j3) {
            return;
        }
        this.f79524L = j3;
        if (this.f79522J && j3 == C16907C.TIME_UNSET) {
            m72876n(true);
        }
        m72877o();
    }

    @Override // android.view.View, com.google.android.exoplayer2.p198ui.TimeBar
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        if (!this.f79522J || z2) {
            return;
        }
        m72876n(true);
    }

    public void setKeyCountIncrement(int i3) {
        Assertions.m73582a(i3 > 0);
        this.f79515C = i3;
        this.f79516D = C16907C.TIME_UNSET;
    }

    public void setKeyTimeIncrement(long j3) {
        Assertions.m73582a(j3 > 0);
        this.f79515C = -1;
        this.f79516D = j3;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i3) {
        this.f79538k.setColor(i3);
        invalidate(this.f79530b);
    }

    public void setPlayedColor(@ColorInt int i3) {
        this.f79534g.setColor(i3);
        invalidate(this.f79530b);
    }

    @Override // com.google.android.exoplayer2.p198ui.TimeBar
    public void setPosition(long j3) {
        if (this.f79525M == j3) {
            return;
        }
        this.f79525M = j3;
        setContentDescription(getProgressText());
        m72877o();
    }

    public void setScrubberColor(@ColorInt int i3) {
        this.f79539l.setColor(i3);
        invalidate(this.f79530b);
    }

    public void setUnplayedColor(@ColorInt int i3) {
        this.f79536i.setColor(i3);
        invalidate(this.f79530b);
    }
}
