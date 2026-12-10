package ru.yoomoney.sdk.gui.utils.extensions;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroid/content/res/TypedArray;", "Landroid/content/Context;", "context", "", "index", "Landroid/graphics/drawable/Drawable;", "a", "(Landroid/content/res/TypedArray;Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmName
public final class TypedArrayExtensions {
    /* JADX INFO: renamed from: a */
    public static final Drawable m166270a(TypedArray typedArray, Context context, int i3) {
        Intrinsics.m151744j(typedArray, "<this>");
        Intrinsics.m151744j(context, "context");
        Integer numValueOf = Integer.valueOf(typedArray.getResourceId(i3, -1));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return AppCompatResources.m875b(context, numValueOf.intValue());
        }
        return null;
    }
}
