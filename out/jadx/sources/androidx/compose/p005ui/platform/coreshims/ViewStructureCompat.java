package androidx.compose.p005ui.platform.coreshims;

import android.os.Build;
import android.os.Bundle;
import android.view.ViewStructure;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class ViewStructureCompat {

    /* JADX INFO: renamed from: a */
    private final Object f29419a;

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Bundle m21537a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m21538b(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m21539c(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m21540d(ViewStructure viewStructure, int i3, int i4, int i5, int i6, int i7, int i8) {
            viewStructure.setDimens(i3, i4, i5, i6, i7, i8);
        }

        /* JADX INFO: renamed from: e */
        static void m21541e(ViewStructure viewStructure, int i3, String str, String str2, String str3) {
            viewStructure.setId(i3, str, str2, str3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m21542f(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static void m21543g(ViewStructure viewStructure, float f3, int i3, int i4, int i5) {
            viewStructure.setTextStyle(f3, i3, i4, i5);
        }
    }

    private ViewStructureCompat(ViewStructure viewStructure) {
        this.f29419a = viewStructure;
    }

    /* JADX INFO: renamed from: i */
    public static ViewStructureCompat m21528i(ViewStructure viewStructure) {
        return new ViewStructureCompat(viewStructure);
    }

    /* JADX INFO: renamed from: a */
    public Bundle m21529a() {
        if (Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m21537a(AbstractC1704c.m21546a(this.f29419a));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m21530b(String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m21538b(AbstractC1704c.m21546a(this.f29419a), str);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m21531c(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m21539c(AbstractC1704c.m21546a(this.f29419a), charSequence);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m21532d(int i3, int i4, int i5, int i6, int i7, int i8) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m21540d(AbstractC1704c.m21546a(this.f29419a), i3, i4, i5, i6, i7, i8);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m21533e(int i3, String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m21541e(AbstractC1704c.m21546a(this.f29419a), i3, str, str2, str3);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m21534f(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m21542f(AbstractC1704c.m21546a(this.f29419a), charSequence);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m21535g(float f3, int i3, int i4, int i5) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m21543g(AbstractC1704c.m21546a(this.f29419a), f3, i3, i4, i5);
        }
    }

    /* JADX INFO: renamed from: h */
    public ViewStructure m21536h() {
        return AbstractC1704c.m21546a(this.f29419a);
    }
}
