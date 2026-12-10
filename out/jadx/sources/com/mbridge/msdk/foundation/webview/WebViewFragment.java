package com.mbridge.msdk.foundation.webview;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.fragment.BaseFragment;
import com.mbridge.msdk.foundation.tools.C16493aj;

/* JADX INFO: loaded from: classes10.dex */
public class WebViewFragment extends BaseFragment {
    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        BrowserView browserView = new BrowserView(getActivity());
        browserView.loadUrl(getActivity().getIntent().getExtras().getString(NotificationCompat.CATEGORY_MESSAGE));
        browserView.setListener(new BrowserView.InterfaceC16533a() { // from class: com.mbridge.msdk.foundation.webview.WebViewFragment.1
            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
            /* JADX INFO: renamed from: a */
            public final void mo111231a() {
                WebViewFragment.this.getActivity().finish();
            }

            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
            /* JADX INFO: renamed from: a */
            public final void mo111232a(WebView webView, int i3, String str, String str2) {
            }

            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
            /* JADX INFO: renamed from: a */
            public final void mo111233a(WebView webView, String str) {
            }

            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
            /* JADX INFO: renamed from: a */
            public final void mo111234a(WebView webView, String str, Bitmap bitmap) {
                if (C16493aj.a.m113014b(str) && C16493aj.a.m113011a(WebViewFragment.this.getActivity().getApplicationContext(), str, null)) {
                    WebViewFragment.this.getActivity().finish();
                }
            }

            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
            /* JADX INFO: renamed from: b */
            public final boolean mo111235b(WebView webView, String str) {
                return false;
            }

            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
            /* JADX INFO: renamed from: c */
            public final void mo111236c(WebView webView, String str) {
            }
        });
        return browserView;
    }
}
