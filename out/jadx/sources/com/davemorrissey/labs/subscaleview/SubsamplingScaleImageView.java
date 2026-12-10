package com.davemorrissey.labs.subscaleview;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.davemorrissey.labs.subscaleview.decoder.CompatDecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.DecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageRegionDecoder;
import com.kursx.smartbook.reader.R;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes10.dex */
public class SubsamplingScaleImageView extends View {

    /* JADX INFO: renamed from: E0 */
    private static Bitmap.Config f68198E0 = null;

    /* JADX INFO: renamed from: y0 */
    private static final String f68199y0 = "SubsamplingScaleImageView";

    /* JADX INFO: renamed from: A */
    private float f68201A;

    /* JADX INFO: renamed from: B */
    private PointF f68202B;

    /* JADX INFO: renamed from: C */
    private PointF f68203C;

    /* JADX INFO: renamed from: D */
    private PointF f68204D;

    /* JADX INFO: renamed from: E */
    private Float f68205E;

    /* JADX INFO: renamed from: F */
    private PointF f68206F;

    /* JADX INFO: renamed from: G */
    private PointF f68207G;

    /* JADX INFO: renamed from: H */
    private int f68208H;

    /* JADX INFO: renamed from: I */
    private int f68209I;

    /* JADX INFO: renamed from: J */
    private int f68210J;

    /* JADX INFO: renamed from: K */
    private Rect f68211K;

    /* JADX INFO: renamed from: L */
    private Rect f68212L;

    /* JADX INFO: renamed from: M */
    private boolean f68213M;

    /* JADX INFO: renamed from: N */
    private boolean f68214N;

    /* JADX INFO: renamed from: O */
    private boolean f68215O;

    /* JADX INFO: renamed from: P */
    private int f68216P;

    /* JADX INFO: renamed from: Q */
    private GestureDetector f68217Q;

    /* JADX INFO: renamed from: R */
    private GestureDetector f68218R;

    /* JADX INFO: renamed from: S */
    private ImageRegionDecoder f68219S;

    /* JADX INFO: renamed from: T */
    private final ReadWriteLock f68220T;

    /* JADX INFO: renamed from: U */
    private DecoderFactory f68221U;

    /* JADX INFO: renamed from: V */
    private DecoderFactory f68222V;

    /* JADX INFO: renamed from: W */
    private PointF f68223W;

    /* JADX INFO: renamed from: a0 */
    private float f68224a0;

    /* JADX INFO: renamed from: b */
    private Bitmap f68225b;

    /* JADX INFO: renamed from: b0 */
    private final float f68226b0;

    /* JADX INFO: renamed from: c */
    private boolean f68227c;

    /* JADX INFO: renamed from: c0 */
    private float f68228c0;

    /* JADX INFO: renamed from: d */
    private boolean f68229d;

    /* JADX INFO: renamed from: d0 */
    private boolean f68230d0;

    /* JADX INFO: renamed from: e0 */
    private PointF f68231e0;

    /* JADX INFO: renamed from: f */
    private Uri f68232f;

    /* JADX INFO: renamed from: f0 */
    private PointF f68233f0;

    /* JADX INFO: renamed from: g */
    private int f68234g;

    /* JADX INFO: renamed from: g0 */
    private PointF f68235g0;

    /* JADX INFO: renamed from: h */
    private Map f68236h;

    /* JADX INFO: renamed from: h0 */
    private Anim f68237h0;

    /* JADX INFO: renamed from: i */
    private boolean f68238i;

    /* JADX INFO: renamed from: i0 */
    private boolean f68239i0;

    /* JADX INFO: renamed from: j */
    private int f68240j;

    /* JADX INFO: renamed from: j0 */
    private boolean f68241j0;

    /* JADX INFO: renamed from: k */
    private float f68242k;

    /* JADX INFO: renamed from: k0 */
    private OnImageEventListener f68243k0;

    /* JADX INFO: renamed from: l */
    private float f68244l;

    /* JADX INFO: renamed from: l0 */
    private OnStateChangedListener f68245l0;

    /* JADX INFO: renamed from: m */
    private int f68246m;

    /* JADX INFO: renamed from: m0 */
    private View.OnLongClickListener f68247m0;

    /* JADX INFO: renamed from: n */
    private int f68248n;

    /* JADX INFO: renamed from: n0 */
    private final Handler f68249n0;

    /* JADX INFO: renamed from: o */
    private int f68250o;

    /* JADX INFO: renamed from: o0 */
    private Paint f68251o0;

    /* JADX INFO: renamed from: p */
    private int f68252p;

    /* JADX INFO: renamed from: p0 */
    private Paint f68253p0;

    /* JADX INFO: renamed from: q */
    private int f68254q;

    /* JADX INFO: renamed from: q0 */
    private Paint f68255q0;

    /* JADX INFO: renamed from: r */
    private Executor f68256r;

    /* JADX INFO: renamed from: r0 */
    private Paint f68257r0;

    /* JADX INFO: renamed from: s */
    private boolean f68258s;

    /* JADX INFO: renamed from: s0 */
    private ScaleAndTranslate f68259s0;

    /* JADX INFO: renamed from: t */
    private boolean f68260t;

    /* JADX INFO: renamed from: t0 */
    private Matrix f68261t0;

    /* JADX INFO: renamed from: u */
    private boolean f68262u;

    /* JADX INFO: renamed from: u0 */
    private RectF f68263u0;

    /* JADX INFO: renamed from: v */
    private boolean f68264v;

    /* JADX INFO: renamed from: v0 */
    private final float[] f68265v0;

    /* JADX INFO: renamed from: w */
    private float f68266w;

    /* JADX INFO: renamed from: w0 */
    private final float[] f68267w0;

    /* JADX INFO: renamed from: x */
    private int f68268x;

    /* JADX INFO: renamed from: x0 */
    private final float f68269x0;

    /* JADX INFO: renamed from: y */
    private int f68270y;

    /* JADX INFO: renamed from: z */
    private float f68271z;

    /* JADX INFO: renamed from: z0 */
    private static final List f68200z0 = Arrays.asList(0, 90, 180, 270, -1);

    /* JADX INFO: renamed from: A0 */
    private static final List f68194A0 = Arrays.asList(1, 2, 3);

    /* JADX INFO: renamed from: B0 */
    private static final List f68195B0 = Arrays.asList(2, 1);

    /* JADX INFO: renamed from: C0 */
    private static final List f68196C0 = Arrays.asList(1, 2, 3);

    /* JADX INFO: renamed from: D0 */
    private static final List f68197D0 = Arrays.asList(2, 1, 3, 4);

    /* JADX INFO: loaded from: classes5.dex */
    private static class Anim {

        /* JADX INFO: renamed from: a */
        private float f68276a;

        /* JADX INFO: renamed from: b */
        private float f68277b;

        /* JADX INFO: renamed from: c */
        private PointF f68278c;

        /* JADX INFO: renamed from: d */
        private PointF f68279d;

        /* JADX INFO: renamed from: e */
        private PointF f68280e;

        /* JADX INFO: renamed from: f */
        private PointF f68281f;

        /* JADX INFO: renamed from: g */
        private PointF f68282g;

        /* JADX INFO: renamed from: h */
        private long f68283h;

        /* JADX INFO: renamed from: i */
        private boolean f68284i;

        /* JADX INFO: renamed from: j */
        private int f68285j;

        /* JADX INFO: renamed from: k */
        private int f68286k;

        /* JADX INFO: renamed from: l */
        private long f68287l;

        /* JADX INFO: renamed from: m */
        private OnAnimationEventListener f68288m;

