package androidx.core.text.util;

import android.text.Spannable;
import android.text.util.Linkify;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Comparator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class LinkifyCompat {

    /* JADX INFO: renamed from: a */
    private static final String[] f35830a = new String[0];

    /* JADX INFO: renamed from: b */
    private static final Comparator f35831b = new Comparator() { // from class: androidx.core.text.util.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return LinkifyCompat.m27624b((LinkifyCompat.LinkSpec) obj, (LinkifyCompat.LinkSpec) obj2);
        }
    };

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27625a(TextView textView, Pattern pattern, String str, String[] strArr, Linkify.MatchFilter matchFilter, Linkify.TransformFilter transformFilter) {
            Linkify.addLinks(textView, pattern, str, strArr, matchFilter, transformFilter);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m27626b(Spannable spannable, Pattern pattern, String str, String[] strArr, Linkify.MatchFilter matchFilter, Linkify.TransformFilter transformFilter) {
            return Linkify.addLinks(spannable, pattern, str, strArr, matchFilter, transformFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class LinkSpec {

        /* JADX INFO: renamed from: a */
        int f35832a;

        /* JADX INFO: renamed from: b */
        int f35833b;
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface LinkifyMask {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m27624b(LinkSpec linkSpec, LinkSpec linkSpec2) {
        int i3 = linkSpec.f35832a;
        int i4 = linkSpec2.f35832a;
        if (i3 < i4) {
            return -1;
        }
        if (i3 > i4) {
            return 1;
        }
        return Integer.compare(linkSpec2.f35833b, linkSpec.f35833b);
    }
}
