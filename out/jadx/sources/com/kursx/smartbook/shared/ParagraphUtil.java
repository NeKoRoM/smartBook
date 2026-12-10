package com.kursx.smartbook.shared;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.json.C13474fc;
import com.kursx.smartbook.prefs.InterfacePreferences;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJg\u0010\u0019\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJY\u0010 \u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/shared/ParagraphUtil;", "", "<init>", "()V", "Landroid/widget/TextView;", "textView", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "c", "(Landroid/widget/TextView;Lcom/kursx/smartbook/prefs/Preferences;)V", "", C13474fc.c.f100190b, "Landroid/view/View;", "bookmarkLine", "Landroid/widget/ImageView;", "bookmark", "translate", "play", "playTranslation", "", "isTranslatable", "bookmarkVisible", "startIndent", "endIndent", "a", "(Ljava/lang/String;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;ZZLandroid/view/View;Landroid/view/View;Lcom/kursx/smartbook/prefs/Preferences;)V", "translator", "Landroid/widget/ProgressBar;", NotificationCompat.CATEGORY_PROGRESS, "", "size", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ProgressBar;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/View;Landroid/view/View;I)V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ParagraphUtil {

    /* JADX INFO: renamed from: a */
    public static final ParagraphUtil f117368a = new ParagraphUtil();

    private ParagraphUtil() {
    }

    /* JADX INFO: renamed from: a */
    public final void m108364a(String fileName, View bookmarkLine, ImageView bookmark, ImageView translate, ImageView play, ImageView playTranslation, boolean isTranslatable, boolean bookmarkVisible, View startIndent, View endIndent, Preferences prefs) {
        Intrinsics.m151744j(fileName, "fileName");
        Intrinsics.m151744j(bookmark, "bookmark");
        Intrinsics.m151744j(translate, "translate");
        Intrinsics.m151744j(play, "play");
        Intrinsics.m151744j(playTranslation, "playTranslation");
        Intrinsics.m151744j(startIndent, "startIndent");
        Intrinsics.m151744j(endIndent, "endIndent");
        Intrinsics.m151744j(prefs, "prefs");
        PronunciationPreferences pronunciationPreferences = new PronunciationPreferences(prefs, fileName);
        InterfacePreferences interfacePreferences = new InterfacePreferences(prefs, fileName);
        boolean zM104973d = pronunciationPreferences.m104973d(Boolean.valueOf(isTranslatable));
        boolean z2 = !interfacePreferences.m104873d() && isTranslatable;
        boolean zM104974e = pronunciationPreferences.m104974e();
        if (interfacePreferences.m104872c()) {
            ViewExtensionsKt.m108797r(startIndent);
            ViewExtensionsKt.m108797r(endIndent);
        } else {
            ViewExtensionsKt.m108795p(startIndent);
            ViewExtensionsKt.m108795p(endIndent);
        }
        if (bookmarkVisible) {
            ViewExtensionsKt.m108797r(bookmark);
            if (bookmarkLine != null) {
                ViewExtensionsKt.m108795p(bookmarkLine);
            }
        } else {
            ViewExtensionsKt.m108795p(bookmark);
            if (bookmarkLine != null) {
                ViewExtensionsKt.m108797r(bookmarkLine);
            }
        }
        if (z2) {
            ViewExtensionsKt.m108797r(translate);
        } else {
            ViewExtensionsKt.m108795p(translate);
        }
        if (zM104973d) {
            ViewExtensionsKt.m108797r(play);
        } else {
            ViewExtensionsKt.m108795p(play);
        }
        if (zM104974e) {
            ViewExtensionsKt.m108797r(playTranslation);
        } else {
            ViewExtensionsKt.m108795p(playTranslation);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m108365b(ImageView bookmark, ImageView translate, ImageView translator, ProgressBar progress, ImageView play, ImageView playTranslation, View startIndent, View endIndent, int size) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        Intrinsics.m151744j(bookmark, "bookmark");
        Intrinsics.m151744j(translate, "translate");
        Intrinsics.m151744j(play, "play");
        Intrinsics.m151744j(playTranslation, "playTranslation");
        Intrinsics.m151744j(startIndent, "startIndent");
        Intrinsics.m151744j(endIndent, "endIndent");
        ViewGroup.LayoutParams layoutParams5 = bookmark.getLayoutParams();
        if (layoutParams5 != null) {
            layoutParams5.height = size;
        }
        ViewGroup.LayoutParams layoutParams6 = bookmark.getLayoutParams();
        if (layoutParams6 != null) {
            layoutParams6.width = size;
        }
        if (progress != null && (layoutParams4 = progress.getLayoutParams()) != null) {
            layoutParams4.height = size;
        }
        if (progress != null && (layoutParams3 = progress.getLayoutParams()) != null) {
            layoutParams3.width = size;
        }
        translate.getLayoutParams().height = size;
        translate.getLayoutParams().width = size;
        if (translator != null && (layoutParams2 = translator.getLayoutParams()) != null) {
            layoutParams2.height = size;
        }
        if (translator != null && (layoutParams = translator.getLayoutParams()) != null) {
            layoutParams.width = size;
        }
        play.getLayoutParams().height = size;
        play.getLayoutParams().width = size;
        playTranslation.getLayoutParams().height = size;
        playTranslation.getLayoutParams().width = size;
        playTranslation.getLayoutParams().height = size;
        playTranslation.getLayoutParams().width = size;
        startIndent.getLayoutParams().width = size;
        endIndent.getLayoutParams().width = size;
    }

    /* JADX INFO: renamed from: c */
    public final void m108366c(TextView textView, Preferences prefs) {
        Intrinsics.m151744j(textView, "textView");
        Intrinsics.m151744j(prefs, "prefs");
        KeyValue.Companion companion = KeyValue.INSTANCE;
        int iApplyDimension = (int) TypedValue.applyDimension(1, prefs.m104943d(companion.m104919s()) / 2.0f, textView.getResources().getDisplayMetrics());
        if (!prefs.m104949j(companion.m104921u())) {
            textView.setPadding(0, iApplyDimension, 0, iApplyDimension);
        } else {
            int iM108239a = iApplyDimension + DisplayManager.f117298a.m108239a(5.0d);
            textView.setPadding(0, iM108239a, 0, iM108239a);
        }
    }
}
