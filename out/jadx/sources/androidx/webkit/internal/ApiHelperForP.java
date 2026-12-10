package androidx.webkit.internal;

import android.os.Looper;
import android.webkit.TracingController;
import android.webkit.WebView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.webkit.TracingConfig;
import java.io.OutputStream;
import java.util.Collection;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
public class ApiHelperForP {
    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: a */
    public static TracingController m41519a() {
        return TracingController.getInstance();
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: b */
    public static ClassLoader m41520b() {
        return WebView.getWebViewClassLoader();
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: c */
    public static Looper m41521c(@NonNull WebView webView) {
        return webView.getWebViewLooper();
    }

    @DoNotInline
    /* JADX INFO: renamed from: d */
    public static boolean m41522d(@NonNull TracingController tracingController) {
        return tracingController.isTracing();
    }

    @DoNotInline
    /* JADX INFO: renamed from: e */
    public static void m41523e(@NonNull String str) {
        WebView.setDataDirectorySuffix(str);
    }

    @DoNotInline
    /* JADX INFO: renamed from: f */
    public static void m41524f(@NonNull TracingController tracingController, @NonNull TracingConfig tracingConfig) {
        tracingController.start(AbstractC3566r0.m41631a().addCategories(tracingConfig.m41439b()).addCategories((Collection<String>) tracingConfig.m41438a()).setTracingMode(tracingConfig.m41440c()).build());
    }

    @DoNotInline
    /* JADX INFO: renamed from: g */
    public static boolean m41525g(@NonNull TracingController tracingController, @Nullable OutputStream outputStream, @NonNull Executor executor) {
        return tracingController.stop(outputStream, executor);
    }
}
