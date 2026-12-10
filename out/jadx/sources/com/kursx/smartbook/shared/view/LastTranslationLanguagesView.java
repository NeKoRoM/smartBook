package com.kursx.smartbook.shared.view;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewGroupKt;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/view/LastTranslationLanguagesView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "language", "Lkotlin/Function0;", "currentLanguage", "Lkotlin/Function1;", "changeLanguage", "c", "(Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/prefs/Preferences;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "maxWidth", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LastTranslationLanguagesView extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int maxWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LastTranslationLanguagesView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LastTranslationLanguagesView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.maxWidth = Resources.getSystem().getDisplayMetrics().widthPixels / 2;
    }

    public /* synthetic */ LastTranslationLanguagesView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m108949d(Function0 function0, Function1 function1, TextView textView, View view) {
        String str = (String) function0.invoke();
        Locale locale = Locale.ROOT;
        String upperCase = str.toUpperCase(locale);
        Intrinsics.m151743i(upperCase, "toUpperCase(...)");
        SpannableString spannableString = new SpannableString(upperCase);
        spannableString.setSpan(new UnderlineSpan(), 0, str.length(), 0);
        String lowerCase = ViewExtensionsKt.m108775H(textView).toLowerCase(locale);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        function1.invoke(lowerCase);
        textView.setText(spannableString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m108950e(LastTranslationLanguagesView lastTranslationLanguagesView, TextView textView, Preferences preferences, View view) {
        lastTranslationLanguagesView.removeView(textView);
        SBKey.TRANSLATION_LANGUAGE_SELECTION_HISTORY translation_language_selection_history = SBKey.TRANSLATION_LANGUAGE_SELECTION_HISTORY.f112731c;
        List listM104928r = Preferences.m104928r(preferences, translation_language_selection_history, null, 2, null);
        String lowerCase = ViewExtensionsKt.m108775H(textView).toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        preferences.m104931C(translation_language_selection_history, CollectionsKt.m151091E0(CollectionsKt.m151103Q0(listM104928r, lowerCase), StringUtils.COMMA, null, null, 0, null, null, 62, null));
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m108951c(Colors colors, final Preferences prefs, String language, final Function0 currentLanguage, final Function1 changeLanguage) {
        Object next;
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(currentLanguage, "currentLanguage");
        Intrinsics.m151744j(changeLanguage, "changeLanguage");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f117452k, (ViewGroup) this, false);
        Intrinsics.m151742h(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        final TextView textView = (TextView) viewInflate;
        Context context = getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        textView.setTextColor(colors.m108899c(context));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LastTranslationLanguagesView.m108949d(currentLanguage, changeLanguage, textView, view);
            }
        });
        textView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.shared.view.e
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return LastTranslationLanguagesView.m108950e(this.f118434b, textView, prefs, view);
            }
        });
        String upperCase = language.toUpperCase(Locale.ROOT);
        Intrinsics.m151743i(upperCase, "toUpperCase(...)");
        SpannableString spannableString = new SpannableString(upperCase);
        spannableString.setSpan(new UnderlineSpan(), 0, language.length(), 0);
        textView.setText(spannableString);
        Iterator f180295a = ViewGroupKt.m28099b(this).getF180295a();
        while (true) {
            if (!f180295a.hasNext()) {
                next = null;
                break;
            }
            next = f180295a.next();
            View view = (View) next;
            if ((view instanceof TextView) && StringsKt.m157954A(ViewExtensionsKt.m108775H((TextView) view), language, true)) {
                break;
            }
        }
        View view2 = (View) next;
        if (view2 != null) {
            removeView(view2);
        }
        addView(textView, 0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int measuredWidth = getMeasuredWidth();
        int i3 = this.maxWidth;
        if (measuredWidth > i3) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), heightMeasureSpec);
        }
    }
}
