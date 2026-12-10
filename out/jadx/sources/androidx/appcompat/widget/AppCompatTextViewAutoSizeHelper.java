package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
class AppCompatTextViewAutoSizeHelper {

    /* JADX INFO: renamed from: l */
    private static final RectF f3205l = new RectF();

    /* JADX INFO: renamed from: m */
    private static ConcurrentHashMap f3206m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: n */
    private static ConcurrentHashMap f3207n = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private int f3208a = 0;

    /* JADX INFO: renamed from: b */
    private boolean f3209b = false;

    /* JADX INFO: renamed from: c */
    private float f3210c = -1.0f;

    /* JADX INFO: renamed from: d */
    private float f3211d = -1.0f;

    /* JADX INFO: renamed from: e */
    private float f3212e = -1.0f;

    /* JADX INFO: renamed from: f */
    private int[] f3213f = new int[0];

    /* JADX INFO: renamed from: g */
    private boolean f3214g = false;

    /* JADX INFO: renamed from: h */
    private TextPaint f3215h;

    /* JADX INFO: renamed from: i */
    private final TextView f3216i;

    /* JADX INFO: renamed from: j */
    private final Context f3217j;

    /* JADX INFO: renamed from: k */
    private final Impl f3218k;

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static final class Api16Impl {
        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static StaticLayout m1549a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i3, @NonNull TextView textView, @NonNull TextPaint textPaint) {
            return new StaticLayout(charSequence, textPaint, i3, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m1550b(@NonNull TextView textView) {
            return textView.getMaxLines();
        }
    }

    @RequiresApi
    private static final class Api18Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m1551a(@NonNull View view) {
            return view.isInLayout();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static final class Api23Impl {
        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static StaticLayout m1552a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i3, int i4, @NonNull TextView textView, @NonNull TextPaint textPaint, @NonNull Impl impl) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i3);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i4 == -1) {
                i4 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i4);
            try {
                impl.mo1553a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    private static class Impl {
        Impl() {
        }

        /* JADX INFO: renamed from: a */
        void mo1553a(StaticLayout.Builder builder, TextView textView) {
        }

        /* JADX INFO: renamed from: b */
        boolean mo1554b(TextView textView) {
            return ((Boolean) AppCompatTextViewAutoSizeHelper.m1527m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static class Impl23 extends Impl {
        Impl23() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl
        /* JADX INFO: renamed from: a */
        void mo1553a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) AppCompatTextViewAutoSizeHelper.m1527m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private static class Impl29 extends Impl23 {
        Impl29() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl23, androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl
        /* JADX INFO: renamed from: a */
        void mo1553a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl
        /* JADX INFO: renamed from: b */
        boolean mo1554b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    AppCompatTextViewAutoSizeHelper(TextView textView) {
        this.f3216i = textView;
        this.f3217j = textView.getContext();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            this.f3218k = new Impl29();
        } else if (i3 >= 23) {
            this.f3218k = new Impl23();
        } else {
            this.f3218k = new Impl();
        }
    }

    /* JADX INFO: renamed from: b */
    private int[] m1523b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i3 : iArr) {
            if (i3 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i3)) < 0) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = ((Integer) arrayList.get(i4)).intValue();
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: c */
    private void m1524c() {
        this.f3208a = 0;
        this.f3211d = -1.0f;
        this.f3212e = -1.0f;
        this.f3210c = -1.0f;
        this.f3213f = new int[0];
        this.f3209b = false;
    }

    /* JADX INFO: renamed from: e */
    private int m1525e(RectF rectF) {
        int length = this.f3213f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i3 = 1;
        int i4 = length - 1;
        int i5 = 0;
        while (i3 <= i4) {
            int i6 = (i3 + i4) / 2;
            if (m1532x(this.f3213f[i6], rectF)) {
                int i7 = i6 + 1;
                i5 = i3;
                i3 = i7;
            } else {
                i5 = i6 - 1;
                i4 = i5;
            }
        }
        return this.f3213f[i5];
    }

    /* JADX INFO: renamed from: k */
    private static Method m1526k(String str) {
        try {
            Method declaredMethod = (Method) f3206m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                f3206m.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e3) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    static Object m1527m(Object obj, String str, Object obj2) {
        try {
            return m1526k(str).invoke(obj, null);
        } catch (Exception e3) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e3);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: s */
    private void m1528s(float f3) {
        if (f3 != this.f3216i.getPaint().getTextSize()) {
            this.f3216i.getPaint().setTextSize(f3);
            boolean zM1551a = Api18Impl.m1551a(this.f3216i);
            if (this.f3216i.getLayout() != null) {
                this.f3209b = false;
                try {
                    Method methodM1526k = m1526k("nullLayouts");
                    if (methodM1526k != null) {
                        methodM1526k.invoke(this.f3216i, null);
                    }
                } catch (Exception e3) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e3);
                }
                if (zM1551a) {
                    this.f3216i.forceLayout();
                } else {
                    this.f3216i.requestLayout();
                }
                this.f3216i.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private boolean m1529u() {
        if (m1533y() && this.f3208a == 1) {
            if (!this.f3214g || this.f3213f.length == 0) {
                int iFloor = ((int) Math.floor((this.f3212e - this.f3211d) / this.f3210c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i3 = 0; i3 < iFloor; i3++) {
                    iArr[i3] = Math.round(this.f3211d + (i3 * this.f3210c));
                }
                this.f3213f = m1523b(iArr);
            }
            this.f3209b = true;
        } else {
            this.f3209b = false;
        }
        return this.f3209b;
    }

    /* JADX INFO: renamed from: v */
    private void m1530v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = typedArray.getDimensionPixelSize(i3, -1);
            }
            this.f3213f = m1523b(iArr);
            m1531w();
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m1531w() {
        int[] iArr = this.f3213f;
        int length = iArr.length;
        boolean z2 = length > 0;
        this.f3214g = z2;
        if (z2) {
            this.f3208a = 1;
            this.f3211d = iArr[0];
            this.f3212e = iArr[length - 1];
            this.f3210c = -1.0f;
        }
        return z2;
    }

    /* JADX INFO: renamed from: x */
    private boolean m1532x(int i3, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f3216i.getText();
        TransformationMethod transformationMethod = this.f3216i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f3216i)) != null) {
            text = transformation;
        }
        int iM1550b = Api16Impl.m1550b(this.f3216i);
        m1542l(i3);
        StaticLayout staticLayoutM1536d = m1536d(text, (Layout.Alignment) m1527m(this.f3216i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), iM1550b);
        return (iM1550b == -1 || (staticLayoutM1536d.getLineCount() <= iM1550b && staticLayoutM1536d.getLineEnd(staticLayoutM1536d.getLineCount() - 1) == text.length())) && ((float) staticLayoutM1536d.getHeight()) <= rectF.bottom;
    }

    /* JADX INFO: renamed from: y */
    private boolean m1533y() {
        return !(this.f3216i instanceof AppCompatEditText);
    }

    /* JADX INFO: renamed from: z */
    private void m1534z(float f3, float f4, float f5) {
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f3 + "px) is less or equal to (0px)");
        }
        if (f4 <= f3) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f4 + "px) is less or equal to minimum auto-size text size (" + f3 + "px)");
        }
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f5 + "px) is less or equal to (0px)");
        }
        this.f3208a = 1;
        this.f3211d = f3;
        this.f3212e = f4;
        this.f3210c = f5;
        this.f3214g = false;
    }

    /* JADX INFO: renamed from: a */
    void m1535a() {
        if (m1543n()) {
            if (this.f3209b) {
                if (this.f3216i.getMeasuredHeight() <= 0 || this.f3216i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f3218k.mo1554b(this.f3216i) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : (this.f3216i.getMeasuredWidth() - this.f3216i.getTotalPaddingLeft()) - this.f3216i.getTotalPaddingRight();
                int height = (this.f3216i.getHeight() - this.f3216i.getCompoundPaddingBottom()) - this.f3216i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f3205l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM1525e = m1525e(rectF);
                        if (fM1525e != this.f3216i.getTextSize()) {
                            m1548t(0, fM1525e);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f3209b = true;
        }
    }

    /* JADX INFO: renamed from: d */
    StaticLayout m1536d(CharSequence charSequence, Layout.Alignment alignment, int i3, int i4) {
        return Build.VERSION.SDK_INT >= 23 ? Api23Impl.m1552a(charSequence, alignment, i3, i4, this.f3216i, this.f3215h, this.f3218k) : Api16Impl.m1549a(charSequence, alignment, i3, this.f3216i, this.f3215h);
    }

    /* JADX INFO: renamed from: f */
    int m1537f() {
        return Math.round(this.f3212e);
    }

    /* JADX INFO: renamed from: g */
    int m1538g() {
        return Math.round(this.f3211d);
    }

    /* JADX INFO: renamed from: h */
    int m1539h() {
        return Math.round(this.f3210c);
    }

    /* JADX INFO: renamed from: i */
    int[] m1540i() {
        return this.f3213f;
    }

    /* JADX INFO: renamed from: j */
    int m1541j() {
        return this.f3208a;
    }

    /* JADX INFO: renamed from: l */
    void m1542l(int i3) {
        TextPaint textPaint = this.f3215h;
        if (textPaint == null) {
            this.f3215h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f3215h.set(this.f3216i.getPaint());
        this.f3215h.setTextSize(i3);
    }

    /* JADX INFO: renamed from: n */
    boolean m1543n() {
        return m1533y() && this.f3208a != 0;
    }

    /* JADX INFO: renamed from: o */
    void m1544o(AttributeSet attributeSet, int i3) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f3217j.obtainStyledAttributes(attributeSet, R.styleable.f2037i0, i3, 0);
        TextView textView = this.f3216i;
        ViewCompat.m27954u0(textView, textView.getContext(), R.styleable.f2037i0, attributeSet, typedArrayObtainStyledAttributes, i3, 0);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f2062n0)) {
            this.f3208a = typedArrayObtainStyledAttributes.getInt(R.styleable.f2062n0, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(R.styleable.f2057m0) ? typedArrayObtainStyledAttributes.getDimension(R.styleable.f2057m0, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.f2047k0) ? typedArrayObtainStyledAttributes.getDimension(R.styleable.f2047k0, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(R.styleable.f2042j0) ? typedArrayObtainStyledAttributes.getDimension(R.styleable.f2042j0, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f2052l0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f2052l0, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m1530v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!m1533y()) {
            this.f3208a = 0;
            return;
        }
        if (this.f3208a == 1) {
            if (!this.f3214g) {
                DisplayMetrics displayMetrics = this.f3217j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m1534z(dimension2, dimension3, dimension);
            }
            m1529u();
        }
    }

    /* JADX INFO: renamed from: p */
    void m1545p(int i3, int i4, int i5, int i6) {
        if (m1533y()) {
            DisplayMetrics displayMetrics = this.f3217j.getResources().getDisplayMetrics();
            m1534z(TypedValue.applyDimension(i6, i3, displayMetrics), TypedValue.applyDimension(i6, i4, displayMetrics), TypedValue.applyDimension(i6, i5, displayMetrics));
            if (m1529u()) {
                m1535a();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    void m1546q(int[] iArr, int i3) {
        if (m1533y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i3 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f3217j.getResources().getDisplayMetrics();
                    for (int i4 = 0; i4 < length; i4++) {
                        iArrCopyOf[i4] = Math.round(TypedValue.applyDimension(i3, iArr[i4], displayMetrics));
                    }
                }
                this.f3213f = m1523b(iArrCopyOf);
                if (!m1531w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f3214g = false;
            }
            if (m1529u()) {
                m1535a();
            }
        }
    }

    /* JADX INFO: renamed from: r */
    void m1547r(int i3) {
        if (m1533y()) {
            if (i3 == 0) {
                m1524c();
                return;
            }
            if (i3 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i3);
            }
            DisplayMetrics displayMetrics = this.f3217j.getResources().getDisplayMetrics();
            m1534z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m1529u()) {
                m1535a();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    void m1548t(int i3, float f3) {
        Context context = this.f3217j;
        m1528s(TypedValue.applyDimension(i3, f3, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
