package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import androidx.annotation.RestrictTo;
import androidx.core.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
final class GradientColorInflaterCompat {

    static final class ColorStops {

        /* JADX INFO: renamed from: a */
        final int[] f35420a;

        /* JADX INFO: renamed from: b */
        final float[] f35421b;

        ColorStops(int i3, int i4) {
            this.f35420a = new int[]{i3, i4};
            this.f35421b = new float[]{0.0f, 1.0f};
        }

        ColorStops(int i3, int i4, int i5) {
            this.f35420a = new int[]{i3, i4, i5};
            this.f35421b = new float[]{0.0f, 0.5f, 1.0f};
        }

        ColorStops(List list, List list2) {
            int size = list.size();
            this.f35420a = new int[size];
            this.f35421b = new float[size];
            for (int i3 = 0; i3 < size; i3++) {
                this.f35420a[i3] = ((Integer) list.get(i3)).intValue();
                this.f35421b[i3] = ((Float) list2.get(i3)).floatValue();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static ColorStops m27001a(ColorStops colorStops, int i3, int i4, boolean z2, int i5) {
        if (colorStops != null) {
            return colorStops;
        }
        return z2 ? new ColorStops(i3, i5, i4) : new ColorStops(i3, i4);
    }

    /* JADX INFO: renamed from: b */
    static Shader m27002b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, R.styleable.f35045A);
        float fM27044f = TypedArrayUtils.m27044f(typedArrayM27049k, xmlPullParser, "startX", R.styleable.f35054J, 0.0f);
        float fM27044f2 = TypedArrayUtils.m27044f(typedArrayM27049k, xmlPullParser, "startY", R.styleable.f35055K, 0.0f);
        float fM27044f3 = TypedArrayUtils.m27044f(typedArrayM27049k, xmlPullParser, "endX", R.styleable.f35056L, 0.0f);
        float fM27044f4 = TypedArrayUtils.m27044f(typedArrayM27049k, xmlPullParser, "endY", R.styleable.f35057M, 0.0f);
        float fM27044f5 = TypedArrayUtils.m27044f(typedArrayM27049k, xmlPullParser, "centerX", R.styleable.f35049E, 0.0f);
        float fM27044f6 = TypedArrayUtils.m27044f(typedArrayM27049k, xmlPullParser, "centerY", R.styleable.f35050F, 0.0f);
        int iM27045g = TypedArrayUtils.m27045g(typedArrayM27049k, xmlPullParser, "type", R.styleable.f35048D, 0);
        int iM27040b = TypedArrayUtils.m27040b(typedArrayM27049k, xmlPullParser, "startColor", R.styleable.f35046B, 0);
        boolean zM27048j = TypedArrayUtils.m27048j(xmlPullParser, "centerColor");
        int iM27040b2 = TypedArrayUtils.m27040b(typedArrayM27049k, xmlPullParser, "centerColor", R.styleable.f35053I, 0);
        int iM27040b3 = TypedArrayUtils.m27040b(typedArrayM27049k, xmlPullParser, "endColor", R.styleable.f35047C, 0);
        int iM27045g2 = TypedArrayUtils.m27045g(typedArrayM27049k, xmlPullParser, "tileMode", R.styleable.f35052H, 0);
        float fM27044f7 = TypedArrayUtils.m27044f(typedArrayM27049k, xmlPullParser, "gradientRadius", R.styleable.f35051G, 0.0f);
        typedArrayM27049k.recycle();
        ColorStops colorStopsM27001a = m27001a(m27003c(resources, xmlPullParser, attributeSet, theme), iM27040b, iM27040b3, zM27048j, iM27040b2);
        if (iM27045g != 1) {
            return iM27045g != 2 ? new LinearGradient(fM27044f, fM27044f2, fM27044f3, fM27044f4, colorStopsM27001a.f35420a, colorStopsM27001a.f35421b, m27004d(iM27045g2)) : new SweepGradient(fM27044f5, fM27044f6, colorStopsM27001a.f35420a, colorStopsM27001a.f35421b);
        }
        if (fM27044f7 > 0.0f) {
            return new RadialGradient(fM27044f5, fM27044f6, fM27044f7, colorStopsM27001a.f35420a, colorStopsM27001a.f35421b, m27004d(iM27045g2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX INFO: renamed from: c */
    private static ColorStops m27003c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, R.styleable.f35058N);
                boolean zHasValue = typedArrayM27049k.hasValue(R.styleable.f35059O);
                boolean zHasValue2 = typedArrayM27049k.hasValue(R.styleable.f35060P);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayM27049k.getColor(R.styleable.f35059O, 0);
                float f3 = typedArrayM27049k.getFloat(R.styleable.f35060P, 0.0f);
                typedArrayM27049k.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f3));
            }
        }
        if (arrayList2.size() > 0) {
            return new ColorStops(arrayList2, arrayList);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static Shader.TileMode m27004d(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }
}
