package com.applovin.exoplayer2.p036ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import com.applovin.impl.AbstractC4198b1;
import com.applovin.impl.AbstractC5288xp;
import com.applovin.sdk.C5388R;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import okio.Segment;

/* JADX INFO: renamed from: com.applovin.exoplayer2.ui.b */
/* JADX INFO: loaded from: classes14.dex */
public class C4100b extends View implements InterfaceC4107i {

    /* JADX INFO: renamed from: A */
    private final float f52606A;

    /* JADX INFO: renamed from: B */
    private int f52607B;

    /* JADX INFO: renamed from: C */
    private long f52608C;

    /* JADX INFO: renamed from: D */
    private int f52609D;

    /* JADX INFO: renamed from: E */
    private Rect f52610E;

    /* JADX INFO: renamed from: F */
    private ValueAnimator f52611F;

    /* JADX INFO: renamed from: G */
    private float f52612G;

    /* JADX INFO: renamed from: H */
    private boolean f52613H;

    /* JADX INFO: renamed from: I */
    private boolean f52614I;

    /* JADX INFO: renamed from: J */
    private long f52615J;

    /* JADX INFO: renamed from: K */
    private long f52616K;

    /* JADX INFO: renamed from: L */
    private long f52617L;

    /* JADX INFO: renamed from: M */
    private long f52618M;

    /* JADX INFO: renamed from: N */
    private int f52619N;

    /* JADX INFO: renamed from: O */
    private long[] f52620O;

    /* JADX INFO: renamed from: P */
    private boolean[] f52621P;

    /* JADX INFO: renamed from: a */
    private final Rect f52622a;

    /* JADX INFO: renamed from: b */
    private final Rect f52623b;

    /* JADX INFO: renamed from: c */
    private final Rect f52624c;

    /* JADX INFO: renamed from: d */
    private final Rect f52625d;

    /* JADX INFO: renamed from: f */
    private final Paint f52626f;

    /* JADX INFO: renamed from: g */
    private final Paint f52627g;

    /* JADX INFO: renamed from: h */
    private final Paint f52628h;

    /* JADX INFO: renamed from: i */
    private final Paint f52629i;

    /* JADX INFO: renamed from: j */
    private final Paint f52630j;

    /* JADX INFO: renamed from: k */
    private final Paint f52631k;

    /* JADX INFO: renamed from: l */
    private final Drawable f52632l;

    /* JADX INFO: renamed from: m */
    private final int f52633m;

    /* JADX INFO: renamed from: n */
    private final int f52634n;

    /* JADX INFO: renamed from: o */
    private final int f52635o;

    /* JADX INFO: renamed from: p */
    private final int f52636p;

    /* JADX INFO: renamed from: q */
    private final int f52637q;

    /* JADX INFO: renamed from: r */
    private final int f52638r;

    /* JADX INFO: renamed from: s */
    private final int f52639s;

    /* JADX INFO: renamed from: t */
    private final int f52640t;

    /* JADX INFO: renamed from: u */
    private final int f52641u;

    /* JADX INFO: renamed from: v */
    private final StringBuilder f52642v;

    /* JADX INFO: renamed from: w */
    private final Formatter f52643w;

    /* JADX INFO: renamed from: x */
    private final Runnable f52644x;

    /* JADX INFO: renamed from: y */
    private final CopyOnWriteArraySet f52645y;

    /* JADX INFO: renamed from: z */
    private final Point f52646z;

    public C4100b(Context context, AttributeSet attributeSet, int i3, AttributeSet attributeSet2) {
        this(context, attributeSet, i3, attributeSet2, 0);
    }

