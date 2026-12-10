package androidx.core.provider;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes12.dex */
public class FontsContractCompat {

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Columns implements BaseColumns {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class FontFamilyResult {

        /* JADX INFO: renamed from: a */
        private final int f35741a;

        /* JADX INFO: renamed from: b */
        private final FontInfo[] f35742b;

        public FontFamilyResult(int i3, FontInfo[] fontInfoArr) {
            this.f35741a = i3;
            this.f35742b = fontInfoArr;
        }

        /* JADX INFO: renamed from: a */
        static FontFamilyResult m27531a(int i3, FontInfo[] fontInfoArr) {
            return new FontFamilyResult(i3, fontInfoArr);
        }

        /* JADX INFO: renamed from: b */
        public FontInfo[] m27532b() {
            return this.f35742b;
        }

        /* JADX INFO: renamed from: c */
        public int m27533c() {
            return this.f35741a;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class FontInfo {

        /* JADX INFO: renamed from: a */
        private final Uri f35743a;

        /* JADX INFO: renamed from: b */
        private final int f35744b;

        /* JADX INFO: renamed from: c */
        private final int f35745c;

        /* JADX INFO: renamed from: d */
        private final boolean f35746d;

        /* JADX INFO: renamed from: e */
        private final int f35747e;

        public FontInfo(Uri uri, int i3, int i4, boolean z2, int i5) {
            this.f35743a = (Uri) Preconditions.m27670h(uri);
            this.f35744b = i3;
            this.f35745c = i4;
            this.f35746d = z2;
            this.f35747e = i5;
        }

        /* JADX INFO: renamed from: a */
        static FontInfo m27534a(Uri uri, int i3, int i4, boolean z2, int i5) {
            return new FontInfo(uri, i3, i4, z2, i5);
        }

        /* JADX INFO: renamed from: b */
        public int m27535b() {
            return this.f35747e;
        }

        /* JADX INFO: renamed from: c */
        public int m27536c() {
            return this.f35744b;
        }

        /* JADX INFO: renamed from: d */
        public Uri m27537d() {
            return this.f35743a;
        }

        /* JADX INFO: renamed from: e */
        public int m27538e() {
            return this.f35745c;
        }

        /* JADX INFO: renamed from: f */
        public boolean m27539f() {
            return this.f35746d;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class FontRequestCallback {

        /* JADX INFO: loaded from: classes12.dex */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface FontRequestFailReason {
        }

        /* JADX INFO: renamed from: a */
        public void mo27129a(int i3) {
        }

        /* JADX INFO: renamed from: b */
        public void mo27130b(Typeface typeface) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m27528a(Context context, CancellationSignal cancellationSignal, FontInfo[] fontInfoArr) {
        return TypefaceCompat.m27123b(context, cancellationSignal, fontInfoArr, 0);
    }

    /* JADX INFO: renamed from: b */
    public static FontFamilyResult m27529b(Context context, CancellationSignal cancellationSignal, FontRequest fontRequest) {
        return FontProvider.m27506e(context, fontRequest, cancellationSignal);
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m27530c(Context context, FontRequest fontRequest, int i3, boolean z2, int i4, Handler handler, FontRequestCallback fontRequestCallback) {
        CallbackWithHandler callbackWithHandler = new CallbackWithHandler(fontRequestCallback, handler);
        return z2 ? FontRequestWorker.m27522e(context, fontRequest, callbackWithHandler, i3, i4) : FontRequestWorker.m27521d(context, fontRequest, i3, null, callbackWithHandler);
    }
}
