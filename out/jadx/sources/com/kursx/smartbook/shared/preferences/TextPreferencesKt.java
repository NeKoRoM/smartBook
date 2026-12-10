package com.kursx.smartbook.shared.preferences;

import android.graphics.Typeface;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroid/widget/TextView;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "textPreferences", "", "a", "(Landroid/widget/TextView;Lcom/kursx/smartbook/shared/preferences/TextPreferences;)V", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextPreferencesKt {
    /* JADX INFO: renamed from: a */
    public static final void m108915a(TextView textView, TextPreferences textPreferences) {
        Float size;
        Typeface typeface;
        Integer color;
        Intrinsics.m151744j(textView, "<this>");
        if (textPreferences != null && (color = textPreferences.getColor()) != null) {
            textView.setTextColor(color.intValue());
        }
        if (textPreferences != null && (typeface = textPreferences.getTypeface()) != null) {
            textView.setTypeface(typeface);
        }
        if (textPreferences == null || (size = textPreferences.getSize()) == null) {
            return;
        }
        textView.setTextSize(size.floatValue());
    }
}
