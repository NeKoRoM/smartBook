package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vc */
/* JADX INFO: loaded from: classes3.dex */
public final class C22623vc {

    /* JADX INFO: renamed from: j */
    private static final RectF f159843j = new RectF();

    /* JADX INFO: renamed from: k */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Method> f159844k = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: l */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Field> f159845l = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    private int f159846a = 0;

    /* JADX INFO: renamed from: b */
    private boolean f159847b = false;

    /* JADX INFO: renamed from: c */
    private float f159848c = -1.0f;

    /* JADX INFO: renamed from: d */
    private float f159849d = -1.0f;

    /* JADX INFO: renamed from: e */
    private int[] f159850e = new int[0];

    /* JADX INFO: renamed from: f */
    private TextPaint f159851f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final TextView f159852g;

    /* JADX INFO: renamed from: h */
    private final Context f159853h;

    /* JADX INFO: renamed from: i */
    private final c f159854i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vc$a */
    @RequiresApi
    private static class a extends c {
        a() {
        }

        @Override // com.yandex.mobile.ads.impl.C22623vc.c
        /* JADX INFO: renamed from: a */
        void mo141984a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) C22623vc.m141977a((Object) textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vc$b */
    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static class b extends a {
        b() {
        }

        @Override // com.yandex.mobile.ads.impl.C22623vc.a, com.yandex.mobile.ads.impl.C22623vc.c
        /* JADX INFO: renamed from: a */
        final void mo141984a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // com.yandex.mobile.ads.impl.C22623vc.c
        /* JADX INFO: renamed from: a */
        final boolean mo141985a(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vc$c */
    /* JADX INFO: loaded from: classes7.dex */
    private static class c {
        c() {
        }

        /* JADX INFO: renamed from: a */
        void mo141984a(StaticLayout.Builder builder, TextView textView) {
        }

        /* JADX INFO: renamed from: a */
        boolean mo141985a(TextView textView) {
            return ((Boolean) C22623vc.m141977a((Object) textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    public C22623vc(@NonNull TextView textView) {
        this.f159852g = textView;
        this.f159853h = textView.getContext();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            this.f159854i = new b();
        } else if (i3 >= 23) {
            this.f159854i = new a();
        } else {
            this.f159854i = new c();
        }
    }

    /* JADX INFO: renamed from: a */
    private int m141975a(RectF rectF) {
        byte b3;
        StaticLayout staticLayout;
        CharSequence transformation;
        int length = this.f159850e.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i3 = length - 1;
        int i4 = 0;
        int i5 = 1;
        int i6 = 0;
        while (i5 <= i3) {
            int i7 = (i5 + i3) / 2;
            int i8 = this.f159850e[i7];
            CharSequence text = this.f159852g.getText();
            TransformationMethod transformationMethod = this.f159852g.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f159852g)) != null) {
                text = transformation;
            }
            int i9 = Build.VERSION.SDK_INT;
            int maxLines = this.f159852g.getMaxLines();
            TextPaint textPaint = this.f159851f;
            if (textPaint == null) {
                this.f159851f = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f159851f.set(this.f159852g.getPaint());
            this.f159851f.setTextSize(i8);
            Layout.Alignment alignment = (Layout.Alignment) m141977a((Object) this.f159852g, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
            int iRound = Math.round(rectF.right);
            if (i9 >= 23) {
                StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, i4, text.length(), this.f159851f, iRound);
                builderObtain.setAlignment(alignment).setLineSpacing(this.f159852g.getLineSpacingExtra(), this.f159852g.getLineSpacingMultiplier()).setIncludePad(this.f159852g.getIncludeFontPadding()).setBreakStrategy(this.f159852g.getBreakStrategy()).setHyphenationFrequency(this.f159852g.getHyphenationFrequency()).setMaxLines(maxLines == -1 ? Integer.MAX_VALUE : maxLines);
                try {
                    this.f159854i.mo141984a(builderObtain, this.f159852g);
                } catch (ClassCastException unused) {
                    Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
                }
                staticLayout = builderObtain.build();
                b3 = -1;
            } else {
                b3 = -1;
                staticLayout = new StaticLayout(text, this.f159851f, iRound, alignment, this.f159852g.getLineSpacingMultiplier(), this.f159852g.getLineSpacingExtra(), this.f159852g.getIncludeFontPadding());
            }
            if (maxLines != b3 && (staticLayout.getLineCount() > maxLines || staticLayout.getLineEnd(staticLayout.getLineCount() - 1) != text.length())) {
                i6 = i7 - 1;
                i3 = i6;
                i4 = 0;
            } else if (staticLayout.getHeight() > rectF.bottom) {
                i6 = i7 - 1;
                i3 = i6;
                i4 = 0;
            } else {
                int i10 = i7 + 1;
                i4 = 0;
                i6 = i5;
                i5 = i10;
            }
        }
        return this.f159850e[i6];
    }

    /* JADX INFO: renamed from: a */
    private static Object m141976a(@NonNull TextView textView, @NonNull String str, @NonNull Object obj) {
        try {
            Field fieldM141978a = m141978a(str);
            return fieldM141978a == null ? obj : fieldM141978a.get(textView);
        } catch (IllegalAccessException e3) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e3);
            return obj;
        }
    }

    /* JADX INFO: renamed from: a */
    static <T> T m141977a(@NonNull Object obj, @NonNull String str, @NonNull T t2) {
        try {
            return (T) m141979b(str).invoke(obj, null);
        } catch (Exception e3) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e3);
            return t2;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Field m141978a(@NonNull String str) {
        try {
            ConcurrentHashMap<String, Field> concurrentHashMap = f159845l;
            Field declaredField = concurrentHashMap.get(str);
            if (declaredField == null && (declaredField = TextView.class.getDeclaredField(str)) != null) {
                declaredField.setAccessible(true);
                concurrentHashMap.put(str, declaredField);
            }
            return declaredField;
        } catch (NoSuchFieldException e3) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e3);
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    private static Method m141979b(@NonNull String str) {
        try {
            ConcurrentHashMap<String, Method> concurrentHashMap = f159844k;
            Method declaredMethod = concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e3) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e3);
            return null;
        }
    }

