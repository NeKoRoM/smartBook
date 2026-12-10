package com.afollestad.materialdialogs.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.afollestad.materialdialogs.MaterialDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "", "res", "attr", "Landroid/graphics/Typeface;", "a", "(Lcom/afollestad/materialdialogs/MaterialDialog;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/Typeface;", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;I)Landroid/graphics/Typeface;", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class FontsKt {
    /* JADX INFO: renamed from: a */
    public static final Typeface m43530a(MaterialDialog font, Integer num, Integer num2) {
        Intrinsics.m151745k(font, "$this$font");
        MDUtil.f50860a.m43541b("font", num2, num);
        if (num != null) {
            return m43532c(font.getWindowContext(), num.intValue());
        }
        if (num2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        TypedArray typedArrayObtainStyledAttributes = font.getWindowContext().getTheme().obtainStyledAttributes(new int[]{num2.intValue()});
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            if (resourceId == 0) {
                return null;
            }
            return m43532c(font.getWindowContext(), resourceId);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Typeface m43531b(MaterialDialog materialDialog, Integer num, Integer num2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 2) != 0) {
            num2 = null;
        }
        return m43530a(materialDialog, num, num2);
    }

    /* JADX INFO: renamed from: c */
    private static final Typeface m43532c(Context context, int i3) {
        try {
            return ResourcesCompat.m27015h(context, i3);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
