package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class TintTypedArray {

    /* JADX INFO: renamed from: a */
    private final Context f3498a;

    /* JADX INFO: renamed from: b */
    private final TypedArray f3499b;

    /* JADX INFO: renamed from: c */
    private TypedValue f3500c;

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m1851a(TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m1852b(TypedArray typedArray, int i3) {
            return typedArray.getType(i3);
        }
    }

    private TintTypedArray(Context context, TypedArray typedArray) {
        this.f3498a = context;
        this.f3499b = typedArray;
    }

    /* JADX INFO: renamed from: t */
    public static TintTypedArray m1828t(Context context, int i3, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(i3, iArr));
    }

    /* JADX INFO: renamed from: u */
    public static TintTypedArray m1829u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* JADX INFO: renamed from: v */
    public static TintTypedArray m1830v(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i4) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr, i3, i4));
    }

    /* JADX INFO: renamed from: a */
    public boolean m1831a(int i3, boolean z2) {
        return this.f3499b.getBoolean(i3, z2);
    }

    /* JADX INFO: renamed from: b */
    public int m1832b(int i3, int i4) {
        return this.f3499b.getColor(i3, i4);
    }

    /* JADX INFO: renamed from: c */
    public ColorStateList m1833c(int i3) {
        int resourceId;
        ColorStateList colorStateListM874a;
        return (!this.f3499b.hasValue(i3) || (resourceId = this.f3499b.getResourceId(i3, 0)) == 0 || (colorStateListM874a = AppCompatResources.m874a(this.f3498a, resourceId)) == null) ? this.f3499b.getColorStateList(i3) : colorStateListM874a;
    }

    /* JADX INFO: renamed from: d */
    public float m1834d(int i3, float f3) {
        return this.f3499b.getDimension(i3, f3);
    }

    /* JADX INFO: renamed from: e */
    public int m1835e(int i3, int i4) {
        return this.f3499b.getDimensionPixelOffset(i3, i4);
    }

    /* JADX INFO: renamed from: f */
    public int m1836f(int i3, int i4) {
        return this.f3499b.getDimensionPixelSize(i3, i4);
    }

    /* JADX INFO: renamed from: g */
    public Drawable m1837g(int i3) {
        int resourceId;
        return (!this.f3499b.hasValue(i3) || (resourceId = this.f3499b.getResourceId(i3, 0)) == 0) ? this.f3499b.getDrawable(i3) : AppCompatResources.m875b(this.f3498a, resourceId);
    }

    /* JADX INFO: renamed from: h */
    public Drawable m1838h(int i3) {
        int resourceId;
        if (!this.f3499b.hasValue(i3) || (resourceId = this.f3499b.getResourceId(i3, 0)) == 0) {
            return null;
        }
        return AppCompatDrawableManager.m1357b().m1362d(this.f3498a, resourceId, true);
    }

    /* JADX INFO: renamed from: i */
    public float m1839i(int i3, float f3) {
        return this.f3499b.getFloat(i3, f3);
    }

    /* JADX INFO: renamed from: j */
    public Typeface m1840j(int i3, int i4, ResourcesCompat.FontCallback fontCallback) {
        int resourceId = this.f3499b.getResourceId(i3, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f3500c == null) {
            this.f3500c = new TypedValue();
        }
        return ResourcesCompat.m27016i(this.f3498a, resourceId, this.f3500c, i4, fontCallback);
    }

    /* JADX INFO: renamed from: k */
    public int m1841k(int i3, int i4) {
        return this.f3499b.getInt(i3, i4);
    }

    /* JADX INFO: renamed from: l */
    public int m1842l(int i3, int i4) {
        return this.f3499b.getInteger(i3, i4);
    }

    /* JADX INFO: renamed from: m */
    public int m1843m(int i3, int i4) {
        return this.f3499b.getLayoutDimension(i3, i4);
    }

    /* JADX INFO: renamed from: n */
    public int m1844n(int i3, int i4) {
        return this.f3499b.getResourceId(i3, i4);
    }

    /* JADX INFO: renamed from: o */
    public String m1845o(int i3) {
        return this.f3499b.getString(i3);
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m1846p(int i3) {
        return this.f3499b.getText(i3);
    }

    /* JADX INFO: renamed from: q */
    public CharSequence[] m1847q(int i3) {
        return this.f3499b.getTextArray(i3);
    }

    /* JADX INFO: renamed from: r */
    public TypedArray m1848r() {
        return this.f3499b;
    }

    /* JADX INFO: renamed from: s */
    public boolean m1849s(int i3) {
        return this.f3499b.hasValue(i3);
    }

    /* JADX INFO: renamed from: w */
    public void m1850w() {
        this.f3499b.recycle();
    }
}
