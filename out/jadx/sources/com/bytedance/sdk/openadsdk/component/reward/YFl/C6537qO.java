package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.NjR.C6277Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6846zB;
import com.bytedance.sdk.openadsdk.core.YoT.C6655tN;
import com.bytedance.sdk.openadsdk.core.YoT.C6662wN;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.qO */
/* JADX INFO: loaded from: classes13.dex */
public class C6537qO implements com.bytedance.sdk.openadsdk.YoT.DSW {
    private ImageView AlY;
    private final AtomicBoolean DSW = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl NjR;

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.sdk.openadsdk.core.model.Wwa f65869Sg;
    private final Activity YFl;

    /* JADX INFO: renamed from: nc */
    private int f65870nc;
    private volatile boolean qsH;

    /* JADX INFO: renamed from: tN */
    private com.bytedance.sdk.component.NjR.AlY f65871tN;

    /* JADX INFO: renamed from: vc */
    private com.bytedance.sdk.openadsdk.core.p165Sg.DSW f65872vc;

    /* JADX INFO: renamed from: wN */
    private boolean f65873wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.qO$YFl */
    /* JADX INFO: loaded from: classes11.dex */
    private static class YFl implements com.bytedance.sdk.component.p138wN.rkt<Bitmap> {
        private final AtomicBoolean AlY;

        /* JADX INFO: renamed from: Sg */
        private final String f65876Sg;
        private final WeakReference<ImageView> YFl;

        /* JADX INFO: renamed from: tN */
        private final WeakReference<C6537qO> f65877tN;

        public YFl(ImageView imageView, String str, C6537qO c6537qO, AtomicBoolean atomicBoolean) {
            this.YFl = new WeakReference<>(imageView);
            this.f65876Sg = str;
            this.f65877tN = new WeakReference<>(c6537qO);
            this.AlY = atomicBoolean;
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(int i3, String str, @Nullable Throwable th) {
            C6537qO c6537qO;
            ImageView imageView = this.YFl.get();
            if (imageView == null || (c6537qO = this.f65877tN.get()) == null) {
                return;
            }
            imageView.setVisibility(8);
            c6537qO.YFl(-2, this.f65876Sg);
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
            C6537qO c6537qO;
            ImageView imageView = this.YFl.get();
            if (imageView == null || (c6537qO = this.f65877tN.get()) == null || interfaceC6197eT == null) {
                return;
            }
            Bitmap bitmapMo57732Sg = interfaceC6197eT.mo57732Sg();
            if (bitmapMo57732Sg == null) {
                c6537qO.YFl(-1, this.f65876Sg);
                return;
            }
            imageView.setImageBitmap(bitmapMo57732Sg);
            this.AlY.set(true);
            c6537qO.AlY();
        }
    }