        private Anim() {
            this.f68283h = 500L;
            this.f68284i = true;
            this.f68285j = 2;
            this.f68286k = 1;
            this.f68287l = System.currentTimeMillis();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public final class AnimationBuilder {

        /* JADX INFO: renamed from: a */
        private final float f68289a;

        /* JADX INFO: renamed from: b */
        private final PointF f68290b;

        /* JADX INFO: renamed from: c */
        private final PointF f68291c;

        /* JADX INFO: renamed from: d */
        private long f68292d;

        /* JADX INFO: renamed from: e */
        private int f68293e;

        /* JADX INFO: renamed from: f */
        private int f68294f;

        /* JADX INFO: renamed from: g */
        private boolean f68295g;

        /* JADX INFO: renamed from: h */
        private boolean f68296h;

        /* JADX INFO: renamed from: i */
        private OnAnimationEventListener f68297i;

        private AnimationBuilder(float f3, PointF pointF) {
            this.f68292d = 500L;
            this.f68293e = 2;
            this.f68294f = 1;
            this.f68295g = true;
            this.f68296h = true;
            this.f68289a = f3;
            this.f68290b = pointF;
            this.f68291c = null;
        }

        private AnimationBuilder(float f3, PointF pointF, PointF pointF2) {
            this.f68292d = 500L;
            this.f68293e = 2;
            this.f68294f = 1;
            this.f68295g = true;
            this.f68296h = true;
            this.f68289a = f3;
            this.f68290b = pointF;
            this.f68291c = pointF2;
        }

        private AnimationBuilder(PointF pointF) {
            this.f68292d = 500L;
            this.f68293e = 2;
            this.f68294f = 1;
            this.f68295g = true;
            this.f68296h = true;
            this.f68289a = SubsamplingScaleImageView.this.f68271z;
            this.f68290b = pointF;
            this.f68291c = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public AnimationBuilder m60781g(int i3) {
            this.f68294f = i3;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public AnimationBuilder m60782h(boolean z2) {
            this.f68296h = z2;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public void m60783c() {
            PointF pointFM60714k0;
            if (SubsamplingScaleImageView.this.f68237h0 != null && SubsamplingScaleImageView.this.f68237h0.f68288m != null) {
                try {
                    SubsamplingScaleImageView.this.f68237h0.f68288m.mo60790b();
                } catch (Exception e3) {
                    Log.w(SubsamplingScaleImageView.f68199y0, "Error thrown by animation listener", e3);
                }
            }
            int paddingLeft = SubsamplingScaleImageView.this.getPaddingLeft() + (((SubsamplingScaleImageView.this.getWidth() - SubsamplingScaleImageView.this.getPaddingRight()) - SubsamplingScaleImageView.this.getPaddingLeft()) / 2);
            int paddingTop = SubsamplingScaleImageView.this.getPaddingTop() + (((SubsamplingScaleImageView.this.getHeight() - SubsamplingScaleImageView.this.getPaddingBottom()) - SubsamplingScaleImageView.this.getPaddingTop()) / 2);
            float fM60716l0 = SubsamplingScaleImageView.this.m60716l0(this.f68289a);
            if (this.f68296h) {
                SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
                PointF pointF = this.f68290b;
                pointFM60714k0 = subsamplingScaleImageView.m60714k0(pointF.x, pointF.y, fM60716l0, new PointF());
            } else {
                pointFM60714k0 = this.f68290b;
            }
            SubsamplingScaleImageView.this.f68237h0 = new Anim();
            SubsamplingScaleImageView.this.f68237h0.f68276a = SubsamplingScaleImageView.this.f68271z;
            SubsamplingScaleImageView.this.f68237h0.f68277b = fM60716l0;
            SubsamplingScaleImageView.this.f68237h0.f68287l = System.currentTimeMillis();
            SubsamplingScaleImageView.this.f68237h0.f68280e = pointFM60714k0;
            SubsamplingScaleImageView.this.f68237h0.f68278c = SubsamplingScaleImageView.this.getCenter();
            SubsamplingScaleImageView.this.f68237h0.f68279d = pointFM60714k0;
            SubsamplingScaleImageView.this.f68237h0.f68281f = SubsamplingScaleImageView.this.m60746H0(pointFM60714k0);
            SubsamplingScaleImageView.this.f68237h0.f68282g = new PointF(paddingLeft, paddingTop);
            SubsamplingScaleImageView.this.f68237h0.f68283h = this.f68292d;
            SubsamplingScaleImageView.this.f68237h0.f68284i = this.f68295g;
            SubsamplingScaleImageView.this.f68237h0.f68285j = this.f68293e;
            SubsamplingScaleImageView.this.f68237h0.f68286k = this.f68294f;
            SubsamplingScaleImageView.this.f68237h0.f68287l = System.currentTimeMillis();
            SubsamplingScaleImageView.this.f68237h0.f68288m = this.f68297i;
            PointF pointF2 = this.f68291c;
            if (pointF2 != null) {
                float f3 = pointF2.x - (SubsamplingScaleImageView.this.f68237h0.f68278c.x * fM60716l0);
                float f4 = this.f68291c.y - (SubsamplingScaleImageView.this.f68237h0.f68278c.y * fM60716l0);
                ScaleAndTranslate scaleAndTranslate = new ScaleAndTranslate(fM60716l0, new PointF(f3, f4));
                SubsamplingScaleImageView.this.m60701d0(true, scaleAndTranslate);
                SubsamplingScaleImageView.this.f68237h0.f68282g = new PointF(this.f68291c.x + (scaleAndTranslate.f68307b.x - f3), this.f68291c.y + (scaleAndTranslate.f68307b.y - f4));
            }
            SubsamplingScaleImageView.this.invalidate();
        }

        /* JADX INFO: renamed from: d */
        public AnimationBuilder m60784d(long j3) {
            this.f68292d = j3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public AnimationBuilder m60785e(int i3) {
            if (SubsamplingScaleImageView.f68195B0.contains(Integer.valueOf(i3))) {
                this.f68293e = i3;
                return this;
            }
            throw new IllegalArgumentException("Unknown easing type: " + i3);
        }

        /* JADX INFO: renamed from: f */
        public AnimationBuilder m60786f(boolean z2) {
            this.f68295g = z2;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class BitmapLoadTask extends AsyncTask<Void, Void, Integer> {

        /* JADX INFO: renamed from: a */
        private final WeakReference f68299a;

        /* JADX INFO: renamed from: b */
        private final WeakReference f68300b;

        /* JADX INFO: renamed from: c */
        private final WeakReference f68301c;

        /* JADX INFO: renamed from: d */
        private final Uri f68302d;

        /* JADX INFO: renamed from: e */
        private final boolean f68303e;

        /* JADX INFO: renamed from: f */
        private Bitmap f68304f;

        /* JADX INFO: renamed from: g */
        private Exception f68305g;

        BitmapLoadTask(SubsamplingScaleImageView subsamplingScaleImageView, Context context, DecoderFactory decoderFactory, Uri uri, boolean z2) {
            this.f68299a = new WeakReference(subsamplingScaleImageView);
            this.f68300b = new WeakReference(context);
            this.f68301c = new WeakReference(decoderFactory);
            this.f68302d = uri;
            this.f68303e = z2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(Void... voidArr) {
            try {
                String string = this.f68302d.toString();
                Context context = (Context) this.f68300b.get();
                DecoderFactory decoderFactory = (DecoderFactory) this.f68301c.get();
                SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) this.f68299a.get();
                if (context == null || decoderFactory == null || subsamplingScaleImageView == null) {
                    return null;
                }
                subsamplingScaleImageView.m60688U("BitmapLoadTask.doInBackground", new Object[0]);
                this.f68304f = ((ImageDecoder) decoderFactory.mo60820a()).mo60821a(context, this.f68302d);
                return Integer.valueOf(subsamplingScaleImageView.m60703e0(context, string));
            } catch (Exception e3) {
                Log.e(SubsamplingScaleImageView.f68199y0, "Failed to load bitmap", e3);
                this.f68305g = e3;
                return null;
            } catch (OutOfMemoryError e4) {
                Log.e(SubsamplingScaleImageView.f68199y0, "Failed to load bitmap - OutOfMemoryError", e4);
                this.f68305g = new RuntimeException(e4);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Integer num) {
            SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) this.f68299a.get();
            if (subsamplingScaleImageView != null) {
                Bitmap bitmap = this.f68304f;
                if (bitmap != null && num != null) {
                    if (this.f68303e) {
                        subsamplingScaleImageView.m60723p0(bitmap);
                        return;
                    } else {
                        subsamplingScaleImageView.m60721o0(bitmap, num.intValue(), false);
                        return;
                    }
                }
                if (this.f68305g == null || subsamplingScaleImageView.f68243k0 == null) {
                    return;
                }
                if (this.f68303e) {
                    subsamplingScaleImageView.f68243k0.mo60793c(this.f68305g);
                } else {
                    subsamplingScaleImageView.f68243k0.mo60796f(this.f68305g);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class DefaultOnAnimationEventListener implements OnAnimationEventListener {
        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnAnimationEventListener
        /* JADX INFO: renamed from: a */
        public void mo60789a() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnAnimationEventListener
        /* JADX INFO: renamed from: b */
        public void mo60790b() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnAnimationEventListener
        public void onComplete() {
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class DefaultOnImageEventListener implements OnImageEventListener {
        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        /* JADX INFO: renamed from: a */
        public void mo60791a() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        /* JADX INFO: renamed from: b */
        public void mo60792b() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        /* JADX INFO: renamed from: c */
        public void mo60793c(Exception exc) {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        /* JADX INFO: renamed from: d */
        public void mo60794d(Exception exc) {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        /* JADX INFO: renamed from: e */
        public void mo60795e() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        /* JADX INFO: renamed from: f */
        public void mo60796f(Exception exc) {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class DefaultOnStateChangedListener implements OnStateChangedListener {
        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        /* JADX INFO: renamed from: a */
        public void mo60797a(float f3, int i3) {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        /* JADX INFO: renamed from: b */
        public void mo60798b(PointF pointF, int i3) {
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface OnAnimationEventListener {
        /* JADX INFO: renamed from: a */
        void mo60789a();

        /* JADX INFO: renamed from: b */
        void mo60790b();

        void onComplete();
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface OnImageEventListener {
        /* JADX INFO: renamed from: a */
        void mo60791a();

        /* JADX INFO: renamed from: b */
        void mo60792b();

        /* JADX INFO: renamed from: c */
        void mo60793c(Exception exc);

        /* JADX INFO: renamed from: d */
        void mo60794d(Exception exc);

        /* JADX INFO: renamed from: e */
        void mo60795e();

        /* JADX INFO: renamed from: f */
        void mo60796f(Exception exc);
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface OnStateChangedListener {
        /* JADX INFO: renamed from: a */
        void mo60797a(float f3, int i3);

        /* JADX INFO: renamed from: b */
        void mo60798b(PointF pointF, int i3);
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class ScaleAndTranslate {

        /* JADX INFO: renamed from: a */
        private float f68306a;

        /* JADX INFO: renamed from: b */
        private final PointF f68307b;

        private ScaleAndTranslate(float f3, PointF pointF) {
            this.f68306a = f3;
            this.f68307b = pointF;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class Tile {

        /* JADX INFO: renamed from: a */
        private Rect f68308a;

        /* JADX INFO: renamed from: b */
        private int f68309b;

        /* JADX INFO: renamed from: c */
        private Bitmap f68310c;

        /* JADX INFO: renamed from: d */
        private boolean f68311d;

        /* JADX INFO: renamed from: e */
        private boolean f68312e;

        /* JADX INFO: renamed from: f */
        private Rect f68313f;

        /* JADX INFO: renamed from: g */
        private Rect f68314g;

        private Tile() {
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class TileLoadTask extends AsyncTask<Void, Void, Bitmap> {

        /* JADX INFO: renamed from: a */
        private final WeakReference f68315a;

        /* JADX INFO: renamed from: b */
        private final WeakReference f68316b;

        /* JADX INFO: renamed from: c */
        private final WeakReference f68317c;

        /* JADX INFO: renamed from: d */
        private Exception f68318d;

        TileLoadTask(SubsamplingScaleImageView subsamplingScaleImageView, ImageRegionDecoder imageRegionDecoder, Tile tile) {
            this.f68315a = new WeakReference(subsamplingScaleImageView);
            this.f68316b = new WeakReference(imageRegionDecoder);
            this.f68317c = new WeakReference(tile);
            tile.f68311d = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            try {
                SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) this.f68315a.get();
                ImageRegionDecoder imageRegionDecoder = (ImageRegionDecoder) this.f68316b.get();
                Tile tile = (Tile) this.f68317c.get();
                if (imageRegionDecoder == null || tile == null || subsamplingScaleImageView == null || !imageRegionDecoder.isReady() || !tile.f68312e) {
                    if (tile == null) {
                        return null;
                    }
                    tile.f68311d = false;
                    return null;
                }
                subsamplingScaleImageView.m60688U("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", tile.f68308a, Integer.valueOf(tile.f68309b));
                subsamplingScaleImageView.f68220T.readLock().lock();
                try {
                    if (!imageRegionDecoder.isReady()) {
                        tile.f68311d = false;
                        return null;
                    }
                    subsamplingScaleImageView.m60697b0(tile.f68308a, tile.f68314g);
                    if (subsamplingScaleImageView.f68211K != null) {
                        tile.f68314g.offset(subsamplingScaleImageView.f68211K.left, subsamplingScaleImageView.f68211K.top);
                    }
                    return imageRegionDecoder.mo60824c(tile.f68314g, tile.f68309b);
                } finally {
                    subsamplingScaleImageView.f68220T.readLock().unlock();
                }
            } catch (Exception e3) {
                Log.e(SubsamplingScaleImageView.f68199y0, "Failed to decode tile", e3);
                this.f68318d = e3;
                return null;
            } catch (OutOfMemoryError e4) {
                Log.e(SubsamplingScaleImageView.f68199y0, "Failed to decode tile - OutOfMemoryError", e4);
                this.f68318d = new RuntimeException(e4);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) this.f68315a.get();
            Tile tile = (Tile) this.f68317c.get();
            if (subsamplingScaleImageView == null || tile == null) {
                return;
            }
            if (bitmap != null) {
                tile.f68310c = bitmap;
                tile.f68311d = false;
                subsamplingScaleImageView.m60726r0();
            } else {
                if (this.f68318d == null || subsamplingScaleImageView.f68243k0 == null) {
                    return;
                }
                subsamplingScaleImageView.f68243k0.mo60794d(this.f68318d);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class TilesInitTask extends AsyncTask<Void, Void, int[]> {

        /* JADX INFO: renamed from: a */
        private final WeakReference f68319a;

        /* JADX INFO: renamed from: b */
        private final WeakReference f68320b;

        /* JADX INFO: renamed from: c */
        private final WeakReference f68321c;

        /* JADX INFO: renamed from: d */
        private final Uri f68322d;

        /* JADX INFO: renamed from: e */
        private ImageRegionDecoder f68323e;

        /* JADX INFO: renamed from: f */
        private Exception f68324f;

        TilesInitTask(SubsamplingScaleImageView subsamplingScaleImageView, Context context, DecoderFactory decoderFactory, Uri uri) {
            this.f68319a = new WeakReference(subsamplingScaleImageView);
            this.f68320b = new WeakReference(context);
            this.f68321c = new WeakReference(decoderFactory);
            this.f68322d = uri;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int[] doInBackground(Void... voidArr) {
            try {
                String string = this.f68322d.toString();
                Context context = (Context) this.f68320b.get();
                DecoderFactory decoderFactory = (DecoderFactory) this.f68321c.get();
                SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) this.f68319a.get();
                if (context == null || decoderFactory == null || subsamplingScaleImageView == null) {
                    return null;
                }
                subsamplingScaleImageView.m60688U("TilesInitTask.doInBackground", new Object[0]);
                ImageRegionDecoder imageRegionDecoder = (ImageRegionDecoder) decoderFactory.mo60820a();
                this.f68323e = imageRegionDecoder;
                Point pointMo60823b = imageRegionDecoder.mo60823b(context, this.f68322d);
                int iWidth = pointMo60823b.x;
                int iHeight = pointMo60823b.y;
                int iM60703e0 = subsamplingScaleImageView.m60703e0(context, string);
                if (subsamplingScaleImageView.f68211K != null) {
                    subsamplingScaleImageView.f68211K.left = Math.max(0, subsamplingScaleImageView.f68211K.left);
                    subsamplingScaleImageView.f68211K.top = Math.max(0, subsamplingScaleImageView.f68211K.top);
                    subsamplingScaleImageView.f68211K.right = Math.min(iWidth, subsamplingScaleImageView.f68211K.right);
                    subsamplingScaleImageView.f68211K.bottom = Math.min(iHeight, subsamplingScaleImageView.f68211K.bottom);
                    iWidth = subsamplingScaleImageView.f68211K.width();
                    iHeight = subsamplingScaleImageView.f68211K.height();
                }
                return new int[]{iWidth, iHeight, iM60703e0};
            } catch (Exception e3) {
                Log.e(SubsamplingScaleImageView.f68199y0, "Failed to initialise bitmap decoder", e3);
                this.f68324f = e3;
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(int[] iArr) {
            SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) this.f68319a.get();
            if (subsamplingScaleImageView != null) {
                ImageRegionDecoder imageRegionDecoder = this.f68323e;
                if (imageRegionDecoder != null && iArr != null && iArr.length == 3) {
                    subsamplingScaleImageView.m60728s0(imageRegionDecoder, iArr[0], iArr[1], iArr[2]);
                } else {
                    if (this.f68324f == null || subsamplingScaleImageView.f68243k0 == null) {
                        return;
                    }
                    subsamplingScaleImageView.f68243k0.mo60796f(this.f68324f);
                }
            }
        }
    }

    public SubsamplingScaleImageView(Context context, AttributeSet attributeSet) {
        int resourceId;
        String string;
        super(context, attributeSet);
        this.f68240j = 0;
        this.f68242k = 2.0f;
        this.f68244l = m60718m0();
        this.f68246m = -1;
        this.f68248n = 1;
        this.f68250o = 1;
        this.f68252p = Integer.MAX_VALUE;
        this.f68254q = Integer.MAX_VALUE;
        this.f68256r = AsyncTask.THREAD_POOL_EXECUTOR;
        this.f68258s = true;
        this.f68260t = true;
        this.f68262u = true;
        this.f68264v = true;
        this.f68266w = 1.0f;
        this.f68268x = 1;
        this.f68270y = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        this.f68220T = new ReentrantReadWriteLock(true);
        this.f68221U = new CompatDecoderFactory(SkiaImageDecoder.class);
        this.f68222V = new CompatDecoderFactory(SkiaImageRegionDecoder.class);
        this.f68265v0 = new float[8];
        this.f68267w0 = new float[8];
        this.f68269x0 = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setMinimumTileDpi(320);
        setGestureDetector(context);
        this.f68249n0 = new Handler(new Handler.Callback() { // from class: com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 1 && SubsamplingScaleImageView.this.f68247m0 != null) {
                    SubsamplingScaleImageView.this.f68216P = 0;
                    SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
                    SubsamplingScaleImageView.super.setOnLongClickListener(subsamplingScaleImageView.f68247m0);
                    SubsamplingScaleImageView.this.performLongClick();
                    SubsamplingScaleImageView.super.setOnLongClickListener(null);
                }
                return true;
            }
        });
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.f112871a);
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f112872b) && (string = typedArrayObtainStyledAttributes.getString(R.styleable.f112872b)) != null && string.length() > 0) {
                setImage(ImageSource.m60640a(string).m60653m());
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f112875e) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f112875e, 0)) > 0) {
                setImage(ImageSource.m60642k(resourceId).m60653m());
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f112873c)) {
                setPanEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f112873c, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f112877g)) {
                setZoomEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f112877g, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f112874d)) {
                setQuickScaleEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f112874d, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f112876f)) {
                setTileBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.f112876f, Color.argb(0, 0, 0, 0)));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f68226b0 = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: A0 */
    private int m60658A0() {
        int requiredRotation = getRequiredRotation();
        return (requiredRotation == 90 || requiredRotation == 270) ? this.f68208H : this.f68209I;
    }

    /* JADX INFO: renamed from: B0 */
    private int m60660B0() {
        int requiredRotation = getRequiredRotation();
        return (requiredRotation == 90 || requiredRotation == 270) ? this.f68209I : this.f68208H;
    }

    /* JADX INFO: renamed from: C0 */
    private void m60662C0(float f3, PointF pointF, int i3) {
        OnStateChangedListener onStateChangedListener = this.f68245l0;
        if (onStateChangedListener != null) {
            float f4 = this.f68271z;
            if (f4 != f3) {
                onStateChangedListener.mo60797a(f4, i3);
            }
        }
        if (this.f68245l0 == null || this.f68202B.equals(pointF)) {
            return;
        }
        this.f68245l0.mo60798b(getCenter(), i3);
    }

    /* JADX INFO: renamed from: E0 */
    private void m60665E0(float[] fArr, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        fArr[0] = f3;
        fArr[1] = f4;
        fArr[2] = f5;
        fArr[3] = f6;
        fArr[4] = f7;
        fArr[5] = f8;
        fArr[6] = f9;
        fArr[7] = f10;
    }

    /* JADX INFO: renamed from: I0 */
    private void m60670I0(Rect rect, Rect rect2) {
        rect2.set((int) m60672J0(rect.left), (int) m60674K0(rect.top), (int) m60672J0(rect.right), (int) m60674K0(rect.bottom));
    }

    /* JADX INFO: renamed from: J0 */
    private float m60672J0(float f3) {
        PointF pointF = this.f68202B;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f3 * this.f68271z) + pointF.x;
    }

    /* JADX INFO: renamed from: K0 */
    private float m60674K0(float f3) {
        PointF pointF = this.f68202B;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f3 * this.f68271z) + pointF.y;
    }

    /* JADX INFO: renamed from: L0 */
    private boolean m60676L0(Tile tile) {
        return m60683Q0(0.0f) <= ((float) tile.f68308a.right) && ((float) tile.f68308a.left) <= m60683Q0((float) getWidth()) && m60685R0(0.0f) <= ((float) tile.f68308a.bottom) && ((float) tile.f68308a.top) <= m60685R0((float) getHeight());
    }

    /* JADX INFO: renamed from: M0 */
    private PointF m60678M0(float f3, float f4, float f5) {
        int paddingLeft = getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
        if (this.f68259s0 == null) {
            this.f68259s0 = new ScaleAndTranslate(0.0f, new PointF(0.0f, 0.0f));
        }
        this.f68259s0.f68306a = f5;
        this.f68259s0.f68307b.set(paddingLeft - (f3 * f5), paddingTop - (f4 * f5));
        m60701d0(true, this.f68259s0);
        return this.f68259s0.f68307b;
    }

    /* JADX INFO: renamed from: Q */
    private int m60682Q(float f3) {
        int iRound;
        if (this.f68246m > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            f3 *= this.f68246m / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int iM60660B0 = (int) (m60660B0() * f3);
        int iM60658A0 = (int) (m60658A0() * f3);
        if (iM60660B0 == 0 || iM60658A0 == 0) {
            return 32;
        }
        int i3 = 1;
        if (m60658A0() > iM60658A0 || m60660B0() > iM60660B0) {
            iRound = Math.round(m60658A0() / iM60658A0);
            int iRound2 = Math.round(m60660B0() / iM60660B0);
            if (iRound >= iRound2) {
                iRound = iRound2;
            }
        } else {
            iRound = 1;
        }
        while (true) {
            int i4 = i3 * 2;
            if (i4 >= iRound) {
                return i3;
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private float m60683Q0(float f3) {
        PointF pointF = this.f68202B;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f3 - pointF.x) / this.f68271z;
    }

    /* JADX INFO: renamed from: R */
    private boolean m60684R() {
        boolean zM60711i0 = m60711i0();
        if (!this.f68241j0 && zM60711i0) {
            m60732u0();
            this.f68241j0 = true;
            m60751n0();
            OnImageEventListener onImageEventListener = this.f68243k0;
            if (onImageEventListener != null) {
                onImageEventListener.mo60792b();
            }
        }
        return zM60711i0;
    }

    /* JADX INFO: renamed from: R0 */
    private float m60685R0(float f3) {
        PointF pointF = this.f68202B;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f3 - pointF.y) / this.f68271z;
    }

    /* JADX INFO: renamed from: S */
    private boolean m60686S() {
        boolean z2 = getWidth() > 0 && getHeight() > 0 && this.f68208H > 0 && this.f68209I > 0 && (this.f68225b != null || m60711i0());
        if (!this.f68239i0 && z2) {
            m60732u0();
            this.f68239i0 = true;
            m60752q0();
            OnImageEventListener onImageEventListener = this.f68243k0;
            if (onImageEventListener != null) {
                onImageEventListener.mo60795e();
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: T */
    private void m60687T() {
        if (this.f68251o0 == null) {
            Paint paint = new Paint();
            this.f68251o0 = paint;
            paint.setAntiAlias(true);
            this.f68251o0.setFilterBitmap(true);
            this.f68251o0.setDither(true);
        }
        if ((this.f68253p0 == null || this.f68255q0 == null) && this.f68238i) {
            Paint paint2 = new Paint();
            this.f68253p0 = paint2;
            paint2.setTextSize(m60734v0(12));
            this.f68253p0.setColor(-65281);
            this.f68253p0.setStyle(Paint.Style.FILL);
            Paint paint3 = new Paint();
            this.f68255q0 = paint3;
            paint3.setColor(-65281);
            this.f68255q0.setStyle(Paint.Style.STROKE);
            this.f68255q0.setStrokeWidth(m60734v0(1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m60688U(String str, Object... objArr) {
        if (this.f68238i) {
            Log.d(f68199y0, String.format(str, objArr));
        }
    }

    /* JADX INFO: renamed from: V */
    private float m60689V(float f3, float f4, float f5, float f6) {
        float f7 = f3 - f4;
        float f8 = f5 - f6;
        return (float) Math.sqrt((f7 * f7) + (f8 * f8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public void m60690W(PointF pointF, PointF pointF2) {
        if (!this.f68260t) {
            PointF pointF3 = this.f68207G;
            if (pointF3 != null) {
                pointF.x = pointF3.x;
                pointF.y = pointF3.y;
            } else {
                pointF.x = m60660B0() / 2;
                pointF.y = m60658A0() / 2;
            }
        }
        float fMin = Math.min(this.f68242k, this.f68266w);
        float f3 = this.f68271z;
        boolean z2 = ((double) f3) <= ((double) fMin) * 0.9d || f3 == this.f68244l;
        if (!z2) {
            fMin = m60718m0();
        }
        float f4 = fMin;
        int i3 = this.f68268x;
        if (i3 == 3) {
            m60744F0(f4, pointF);
        } else if (i3 == 2 || !z2 || !this.f68260t) {
            new AnimationBuilder(f4, pointF).m60786f(false).m60784d(this.f68270y).m60781g(4).m60783c();
        } else if (i3 == 1) {
            new AnimationBuilder(f4, pointF, pointF2).m60786f(false).m60784d(this.f68270y).m60781g(4).m60783c();
        }
        invalidate();
    }

    /* JADX INFO: renamed from: X */
    private float m60691X(int i3, long j3, float f3, float f4, long j4) {
        if (i3 == 1) {
            return m60693Z(j3, f3, f4, j4);
        }
        if (i3 == 2) {
            return m60692Y(j3, f3, f4, j4);
        }
        throw new IllegalStateException("Unexpected easing type: " + i3);
    }

    /* JADX INFO: renamed from: Y */
    private float m60692Y(long j3, float f3, float f4, long j4) {
        float f5;
        float f6 = j3 / (j4 / 2.0f);
        if (f6 < 1.0f) {
            f5 = (f4 / 2.0f) * f6;
        } else {
            float f7 = f6 - 1.0f;
            f5 = (-f4) / 2.0f;
            f6 = (f7 * (f7 - 2.0f)) - 1.0f;
        }
        return (f5 * f6) + f3;
    }

    /* JADX INFO: renamed from: Z */
    private float m60693Z(long j3, float f3, float f4, long j4) {
        float f5 = j3 / j4;
        return ((-f4) * f5 * (f5 - 2.0f)) + f3;
    }

    /* JADX INFO: renamed from: a0 */
    private void m60695a0(AsyncTask asyncTask) {
        asyncTask.executeOnExecutor(this.f68256r, new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public void m60697b0(Rect rect, Rect rect2) {
        if (getRequiredRotation() == 0) {
            rect2.set(rect);
            return;
        }
        if (getRequiredRotation() == 90) {
            int i3 = rect.top;
            int i4 = this.f68209I;
            rect2.set(i3, i4 - rect.right, rect.bottom, i4 - rect.left);
        } else if (getRequiredRotation() != 180) {
            int i5 = this.f68208H;
            rect2.set(i5 - rect.bottom, rect.left, i5 - rect.top, rect.right);
        } else {
            int i6 = this.f68208H;
            int i7 = i6 - rect.right;
            int i8 = this.f68209I;
            rect2.set(i7, i8 - rect.bottom, i6 - rect.left, i8 - rect.top);
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m60699c0(boolean z2) {
        boolean z3;
        float f3 = 0.0f;
        if (this.f68202B == null) {
            this.f68202B = new PointF(0.0f, 0.0f);
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f68259s0 == null) {
            this.f68259s0 = new ScaleAndTranslate(f3, new PointF(0.0f, 0.0f));
        }
        this.f68259s0.f68306a = this.f68271z;
        this.f68259s0.f68307b.set(this.f68202B);
        m60701d0(z2, this.f68259s0);
        this.f68271z = this.f68259s0.f68306a;
        this.f68202B.set(this.f68259s0.f68307b);
        if (!z3 || this.f68250o == 4) {
            return;
        }
        this.f68202B.set(m60678M0(m60660B0() / 2, m60658A0() / 2, this.f68271z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public void m60701d0(boolean z2, ScaleAndTranslate scaleAndTranslate) {
        float fMax;
        int iMax;
        float fMax2;
        if (this.f68248n == 2 && m60750j0()) {
            z2 = false;
        }
        PointF pointF = scaleAndTranslate.f68307b;
        float fM60716l0 = m60716l0(scaleAndTranslate.f68306a);
        float fM60660B0 = m60660B0() * fM60716l0;
        float fM60658A0 = m60658A0() * fM60716l0;
        if (this.f68248n == 3 && m60750j0()) {
            pointF.x = Math.max(pointF.x, (getWidth() / 2) - fM60660B0);
            pointF.y = Math.max(pointF.y, (getHeight() / 2) - fM60658A0);
        } else if (z2) {
            pointF.x = Math.max(pointF.x, getWidth() - fM60660B0);
            pointF.y = Math.max(pointF.y, getHeight() - fM60658A0);
        } else {
            pointF.x = Math.max(pointF.x, -fM60660B0);
            pointF.y = Math.max(pointF.y, -fM60658A0);
        }
        float paddingLeft = (getPaddingLeft() > 0 || getPaddingRight() > 0) ? getPaddingLeft() / (getPaddingLeft() + getPaddingRight()) : 0.5f;
        float paddingTop = (getPaddingTop() > 0 || getPaddingBottom() > 0) ? getPaddingTop() / (getPaddingTop() + getPaddingBottom()) : 0.5f;
        if (this.f68248n != 3 || !m60750j0()) {
            if (z2) {
                fMax = Math.max(0.0f, (getWidth() - fM60660B0) * paddingLeft);
                fMax2 = Math.max(0.0f, (getHeight() - fM60658A0) * paddingTop);
            } else {
                fMax = Math.max(0, getWidth());
                iMax = Math.max(0, getHeight());
            }
            pointF.x = Math.min(pointF.x, fMax);
            pointF.y = Math.min(pointF.y, fMax2);
            scaleAndTranslate.f68306a = fM60716l0;
        }
        fMax = Math.max(0, getWidth() / 2);
        iMax = Math.max(0, getHeight() / 2);
        fMax2 = iMax;
        pointF.x = Math.min(pointF.x, fMax);
        pointF.y = Math.min(pointF.y, fMax2);
        scaleAndTranslate.f68306a = fM60716l0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public int m60703e0(Context context, String str) {
        int i3 = 0;
        if (!str.startsWith("content")) {
            if (!str.startsWith("file:///") || str.startsWith("file:///android_asset/")) {
                return 0;
            }
            try {
                int iM30720c = new ExifInterface(str.substring(7)).m30720c("Orientation", 1);
                if (iM30720c != 1 && iM30720c != 0) {
                    if (iM30720c == 6) {
                        return 90;
                    }
                    if (iM30720c == 3) {
                        return 180;
                    }
                    if (iM30720c == 8) {
                        return 270;
                    }
                    Log.w(f68199y0, "Unsupported EXIF orientation: " + iM30720c);
                    return 0;
                }
                return 0;
            } catch (Exception unused) {
                Log.w(f68199y0, "Could not get EXIF orientation of image");
                return 0;
            }
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse(str), new String[]{"orientation"}, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    int i4 = cursorQuery.getInt(0);
                    if (!f68200z0.contains(Integer.valueOf(i4)) || i4 == -1) {
                        Log.w(f68199y0, "Unsupported orientation: " + i4);
                    } else {
                        i3 = i4;
                    }
                }
                if (cursorQuery == null) {
                    return i3;
                }
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } catch (Exception unused2) {
            Log.w(f68199y0, "Could not get orientation of image from media store");
            if (cursorQuery == null) {
                return 0;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: f0 */
    private Point m60705f0(Canvas canvas) {
        return new Point(Math.min(canvas.getMaximumBitmapWidth(), this.f68252p), Math.min(canvas.getMaximumBitmapHeight(), this.f68254q));
    }

    /* JADX INFO: renamed from: g0 */
    private synchronized void m60707g0(Point point) {
        try {
            m60688U("initialiseBaseLayer maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
            ScaleAndTranslate scaleAndTranslate = new ScaleAndTranslate(0.0f, new PointF(0.0f, 0.0f));
            this.f68259s0 = scaleAndTranslate;
            m60701d0(true, scaleAndTranslate);
            int iM60682Q = m60682Q(this.f68259s0.f68306a);
            this.f68234g = iM60682Q;
            if (iM60682Q > 1) {
                this.f68234g = iM60682Q / 2;
            }
            if (this.f68234g != 1 || this.f68211K != null || m60660B0() >= point.x || m60658A0() >= point.y) {
                m60709h0(point);
                Iterator it = ((List) this.f68236h.get(Integer.valueOf(this.f68234g))).iterator();
                while (it.hasNext()) {
                    m60695a0(new TileLoadTask(this, this.f68219S, (Tile) it.next()));
                }
                m60736w0(true);
            } else {
                this.f68219S.mo60822a();
                this.f68219S = null;
                m60695a0(new BitmapLoadTask(this, getContext(), this.f68221U, this.f68232f, false));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return f68198E0;
    }

    @AnyThread
    private int getRequiredRotation() {
        int i3 = this.f68240j;
        return i3 == -1 ? this.f68210J : i3;
    }

    /* JADX INFO: renamed from: h0 */
    private void m60709h0(Point point) {
        Point point2 = point;
        m60688U("initialiseTileMap maxTileDimensions=%dx%d", Integer.valueOf(point2.x), Integer.valueOf(point2.y));
        this.f68236h = new LinkedHashMap();
        int i3 = this.f68234g;
        int i4 = 1;
        int i5 = 1;
        while (true) {
            int iM60660B0 = m60660B0() / i4;
            int iM60658A0 = m60658A0() / i5;
            int i6 = iM60660B0 / i3;
            int i7 = iM60658A0 / i3;
            while (true) {
                if (i6 + i4 + 1 <= point2.x && (i6 <= ((double) getWidth()) * 1.25d || i3 >= this.f68234g)) {
                    break;
                }
                i4++;
                iM60660B0 = m60660B0() / i4;
                i6 = iM60660B0 / i3;
                point2 = point;
            }
            while (true) {
                if (i7 + i5 + 1 <= point2.y && (i7 <= ((double) getHeight()) * 1.25d || i3 >= this.f68234g)) {
                    break;
                }
                i5++;
                iM60658A0 = m60658A0() / i5;
                i7 = iM60658A0 / i3;
                point2 = point;
            }
            ArrayList arrayList = new ArrayList(i4 * i5);
            int i8 = 0;
            while (i8 < i4) {
                int i9 = 0;
                while (i9 < i5) {
                    Tile tile = new Tile();
                    tile.f68309b = i3;
                    tile.f68312e = i3 == this.f68234g;
                    tile.f68308a = new Rect(i8 * iM60660B0, i9 * iM60658A0, i8 == i4 + (-1) ? m60660B0() : (i8 + 1) * iM60660B0, i9 == i5 + (-1) ? m60658A0() : (i9 + 1) * iM60658A0);
                    tile.f68313f = new Rect(0, 0, 0, 0);
                    tile.f68314g = new Rect(tile.f68308a);
                    arrayList.add(tile);
                    i9++;
                }
                i8++;
            }
            this.f68236h.put(Integer.valueOf(i3), arrayList);
            if (i3 == 1) {
                return;
            }
            i3 /= 2;
            point2 = point;
        }
    }

    /* JADX INFO: renamed from: i0 */
    private boolean m60711i0() {
        boolean z2 = true;
        if (this.f68225b != null && !this.f68227c) {
            return true;
        }
        Map map = this.f68236h;
        if (map == null) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (((Integer) entry.getKey()).intValue() == this.f68234g) {
                for (Tile tile : (List) entry.getValue()) {
                    if (tile.f68311d || tile.f68310c == null) {
                        z2 = false;
                    }
                }
            }
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public PointF m60714k0(float f3, float f4, float f5, PointF pointF) {
        PointF pointFM60678M0 = m60678M0(f3, f4, f5);
        pointF.set(((getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2)) - pointFM60678M0.x) / f5, ((getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2)) - pointFM60678M0.y) / f5);
        return pointF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public float m60716l0(float f3) {
        return Math.min(this.f68242k, Math.max(m60718m0(), f3));
    }

    /* JADX INFO: renamed from: m0 */
    private float m60718m0() {
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i3 = this.f68250o;
        if (i3 == 2 || i3 == 4) {
            return Math.max((getWidth() - paddingLeft) / m60660B0(), (getHeight() - paddingBottom) / m60658A0());
        }
        if (i3 == 3) {
            float f3 = this.f68244l;
            if (f3 > 0.0f) {
                return f3;
            }
        }
        return Math.min((getWidth() - paddingLeft) / m60660B0(), (getHeight() - paddingBottom) / m60658A0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public synchronized void m60721o0(Bitmap bitmap, int i3, boolean z2) {
        OnImageEventListener onImageEventListener;
        try {
            m60688U("onImageLoaded", new Object[0]);
            int i4 = this.f68208H;
            if (i4 > 0 && this.f68209I > 0 && (i4 != bitmap.getWidth() || this.f68209I != bitmap.getHeight())) {
                m60740y0(false);
            }
            Bitmap bitmap2 = this.f68225b;
            if (bitmap2 != null && !this.f68229d) {
                bitmap2.recycle();
            }
            if (this.f68225b != null && this.f68229d && (onImageEventListener = this.f68243k0) != null) {
                onImageEventListener.mo60791a();
            }
            this.f68227c = false;
            this.f68229d = z2;
            this.f68225b = bitmap;
            this.f68208H = bitmap.getWidth();
            this.f68209I = bitmap.getHeight();
            this.f68210J = i3;
            boolean zM60686S = m60686S();
            boolean zM60684R = m60684R();
            if (zM60686S || zM60684R) {
                invalidate();
                requestLayout();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public synchronized void m60723p0(Bitmap bitmap) {
        try {
            m60688U("onPreviewLoaded", new Object[0]);
            if (this.f68225b == null && !this.f68241j0) {
                Rect rect = this.f68212L;
                if (rect != null) {
                    this.f68225b = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), this.f68212L.height());
                } else {
                    this.f68225b = bitmap;
                }
                this.f68227c = true;
                if (m60686S()) {
                    invalidate();
                    requestLayout();
                }
                return;
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public synchronized void m60726r0() {
        Bitmap bitmap;
        try {
            m60688U("onTileLoaded", new Object[0]);
            m60686S();
            m60684R();
            if (m60711i0() && (bitmap = this.f68225b) != null) {
                if (!this.f68229d) {
                    bitmap.recycle();
                }
                this.f68225b = null;
                OnImageEventListener onImageEventListener = this.f68243k0;
                if (onImageEventListener != null && this.f68229d) {
                    onImageEventListener.mo60791a();
                }
                this.f68227c = false;
                this.f68229d = false;
            }
            invalidate();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public synchronized void m60728s0(ImageRegionDecoder imageRegionDecoder, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        try {
            m60688U("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(this.f68240j));
            int i9 = this.f68208H;
            if (i9 > 0 && (i8 = this.f68209I) > 0 && (i9 != i3 || i8 != i4)) {
                m60740y0(false);
                Bitmap bitmap = this.f68225b;
                if (bitmap != null) {
                    if (!this.f68229d) {
                        bitmap.recycle();
                    }
                    this.f68225b = null;
                    OnImageEventListener onImageEventListener = this.f68243k0;
                    if (onImageEventListener != null && this.f68229d) {
                        onImageEventListener.mo60791a();
                    }
                    this.f68227c = false;
                    this.f68229d = false;
                }
            }
            this.f68219S = imageRegionDecoder;
            this.f68208H = i3;
            this.f68209I = i4;
            this.f68210J = i5;
            m60686S();
            if (!m60684R() && (i6 = this.f68252p) > 0 && i6 != Integer.MAX_VALUE && (i7 = this.f68254q) > 0 && i7 != Integer.MAX_VALUE && getWidth() > 0 && getHeight() > 0) {
                m60707g0(new Point(this.f68252p, this.f68254q));
            }
            invalidate();
            requestLayout();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(final Context context) {
        this.f68217Q = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (!SubsamplingScaleImageView.this.f68262u || !SubsamplingScaleImageView.this.f68239i0 || SubsamplingScaleImageView.this.f68202B == null) {
                    return super.onDoubleTapEvent(motionEvent);
                }
                SubsamplingScaleImageView.this.setGestureDetector(context);
                if (!SubsamplingScaleImageView.this.f68264v) {
                    SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
                    subsamplingScaleImageView.m60690W(subsamplingScaleImageView.m60749P0(new PointF(motionEvent.getX(), motionEvent.getY())), new PointF(motionEvent.getX(), motionEvent.getY()));
                    return true;
                }
                SubsamplingScaleImageView.this.f68223W = new PointF(motionEvent.getX(), motionEvent.getY());
                SubsamplingScaleImageView.this.f68203C = new PointF(SubsamplingScaleImageView.this.f68202B.x, SubsamplingScaleImageView.this.f68202B.y);
                SubsamplingScaleImageView subsamplingScaleImageView2 = SubsamplingScaleImageView.this;
                subsamplingScaleImageView2.f68201A = subsamplingScaleImageView2.f68271z;
                SubsamplingScaleImageView.this.f68215O = true;
                SubsamplingScaleImageView.this.f68213M = true;
                SubsamplingScaleImageView.this.f68228c0 = -1.0f;
                SubsamplingScaleImageView subsamplingScaleImageView3 = SubsamplingScaleImageView.this;
                subsamplingScaleImageView3.f68233f0 = subsamplingScaleImageView3.m60749P0(subsamplingScaleImageView3.f68223W);
                SubsamplingScaleImageView.this.f68235g0 = new PointF(motionEvent.getX(), motionEvent.getY());
                SubsamplingScaleImageView.this.f68231e0 = new PointF(SubsamplingScaleImageView.this.f68233f0.x, SubsamplingScaleImageView.this.f68233f0.y);
                SubsamplingScaleImageView.this.f68230d0 = false;
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
                if (!SubsamplingScaleImageView.this.f68260t || !SubsamplingScaleImageView.this.f68239i0 || SubsamplingScaleImageView.this.f68202B == null || motionEvent == null || motionEvent2 == null || ((Math.abs(motionEvent.getX() - motionEvent2.getX()) <= 50.0f && Math.abs(motionEvent.getY() - motionEvent2.getY()) <= 50.0f) || ((Math.abs(f3) <= 500.0f && Math.abs(f4) <= 500.0f) || SubsamplingScaleImageView.this.f68213M))) {
                    return super.onFling(motionEvent, motionEvent2, f3, f4);
                }
                PointF pointF = new PointF(SubsamplingScaleImageView.this.f68202B.x + (f3 * 0.25f), SubsamplingScaleImageView.this.f68202B.y + (f4 * 0.25f));
                new AnimationBuilder(new PointF(((SubsamplingScaleImageView.this.getWidth() / 2) - pointF.x) / SubsamplingScaleImageView.this.f68271z, ((SubsamplingScaleImageView.this.getHeight() / 2) - pointF.y) / SubsamplingScaleImageView.this.f68271z)).m60785e(1).m60782h(false).m60781g(3).m60783c();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                SubsamplingScaleImageView.this.performClick();
                return true;
            }
        });
        this.f68218R = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                SubsamplingScaleImageView.this.performClick();
                return true;
            }
        });
    }

    public static void setPreferredBitmapConfig(Bitmap.Config config) {
        f68198E0 = config;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        if (r1 != 262) goto L133;
     */
    /* JADX INFO: renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m60730t0(MotionEvent motionEvent) {
        boolean z2;
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 5) {
                        if (action != 6) {
                            if (action != 261) {
                            }
                        }
                    }
                } else if (this.f68216P > 0) {
                    if (pointerCount < 2) {
                        if (this.f68215O) {
                            float fAbs = (Math.abs(this.f68235g0.y - motionEvent.getY()) * 2.0f) + this.f68226b0;
                            if (this.f68228c0 == -1.0f) {
                                this.f68228c0 = fAbs;
                            }
                            float y2 = motionEvent.getY();
                            PointF pointF = this.f68231e0;
                            boolean z3 = y2 > pointF.y;
                            pointF.set(0.0f, motionEvent.getY());
                            float f3 = 1.0f;
                            float fAbs2 = Math.abs(1.0f - (fAbs / this.f68228c0)) * 0.5f;
                            if (fAbs2 > 0.03f || this.f68230d0) {
                                this.f68230d0 = true;
                                if (this.f68228c0 > 0.0f) {
                                    f3 = z3 ? fAbs2 + 1.0f : 1.0f - fAbs2;
                                }
                                double d3 = this.f68271z;
                                float fMax = Math.max(m60718m0(), Math.min(this.f68242k, this.f68271z * f3));
                                this.f68271z = fMax;
                                if (this.f68260t) {
                                    PointF pointF2 = this.f68223W;
                                    float f4 = pointF2.x;
                                    PointF pointF3 = this.f68203C;
                                    float f5 = f4 - pointF3.x;
                                    float f6 = pointF2.y;
                                    float f7 = f6 - pointF3.y;
                                    float f8 = this.f68201A;
                                    float f9 = f5 * (fMax / f8);
                                    float f10 = f7 * (fMax / f8);
                                    PointF pointF4 = this.f68202B;
                                    pointF4.x = f4 - f9;
                                    pointF4.y = f6 - f10;
                                    if ((((double) m60658A0()) * d3 < getHeight() && this.f68271z * m60658A0() >= getHeight()) || (d3 * ((double) m60660B0()) < getWidth() && this.f68271z * m60660B0() >= getWidth())) {
                                        m60699c0(true);
                                        this.f68223W.set(m60746H0(this.f68233f0));
                                        this.f68203C.set(this.f68202B);
                                        this.f68201A = this.f68271z;
                                        fAbs = 0.0f;
                                    }
                                } else if (this.f68207G != null) {
                                    this.f68202B.x = (getWidth() / 2) - (this.f68271z * this.f68207G.x);
                                    this.f68202B.y = (getHeight() / 2) - (this.f68271z * this.f68207G.y);
                                } else {
                                    this.f68202B.x = (getWidth() / 2) - (this.f68271z * (m60660B0() / 2));
                                    this.f68202B.y = (getHeight() / 2) - (this.f68271z * (m60658A0() / 2));
                                }
                            }
                            this.f68228c0 = fAbs;
                            m60699c0(true);
                            m60736w0(this.f68258s);
                        } else if (!this.f68213M) {
                            float fAbs3 = Math.abs(motionEvent.getX() - this.f68223W.x);
                            float fAbs4 = Math.abs(motionEvent.getY() - this.f68223W.y);
                            float f11 = this.f68269x0 * 5.0f;
                            if (fAbs3 > f11 || fAbs4 > f11 || this.f68214N) {
                                this.f68202B.x = this.f68203C.x + (motionEvent.getX() - this.f68223W.x);
                                this.f68202B.y = this.f68203C.y + (motionEvent.getY() - this.f68223W.y);
                                PointF pointF5 = this.f68202B;
                                float f12 = pointF5.x;
                                float f13 = pointF5.y;
                                m60699c0(true);
                                PointF pointF6 = this.f68202B;
                                boolean z4 = f12 != pointF6.x;
                                float f14 = pointF6.y;
                                boolean z5 = f13 != f14;
                                boolean z6 = z4 && fAbs3 > fAbs4 && !this.f68214N;
                                boolean z7 = z5 && fAbs4 > fAbs3 && !this.f68214N;
                                boolean z8 = f13 == f14 && fAbs4 > 3.0f * f11;
                                if (!z6 && !z7 && (!z4 || !z5 || z8 || this.f68214N)) {
                                    this.f68214N = true;
                                } else if (fAbs3 > f11 || fAbs4 > f11) {
                                    this.f68216P = 0;
                                    this.f68249n0.removeMessages(1);
                                    m60738x0(false);
                                }
                                if (!this.f68260t) {
                                    PointF pointF7 = this.f68202B;
                                    PointF pointF8 = this.f68203C;
                                    pointF7.x = pointF8.x;
                                    pointF7.y = pointF8.y;
                                    m60738x0(false);
                                }
                                m60736w0(this.f68258s);
                            }
                        }
                        this.f68249n0.removeMessages(1);
                        invalidate();
                        return true;
                    }
                    float fM60689V = m60689V(motionEvent.getX(0), motionEvent.getX(1), motionEvent.getY(0), motionEvent.getY(1));
                    float x2 = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
                    float y3 = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
                    if (this.f68262u) {
                        PointF pointF9 = this.f68223W;
                        if (m60689V(pointF9.x, x2, pointF9.y, y3) > 5.0f || Math.abs(fM60689V - this.f68224a0) > 5.0f || this.f68214N) {
                            this.f68213M = true;
                            this.f68214N = true;
                            double d4 = this.f68271z;
                            float fMin = Math.min(this.f68242k, (fM60689V / this.f68224a0) * this.f68201A);
                            this.f68271z = fMin;
                            if (fMin <= m60718m0()) {
                                this.f68224a0 = fM60689V;
                                this.f68201A = m60718m0();
                                this.f68223W.set(x2, y3);
                                this.f68203C.set(this.f68202B);
                            } else if (this.f68260t) {
                                PointF pointF10 = this.f68223W;
                                float f15 = pointF10.x;
                                PointF pointF11 = this.f68203C;
                                float f16 = f15 - pointF11.x;
                                float f17 = pointF10.y - pointF11.y;
                                float f18 = this.f68271z;
                                float f19 = this.f68201A;
                                float f20 = f16 * (f18 / f19);
                                float f21 = f17 * (f18 / f19);
                                PointF pointF12 = this.f68202B;
                                pointF12.x = x2 - f20;
                                pointF12.y = y3 - f21;
                                if ((((double) m60658A0()) * d4 < getHeight() && this.f68271z * m60658A0() >= getHeight()) || (d4 * ((double) m60660B0()) < getWidth() && this.f68271z * m60660B0() >= getWidth())) {
                                    m60699c0(true);
                                    this.f68223W.set(x2, y3);
                                    this.f68203C.set(this.f68202B);
                                    this.f68201A = this.f68271z;
                                    this.f68224a0 = fM60689V;
                                }
                            } else if (this.f68207G != null) {
                                this.f68202B.x = (getWidth() / 2) - (this.f68271z * this.f68207G.x);
                                this.f68202B.y = (getHeight() / 2) - (this.f68271z * this.f68207G.y);
                            } else {
                                this.f68202B.x = (getWidth() / 2) - (this.f68271z * (m60660B0() / 2));
                                this.f68202B.y = (getHeight() / 2) - (this.f68271z * (m60658A0() / 2));
                            }
                            m60699c0(true);
                            m60736w0(this.f68258s);
                            this.f68249n0.removeMessages(1);
                            invalidate();
                            return true;
                        }
                    }
                }
                return false;
            }
            this.f68249n0.removeMessages(1);
            if (this.f68215O) {
                this.f68215O = false;
                if (!this.f68230d0) {
                    m60690W(this.f68233f0, this.f68223W);
                }
            }
            if (this.f68216P <= 0 || !((z2 = this.f68213M) || this.f68214N)) {
                if (pointerCount == 1) {
                    this.f68213M = false;
                    this.f68214N = false;
                    this.f68216P = 0;
                }
                return true;
            }
            if (z2 && pointerCount == 2) {
                this.f68214N = true;
                PointF pointF13 = this.f68203C;
                PointF pointF14 = this.f68202B;
                pointF13.set(pointF14.x, pointF14.y);
                if (motionEvent.getActionIndex() == 1) {
                    this.f68223W.set(motionEvent.getX(0), motionEvent.getY(0));
                } else {
                    this.f68223W.set(motionEvent.getX(1), motionEvent.getY(1));
                }
            }
            if (pointerCount < 3) {
                this.f68213M = false;
            }
            if (pointerCount < 2) {
                this.f68214N = false;
                this.f68216P = 0;
            }
            m60736w0(true);
            return true;
        }
        this.f68237h0 = null;
        m60738x0(true);
        this.f68216P = Math.max(this.f68216P, pointerCount);
        if (pointerCount >= 2) {
            if (this.f68262u) {
                float fM60689V2 = m60689V(motionEvent.getX(0), motionEvent.getX(1), motionEvent.getY(0), motionEvent.getY(1));
                this.f68201A = this.f68271z;
                this.f68224a0 = fM60689V2;
                PointF pointF15 = this.f68203C;
                PointF pointF16 = this.f68202B;
                pointF15.set(pointF16.x, pointF16.y);
                this.f68223W.set((motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f, (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f);
            } else {
                this.f68216P = 0;
            }
            this.f68249n0.removeMessages(1);
        } else if (!this.f68215O) {
            PointF pointF17 = this.f68203C;
            PointF pointF18 = this.f68202B;
            pointF17.set(pointF18.x, pointF18.y);
            this.f68223W.set(motionEvent.getX(), motionEvent.getY());
            this.f68249n0.sendEmptyMessageDelayed(1, 600L);
        }
        return true;
    }

    /* JADX INFO: renamed from: u0 */
    private void m60732u0() {
        Float f3;
        if (getWidth() == 0 || getHeight() == 0 || this.f68208H <= 0 || this.f68209I <= 0) {
            return;
        }
        if (this.f68206F != null && (f3 = this.f68205E) != null) {
            this.f68271z = f3.floatValue();
            if (this.f68202B == null) {
                this.f68202B = new PointF();
            }
            this.f68202B.x = (getWidth() / 2) - (this.f68271z * this.f68206F.x);
            this.f68202B.y = (getHeight() / 2) - (this.f68271z * this.f68206F.y);
            this.f68206F = null;
            this.f68205E = null;
            m60699c0(true);
            m60736w0(true);
        }
        m60699c0(false);
    }

    /* JADX INFO: renamed from: v0 */
    private int m60734v0(int i3) {
        return (int) (this.f68269x0 * i3);
    }

    /* JADX INFO: renamed from: w0 */
    private void m60736w0(boolean z2) {
        if (this.f68219S == null || this.f68236h == null) {
            return;
        }
        int iMin = Math.min(this.f68234g, m60682Q(this.f68271z));
        Iterator it = this.f68236h.entrySet().iterator();
        while (it.hasNext()) {
            for (Tile tile : (List) ((Map.Entry) it.next()).getValue()) {
                if (tile.f68309b < iMin || (tile.f68309b > iMin && tile.f68309b != this.f68234g)) {
                    tile.f68312e = false;
                    if (tile.f68310c != null) {
                        tile.f68310c.recycle();
                        tile.f68310c = null;
                    }
                }
                if (tile.f68309b == iMin) {
                    if (m60676L0(tile)) {
                        tile.f68312e = true;
                        if (!tile.f68311d && tile.f68310c == null && z2) {
                            m60695a0(new TileLoadTask(this, this.f68219S, tile));
                        }
                    } else if (tile.f68309b != this.f68234g) {
                        tile.f68312e = false;
                        if (tile.f68310c != null) {
                            tile.f68310c.recycle();
                            tile.f68310c = null;
                        }
                    }
                } else if (tile.f68309b == this.f68234g) {
                    tile.f68312e = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m60738x0(boolean z2) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z2);
        }
    }

    /* JADX INFO: renamed from: y0 */
    private void m60740y0(boolean z2) {
        OnImageEventListener onImageEventListener;
        m60688U("reset newImage=" + z2, new Object[0]);
        this.f68271z = 0.0f;
        this.f68201A = 0.0f;
        this.f68202B = null;
        this.f68203C = null;
        this.f68204D = null;
        this.f68205E = Float.valueOf(0.0f);
        this.f68206F = null;
        this.f68207G = null;
        this.f68213M = false;
        this.f68214N = false;
        this.f68215O = false;
        this.f68216P = 0;
        this.f68234g = 0;
        this.f68223W = null;
        this.f68224a0 = 0.0f;
        this.f68228c0 = 0.0f;
        this.f68230d0 = false;
        this.f68233f0 = null;
        this.f68231e0 = null;
        this.f68235g0 = null;
        this.f68237h0 = null;
        this.f68259s0 = null;
        this.f68261t0 = null;
        this.f68263u0 = null;
        if (z2) {
            this.f68232f = null;
            this.f68220T.writeLock().lock();
            try {
                ImageRegionDecoder imageRegionDecoder = this.f68219S;
                if (imageRegionDecoder != null) {
                    imageRegionDecoder.mo60822a();
                    this.f68219S = null;
                }
                this.f68220T.writeLock().unlock();
                Bitmap bitmap = this.f68225b;
                if (bitmap != null && !this.f68229d) {
                    bitmap.recycle();
                }
                if (this.f68225b != null && this.f68229d && (onImageEventListener = this.f68243k0) != null) {
                    onImageEventListener.mo60791a();
                }
                this.f68208H = 0;
                this.f68209I = 0;
                this.f68210J = 0;
                this.f68211K = null;
                this.f68212L = null;
                this.f68239i0 = false;
                this.f68241j0 = false;
                this.f68225b = null;
                this.f68227c = false;
                this.f68229d = false;
            } catch (Throwable th) {
                this.f68220T.writeLock().unlock();
                throw th;
            }
        }
        Map map = this.f68236h;
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                for (Tile tile : (List) ((Map.Entry) it.next()).getValue()) {
                    tile.f68312e = false;
                    if (tile.f68310c != null) {
                        tile.f68310c.recycle();
                        tile.f68310c = null;
                    }
                }
            }
            this.f68236h = null;
        }
        setGestureDetector(getContext());
    }

    /* JADX INFO: renamed from: z0 */
    private void m60742z0(ImageViewState imageViewState) {
        if (imageViewState == null || !f68200z0.contains(Integer.valueOf(imageViewState.m60655b()))) {
            return;
        }
        this.f68240j = imageViewState.m60655b();
        this.f68205E = Float.valueOf(imageViewState.m60656c());
        this.f68206F = imageViewState.m60654a();
        invalidate();
    }

    /* JADX INFO: renamed from: D0 */
    public final void m60743D0(ImageSource imageSource, ImageSource imageSource2, ImageViewState imageViewState) {
        if (imageSource == null) {
            throw new NullPointerException("imageSource must not be null");
        }
        m60740y0(true);
        if (imageViewState != null) {
            m60742z0(imageViewState);
        }
        if (imageSource2 != null) {
            if (imageSource.m60644c() != null) {
                throw new IllegalArgumentException("Preview image cannot be used when a bitmap is provided for the main image");
            }
            if (imageSource.m60648g() <= 0 || imageSource.m60646e() <= 0) {
                throw new IllegalArgumentException("Preview image cannot be used unless dimensions are provided for the main image");
            }
            this.f68208H = imageSource.m60648g();
            this.f68209I = imageSource.m60646e();
            this.f68212L = imageSource2.m60647f();
            if (imageSource2.m60644c() != null) {
                this.f68229d = imageSource2.m60651j();
                m60723p0(imageSource2.m60644c());
            } else {
                Uri uriM60650i = imageSource2.m60650i();
                if (uriM60650i == null && imageSource2.m60645d() != null) {
                    uriM60650i = Uri.parse("android.resource://" + getContext().getPackageName() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + imageSource2.m60645d());
                }
                m60695a0(new BitmapLoadTask(this, getContext(), this.f68221U, uriM60650i, true));
            }
        }
        if (imageSource.m60644c() != null && imageSource.m60647f() != null) {
            m60721o0(Bitmap.createBitmap(imageSource.m60644c(), imageSource.m60647f().left, imageSource.m60647f().top, imageSource.m60647f().width(), imageSource.m60647f().height()), 0, false);
            return;
        }
        if (imageSource.m60644c() != null) {
            m60721o0(imageSource.m60644c(), 0, imageSource.m60651j());
            return;
        }
        this.f68211K = imageSource.m60647f();
        Uri uriM60650i2 = imageSource.m60650i();
        this.f68232f = uriM60650i2;
        if (uriM60650i2 == null && imageSource.m60645d() != null) {
            this.f68232f = Uri.parse("android.resource://" + getContext().getPackageName() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + imageSource.m60645d());
        }
        if (imageSource.m60649h() || this.f68211K != null) {
            m60695a0(new TilesInitTask(this, getContext(), this.f68222V, this.f68232f));
        } else {
            m60695a0(new BitmapLoadTask(this, getContext(), this.f68221U, this.f68232f, false));
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m60744F0(float f3, PointF pointF) {
        this.f68237h0 = null;
        this.f68205E = Float.valueOf(f3);
        this.f68206F = pointF;
        this.f68207G = pointF;
        invalidate();
    }

    /* JADX INFO: renamed from: G0 */
    public final PointF m60745G0(float f3, float f4, PointF pointF) {
        if (this.f68202B == null) {
            return null;
        }
        pointF.set(m60672J0(f3), m60674K0(f4));
        return pointF;
    }

    /* JADX INFO: renamed from: H0 */
    public final PointF m60746H0(PointF pointF) {
        return m60745G0(pointF.x, pointF.y, new PointF());
    }

    /* JADX INFO: renamed from: N0 */
    public final PointF m60747N0(float f3, float f4) {
        return m60748O0(f3, f4, new PointF());
    }

    /* JADX INFO: renamed from: O0 */
    public final PointF m60748O0(float f3, float f4, PointF pointF) {
        if (this.f68202B == null) {
            return null;
        }
        pointF.set(m60683Q0(f3), m60685R0(f4));
        return pointF;
    }

    /* JADX INFO: renamed from: P0 */
    public final PointF m60749P0(PointF pointF) {
        return m60748O0(pointF.x, pointF.y, new PointF());
    }

    public final int getAppliedOrientation() {
        return getRequiredRotation();
    }

    @Nullable
    public final PointF getCenter() {
        return m60747N0(getWidth() / 2, getHeight() / 2);
    }

    public float getMaxScale() {
        return this.f68242k;
    }

    public final float getMinScale() {
        return m60718m0();
    }

    public final int getOrientation() {
        return this.f68240j;
    }

    public final int getSHeight() {
        return this.f68209I;
    }

    public final int getSWidth() {
        return this.f68208H;
    }

    public final float getScale() {
        return this.f68271z;
    }

    @Nullable
    public final ImageViewState getState() {
        if (this.f68202B == null || this.f68208H <= 0 || this.f68209I <= 0) {
            return null;
        }
        return new ImageViewState(getScale(), getCenter(), getOrientation());
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m60750j0() {
        return this.f68239i0;
    }

    /* JADX INFO: renamed from: n0 */
    protected void m60751n0() {
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i3;
        float height;
        super.onDraw(canvas);
        m60687T();
        if (this.f68208H == 0 || this.f68209I == 0 || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        if (this.f68236h == null && this.f68219S != null) {
            m60707g0(m60705f0(canvas));
        }
        if (m60686S()) {
            m60732u0();
            Anim anim = this.f68237h0;
            if (anim != null && anim.f68281f != null) {
                float f3 = this.f68271z;
                if (this.f68204D == null) {
                    this.f68204D = new PointF(0.0f, 0.0f);
                }
                this.f68204D.set(this.f68202B);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f68237h0.f68287l;
                boolean z2 = jCurrentTimeMillis > this.f68237h0.f68283h;
                long jMin = Math.min(jCurrentTimeMillis, this.f68237h0.f68283h);
                this.f68271z = m60691X(this.f68237h0.f68285j, jMin, this.f68237h0.f68276a, this.f68237h0.f68277b - this.f68237h0.f68276a, this.f68237h0.f68283h);
                float fM60691X = m60691X(this.f68237h0.f68285j, jMin, this.f68237h0.f68281f.x, this.f68237h0.f68282g.x - this.f68237h0.f68281f.x, this.f68237h0.f68283h);
                float fM60691X2 = m60691X(this.f68237h0.f68285j, jMin, this.f68237h0.f68281f.y, this.f68237h0.f68282g.y - this.f68237h0.f68281f.y, this.f68237h0.f68283h);
                this.f68202B.x -= m60672J0(this.f68237h0.f68279d.x) - fM60691X;
                this.f68202B.y -= m60674K0(this.f68237h0.f68279d.y) - fM60691X2;
                m60699c0(z2 || this.f68237h0.f68276a == this.f68237h0.f68277b);
                m60662C0(f3, this.f68204D, this.f68237h0.f68286k);
                m60736w0(z2);
                if (z2) {
                    if (this.f68237h0.f68288m != null) {
                        try {
                            this.f68237h0.f68288m.onComplete();
                        } catch (Exception e3) {
                            Log.w(f68199y0, "Error thrown by animation listener", e3);
                        }
                    }
                    this.f68237h0 = null;
                }
                invalidate();
            }
            if (this.f68236h == null || !m60711i0()) {
                i3 = 35;
                Bitmap bitmap = this.f68225b;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width = this.f68271z;
                    if (this.f68227c) {
                        width *= this.f68208H / this.f68225b.getWidth();
                        height = this.f68271z * (this.f68209I / this.f68225b.getHeight());
                    } else {
                        height = width;
                    }
                    if (this.f68261t0 == null) {
                        this.f68261t0 = new Matrix();
                    }
                    this.f68261t0.reset();
                    this.f68261t0.postScale(width, height);
                    this.f68261t0.postRotate(getRequiredRotation());
                    Matrix matrix = this.f68261t0;
                    PointF pointF = this.f68202B;
                    matrix.postTranslate(pointF.x, pointF.y);
                    if (getRequiredRotation() == 180) {
                        Matrix matrix2 = this.f68261t0;
                        float f4 = this.f68271z;
                        matrix2.postTranslate(this.f68208H * f4, f4 * this.f68209I);
                    } else if (getRequiredRotation() == 90) {
                        this.f68261t0.postTranslate(this.f68271z * this.f68209I, 0.0f);
                    } else if (getRequiredRotation() == 270) {
                        this.f68261t0.postTranslate(0.0f, this.f68271z * this.f68208H);
                    }
                    if (this.f68257r0 != null) {
                        if (this.f68263u0 == null) {
                            this.f68263u0 = new RectF();
                        }
                        this.f68263u0.set(0.0f, 0.0f, this.f68227c ? this.f68225b.getWidth() : this.f68208H, this.f68227c ? this.f68225b.getHeight() : this.f68209I);
                        this.f68261t0.mapRect(this.f68263u0);
                        canvas.drawRect(this.f68263u0, this.f68257r0);
                    }
                    canvas.drawBitmap(this.f68225b, this.f68261t0, this.f68251o0);
                }
            } else {
                int iMin = Math.min(this.f68234g, m60682Q(this.f68271z));
                boolean z3 = false;
                for (Map.Entry entry : this.f68236h.entrySet()) {
                    if (((Integer) entry.getKey()).intValue() == iMin) {
                        for (Tile tile : (List) entry.getValue()) {
                            if (tile.f68312e && (tile.f68311d || tile.f68310c == null)) {
                                z3 = true;
                            }
                        }
                    }
                }
                for (Map.Entry entry2 : this.f68236h.entrySet()) {
                    if (((Integer) entry2.getKey()).intValue() == iMin || z3) {
                        for (Tile tile2 : (List) entry2.getValue()) {
                            m60670I0(tile2.f68308a, tile2.f68313f);
                            if (tile2.f68311d || tile2.f68310c == null) {
                                if (tile2.f68311d && this.f68238i) {
                                    canvas.drawText("LOADING", tile2.f68313f.left + m60734v0(5), tile2.f68313f.top + m60734v0(35), this.f68253p0);
                                }
                                if (!tile2.f68312e && this.f68238i) {
                                    canvas.drawText("ISS " + tile2.f68309b + " RECT " + tile2.f68308a.top + StringUtils.COMMA + tile2.f68308a.left + StringUtils.COMMA + tile2.f68308a.bottom + StringUtils.COMMA + tile2.f68308a.right, tile2.f68313f.left + m60734v0(5), tile2.f68313f.top + m60734v0(15), this.f68253p0);
                                }
                            } else {
                                if (this.f68257r0 != null) {
                                    canvas.drawRect(tile2.f68313f, this.f68257r0);
                                }
                                if (this.f68261t0 == null) {
                                    this.f68261t0 = new Matrix();
                                }
                                this.f68261t0.reset();
                                m60665E0(this.f68265v0, 0.0f, 0.0f, tile2.f68310c.getWidth(), 0.0f, tile2.f68310c.getWidth(), tile2.f68310c.getHeight(), 0.0f, tile2.f68310c.getHeight());
                                if (getRequiredRotation() == 0) {
                                    m60665E0(this.f68267w0, tile2.f68313f.left, tile2.f68313f.top, tile2.f68313f.right, tile2.f68313f.top, tile2.f68313f.right, tile2.f68313f.bottom, tile2.f68313f.left, tile2.f68313f.bottom);
                                } else if (getRequiredRotation() == 90) {
                                    m60665E0(this.f68267w0, tile2.f68313f.right, tile2.f68313f.top, tile2.f68313f.right, tile2.f68313f.bottom, tile2.f68313f.left, tile2.f68313f.bottom, tile2.f68313f.left, tile2.f68313f.top);
                                } else if (getRequiredRotation() == 180) {
                                    m60665E0(this.f68267w0, tile2.f68313f.right, tile2.f68313f.bottom, tile2.f68313f.left, tile2.f68313f.bottom, tile2.f68313f.left, tile2.f68313f.top, tile2.f68313f.right, tile2.f68313f.top);
                                } else if (getRequiredRotation() == 270) {
                                    m60665E0(this.f68267w0, tile2.f68313f.left, tile2.f68313f.bottom, tile2.f68313f.left, tile2.f68313f.top, tile2.f68313f.right, tile2.f68313f.top, tile2.f68313f.right, tile2.f68313f.bottom);
                                }
                                this.f68261t0.setPolyToPoly(this.f68265v0, 0, this.f68267w0, 0, 4);
                                canvas.drawBitmap(tile2.f68310c, this.f68261t0, this.f68251o0);
                                if (this.f68238i) {
                                    canvas.drawRect(tile2.f68313f, this.f68255q0);
                                }
                            }
                            if (!tile2.f68312e) {
                            }
                        }
                    }
                }
                i3 = 35;
            }
            if (this.f68238i) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scale: ");
                Locale locale = Locale.ENGLISH;
                sb.append(String.format(locale, "%.2f", Float.valueOf(this.f68271z)));
                sb.append(" (");
                sb.append(String.format(locale, "%.2f", Float.valueOf(m60718m0())));
                sb.append(" - ");
                sb.append(String.format(locale, "%.2f", Float.valueOf(this.f68242k)));
                sb.append(")");
                canvas.drawText(sb.toString(), m60734v0(5), m60734v0(15), this.f68253p0);
                canvas.drawText("Translate: " + String.format(locale, "%.2f", Float.valueOf(this.f68202B.x)) + StringUtils.PROCESS_POSTFIX_DELIMITER + String.format(locale, "%.2f", Float.valueOf(this.f68202B.y)), m60734v0(5), m60734v0(30), this.f68253p0);
                PointF center = getCenter();
                canvas.drawText("Source center: " + String.format(locale, "%.2f", Float.valueOf(center.x)) + StringUtils.PROCESS_POSTFIX_DELIMITER + String.format(locale, "%.2f", Float.valueOf(center.y)), m60734v0(5), m60734v0(45), this.f68253p0);
                Anim anim2 = this.f68237h0;
                if (anim2 != null) {
                    PointF pointFM60746H0 = m60746H0(anim2.f68278c);
                    PointF pointFM60746H1 = m60746H0(this.f68237h0.f68280e);
                    PointF pointFM60746H2 = m60746H0(this.f68237h0.f68279d);
                    canvas.drawCircle(pointFM60746H0.x, pointFM60746H0.y, m60734v0(10), this.f68255q0);
                    this.f68255q0.setColor(-65536);
                    canvas.drawCircle(pointFM60746H1.x, pointFM60746H1.y, m60734v0(20), this.f68255q0);
                    this.f68255q0.setColor(-16776961);
                    canvas.drawCircle(pointFM60746H2.x, pointFM60746H2.y, m60734v0(25), this.f68255q0);
                    this.f68255q0.setColor(-16711681);
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, m60734v0(30), this.f68255q0);
                }
                if (this.f68223W != null) {
                    this.f68255q0.setColor(-65536);
                    PointF pointF2 = this.f68223W;
                    canvas.drawCircle(pointF2.x, pointF2.y, m60734v0(20), this.f68255q0);
                }
                if (this.f68233f0 != null) {
                    this.f68255q0.setColor(-16776961);
                    canvas.drawCircle(m60672J0(this.f68233f0.x), m60674K0(this.f68233f0.y), m60734v0(i3), this.f68255q0);
                }
                if (this.f68235g0 != null && this.f68215O) {
                    this.f68255q0.setColor(-16711681);
                    PointF pointF3 = this.f68235g0;
                    canvas.drawCircle(pointF3.x, pointF3.y, m60734v0(30), this.f68255q0);
                }
                this.f68255q0.setColor(-65281);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        boolean z2 = mode != 1073741824;
        boolean z3 = mode2 != 1073741824;
        if (this.f68208H > 0 && this.f68209I > 0) {
            if (z2 && z3) {
                size = m60660B0();
                size2 = m60658A0();
            } else if (z3) {
                size2 = (int) ((((double) m60658A0()) / ((double) m60660B0())) * ((double) size));
            } else if (z2) {
                size = (int) ((((double) m60660B0()) / ((double) m60658A0())) * ((double) size2));
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        m60688U("onSizeChanged %dx%d -> %dx%d", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i3), Integer.valueOf(i4));
        PointF center = getCenter();
        if (!this.f68239i0 || center == null) {
            return;
        }
        this.f68237h0 = null;
        this.f68205E = Float.valueOf(this.f68271z);
        this.f68206F = center;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        Anim anim = this.f68237h0;
        if (anim != null && !anim.f68284i) {
            m60738x0(true);
            return true;
        }
        Anim anim2 = this.f68237h0;
        if (anim2 != null && anim2.f68288m != null) {
            try {
                this.f68237h0.f68288m.mo60789a();
            } catch (Exception e3) {
                Log.w(f68199y0, "Error thrown by animation listener", e3);
            }
        }
        this.f68237h0 = null;
        if (this.f68202B == null) {
            GestureDetector gestureDetector2 = this.f68218R;
            if (gestureDetector2 != null) {
                gestureDetector2.onTouchEvent(motionEvent);
            }
            return true;
        }
        if (!this.f68215O && ((gestureDetector = this.f68217Q) == null || gestureDetector.onTouchEvent(motionEvent))) {
            this.f68213M = false;
            this.f68214N = false;
            this.f68216P = 0;
            return true;
        }
        if (this.f68203C == null) {
            this.f68203C = new PointF(0.0f, 0.0f);
        }
        if (this.f68204D == null) {
            this.f68204D = new PointF(0.0f, 0.0f);
        }
        if (this.f68223W == null) {
            this.f68223W = new PointF(0.0f, 0.0f);
        }
        float f3 = this.f68271z;
        this.f68204D.set(this.f68202B);
        boolean zM60730t0 = m60730t0(motionEvent);
        m60662C0(f3, this.f68204D, 2);
        return zM60730t0 || super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: q0 */
    protected void m60752q0() {
    }

    public final void setBitmapDecoderClass(@NonNull Class<? extends ImageDecoder> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.f68221U = new CompatDecoderFactory(cls);
    }

    public final void setBitmapDecoderFactory(@NonNull DecoderFactory<? extends ImageDecoder> decoderFactory) {
        if (decoderFactory == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.f68221U = decoderFactory;
    }

    public final void setDebug(boolean z2) {
        this.f68238i = z2;
    }

    public final void setDoubleTapZoomDpi(int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i3);
    }

    public final void setDoubleTapZoomDuration(int i3) {
        this.f68270y = Math.max(0, i3);
    }

    public final void setDoubleTapZoomScale(float f3) {
        this.f68266w = f3;
    }

    public final void setDoubleTapZoomStyle(int i3) {
        if (f68194A0.contains(Integer.valueOf(i3))) {
            this.f68268x = i3;
            return;
        }
        throw new IllegalArgumentException("Invalid zoom style: " + i3);
    }

    public void setEagerLoadingEnabled(boolean z2) {
        this.f68258s = z2;
    }

    public void setExecutor(@NonNull Executor executor) {
        if (executor == null) {
            throw new NullPointerException("Executor must not be null");
        }
        this.f68256r = executor;
    }

    public final void setImage(@NonNull ImageSource imageSource) {
        m60743D0(imageSource, null, null);
    }

    public final void setMaxScale(float f3) {
        this.f68242k = f3;
    }

    public void setMaxTileSize(int i3) {
        this.f68252p = i3;
        this.f68254q = i3;
    }

    public final void setMaximumDpi(int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMinScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i3);
    }

    public final void setMinScale(float f3) {
        this.f68244l = f3;
    }

    public final void setMinimumDpi(int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMaxScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i3);
    }

    public final void setMinimumScaleType(int i3) {
        if (!f68197D0.contains(Integer.valueOf(i3))) {
            throw new IllegalArgumentException("Invalid scale type: " + i3);
        }
        this.f68250o = i3;
        if (m60750j0()) {
            m60699c0(true);
            invalidate();
        }
    }

    public void setMinimumTileDpi(int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f68246m = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, i3);
        if (m60750j0()) {
            m60740y0(false);
            invalidate();
        }
    }

    public void setOnImageEventListener(OnImageEventListener onImageEventListener) {
        this.f68243k0 = onImageEventListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f68247m0 = onLongClickListener;
    }

    public void setOnStateChangedListener(OnStateChangedListener onStateChangedListener) {
        this.f68245l0 = onStateChangedListener;
    }

    public final void setOrientation(int i3) {
        if (!f68200z0.contains(Integer.valueOf(i3))) {
            throw new IllegalArgumentException("Invalid orientation: " + i3);
        }
        this.f68240j = i3;
        m60740y0(false);
        invalidate();
        requestLayout();
    }

    public final void setPanEnabled(boolean z2) {
        PointF pointF;
        this.f68260t = z2;
        if (z2 || (pointF = this.f68202B) == null) {
            return;
        }
        pointF.x = (getWidth() / 2) - (this.f68271z * (m60660B0() / 2));
        this.f68202B.y = (getHeight() / 2) - (this.f68271z * (m60658A0() / 2));
        if (m60750j0()) {
            m60736w0(true);
            invalidate();
        }
    }

    public final void setPanLimit(int i3) {
        if (!f68196C0.contains(Integer.valueOf(i3))) {
            throw new IllegalArgumentException("Invalid pan limit: " + i3);
        }
        this.f68248n = i3;
        if (m60750j0()) {
            m60699c0(true);
            invalidate();
        }
    }

    public final void setQuickScaleEnabled(boolean z2) {
        this.f68264v = z2;
    }

    public final void setRegionDecoderClass(@NonNull Class<? extends ImageRegionDecoder> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.f68222V = new CompatDecoderFactory(cls);
    }

    public final void setRegionDecoderFactory(@NonNull DecoderFactory<? extends ImageRegionDecoder> decoderFactory) {
        if (decoderFactory == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.f68222V = decoderFactory;
    }

    public final void setTileBackgroundColor(int i3) {
        if (Color.alpha(i3) == 0) {
            this.f68257r0 = null;
        } else {
            Paint paint = new Paint();
            this.f68257r0 = paint;
            paint.setStyle(Paint.Style.FILL);
            this.f68257r0.setColor(i3);
        }
        invalidate();
    }

    public final void setZoomEnabled(boolean z2) {
        this.f68262u = z2;
    }
}
