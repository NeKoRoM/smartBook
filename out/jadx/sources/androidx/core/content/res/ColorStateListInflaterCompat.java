package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.RestrictTo;
import androidx.core.R;
import androidx.core.math.MathUtils;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public final class ColorStateListInflaterCompat {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f35405a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static ColorStateList m26961a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m26962b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m26962b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return m26965e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    /* JADX INFO: renamed from: c */
    private static TypedValue m26963c() {
        ThreadLocal threadLocal = f35405a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m26964d(Resources resources, int i3, Resources.Theme theme) {
        try {
            return m26961a(resources, resources.getXml(i3), theme);
        } catch (Exception e3) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private static ColorStateList m26965e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i3 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrM27005a = new int[20];
        int i4 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i3 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM26968h = m26968h(resources, theme, attributeSet, R.styleable.f35062b);
                int resourceId = typedArrayM26968h.getResourceId(R.styleable.f35063c, -1);
                if (resourceId == -1 || m26966f(resources, resourceId)) {
                    color = typedArrayM26968h.getColor(R.styleable.f35063c, -65281);
                } else {
                    try {
                        color = m26961a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayM26968h.getColor(R.styleable.f35063c, -65281);
                    }
                }
                float f3 = 1.0f;
                if (typedArrayM26968h.hasValue(R.styleable.f35064d)) {
                    f3 = typedArrayM26968h.getFloat(R.styleable.f35064d, 1.0f);
                } else if (typedArrayM26968h.hasValue(R.styleable.f35066f)) {
                    f3 = typedArrayM26968h.getFloat(R.styleable.f35066f, 1.0f);
                }
                float f4 = (Build.VERSION.SDK_INT < 31 || !typedArrayM26968h.hasValue(R.styleable.f35065e)) ? typedArrayM26968h.getFloat(R.styleable.f35067g, -1.0f) : typedArrayM26968h.getFloat(R.styleable.f35065e, -1.0f);
                typedArrayM26968h.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i5 = 0;
                for (int i6 = 0; i6 < attributeCount; i6++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i6);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.f34950a && attributeNameResource != R.attr.f34951b) {
                        int i7 = i5 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i6, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i5] = attributeNameResource;
                        i5 = i7;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i5);
                iArrM27005a = GrowingArrayUtils.m27005a(iArrM27005a, i4, m26967g(color, f3, f4));
                iArr = (int[][]) GrowingArrayUtils.m27006b(iArr, i4, iArrTrimStateSet);
                i4++;
            }
            i3 = 1;
        }
        int[] iArr3 = new int[i4];
        int[][] iArr4 = new int[i4][];
        System.arraycopy(iArrM27005a, 0, iArr3, 0, i4);
        System.arraycopy(iArr, 0, iArr4, 0, i4);
        return new ColorStateList(iArr4, iArr3);
    }

    /* JADX INFO: renamed from: f */
    private static boolean m26966f(Resources resources, int i3) {
        TypedValue typedValueM26963c = m26963c();
        resources.getValue(i3, typedValueM26963c, true);
        int i4 = typedValueM26963c.type;
        return i4 >= 28 && i4 <= 31;
    }

    /* JADX INFO: renamed from: g */
    private static int m26967g(int i3, float f3, float f4) {
        boolean z2 = f4 >= 0.0f && f4 <= 100.0f;
        if (f3 == 1.0f && !z2) {
            return i3;
        }
        int iM27402b = MathUtils.m27402b((int) ((Color.alpha(i3) * f3) + 0.5f), 0, 255);
        if (z2) {
            CamColor camColorM26938c = CamColor.m26938c(i3);
            i3 = CamColor.m26942m(camColorM26938c.m26948j(), camColorM26938c.m26947i(), f4);
        }
        return (i3 & 16777215) | (iM27402b << 24);
    }

    /* JADX INFO: renamed from: h */
    private static TypedArray m26968h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
