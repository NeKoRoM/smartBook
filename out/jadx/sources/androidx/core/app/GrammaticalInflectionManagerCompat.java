package androidx.core.app;

import android.app.GrammaticalInflectionManager;
import android.content.Context;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
public final class GrammaticalInflectionManagerCompat {

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m26429a(Context context) {
            return m26430b(context).getApplicationGrammaticalGender();
        }

        /* JADX INFO: renamed from: b */
        private static GrammaticalInflectionManager m26430b(Context context) {
            return (GrammaticalInflectionManager) context.getSystemService(GrammaticalInflectionManager.class);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m26431c(Context context, int i3) {
            m26430b(context).setRequestedApplicationGrammaticalGender(i3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface GrammaticalGender {
    }
}
