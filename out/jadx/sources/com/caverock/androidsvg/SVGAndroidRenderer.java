package com.caverock.androidsvg;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: loaded from: classes3.dex */
class SVGAndroidRenderer {

    /* JADX INFO: renamed from: i */
    private static HashSet f67967i;

    /* JADX INFO: renamed from: a */
    private Canvas f67968a;

    /* JADX INFO: renamed from: b */
    private float f67969b;

    /* JADX INFO: renamed from: c */
    private SVG f67970c;

    /* JADX INFO: renamed from: d */
    private RendererState f67971d;

    /* JADX INFO: renamed from: e */
    private Stack f67972e;

    /* JADX INFO: renamed from: f */
    private Stack f67973f;

    /* JADX INFO: renamed from: g */
    private Stack f67974g;

    /* JADX INFO: renamed from: h */
    private CSSParser.RuleMatchContext f67975h = null;

    /* JADX INFO: renamed from: com.caverock.androidsvg.SVGAndroidRenderer$1 */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class C70001 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f67976a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f67977b;

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ int[] f67978c;

        static {
            int[] iArr = new int[SVG.Style.LineJoin.values().length];
            f67978c = iArr;
            try {
                iArr[SVG.Style.LineJoin.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67978c[SVG.Style.LineJoin.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67978c[SVG.Style.LineJoin.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[SVG.Style.LineCap.values().length];
            f67977b = iArr2;
            try {
                iArr2[SVG.Style.LineCap.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f67977b[SVG.Style.LineCap.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f67977b[SVG.Style.LineCap.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[PreserveAspectRatio.Alignment.values().length];
            f67976a = iArr3;
            try {
                iArr3[PreserveAspectRatio.Alignment.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f67976a[PreserveAspectRatio.Alignment.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f67976a[PreserveAspectRatio.Alignment.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f67976a[PreserveAspectRatio.Alignment.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f67976a[PreserveAspectRatio.Alignment.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f67976a[PreserveAspectRatio.Alignment.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f67976a[PreserveAspectRatio.Alignment.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f67976a[PreserveAspectRatio.Alignment.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    private class MarkerPositionCalculator implements SVG.PathInterface {

        /* JADX INFO: renamed from: b */
        private float f67980b;

        /* JADX INFO: renamed from: c */
        private float f67981c;

        /* JADX INFO: renamed from: h */
        private boolean f67986h;

        /* JADX INFO: renamed from: a */
        private List f67979a = new ArrayList();

        /* JADX INFO: renamed from: d */
        private MarkerVector f67982d = null;

        /* JADX INFO: renamed from: e */
        private boolean f67983e = false;

        /* JADX INFO: renamed from: f */
        private boolean f67984f = true;

        /* JADX INFO: renamed from: g */
        private int f67985g = -1;

        MarkerPositionCalculator(SVG.PathDefinition pathDefinition) {
            if (pathDefinition == null) {
                return;
            }
            pathDefinition.m60350h(this);
            if (this.f67986h) {
                this.f67982d.m60473b((MarkerVector) this.f67979a.get(this.f67985g));
                this.f67979a.set(this.f67985g, this.f67982d);
                this.f67986h = false;
            }
            MarkerVector markerVector = this.f67982d;
            if (markerVector != null) {
                this.f67979a.add(markerVector);
            }
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: a */
        public void mo60345a(float f3, float f4) {
            if (this.f67986h) {
                this.f67982d.m60473b((MarkerVector) this.f67979a.get(this.f67985g));
                this.f67979a.set(this.f67985g, this.f67982d);
                this.f67986h = false;
            }
            MarkerVector markerVector = this.f67982d;
            if (markerVector != null) {
                this.f67979a.add(markerVector);
            }
            this.f67980b = f3;
            this.f67981c = f4;
            this.f67982d = SVGAndroidRenderer.this.new MarkerVector(f3, f4, 0.0f, 0.0f);
            this.f67985g = this.f67979a.size();
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: b */
        public void mo60346b(float f3, float f4) {
            this.f67982d.m60472a(f3, f4);
            this.f67979a.add(this.f67982d);
            SVGAndroidRenderer sVGAndroidRenderer = SVGAndroidRenderer.this;
            MarkerVector markerVector = this.f67982d;
            this.f67982d = sVGAndroidRenderer.new MarkerVector(f3, f4, f3 - markerVector.f67988a, f4 - markerVector.f67989b);
            this.f67986h = false;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: c */
        public void mo60347c(float f3, float f4, float f5, float f6, float f7, float f8) {
            if (this.f67984f || this.f67983e) {
                this.f67982d.m60472a(f3, f4);
                this.f67979a.add(this.f67982d);
                this.f67983e = false;
            }
            this.f67982d = SVGAndroidRenderer.this.new MarkerVector(f7, f8, f7 - f5, f8 - f6);
            this.f67986h = false;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public void close() {
            this.f67979a.add(this.f67982d);
            mo60346b(this.f67980b, this.f67981c);
            this.f67986h = true;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: d */
        public void mo60348d(float f3, float f4, float f5, float f6) {
            this.f67982d.m60472a(f3, f4);
            this.f67979a.add(this.f67982d);
            this.f67982d = SVGAndroidRenderer.this.new MarkerVector(f5, f6, f5 - f3, f6 - f4);
            this.f67986h = false;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: e */
        public void mo60349e(float f3, float f4, float f5, boolean z2, boolean z3, float f6, float f7) {
            this.f67983e = true;
            this.f67984f = false;
            MarkerVector markerVector = this.f67982d;
            SVGAndroidRenderer.m60428h(markerVector.f67988a, markerVector.f67989b, f3, f4, f5, z2, z3, f6, f7, this);
            this.f67984f = true;
            this.f67986h = false;
        }

        /* JADX INFO: renamed from: f */
        List m60471f() {
            return this.f67979a;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class MarkerVector {

        /* JADX INFO: renamed from: a */
        float f67988a;

        /* JADX INFO: renamed from: b */
        float f67989b;

        /* JADX INFO: renamed from: c */
        float f67990c;

        /* JADX INFO: renamed from: d */
        float f67991d;

        /* JADX INFO: renamed from: e */
        boolean f67992e = false;

        MarkerVector(float f3, float f4, float f5, float f6) {
            this.f67990c = 0.0f;
            this.f67991d = 0.0f;
            this.f67988a = f3;
            this.f67989b = f4;
            double dSqrt = Math.sqrt((f5 * f5) + (f6 * f6));
            if (dSqrt != 0.0d) {
                this.f67990c = (float) (((double) f5) / dSqrt);
                this.f67991d = (float) (((double) f6) / dSqrt);
            }
        }

        /* JADX INFO: renamed from: a */
        void m60472a(float f3, float f4) {
            float f5 = f3 - this.f67988a;
            float f6 = f4 - this.f67989b;
            double dSqrt = Math.sqrt((f5 * f5) + (f6 * f6));
            if (dSqrt != 0.0d) {
                f5 = (float) (((double) f5) / dSqrt);
                f6 = (float) (((double) f6) / dSqrt);
            }
            float f7 = this.f67990c;
            if (f5 != (-f7) || f6 != (-this.f67991d)) {
                this.f67990c = f7 + f5;
                this.f67991d += f6;
            } else {
                this.f67992e = true;
                this.f67990c = -f6;
                this.f67991d = f5;
            }
        }

        /* JADX INFO: renamed from: b */
        void m60473b(MarkerVector markerVector) {
            float f3 = markerVector.f67990c;
            float f4 = this.f67990c;
            if (f3 == (-f4)) {
                float f5 = markerVector.f67991d;
                if (f5 == (-this.f67991d)) {
                    this.f67992e = true;
                    this.f67990c = -f5;
                    this.f67991d = markerVector.f67990c;
                    return;
                }
            }
            this.f67990c = f4 + f3;
            this.f67991d += markerVector.f67991d;
        }

        public String toString() {
            return "(" + this.f67988a + StringUtils.COMMA + this.f67989b + " " + this.f67990c + StringUtils.COMMA + this.f67991d + ")";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class PathConverter implements SVG.PathInterface {

        /* JADX INFO: renamed from: a */
        Path f67994a = new Path();

        /* JADX INFO: renamed from: b */
        float f67995b;

        /* JADX INFO: renamed from: c */
        float f67996c;

        PathConverter(SVG.PathDefinition pathDefinition) {
            if (pathDefinition == null) {
                return;
            }
            pathDefinition.m60350h(this);
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: a */
        public void mo60345a(float f3, float f4) {
            this.f67994a.moveTo(f3, f4);
            this.f67995b = f3;
            this.f67996c = f4;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: b */
        public void mo60346b(float f3, float f4) {
            this.f67994a.lineTo(f3, f4);
            this.f67995b = f3;
            this.f67996c = f4;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: c */
        public void mo60347c(float f3, float f4, float f5, float f6, float f7, float f8) {
            this.f67994a.cubicTo(f3, f4, f5, f6, f7, f8);
            this.f67995b = f7;
            this.f67996c = f8;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public void close() {
            this.f67994a.close();
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: d */
        public void mo60348d(float f3, float f4, float f5, float f6) {
            this.f67994a.quadTo(f3, f4, f5, f6);
            this.f67995b = f5;
            this.f67996c = f6;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: e */
        public void mo60349e(float f3, float f4, float f5, boolean z2, boolean z3, float f6, float f7) {
            SVGAndroidRenderer.m60428h(this.f67995b, this.f67996c, f3, f4, f5, z2, z3, f6, f7, this);
            this.f67995b = f6;
            this.f67996c = f7;
        }

        /* JADX INFO: renamed from: f */
        Path m60474f() {
            return this.f67994a;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class PathTextDrawer extends PlainTextDrawer {

        /* JADX INFO: renamed from: e */
        private Path f67998e;

        PathTextDrawer(Path path, float f3, float f4) {
            super(f3, f4);
            this.f67998e = path;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.PlainTextDrawer, com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        /* JADX INFO: renamed from: b */
        public void mo60475b(String str) {
            if (SVGAndroidRenderer.this.m60411Y0()) {
                if (SVGAndroidRenderer.this.f67971d.f68008b) {
                    SVGAndroidRenderer.this.f67968a.drawTextOnPath(str, this.f67998e, this.f68000b, this.f68001c, SVGAndroidRenderer.this.f67971d.f68010d);
                }
                if (SVGAndroidRenderer.this.f67971d.f68009c) {
                    SVGAndroidRenderer.this.f67968a.drawTextOnPath(str, this.f67998e, this.f68000b, this.f68001c, SVGAndroidRenderer.this.f67971d.f68011e);
                }
            }
            this.f68000b += SVGAndroidRenderer.this.f67971d.f68010d.measureText(str);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private class PlainTextDrawer extends TextProcessor {

        /* JADX INFO: renamed from: b */
        float f68000b;

        /* JADX INFO: renamed from: c */
        float f68001c;

        PlainTextDrawer(float f3, float f4) {
            super(SVGAndroidRenderer.this, null);
            this.f68000b = f3;
            this.f68001c = f4;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        /* JADX INFO: renamed from: b */
        public void mo60475b(String str) {
            SVGAndroidRenderer.m60462y("TextSequence render", new Object[0]);
            if (SVGAndroidRenderer.this.m60411Y0()) {
                if (SVGAndroidRenderer.this.f67971d.f68008b) {
                    SVGAndroidRenderer.this.f67968a.drawText(str, this.f68000b, this.f68001c, SVGAndroidRenderer.this.f67971d.f68010d);
                }
                if (SVGAndroidRenderer.this.f67971d.f68009c) {
                    SVGAndroidRenderer.this.f67968a.drawText(str, this.f68000b, this.f68001c, SVGAndroidRenderer.this.f67971d.f68011e);
                }
            }
            this.f68000b += SVGAndroidRenderer.this.f67971d.f68010d.measureText(str);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class PlainTextToPath extends TextProcessor {

        /* JADX INFO: renamed from: b */
        float f68003b;

        /* JADX INFO: renamed from: c */
        float f68004c;

        /* JADX INFO: renamed from: d */
        Path f68005d;

        PlainTextToPath(float f3, float f4, Path path) {
            super(SVGAndroidRenderer.this, null);
            this.f68003b = f3;
            this.f68004c = f4;
            this.f68005d = path;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        /* JADX INFO: renamed from: a */
        public boolean mo60476a(SVG.TextContainer textContainer) {
            if (!(textContainer instanceof SVG.TextPath)) {
                return true;
            }
            SVGAndroidRenderer.m60413Z0("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        /* JADX INFO: renamed from: b */
        public void mo60475b(String str) {
            if (SVGAndroidRenderer.this.m60411Y0()) {
                Path path = new Path();
                SVGAndroidRenderer.this.f67971d.f68010d.getTextPath(str, 0, str.length(), this.f68003b, this.f68004c, path);
                this.f68005d.addPath(path);
            }
            this.f68003b += SVGAndroidRenderer.this.f67971d.f68010d.measureText(str);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private class RendererState {

        /* JADX INFO: renamed from: a */
        SVG.Style f68007a;

        /* JADX INFO: renamed from: b */
        boolean f68008b;

        /* JADX INFO: renamed from: c */
        boolean f68009c;

        /* JADX INFO: renamed from: d */
        Paint f68010d;

        /* JADX INFO: renamed from: e */
        Paint f68011e;

        /* JADX INFO: renamed from: f */
        SVG.Box f68012f;

        /* JADX INFO: renamed from: g */
        SVG.Box f68013g;

        /* JADX INFO: renamed from: h */
        boolean f68014h;

        RendererState() {
            Paint paint = new Paint();
            this.f68010d = paint;
            paint.setFlags(193);
            this.f68010d.setHinting(0);
            this.f68010d.setStyle(Paint.Style.FILL);
            Paint paint2 = this.f68010d;
            Typeface typeface = Typeface.DEFAULT;
            paint2.setTypeface(typeface);
            Paint paint3 = new Paint();
            this.f68011e = paint3;
            paint3.setFlags(193);
            this.f68011e.setHinting(0);
            this.f68011e.setStyle(Paint.Style.STROKE);
            this.f68011e.setTypeface(typeface);
            this.f68007a = SVG.Style.m60352a();
        }

        RendererState(RendererState rendererState) {
            this.f68008b = rendererState.f68008b;
            this.f68009c = rendererState.f68009c;
            this.f68010d = new Paint(rendererState.f68010d);
            this.f68011e = new Paint(rendererState.f68011e);
            SVG.Box box = rendererState.f68012f;
            if (box != null) {
                this.f68012f = new SVG.Box(box);
            }
            SVG.Box box2 = rendererState.f68013g;
            if (box2 != null) {
                this.f68013g = new SVG.Box(box2);
            }
            this.f68014h = rendererState.f68014h;
            try {
                this.f68007a = (SVG.Style) rendererState.f68007a.clone();
            } catch (CloneNotSupportedException e3) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e3);
                this.f68007a = SVG.Style.m60352a();
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private class TextBoundsCalculator extends TextProcessor {

        /* JADX INFO: renamed from: b */
        float f68016b;

        /* JADX INFO: renamed from: c */
        float f68017c;

        /* JADX INFO: renamed from: d */
        RectF f68018d;

        TextBoundsCalculator(float f3, float f4) {
            super(SVGAndroidRenderer.this, null);
            this.f68018d = new RectF();
            this.f68016b = f3;
            this.f68017c = f4;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        /* JADX INFO: renamed from: a */
        public boolean mo60476a(SVG.TextContainer textContainer) {
            if (!(textContainer instanceof SVG.TextPath)) {
                return true;
            }
            SVG.TextPath textPath = (SVG.TextPath) textContainer;
            SVG.SvgObject svgObjectM60320v = textContainer.f67930a.m60320v(textPath.f67943o);
            if (svgObjectM60320v == null) {
                SVGAndroidRenderer.m60377F("TextPath path reference '%s' not found", textPath.f67943o);
                return false;
            }
            SVG.Path path = (SVG.Path) svgObjectM60320v;
            Path pathM60474f = SVGAndroidRenderer.this.new PathConverter(path.f67808o).m60474f();
            Matrix matrix = path.f67780n;
            if (matrix != null) {
                pathM60474f.transform(matrix);
            }
            RectF rectF = new RectF();
            pathM60474f.computeBounds(rectF, true);
            this.f68018d.union(rectF);
            return false;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        /* JADX INFO: renamed from: b */
        public void mo60475b(String str) {
            if (SVGAndroidRenderer.this.m60411Y0()) {
                Rect rect = new Rect();
                SVGAndroidRenderer.this.f67971d.f68010d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f68016b, this.f68017c);
                this.f68018d.union(rectF);
            }
            this.f68016b += SVGAndroidRenderer.this.f67971d.f68010d.measureText(str);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private abstract class TextProcessor {
        private TextProcessor() {
        }

        /* synthetic */ TextProcessor(SVGAndroidRenderer sVGAndroidRenderer, C70001 c70001) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public boolean mo60476a(SVG.TextContainer textContainer) {
            return true;
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo60475b(String str);
    }

    /* JADX INFO: loaded from: classes.dex */
    private class TextWidthCalculator extends TextProcessor {

        /* JADX INFO: renamed from: b */
        float f68021b;

        private TextWidthCalculator() {
            super(SVGAndroidRenderer.this, null);
            this.f68021b = 0.0f;
        }

        /* synthetic */ TextWidthCalculator(SVGAndroidRenderer sVGAndroidRenderer, C70001 c70001) {
            this();
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        /* JADX INFO: renamed from: b */
        public void mo60475b(String str) {
            this.f68021b += SVGAndroidRenderer.this.f67971d.f68010d.measureText(str);
        }
    }

    SVGAndroidRenderer(Canvas canvas, float f3) {
        this.f67968a = canvas;
        this.f67969b = f3;
    }

    /* JADX INFO: renamed from: A */
    private boolean m60367A() {
        Boolean bool = this.f67971d.f68007a.f67832C;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: A0 */
    private void m60368A0(SVG.SvgObject svgObject) {
        if (svgObject instanceof SVG.NotDirectlyRendered) {
            return;
        }
        m60400S0();
        m60454u(svgObject);
        if (svgObject instanceof SVG.Svg) {
            m60461x0((SVG.Svg) svgObject);
        } else if (svgObject instanceof SVG.Use) {
            m60376E0((SVG.Use) svgObject);
        } else if (svgObject instanceof SVG.Switch) {
            m60370B0((SVG.Switch) svgObject);
        } else if (svgObject instanceof SVG.Group) {
            m60447q0((SVG.Group) svgObject);
        } else if (svgObject instanceof SVG.Image) {
            m60449r0((SVG.Image) svgObject);
        } else if (svgObject instanceof SVG.Path) {
            m60453t0((SVG.Path) svgObject);
        } else if (svgObject instanceof SVG.Rect) {
            m60459w0((SVG.Rect) svgObject);
        } else if (svgObject instanceof SVG.Circle) {
            m60443o0((SVG.Circle) svgObject);
        } else if (svgObject instanceof SVG.Ellipse) {
            m60445p0((SVG.Ellipse) svgObject);
        } else if (svgObject instanceof SVG.Line) {
            m60451s0((SVG.Line) svgObject);
        } else if (svgObject instanceof SVG.Polygon) {
            m60457v0((SVG.Polygon) svgObject);
        } else if (svgObject instanceof SVG.PolyLine) {
            m60455u0((SVG.PolyLine) svgObject);
        } else if (svgObject instanceof SVG.Text) {
            m60374D0((SVG.Text) svgObject);
        }
        m60399R0();
    }

    /* JADX INFO: renamed from: B */
    private void m60369B(SVG.SvgElement svgElement, Path path) {
        SVG.SvgPaint svgPaint = this.f67971d.f68007a.f67846c;
        if (svgPaint instanceof SVG.PaintReference) {
            SVG.SvgObject svgObjectM60320v = this.f67970c.m60320v(((SVG.PaintReference) svgPaint).f67806b);
            if (svgObjectM60320v instanceof SVG.Pattern) {
                m60388L(svgElement, path, (SVG.Pattern) svgObjectM60320v);
                return;
            }
        }
        this.f67968a.drawPath(path, this.f67971d.f68010d);
    }

    /* JADX INFO: renamed from: B0 */
    private void m60370B0(SVG.Switch r3) {
        m60462y("Switch render", new Object[0]);
        m60407W0(this.f67971d, r3);
        if (m60367A()) {
            Matrix matrix = r3.f67781o;
            if (matrix != null) {
                this.f67968a.concat(matrix);
            }
            m60444p(r3);
            boolean zM60439m0 = m60439m0();
            m60387K0(r3);
            if (zM60439m0) {
                m60433j0(r3);
            }
            m60403U0(r3);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m60371C(Path path) {
        RendererState rendererState = this.f67971d;
        if (rendererState.f68007a.f67843N != SVG.Style.VectorEffect.NonScalingStroke) {
            this.f67968a.drawPath(path, rendererState.f68011e);
            return;
        }
        Matrix matrix = this.f67968a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.f67968a.setMatrix(new Matrix());
        Shader shader = this.f67971d.f68011e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.f67968a.drawPath(path2, this.f67971d.f68011e);
        this.f67968a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    /* JADX INFO: renamed from: C0 */
    private void m60372C0(SVG.Symbol symbol, SVG.Box box) {
        m60462y("Symbol render", new Object[0]);
        if (box.f67753c == 0.0f || box.f67754d == 0.0f) {
            return;
        }
        PreserveAspectRatio preserveAspectRatio = symbol.f67932o;
        if (preserveAspectRatio == null) {
            preserveAspectRatio = PreserveAspectRatio.f67712e;
        }
        m60407W0(this.f67971d, symbol);
        RendererState rendererState = this.f67971d;
        rendererState.f68012f = box;
        if (!rendererState.f68007a.f67866x.booleanValue()) {
            SVG.Box box2 = this.f67971d.f68012f;
            m60395O0(box2.f67751a, box2.f67752b, box2.f67753c, box2.f67754d);
        }
        SVG.Box box3 = symbol.f67938p;
        if (box3 != null) {
            this.f67968a.concat(m60442o(this.f67971d.f68012f, box3, preserveAspectRatio));
            this.f67971d.f68013g = symbol.f67938p;
        } else {
            Canvas canvas = this.f67968a;
            SVG.Box box4 = this.f67971d.f68012f;
            canvas.translate(box4.f67751a, box4.f67752b);
        }
        boolean zM60439m0 = m60439m0();
        m60378F0(symbol, true);
        if (zM60439m0) {
            m60433j0(symbol);
        }
        m60403U0(symbol);
    }

    /* JADX INFO: renamed from: D */
    private float m60373D(float f3, float f4, float f5, float f6) {
        return (f3 * f5) + (f4 * f6);
    }

    /* JADX INFO: renamed from: D0 */
    private void m60374D0(SVG.Text text) {
        m60462y("Text render", new Object[0]);
        m60407W0(this.f67971d, text);
        if (m60367A()) {
            Matrix matrix = text.f67942s;
            if (matrix != null) {
                this.f67968a.concat(matrix);
            }
            List list = text.f67946o;
            float fM60340f = 0.0f;
            float fM60339e = (list == null || list.size() == 0) ? 0.0f : ((SVG.Length) text.f67946o.get(0)).m60339e(this);
            List list2 = text.f67947p;
            float fM60340f2 = (list2 == null || list2.size() == 0) ? 0.0f : ((SVG.Length) text.f67947p.get(0)).m60340f(this);
            List list3 = text.f67948q;
            float fM60339e2 = (list3 == null || list3.size() == 0) ? 0.0f : ((SVG.Length) text.f67948q.get(0)).m60339e(this);
            List list4 = text.f67949r;
            if (list4 != null && list4.size() != 0) {
                fM60340f = ((SVG.Length) text.f67949r.get(0)).m60340f(this);
            }
            SVG.Style.TextAnchor textAnchorM60394O = m60394O();
            if (textAnchorM60394O != SVG.Style.TextAnchor.Start) {
                float fM60440n = m60440n(text);
                if (textAnchorM60394O == SVG.Style.TextAnchor.Middle) {
                    fM60440n /= 2.0f;
                }
                fM60339e -= fM60440n;
            }
            if (text.f67920h == null) {
                TextBoundsCalculator textBoundsCalculator = new TextBoundsCalculator(fM60339e, fM60340f2);
                m60375E(text, textBoundsCalculator);
                RectF rectF = textBoundsCalculator.f68018d;
                text.f67920h = new SVG.Box(rectF.left, rectF.top, rectF.width(), textBoundsCalculator.f68018d.height());
            }
            m60403U0(text);
            m60448r(text);
            m60444p(text);
            boolean zM60439m0 = m60439m0();
            m60375E(text, new PlainTextDrawer(fM60339e + fM60339e2, fM60340f2 + fM60340f));
            if (zM60439m0) {
                m60433j0(text);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private void m60375E(SVG.TextContainer textContainer, TextProcessor textProcessor) {
        if (m60367A()) {
            Iterator it = textContainer.f67909i.iterator();
            boolean z2 = true;
            while (it.hasNext()) {
                SVG.SvgObject svgObject = (SVG.SvgObject) it.next();
                if (svgObject instanceof SVG.TextSequence) {
                    textProcessor.mo60475b(m60401T0(((SVG.TextSequence) svgObject).f67950c, z2, !it.hasNext()));
                } else {
                    m60437l0(svgObject, textProcessor);
                }
                z2 = false;
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    private void m60376E0(SVG.Use use) {
        m60462y("Use render", new Object[0]);
        SVG.Length length = use.f67965s;
        if (length == null || !length.m60342i()) {
            SVG.Length length2 = use.f67966t;
            if (length2 == null || !length2.m60342i()) {
                m60407W0(this.f67971d, use);
                if (m60367A()) {
                    SVG.SvgObject svgObjectM60320v = use.f67930a.m60320v(use.f67962p);
                    if (svgObjectM60320v == null) {
                        m60377F("Use reference '%s' not found", use.f67962p);
                        return;
                    }
                    Matrix matrix = use.f67781o;
                    if (matrix != null) {
                        this.f67968a.concat(matrix);
                    }
                    SVG.Length length3 = use.f67963q;
                    float fM60339e = length3 != null ? length3.m60339e(this) : 0.0f;
                    SVG.Length length4 = use.f67964r;
                    this.f67968a.translate(fM60339e, length4 != null ? length4.m60340f(this) : 0.0f);
                    m60444p(use);
                    boolean zM60439m0 = m60439m0();
                    m60431i0(use);
                    if (svgObjectM60320v instanceof SVG.Svg) {
                        SVG.Box boxM60425f0 = m60425f0(null, null, use.f67965s, use.f67966t);
                        m60400S0();
                        m60463y0((SVG.Svg) svgObjectM60320v, boxM60425f0);
                        m60399R0();
                    } else if (svgObjectM60320v instanceof SVG.Symbol) {
                        SVG.Length length5 = use.f67965s;
                        if (length5 == null) {
                            length5 = new SVG.Length(100.0f, SVG.Unit.percent);
                        }
                        SVG.Length length6 = use.f67966t;
                        if (length6 == null) {
                            length6 = new SVG.Length(100.0f, SVG.Unit.percent);
                        }
                        SVG.Box boxM60425f1 = m60425f0(null, null, length5, length6);
                        m60400S0();
                        m60372C0((SVG.Symbol) svgObjectM60320v, boxM60425f1);
                        m60399R0();
                    } else {
                        m60368A0(svgObjectM60320v);
                    }
                    m60429h0();
                    if (zM60439m0) {
                        m60433j0(use);
                    }
                    m60403U0(use);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static void m60377F(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    /* JADX INFO: renamed from: F0 */
    private void m60378F0(SVG.SvgContainer svgContainer, boolean z2) {
        if (z2) {
            m60431i0(svgContainer);
        }
        Iterator it = svgContainer.mo60332a().iterator();
        while (it.hasNext()) {
            m60368A0((SVG.SvgObject) it.next());
        }
        if (z2) {
            m60429h0();
        }
    }

    /* JADX INFO: renamed from: G */
    private void m60379G(SVG.TextContainer textContainer, StringBuilder sb) {
        Iterator it = textContainer.f67909i.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            SVG.SvgObject svgObject = (SVG.SvgObject) it.next();
            if (svgObject instanceof SVG.TextContainer) {
                m60379G((SVG.TextContainer) svgObject, sb);
            } else if (svgObject instanceof SVG.TextSequence) {
                sb.append(m60401T0(((SVG.TextSequence) svgObject).f67950c, z2, !it.hasNext()));
            }
            z2 = false;
        }
    }

    /* JADX INFO: renamed from: H */
    private void m60380H(SVG.GradientElement gradientElement, String str) {
        SVG.SvgObject svgObjectM60320v = gradientElement.f67930a.m60320v(str);
        if (svgObjectM60320v == null) {
            m60413Z0("Gradient reference '%s' not found", str);
            return;
        }
        if (!(svgObjectM60320v instanceof SVG.GradientElement)) {
            m60377F("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (svgObjectM60320v == gradientElement) {
            m60377F("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        SVG.GradientElement gradientElement2 = (SVG.GradientElement) svgObjectM60320v;
        if (gradientElement.f67772i == null) {
            gradientElement.f67772i = gradientElement2.f67772i;
        }
        if (gradientElement.f67773j == null) {
            gradientElement.f67773j = gradientElement2.f67773j;
        }
        if (gradientElement.f67774k == null) {
            gradientElement.f67774k = gradientElement2.f67774k;
        }
        if (gradientElement.f67771h.isEmpty()) {
            gradientElement.f67771h = gradientElement2.f67771h;
        }
        try {
            if (gradientElement instanceof SVG.SvgLinearGradient) {
                m60382I((SVG.SvgLinearGradient) gradientElement, (SVG.SvgLinearGradient) svgObjectM60320v);
            } else {
                m60384J((SVG.SvgRadialGradient) gradientElement, (SVG.SvgRadialGradient) svgObjectM60320v);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = gradientElement2.f67775l;
        if (str2 != null) {
            m60380H(gradientElement, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0106, code lost:
    
        if (r7 != 8) goto L68;
     */
    /* JADX INFO: renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m60381H0(SVG.Marker marker, MarkerVector markerVector) {
        float fFloatValue;
        float f3;
        float f4;
        float f5;
        m60400S0();
        Float f6 = marker.f67799v;
        float f7 = 0.0f;
        if (f6 == null) {
            fFloatValue = 0.0f;
        } else if (Float.isNaN(f6.floatValue())) {
            float f8 = markerVector.f67990c;
            if (f8 == 0.0f && markerVector.f67991d == 0.0f) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = (float) Math.toDegrees(Math.atan2(markerVector.f67991d, f8));
            }
        } else {
            fFloatValue = marker.f67799v.floatValue();
        }
        float fM60336b = marker.f67794q ? 1.0f : this.f67971d.f68007a.f67851i.m60336b(this.f67969b);
        this.f67971d = m60390M(marker);
        Matrix matrix = new Matrix();
        matrix.preTranslate(markerVector.f67988a, markerVector.f67989b);
        matrix.preRotate(fFloatValue);
        matrix.preScale(fM60336b, fM60336b);
        SVG.Length length = marker.f67795r;
        float fM60339e = length != null ? length.m60339e(this) : 0.0f;
        SVG.Length length2 = marker.f67796s;
        float fM60340f = length2 != null ? length2.m60340f(this) : 0.0f;
        SVG.Length length3 = marker.f67797t;
        float fM60339e2 = length3 != null ? length3.m60339e(this) : 3.0f;
        SVG.Length length4 = marker.f67798u;
        float fM60340f2 = length4 != null ? length4.m60340f(this) : 3.0f;
        SVG.Box box = marker.f67938p;
        if (box != null) {
            float fMax = fM60339e2 / box.f67753c;
            float f9 = fM60340f2 / box.f67754d;
            PreserveAspectRatio preserveAspectRatio = marker.f67932o;
            if (preserveAspectRatio == null) {
                preserveAspectRatio = PreserveAspectRatio.f67712e;
            }
            if (!preserveAspectRatio.equals(PreserveAspectRatio.f67711d)) {
                fMax = preserveAspectRatio.m60288b() == PreserveAspectRatio.Scale.slice ? Math.max(fMax, f9) : Math.min(fMax, f9);
                f9 = fMax;
            }
            matrix.preTranslate((-fM60339e) * fMax, (-fM60340f) * f9);
            this.f67968a.concat(matrix);
            SVG.Box box2 = marker.f67938p;
            float f10 = box2.f67753c * fMax;
            float f11 = box2.f67754d * f9;
            int[] iArr = C70001.f67976a;
            switch (iArr[preserveAspectRatio.m60287a().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    f3 = (fM60339e2 - f10) / 2.0f;
                    f4 = 0.0f - f3;
                    break;
                case 4:
                case 5:
                case 6:
                    f3 = fM60339e2 - f10;
                    f4 = 0.0f - f3;
                    break;
                default:
                    f4 = 0.0f;
                    break;
            }
            int i3 = iArr[preserveAspectRatio.m60287a().ordinal()];
            if (i3 == 2) {
                f5 = (fM60340f2 - f11) / 2.0f;
                f7 = 0.0f - f5;
            } else {
                if (i3 != 3) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            if (i3 != 7) {
                            }
                        }
                    }
                    f5 = (fM60340f2 - f11) / 2.0f;
                    f7 = 0.0f - f5;
                }
                f5 = fM60340f2 - f11;
                f7 = 0.0f - f5;
            }
            if (!this.f67971d.f68007a.f67866x.booleanValue()) {
                m60395O0(f4, f7, fM60339e2, fM60340f2);
            }
            matrix.reset();
            matrix.preScale(fMax, f9);
            this.f67968a.concat(matrix);
        } else {
            matrix.preTranslate(-fM60339e, -fM60340f);
            this.f67968a.concat(matrix);
            if (!this.f67971d.f68007a.f67866x.booleanValue()) {
                m60395O0(0.0f, 0.0f, fM60339e2, fM60340f2);
            }
        }
        boolean zM60439m0 = m60439m0();
        m60378F0(marker, false);
        if (zM60439m0) {
            m60433j0(marker);
        }
        m60399R0();
    }

    /* JADX INFO: renamed from: I */
    private void m60382I(SVG.SvgLinearGradient svgLinearGradient, SVG.SvgLinearGradient svgLinearGradient2) {
        if (svgLinearGradient.f67926m == null) {
            svgLinearGradient.f67926m = svgLinearGradient2.f67926m;
        }
        if (svgLinearGradient.f67927n == null) {
            svgLinearGradient.f67927n = svgLinearGradient2.f67927n;
        }
        if (svgLinearGradient.f67928o == null) {
            svgLinearGradient.f67928o = svgLinearGradient2.f67928o;
        }
        if (svgLinearGradient.f67929p == null) {
            svgLinearGradient.f67929p = svgLinearGradient2.f67929p;
        }
    }

    /* JADX INFO: renamed from: I0 */
    private void m60383I0(SVG.GraphicsElement graphicsElement) {
        SVG.Marker marker;
        SVG.Marker marker2;
        SVG.Marker marker3;
        List listM60434k;
        int size;
        SVG.Style style = this.f67971d.f68007a;
        String str = style.f67868z;
        if (str == null && style.f67830A == null && style.f67831B == null) {
            return;
        }
        if (str == null) {
            marker = null;
        } else {
            SVG.SvgObject svgObjectM60320v = graphicsElement.f67930a.m60320v(str);
            if (svgObjectM60320v != null) {
                marker = (SVG.Marker) svgObjectM60320v;
            } else {
                m60377F("Marker reference '%s' not found", this.f67971d.f68007a.f67868z);
                marker = null;
            }
        }
        String str2 = this.f67971d.f68007a.f67830A;
        if (str2 == null) {
            marker2 = null;
        } else {
            SVG.SvgObject svgObjectM60320v2 = graphicsElement.f67930a.m60320v(str2);
            if (svgObjectM60320v2 != null) {
                marker2 = (SVG.Marker) svgObjectM60320v2;
            } else {
                m60377F("Marker reference '%s' not found", this.f67971d.f68007a.f67830A);
                marker2 = null;
            }
        }
        String str3 = this.f67971d.f68007a.f67831B;
        if (str3 == null) {
            marker3 = null;
        } else {
            SVG.SvgObject svgObjectM60320v3 = graphicsElement.f67930a.m60320v(str3);
            if (svgObjectM60320v3 != null) {
                marker3 = (SVG.Marker) svgObjectM60320v3;
            } else {
                m60377F("Marker reference '%s' not found", this.f67971d.f68007a.f67831B);
                marker3 = null;
            }
        }
        if (graphicsElement instanceof SVG.Path) {
            listM60434k = new MarkerPositionCalculator(((SVG.Path) graphicsElement).f67808o).m60471f();
        } else {
            listM60434k = graphicsElement instanceof SVG.Line ? m60434k((SVG.Line) graphicsElement) : m60436l((SVG.PolyLine) graphicsElement);
        }
        if (listM60434k == null || (size = listM60434k.size()) == 0) {
            return;
        }
        SVG.Style style2 = this.f67971d.f68007a;
        style2.f67831B = null;
        style2.f67830A = null;
        style2.f67868z = null;
        if (marker != null) {
            m60381H0(marker, (MarkerVector) listM60434k.get(0));
        }
        if (marker2 != null && listM60434k.size() > 2) {
            MarkerVector markerVectorM60441n0 = (MarkerVector) listM60434k.get(0);
            MarkerVector markerVector = (MarkerVector) listM60434k.get(1);
            int i3 = 1;
            while (i3 < size - 1) {
                i3++;
                MarkerVector markerVector2 = (MarkerVector) listM60434k.get(i3);
                markerVectorM60441n0 = markerVector.f67992e ? m60441n0(markerVectorM60441n0, markerVector, markerVector2) : markerVector;
                m60381H0(marker2, markerVectorM60441n0);
                markerVector = markerVector2;
            }
        }
        if (marker3 != null) {
            m60381H0(marker3, (MarkerVector) listM60434k.get(size - 1));
        }
    }

    /* JADX INFO: renamed from: J */
    private void m60384J(SVG.SvgRadialGradient svgRadialGradient, SVG.SvgRadialGradient svgRadialGradient2) {
        if (svgRadialGradient.f67933m == null) {
            svgRadialGradient.f67933m = svgRadialGradient2.f67933m;
        }
        if (svgRadialGradient.f67934n == null) {
            svgRadialGradient.f67934n = svgRadialGradient2.f67934n;
        }
        if (svgRadialGradient.f67935o == null) {
            svgRadialGradient.f67935o = svgRadialGradient2.f67935o;
        }
        if (svgRadialGradient.f67936p == null) {
            svgRadialGradient.f67936p = svgRadialGradient2.f67936p;
        }
        if (svgRadialGradient.f67937q == null) {
            svgRadialGradient.f67937q = svgRadialGradient2.f67937q;
        }
    }

    /* JADX INFO: renamed from: J0 */
    private void m60385J0(SVG.Mask mask, SVG.SvgElement svgElement, SVG.Box box) {
        float fM60339e;
        float fM60340f;
        m60462y("Mask render", new Object[0]);
        Boolean bool = mask.f67800o;
        if (bool == null || !bool.booleanValue()) {
            SVG.Length length = mask.f67804s;
            float fM60338d = length != null ? length.m60338d(this, 1.0f) : 1.2f;
            SVG.Length length2 = mask.f67805t;
            float fM60338d2 = length2 != null ? length2.m60338d(this, 1.0f) : 1.2f;
            fM60339e = fM60338d * box.f67753c;
            fM60340f = fM60338d2 * box.f67754d;
        } else {
            SVG.Length length3 = mask.f67804s;
            fM60339e = length3 != null ? length3.m60339e(this) : box.f67753c;
            SVG.Length length4 = mask.f67805t;
            fM60340f = length4 != null ? length4.m60340f(this) : box.f67754d;
        }
        if (fM60339e == 0.0f || fM60340f == 0.0f) {
            return;
        }
        m60400S0();
        RendererState rendererStateM60390M = m60390M(mask);
        this.f67971d = rendererStateM60390M;
        rendererStateM60390M.f68007a.f67857o = Float.valueOf(1.0f);
        boolean zM60439m0 = m60439m0();
        this.f67968a.save();
        Boolean bool2 = mask.f67801p;
        if (bool2 != null && !bool2.booleanValue()) {
            this.f67968a.translate(box.f67751a, box.f67752b);
            this.f67968a.scale(box.f67753c, box.f67754d);
        }
        m60378F0(mask, false);
        this.f67968a.restore();
        if (zM60439m0) {
            m60435k0(svgElement, box);
        }
        m60399R0();
    }

    /* JADX INFO: renamed from: K */
    private void m60386K(SVG.Pattern pattern, String str) {
        SVG.SvgObject svgObjectM60320v = pattern.f67930a.m60320v(str);
        if (svgObjectM60320v == null) {
            m60413Z0("Pattern reference '%s' not found", str);
            return;
        }
        if (!(svgObjectM60320v instanceof SVG.Pattern)) {
            m60377F("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (svgObjectM60320v == pattern) {
            m60377F("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        SVG.Pattern pattern2 = (SVG.Pattern) svgObjectM60320v;
        if (pattern.f67814q == null) {
            pattern.f67814q = pattern2.f67814q;
        }
        if (pattern.f67815r == null) {
            pattern.f67815r = pattern2.f67815r;
        }
        if (pattern.f67816s == null) {
            pattern.f67816s = pattern2.f67816s;
        }
        if (pattern.f67817t == null) {
            pattern.f67817t = pattern2.f67817t;
        }
        if (pattern.f67818u == null) {
            pattern.f67818u = pattern2.f67818u;
        }
        if (pattern.f67819v == null) {
            pattern.f67819v = pattern2.f67819v;
        }
        if (pattern.f67820w == null) {
            pattern.f67820w = pattern2.f67820w;
        }
        if (pattern.f67909i.isEmpty()) {
            pattern.f67909i = pattern2.f67909i;
        }
        if (pattern.f67938p == null) {
            pattern.f67938p = pattern2.f67938p;
        }
        if (pattern.f67932o == null) {
            pattern.f67932o = pattern2.f67932o;
        }
        String str2 = pattern2.f67821x;
        if (str2 != null) {
            m60386K(pattern, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K0 */
    private void m60387K0(SVG.Switch r8) {
        Set setMo60358g;
        String language = Locale.getDefault().getLanguage();
        SVGExternalFileResolver sVGExternalFileResolverM60300k = SVG.m60300k();
        for (SVG.SvgObject svgObject : r8.mo60332a()) {
            if (svgObject instanceof SVG.SvgConditional) {
                SVG.SvgConditional svgConditional = (SVG.SvgConditional) svgObject;
                if (svgConditional.mo60354b() == null && ((setMo60358g = svgConditional.mo60358g()) == null || (!setMo60358g.isEmpty() && setMo60358g.contains(language)))) {
                    Set requiredFeatures = svgConditional.getRequiredFeatures();
                    if (requiredFeatures != null) {
                        if (f67967i == null) {
                            m60404V();
                        }
                        if (requiredFeatures.isEmpty() || !f67967i.containsAll(requiredFeatures)) {
                        }
                    }
                    Set setMo60357f = svgConditional.mo60357f();
                    if (setMo60357f != null) {
                        if (!setMo60357f.isEmpty() && sVGExternalFileResolverM60300k != null) {
                            Iterator it = setMo60357f.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!sVGExternalFileResolverM60300k.mo60477a((String) it.next())) {
                                    }
                                }
                            }
                        }
                    }
                    Set setMo60362m = svgConditional.mo60362m();
                    if (setMo60362m != null) {
                        if (!setMo60362m.isEmpty() && sVGExternalFileResolverM60300k != null) {
                            Iterator it2 = setMo60362m.iterator();
                            do {
                                if (it2.hasNext()) {
                                }
                            } while (sVGExternalFileResolverM60300k.mo60479c((String) it2.next(), this.f67971d.f68007a.f67861s.intValue(), String.valueOf(this.f67971d.f68007a.f67862t)) != null);
                        }
                    }
                    m60368A0(svgObject);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fb A[LOOP:3: B:100:0x01f5->B:102:0x01fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x0161  */
    /* JADX INFO: renamed from: L */
    private void m60388L(SVG.SvgElement svgElement, Path path, SVG.Pattern pattern) {
        float fM60339e;
        float fM60340f;
        float fM60340f2;
        float fM60339e2;
        PreserveAspectRatio preserveAspectRatio;
        Iterator it;
        Boolean bool = pattern.f67814q;
        boolean z2 = bool != null && bool.booleanValue();
        String str = pattern.f67821x;
        if (str != null) {
            m60386K(pattern, str);
        }
        if (z2) {
            SVG.Length length = pattern.f67817t;
            fM60339e = length != null ? length.m60339e(this) : 0.0f;
            SVG.Length length2 = pattern.f67818u;
            fM60340f2 = length2 != null ? length2.m60340f(this) : 0.0f;
            SVG.Length length3 = pattern.f67819v;
            fM60339e2 = length3 != null ? length3.m60339e(this) : 0.0f;
            SVG.Length length4 = pattern.f67820w;
            fM60340f = length4 != null ? length4.m60340f(this) : 0.0f;
        } else {
            SVG.Length length5 = pattern.f67817t;
            float fM60338d = length5 != null ? length5.m60338d(this, 1.0f) : 0.0f;
            SVG.Length length6 = pattern.f67818u;
            float fM60338d2 = length6 != null ? length6.m60338d(this, 1.0f) : 0.0f;
            SVG.Length length7 = pattern.f67819v;
            float fM60338d3 = length7 != null ? length7.m60338d(this, 1.0f) : 0.0f;
            SVG.Length length8 = pattern.f67820w;
            float fM60338d4 = length8 != null ? length8.m60338d(this, 1.0f) : 0.0f;
            SVG.Box box = svgElement.f67920h;
            float f3 = box.f67751a;
            float f4 = box.f67753c;
            fM60339e = (fM60338d * f4) + f3;
            float f5 = box.f67752b;
            float f6 = box.f67754d;
            float f7 = fM60338d3 * f4;
            fM60340f = fM60338d4 * f6;
            fM60340f2 = (fM60338d2 * f6) + f5;
            fM60339e2 = f7;
        }
        if (fM60339e2 == 0.0f || fM60340f == 0.0f) {
            return;
        }
        PreserveAspectRatio preserveAspectRatio2 = pattern.f67932o;
        if (preserveAspectRatio2 == null) {
            preserveAspectRatio2 = PreserveAspectRatio.f67712e;
        }
        m60400S0();
        this.f67968a.clipPath(path);
        RendererState rendererState = new RendererState();
        m60405V0(rendererState, SVG.Style.m60352a());
        rendererState.f68007a.f67866x = Boolean.FALSE;
        this.f67971d = m60392N(pattern, rendererState);
        SVG.Box box2 = svgElement.f67920h;
        Matrix matrix = pattern.f67816s;
        if (matrix != null) {
            this.f67968a.concat(matrix);
            Matrix matrix2 = new Matrix();
            if (pattern.f67816s.invert(matrix2)) {
                SVG.Box box3 = svgElement.f67920h;
                float f8 = box3.f67751a;
                float f9 = box3.f67752b;
                float fM60326b = box3.m60326b();
                SVG.Box box4 = svgElement.f67920h;
                float f10 = box4.f67752b;
                float fM60326b2 = box4.m60326b();
                float fM60327c = svgElement.f67920h.m60327c();
                SVG.Box box5 = svgElement.f67920h;
                float[] fArr = {f8, f9, fM60326b, f10, fM60326b2, fM60327c, box5.f67751a, box5.m60327c()};
                matrix2.mapPoints(fArr);
                float f11 = fArr[0];
                float f12 = fArr[1];
                RectF rectF = new RectF(f11, f12, f11, f12);
                for (int i3 = 2; i3 <= 6; i3 += 2) {
                    float f13 = fArr[i3];
                    if (f13 < rectF.left) {
                        rectF.left = f13;
                    }
                    if (f13 > rectF.right) {
                        rectF.right = f13;
                    }
                    float f14 = fArr[i3 + 1];
                    if (f14 < rectF.top) {
                        rectF.top = f14;
                    }
                    if (f14 > rectF.bottom) {
                        rectF.bottom = f14;
                    }
                }
                float f15 = rectF.left;
                float f16 = rectF.top;
                box2 = new SVG.Box(f15, f16, rectF.right - f15, rectF.bottom - f16);
            }
        }
        float fFloor = fM60339e + (((float) Math.floor((box2.f67751a - fM60339e) / fM60339e2)) * fM60339e2);
        float fM60326b3 = box2.m60326b();
        float fM60327c2 = box2.m60327c();
        SVG.Box box6 = new SVG.Box(0.0f, 0.0f, fM60339e2, fM60340f);
        boolean zM60439m0 = m60439m0();
        for (float fFloor2 = fM60340f2 + (((float) Math.floor((box2.f67752b - fM60340f2) / fM60340f)) * fM60340f); fFloor2 < fM60327c2; fFloor2 += fM60340f) {
            float f17 = fFloor;
            while (f17 < fM60326b3) {
                box6.f67751a = f17;
                box6.f67752b = fFloor2;
                m60400S0();
                if (!this.f67971d.f68007a.f67866x.booleanValue()) {
                    m60395O0(box6.f67751a, box6.f67752b, box6.f67753c, box6.f67754d);
                }
                SVG.Box box7 = pattern.f67938p;
                if (box7 != null) {
                    preserveAspectRatio = preserveAspectRatio2;
                    this.f67968a.concat(m60442o(box6, box7, preserveAspectRatio));
                } else {
                    preserveAspectRatio = preserveAspectRatio2;
                    Boolean bool2 = pattern.f67815r;
                    boolean z3 = bool2 == null || bool2.booleanValue();
                    this.f67968a.translate(f17, fFloor2);
                    if (!z3) {
                        Canvas canvas = this.f67968a;
                        SVG.Box box8 = svgElement.f67920h;
                        canvas.scale(box8.f67753c, box8.f67754d);
                    }
                    it = pattern.f67909i.iterator();
                    while (it.hasNext()) {
                        m60368A0((SVG.SvgObject) it.next());
                    }
                    m60399R0();
                    f17 += fM60339e2;
                    preserveAspectRatio2 = preserveAspectRatio;
                }
                it = pattern.f67909i.iterator();
                while (it.hasNext()) {
                    m60368A0((SVG.SvgObject) it.next());
                }
                m60399R0();
                f17 += fM60339e2;
                preserveAspectRatio2 = preserveAspectRatio;
            }
        }
        if (zM60439m0) {
            m60433j0(pattern);
        }
        m60399R0();
    }

    /* JADX INFO: renamed from: L0 */
    private void m60389L0(SVG.TextPath textPath) {
        m60462y("TextPath render", new Object[0]);
        m60407W0(this.f67971d, textPath);
        if (m60367A() && m60411Y0()) {
            SVG.SvgObject svgObjectM60320v = textPath.f67930a.m60320v(textPath.f67943o);
            if (svgObjectM60320v == null) {
                m60377F("TextPath reference '%s' not found", textPath.f67943o);
                return;
            }
            SVG.Path path = (SVG.Path) svgObjectM60320v;
            Path pathM60474f = new PathConverter(path.f67808o).m60474f();
            Matrix matrix = path.f67780n;
            if (matrix != null) {
                pathM60474f.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(pathM60474f, false);
            SVG.Length length = textPath.f67944p;
            float fM60338d = length != null ? length.m60338d(this, pathMeasure.getLength()) : 0.0f;
            SVG.Style.TextAnchor textAnchorM60394O = m60394O();
            if (textAnchorM60394O != SVG.Style.TextAnchor.Start) {
                float fM60440n = m60440n(textPath);
                if (textAnchorM60394O == SVG.Style.TextAnchor.Middle) {
                    fM60440n /= 2.0f;
                }
                fM60338d -= fM60440n;
            }
            m60448r((SVG.SvgElement) textPath.mo60363d());
            boolean zM60439m0 = m60439m0();
            m60375E(textPath, new PathTextDrawer(pathM60474f, fM60338d, 0.0f));
            if (zM60439m0) {
                m60433j0(textPath);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    private RendererState m60390M(SVG.SvgObject svgObject) {
        RendererState rendererState = new RendererState();
        m60405V0(rendererState, SVG.Style.m60352a());
        return m60392N(svgObject, rendererState);
    }

    /* JADX INFO: renamed from: M0 */
    private boolean m60391M0() {
        return this.f67971d.f68007a.f67857o.floatValue() < 1.0f || this.f67971d.f68007a.f67838I != null;
    }

    /* JADX INFO: renamed from: N */
    private RendererState m60392N(SVG.SvgObject svgObject, RendererState rendererState) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (svgObject instanceof SVG.SvgElementBase) {
                arrayList.add(0, (SVG.SvgElementBase) svgObject);
            }
            Object obj = svgObject.f67931b;
            if (obj == null) {
                break;
            }
            svgObject = (SVG.SvgObject) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m60407W0(rendererState, (SVG.SvgElementBase) it.next());
        }
        RendererState rendererState2 = this.f67971d;
        rendererState.f68013g = rendererState2.f68013g;
        rendererState.f68012f = rendererState2.f68012f;
        return rendererState;
    }

    /* JADX INFO: renamed from: N0 */
    private void m60393N0() {
        this.f67971d = new RendererState();
        this.f67972e = new Stack();
        m60405V0(this.f67971d, SVG.Style.m60352a());
        RendererState rendererState = this.f67971d;
        rendererState.f68012f = null;
        rendererState.f68014h = false;
        this.f67972e.push(new RendererState(rendererState));
        this.f67974g = new Stack();
        this.f67973f = new Stack();
    }

    /* JADX INFO: renamed from: O */
    private SVG.Style.TextAnchor m60394O() {
        SVG.Style.TextAnchor textAnchor;
        SVG.Style style = this.f67971d.f68007a;
        if (style.f67864v == SVG.Style.TextDirection.LTR || (textAnchor = style.f67865w) == SVG.Style.TextAnchor.Middle) {
            return style.f67865w;
        }
        SVG.Style.TextAnchor textAnchor2 = SVG.Style.TextAnchor.Start;
        return textAnchor == textAnchor2 ? SVG.Style.TextAnchor.End : textAnchor2;
    }

    /* JADX INFO: renamed from: O0 */
    private void m60395O0(float f3, float f4, float f5, float f6) {
        float fM60339e = f5 + f3;
        float fM60340f = f6 + f4;
        SVG.CSSClipRect cSSClipRect = this.f67971d.f68007a.f67867y;
        if (cSSClipRect != null) {
            f3 += cSSClipRect.f67758d.m60339e(this);
            f4 += this.f67971d.f68007a.f67867y.f67755a.m60340f(this);
            fM60339e -= this.f67971d.f68007a.f67867y.f67756b.m60339e(this);
            fM60340f -= this.f67971d.f68007a.f67867y.f67757c.m60340f(this);
        }
        this.f67968a.clipRect(f3, f4, fM60339e, fM60340f);
    }

    /* JADX INFO: renamed from: P */
    private Path.FillType m60396P() {
        SVG.Style.FillRule fillRule = this.f67971d.f68007a.f67837H;
        return (fillRule == null || fillRule != SVG.Style.FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* JADX INFO: renamed from: P0 */
    private void m60397P0(RendererState rendererState, boolean z2, SVG.SvgPaint svgPaint) {
        int i3;
        SVG.Style style = rendererState.f68007a;
        float fFloatValue = (z2 ? style.f67848f : style.f67850h).floatValue();
        if (svgPaint instanceof SVG.Colour) {
            i3 = ((SVG.Colour) svgPaint).f67765b;
        } else if (!(svgPaint instanceof SVG.CurrentColor)) {
            return;
        } else {
            i3 = rendererState.f68007a.f67858p.f67765b;
        }
        int iM60460x = m60460x(i3, fFloatValue);
        if (z2) {
            rendererState.f68010d.setColor(iM60460x);
        } else {
            rendererState.f68011e.setColor(iM60460x);
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private void m60398Q0(boolean z2, SVG.SolidColor solidColor) {
        if (z2) {
            if (m60406W(solidColor.f67923e, 2147483648L)) {
                RendererState rendererState = this.f67971d;
                SVG.Style style = rendererState.f68007a;
                SVG.SvgPaint svgPaint = solidColor.f67923e.f67839J;
                style.f67846c = svgPaint;
                rendererState.f68008b = svgPaint != null;
            }
            if (m60406W(solidColor.f67923e, 4294967296L)) {
                this.f67971d.f68007a.f67848f = solidColor.f67923e.f67840K;
            }
            if (m60406W(solidColor.f67923e, 6442450944L)) {
                RendererState rendererState2 = this.f67971d;
                m60397P0(rendererState2, z2, rendererState2.f68007a.f67846c);
                return;
            }
            return;
        }
        if (m60406W(solidColor.f67923e, 2147483648L)) {
            RendererState rendererState3 = this.f67971d;
            SVG.Style style2 = rendererState3.f68007a;
            SVG.SvgPaint svgPaint2 = solidColor.f67923e.f67839J;
            style2.f67849g = svgPaint2;
            rendererState3.f68009c = svgPaint2 != null;
        }
        if (m60406W(solidColor.f67923e, 4294967296L)) {
            this.f67971d.f68007a.f67850h = solidColor.f67923e.f67840K;
        }
        if (m60406W(solidColor.f67923e, 6442450944L)) {
            RendererState rendererState4 = this.f67971d;
            m60397P0(rendererState4, z2, rendererState4.f68007a.f67849g);
        }
    }

    /* JADX INFO: renamed from: R0 */
    private void m60399R0() {
        this.f67968a.restore();
        this.f67971d = (RendererState) this.f67972e.pop();
    }

    /* JADX INFO: renamed from: S0 */
    private void m60400S0() {
        this.f67968a.save();
        this.f67972e.push(this.f67971d);
        this.f67971d = new RendererState(this.f67971d);
    }

    /* JADX INFO: renamed from: T0 */
    private String m60401T0(String str, boolean z2, boolean z3) {
        if (this.f67971d.f68014h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z2) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z3) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    /* JADX INFO: renamed from: U */
    private Path.FillType m60402U() {
        SVG.Style.FillRule fillRule = this.f67971d.f68007a.f67847d;
        return (fillRule == null || fillRule != SVG.Style.FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* JADX INFO: renamed from: U0 */
    private void m60403U0(SVG.SvgElement svgElement) {
        if (svgElement.f67931b == null || svgElement.f67920h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) this.f67974g.peek()).invert(matrix)) {
            SVG.Box box = svgElement.f67920h;
            float f3 = box.f67751a;
            float f4 = box.f67752b;
            float fM60326b = box.m60326b();
            SVG.Box box2 = svgElement.f67920h;
            float f5 = box2.f67752b;
            float fM60326b2 = box2.m60326b();
            float fM60327c = svgElement.f67920h.m60327c();
            SVG.Box box3 = svgElement.f67920h;
            float[] fArr = {f3, f4, fM60326b, f5, fM60326b2, fM60327c, box3.f67751a, box3.m60327c()};
            matrix.preConcat(this.f67968a.getMatrix());
            matrix.mapPoints(fArr);
            float f6 = fArr[0];
            float f7 = fArr[1];
            RectF rectF = new RectF(f6, f7, f6, f7);
            for (int i3 = 2; i3 <= 6; i3 += 2) {
                float f8 = fArr[i3];
                if (f8 < rectF.left) {
                    rectF.left = f8;
                }
                if (f8 > rectF.right) {
                    rectF.right = f8;
                }
                float f9 = fArr[i3 + 1];
                if (f9 < rectF.top) {
                    rectF.top = f9;
                }
                if (f9 > rectF.bottom) {
                    rectF.bottom = f9;
                }
            }
            SVG.SvgElement svgElement2 = (SVG.SvgElement) this.f67973f.peek();
            SVG.Box box4 = svgElement2.f67920h;
            if (box4 == null) {
                svgElement2.f67920h = SVG.Box.m60325a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                box4.m60329e(SVG.Box.m60325a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    /* JADX INFO: renamed from: V */
    private static synchronized void m60404V() {
        HashSet hashSet = new HashSet();
        f67967i = hashSet;
        hashSet.add("Structure");
        f67967i.add("BasicStructure");
        f67967i.add("ConditionalProcessing");
        f67967i.add("Image");
        f67967i.add("Style");
        f67967i.add("ViewportAttribute");
        f67967i.add("Shape");
        f67967i.add("BasicText");
        f67967i.add("PaintAttribute");
        f67967i.add("BasicPaintAttribute");
        f67967i.add("OpacityAttribute");
        f67967i.add("BasicGraphicsAttribute");
        f67967i.add("Marker");
        f67967i.add("Gradient");
        f67967i.add("Pattern");
        f67967i.add("Clip");
        f67967i.add("BasicClip");
        f67967i.add("Mask");
        f67967i.add("View");
    }

    /* JADX INFO: renamed from: V0 */
    private void m60405V0(RendererState rendererState, SVG.Style style) {
        if (m60406W(style, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM)) {
            rendererState.f68007a.f67858p = style.f67858p;
        }
        if (m60406W(style, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH)) {
            rendererState.f68007a.f67857o = style.f67857o;
        }
        if (m60406W(style, 1L)) {
            rendererState.f68007a.f67846c = style.f67846c;
            SVG.SvgPaint svgPaint = style.f67846c;
            rendererState.f68008b = (svgPaint == null || svgPaint == SVG.Colour.f67764d) ? false : true;
        }
        if (m60406W(style, 4L)) {
            rendererState.f68007a.f67848f = style.f67848f;
        }
        if (m60406W(style, 6149L)) {
            m60397P0(rendererState, true, rendererState.f68007a.f67846c);
        }
        if (m60406W(style, 2L)) {
            rendererState.f68007a.f67847d = style.f67847d;
        }
        if (m60406W(style, 8L)) {
            rendererState.f68007a.f67849g = style.f67849g;
            SVG.SvgPaint svgPaint2 = style.f67849g;
            rendererState.f68009c = (svgPaint2 == null || svgPaint2 == SVG.Colour.f67764d) ? false : true;
        }
        if (m60406W(style, 16L)) {
            rendererState.f68007a.f67850h = style.f67850h;
        }
        if (m60406W(style, 6168L)) {
            m60397P0(rendererState, false, rendererState.f68007a.f67849g);
        }
        if (m60406W(style, 34359738368L)) {
            rendererState.f68007a.f67843N = style.f67843N;
        }
        if (m60406W(style, 32L)) {
            SVG.Style style2 = rendererState.f68007a;
            SVG.Length length = style.f67851i;
            style2.f67851i = length;
            rendererState.f68011e.setStrokeWidth(length.m60337c(this));
        }
        if (m60406W(style, 64L)) {
            rendererState.f68007a.f67852j = style.f67852j;
            int i3 = C70001.f67977b[style.f67852j.ordinal()];
            if (i3 == 1) {
                rendererState.f68011e.setStrokeCap(Paint.Cap.BUTT);
            } else if (i3 == 2) {
                rendererState.f68011e.setStrokeCap(Paint.Cap.ROUND);
            } else if (i3 == 3) {
                rendererState.f68011e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (m60406W(style, 128L)) {
            rendererState.f68007a.f67853k = style.f67853k;
            int i4 = C70001.f67978c[style.f67853k.ordinal()];
            if (i4 == 1) {
                rendererState.f68011e.setStrokeJoin(Paint.Join.MITER);
            } else if (i4 == 2) {
                rendererState.f68011e.setStrokeJoin(Paint.Join.ROUND);
            } else if (i4 == 3) {
                rendererState.f68011e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (m60406W(style, 256L)) {
            rendererState.f68007a.f67854l = style.f67854l;
            rendererState.f68011e.setStrokeMiter(style.f67854l.floatValue());
        }
        if (m60406W(style, 512L)) {
            rendererState.f68007a.f67855m = style.f67855m;
        }
        if (m60406W(style, 1024L)) {
            rendererState.f68007a.f67856n = style.f67856n;
        }
        Typeface typefaceM60452t = null;
        if (m60406W(style, 1536L)) {
            SVG.Length[] lengthArr = rendererState.f68007a.f67855m;
            if (lengthArr == null) {
                rendererState.f68011e.setPathEffect(null);
            } else {
                int length2 = lengthArr.length;
                int i5 = length2 % 2 == 0 ? length2 : length2 * 2;
                float[] fArr = new float[i5];
                float f3 = 0.0f;
                for (int i6 = 0; i6 < i5; i6++) {
                    float fM60337c = rendererState.f68007a.f67855m[i6 % length2].m60337c(this);
                    fArr[i6] = fM60337c;
                    f3 += fM60337c;
                }
                if (f3 == 0.0f) {
                    rendererState.f68011e.setPathEffect(null);
                } else {
                    float fM60337c2 = rendererState.f68007a.f67856n.m60337c(this);
                    if (fM60337c2 < 0.0f) {
                        fM60337c2 = (fM60337c2 % f3) + f3;
                    }
                    rendererState.f68011e.setPathEffect(new DashPathEffect(fArr, fM60337c2));
                }
            }
        }
        if (m60406W(style, 16384L)) {
            float fM60467Q = m60467Q();
            rendererState.f68007a.f67860r = style.f67860r;
            rendererState.f68010d.setTextSize(style.f67860r.m60338d(this, fM60467Q));
            rendererState.f68011e.setTextSize(style.f67860r.m60338d(this, fM60467Q));
        }
        if (m60406W(style, PlaybackStateCompat.ACTION_PLAY_FROM_URI)) {
            rendererState.f68007a.f67859q = style.f67859q;
        }
        if (m60406W(style, PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID)) {
            if (style.f67861s.intValue() == -1 && rendererState.f68007a.f67861s.intValue() > 100) {
                SVG.Style style3 = rendererState.f68007a;
                style3.f67861s = Integer.valueOf(style3.f67861s.intValue() - 100);
            } else if (style.f67861s.intValue() != 1 || rendererState.f68007a.f67861s.intValue() >= 900) {
                rendererState.f68007a.f67861s = style.f67861s;
            } else {
                SVG.Style style4 = rendererState.f68007a;
                style4.f67861s = Integer.valueOf(style4.f67861s.intValue() + 100);
            }
        }
        if (m60406W(style, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH)) {
            rendererState.f68007a.f67862t = style.f67862t;
        }
        if (m60406W(style, 106496L)) {
            if (rendererState.f68007a.f67859q != null && this.f67970c != null) {
                SVGExternalFileResolver sVGExternalFileResolverM60300k = SVG.m60300k();
                for (String str : rendererState.f68007a.f67859q) {
                    SVG.Style style5 = rendererState.f68007a;
                    Typeface typefaceM60452t2 = m60452t(str, style5.f67861s, style5.f67862t);
                    typefaceM60452t = (typefaceM60452t2 != null || sVGExternalFileResolverM60300k == null) ? typefaceM60452t2 : sVGExternalFileResolverM60300k.mo60479c(str, rendererState.f68007a.f67861s.intValue(), String.valueOf(rendererState.f68007a.f67862t));
                    if (typefaceM60452t != null) {
                        break;
                    }
                }
            }
            if (typefaceM60452t == null) {
                SVG.Style style6 = rendererState.f68007a;
                typefaceM60452t = m60452t(C16907C.SERIF_NAME, style6.f67861s, style6.f67862t);
            }
            rendererState.f68010d.setTypeface(typefaceM60452t);
            rendererState.f68011e.setTypeface(typefaceM60452t);
        }
        if (m60406W(style, PlaybackStateCompat.ACTION_PREPARE_FROM_URI)) {
            rendererState.f68007a.f67863u = style.f67863u;
            Paint paint = rendererState.f68010d;
            SVG.Style.TextDecoration textDecoration = style.f67863u;
            SVG.Style.TextDecoration textDecoration2 = SVG.Style.TextDecoration.LineThrough;
            paint.setStrikeThruText(textDecoration == textDecoration2);
            Paint paint2 = rendererState.f68010d;
            SVG.Style.TextDecoration textDecoration3 = style.f67863u;
            SVG.Style.TextDecoration textDecoration4 = SVG.Style.TextDecoration.Underline;
            paint2.setUnderlineText(textDecoration3 == textDecoration4);
            rendererState.f68011e.setStrikeThruText(style.f67863u == textDecoration2);
            rendererState.f68011e.setUnderlineText(style.f67863u == textDecoration4);
        }
        if (m60406W(style, 68719476736L)) {
            rendererState.f68007a.f67864v = style.f67864v;
        }
        if (m60406W(style, PlaybackStateCompat.ACTION_SET_REPEAT_MODE)) {
            rendererState.f68007a.f67865w = style.f67865w;
        }
        if (m60406W(style, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED)) {
            rendererState.f68007a.f67866x = style.f67866x;
        }
        if (m60406W(style, 2097152L)) {
            rendererState.f68007a.f67868z = style.f67868z;
        }
        if (m60406W(style, PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED)) {
            rendererState.f68007a.f67830A = style.f67830A;
        }
        if (m60406W(style, 8388608L)) {
            rendererState.f68007a.f67831B = style.f67831B;
        }
        if (m60406W(style, 16777216L)) {
            rendererState.f68007a.f67832C = style.f67832C;
        }
        if (m60406W(style, 33554432L)) {
            rendererState.f68007a.f67833D = style.f67833D;
        }
        if (m60406W(style, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
            rendererState.f68007a.f67867y = style.f67867y;
        }
        if (m60406W(style, 268435456L)) {
            rendererState.f68007a.f67836G = style.f67836G;
        }
        if (m60406W(style, 536870912L)) {
            rendererState.f68007a.f67837H = style.f67837H;
        }
        if (m60406W(style, 1073741824L)) {
            rendererState.f68007a.f67838I = style.f67838I;
        }
        if (m60406W(style, 67108864L)) {
            rendererState.f68007a.f67834E = style.f67834E;
        }
        if (m60406W(style, 134217728L)) {
            rendererState.f68007a.f67835F = style.f67835F;
        }
        if (m60406W(style, 8589934592L)) {
            rendererState.f68007a.f67841L = style.f67841L;
        }
        if (m60406W(style, 17179869184L)) {
            rendererState.f68007a.f67842M = style.f67842M;
        }
        if (m60406W(style, 137438953472L)) {
            rendererState.f68007a.f67844O = style.f67844O;
        }
    }

    /* JADX INFO: renamed from: W */
    private boolean m60406W(SVG.Style style, long j3) {
        return (style.f67845b & j3) != 0;
    }

    /* JADX INFO: renamed from: W0 */
    private void m60407W0(RendererState rendererState, SVG.SvgElementBase svgElementBase) {
        rendererState.f68007a.m60353b(svgElementBase.f67931b == null);
        SVG.Style style = svgElementBase.f67923e;
        if (style != null) {
            m60405V0(rendererState, style);
        }
        if (this.f67970c.m60315q()) {
            for (CSSParser.Rule rule : this.f67970c.m60309d()) {
                if (CSSParser.m60240l(this.f67975h, rule.f67689a, svgElementBase)) {
                    m60405V0(rendererState, rule.f67690b);
                }
            }
        }
        SVG.Style style2 = svgElementBase.f67924f;
        if (style2 != null) {
            m60405V0(rendererState, style2);
        }
    }

    /* JADX INFO: renamed from: X */
    private void m60408X(boolean z2, SVG.Box box, SVG.SvgLinearGradient svgLinearGradient) {
        float f3;
        float fM60338d;
        float f4;
        float f5;
        String str = svgLinearGradient.f67775l;
        if (str != null) {
            m60380H(svgLinearGradient, str);
        }
        Boolean bool = svgLinearGradient.f67772i;
        int i3 = 0;
        boolean z3 = bool != null && bool.booleanValue();
        RendererState rendererState = this.f67971d;
        Paint paint = z2 ? rendererState.f68010d : rendererState.f68011e;
        if (z3) {
            SVG.Box boxM60469S = m60469S();
            SVG.Length length = svgLinearGradient.f67926m;
            float fM60339e = length != null ? length.m60339e(this) : 0.0f;
            SVG.Length length2 = svgLinearGradient.f67927n;
            float fM60340f = length2 != null ? length2.m60340f(this) : 0.0f;
            SVG.Length length3 = svgLinearGradient.f67928o;
            float fM60339e2 = length3 != null ? length3.m60339e(this) : boxM60469S.f67753c;
            SVG.Length length4 = svgLinearGradient.f67929p;
            f5 = fM60339e2;
            f3 = fM60339e;
            f4 = fM60340f;
            fM60338d = length4 != null ? length4.m60340f(this) : 0.0f;
        } else {
            SVG.Length length5 = svgLinearGradient.f67926m;
            float fM60338d2 = length5 != null ? length5.m60338d(this, 1.0f) : 0.0f;
            SVG.Length length6 = svgLinearGradient.f67927n;
            float fM60338d3 = length6 != null ? length6.m60338d(this, 1.0f) : 0.0f;
            SVG.Length length7 = svgLinearGradient.f67928o;
            float fM60338d4 = length7 != null ? length7.m60338d(this, 1.0f) : 1.0f;
            SVG.Length length8 = svgLinearGradient.f67929p;
            f3 = fM60338d2;
            fM60338d = length8 != null ? length8.m60338d(this, 1.0f) : 0.0f;
            f4 = fM60338d3;
            f5 = fM60338d4;
        }
        m60400S0();
        this.f67971d = m60390M(svgLinearGradient);
        Matrix matrix = new Matrix();
        if (!z3) {
            matrix.preTranslate(box.f67751a, box.f67752b);
            matrix.preScale(box.f67753c, box.f67754d);
        }
        Matrix matrix2 = svgLinearGradient.f67773j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = svgLinearGradient.f67771h.size();
        if (size == 0) {
            m60399R0();
            if (z2) {
                this.f67971d.f68008b = false;
                return;
            } else {
                this.f67971d.f68009c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it = svgLinearGradient.f67771h.iterator();
        float f6 = -1.0f;
        while (it.hasNext()) {
            SVG.Stop stop = (SVG.Stop) ((SVG.SvgObject) it.next());
            Float f7 = stop.f67829h;
            float fFloatValue = f7 != null ? f7.floatValue() : 0.0f;
            if (i3 == 0 || fFloatValue >= f6) {
                fArr[i3] = fFloatValue;
                f6 = fFloatValue;
            } else {
                fArr[i3] = f6;
            }
            m60400S0();
            m60407W0(this.f67971d, stop);
            SVG.Style style = this.f67971d.f68007a;
            SVG.Colour colour = (SVG.Colour) style.f67834E;
            if (colour == null) {
                colour = SVG.Colour.f67763c;
            }
            iArr[i3] = m60460x(colour.f67765b, style.f67835F.floatValue());
            i3++;
            m60399R0();
        }
        if ((f3 == f5 && f4 == fM60338d) || size == 1) {
            m60399R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        SVG.GradientSpread gradientSpread = svgLinearGradient.f67774k;
        if (gradientSpread != null) {
            if (gradientSpread == SVG.GradientSpread.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (gradientSpread == SVG.GradientSpread.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        m60399R0();
        LinearGradient linearGradient = new LinearGradient(f3, f4, f5, fM60338d, iArr, fArr, tileMode2);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        paint.setAlpha(m60458w(this.f67971d.f68007a.f67848f.floatValue()));
    }

    /* JADX INFO: renamed from: X0 */
    private void m60409X0() {
        int iM60460x;
        SVG.Style style = this.f67971d.f68007a;
        SVG.SvgPaint svgPaint = style.f67841L;
        if (svgPaint instanceof SVG.Colour) {
            iM60460x = ((SVG.Colour) svgPaint).f67765b;
        } else if (!(svgPaint instanceof SVG.CurrentColor)) {
            return;
        } else {
            iM60460x = style.f67858p.f67765b;
        }
        Float f3 = style.f67842M;
        if (f3 != null) {
            iM60460x = m60460x(iM60460x, f3.floatValue());
        }
        this.f67968a.drawColor(iM60460x);
    }

    /* JADX INFO: renamed from: Y */
    private Path m60410Y(SVG.Circle circle) {
        SVG.Length length = circle.f67759o;
        float fM60339e = length != null ? length.m60339e(this) : 0.0f;
        SVG.Length length2 = circle.f67760p;
        float fM60340f = length2 != null ? length2.m60340f(this) : 0.0f;
        float fM60337c = circle.f67761q.m60337c(this);
        float f3 = fM60339e - fM60337c;
        float f4 = fM60340f - fM60337c;
        float f5 = fM60339e + fM60337c;
        float f6 = fM60340f + fM60337c;
        if (circle.f67920h == null) {
            float f7 = 2.0f * fM60337c;
            circle.f67920h = new SVG.Box(f3, f4, f7, f7);
        }
        float f8 = 0.5522848f * fM60337c;
        Path path = new Path();
        path.moveTo(fM60339e, f4);
        float f9 = fM60339e + f8;
        float f10 = fM60340f - f8;
        path.cubicTo(f9, f4, f5, f10, f5, fM60340f);
        float f11 = fM60340f + f8;
        path.cubicTo(f5, f11, f9, f6, fM60339e, f6);
        float f12 = fM60339e - f8;
        path.cubicTo(f12, f6, f3, f11, f3, fM60340f);
        path.cubicTo(f3, f10, f12, f4, fM60339e, f4);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public boolean m60411Y0() {
        Boolean bool = this.f67971d.f68007a.f67833D;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: Z */
    private Path m60412Z(SVG.Ellipse ellipse) {
        SVG.Length length = ellipse.f67767o;
        float fM60339e = length != null ? length.m60339e(this) : 0.0f;
        SVG.Length length2 = ellipse.f67768p;
        float fM60340f = length2 != null ? length2.m60340f(this) : 0.0f;
        float fM60339e2 = ellipse.f67769q.m60339e(this);
        float fM60340f2 = ellipse.f67770r.m60340f(this);
        float f3 = fM60339e - fM60339e2;
        float f4 = fM60340f - fM60340f2;
        float f5 = fM60339e + fM60339e2;
        float f6 = fM60340f + fM60340f2;
        if (ellipse.f67920h == null) {
            ellipse.f67920h = new SVG.Box(f3, f4, fM60339e2 * 2.0f, 2.0f * fM60340f2);
        }
        float f7 = fM60339e2 * 0.5522848f;
        float f8 = 0.5522848f * fM60340f2;
        Path path = new Path();
        path.moveTo(fM60339e, f4);
        float f9 = fM60339e + f7;
        float f10 = fM60340f - f8;
        path.cubicTo(f9, f4, f5, f10, f5, fM60340f);
        float f11 = f8 + fM60340f;
        path.cubicTo(f5, f11, f9, f6, fM60339e, f6);
        float f12 = fM60339e - f7;
        path.cubicTo(f12, f6, f3, f11, f3, fM60340f);
        path.cubicTo(f3, f10, f12, f4, fM60339e, f4);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static void m60413Z0(String str, Object... objArr) {
        Log.w("SVGAndroidRenderer", String.format(str, objArr));
    }

    /* JADX INFO: renamed from: a0 */
    private Path m60415a0(SVG.Line line) {
        SVG.Length length = line.f67790o;
        float fM60339e = length == null ? 0.0f : length.m60339e(this);
        SVG.Length length2 = line.f67791p;
        float fM60340f = length2 == null ? 0.0f : length2.m60340f(this);
        SVG.Length length3 = line.f67792q;
        float fM60339e2 = length3 == null ? 0.0f : length3.m60339e(this);
        SVG.Length length4 = line.f67793r;
        float fM60340f2 = length4 != null ? length4.m60340f(this) : 0.0f;
        if (line.f67920h == null) {
            line.f67920h = new SVG.Box(Math.min(fM60339e, fM60339e2), Math.min(fM60340f, fM60340f2), Math.abs(fM60339e2 - fM60339e), Math.abs(fM60340f2 - fM60340f));
        }
        Path path = new Path();
        path.moveTo(fM60339e, fM60340f);
        path.lineTo(fM60339e2, fM60340f2);
        return path;
    }

    /* JADX INFO: renamed from: b0 */
    private Path m60417b0(SVG.PolyLine polyLine) {
        Path path = new Path();
        float[] fArr = polyLine.f67822o;
        path.moveTo(fArr[0], fArr[1]);
        int i3 = 2;
        while (true) {
            float[] fArr2 = polyLine.f67822o;
            if (i3 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i3], fArr2[i3 + 1]);
            i3 += 2;
        }
        if (polyLine instanceof SVG.Polygon) {
            path.close();
        }
        if (polyLine.f67920h == null) {
            polyLine.f67920h = m60438m(path);
        }
        return path;
    }

    /* JADX INFO: renamed from: c0 */
    private Path m60419c0(SVG.Rect rect) {
        float fM60339e;
        float fM60340f;
        Path path;
        SVG.Length length = rect.f67827s;
        if (length == null && rect.f67828t == null) {
            fM60339e = 0.0f;
            fM60340f = 0.0f;
        } else {
            if (length == null) {
                fM60339e = rect.f67828t.m60340f(this);
            } else if (rect.f67828t == null) {
                fM60339e = length.m60339e(this);
            } else {
                fM60339e = length.m60339e(this);
                fM60340f = rect.f67828t.m60340f(this);
            }
            fM60340f = fM60339e;
        }
        float fMin = Math.min(fM60339e, rect.f67825q.m60339e(this) / 2.0f);
        float fMin2 = Math.min(fM60340f, rect.f67826r.m60340f(this) / 2.0f);
        SVG.Length length2 = rect.f67823o;
        float fM60339e2 = length2 != null ? length2.m60339e(this) : 0.0f;
        SVG.Length length3 = rect.f67824p;
        float fM60340f2 = length3 != null ? length3.m60340f(this) : 0.0f;
        float fM60339e3 = rect.f67825q.m60339e(this);
        float fM60340f3 = rect.f67826r.m60340f(this);
        if (rect.f67920h == null) {
            rect.f67920h = new SVG.Box(fM60339e2, fM60340f2, fM60339e3, fM60340f3);
        }
        float f3 = fM60339e2 + fM60339e3;
        float f4 = fM60340f2 + fM60340f3;
        Path path2 = new Path();
        if (fMin == 0.0f || fMin2 == 0.0f) {
            path = path2;
            path.moveTo(fM60339e2, fM60340f2);
            path.lineTo(f3, fM60340f2);
            path.lineTo(f3, f4);
            path.lineTo(fM60339e2, f4);
            path.lineTo(fM60339e2, fM60340f2);
        } else {
            float f5 = fMin * 0.5522848f;
            float f6 = 0.5522848f * fMin2;
            float f7 = fM60340f2 + fMin2;
            path2.moveTo(fM60339e2, f7);
            float f8 = f7 - f6;
            float f9 = fM60339e2 + fMin;
            float f10 = f9 - f5;
            path2.cubicTo(fM60339e2, f8, f10, fM60340f2, f9, fM60340f2);
            float f11 = f3 - fMin;
            path2.lineTo(f11, fM60340f2);
            float f12 = f11 + f5;
            path2.cubicTo(f12, fM60340f2, f3, f8, f3, f7);
            float f13 = f4 - fMin2;
            path2.lineTo(f3, f13);
            float f14 = f13 + f6;
            path = path2;
            path2.cubicTo(f3, f14, f12, f4, f11, f4);
            path.lineTo(f9, f4);
            path.cubicTo(f10, f4, fM60339e2, f14, fM60339e2, f13);
            path.lineTo(fM60339e2, f7);
        }
        path.close();
        return path;
    }

    /* JADX INFO: renamed from: d0 */
    private Path m60421d0(SVG.Text text) {
        List list = text.f67946o;
        float fM60340f = 0.0f;
        float fM60339e = (list == null || list.size() == 0) ? 0.0f : ((SVG.Length) text.f67946o.get(0)).m60339e(this);
        List list2 = text.f67947p;
        float fM60340f2 = (list2 == null || list2.size() == 0) ? 0.0f : ((SVG.Length) text.f67947p.get(0)).m60340f(this);
        List list3 = text.f67948q;
        float fM60339e2 = (list3 == null || list3.size() == 0) ? 0.0f : ((SVG.Length) text.f67948q.get(0)).m60339e(this);
        List list4 = text.f67949r;
        if (list4 != null && list4.size() != 0) {
            fM60340f = ((SVG.Length) text.f67949r.get(0)).m60340f(this);
        }
        if (this.f67971d.f68007a.f67865w != SVG.Style.TextAnchor.Start) {
            float fM60440n = m60440n(text);
            if (this.f67971d.f68007a.f67865w == SVG.Style.TextAnchor.Middle) {
                fM60440n /= 2.0f;
            }
            fM60339e -= fM60440n;
        }
        if (text.f67920h == null) {
            TextBoundsCalculator textBoundsCalculator = new TextBoundsCalculator(fM60339e, fM60340f2);
            m60375E(text, textBoundsCalculator);
            RectF rectF = textBoundsCalculator.f68018d;
            text.f67920h = new SVG.Box(rectF.left, rectF.top, rectF.width(), textBoundsCalculator.f68018d.height());
        }
        Path path = new Path();
        m60375E(text, new PlainTextToPath(fM60339e + fM60339e2, fM60340f2 + fM60340f, path));
        return path;
    }

    /* JADX INFO: renamed from: e0 */
    private void m60423e0(boolean z2, SVG.Box box, SVG.SvgRadialGradient svgRadialGradient) {
        float f3;
        float fM60338d;
        float f4;
        String str = svgRadialGradient.f67775l;
        if (str != null) {
            m60380H(svgRadialGradient, str);
        }
        Boolean bool = svgRadialGradient.f67772i;
        int i3 = 0;
        boolean z3 = bool != null && bool.booleanValue();
        RendererState rendererState = this.f67971d;
        Paint paint = z2 ? rendererState.f68010d : rendererState.f68011e;
        if (z3) {
            SVG.Length length = new SVG.Length(50.0f, SVG.Unit.percent);
            SVG.Length length2 = svgRadialGradient.f67933m;
            float fM60339e = length2 != null ? length2.m60339e(this) : length.m60339e(this);
            SVG.Length length3 = svgRadialGradient.f67934n;
            float fM60340f = length3 != null ? length3.m60340f(this) : length.m60340f(this);
            SVG.Length length4 = svgRadialGradient.f67935o;
            fM60338d = length4 != null ? length4.m60337c(this) : length.m60337c(this);
            f3 = fM60339e;
            f4 = fM60340f;
        } else {
            SVG.Length length5 = svgRadialGradient.f67933m;
            float fM60338d2 = length5 != null ? length5.m60338d(this, 1.0f) : 0.5f;
            SVG.Length length6 = svgRadialGradient.f67934n;
            float fM60338d3 = length6 != null ? length6.m60338d(this, 1.0f) : 0.5f;
            SVG.Length length7 = svgRadialGradient.f67935o;
            f3 = fM60338d2;
            fM60338d = length7 != null ? length7.m60338d(this, 1.0f) : 0.5f;
            f4 = fM60338d3;
        }
        m60400S0();
        this.f67971d = m60390M(svgRadialGradient);
        Matrix matrix = new Matrix();
        if (!z3) {
            matrix.preTranslate(box.f67751a, box.f67752b);
            matrix.preScale(box.f67753c, box.f67754d);
        }
        Matrix matrix2 = svgRadialGradient.f67773j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = svgRadialGradient.f67771h.size();
        if (size == 0) {
            m60399R0();
            if (z2) {
                this.f67971d.f68008b = false;
                return;
            } else {
                this.f67971d.f68009c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it = svgRadialGradient.f67771h.iterator();
        float f5 = -1.0f;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SVG.Stop stop = (SVG.Stop) ((SVG.SvgObject) it.next());
            Float f6 = stop.f67829h;
            float fFloatValue = f6 != null ? f6.floatValue() : 0.0f;
            if (i3 == 0 || fFloatValue >= f5) {
                fArr[i3] = fFloatValue;
                f5 = fFloatValue;
            } else {
                fArr[i3] = f5;
            }
            m60400S0();
            m60407W0(this.f67971d, stop);
            SVG.Style style = this.f67971d.f68007a;
            SVG.Colour colour = (SVG.Colour) style.f67834E;
            if (colour == null) {
                colour = SVG.Colour.f67763c;
            }
            iArr[i3] = m60460x(colour.f67765b, style.f67835F.floatValue());
            i3++;
            m60399R0();
        }
        if (fM60338d == 0.0f || size == 1) {
            m60399R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        SVG.GradientSpread gradientSpread = svgRadialGradient.f67774k;
        if (gradientSpread != null) {
            if (gradientSpread == SVG.GradientSpread.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (gradientSpread == SVG.GradientSpread.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        m60399R0();
        RadialGradient radialGradient = new RadialGradient(f3, f4, fM60338d, iArr, fArr, tileMode2);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(m60458w(this.f67971d.f68007a.f67848f.floatValue()));
    }

    /* JADX INFO: renamed from: f0 */
    private SVG.Box m60425f0(SVG.Length length, SVG.Length length2, SVG.Length length3, SVG.Length length4) {
        float fM60339e = length != null ? length.m60339e(this) : 0.0f;
        float fM60340f = length2 != null ? length2.m60340f(this) : 0.0f;
        SVG.Box boxM60469S = m60469S();
        return new SVG.Box(fM60339e, fM60340f, length3 != null ? length3.m60339e(this) : boxM60469S.f67753c, length4 != null ? length4.m60340f(this) : boxM60469S.f67754d);
    }

    /* JADX INFO: renamed from: g0 */
    private Path m60427g0(SVG.SvgElement svgElement, boolean z2) {
        Path pathM60421d0;
        Path pathM60432j;
        this.f67972e.push(this.f67971d);
        RendererState rendererState = new RendererState(this.f67971d);
        this.f67971d = rendererState;
        m60407W0(rendererState, svgElement);
        if (!m60367A() || !m60411Y0()) {
            this.f67971d = (RendererState) this.f67972e.pop();
            return null;
        }
        if (svgElement instanceof SVG.Use) {
            if (!z2) {
                m60377F("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            SVG.Use use = (SVG.Use) svgElement;
            SVG.SvgObject svgObjectM60320v = svgElement.f67930a.m60320v(use.f67962p);
            if (svgObjectM60320v == null) {
                m60377F("Use reference '%s' not found", use.f67962p);
                this.f67971d = (RendererState) this.f67972e.pop();
                return null;
            }
            if (!(svgObjectM60320v instanceof SVG.SvgElement)) {
                this.f67971d = (RendererState) this.f67972e.pop();
                return null;
            }
            pathM60421d0 = m60427g0((SVG.SvgElement) svgObjectM60320v, false);
            if (pathM60421d0 == null) {
                return null;
            }
            if (use.f67920h == null) {
                use.f67920h = m60438m(pathM60421d0);
            }
            Matrix matrix = use.f67781o;
            if (matrix != null) {
                pathM60421d0.transform(matrix);
            }
        } else if (svgElement instanceof SVG.GraphicsElement) {
            SVG.GraphicsElement graphicsElement = (SVG.GraphicsElement) svgElement;
            if (svgElement instanceof SVG.Path) {
                pathM60421d0 = new PathConverter(((SVG.Path) svgElement).f67808o).m60474f();
                if (svgElement.f67920h == null) {
                    svgElement.f67920h = m60438m(pathM60421d0);
                }
            } else if (svgElement instanceof SVG.Rect) {
                pathM60421d0 = m60419c0((SVG.Rect) svgElement);
            } else if (svgElement instanceof SVG.Circle) {
                pathM60421d0 = m60410Y((SVG.Circle) svgElement);
            } else if (svgElement instanceof SVG.Ellipse) {
                pathM60421d0 = m60412Z((SVG.Ellipse) svgElement);
            } else {
                pathM60421d0 = svgElement instanceof SVG.PolyLine ? m60417b0((SVG.PolyLine) svgElement) : null;
            }
            if (pathM60421d0 == null) {
                return null;
            }
            if (graphicsElement.f67920h == null) {
                graphicsElement.f67920h = m60438m(pathM60421d0);
            }
            Matrix matrix2 = graphicsElement.f67780n;
            if (matrix2 != null) {
                pathM60421d0.transform(matrix2);
            }
            pathM60421d0.setFillType(m60396P());
        } else {
            if (!(svgElement instanceof SVG.Text)) {
                m60377F("Invalid %s element found in clipPath definition", svgElement.mo60330n());
                return null;
            }
            SVG.Text text = (SVG.Text) svgElement;
            pathM60421d0 = m60421d0(text);
            if (pathM60421d0 == null) {
                return null;
            }
            Matrix matrix3 = text.f67942s;
            if (matrix3 != null) {
                pathM60421d0.transform(matrix3);
            }
            pathM60421d0.setFillType(m60396P());
        }
        if (this.f67971d.f68007a.f67836G != null && (pathM60432j = m60432j(svgElement, svgElement.f67920h)) != null) {
            pathM60421d0.op(pathM60432j, Path.Op.INTERSECT);
        }
        this.f67971d = (RendererState) this.f67972e.pop();
        return pathM60421d0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static void m60428h(float f3, float f4, float f5, float f6, float f7, boolean z2, boolean z3, float f8, float f9, SVG.PathInterface pathInterface) {
        if (f3 == f8 && f4 == f9) {
            return;
        }
        if (f5 == 0.0f || f6 == 0.0f) {
            pathInterface.mo60346b(f8, f9);
            return;
        }
        float fAbs = Math.abs(f5);
        float fAbs2 = Math.abs(f6);
        double radians = Math.toRadians(((double) f7) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d3 = ((double) (f3 - f8)) / 2.0d;
        double d4 = ((double) (f4 - f9)) / 2.0d;
        double d5 = (dCos * d3) + (dSin * d4);
        double d6 = ((-dSin) * d3) + (d4 * dCos);
        double d7 = fAbs * fAbs;
        double d8 = fAbs2 * fAbs2;
        double d9 = d5 * d5;
        double d10 = d6 * d6;
        double d11 = (d9 / d7) + (d10 / d8);
        if (d11 > 0.99999d) {
            double dSqrt = Math.sqrt(d11) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d7 = fAbs * fAbs;
            d8 = fAbs2 * fAbs2;
        }
        double d12 = z2 == z3 ? -1.0d : 1.0d;
        double d13 = d7 * d8;
        double d14 = d7 * d10;
        double d15 = d8 * d9;
        double d16 = ((d13 - d14) - d15) / (d14 + d15);
        if (d16 < 0.0d) {
            d16 = 0.0d;
        }
        double dSqrt2 = d12 * Math.sqrt(d16);
        double d17 = fAbs;
        double d18 = fAbs2;
        double d19 = ((d17 * d6) / d18) * dSqrt2;
        float f10 = fAbs;
        float f11 = fAbs2;
        double d20 = dSqrt2 * (-((d18 * d5) / d17));
        double d21 = (((double) (f3 + f8)) / 2.0d) + ((dCos * d19) - (dSin * d20));
        double d22 = (((double) (f4 + f9)) / 2.0d) + (dSin * d19) + (dCos * d20);
        double d23 = (d5 - d19) / d17;
        double d24 = (d6 - d20) / d18;
        double d25 = ((-d5) - d19) / d17;
        double d26 = ((-d6) - d20) / d18;
        double d27 = (d23 * d23) + (d24 * d24);
        double dAcos = (d24 < 0.0d ? -1.0d : 1.0d) * Math.acos(d23 / Math.sqrt(d27));
        double dM60456v = ((d23 * d26) - (d24 * d25) < 0.0d ? -1.0d : 1.0d) * m60456v(((d23 * d25) + (d24 * d26)) / Math.sqrt(d27 * ((d25 * d25) + (d26 * d26))));
        if (!z3 && dM60456v > 0.0d) {
            dM60456v -= 6.283185307179586d;
        } else if (z3 && dM60456v < 0.0d) {
            dM60456v += 6.283185307179586d;
        }
        float[] fArrM60430i = m60430i(dAcos % 6.283185307179586d, dM60456v % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(f10, f11);
        matrix.postRotate(f7);
        matrix.postTranslate((float) d21, (float) d22);
        matrix.mapPoints(fArrM60430i);
        fArrM60430i[fArrM60430i.length - 2] = f8;
        fArrM60430i[fArrM60430i.length - 1] = f9;
        for (int i3 = 0; i3 < fArrM60430i.length; i3 += 6) {
            pathInterface.mo60347c(fArrM60430i[i3], fArrM60430i[i3 + 1], fArrM60430i[i3 + 2], fArrM60430i[i3 + 3], fArrM60430i[i3 + 4], fArrM60430i[i3 + 5]);
        }
    }

    /* JADX INFO: renamed from: h0 */
    private void m60429h0() {
        this.f67973f.pop();
        this.f67974g.pop();
    }

    /* JADX INFO: renamed from: i */
    private static float[] m60430i(double d3, double d4) {
        int iCeil = (int) Math.ceil((Math.abs(d4) * 2.0d) / 3.141592653589793d);
        double d5 = d4 / ((double) iCeil);
        double d6 = d5 / 2.0d;
        double dSin = (Math.sin(d6) * 1.3333333333333333d) / (Math.cos(d6) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i3 = 0;
        int i4 = 0;
        while (i3 < iCeil) {
            double d7 = d3 + (((double) i3) * d5);
            double dCos = Math.cos(d7);
            double dSin2 = Math.sin(d7);
            double d8 = d5;
            fArr[i4] = (float) (dCos - (dSin * dSin2));
            fArr[i4 + 1] = (float) (dSin2 + (dCos * dSin));
            double d9 = d7 + d8;
            double dCos2 = Math.cos(d9);
            double dSin3 = Math.sin(d9);
            fArr[i4 + 2] = (float) ((dSin * dSin3) + dCos2);
            fArr[i4 + 3] = (float) (dSin3 - (dSin * dCos2));
            int i5 = i4 + 5;
            fArr[i4 + 4] = (float) dCos2;
            i4 += 6;
            fArr[i5] = (float) dSin3;
            i3++;
            d5 = d8;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: i0 */
    private void m60431i0(SVG.SvgContainer svgContainer) {
        this.f67973f.push(svgContainer);
        this.f67974g.push(this.f67968a.getMatrix());
    }

    /* JADX INFO: renamed from: j */
    private Path m60432j(SVG.SvgElement svgElement, SVG.Box box) {
        Path pathM60427g0;
        SVG.SvgObject svgObjectM60320v = svgElement.f67930a.m60320v(this.f67971d.f68007a.f67836G);
        if (svgObjectM60320v == null) {
            m60377F("ClipPath reference '%s' not found", this.f67971d.f68007a.f67836G);
            return null;
        }
        SVG.ClipPath clipPath = (SVG.ClipPath) svgObjectM60320v;
        this.f67972e.push(this.f67971d);
        this.f67971d = m60390M(clipPath);
        Boolean bool = clipPath.f67762p;
        boolean z2 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z2) {
            matrix.preTranslate(box.f67751a, box.f67752b);
            matrix.preScale(box.f67753c, box.f67754d);
        }
        Matrix matrix2 = clipPath.f67781o;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (SVG.SvgObject svgObject : clipPath.f67909i) {
            if ((svgObject instanceof SVG.SvgElement) && (pathM60427g0 = m60427g0((SVG.SvgElement) svgObject, true)) != null) {
                path.op(pathM60427g0, Path.Op.UNION);
            }
        }
        if (this.f67971d.f68007a.f67836G != null) {
            if (clipPath.f67920h == null) {
                clipPath.f67920h = m60438m(path);
            }
            Path pathM60432j = m60432j(clipPath, clipPath.f67920h);
            if (pathM60432j != null) {
                path.op(pathM60432j, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f67971d = (RendererState) this.f67972e.pop();
        return path;
    }

    /* JADX INFO: renamed from: j0 */
    private void m60433j0(SVG.SvgElement svgElement) {
        m60435k0(svgElement, svgElement.f67920h);
    }

    /* JADX INFO: renamed from: k */
    private List m60434k(SVG.Line line) {
        SVG.Length length = line.f67790o;
        float fM60339e = length != null ? length.m60339e(this) : 0.0f;
        SVG.Length length2 = line.f67791p;
        float fM60340f = length2 != null ? length2.m60340f(this) : 0.0f;
        SVG.Length length3 = line.f67792q;
        float fM60339e2 = length3 != null ? length3.m60339e(this) : 0.0f;
        SVG.Length length4 = line.f67793r;
        float fM60340f2 = length4 != null ? length4.m60340f(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f3 = fM60339e2 - fM60339e;
        float f4 = fM60340f2 - fM60340f;
        arrayList.add(new MarkerVector(fM60339e, fM60340f, f3, f4));
        arrayList.add(new MarkerVector(fM60339e2, fM60340f2, f3, f4));
        return arrayList;
    }

    /* JADX INFO: renamed from: k0 */
    private void m60435k0(SVG.SvgElement svgElement, SVG.Box box) {
        if (this.f67971d.f68007a.f67838I != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            this.f67968a.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.f67968a.saveLayer(null, paint2, 31);
            SVG.Mask mask = (SVG.Mask) this.f67970c.m60320v(this.f67971d.f68007a.f67838I);
            m60385J0(mask, svgElement, box);
            this.f67968a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            this.f67968a.saveLayer(null, paint3, 31);
            m60385J0(mask, svgElement, box);
            this.f67968a.restore();
            this.f67968a.restore();
        }
        m60399R0();
    }

    /* JADX INFO: renamed from: l */
    private List m60436l(SVG.PolyLine polyLine) {
        int length = polyLine.f67822o.length;
        int i3 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = polyLine.f67822o;
        MarkerVector markerVector = new MarkerVector(fArr[0], fArr[1], 0.0f, 0.0f);
        float f3 = 0.0f;
        float f4 = 0.0f;
        while (i3 < length) {
            float[] fArr2 = polyLine.f67822o;
            float f5 = fArr2[i3];
            float f6 = fArr2[i3 + 1];
            markerVector.m60472a(f5, f6);
            arrayList.add(markerVector);
            i3 += 2;
            markerVector = new MarkerVector(f5, f6, f5 - markerVector.f67988a, f6 - markerVector.f67989b);
            f4 = f6;
            f3 = f5;
        }
        if (polyLine instanceof SVG.Polygon) {
            float[] fArr3 = polyLine.f67822o;
            float f7 = fArr3[0];
            if (f3 != f7) {
                float f8 = fArr3[1];
                if (f4 != f8) {
                    markerVector.m60472a(f7, f8);
                    arrayList.add(markerVector);
                    MarkerVector markerVector2 = new MarkerVector(f7, f8, f7 - markerVector.f67988a, f8 - markerVector.f67989b);
                    markerVector2.m60473b((MarkerVector) arrayList.get(0));
                    arrayList.add(markerVector2);
                    arrayList.set(0, markerVector2);
                }
            }
        } else {
            arrayList.add(markerVector);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l0 */
    private void m60437l0(SVG.SvgObject svgObject, TextProcessor textProcessor) {
        float f3;
        float fM60340f;
        float fM60339e;
        SVG.Style.TextAnchor textAnchorM60394O;
        if (textProcessor.mo60476a((SVG.TextContainer) svgObject)) {
            if (svgObject instanceof SVG.TextPath) {
                m60400S0();
                m60389L0((SVG.TextPath) svgObject);
                m60399R0();
                return;
            }
            if (!(svgObject instanceof SVG.TSpan)) {
                if (svgObject instanceof SVG.TRef) {
                    m60400S0();
                    SVG.TRef tRef = (SVG.TRef) svgObject;
                    m60407W0(this.f67971d, tRef);
                    if (m60367A()) {
                        m60448r((SVG.SvgElement) tRef.mo60363d());
                        SVG.SvgObject svgObjectM60320v = svgObject.f67930a.m60320v(tRef.f67939o);
                        if (svgObjectM60320v == null || !(svgObjectM60320v instanceof SVG.TextContainer)) {
                            m60377F("Tref reference '%s' not found", tRef.f67939o);
                        } else {
                            StringBuilder sb = new StringBuilder();
                            m60379G((SVG.TextContainer) svgObjectM60320v, sb);
                            if (sb.length() > 0) {
                                textProcessor.mo60475b(sb.toString());
                            }
                        }
                    }
                    m60399R0();
                    return;
                }
                return;
            }
            m60462y("TSpan render", new Object[0]);
            m60400S0();
            SVG.TSpan tSpan = (SVG.TSpan) svgObject;
            m60407W0(this.f67971d, tSpan);
            if (m60367A()) {
                List list = tSpan.f67946o;
                boolean z2 = list != null && list.size() > 0;
                boolean z3 = textProcessor instanceof PlainTextDrawer;
                float fM60340f2 = 0.0f;
                if (z3) {
                    float fM60339e2 = !z2 ? ((PlainTextDrawer) textProcessor).f68000b : ((SVG.Length) tSpan.f67946o.get(0)).m60339e(this);
                    List list2 = tSpan.f67947p;
                    fM60340f = (list2 == null || list2.size() == 0) ? ((PlainTextDrawer) textProcessor).f68001c : ((SVG.Length) tSpan.f67947p.get(0)).m60340f(this);
                    List list3 = tSpan.f67948q;
                    fM60339e = (list3 == null || list3.size() == 0) ? 0.0f : ((SVG.Length) tSpan.f67948q.get(0)).m60339e(this);
                    List list4 = tSpan.f67949r;
                    if (list4 != null && list4.size() != 0) {
                        fM60340f2 = ((SVG.Length) tSpan.f67949r.get(0)).m60340f(this);
                    }
                    f3 = fM60340f2;
                    fM60340f2 = fM60339e2;
                } else {
                    f3 = 0.0f;
                    fM60340f = 0.0f;
                    fM60339e = 0.0f;
                }
                if (z2 && (textAnchorM60394O = m60394O()) != SVG.Style.TextAnchor.Start) {
                    float fM60440n = m60440n(tSpan);
                    if (textAnchorM60394O == SVG.Style.TextAnchor.Middle) {
                        fM60440n /= 2.0f;
                    }
                    fM60340f2 -= fM60440n;
                }
                m60448r((SVG.SvgElement) tSpan.mo60363d());
                if (z3) {
                    PlainTextDrawer plainTextDrawer = (PlainTextDrawer) textProcessor;
                    plainTextDrawer.f68000b = fM60340f2 + fM60339e;
                    plainTextDrawer.f68001c = fM60340f + f3;
                }
                boolean zM60439m0 = m60439m0();
                m60375E(tSpan, textProcessor);
                if (zM60439m0) {
                    m60433j0(tSpan);
                }
            }
            m60399R0();
        }
    }

    /* JADX INFO: renamed from: m */
    private SVG.Box m60438m(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new SVG.Box(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    /* JADX INFO: renamed from: m0 */
    private boolean m60439m0() {
        SVG.SvgObject svgObjectM60320v;
        if (!m60391M0()) {
            return false;
        }
        this.f67968a.saveLayerAlpha(null, m60458w(this.f67971d.f68007a.f67857o.floatValue()), 31);
        this.f67972e.push(this.f67971d);
        RendererState rendererState = new RendererState(this.f67971d);
        this.f67971d = rendererState;
        String str = rendererState.f68007a.f67838I;
        if (str != null && ((svgObjectM60320v = this.f67970c.m60320v(str)) == null || !(svgObjectM60320v instanceof SVG.Mask))) {
            m60377F("Mask reference '%s' not found", this.f67971d.f68007a.f67838I);
            this.f67971d.f68007a.f67838I = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    private float m60440n(SVG.TextContainer textContainer) {
        TextWidthCalculator textWidthCalculator = new TextWidthCalculator(this, null);
        m60375E(textContainer, textWidthCalculator);
        return textWidthCalculator.f68021b;
    }

    /* JADX INFO: renamed from: n0 */
    private MarkerVector m60441n0(MarkerVector markerVector, MarkerVector markerVector2, MarkerVector markerVector3) {
        float fM60373D = m60373D(markerVector2.f67990c, markerVector2.f67991d, markerVector2.f67988a - markerVector.f67988a, markerVector2.f67989b - markerVector.f67989b);
        if (fM60373D == 0.0f) {
            fM60373D = m60373D(markerVector2.f67990c, markerVector2.f67991d, markerVector3.f67988a - markerVector2.f67988a, markerVector3.f67989b - markerVector2.f67989b);
        }
        if (fM60373D > 0.0f) {
            return markerVector2;
        }
        if (fM60373D == 0.0f && (markerVector2.f67990c > 0.0f || markerVector2.f67991d >= 0.0f)) {
            return markerVector2;
        }
        markerVector2.f67990c = -markerVector2.f67990c;
        markerVector2.f67991d = -markerVector2.f67991d;
        return markerVector2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r12 != 8) goto L37;
     */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Matrix m60442o(SVG.Box box, SVG.Box box2, PreserveAspectRatio preserveAspectRatio) {
        int i3;
        float f3;
        float f4;
        Matrix matrix = new Matrix();
        if (preserveAspectRatio != null && preserveAspectRatio.m60287a() != null) {
            float f5 = box.f67753c / box2.f67753c;
            float f6 = box.f67754d / box2.f67754d;
            float f7 = -box2.f67751a;
            float f8 = -box2.f67752b;
            if (preserveAspectRatio.equals(PreserveAspectRatio.f67711d)) {
                matrix.preTranslate(box.f67751a, box.f67752b);
                matrix.preScale(f5, f6);
                matrix.preTranslate(f7, f8);
                return matrix;
            }
            float fMax = preserveAspectRatio.m60288b() == PreserveAspectRatio.Scale.slice ? Math.max(f5, f6) : Math.min(f5, f6);
            float f9 = box.f67753c / fMax;
            float f10 = box.f67754d / fMax;
            int[] iArr = C70001.f67976a;
            switch (iArr[preserveAspectRatio.m60287a().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    f4 = (box2.f67753c - f9) / 2.0f;
                    break;
                case 4:
                case 5:
                case 6:
                    f4 = box2.f67753c - f9;
                    break;
                default:
                    i3 = iArr[preserveAspectRatio.m60287a().ordinal()];
                    if (i3 == 2) {
                        f3 = (box2.f67754d - f10) / 2.0f;
                        f8 -= f3;
                    } else {
                        if (i3 != 3) {
                            if (i3 != 5) {
                                if (i3 != 6) {
                                    if (i3 != 7) {
                                    }
                                }
                            }
                            f3 = (box2.f67754d - f10) / 2.0f;
                            f8 -= f3;
                        }
                        f3 = box2.f67754d - f10;
                        f8 -= f3;
                    }
                    matrix.preTranslate(box.f67751a, box.f67752b);
                    matrix.preScale(fMax, fMax);
                    matrix.preTranslate(f7, f8);
                    break;
            }
            f7 -= f4;
            i3 = iArr[preserveAspectRatio.m60287a().ordinal()];
            if (i3 == 2) {
                f3 = (box2.f67754d - f10) / 2.0f;
                f8 -= f3;
            } else {
                if (i3 != 3) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            if (i3 != 7) {
                            }
                        }
                    }
                    f3 = (box2.f67754d - f10) / 2.0f;
                    f8 -= f3;
                }
                f3 = box2.f67754d - f10;
                f8 -= f3;
            }
            matrix.preTranslate(box.f67751a, box.f67752b);
            matrix.preScale(fMax, fMax);
            matrix.preTranslate(f7, f8);
        }
        return matrix;
    }

    /* JADX INFO: renamed from: o0 */
    private void m60443o0(SVG.Circle circle) {
        m60462y("Circle render", new Object[0]);
        SVG.Length length = circle.f67761q;
        if (length == null || length.m60342i()) {
            return;
        }
        m60407W0(this.f67971d, circle);
        if (m60367A() && m60411Y0()) {
            Matrix matrix = circle.f67780n;
            if (matrix != null) {
                this.f67968a.concat(matrix);
            }
            Path pathM60410Y = m60410Y(circle);
            m60403U0(circle);
            m60448r(circle);
            m60444p(circle);
            boolean zM60439m0 = m60439m0();
            if (this.f67971d.f68008b) {
                m60369B(circle, pathM60410Y);
            }
            if (this.f67971d.f68009c) {
                m60371C(pathM60410Y);
            }
            if (zM60439m0) {
                m60433j0(circle);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private void m60444p(SVG.SvgElement svgElement) {
        m60446q(svgElement, svgElement.f67920h);
    }

    /* JADX INFO: renamed from: p0 */
    private void m60445p0(SVG.Ellipse ellipse) {
        m60462y("Ellipse render", new Object[0]);
        SVG.Length length = ellipse.f67769q;
        if (length == null || ellipse.f67770r == null || length.m60342i() || ellipse.f67770r.m60342i()) {
            return;
        }
        m60407W0(this.f67971d, ellipse);
        if (m60367A() && m60411Y0()) {
            Matrix matrix = ellipse.f67780n;
            if (matrix != null) {
                this.f67968a.concat(matrix);
            }
            Path pathM60412Z = m60412Z(ellipse);
            m60403U0(ellipse);
            m60448r(ellipse);
            m60444p(ellipse);
            boolean zM60439m0 = m60439m0();
            if (this.f67971d.f68008b) {
                m60369B(ellipse, pathM60412Z);
            }
            if (this.f67971d.f68009c) {
                m60371C(pathM60412Z);
            }
            if (zM60439m0) {
                m60433j0(ellipse);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m60446q(SVG.SvgElement svgElement, SVG.Box box) {
        Path pathM60432j;
        if (this.f67971d.f68007a.f67836G == null || (pathM60432j = m60432j(svgElement, box)) == null) {
            return;
        }
        this.f67968a.clipPath(pathM60432j);
    }

    /* JADX INFO: renamed from: q0 */
    private void m60447q0(SVG.Group group) {
        m60462y("Group render", new Object[0]);
        m60407W0(this.f67971d, group);
        if (m60367A()) {
            Matrix matrix = group.f67781o;
            if (matrix != null) {
                this.f67968a.concat(matrix);
            }
            m60444p(group);
            boolean zM60439m0 = m60439m0();
            m60378F0(group, true);
            if (zM60439m0) {
                m60433j0(group);
            }
            m60403U0(group);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m60448r(SVG.SvgElement svgElement) {
        SVG.SvgPaint svgPaint = this.f67971d.f68007a.f67846c;
        if (svgPaint instanceof SVG.PaintReference) {
            m60464z(true, svgElement.f67920h, (SVG.PaintReference) svgPaint);
        }
        SVG.SvgPaint svgPaint2 = this.f67971d.f68007a.f67849g;
        if (svgPaint2 instanceof SVG.PaintReference) {
            m60464z(false, svgElement.f67920h, (SVG.PaintReference) svgPaint2);
        }
    }

    /* JADX INFO: renamed from: r0 */
    private void m60449r0(SVG.Image image) {
        SVG.Length length;
        String str;
        m60462y("Image render", new Object[0]);
        SVG.Length length2 = image.f67785s;
        if (length2 == null || length2.m60342i() || (length = image.f67786t) == null || length.m60342i() || (str = image.f67782p) == null) {
            return;
        }
        PreserveAspectRatio preserveAspectRatio = image.f67932o;
        if (preserveAspectRatio == null) {
            preserveAspectRatio = PreserveAspectRatio.f67712e;
        }
        Bitmap bitmapM60450s = m60450s(str);
        if (bitmapM60450s == null) {
            SVGExternalFileResolver sVGExternalFileResolverM60300k = SVG.m60300k();
            if (sVGExternalFileResolverM60300k == null) {
                return;
            } else {
                bitmapM60450s = sVGExternalFileResolverM60300k.mo60480d(image.f67782p);
            }
        }
        if (bitmapM60450s == null) {
            m60377F("Could not locate image '%s'", image.f67782p);
            return;
        }
        SVG.Box box = new SVG.Box(0.0f, 0.0f, bitmapM60450s.getWidth(), bitmapM60450s.getHeight());
        m60407W0(this.f67971d, image);
        if (m60367A() && m60411Y0()) {
            Matrix matrix = image.f67787u;
            if (matrix != null) {
                this.f67968a.concat(matrix);
            }
            SVG.Length length3 = image.f67783q;
            float fM60339e = length3 != null ? length3.m60339e(this) : 0.0f;
            SVG.Length length4 = image.f67784r;
            this.f67971d.f68012f = new SVG.Box(fM60339e, length4 != null ? length4.m60340f(this) : 0.0f, image.f67785s.m60339e(this), image.f67786t.m60339e(this));
            if (!this.f67971d.f68007a.f67866x.booleanValue()) {
                SVG.Box box2 = this.f67971d.f68012f;
                m60395O0(box2.f67751a, box2.f67752b, box2.f67753c, box2.f67754d);
            }
            image.f67920h = this.f67971d.f68012f;
            m60403U0(image);
            m60444p(image);
            boolean zM60439m0 = m60439m0();
            m60409X0();
            this.f67968a.save();
            this.f67968a.concat(m60442o(this.f67971d.f68012f, box, preserveAspectRatio));
            this.f67968a.drawBitmap(bitmapM60450s, 0.0f, 0.0f, new Paint(this.f67971d.f68007a.f67844O != SVG.Style.RenderQuality.optimizeSpeed ? 2 : 0));
            this.f67968a.restore();
            if (zM60439m0) {
                m60433j0(image);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private Bitmap m60450s(String str) {
        int iIndexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (iIndexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e3) {
            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m60451s0(SVG.Line line) {
        m60462y("Line render", new Object[0]);
        m60407W0(this.f67971d, line);
        if (m60367A() && m60411Y0() && this.f67971d.f68009c) {
            Matrix matrix = line.f67780n;
            if (matrix != null) {
                this.f67968a.concat(matrix);
            }
            Path pathM60415a0 = m60415a0(line);
            m60403U0(line);
            m60448r(line);
            m60444p(line);
            boolean zM60439m0 = m60439m0();
            m60371C(pathM60415a0);
            m60383I0(line);
            if (zM60439m0) {
                m60433j0(line);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX INFO: renamed from: t */
    private Typeface m60452t(String str, Integer num, SVG.Style.FontStyle fontStyle) {
        int i3;
        boolean z2 = fontStyle == SVG.Style.FontStyle.Italic;
        if (num.intValue() > 500) {
            i3 = z2 ? 3 : 1;
        } else {
            i3 = z2 ? 2 : 0;
        }
        str.hashCode();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i3);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i3);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i3);
            case "serif":
                return Typeface.create(Typeface.SERIF, i3);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i3);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: t0 */
    private void m60453t0(SVG.Path path) {
        m60462y("Path render", new Object[0]);
        if (path.f67808o == null) {
            return;
        }
        m60407W0(this.f67971d, path);
        if (m60367A() && m60411Y0()) {
            RendererState rendererState = this.f67971d;
            if (rendererState.f68009c || rendererState.f68008b) {
                Matrix matrix = path.f67780n;
                if (matrix != null) {
                    this.f67968a.concat(matrix);
                }
                Path pathM60474f = new PathConverter(path.f67808o).m60474f();
                if (path.f67920h == null) {
                    path.f67920h = m60438m(pathM60474f);
                }
                m60403U0(path);
                m60448r(path);
                m60444p(path);
                boolean zM60439m0 = m60439m0();
                if (this.f67971d.f68008b) {
                    pathM60474f.setFillType(m60402U());
                    m60369B(path, pathM60474f);
                }
                if (this.f67971d.f68009c) {
                    m60371C(pathM60474f);
                }
                m60383I0(path);
                if (zM60439m0) {
                    m60433j0(path);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private void m60454u(SVG.SvgObject svgObject) {
        Boolean bool;
        if ((svgObject instanceof SVG.SvgElementBase) && (bool = ((SVG.SvgElementBase) svgObject).f67922d) != null) {
            this.f67971d.f68014h = bool.booleanValue();
        }
    }

    /* JADX INFO: renamed from: u0 */
    private void m60455u0(SVG.PolyLine polyLine) {
        m60462y("PolyLine render", new Object[0]);
        m60407W0(this.f67971d, polyLine);
        if (m60367A() && m60411Y0()) {
            RendererState rendererState = this.f67971d;
            if (rendererState.f68009c || rendererState.f68008b) {
                Matrix matrix = polyLine.f67780n;
                if (matrix != null) {
                    this.f67968a.concat(matrix);
                }
                if (polyLine.f67822o.length < 2) {
                    return;
                }
                Path pathM60417b0 = m60417b0(polyLine);
                m60403U0(polyLine);
                pathM60417b0.setFillType(m60402U());
                m60448r(polyLine);
                m60444p(polyLine);
                boolean zM60439m0 = m60439m0();
                if (this.f67971d.f68008b) {
                    m60369B(polyLine, pathM60417b0);
                }
                if (this.f67971d.f68009c) {
                    m60371C(pathM60417b0);
                }
                m60383I0(polyLine);
                if (zM60439m0) {
                    m60433j0(polyLine);
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private static double m60456v(double d3) {
        if (d3 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d3 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d3);
    }

    /* JADX INFO: renamed from: v0 */
    private void m60457v0(SVG.Polygon polygon) {
        m60462y("Polygon render", new Object[0]);
        m60407W0(this.f67971d, polygon);
        if (m60367A() && m60411Y0()) {
            RendererState rendererState = this.f67971d;
            if (rendererState.f68009c || rendererState.f68008b) {
                Matrix matrix = polygon.f67780n;
                if (matrix != null) {
                    this.f67968a.concat(matrix);
                }
                if (polygon.f67822o.length < 2) {
                    return;
                }
                Path pathM60417b0 = m60417b0(polygon);
                m60403U0(polygon);
                m60448r(polygon);
                m60444p(polygon);
                boolean zM60439m0 = m60439m0();
                if (this.f67971d.f68008b) {
                    m60369B(polygon, pathM60417b0);
                }
                if (this.f67971d.f68009c) {
                    m60371C(pathM60417b0);
                }
                m60383I0(polygon);
                if (zM60439m0) {
                    m60433j0(polygon);
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private static int m60458w(float f3) {
        int i3 = (int) (f3 * 256.0f);
        if (i3 < 0) {
            return 0;
        }
        if (i3 > 255) {
            return 255;
        }
        return i3;
    }

    /* JADX INFO: renamed from: w0 */
    private void m60459w0(SVG.Rect rect) {
        m60462y("Rect render", new Object[0]);
        SVG.Length length = rect.f67825q;
        if (length == null || rect.f67826r == null || length.m60342i() || rect.f67826r.m60342i()) {
            return;
        }
        m60407W0(this.f67971d, rect);
        if (m60367A() && m60411Y0()) {
            Matrix matrix = rect.f67780n;
            if (matrix != null) {
                this.f67968a.concat(matrix);
            }
            Path pathM60419c0 = m60419c0(rect);
            m60403U0(rect);
            m60448r(rect);
            m60444p(rect);
            boolean zM60439m0 = m60439m0();
            if (this.f67971d.f68008b) {
                m60369B(rect, pathM60419c0);
            }
            if (this.f67971d.f68009c) {
                m60371C(pathM60419c0);
            }
            if (zM60439m0) {
                m60433j0(rect);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private static int m60460x(int i3, float f3) {
        int i4 = 255;
        int iRound = Math.round(((i3 >> 24) & 255) * f3);
        if (iRound < 0) {
            i4 = 0;
        } else if (iRound <= 255) {
            i4 = iRound;
        }
        return (i3 & 16777215) | (i4 << 24);
    }

    /* JADX INFO: renamed from: x0 */
    private void m60461x0(SVG.Svg svg) {
        m60465z0(svg, m60425f0(svg.f67904q, svg.f67905r, svg.f67906s, svg.f67907t), svg.f67938p, svg.f67932o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static void m60462y(String str, Object... objArr) {
    }

    /* JADX INFO: renamed from: y0 */
    private void m60463y0(SVG.Svg svg, SVG.Box box) {
        m60465z0(svg, box, svg.f67938p, svg.f67932o);
    }

    /* JADX INFO: renamed from: z */
    private void m60464z(boolean z2, SVG.Box box, SVG.PaintReference paintReference) {
        SVG.SvgObject svgObjectM60320v = this.f67970c.m60320v(paintReference.f67806b);
        if (svgObjectM60320v == null) {
            m60377F("%s reference '%s' not found", z2 ? "Fill" : "Stroke", paintReference.f67806b);
            SVG.SvgPaint svgPaint = paintReference.f67807c;
            if (svgPaint != null) {
                m60397P0(this.f67971d, z2, svgPaint);
                return;
            } else if (z2) {
                this.f67971d.f68008b = false;
                return;
            } else {
                this.f67971d.f68009c = false;
                return;
            }
        }
        if (svgObjectM60320v instanceof SVG.SvgLinearGradient) {
            m60408X(z2, box, (SVG.SvgLinearGradient) svgObjectM60320v);
        } else if (svgObjectM60320v instanceof SVG.SvgRadialGradient) {
            m60423e0(z2, box, (SVG.SvgRadialGradient) svgObjectM60320v);
        } else if (svgObjectM60320v instanceof SVG.SolidColor) {
            m60398Q0(z2, (SVG.SolidColor) svgObjectM60320v);
        }
    }

    /* JADX INFO: renamed from: z0 */
    private void m60465z0(SVG.Svg svg, SVG.Box box, SVG.Box box2, PreserveAspectRatio preserveAspectRatio) {
        m60462y("Svg render", new Object[0]);
        if (box.f67753c == 0.0f || box.f67754d == 0.0f) {
            return;
        }
        if (preserveAspectRatio == null && (preserveAspectRatio = svg.f67932o) == null) {
            preserveAspectRatio = PreserveAspectRatio.f67712e;
        }
        m60407W0(this.f67971d, svg);
        if (m60367A()) {
            RendererState rendererState = this.f67971d;
            rendererState.f68012f = box;
            if (!rendererState.f68007a.f67866x.booleanValue()) {
                SVG.Box box3 = this.f67971d.f68012f;
                m60395O0(box3.f67751a, box3.f67752b, box3.f67753c, box3.f67754d);
            }
            m60446q(svg, this.f67971d.f68012f);
            if (box2 != null) {
                this.f67968a.concat(m60442o(this.f67971d.f68012f, box2, preserveAspectRatio));
                this.f67971d.f68013g = svg.f67938p;
            } else {
                Canvas canvas = this.f67968a;
                SVG.Box box4 = this.f67971d.f68012f;
                canvas.translate(box4.f67751a, box4.f67752b);
            }
            boolean zM60439m0 = m60439m0();
            m60409X0();
            m60378F0(svg, true);
            if (zM60439m0) {
                m60433j0(svg);
            }
            m60403U0(svg);
        }
    }

    /* JADX INFO: renamed from: G0 */
    void m60466G0(SVG svg, RenderOptions renderOptions) {
        SVG.Box box;
        PreserveAspectRatio preserveAspectRatio;
        if (renderOptions == null) {
            throw new NullPointerException("renderOptions shouldn't be null");
        }
        this.f67970c = svg;
        SVG.Svg svgM60314p = svg.m60314p();
        if (svgM60314p == null) {
            m60413Z0("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        if (renderOptions.m60293e()) {
            SVG.SvgElementBase svgElementBaseM60313j = this.f67970c.m60313j(renderOptions.f67740e);
            if (svgElementBaseM60313j == null || !(svgElementBaseM60313j instanceof SVG.View)) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" not found.", renderOptions.f67740e));
                return;
            }
            SVG.View view = (SVG.View) svgElementBaseM60313j;
            box = view.f67938p;
            if (box == null) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" is missing a viewBox attribute.", renderOptions.f67740e));
                return;
            }
            preserveAspectRatio = view.f67932o;
        } else {
            box = renderOptions.m60294f() ? renderOptions.f67739d : svgM60314p.f67938p;
            preserveAspectRatio = renderOptions.m60291c() ? renderOptions.f67737b : svgM60314p.f67932o;
        }
        if (renderOptions.m60290b()) {
            svg.m60307a(renderOptions.f67736a);
        }
        if (renderOptions.m60292d()) {
            CSSParser.RuleMatchContext ruleMatchContext = new CSSParser.RuleMatchContext();
            this.f67975h = ruleMatchContext;
            ruleMatchContext.f67692a = svg.m60313j(renderOptions.f67738c);
        }
        m60393N0();
        m60454u(svgM60314p);
        m60400S0();
        SVG.Box box2 = new SVG.Box(renderOptions.f67741f);
        SVG.Length length = svgM60314p.f67906s;
        if (length != null) {
            box2.f67753c = length.m60338d(this, box2.f67753c);
        }
        SVG.Length length2 = svgM60314p.f67907t;
        if (length2 != null) {
            box2.f67754d = length2.m60338d(this, box2.f67754d);
        }
        m60465z0(svgM60314p, box2, box, preserveAspectRatio);
        m60399R0();
        if (renderOptions.m60290b()) {
            svg.m60308b();
        }
    }

    /* JADX INFO: renamed from: Q */
    float m60467Q() {
        return this.f67971d.f68010d.getTextSize();
    }

    /* JADX INFO: renamed from: R */
    float m60468R() {
        return this.f67971d.f68010d.getTextSize() / 2.0f;
    }

    /* JADX INFO: renamed from: S */
    SVG.Box m60469S() {
        RendererState rendererState = this.f67971d;
        SVG.Box box = rendererState.f68013g;
        return box != null ? box : rendererState.f68012f;
    }

    /* JADX INFO: renamed from: T */
    float m60470T() {
        return this.f67969b;
    }
}