    public C4100b(Context context, AttributeSet attributeSet, int i3, AttributeSet attributeSet2, int i4) {
        super(context, attributeSet, i3);
        this.f52622a = new Rect();
        this.f52623b = new Rect();
        this.f52624c = new Rect();
        this.f52625d = new Rect();
        Paint paint = new Paint();
        this.f52626f = paint;
        Paint paint2 = new Paint();
        this.f52627g = paint2;
        Paint paint3 = new Paint();
        this.f52628h = paint3;
        Paint paint4 = new Paint();
        this.f52629i = paint4;
        Paint paint5 = new Paint();
        this.f52630j = paint5;
        Paint paint6 = new Paint();
        this.f52631k = paint6;
        paint6.setAntiAlias(true);
        this.f52645y = new CopyOnWriteArraySet();
        this.f52646z = new Point();
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f52606A = f3;
        this.f52641u = m45556a(f3, -50);
        int iM45556a = m45556a(f3, 4);
        int iM45556a2 = m45556a(f3, 26);
        int iM45556a3 = m45556a(f3, 4);
        int iM45556a4 = m45556a(f3, 12);
        int iM45556a5 = m45556a(f3, 0);
        int iM45556a6 = m45556a(f3, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C5388R.styleable.AppLovinDefaultTimeBar, i3, i4);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C5388R.styleable.AppLovinDefaultTimeBar_al_scrubber_drawable);
                this.f52632l = drawable;
                if (drawable != null) {
                    m45567a(drawable);
                    iM45556a2 = Math.max(drawable.getMinimumHeight(), iM45556a2);
                }
                this.f52633m = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5388R.styleable.AppLovinDefaultTimeBar_al_bar_height, iM45556a);
                this.f52634n = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5388R.styleable.AppLovinDefaultTimeBar_al_touch_target_height, iM45556a2);
                this.f52635o = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinDefaultTimeBar_al_bar_gravity, 0);
                this.f52636p = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5388R.styleable.AppLovinDefaultTimeBar_al_ad_marker_width, iM45556a3);
                this.f52637q = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5388R.styleable.AppLovinDefaultTimeBar_al_scrubber_enabled_size, iM45556a4);
                this.f52638r = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5388R.styleable.AppLovinDefaultTimeBar_al_scrubber_disabled_size, iM45556a5);
                this.f52639s = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5388R.styleable.AppLovinDefaultTimeBar_al_scrubber_dragged_size, iM45556a6);
                int i5 = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinDefaultTimeBar_al_played_color, -1);
                int i6 = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinDefaultTimeBar_al_scrubber_color, -1);
                int i7 = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinDefaultTimeBar_al_buffered_color, -855638017);
                int i8 = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinDefaultTimeBar_al_unplayed_color, 872415231);
                int i9 = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinDefaultTimeBar_al_ad_marker_color, -1291845888);
                int i10 = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinDefaultTimeBar_al_played_ad_marker_color, 872414976);
                paint.setColor(i5);
                paint6.setColor(i6);
                paint2.setColor(i7);
                paint3.setColor(i8);
                paint4.setColor(i9);
                paint5.setColor(i10);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.f52633m = iM45556a;
            this.f52634n = iM45556a2;
            this.f52635o = 0;
            this.f52636p = iM45556a3;
            this.f52637q = iM45556a4;
            this.f52638r = iM45556a5;
            this.f52639s = iM45556a6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f52632l = null;
        }
        StringBuilder sb = new StringBuilder();
        this.f52642v = sb;
        this.f52643w = new Formatter(sb, Locale.getDefault());
        this.f52644x = new Runnable() { // from class: com.applovin.exoplayer2.ui.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f52787b.m45558a();
            }
        };
        Drawable drawable2 = this.f52632l;
        if (drawable2 != null) {
            this.f52640t = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f52640t = (Math.max(this.f52638r, Math.max(this.f52637q, this.f52639s)) + 1) / 2;
        }
        this.f52612G = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f52611F = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.applovin.exoplayer2.ui.m
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f52788a.m45561a(valueAnimator2);
            }
        });
        this.f52616K = C16907C.TIME_UNSET;
        this.f52608C = C16907C.TIME_UNSET;
        this.f52607B = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m45556a(float f3, int i3) {
        return (int) ((i3 * f3) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    private Point m45557a(MotionEvent motionEvent) {
        this.f52646z.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f52646z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m45558a() {
        m45564a(false);
    }

    /* JADX INFO: renamed from: a */
    private void m45559a(float f3) {
        Rect rect = this.f52625d;
        Rect rect2 = this.f52623b;
        rect.right = AbstractC5288xp.m53913a((int) f3, rect2.left, rect2.right);
    }

    /* JADX INFO: renamed from: a */
    private void m45560a(int i3, int i4) {
        Rect rect = this.f52610E;
        if (rect != null && rect.width() == i3 && this.f52610E.height() == i4) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i3, i4);
        this.f52610E = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m45561a(ValueAnimator valueAnimator) {
        this.f52612G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.f52622a);
    }

    /* JADX INFO: renamed from: a */
    private void m45562a(Canvas canvas) {
        int i3;
        if (this.f52616K <= 0) {
            return;
        }
        Rect rect = this.f52625d;
        int iM53913a = AbstractC5288xp.m53913a(rect.right, rect.left, this.f52623b.right);
        int iCenterY = this.f52625d.centerY();
        Drawable drawable = this.f52632l;
        if (drawable == null) {
            if (this.f52614I || isFocused()) {
                i3 = this.f52639s;
            } else {
                i3 = isEnabled() ? this.f52637q : this.f52638r;
            }
            canvas.drawCircle(iM53913a, iCenterY, (int) ((i3 * this.f52612G) / 2.0f), this.f52631k);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f52612G)) / 2;
        int intrinsicHeight = ((int) (this.f52632l.getIntrinsicHeight() * this.f52612G)) / 2;
        this.f52632l.setBounds(iM53913a - intrinsicWidth, iCenterY - intrinsicHeight, iM53913a + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f52632l.draw(canvas);
    }

    /* JADX INFO: renamed from: a */
    private void m45564a(boolean z2) {
        removeCallbacks(this.f52644x);
        this.f52614I = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.f52645y.iterator();
        while (it.hasNext()) {
            ((InterfaceC4107i.a) it.next()).mo45633a(this, this.f52615J, z2);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m45565a(float f3, float f4) {
        return this.f52622a.contains((int) f3, (int) f4);
    }

    /* JADX INFO: renamed from: a */
    private boolean m45566a(long j3) {
        long j4 = this.f52616K;
        if (j4 <= 0) {
            return false;
        }
        long j5 = this.f52614I ? this.f52615J : this.f52617L;
        long jM53964b = AbstractC5288xp.m53964b(j5 + j3, 0L, j4);
        if (jM53964b == j5) {
            return false;
        }
        if (this.f52614I) {
            m45575c(jM53964b);
        } else {
            m45571b(jM53964b);
        }
        m45570b();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m45567a(Drawable drawable) {
        return AbstractC5288xp.f60487a >= 23 && m45568a(drawable, getLayoutDirection());
    }

    /* JADX INFO: renamed from: a */
    private static boolean m45568a(Drawable drawable, int i3) {
        return AbstractC5288xp.f60487a >= 23 && drawable.setLayoutDirection(i3);
    }

    /* JADX INFO: renamed from: b */
    private static int m45569b(float f3, int i3) {
        return (int) (i3 / f3);
    }

    /* JADX INFO: renamed from: b */
    private void m45570b() {
        this.f52624c.set(this.f52623b);
        this.f52625d.set(this.f52623b);
        long j3 = this.f52614I ? this.f52615J : this.f52617L;
        if (this.f52616K > 0) {
            int iWidth = (int) ((((long) this.f52623b.width()) * this.f52618M) / this.f52616K);
            Rect rect = this.f52624c;
            Rect rect2 = this.f52623b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f52623b.width()) * j3) / this.f52616K);
            Rect rect3 = this.f52625d;
            Rect rect4 = this.f52623b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f52624c;
            int i3 = this.f52623b.left;
            rect5.right = i3;
            this.f52625d.right = i3;
        }
        invalidate(this.f52622a);
    }

    /* JADX INFO: renamed from: b */
    private void m45571b(long j3) {
        this.f52615J = j3;
        this.f52614I = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.f52645y.iterator();
        while (it.hasNext()) {
            ((InterfaceC4107i.a) it.next()).mo45632a(this, j3);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m45572b(Canvas canvas) {
        int iHeight = this.f52623b.height();
        int iCenterY = this.f52623b.centerY() - (iHeight / 2);
        int i3 = iHeight + iCenterY;
        if (this.f52616K <= 0) {
            Rect rect = this.f52623b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i3, this.f52628h);
            return;
        }
        Rect rect2 = this.f52624c;
        int i4 = rect2.left;
        int i5 = rect2.right;
        int iMax = Math.max(Math.max(this.f52623b.left, i5), this.f52625d.right);
        int i6 = this.f52623b.right;
        if (iMax < i6) {
            canvas.drawRect(iMax, iCenterY, i6, i3, this.f52628h);
        }
        int iMax2 = Math.max(i4, this.f52625d.right);
        if (i5 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i5, i3, this.f52627g);
        }
        if (this.f52625d.width() > 0) {
            Rect rect3 = this.f52625d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i3, this.f52626f);
        }
        if (this.f52619N == 0) {
            return;
        }
        long[] jArr = (long[]) AbstractC4198b1.m46363a(this.f52620O);
        boolean[] zArr = (boolean[]) AbstractC4198b1.m46363a(this.f52621P);
        int i7 = this.f52636p / 2;
        for (int i8 = 0; i8 < this.f52619N; i8++) {
            int iWidth = ((int) ((((long) this.f52623b.width()) * AbstractC5288xp.m53964b(jArr[i8], 0L, this.f52616K)) / this.f52616K)) - i7;
            Rect rect4 = this.f52623b;
            int iMin = rect4.left + Math.min(rect4.width() - this.f52636p, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.f52636p, i3, zArr[i8] ? this.f52630j : this.f52629i);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m45574c() {
        Drawable drawable = this.f52632l;
        if (drawable != null && drawable.isStateful() && this.f52632l.setState(getDrawableState())) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m45575c(long j3) {
        if (this.f52615J == j3) {
            return;
        }
        this.f52615J = j3;
        Iterator it = this.f52645y.iterator();
        while (it.hasNext()) {
            ((InterfaceC4107i.a) it.next()).mo45634b(this, j3);
        }
    }

    private long getPositionIncrement() {
        long j3 = this.f52608C;
        if (j3 != C16907C.TIME_UNSET) {
            return j3;
        }
        long j4 = this.f52616K;
        if (j4 == C16907C.TIME_UNSET) {
            return 0L;
        }
        return j4 / ((long) this.f52607B);
    }

    private String getProgressText() {
        return AbstractC5288xp.m53935a(this.f52642v, this.f52643w, this.f52617L);
    }

    private long getScrubberPosition() {
        if (this.f52623b.width() <= 0 || this.f52616K == C16907C.TIME_UNSET) {
            return 0L;
        }
        return (((long) this.f52625d.width()) * this.f52616K) / ((long) this.f52623b.width());
    }

    @Override // com.applovin.exoplayer2.p036ui.InterfaceC4107i
    /* JADX INFO: renamed from: a */
    public void mo45576a(InterfaceC4107i.a aVar) {
        AbstractC4198b1.m46363a(aVar);
        this.f52645y.add(aVar);
    }

    @Override // com.applovin.exoplayer2.p036ui.InterfaceC4107i
    /* JADX INFO: renamed from: a */
    public void mo45577a(long[] jArr, boolean[] zArr, int i3) {
        AbstractC4198b1.m46366a(i3 == 0 || !(jArr == null || zArr == null));
        this.f52619N = i3;
        this.f52620O = jArr;
        this.f52621P = zArr;
        m45570b();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m45574c();
    }

    @Override // com.applovin.exoplayer2.p036ui.InterfaceC4107i
    public long getPreferredUpdateDelay() {
        int iM45569b = m45569b(this.f52606A, this.f52623b.width());
        if (iM45569b != 0) {
            long j3 = this.f52616K;
            if (j3 != 0 && j3 != C16907C.TIME_UNSET) {
                return j3 / ((long) iM45569b);
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f52632l;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m45572b(canvas);
        m45562a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z2, int i3, Rect rect) {
        super.onFocusChanged(z2, i3, rect);
        if (!this.f52614I || z2) {
            return;
        }
        m45564a(false);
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
        if (this.f52616K <= 0) {
            return;
        }
        if (AbstractC5288xp.f60487a >= 21) {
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
                        if (m45566a(positionIncrement)) {
                            removeCallbacks(this.f52644x);
                            postDelayed(this.f52644x, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (m45566a(positionIncrement)) {
                            removeCallbacks(this.f52644x);
                            postDelayed(this.f52644x, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.f52614I) {
                            m45564a(false);
                            return true;
                        }
                        break;
                }
            } else if (this.f52614I) {
                m45564a(false);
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
        int i9 = this.f52613H ? 0 : this.f52640t;
        if (this.f52635o == 1) {
            paddingBottom = (i8 - getPaddingBottom()) - this.f52634n;
            int paddingBottom2 = i8 - getPaddingBottom();
            int i10 = this.f52633m;
            iMax = (paddingBottom2 - i10) - Math.max(i9 - (i10 / 2), 0);
        } else {
            paddingBottom = (i8 - this.f52634n) / 2;
            iMax = (i8 - this.f52633m) / 2;
        }
        this.f52622a.set(paddingLeft, paddingBottom, paddingRight, this.f52634n + paddingBottom);
        Rect rect = this.f52623b;
        Rect rect2 = this.f52622a;
        rect.set(rect2.left + i9, iMax, rect2.right - i9, this.f52633m + iMax);
        if (AbstractC5288xp.f60487a >= 29) {
            m45560a(i7, i8);
        }
        m45570b();
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode == 0) {
            size = this.f52634n;
        } else if (mode != 1073741824) {
            size = Math.min(this.f52634n, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i3), size);
        m45574c();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
        Drawable drawable = this.f52632l;
        if (drawable == null || !m45568a(drawable, i3)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.f52616K > 0) {
            Point pointM45557a = m45557a(motionEvent);
            int i3 = pointM45557a.x;
            int i4 = pointM45557a.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f3 = i3;
                if (m45565a(f3, i4)) {
                    m45559a(f3);
                    m45571b(getScrubberPosition());
                    m45570b();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.f52614I) {
                    m45564a(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.f52614I) {
                        m45564a(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.f52614I) {
                if (i4 < this.f52641u) {
                    int i5 = this.f52609D;
                    m45559a(i5 + ((i3 - i5) / 3));
                } else {
                    this.f52609D = i3;
                    m45559a(i3);
                }
                m45575c(getScrubberPosition());
                m45570b();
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
        if (this.f52616K <= 0) {
            return false;
        }
        if (i3 == 8192) {
            if (m45566a(-getPositionIncrement())) {
                m45564a(false);
            }
        } else {
            if (i3 != 4096) {
                return false;
            }
            if (m45566a(getPositionIncrement())) {
                m45564a(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(@ColorInt int i3) {
        this.f52629i.setColor(i3);
        invalidate(this.f52622a);
    }

    public void setBufferedColor(@ColorInt int i3) {
        this.f52627g.setColor(i3);
        invalidate(this.f52622a);
    }

    @Override // com.applovin.exoplayer2.p036ui.InterfaceC4107i
    public void setBufferedPosition(long j3) {
        if (this.f52618M == j3) {
            return;
        }
        this.f52618M = j3;
        m45570b();
    }

    @Override // com.applovin.exoplayer2.p036ui.InterfaceC4107i
    public void setDuration(long j3) {
        if (this.f52616K == j3) {
            return;
        }
        this.f52616K = j3;
        if (this.f52614I && j3 == C16907C.TIME_UNSET) {
            m45564a(true);
        }
        m45570b();
    }

    @Override // android.view.View, com.applovin.exoplayer2.p036ui.InterfaceC4107i
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        if (!this.f52614I || z2) {
            return;
        }
        m45564a(true);
    }

    public void setKeyCountIncrement(int i3) {
        AbstractC4198b1.m46366a(i3 > 0);
        this.f52607B = i3;
        this.f52608C = C16907C.TIME_UNSET;
    }

    public void setKeyTimeIncrement(long j3) {
        AbstractC4198b1.m46366a(j3 > 0);
        this.f52607B = -1;
        this.f52608C = j3;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i3) {
        this.f52630j.setColor(i3);
        invalidate(this.f52622a);
    }

    public void setPlayedColor(@ColorInt int i3) {
        this.f52626f.setColor(i3);
        invalidate(this.f52622a);
    }

    @Override // com.applovin.exoplayer2.p036ui.InterfaceC4107i
    public void setPosition(long j3) {
        if (this.f52617L == j3) {
            return;
        }
        this.f52617L = j3;
        setContentDescription(getProgressText());
        m45570b();
    }

    public void setScrubberColor(@ColorInt int i3) {
        this.f52631k.setColor(i3);
        invalidate(this.f52622a);
    }

    public void setUnplayedColor(@ColorInt int i3) {
        this.f52628h.setColor(i3);
        invalidate(this.f52622a);
    }
}
