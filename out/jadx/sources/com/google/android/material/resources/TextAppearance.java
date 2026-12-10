package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.ResourcesCompat;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class TextAppearance {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f84088a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f84089b;

    /* JADX INFO: renamed from: c */
    public final ColorStateList f84090c;

    /* JADX INFO: renamed from: d */
    public final String f84091d;

    /* JADX INFO: renamed from: e */
    public final int f84092e;

    /* JADX INFO: renamed from: f */
    public final int f84093f;

    /* JADX INFO: renamed from: g */
    public final boolean f84094g;

    /* JADX INFO: renamed from: h */
    public final float f84095h;

    /* JADX INFO: renamed from: i */
    public final float f84096i;

    /* JADX INFO: renamed from: j */
    public final float f84097j;

    /* JADX INFO: renamed from: k */
    public final boolean f84098k;

    /* JADX INFO: renamed from: l */
    public final float f84099l;

    /* JADX INFO: renamed from: m */
    private ColorStateList f84100m;

    /* JADX INFO: renamed from: n */
    private float f84101n;

    /* JADX INFO: renamed from: o */
    private final int f84102o;

    /* JADX INFO: renamed from: p */
    private boolean f84103p = false;

    /* JADX INFO: renamed from: q */
    private Typeface f84104q;

    public TextAppearance(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, R.styleable.f81696H7);
        m77362l(typedArrayObtainStyledAttributes.getDimension(R.styleable.f81707I7, 0.0f));
        m77361k(MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81740L7));
        this.f84088a = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81751M7);
        this.f84089b = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81762N7);
        this.f84092e = typedArrayObtainStyledAttributes.getInt(R.styleable.f81729K7, 0);
        this.f84093f = typedArrayObtainStyledAttributes.getInt(R.styleable.f81718J7, 1);
        int iM77345g = MaterialResources.m77345g(typedArrayObtainStyledAttributes, R.styleable.f81823T7, R.styleable.f81813S7);
        this.f84102o = typedArrayObtainStyledAttributes.getResourceId(iM77345g, 0);
        this.f84091d = typedArrayObtainStyledAttributes.getString(iM77345g);
        this.f84094g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81833U7, false);
        this.f84090c = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81773O7);
        this.f84095h = typedArrayObtainStyledAttributes.getFloat(R.styleable.f81783P7, 0.0f);
        this.f84096i = typedArrayObtainStyledAttributes.getFloat(R.styleable.f81793Q7, 0.0f);
        this.f84097j = typedArrayObtainStyledAttributes.getFloat(R.styleable.f81803R7, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i3, R.styleable.f81820T4);
        this.f84098k = typedArrayObtainStyledAttributes2.hasValue(R.styleable.f81830U4);
        this.f84099l = typedArrayObtainStyledAttributes2.getFloat(R.styleable.f81830U4, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: d */
    private void m77353d() {
        String str;
        if (this.f84104q == null && (str = this.f84091d) != null) {
            this.f84104q = Typeface.create(str, this.f84092e);
        }
        if (this.f84104q == null) {
            int i3 = this.f84093f;
            if (i3 == 1) {
                this.f84104q = Typeface.SANS_SERIF;
            } else if (i3 == 2) {
                this.f84104q = Typeface.SERIF;
            } else if (i3 != 3) {
                this.f84104q = Typeface.DEFAULT;
            } else {
                this.f84104q = Typeface.MONOSPACE;
            }
            this.f84104q = Typeface.create(this.f84104q, this.f84092e);
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m77354m(Context context) {
        if (TextAppearanceConfig.m77366a()) {
            return true;
        }
        int i3 = this.f84102o;
        return (i3 != 0 ? ResourcesCompat.m27010c(context, i3) : null) != null;
    }

    /* JADX INFO: renamed from: e */
    public Typeface m77355e() {
        m77353d();
        return this.f84104q;
    }

    /* JADX INFO: renamed from: f */
    public Typeface m77356f(Context context) {
        if (this.f84103p) {
            return this.f84104q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM27015h = ResourcesCompat.m27015h(context, this.f84102o);
                this.f84104q = typefaceM27015h;
                if (typefaceM27015h != null) {
                    this.f84104q = Typeface.create(typefaceM27015h, this.f84092e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e3) {
                Log.d("TextAppearance", "Error loading font " + this.f84091d, e3);
            }
        }
        m77353d();
        this.f84103p = true;
        return this.f84104q;
    }

    /* JADX INFO: renamed from: g */
    public void m77357g(final Context context, final TextPaint textPaint, final TextAppearanceFontCallback textAppearanceFontCallback) {
        m77365p(context, textPaint, m77355e());
        m77358h(context, new TextAppearanceFontCallback() { // from class: com.google.android.material.resources.TextAppearance.2
            @Override // com.google.android.material.resources.TextAppearanceFontCallback
            /* JADX INFO: renamed from: a */
            public void mo75659a(int i3) {
                textAppearanceFontCallback.mo75659a(i3);
            }

            @Override // com.google.android.material.resources.TextAppearanceFontCallback
            /* JADX INFO: renamed from: b */
            public void mo75660b(Typeface typeface, boolean z2) {
                TextAppearance.this.m77365p(context, textPaint, typeface);
                textAppearanceFontCallback.mo75660b(typeface, z2);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public void m77358h(Context context, final TextAppearanceFontCallback textAppearanceFontCallback) {
        if (m77354m(context)) {
            m77356f(context);
        } else {
            m77353d();
        }
        int i3 = this.f84102o;
        if (i3 == 0) {
            this.f84103p = true;
        }
        if (this.f84103p) {
            textAppearanceFontCallback.mo75660b(this.f84104q, true);
            return;
        }
        try {
            ResourcesCompat.m27017j(context, i3, new ResourcesCompat.FontCallback() { // from class: com.google.android.material.resources.TextAppearance.1
                @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                /* JADX INFO: renamed from: h */
                public void m27031f(int i4) {
                    TextAppearance.this.f84103p = true;
                    textAppearanceFontCallback.mo75659a(i4);
                }

                @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                /* JADX INFO: renamed from: i */
                public void m27032g(Typeface typeface) {
                    TextAppearance textAppearance = TextAppearance.this;
                    textAppearance.f84104q = Typeface.create(typeface, textAppearance.f84092e);
                    TextAppearance.this.f84103p = true;
                    textAppearanceFontCallback.mo75660b(TextAppearance.this.f84104q, false);
                }
            }, null);
        } catch (Resources.NotFoundException unused) {
            this.f84103p = true;
            textAppearanceFontCallback.mo75659a(1);
        } catch (Exception e3) {
            Log.d("TextAppearance", "Error loading font " + this.f84091d, e3);
            this.f84103p = true;
            textAppearanceFontCallback.mo75659a(-3);
        }
    }

    /* JADX INFO: renamed from: i */
    public ColorStateList m77359i() {
        return this.f84100m;
    }

    /* JADX INFO: renamed from: j */
    public float m77360j() {
        return this.f84101n;
    }

    /* JADX INFO: renamed from: k */
    public void m77361k(ColorStateList colorStateList) {
        this.f84100m = colorStateList;
    }

    /* JADX INFO: renamed from: l */
    public void m77362l(float f3) {
        this.f84101n = f3;
    }

    /* JADX INFO: renamed from: n */
    public void m77363n(Context context, TextPaint textPaint, TextAppearanceFontCallback textAppearanceFontCallback) {
        m77364o(context, textPaint, textAppearanceFontCallback);
        ColorStateList colorStateList = this.f84100m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f3 = this.f84097j;
        float f4 = this.f84095h;
        float f5 = this.f84096i;
        ColorStateList colorStateList2 = this.f84090c;
        textPaint.setShadowLayer(f3, f4, f5, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* JADX INFO: renamed from: o */
    public void m77364o(Context context, TextPaint textPaint, TextAppearanceFontCallback textAppearanceFontCallback) {
        if (m77354m(context)) {
            m77365p(context, textPaint, m77356f(context));
        } else {
            m77357g(context, textPaint, textAppearanceFontCallback);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m77365p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceM77367a = TypefaceUtils.m77367a(context, typeface);
        if (typefaceM77367a != null) {
            typeface = typefaceM77367a;
        }
        textPaint.setTypeface(typeface);
        int i3 = this.f84092e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i3 & 1) != 0);
        textPaint.setTextSkewX((i3 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f84101n);
        if (this.f84098k) {
            textPaint.setLetterSpacing(this.f84099l);
        }
    }
}
