package com.json;

import android.annotation.SuppressLint;
import android.os.Build;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.qj */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0003J\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/qj;", "", "", "a", "", "script", "", "Landroid/webkit/WebView;", "webView", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13951qj {

    /* JADX INFO: renamed from: com.ironsource.qj$a */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/qj$a;", "Lcom/ironsource/qj;", "", "script", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "", "a", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "Z", "isKitkatAndAbove", "", "androidSDKVersion", "<init>", "(I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13951qj {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private WebView webView;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean isKitkatAndAbove;

        public a() {
            this(0, 1, null);
        }

        public a(int i3) {
            this.isKitkatAndAbove = i3 >= 19;
        }

        public /* synthetic */ a(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? Build.VERSION.SDK_INT : i3);
        }

        @SuppressLint({"NewApi"})
        /* JADX INFO: renamed from: b */
        private final void m97635b(String script) {
            WebView webView = this.webView;
            if (webView != null) {
                webView.evaluateJavascript(script, null);
            }
        }

        /* JADX INFO: renamed from: c */
        private final void m97636c(String script) {
            WebView webView = this.webView;
            if (webView != null) {
                webView.loadUrl("javascript:" + script);
            }
        }

        @Override // com.json.InterfaceC13951qj
        /* JADX INFO: renamed from: a */
        public void mo97632a(@NotNull WebView webView) {
            Intrinsics.m151744j(webView, "webView");
            this.webView = webView;
        }

        @Override // com.json.InterfaceC13951qj
        /* JADX INFO: renamed from: a */
        public void mo97633a(@NotNull String script) {
            Intrinsics.m151744j(script, "script");
            try {
                if (this.isKitkatAndAbove) {
                    m97635b(script);
                } else {
                    m97636c(script);
                }
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
                this.isKitkatAndAbove = false;
                m97636c(script);
            }
        }

        @Override // com.json.InterfaceC13951qj
        /* JADX INFO: renamed from: a */
        public boolean mo97634a() {
            return this.webView != null;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo97632a(@NotNull WebView webView);

    /* JADX INFO: renamed from: a */
    void mo97633a(@NotNull String script);

    /* JADX INFO: renamed from: a */
    boolean mo97634a();
}
