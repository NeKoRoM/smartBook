package com.airbnb.lottie;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.parser.LayerParser;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: A */
    private final Matrix f50932A;

    /* JADX INFO: renamed from: B */
    private Bitmap f50933B;

    /* JADX INFO: renamed from: C */
    private Canvas f50934C;

    /* JADX INFO: renamed from: D */
    private Rect f50935D;

    /* JADX INFO: renamed from: E */
    private RectF f50936E;

    /* JADX INFO: renamed from: F */
    private Paint f50937F;

    /* JADX INFO: renamed from: G */
    private Rect f50938G;

    /* JADX INFO: renamed from: H */
    private Rect f50939H;

    /* JADX INFO: renamed from: I */
    private RectF f50940I;

    /* JADX INFO: renamed from: J */
    private RectF f50941J;

    /* JADX INFO: renamed from: K */
    private Matrix f50942K;

    /* JADX INFO: renamed from: L */
    private Matrix f50943L;

    /* JADX INFO: renamed from: M */
    private boolean f50944M;

    /* JADX INFO: renamed from: b */
    private LottieComposition f50945b;

    /* JADX INFO: renamed from: c */
    private final LottieValueAnimator f50946c;

    /* JADX INFO: renamed from: d */
    private boolean f50947d;

    /* JADX INFO: renamed from: f */
    private boolean f50948f;

    /* JADX INFO: renamed from: g */
    private boolean f50949g;

    /* JADX INFO: renamed from: h */
    private OnVisibleAction f50950h;

    /* JADX INFO: renamed from: i */
    private final ArrayList f50951i;

    /* JADX INFO: renamed from: j */
    private final ValueAnimator.AnimatorUpdateListener f50952j;

    /* JADX INFO: renamed from: k */
    private ImageAssetManager f50953k;

    /* JADX INFO: renamed from: l */
    private String f50954l;

    /* JADX INFO: renamed from: m */
    private ImageAssetDelegate f50955m;

    /* JADX INFO: renamed from: n */
    private FontAssetManager f50956n;

    /* JADX INFO: renamed from: o */
    FontAssetDelegate f50957o;

    /* JADX INFO: renamed from: p */
    TextDelegate f50958p;

    /* JADX INFO: renamed from: q */
    private boolean f50959q;

    /* JADX INFO: renamed from: r */
    private boolean f50960r;

    /* JADX INFO: renamed from: s */
    private boolean f50961s;

    /* JADX INFO: renamed from: t */
    private CompositionLayer f50962t;

    /* JADX INFO: renamed from: u */
    private int f50963u;

    /* JADX INFO: renamed from: v */
    private boolean f50964v;

    /* JADX INFO: renamed from: w */
    private boolean f50965w;

    /* JADX INFO: renamed from: x */
    private boolean f50966x;

    /* JADX INFO: renamed from: y */
    private RenderMode f50967y;

    /* JADX INFO: renamed from: z */
    private boolean f50968z;

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$2 */
    /* JADX INFO: loaded from: classes12.dex */
    class C38352 extends LottieValueCallback<Object> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ SimpleLottieValueCallback f50970d;

        @Override // com.airbnb.lottie.value.LottieValueCallback
        /* JADX INFO: renamed from: a */
        public Object mo43598a(LottieFrameInfo lottieFrameInfo) {
            return this.f50970d.m44398a(lottieFrameInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    interface LazyCompositionTask {
        /* JADX INFO: renamed from: a */
        void mo43760a(LottieComposition lottieComposition);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private enum OnVisibleAction {
        NONE,
        PLAY,
        RESUME
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    public LottieDrawable() {
        LottieValueAnimator lottieValueAnimator = new LottieValueAnimator();
        this.f50946c = lottieValueAnimator;
        this.f50947d = true;
        this.f50948f = false;
        this.f50949g = false;
        this.f50950h = OnVisibleAction.NONE;
        this.f50951i = new ArrayList();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.LottieDrawable.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (LottieDrawable.this.f50962t != null) {
                    LottieDrawable.this.f50962t.mo44083M(LottieDrawable.this.f50946c.m44320i());
                }
            }
        };
        this.f50952j = animatorUpdateListener;
        this.f50960r = false;
        this.f50961s = true;
        this.f50963u = 255;
        this.f50967y = RenderMode.AUTOMATIC;
        this.f50968z = false;
        this.f50932A = new Matrix();
        this.f50944M = false;
        lottieValueAnimator.addUpdateListener(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: B */
    private void m43660B(int i3, int i4) {
        Bitmap bitmap = this.f50933B;
        if (bitmap == null || bitmap.getWidth() < i3 || this.f50933B.getHeight() < i4) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            this.f50933B = bitmapCreateBitmap;
            this.f50934C.setBitmap(bitmapCreateBitmap);
            this.f50944M = true;
            return;
        }
        if (this.f50933B.getWidth() > i3 || this.f50933B.getHeight() > i4) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f50933B, 0, 0, i3, i4);
            this.f50933B = bitmapCreateBitmap2;
            this.f50934C.setBitmap(bitmapCreateBitmap2);
            this.f50944M = true;
        }
    }

    /* JADX INFO: renamed from: C */
    private void m43661C() {
        if (this.f50934C != null) {
            return;
        }
        this.f50934C = new Canvas();
        this.f50941J = new RectF();
        this.f50942K = new Matrix();
        this.f50943L = new Matrix();
        this.f50935D = new Rect();
        this.f50936E = new RectF();
        this.f50937F = new LPaint();
        this.f50938G = new Rect();
        this.f50939H = new Rect();
        this.f50940I = new RectF();
    }

    /* JADX INFO: renamed from: G */
    private Context m43662G() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    private FontAssetManager m43663H() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f50956n == null) {
            this.f50956n = new FontAssetManager(getCallback(), this.f50957o);
        }
        return this.f50956n;
    }

    /* JADX INFO: renamed from: J */
    private ImageAssetManager m43664J() {
        if (getCallback() == null) {
            return null;
        }
        ImageAssetManager imageAssetManager = this.f50953k;
        if (imageAssetManager != null && !imageAssetManager.m43912b(m43662G())) {
            this.f50953k = null;
        }
        if (this.f50953k == null) {
            this.f50953k = new ImageAssetManager(getCallback(), this.f50954l, this.f50955m, this.f50945b.m43610j());
        }
        return this.f50953k;
    }

    /* JADX INFO: renamed from: X */
    private boolean m43665X() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public /* synthetic */ void m43668b0(KeyPath keyPath, Object obj, LottieValueCallback lottieValueCallback, LottieComposition lottieComposition) {
        m43746p(keyPath, obj, lottieValueCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ void m43670c0(LottieComposition lottieComposition) {
        m43747p0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public /* synthetic */ void m43672d0(LottieComposition lottieComposition) {
        m43750s0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public /* synthetic */ void m43674e0(int i3, LottieComposition lottieComposition) {
        m43757y0(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public /* synthetic */ void m43676f0(int i3, LottieComposition lottieComposition) {
        m43707D0(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public /* synthetic */ void m43678g0(String str, LottieComposition lottieComposition) {
        m43709E0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public /* synthetic */ void m43680h0(float f3, LottieComposition lottieComposition) {
        m43711F0(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public /* synthetic */ void m43682i0(int i3, int i4, LottieComposition lottieComposition) {
        m43712G0(i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public /* synthetic */ void m43684j0(String str, LottieComposition lottieComposition) {
        m43713H0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public /* synthetic */ void m43686k0(int i3, LottieComposition lottieComposition) {
        m43715I0(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public /* synthetic */ void m43688l0(String str, LottieComposition lottieComposition) {
        m43716J0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public /* synthetic */ void m43690m0(float f3, LottieComposition lottieComposition) {
        m43718K0(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public /* synthetic */ void m43692n0(float f3, LottieComposition lottieComposition) {
        m43724N0(f3);
    }

    /* JADX INFO: renamed from: q */
    private boolean m43694q() {
        return this.f50947d || this.f50948f;
    }

    /* JADX INFO: renamed from: q0 */
    private void m43695q0(Canvas canvas, CompositionLayer compositionLayer) {
        if (this.f50945b == null || compositionLayer == null) {
            return;
        }
        m43661C();
        canvas.getMatrix(this.f50942K);
        canvas.getClipBounds(this.f50935D);
        m43699v(this.f50935D, this.f50936E);
        this.f50942K.mapRect(this.f50936E);
        m43700w(this.f50936E, this.f50935D);
        if (this.f50961s) {
            this.f50941J.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            compositionLayer.mo43796a(this.f50941J, null, false);
        }
        this.f50942K.mapRect(this.f50941J);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m43697t0(this.f50941J, fWidth, fHeight);
        if (!m43665X()) {
            RectF rectF = this.f50941J;
            Rect rect = this.f50935D;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f50941J.width());
        int iCeil2 = (int) Math.ceil(this.f50941J.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        m43660B(iCeil, iCeil2);
        if (this.f50944M) {
            this.f50932A.set(this.f50942K);
            this.f50932A.preScale(fWidth, fHeight);
            Matrix matrix = this.f50932A;
            RectF rectF2 = this.f50941J;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f50933B.eraseColor(0);
            compositionLayer.mo43797c(this.f50934C, this.f50932A, this.f50963u);
            this.f50942K.invert(this.f50943L);
            this.f50943L.mapRect(this.f50940I, this.f50941J);
            m43700w(this.f50940I, this.f50939H);
        }
        this.f50938G.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f50933B, this.f50938G, this.f50939H, this.f50937F);
    }

    /* JADX INFO: renamed from: r */
    private void m43696r() {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition == null) {
            return;
        }
        CompositionLayer compositionLayer = new CompositionLayer(this, LayerParser.m44215a(lottieComposition), lottieComposition.m43611k(), lottieComposition);
        this.f50962t = compositionLayer;
        if (this.f50965w) {
            compositionLayer.mo44081K(true);
        }
        this.f50962t.m44091P(this.f50961s);
    }

    /* JADX INFO: renamed from: t0 */
    private void m43697t0(RectF rectF, float f3, float f4) {
        rectF.set(rectF.left * f3, rectF.top * f4, rectF.right * f3, rectF.bottom * f4);
    }

    /* JADX INFO: renamed from: u */
    private void m43698u() {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition == null) {
            return;
        }
        this.f50968z = this.f50967y.m43790a(Build.VERSION.SDK_INT, lottieComposition.m43617q(), lottieComposition.m43613m());
    }

    /* JADX INFO: renamed from: v */
    private void m43699v(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: w */
    private void m43700w(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* JADX INFO: renamed from: x */
    private void m43701x(Canvas canvas) {
        CompositionLayer compositionLayer = this.f50962t;
        LottieComposition lottieComposition = this.f50945b;
        if (compositionLayer == null || lottieComposition == null) {
            return;
        }
        this.f50932A.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            this.f50932A.preScale(bounds.width() / lottieComposition.m43602b().width(), bounds.height() / lottieComposition.m43602b().height());
        }
        compositionLayer.mo43797c(canvas, this.f50932A, this.f50963u);
    }

    /* JADX INFO: renamed from: A */
    public void m43702A() {
        this.f50951i.clear();
        this.f50946c.m44319h();
        if (isVisible()) {
            return;
        }
        this.f50950h = OnVisibleAction.NONE;
    }

    /* JADX INFO: renamed from: A0 */
    public void m43703A0(ImageAssetDelegate imageAssetDelegate) {
        this.f50955m = imageAssetDelegate;
        ImageAssetManager imageAssetManager = this.f50953k;
        if (imageAssetManager != null) {
            imageAssetManager.m43913d(imageAssetDelegate);
        }
    }

    /* JADX INFO: renamed from: B0 */
    public void m43704B0(String str) {
        this.f50954l = str;
    }

    /* JADX INFO: renamed from: C0 */
    public void m43705C0(boolean z2) {
        this.f50960r = z2;
    }

    /* JADX INFO: renamed from: D */
    public Bitmap m43706D(String str) {
        ImageAssetManager imageAssetManagerM43664J = m43664J();
        if (imageAssetManagerM43664J != null) {
            return imageAssetManagerM43664J.m43911a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: D0 */
    public void m43707D0(final int i3) {
        if (this.f50945b == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.y
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition) {
                    this.f51861a.m43676f0(i3, lottieComposition);
                }
            });
        } else {
            this.f50946c.m44314A(i3 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: E */
    public boolean m43708E() {
        return this.f50961s;
    }

    /* JADX INFO: renamed from: E0 */
    public void m43709E0(final String str) {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.s
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition2) {
                    this.f51796a.m43678g0(str, lottieComposition2);
                }
            });
            return;
        }
        Marker markerM43612l = lottieComposition.m43612l(str);
        if (markerM43612l != null) {
            m43707D0((int) (markerM43612l.f51390b + markerM43612l.f51391c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: F */
    public LottieComposition m43710F() {
        return this.f50945b;
    }

    /* JADX INFO: renamed from: F0 */
    public void m43711F0(final float f3) {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.n
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition2) {
                    this.f51650a.m43680h0(f3, lottieComposition2);
                }
            });
        } else {
            this.f50946c.m44314A(MiscUtils.m44343i(lottieComposition.m43616p(), this.f50945b.m43606f(), f3));
        }
    }

    /* JADX INFO: renamed from: G0 */
    public void m43712G0(final int i3, final int i4) {
        if (this.f50945b == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.o
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition) {
                    this.f51660a.m43682i0(i3, i4, lottieComposition);
                }
            });
        } else {
            this.f50946c.m44315B(i3, i4 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: H0 */
    public void m43713H0(final String str) {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition2) {
                    this.f51342a.m43684j0(str, lottieComposition2);
                }
            });
            return;
        }
        Marker markerM43612l = lottieComposition.m43612l(str);
        if (markerM43612l != null) {
            int i3 = (int) markerM43612l.f51390b;
            m43712G0(i3, ((int) markerM43612l.f51391c) + i3);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    /* JADX INFO: renamed from: I */
    public int m43714I() {
        return (int) this.f50946c.m44321l();
    }

    /* JADX INFO: renamed from: I0 */
    public void m43715I0(final int i3) {
        if (this.f50945b == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.z
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition) {
                    this.f51863a.m43686k0(i3, lottieComposition);
                }
            });
        } else {
            this.f50946c.m44316C(i3);
        }
    }

    /* JADX INFO: renamed from: J0 */
    public void m43716J0(final String str) {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.t
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition2) {
                    this.f51798a.m43688l0(str, lottieComposition2);
                }
            });
            return;
        }
        Marker markerM43612l = lottieComposition.m43612l(str);
        if (markerM43612l != null) {
            m43715I0((int) markerM43612l.f51390b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: K */
    public String m43717K() {
        return this.f50954l;
    }

    /* JADX INFO: renamed from: K0 */
    public void m43718K0(final float f3) {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.v
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition2) {
                    this.f51822a.m43690m0(f3, lottieComposition2);
                }
            });
        } else {
            m43715I0((int) MiscUtils.m44343i(lottieComposition.m43616p(), this.f50945b.m43606f(), f3));
        }
    }

    /* JADX INFO: renamed from: L */
    public LottieImageAsset m43719L(String str) {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition == null) {
            return null;
        }
        return (LottieImageAsset) lottieComposition.m43610j().get(str);
    }

    /* JADX INFO: renamed from: L0 */
    public void m43720L0(boolean z2) {
        if (this.f50965w == z2) {
            return;
        }
        this.f50965w = z2;
        CompositionLayer compositionLayer = this.f50962t;
        if (compositionLayer != null) {
            compositionLayer.mo44081K(z2);
        }
    }

    /* JADX INFO: renamed from: M */
    public boolean m43721M() {
        return this.f50960r;
    }

    /* JADX INFO: renamed from: M0 */
    public void m43722M0(boolean z2) {
        this.f50964v = z2;
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition != null) {
            lottieComposition.m43622v(z2);
        }
    }

    /* JADX INFO: renamed from: N */
    public float m43723N() {
        return this.f50946c.m44322n();
    }

    /* JADX INFO: renamed from: N0 */
    public void m43724N0(final float f3) {
        if (this.f50945b == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.w
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition) {
                    this.f51857a.m43692n0(f3, lottieComposition);
                }
            });
            return;
        }
        C3826L.m43569a("Drawable#setProgress");
        this.f50946c.m44333z(this.f50945b.m43608h(f3));
        C3826L.m43570b("Drawable#setProgress");
    }

    /* JADX INFO: renamed from: O */
    public float m43725O() {
        return this.f50946c.m44323o();
    }

    /* JADX INFO: renamed from: O0 */
    public void m43726O0(RenderMode renderMode) {
        this.f50967y = renderMode;
        m43698u();
    }

    /* JADX INFO: renamed from: P */
    public PerformanceTracker m43727P() {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition != null) {
            return lottieComposition.m43614n();
        }
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public void m43728P0(int i3) {
        this.f50946c.setRepeatCount(i3);
    }

    /* JADX INFO: renamed from: Q */
    public float m43729Q() {
        return this.f50946c.m44320i();
    }

    /* JADX INFO: renamed from: Q0 */
    public void m43730Q0(int i3) {
        this.f50946c.setRepeatMode(i3);
    }

    /* JADX INFO: renamed from: R */
    public RenderMode m43731R() {
        return this.f50968z ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    /* JADX INFO: renamed from: R0 */
    public void m43732R0(boolean z2) {
        this.f50949g = z2;
    }

    /* JADX INFO: renamed from: S */
    public int m43733S() {
        return this.f50946c.getRepeatCount();
    }

    /* JADX INFO: renamed from: S0 */
    public void m43734S0(float f3) {
        this.f50946c.m44317D(f3);
    }

    /* JADX INFO: renamed from: T */
    public int m43735T() {
        return this.f50946c.getRepeatMode();
    }

    /* JADX INFO: renamed from: T0 */
    public void m43736T0(Boolean bool) {
        this.f50947d = bool.booleanValue();
    }

    /* JADX INFO: renamed from: U */
    public float m43737U() {
        return this.f50946c.m44324p();
    }

    /* JADX INFO: renamed from: U0 */
    public void m43738U0(TextDelegate textDelegate) {
        this.f50958p = textDelegate;
    }

    /* JADX INFO: renamed from: V */
    public TextDelegate m43739V() {
        return this.f50958p;
    }

    /* JADX INFO: renamed from: V0 */
    public boolean m43740V0() {
        return this.f50958p == null && this.f50945b.m43603c().m2648r() > 0;
    }

    /* JADX INFO: renamed from: W */
    public Typeface m43741W(String str, String str2) {
        FontAssetManager fontAssetManagerM43663H = m43663H();
        if (fontAssetManagerM43663H != null) {
            return fontAssetManagerM43663H.m43908b(str, str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m43742Y() {
        LottieValueAnimator lottieValueAnimator = this.f50946c;
        if (lottieValueAnimator == null) {
            return false;
        }
        return lottieValueAnimator.isRunning();
    }

    /* JADX INFO: renamed from: Z */
    boolean m43743Z() {
        if (isVisible()) {
            return this.f50946c.isRunning();
        }
        OnVisibleAction onVisibleAction = this.f50950h;
        return onVisibleAction == OnVisibleAction.PLAY || onVisibleAction == OnVisibleAction.RESUME;
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m43744a0() {
        return this.f50966x;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C3826L.m43569a("Drawable#draw");
        if (this.f50949g) {
            try {
                if (this.f50968z) {
                    m43695q0(canvas, this.f50962t);
                } else {
                    m43701x(canvas);
                }
            } catch (Throwable th) {
                Logger.m44308b("Lottie crashed in draw!", th);
            }
        } else if (this.f50968z) {
            m43695q0(canvas, this.f50962t);
        } else {
            m43701x(canvas);
        }
        this.f50944M = false;
        C3826L.m43570b("Drawable#draw");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f50963u;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.m43602b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        LottieComposition lottieComposition = this.f50945b;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.m43602b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f50944M) {
            return;
        }
        this.f50944M = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m43742Y();
    }

    /* JADX INFO: renamed from: o0 */
    public void m43745o0() {
        this.f50951i.clear();
        this.f50946c.m44325r();
        if (isVisible()) {
            return;
        }
        this.f50950h = OnVisibleAction.NONE;
    }

    /* JADX INFO: renamed from: p */
    public void m43746p(final KeyPath keyPath, final Object obj, final LottieValueCallback lottieValueCallback) {
        CompositionLayer compositionLayer = this.f50962t;
        if (compositionLayer == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.p
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition) {
                    this.f51663a.m43668b0(keyPath, obj, lottieValueCallback, lottieComposition);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (keyPath == KeyPath.f51384c) {
            compositionLayer.mo43800g(obj, lottieValueCallback);
        } else if (keyPath.m43932d() != null) {
            keyPath.m43932d().mo43800g(obj, lottieValueCallback);
        } else {
            List listM43748r0 = m43748r0(keyPath);
            for (int i3 = 0; i3 < listM43748r0.size(); i3++) {
                ((KeyPath) listM43748r0.get(i3)).m43932d().mo43800g(obj, lottieValueCallback);
            }
            zIsEmpty = true ^ listM43748r0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == LottieProperty.f50985E) {
                m43724N0(m43729Q());
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    public void m43747p0() {
        if (this.f50962t == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.u
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition) {
                    this.f51800a.m43670c0(lottieComposition);
                }
            });
            return;
        }
        m43698u();
        if (m43694q() || m43733S() == 0) {
            if (isVisible()) {
                this.f50946c.m44326s();
                this.f50950h = OnVisibleAction.NONE;
            } else {
                this.f50950h = OnVisibleAction.PLAY;
            }
        }
        if (m43694q()) {
            return;
        }
        m43757y0((int) (m43737U() < 0.0f ? m43725O() : m43723N()));
        this.f50946c.m44319h();
        if (isVisible()) {
            return;
        }
        this.f50950h = OnVisibleAction.NONE;
    }

    /* JADX INFO: renamed from: r0 */
    public List m43748r0(KeyPath keyPath) {
        if (this.f50962t == null) {
            Logger.m44309c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.f50962t.mo43801h(keyPath, 0, arrayList, new KeyPath(new String[0]));
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public void m43749s() {
        this.f50951i.clear();
        this.f50946c.cancel();
        if (isVisible()) {
            return;
        }
        this.f50950h = OnVisibleAction.NONE;
    }

    /* JADX INFO: renamed from: s0 */
    public void m43750s0() {
        if (this.f50962t == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.q
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition) {
                    this.f51795a.m43672d0(lottieComposition);
                }
            });
            return;
        }
        m43698u();
        if (m43694q() || m43733S() == 0) {
            if (isVisible()) {
                this.f50946c.m44330w();
                this.f50950h = OnVisibleAction.NONE;
            } else {
                this.f50950h = OnVisibleAction.RESUME;
            }
        }
        if (m43694q()) {
            return;
        }
        m43757y0((int) (m43737U() < 0.0f ? m43725O() : m43723N()));
        this.f50946c.m44319h();
        if (isVisible()) {
            return;
        }
        this.f50950h = OnVisibleAction.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f50963u = i3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Logger.m44309c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z2, z3);
        if (z2) {
            OnVisibleAction onVisibleAction = this.f50950h;
            if (onVisibleAction == OnVisibleAction.PLAY) {
                m43747p0();
            } else if (onVisibleAction == OnVisibleAction.RESUME) {
                m43750s0();
            }
        } else if (this.f50946c.isRunning()) {
            m43745o0();
            this.f50950h = OnVisibleAction.RESUME;
        } else if (zIsVisible) {
            this.f50950h = OnVisibleAction.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m43747p0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m43702A();
    }

    /* JADX INFO: renamed from: t */
    public void m43751t() {
        if (this.f50946c.isRunning()) {
            this.f50946c.cancel();
            if (!isVisible()) {
                this.f50950h = OnVisibleAction.NONE;
            }
        }
        this.f50945b = null;
        this.f50962t = null;
        this.f50953k = null;
        this.f50946c.m44318f();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: u0 */
    public void m43752u0(boolean z2) {
        this.f50966x = z2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: v0 */
    public void m43753v0(boolean z2) {
        if (z2 != this.f50961s) {
            this.f50961s = z2;
            CompositionLayer compositionLayer = this.f50962t;
            if (compositionLayer != null) {
                compositionLayer.m44091P(z2);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m43754w0(LottieComposition lottieComposition) {
        if (this.f50945b == lottieComposition) {
            return false;
        }
        this.f50944M = true;
        m43751t();
        this.f50945b = lottieComposition;
        m43696r();
        this.f50946c.m44332y(lottieComposition);
        m43724N0(this.f50946c.getAnimatedFraction());
        Iterator it = new ArrayList(this.f50951i).iterator();
        while (it.hasNext()) {
            LazyCompositionTask lazyCompositionTask = (LazyCompositionTask) it.next();
            if (lazyCompositionTask != null) {
                lazyCompositionTask.mo43760a(lottieComposition);
            }
            it.remove();
        }
        this.f50951i.clear();
        lottieComposition.m43622v(this.f50964v);
        m43698u();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* JADX INFO: renamed from: x0 */
    public void m43755x0(FontAssetDelegate fontAssetDelegate) {
        this.f50957o = fontAssetDelegate;
        FontAssetManager fontAssetManager = this.f50956n;
        if (fontAssetManager != null) {
            fontAssetManager.m43909c(fontAssetDelegate);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m43756y(boolean z2) {
        if (this.f50959q == z2) {
            return;
        }
        this.f50959q = z2;
        if (this.f50945b != null) {
            m43696r();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m43757y0(final int i3) {
        if (this.f50945b == null) {
            this.f50951i.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.x
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                /* JADX INFO: renamed from: a */
                public final void mo43760a(LottieComposition lottieComposition) {
                    this.f51859a.m43674e0(i3, lottieComposition);
                }
            });
        } else {
            this.f50946c.m44333z(i3);
        }
    }

    /* JADX INFO: renamed from: z */
    public boolean m43758z() {
        return this.f50959q;
    }

    /* JADX INFO: renamed from: z0 */
    public void m43759z0(boolean z2) {
        this.f50948f = z2;
    }
}
