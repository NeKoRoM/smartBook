package com.yandex.div.core.widget;

import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.properties.ReadWriteProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u001aA\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0016\b\u0002\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aA\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0016\b\u0002\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "Lkotlin/Function1;", "modifier", "Lkotlin/properties/ReadWriteProperty;", "Landroid/view/View;", "a", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/properties/ReadWriteProperty;", "c", "", "measureSpec", "", "e", "(I)Z", "f", "size", "h", "(I)I", "g", "i", "()I", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ViewsKt {
    /* JADX INFO: renamed from: a */
    public static final ReadWriteProperty m122724a(Object obj, Function1 function1) {
        return new AppearanceAffectingViewProperty(obj, function1);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ReadWriteProperty m122725b(Object obj, Function1 function1, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            function1 = null;
        }
        return m122724a(obj, function1);
    }

    /* JADX INFO: renamed from: c */
    public static final ReadWriteProperty m122726c(Object obj, Function1 function1) {
        return new DimensionAffectingViewProperty(obj, function1);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ReadWriteProperty m122727d(Object obj, Function1 function1, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            function1 = null;
        }
        return m122726c(obj, function1);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m122728e(int i3) {
        return View.MeasureSpec.getMode(i3) == 1073741824;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m122729f(int i3) {
        return View.MeasureSpec.getMode(i3) == 0;
    }

    /* JADX INFO: renamed from: g */
    public static final int m122730g(int i3) {
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: h */
    public static final int m122731h(int i3) {
        return View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
    }

    /* JADX INFO: renamed from: i */
    public static final int m122732i() {
        return View.MeasureSpec.makeMeasureSpec(0, 0);
    }
}
