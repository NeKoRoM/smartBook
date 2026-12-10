package androidx.core.text;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"InlinedApi"})
public final class HtmlCompat {

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Spanned m27577a(String str, int i3) {
            return Html.fromHtml(str, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Spanned m27578b(String str, int i3, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i3, imageGetter, tagHandler);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static String m27579c(Spanned spanned, int i3) {
            return Html.toHtml(spanned, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Spanned m27576a(String str, int i3) {
        return Build.VERSION.SDK_INT >= 24 ? Api24Impl.m27577a(str, i3) : Html.fromHtml(str);
    }
}
