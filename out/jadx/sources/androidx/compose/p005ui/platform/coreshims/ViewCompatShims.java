package androidx.compose.p005ui.platform.coreshims;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public class ViewCompatShims {

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static AutofillId m21525a(View view) {
            return view.getAutofillId();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static ContentCaptureSession m21526a(View view) {
            return view.getContentCaptureSession();
        }
    }

    @RequiresApi
    private static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m21527a(View view, int i3) {
            view.setImportantForContentCapture(i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static AutofillIdCompat m21522a(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return AutofillIdCompat.m21506b(Api26Impl.m21525a(view));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static ContentCaptureSessionCompat m21523b(View view) {
        ContentCaptureSession contentCaptureSessionM21526a;
        if (Build.VERSION.SDK_INT < 29 || (contentCaptureSessionM21526a = Api29Impl.m21526a(view)) == null) {
            return null;
        }
        return ContentCaptureSessionCompat.m21508f(contentCaptureSessionM21526a, view);
    }

    /* JADX INFO: renamed from: c */
    public static void m21524c(View view, int i3) {
        if (Build.VERSION.SDK_INT >= 30) {
            Api30Impl.m21527a(view, i3);
        }
    }
}
