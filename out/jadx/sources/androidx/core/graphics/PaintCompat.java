package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.util.Pair;

/* JADX INFO: loaded from: classes7.dex */
public final class PaintCompat {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f35488a = new ThreadLocal();

    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m27098a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27099a(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m27096a(Paint paint, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m27098a(paint, str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float fMeasureText = paint.measureText("\udfffd");
        float fMeasureText2 = paint.measureText("m");
        float fMeasureText3 = paint.measureText(str);
        float fMeasureText4 = 0.0f;
        if (fMeasureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (fMeasureText3 > fMeasureText2 * 2.0f) {
                return false;
            }
            int i3 = 0;
            while (i3 < length) {
                int iCharCount = Character.charCount(str.codePointAt(i3)) + i3;
                fMeasureText4 += paint.measureText(str, i3, iCharCount);
                i3 = iCharCount;
            }
            if (fMeasureText3 >= fMeasureText4) {
                return false;
            }
        }
        if (fMeasureText3 != fMeasureText) {
            return true;
        }
        Pair pairM27097b = m27097b();
        paint.getTextBounds("\udfffd", 0, 2, (Rect) pairM27097b.f35869a);
        paint.getTextBounds(str, 0, length, (Rect) pairM27097b.f35870b);
        return !((Rect) pairM27097b.f35869a).equals(pairM27097b.f35870b);
    }

    /* JADX INFO: renamed from: b */
    private static Pair m27097b() {
        ThreadLocal threadLocal = f35488a;
        Pair pair = (Pair) threadLocal.get();
        if (pair == null) {
            Pair pair2 = new Pair(new Rect(), new Rect());
            threadLocal.set(pair2);
            return pair2;
        }
        ((Rect) pair.f35869a).setEmpty();
        ((Rect) pair.f35870b).setEmpty();
        return pair;
    }
}
