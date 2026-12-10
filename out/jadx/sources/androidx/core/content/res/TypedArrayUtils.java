package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.RestrictTo;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public class TypedArrayUtils {
    /* JADX INFO: renamed from: a */
    public static boolean m27039a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i3, boolean z2) {
        return !m27048j(xmlPullParser, str) ? z2 : typedArray.getBoolean(i3, z2);
    }

    /* JADX INFO: renamed from: b */
    public static int m27040b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i3, int i4) {
        return !m27048j(xmlPullParser, str) ? i4 : typedArray.getColor(i3, i4);
    }

    /* JADX INFO: renamed from: c */
    public static ColorStateList m27041c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i3) {
        if (!m27048j(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i3, typedValue);
        int i4 = typedValue.type;
        if (i4 != 2) {
            return (i4 < 28 || i4 > 31) ? ColorStateListInflaterCompat.m26964d(typedArray.getResources(), typedArray.getResourceId(i3, 0), theme) : m27042d(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i3 + ": " + typedValue);
    }

    /* JADX INFO: renamed from: d */
    private static ColorStateList m27042d(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    /* JADX INFO: renamed from: e */
    public static ComplexColorCompat m27043e(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i3, int i4) {
        if (m27048j(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i3, typedValue);
            int i5 = typedValue.type;
            if (i5 >= 28 && i5 <= 31) {
                return ComplexColorCompat.m26970b(typedValue.data);
            }
            ComplexColorCompat complexColorCompatM26973g = ComplexColorCompat.m26973g(typedArray.getResources(), typedArray.getResourceId(i3, 0), theme);
            if (complexColorCompatM26973g != null) {
                return complexColorCompatM26973g;
            }
        }
        return ComplexColorCompat.m26970b(i4);
    }

    /* JADX INFO: renamed from: f */
    public static float m27044f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i3, float f3) {
        return !m27048j(xmlPullParser, str) ? f3 : typedArray.getFloat(i3, f3);
    }

    /* JADX INFO: renamed from: g */
    public static int m27045g(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i3, int i4) {
        return !m27048j(xmlPullParser, str) ? i4 : typedArray.getInt(i3, i4);
    }

    /* JADX INFO: renamed from: h */
    public static int m27046h(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i3, int i4) {
        return !m27048j(xmlPullParser, str) ? i4 : typedArray.getResourceId(i3, i4);
    }

    /* JADX INFO: renamed from: i */
    public static String m27047i(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i3) {
        if (m27048j(xmlPullParser, str)) {
            return typedArray.getString(i3);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m27048j(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX INFO: renamed from: k */
    public static TypedArray m27049k(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX INFO: renamed from: l */
    public static TypedValue m27050l(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i3) {
        if (m27048j(xmlPullParser, str)) {
            return typedArray.peekValue(i3);
        }
        return null;
    }
}