    @RestrictTo
    /* JADX INFO: renamed from: a */
    public final void m141980a() {
        if (m141983b()) {
            if (this.f159847b) {
                if (this.f159852g.getMeasuredHeight() <= 0 || this.f159852g.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f159854i.mo141985a(this.f159852g) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : (this.f159852g.getMeasuredWidth() - this.f159852g.getTotalPaddingLeft()) - this.f159852g.getTotalPaddingRight();
                int height = (this.f159852g.getHeight() - this.f159852g.getCompoundPaddingBottom()) - this.f159852g.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f159843j;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM141975a = m141975a(rectF);
                        if (fM141975a != this.f159852g.getTextSize()) {
                            m141982a(0, fM141975a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f159847b = true;
        }
    }

    @RestrictTo
    /* JADX INFO: renamed from: a */
    public final void m141981a(int i3) {
        if (this.f159852g instanceof EditText) {
            return;
        }
        if (i3 == 0) {
            this.f159846a = 0;
            this.f159849d = -1.0f;
            this.f159848c = -1.0f;
            this.f159850e = new int[0];
            this.f159847b = false;
            return;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException(C22550uc.m141386a("Unknown auto-size text type: ", i3));
        }
        DisplayMetrics displayMetrics = this.f159853h.getResources().getDisplayMetrics();
        float fApplyDimension = TypedValue.applyDimension(2, 12.0f, displayMetrics);
        float fApplyDimension2 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
        if (fApplyDimension <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + fApplyDimension + "px) is less or equal to (0px)");
        }
        if (fApplyDimension2 <= fApplyDimension) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + fApplyDimension2 + "px) is less or equal to minimum auto-size text size (" + fApplyDimension + "px)");
        }
        this.f159846a = 1;
        this.f159849d = fApplyDimension;
        this.f159848c = 1.0f;
        if (this.f159852g instanceof EditText) {
            this.f159847b = false;
        } else {
            int iFloor = ((int) Math.floor((fApplyDimension2 - fApplyDimension) / 1.0f)) + 1;
            int[] iArr = new int[iFloor];
            for (int i4 = 0; i4 < iFloor; i4++) {
                iArr[i4] = Math.round((i4 * this.f159848c) + this.f159849d);
            }
            if (iFloor != 0) {
                Arrays.sort(iArr);
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < iFloor; i5++) {
                    int i6 = iArr[i5];
                    if (i6 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i6)) < 0) {
                        arrayList.add(Integer.valueOf(i6));
                    }
                }
                if (iFloor != arrayList.size()) {
                    int size = arrayList.size();
                    iArr = new int[size];
                    for (int i7 = 0; i7 < size; i7++) {
                        iArr[i7] = ((Integer) arrayList.get(i7)).intValue();
                    }
                }
            }
            this.f159850e = iArr;
            this.f159847b = true;
        }
        if (this.f159847b) {
            m141980a();
        }
    }

    @RestrictTo
    /* JADX INFO: renamed from: a */
    public final void m141982a(int i3, float f3) {
        Context context = this.f159853h;
        float fApplyDimension = TypedValue.applyDimension(i3, f3, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        if (fApplyDimension != this.f159852g.getPaint().getTextSize()) {
            this.f159852g.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = this.f159852g.isInLayout();
            if (this.f159852g.getLayout() != null) {
                this.f159847b = false;
                try {
                    Method methodM141979b = m141979b("nullLayouts");
                    if (methodM141979b != null) {
                        methodM141979b.invoke(this.f159852g, null);
                    }
                } catch (Exception e3) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e3);
                }
                if (zIsInLayout) {
                    this.f159852g.forceLayout();
                } else {
                    this.f159852g.requestLayout();
                }
                this.f159852g.invalidate();
            }
        }
    }

    @RestrictTo
    /* JADX INFO: renamed from: b */
    public final boolean m141983b() {
        return ((this.f159852g instanceof EditText) || this.f159846a == 0) ? false : true;
    }
}