    public C6537qO(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.NjR = yFl;
        this.f65869Sg = yFl.f65809Sg;
        this.YFl = yFl.f65810UI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AlY() {
        YFl(Integer.MAX_VALUE, (String) null);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void YFl(int i3, int i4) {
        if (i3 == 0 || i4 == 0 || this.AlY == null) {
            return;
        }
        int iM60089tN = C6957GS.m60089tN((Context) this.YFl);
        int iAlY = C6957GS.AlY((Context) this.YFl);
        float f3 = i3 / i4;
        float f4 = iM60089tN;
        if (f3 <= f4 / iAlY) {
            iM60089tN = (int) Math.ceil(f4 * f3);
        } else {
            iAlY = (int) Math.ceil(f4 / f3);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.AlY.getLayoutParams();
        layoutParams.width = iM60089tN;
        layoutParams.height = iAlY;
        layoutParams.gravity = 17;
        this.AlY.setLayoutParams(layoutParams);
        this.AlY.setOnClickListener(this.f65872vc);
        this.AlY.setOnTouchListener(this.f65872vc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final int i3, final String str) {
        if (this.qsH) {
            return;
        }
        this.qsH = true;
        final String strM59013eT = this.f65869Sg.mo59235Af() != null ? this.f65869Sg.mo59235Af().m59013eT() : "";
        if (i3 == Integer.MAX_VALUE) {
            C6247tN.m57909Sg(this.f65869Sg, strM59013eT, "load_vast_endcard_success", (JSONObject) null);
        } else {
            C6247tN.YFl(new com.bytedance.sdk.component.qsH.qsH("load_vast_endcard_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.qO.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i3);
                        jSONObject.put("error_code", i3);
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("url", str2);
                        }
                        C6247tN.m57909Sg(C6537qO.this.f65869Sg, strM59013eT, "load_vast_endcard_fail", jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    private void YFl(com.bytedance.sdk.component.NjR.AlY alY) {
        alY.setVerticalScrollBarEnabled(false);
        alY.setHorizontalScrollBarEnabled(false);
        alY.setMixedContentMode(0);
        alY.setJavaScriptEnabled(true);
        alY.setJavaScriptCanOpenWindowsAutomatically(true);
        alY.setDomStorageEnabled(true);
        alY.setDatabaseEnabled(true);
        alY.setAppCacheEnabled(true);
        alY.setAllowFileAccess(false);
        alY.setSupportZoom(true);
        alY.setBuiltInZoomControls(true);
        alY.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        alY.setUseWideViewPort(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean YFl(String str) {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa;
        if (str == null || (wwa = this.f65869Sg) == null || wwa.mo59235Af() == null || this.f65872vc == null) {
            return false;
        }
        this.f65869Sg.mo59235Af().DSW(str);
        this.f65872vc.onClick(this.f65871tN);
        return true;
    }

    /* JADX INFO: renamed from: wN */
    private void m58504wN() {
        this.f65871tN.m56775f_();
        YFl(this.f65871tN);
        this.f65871tN.setDisplayZoomControls(false);
        this.f65871tN.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.qO.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i3) {
                super.onProgressChanged(webView, i3);
                if (i3 == 100) {
                    C6537qO.this.AlY();
                }
            }
        });
        this.f65871tN.setWebViewClient(new com.bytedance.sdk.component.NjR.AlY.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.qO.4
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                C6537qO.this.AlY();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    C6537qO.this.YFl(webResourceResponse.getStatusCode(), webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null);
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (C6537qO.this.YFl(str)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public void m58505Sg() {
        DeviceUtils.AudioInfoReceiver.m60073Sg(this);
        com.bytedance.sdk.component.NjR.AlY alY = this.f65871tN;
        if (alY != null) {
            C6846zB.YFl(alY.getWebView());
        }
    }

    public void YFl() {
        DeviceUtils.AudioInfoReceiver.YFl(this);
        this.f65870nc = DeviceUtils.DSW();
        if (this.f65869Sg.mo59235Af() != null) {
            this.f65872vc = new com.bytedance.sdk.openadsdk.core.p165Sg.DSW("VAST_END_CARD", this.f65869Sg.mo59235Af()) { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.qO.1
            };
            C6655tN c6655tNM59015tN = this.f65869Sg.mo59235Af().m59015tN();
            if (c6655tNM59015tN != null) {
                String strM59036wN = c6655tNM59015tN.m59036wN();
                if (!TextUtils.isEmpty(strM59036wN)) {
                    this.f65873wN = true;
                    this.AlY = (ImageView) this.NjR.f65827mB.findViewById(C6956GA.qsH);
                    YFl(c6655tNM59015tN.m59032Sg(), c6655tNM59015tN.m59034tN());
                    com.bytedance.sdk.openadsdk.NjR.AlY.YFl(strM59036wN).YFl(c6655tNM59015tN.m59032Sg()).mo57736Sg(c6655tNM59015tN.m59034tN()).mo57739wN(C6957GS.AlY(C6707lG.YFl())).AlY(C6957GS.m60089tN(C6707lG.YFl())).mo57738tN(2).YFl(new C6277Sg(this.f65869Sg, strM59036wN, new YFl(this.AlY, strM59036wN, this, this.DSW)));
                    return;
                }
                com.bytedance.sdk.component.NjR.AlY alY = (com.bytedance.sdk.component.NjR.AlY) this.NjR.f65827mB.findViewById(C6956GA.NjR);
                this.f65871tN = alY;
                if (alY == null) {
                    return;
                }
                m58504wN();
                String strAlY = c6655tNM59015tN.AlY();
                if (strAlY != null) {
                    this.f65873wN = true;
                    if (strAlY.startsWith("http")) {
                        this.f65871tN.m56772a_(strAlY);
                        return;
                    }
                    String strYFl = C6662wN.YFl(strAlY);
                    String str = TextUtils.isEmpty(strYFl) ? strAlY : strYFl;
                    this.f65871tN.setDefaultTextEncodingName("UTF -8");
                    this.f65871tN.YFl(null, str, "text/html", C16907C.UTF8_NAME, null);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.YoT.DSW
    public void YFl(int i3) {
        int i4 = this.f65870nc;
        if (i4 == 0 && i3 > 0) {
            this.f65869Sg.mo59235Af().YFl().NjR(this.NjR.VOe.DSW());
        } else if (i4 > 0 && i3 == 0) {
            this.f65869Sg.mo59235Af().YFl().qsH(this.NjR.VOe.DSW());
        }
        this.f65870nc = i3;
    }

    public void YFl(AbstractC6642wN abstractC6642wN) {
        com.bytedance.sdk.openadsdk.core.p165Sg.DSW dsw = this.f65872vc;
        if (dsw != null) {
            dsw.YFl(abstractC6642wN);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean YFl(C6535lG c6535lG) {
        C6655tN c6655tNM59015tN;
        if (!this.f65873wN) {
            return false;
        }
        if (this.AlY == null || !this.DSW.get()) {
            com.bytedance.sdk.component.NjR.AlY alY = this.f65871tN;
            if (alY != null) {
                alY.setVisibility(0);
                if (this.f65871tN.getWebView() != null) {
                    this.f65871tN.getWebView().setOnTouchListener(this.f65872vc);
                }
            }
        } else {
            this.AlY.setVisibility(0);
        }
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f65869Sg;
        if (wwa == null || wwa.mo59235Af() == null || (c6655tNM59015tN = this.f65869Sg.mo59235Af().m59015tN()) == null) {
            return true;
        }
        c6655tNM59015tN.m59033Sg(c6535lG != null ? c6535lG.DSW() : -1L);
        return true;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m58506tN() {
        if (!this.f65873wN) {
            return false;
        }
        ImageView imageView = this.AlY;
        if (imageView != null) {
            imageView.performClick();
            return true;
        }
        com.bytedance.sdk.component.NjR.AlY alY = this.f65871tN;
        if (alY == null) {
            return false;
        }
        this.f65872vc.onClick(alY);
        return true;
    }
}
