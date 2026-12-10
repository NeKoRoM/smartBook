package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import androidx.collection.ArrayMap;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import androidx.core.graphics.drawable.DrawableCompat;
import com.json.mediationsdk.metadata.C13781a;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class VectorDrawableCompat extends VectorDrawableCommon {

    /* JADX INFO: renamed from: m */
    static final PorterDuff.Mode f47979m = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    private VectorDrawableCompatState f47980c;

    /* JADX INFO: renamed from: d */
    private PorterDuffColorFilter f47981d;

    /* JADX INFO: renamed from: f */
    private ColorFilter f47982f;

    /* JADX INFO: renamed from: g */
    private boolean f47983g;

    /* JADX INFO: renamed from: h */
    private boolean f47984h;

    /* JADX INFO: renamed from: i */
    private Drawable.ConstantState f47985i;

    /* JADX INFO: renamed from: j */
    private final float[] f47986j;

    /* JADX INFO: renamed from: k */
    private final Matrix f47987k;

    /* JADX INFO: renamed from: l */
    private final Rect f47988l;

    /* JADX INFO: loaded from: classes14.dex */
    private static class VClipPath extends VPath {
        VClipPath() {
        }

        VClipPath(VClipPath vClipPath) {
            super(vClipPath);
        }

        /* JADX INFO: renamed from: f */
        private void m41179f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f48015b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f48014a = PathParser.m27103d(string2);
            }
            this.f48016c = TypedArrayUtils.m27045g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VPath
        /* JADX INFO: renamed from: c */
        public boolean mo41180c() {
            return true;
        }

        /* JADX INFO: renamed from: e */
        public void m41181e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (TypedArrayUtils.m27048j(xmlPullParser, "pathData")) {
                TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47948d);
                m41179f(typedArrayM27049k, xmlPullParser);
                typedArrayM27049k.recycle();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class VFullPath extends VPath {

        /* JADX INFO: renamed from: e */
        private int[] f47989e;

        /* JADX INFO: renamed from: f */
        ComplexColorCompat f47990f;

        /* JADX INFO: renamed from: g */
        float f47991g;

        /* JADX INFO: renamed from: h */
        ComplexColorCompat f47992h;

        /* JADX INFO: renamed from: i */
        float f47993i;

        /* JADX INFO: renamed from: j */
        float f47994j;

        /* JADX INFO: renamed from: k */
        float f47995k;

        /* JADX INFO: renamed from: l */
        float f47996l;

        /* JADX INFO: renamed from: m */
        float f47997m;

        /* JADX INFO: renamed from: n */
        Paint.Cap f47998n;

        /* JADX INFO: renamed from: o */
        Paint.Join f47999o;

        /* JADX INFO: renamed from: p */
        float f48000p;

        VFullPath() {
            this.f47991g = 0.0f;
            this.f47993i = 1.0f;
            this.f47994j = 1.0f;
            this.f47995k = 0.0f;
            this.f47996l = 1.0f;
            this.f47997m = 0.0f;
            this.f47998n = Paint.Cap.BUTT;
            this.f47999o = Paint.Join.MITER;
            this.f48000p = 4.0f;
        }

        VFullPath(VFullPath vFullPath) {
            super(vFullPath);
            this.f47991g = 0.0f;
            this.f47993i = 1.0f;
            this.f47994j = 1.0f;
            this.f47995k = 0.0f;
            this.f47996l = 1.0f;
            this.f47997m = 0.0f;
            this.f47998n = Paint.Cap.BUTT;
            this.f47999o = Paint.Join.MITER;
            this.f48000p = 4.0f;
            this.f47989e = vFullPath.f47989e;
            this.f47990f = vFullPath.f47990f;
            this.f47991g = vFullPath.f47991g;
            this.f47993i = vFullPath.f47993i;
            this.f47992h = vFullPath.f47992h;
            this.f48016c = vFullPath.f48016c;
            this.f47994j = vFullPath.f47994j;
            this.f47995k = vFullPath.f47995k;
            this.f47996l = vFullPath.f47996l;
            this.f47997m = vFullPath.f47997m;
            this.f47998n = vFullPath.f47998n;
            this.f47999o = vFullPath.f47999o;
            this.f48000p = vFullPath.f48000p;
        }

        /* JADX INFO: renamed from: e */
        private Paint.Cap m41182e(int i3, Paint.Cap cap) {
            if (i3 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i3 != 1) {
                return i3 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        /* JADX INFO: renamed from: f */
        private Paint.Join m41183f(int i3, Paint.Join join) {
            if (i3 == 0) {
                return Paint.Join.MITER;
            }
            if (i3 != 1) {
                return i3 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        /* JADX INFO: renamed from: h */
        private void m41184h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f47989e = null;
            if (TypedArrayUtils.m27048j(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f48015b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f48014a = PathParser.m27103d(string2);
                }
                this.f47992h = TypedArrayUtils.m27043e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f47994j = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "fillAlpha", 12, this.f47994j);
                this.f47998n = m41182e(TypedArrayUtils.m27045g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f47998n);
                this.f47999o = m41183f(TypedArrayUtils.m27045g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f47999o);
                this.f48000p = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f48000p);
                this.f47990f = TypedArrayUtils.m27043e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f47993i = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f47993i);
                this.f47991g = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "strokeWidth", 4, this.f47991g);
                this.f47996l = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f47996l);
                this.f47997m = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f47997m);
                this.f47995k = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "trimPathStart", 5, this.f47995k);
                this.f48016c = TypedArrayUtils.m27045g(typedArray, xmlPullParser, "fillType", 13, this.f48016c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* JADX INFO: renamed from: a */
        public boolean mo41185a() {
            return this.f47992h.m26977i() || this.f47990f.m26977i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* JADX INFO: renamed from: b */
        public boolean mo41186b(int[] iArr) {
            return this.f47990f.m26978j(iArr) | this.f47992h.m26978j(iArr);
        }

        /* JADX INFO: renamed from: g */
        public void m41187g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47947c);
            m41184h(typedArrayM27049k, xmlPullParser, theme);
            typedArrayM27049k.recycle();
        }

        float getFillAlpha() {
            return this.f47994j;
        }

        @ColorInt
        int getFillColor() {
            return this.f47992h.m26974e();
        }

        float getStrokeAlpha() {
            return this.f47993i;
        }

        @ColorInt
        int getStrokeColor() {
            return this.f47990f.m26974e();
        }

        float getStrokeWidth() {
            return this.f47991g;
        }

        float getTrimPathEnd() {
            return this.f47996l;
        }

        float getTrimPathOffset() {
            return this.f47997m;
        }

        float getTrimPathStart() {
            return this.f47995k;
        }

        void setFillAlpha(float f3) {
            this.f47994j = f3;
        }

        void setFillColor(int i3) {
            this.f47992h.m26979k(i3);
        }

        void setStrokeAlpha(float f3) {
            this.f47993i = f3;
        }

        void setStrokeColor(int i3) {
            this.f47990f.m26979k(i3);
        }

        void setStrokeWidth(float f3) {
            this.f47991g = f3;
        }

        void setTrimPathEnd(float f3) {
            this.f47996l = f3;
        }

        void setTrimPathOffset(float f3) {
            this.f47997m = f3;
        }

        void setTrimPathStart(float f3) {
            this.f47995k = f3;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class VGroup extends VObject {

        /* JADX INFO: renamed from: a */
        final Matrix f48001a;

        /* JADX INFO: renamed from: b */
        final ArrayList f48002b;

        /* JADX INFO: renamed from: c */
        float f48003c;

        /* JADX INFO: renamed from: d */
        private float f48004d;

        /* JADX INFO: renamed from: e */
        private float f48005e;

        /* JADX INFO: renamed from: f */
        private float f48006f;

        /* JADX INFO: renamed from: g */
        private float f48007g;

        /* JADX INFO: renamed from: h */
        private float f48008h;

        /* JADX INFO: renamed from: i */
        private float f48009i;

        /* JADX INFO: renamed from: j */
        final Matrix f48010j;

        /* JADX INFO: renamed from: k */
        int f48011k;

        /* JADX INFO: renamed from: l */
        private int[] f48012l;

        /* JADX INFO: renamed from: m */
        private String f48013m;

        public VGroup() {
            super();
            this.f48001a = new Matrix();
            this.f48002b = new ArrayList();
            this.f48003c = 0.0f;
            this.f48004d = 0.0f;
            this.f48005e = 0.0f;
            this.f48006f = 1.0f;
            this.f48007g = 1.0f;
            this.f48008h = 0.0f;
            this.f48009i = 0.0f;
            this.f48010j = new Matrix();
            this.f48013m = null;
        }

        public VGroup(VGroup vGroup, ArrayMap arrayMap) {
            VPath vClipPath;
            super();
            this.f48001a = new Matrix();
            this.f48002b = new ArrayList();
            this.f48003c = 0.0f;
            this.f48004d = 0.0f;
            this.f48005e = 0.0f;
            this.f48006f = 1.0f;
            this.f48007g = 1.0f;
            this.f48008h = 0.0f;
            this.f48009i = 0.0f;
            Matrix matrix = new Matrix();
            this.f48010j = matrix;
            this.f48013m = null;
            this.f48003c = vGroup.f48003c;
            this.f48004d = vGroup.f48004d;
            this.f48005e = vGroup.f48005e;
            this.f48006f = vGroup.f48006f;
            this.f48007g = vGroup.f48007g;
            this.f48008h = vGroup.f48008h;
            this.f48009i = vGroup.f48009i;
            this.f48012l = vGroup.f48012l;
            String str = vGroup.f48013m;
            this.f48013m = str;
            this.f48011k = vGroup.f48011k;
            if (str != null) {
                arrayMap.put(str, this);
            }
            matrix.set(vGroup.f48010j);
            ArrayList arrayList = vGroup.f48002b;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                Object obj = arrayList.get(i3);
                if (obj instanceof VGroup) {
                    this.f48002b.add(new VGroup((VGroup) obj, arrayMap));
                } else {
                    if (obj instanceof VFullPath) {
                        vClipPath = new VFullPath((VFullPath) obj);
                    } else {
                        if (!(obj instanceof VClipPath)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        vClipPath = new VClipPath((VClipPath) obj);
                    }
                    this.f48002b.add(vClipPath);
                    Object obj2 = vClipPath.f48015b;
                    if (obj2 != null) {
                        arrayMap.put(obj2, vClipPath);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        private void m41188d() {
            this.f48010j.reset();
            this.f48010j.postTranslate(-this.f48004d, -this.f48005e);
            this.f48010j.postScale(this.f48006f, this.f48007g);
            this.f48010j.postRotate(this.f48003c, 0.0f, 0.0f);
            this.f48010j.postTranslate(this.f48008h + this.f48004d, this.f48009i + this.f48005e);
        }

        /* JADX INFO: renamed from: e */
        private void m41189e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f48012l = null;
            this.f48003c = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "rotation", 5, this.f48003c);
            this.f48004d = typedArray.getFloat(1, this.f48004d);
            this.f48005e = typedArray.getFloat(2, this.f48005e);
            this.f48006f = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "scaleX", 3, this.f48006f);
            this.f48007g = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "scaleY", 4, this.f48007g);
            this.f48008h = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "translateX", 6, this.f48008h);
            this.f48009i = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "translateY", 7, this.f48009i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f48013m = string;
            }
            m41188d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* JADX INFO: renamed from: a */
        public boolean mo41185a() {
            for (int i3 = 0; i3 < this.f48002b.size(); i3++) {
                if (((VObject) this.f48002b.get(i3)).mo41185a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* JADX INFO: renamed from: b */
        public boolean mo41186b(int[] iArr) {
            boolean zMo41186b = false;
            for (int i3 = 0; i3 < this.f48002b.size(); i3++) {
                zMo41186b |= ((VObject) this.f48002b.get(i3)).mo41186b(iArr);
            }
            return zMo41186b;
        }

        /* JADX INFO: renamed from: c */
        public void m41190c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47946b);
            m41189e(typedArrayM27049k, xmlPullParser);
            typedArrayM27049k.recycle();
        }

        public String getGroupName() {
            return this.f48013m;
        }

        public Matrix getLocalMatrix() {
            return this.f48010j;
        }

        public float getPivotX() {
            return this.f48004d;
        }

        public float getPivotY() {
            return this.f48005e;
        }

        public float getRotation() {
            return this.f48003c;
        }

        public float getScaleX() {
            return this.f48006f;
        }

        public float getScaleY() {
            return this.f48007g;
        }

        public float getTranslateX() {
            return this.f48008h;
        }

        public float getTranslateY() {
            return this.f48009i;
        }

        public void setPivotX(float f3) {
            if (f3 != this.f48004d) {
                this.f48004d = f3;
                m41188d();
            }
        }

        public void setPivotY(float f3) {
            if (f3 != this.f48005e) {
                this.f48005e = f3;
                m41188d();
            }
        }

        public void setRotation(float f3) {
            if (f3 != this.f48003c) {
                this.f48003c = f3;
                m41188d();
            }
        }

        public void setScaleX(float f3) {
            if (f3 != this.f48006f) {
                this.f48006f = f3;
                m41188d();
            }
        }

        public void setScaleY(float f3) {
            if (f3 != this.f48007g) {
                this.f48007g = f3;
                m41188d();
            }
        }

        public void setTranslateX(float f3) {
            if (f3 != this.f48008h) {
                this.f48008h = f3;
                m41188d();
            }
        }

        public void setTranslateY(float f3) {
            if (f3 != this.f48009i) {
                this.f48009i = f3;
                m41188d();
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static abstract class VObject {
        private VObject() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo41185a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo41186b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static abstract class VPath extends VObject {

        /* JADX INFO: renamed from: a */
        protected PathParser.PathDataNode[] f48014a;

        /* JADX INFO: renamed from: b */
        String f48015b;

        /* JADX INFO: renamed from: c */
        int f48016c;

        /* JADX INFO: renamed from: d */
        int f48017d;

        public VPath() {
            super();
            this.f48014a = null;
            this.f48016c = 0;
        }

        public VPath(VPath vPath) {
            super();
            this.f48014a = null;
            this.f48016c = 0;
            this.f48015b = vPath.f48015b;
            this.f48017d = vPath.f48017d;
            this.f48014a = PathParser.m27105f(vPath.f48014a);
        }

        /* JADX INFO: renamed from: c */
        public boolean mo41180c() {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public void m41191d(Path path) {
            path.reset();
            PathParser.PathDataNode[] pathDataNodeArr = this.f48014a;
            if (pathDataNodeArr != null) {
                PathParser.PathDataNode.m27118i(pathDataNodeArr, path);
            }
        }

        public PathParser.PathDataNode[] getPathData() {
            return this.f48014a;
        }

        public String getPathName() {
            return this.f48015b;
        }

        public void setPathData(PathParser.PathDataNode[] pathDataNodeArr) {
            if (PathParser.m27101b(this.f48014a, pathDataNodeArr)) {
                PathParser.m27110k(this.f48014a, pathDataNodeArr);
            } else {
                this.f48014a = PathParser.m27105f(pathDataNodeArr);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class VPathRenderer {

        /* JADX INFO: renamed from: q */
        private static final Matrix f48018q = new Matrix();

        /* JADX INFO: renamed from: a */
        private final Path f48019a;

        /* JADX INFO: renamed from: b */
        private final Path f48020b;

        /* JADX INFO: renamed from: c */
        private final Matrix f48021c;

        /* JADX INFO: renamed from: d */
        Paint f48022d;

        /* JADX INFO: renamed from: e */
        Paint f48023e;

        /* JADX INFO: renamed from: f */
        private PathMeasure f48024f;

        /* JADX INFO: renamed from: g */
        private int f48025g;

        /* JADX INFO: renamed from: h */
        final VGroup f48026h;

        /* JADX INFO: renamed from: i */
        float f48027i;

        /* JADX INFO: renamed from: j */
        float f48028j;

        /* JADX INFO: renamed from: k */
        float f48029k;

        /* JADX INFO: renamed from: l */
        float f48030l;

        /* JADX INFO: renamed from: m */
        int f48031m;

        /* JADX INFO: renamed from: n */
        String f48032n;

        /* JADX INFO: renamed from: o */
        Boolean f48033o;

        /* JADX INFO: renamed from: p */
        final ArrayMap f48034p;

        public VPathRenderer() {
            this.f48021c = new Matrix();
            this.f48027i = 0.0f;
            this.f48028j = 0.0f;
            this.f48029k = 0.0f;
            this.f48030l = 0.0f;
            this.f48031m = 255;
            this.f48032n = null;
            this.f48033o = null;
            this.f48034p = new ArrayMap();
            this.f48026h = new VGroup();
            this.f48019a = new Path();
            this.f48020b = new Path();
        }

        public VPathRenderer(VPathRenderer vPathRenderer) {
            this.f48021c = new Matrix();
            this.f48027i = 0.0f;
            this.f48028j = 0.0f;
            this.f48029k = 0.0f;
            this.f48030l = 0.0f;
            this.f48031m = 255;
            this.f48032n = null;
            this.f48033o = null;
            ArrayMap arrayMap = new ArrayMap();
            this.f48034p = arrayMap;
            this.f48026h = new VGroup(vPathRenderer.f48026h, arrayMap);
            this.f48019a = new Path(vPathRenderer.f48019a);
            this.f48020b = new Path(vPathRenderer.f48020b);
            this.f48027i = vPathRenderer.f48027i;
            this.f48028j = vPathRenderer.f48028j;
            this.f48029k = vPathRenderer.f48029k;
            this.f48030l = vPathRenderer.f48030l;
            this.f48025g = vPathRenderer.f48025g;
            this.f48031m = vPathRenderer.f48031m;
            this.f48032n = vPathRenderer.f48032n;
            String str = vPathRenderer.f48032n;
            if (str != null) {
                arrayMap.put(str, this);
            }
            this.f48033o = vPathRenderer.f48033o;
        }

        /* JADX INFO: renamed from: a */
        private static float m41192a(float f3, float f4, float f5, float f6) {
            return (f3 * f6) - (f4 * f5);
        }

        /* JADX INFO: renamed from: c */
        private void m41193c(VGroup vGroup, Matrix matrix, Canvas canvas, int i3, int i4, ColorFilter colorFilter) {
            vGroup.f48001a.set(matrix);
            vGroup.f48001a.preConcat(vGroup.f48010j);
            canvas.save();
            for (int i5 = 0; i5 < vGroup.f48002b.size(); i5++) {
                VObject vObject = (VObject) vGroup.f48002b.get(i5);
                if (vObject instanceof VGroup) {
                    m41193c((VGroup) vObject, vGroup.f48001a, canvas, i3, i4, colorFilter);
                } else if (vObject instanceof VPath) {
                    m41194d(vGroup, (VPath) vObject, canvas, i3, i4, colorFilter);
                }
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: d */
        private void m41194d(VGroup vGroup, VPath vPath, Canvas canvas, int i3, int i4, ColorFilter colorFilter) {
            float f3 = i3 / this.f48029k;
            float f4 = i4 / this.f48030l;
            float fMin = Math.min(f3, f4);
            Matrix matrix = vGroup.f48001a;
            this.f48021c.set(matrix);
            this.f48021c.postScale(f3, f4);
            float fM41195e = m41195e(matrix);
            if (fM41195e == 0.0f) {
                return;
            }
            vPath.m41191d(this.f48019a);
            Path path = this.f48019a;
            this.f48020b.reset();
            if (vPath.mo41180c()) {
                this.f48020b.setFillType(vPath.f48016c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f48020b.addPath(path, this.f48021c);
                canvas.clipPath(this.f48020b);
                return;
            }
            VFullPath vFullPath = (VFullPath) vPath;
            float f5 = vFullPath.f47995k;
            if (f5 != 0.0f || vFullPath.f47996l != 1.0f) {
                float f6 = vFullPath.f47997m;
                float f7 = (f5 + f6) % 1.0f;
                float f8 = (vFullPath.f47996l + f6) % 1.0f;
                if (this.f48024f == null) {
                    this.f48024f = new PathMeasure();
                }
                this.f48024f.setPath(this.f48019a, false);
                float length = this.f48024f.getLength();
                float f9 = f7 * length;
                float f10 = f8 * length;
                path.reset();
                if (f9 > f10) {
                    this.f48024f.getSegment(f9, length, path, true);
                    this.f48024f.getSegment(0.0f, f10, path, true);
                } else {
                    this.f48024f.getSegment(f9, f10, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f48020b.addPath(path, this.f48021c);
            if (vFullPath.f47992h.m26980l()) {
                ComplexColorCompat complexColorCompat = vFullPath.f47992h;
                if (this.f48023e == null) {
                    Paint paint = new Paint(1);
                    this.f48023e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f48023e;
                if (complexColorCompat.m26976h()) {
                    Shader shaderM26975f = complexColorCompat.m26975f();
                    shaderM26975f.setLocalMatrix(this.f48021c);
                    paint2.setShader(shaderM26975f);
                    paint2.setAlpha(Math.round(vFullPath.f47994j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(VectorDrawableCompat.m41169a(complexColorCompat.m26974e(), vFullPath.f47994j));
                }
                paint2.setColorFilter(colorFilter);
                this.f48020b.setFillType(vFullPath.f48016c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f48020b, paint2);
            }
            if (vFullPath.f47990f.m26980l()) {
                ComplexColorCompat complexColorCompat2 = vFullPath.f47990f;
                if (this.f48022d == null) {
                    Paint paint3 = new Paint(1);
                    this.f48022d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f48022d;
                Paint.Join join = vFullPath.f47999o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = vFullPath.f47998n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(vFullPath.f48000p);
                if (complexColorCompat2.m26976h()) {
                    Shader shaderM26975f2 = complexColorCompat2.m26975f();
                    shaderM26975f2.setLocalMatrix(this.f48021c);
                    paint4.setShader(shaderM26975f2);
                    paint4.setAlpha(Math.round(vFullPath.f47993i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(VectorDrawableCompat.m41169a(complexColorCompat2.m26974e(), vFullPath.f47993i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(vFullPath.f47991g * fMin * fM41195e);
                canvas.drawPath(this.f48020b, paint4);
            }
        }

        /* JADX INFO: renamed from: e */
        private float m41195e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fM41192a = m41192a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fM41192a) / fMax;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: b */
        public void m41196b(Canvas canvas, int i3, int i4, ColorFilter colorFilter) {
            m41193c(this.f48026h, f48018q, canvas, i3, i4, colorFilter);
        }

        /* JADX INFO: renamed from: f */
        public boolean m41197f() {
            if (this.f48033o == null) {
                this.f48033o = Boolean.valueOf(this.f48026h.mo41185a());
            }
            return this.f48033o.booleanValue();
        }

        /* JADX INFO: renamed from: g */
        public boolean m41198g(int[] iArr) {
            return this.f48026h.mo41186b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f48031m;
        }

        public void setAlpha(float f3) {
            setRootAlpha((int) (f3 * 255.0f));
        }

        public void setRootAlpha(int i3) {
            this.f48031m = i3;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class VectorDrawableCompatState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        int f48035a;

        /* JADX INFO: renamed from: b */
        VPathRenderer f48036b;

        /* JADX INFO: renamed from: c */
        ColorStateList f48037c;

        /* JADX INFO: renamed from: d */
        PorterDuff.Mode f48038d;

        /* JADX INFO: renamed from: e */
        boolean f48039e;

        /* JADX INFO: renamed from: f */
        Bitmap f48040f;

        /* JADX INFO: renamed from: g */
        ColorStateList f48041g;

        /* JADX INFO: renamed from: h */
        PorterDuff.Mode f48042h;

        /* JADX INFO: renamed from: i */
        int f48043i;

        /* JADX INFO: renamed from: j */
        boolean f48044j;

        /* JADX INFO: renamed from: k */
        boolean f48045k;

        /* JADX INFO: renamed from: l */
        Paint f48046l;

        public VectorDrawableCompatState() {
            this.f48037c = null;
            this.f48038d = VectorDrawableCompat.f47979m;
            this.f48036b = new VPathRenderer();
        }

        public VectorDrawableCompatState(VectorDrawableCompatState vectorDrawableCompatState) {
            this.f48037c = null;
            this.f48038d = VectorDrawableCompat.f47979m;
            if (vectorDrawableCompatState != null) {
                this.f48035a = vectorDrawableCompatState.f48035a;
                VPathRenderer vPathRenderer = new VPathRenderer(vectorDrawableCompatState.f48036b);
                this.f48036b = vPathRenderer;
                if (vectorDrawableCompatState.f48036b.f48023e != null) {
                    vPathRenderer.f48023e = new Paint(vectorDrawableCompatState.f48036b.f48023e);
                }
                if (vectorDrawableCompatState.f48036b.f48022d != null) {
                    this.f48036b.f48022d = new Paint(vectorDrawableCompatState.f48036b.f48022d);
                }
                this.f48037c = vectorDrawableCompatState.f48037c;
                this.f48038d = vectorDrawableCompatState.f48038d;
                this.f48039e = vectorDrawableCompatState.f48039e;
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m41199a(int i3, int i4) {
            return i3 == this.f48040f.getWidth() && i4 == this.f48040f.getHeight();
        }

        /* JADX INFO: renamed from: b */
        public boolean m41200b() {
            return !this.f48045k && this.f48041g == this.f48037c && this.f48042h == this.f48038d && this.f48044j == this.f48039e && this.f48043i == this.f48036b.getRootAlpha();
        }

        /* JADX INFO: renamed from: c */
        public void m41201c(int i3, int i4) {
            if (this.f48040f == null || !m41199a(i3, i4)) {
                this.f48040f = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                this.f48045k = true;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m41202d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f48040f, (Rect) null, rect, m41203e(colorFilter));
        }

        /* JADX INFO: renamed from: e */
        public Paint m41203e(ColorFilter colorFilter) {
            if (!m41204f() && colorFilter == null) {
                return null;
            }
            if (this.f48046l == null) {
                Paint paint = new Paint();
                this.f48046l = paint;
                paint.setFilterBitmap(true);
            }
            this.f48046l.setAlpha(this.f48036b.getRootAlpha());
            this.f48046l.setColorFilter(colorFilter);
            return this.f48046l;
        }

        /* JADX INFO: renamed from: f */
        public boolean m41204f() {
            return this.f48036b.getRootAlpha() < 255;
        }

        /* JADX INFO: renamed from: g */
        public boolean m41205g() {
            return this.f48036b.m41197f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f48035a;
        }

        /* JADX INFO: renamed from: h */
        public boolean m41206h(int[] iArr) {
            boolean zM41198g = this.f48036b.m41198g(iArr);
            this.f48045k |= zM41198g;
            return zM41198g;
        }

        /* JADX INFO: renamed from: i */
        public void m41207i() {
            this.f48041g = this.f48037c;
            this.f48042h = this.f48038d;
            this.f48043i = this.f48036b.getRootAlpha();
            this.f48044j = this.f48039e;
            this.f48045k = false;
        }

        /* JADX INFO: renamed from: j */
        public void m41208j(int i3, int i4) {
            this.f48040f.eraseColor(0);
            this.f48036b.m41196b(new Canvas(this.f48040f), i3, i4, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new VectorDrawableCompat(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new VectorDrawableCompat(this);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static class VectorDrawableDelegateState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        private final Drawable.ConstantState f48047a;

        public VectorDrawableDelegateState(Drawable.ConstantState constantState) {
            this.f48047a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f48047a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f48047a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f47978b = (VectorDrawable) this.f48047a.newDrawable();
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f47978b = (VectorDrawable) this.f48047a.newDrawable(resources);
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f47978b = (VectorDrawable) this.f48047a.newDrawable(resources, theme);
            return vectorDrawableCompat;
        }
    }

    VectorDrawableCompat() {
        this.f47984h = true;
        this.f47986j = new float[9];
        this.f47987k = new Matrix();
        this.f47988l = new Rect();
        this.f47980c = new VectorDrawableCompatState();
    }

    VectorDrawableCompat(VectorDrawableCompatState vectorDrawableCompatState) {
        this.f47984h = true;
        this.f47986j = new float[9];
        this.f47987k = new Matrix();
        this.f47988l = new Rect();
        this.f47980c = vectorDrawableCompatState;
        this.f47981d = m41178j(this.f47981d, vectorDrawableCompatState.f48037c, vectorDrawableCompatState.f48038d);
    }

    /* JADX INFO: renamed from: a */
    static int m41169a(int i3, float f3) {
        return (i3 & 16777215) | (((int) (Color.alpha(i3) * f3)) << 24);
    }

    /* JADX INFO: renamed from: b */
    public static VectorDrawableCompat m41170b(Resources resources, int i3, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f47978b = ResourcesCompat.m27013f(resources, i3, theme);
            vectorDrawableCompat.f47985i = new VectorDrawableDelegateState(vectorDrawableCompat.f47978b.getConstantState());
            return vectorDrawableCompat;
        }
        try {
            XmlResourceParser xml = resources.getXml(i3);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return m41171c(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e3) {
            Log.e("VectorDrawableCompat", "parser error", e3);
            return null;
        } catch (XmlPullParserException e4) {
            Log.e("VectorDrawableCompat", "parser error", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static VectorDrawableCompat m41171c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
        vectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return vectorDrawableCompat;
    }

    /* JADX INFO: renamed from: e */
    private void m41172e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompatState vectorDrawableCompatState = this.f47980c;
        VPathRenderer vPathRenderer = vectorDrawableCompatState.f48036b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(vPathRenderer.f48026h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                VGroup vGroup = (VGroup) arrayDeque.peek();
                if ("path".equals(name)) {
                    VFullPath vFullPath = new VFullPath();
                    vFullPath.m41187g(resources, attributeSet, theme, xmlPullParser);
                    vGroup.f48002b.add(vFullPath);
                    if (vFullPath.getPathName() != null) {
                        vPathRenderer.f48034p.put(vFullPath.getPathName(), vFullPath);
                    }
                    vectorDrawableCompatState.f48035a = vFullPath.f48017d | vectorDrawableCompatState.f48035a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    VClipPath vClipPath = new VClipPath();
                    vClipPath.m41181e(resources, attributeSet, theme, xmlPullParser);
                    vGroup.f48002b.add(vClipPath);
                    if (vClipPath.getPathName() != null) {
                        vPathRenderer.f48034p.put(vClipPath.getPathName(), vClipPath);
                    }
                    vectorDrawableCompatState.f48035a = vClipPath.f48017d | vectorDrawableCompatState.f48035a;
                } else if ("group".equals(name)) {
                    VGroup vGroup2 = new VGroup();
                    vGroup2.m41190c(resources, attributeSet, theme, xmlPullParser);
                    vGroup.f48002b.add(vGroup2);
                    arrayDeque.push(vGroup2);
                    if (vGroup2.getGroupName() != null) {
                        vPathRenderer.f48034p.put(vGroup2.getGroupName(), vGroup2);
                    }
                    vectorDrawableCompatState.f48035a = vGroup2.f48011k | vectorDrawableCompatState.f48035a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m41173f() {
        return isAutoMirrored() && DrawableCompat.m27187f(this) == 1;
    }

    /* JADX INFO: renamed from: g */
    private static PorterDuff.Mode m41174g(int i3, PorterDuff.Mode mode) {
        if (i3 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i3 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i3 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i3) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m41175i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        VectorDrawableCompatState vectorDrawableCompatState = this.f47980c;
        VPathRenderer vPathRenderer = vectorDrawableCompatState.f48036b;
        vectorDrawableCompatState.f48038d = m41174g(TypedArrayUtils.m27045g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListM27041c = TypedArrayUtils.m27041c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListM27041c != null) {
            vectorDrawableCompatState.f48037c = colorStateListM27041c;
        }
        vectorDrawableCompatState.f48039e = TypedArrayUtils.m27039a(typedArray, xmlPullParser, "autoMirrored", 5, vectorDrawableCompatState.f48039e);
        vPathRenderer.f48029k = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "viewportWidth", 7, vPathRenderer.f48029k);
        float fM27044f = TypedArrayUtils.m27044f(typedArray, xmlPullParser, "viewportHeight", 8, vPathRenderer.f48030l);
        vPathRenderer.f48030l = fM27044f;
        if (vPathRenderer.f48029k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fM27044f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        vPathRenderer.f48027i = typedArray.getDimension(3, vPathRenderer.f48027i);
        float dimension = typedArray.getDimension(2, vPathRenderer.f48028j);
        vPathRenderer.f48028j = dimension;
        if (vPathRenderer.f48027i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        vPathRenderer.setAlpha(TypedArrayUtils.m27044f(typedArray, xmlPullParser, "alpha", 4, vPathRenderer.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            vPathRenderer.f48032n = string;
            vPathRenderer.f48034p.put(string, vPathRenderer);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f47978b;
        if (drawable == null) {
            return false;
        }
        DrawableCompat.m27183b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* JADX INFO: renamed from: d */
    Object m41176d(String str) {
        return this.f47980c.f48036b.f48034p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f47988l);
        if (this.f47988l.width() <= 0 || this.f47988l.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f47982f;
        if (colorFilter == null) {
            colorFilter = this.f47981d;
        }
        canvas.getMatrix(this.f47987k);
        this.f47987k.getValues(this.f47986j);
        float fAbs = Math.abs(this.f47986j[0]);
        float fAbs2 = Math.abs(this.f47986j[4]);
        float fAbs3 = Math.abs(this.f47986j[1]);
        float fAbs4 = Math.abs(this.f47986j[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f47988l.width() * fAbs);
        int iHeight = (int) (this.f47988l.height() * fAbs2);
        int iMin = Math.min(C13781a.f101803n, iWidth);
        int iMin2 = Math.min(C13781a.f101803n, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f47988l;
        canvas.translate(rect.left, rect.top);
        if (m41173f()) {
            canvas.translate(this.f47988l.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f47988l.offsetTo(0, 0);
        this.f47980c.m41201c(iMin, iMin2);
        if (!this.f47984h) {
            this.f47980c.m41208j(iMin, iMin2);
        } else if (!this.f47980c.m41200b()) {
            this.f47980c.m41208j(iMin, iMin2);
            this.f47980c.m41207i();
        }
        this.f47980c.m41202d(canvas, colorFilter, this.f47988l);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f47978b;
        return drawable != null ? DrawableCompat.m27185d(drawable) : this.f47980c.f48036b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f47980c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f47978b;
        return drawable != null ? DrawableCompat.m27186e(drawable) : this.f47982f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f47978b != null && Build.VERSION.SDK_INT >= 24) {
            return new VectorDrawableDelegateState(this.f47978b.getConstantState());
        }
        this.f47980c.f48035a = getChangingConfigurations();
        return this.f47980c;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f47980c.f48036b.f48028j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f47980c.f48036b.f48027i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* JADX INFO: renamed from: h */
    void m41177h(boolean z2) {
        this.f47984h = z2;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27188g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f47980c;
        vectorDrawableCompatState.f48036b = new VPathRenderer();
        TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47945a);
        m41175i(typedArrayM27049k, xmlPullParser, theme);
        typedArrayM27049k.recycle();
        vectorDrawableCompatState.f48035a = getChangingConfigurations();
        vectorDrawableCompatState.f48045k = true;
        m41172e(resources, xmlPullParser, attributeSet, theme);
        this.f47981d = m41178j(this.f47981d, vectorDrawableCompatState.f48037c, vectorDrawableCompatState.f48038d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f47978b;
        return drawable != null ? DrawableCompat.m27189h(drawable) : this.f47980c.f48039e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        VectorDrawableCompatState vectorDrawableCompatState;
        ColorStateList colorStateList;
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return super.isStateful() || ((vectorDrawableCompatState = this.f47980c) != null && (vectorDrawableCompatState.m41205g() || ((colorStateList = this.f47980c.f48037c) != null && colorStateList.isStateful())));
    }

    /* JADX INFO: renamed from: j */
    PorterDuffColorFilter m41178j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f47983g && super.mutate() == this) {
            this.f47980c = new VectorDrawableCompatState(this.f47980c);
            this.f47983g = true;
        }
        return this;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z2;
        PorterDuff.Mode mode;
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f47980c;
        ColorStateList colorStateList = vectorDrawableCompatState.f48037c;
        if (colorStateList == null || (mode = vectorDrawableCompatState.f48038d) == null) {
            z2 = false;
        } else {
            this.f47981d = m41178j(this.f47981d, colorStateList, mode);
            invalidateSelf();
            z2 = true;
        }
        if (!vectorDrawableCompatState.m41205g() || !vectorDrawableCompatState.m41206h(iArr)) {
            return z2;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j3) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j3);
        } else {
            super.scheduleSelf(runnable, j3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.setAlpha(i3);
        } else if (this.f47980c.f48036b.getRootAlpha() != i3) {
            this.f47980c.f48036b.setRootAlpha(i3);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z2) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27191j(drawable, z2);
        } else {
            this.f47980c.f48039e = z2;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i3) {
        super.setChangingConfigurations(i3);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i3, PorterDuff.Mode mode) {
        super.setColorFilter(i3, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f47982f = colorFilter;
            invalidateSelf();
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z2) {
        super.setFilterBitmap(z2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f3, float f4) {
        super.setHotspot(f3, f4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i3, int i4, int i5, int i6) {
        super.setHotspotBounds(i3, i4, i5, i6);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i3) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27195n(drawable, i3);
        } else {
            setTintList(ColorStateList.valueOf(i3));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27196o(drawable, colorStateList);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f47980c;
        if (vectorDrawableCompatState.f48037c != colorStateList) {
            vectorDrawableCompatState.f48037c = colorStateList;
            this.f47981d = m41178j(this.f47981d, colorStateList, vectorDrawableCompatState.f48038d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27197p(drawable, mode);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f47980c;
        if (vectorDrawableCompatState.f48038d != mode) {
            vectorDrawableCompatState.f48038d = mode;
            this.f47981d = m41178j(this.f47981d, vectorDrawableCompatState.f48037c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.setVisible(z2, z3) : super.setVisible(z2, z3);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
