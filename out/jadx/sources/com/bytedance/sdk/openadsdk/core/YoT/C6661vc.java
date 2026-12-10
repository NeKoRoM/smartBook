package com.bytedance.sdk.openadsdk.core.YoT;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.vc */
/* JADX INFO: loaded from: classes9.dex */
public class C6661vc {

    /* JADX INFO: renamed from: Sg */
    private DSW f66412Sg;
    final Set<Pair<View, FriendlyObstructionPurpose>> YFl = new HashSet();

    private C6661vc() {
        C6662wN.YFl(C6707lG.YFl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void DSW() {
        DSW dsw = this.f66412Sg;
        if (dsw != null) {
            try {
                dsw.AlY();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59039Sg(int i3) {
        DSW dsw = this.f66412Sg;
        if (dsw != null) {
            try {
                dsw.mo58996Sg(i3);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59040Sg(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        DSW dsw = this.f66412Sg;
        try {
            if (dsw == null) {
                if (view == null || friendlyObstructionPurpose == null) {
                    return;
                }
                this.YFl.add(new Pair<>(view, friendlyObstructionPurpose));
                return;
            }
            if (view != null && friendlyObstructionPurpose != null) {
                dsw.YFl(view, friendlyObstructionPurpose);
            }
            if (this.YFl.size() > 0) {
                dsw.YFl(this.YFl);
                this.YFl.clear();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59041Sg(View view, Set<C6654nc> set) {
        try {
            if (this.f66412Sg == null) {
                this.f66412Sg = qsH.YFl(view, set);
            }
        } catch (Throwable th) {
            YoT.m57490Sg("createVideoSession failed : ".concat(String.valueOf(th)));
            HashMap map = new HashMap();
            map.put("scene", "createVideoSession");
            map.put(PglCryptUtils.KEY_MESSAGE, th.getMessage());
            C6662wN.YFl(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59042Sg(WebView webView) {
        try {
            if (this.f66412Sg == null) {
                this.f66412Sg = qsH.YFl(webView);
            }
        } catch (Throwable th) {
            YoT.m57490Sg("createWebViewSession failed : ".concat(String.valueOf(th)));
            HashMap map = new HashMap();
            map.put("scene", "createWebViewSession");
            map.put(PglCryptUtils.KEY_MESSAGE, th.getMessage());
            C6662wN.YFl(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59044Sg(boolean z2) {
        DSW dsw = this.f66412Sg;
        if (dsw != null) {
            try {
                dsw.YFl(z2);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59045Sg(boolean z2, float f3) {
        if (this.f66412Sg != null) {
            try {
                YFl((View) null, (FriendlyObstructionPurpose) null);
                this.f66412Sg.YFl(z2, f3);
            } catch (Throwable unused) {
            }
        }
    }

    public static C6661vc YFl() {
        return new C6661vc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qsH() {
        DSW dsw = this.f66412Sg;
        if (dsw != null) {
            try {
                dsw.m58997tN();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vc */
    public void m59047vc() {
        if (this.f66412Sg != null) {
            try {
                YFl((View) null, (FriendlyObstructionPurpose) null);
                this.f66412Sg.m58995Sg();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: wN */
    private Handler m59048wN() {
        return com.bytedance.sdk.component.utils.DSW.m57468Sg();
    }

    @UiThread
    public void AlY() {
        if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            qsH();
        } else {
            m59048wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.vc.8
                @Override // java.lang.Runnable
                public void run() {
                    C6661vc.this.qsH();
                }
            });
        }
    }

    @UiThread
    /* JADX INFO: renamed from: Sg */
    public void m59049Sg() {
        if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            m59047vc();
        } else {
            m59048wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.vc.5
                @Override // java.lang.Runnable
                public void run() {
                    C6661vc.this.m59047vc();
                }
            });
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m59050Sg(long j3, boolean z2) {
        DSW dsw = this.f66412Sg;
        if (dsw != null) {
            try {
                dsw.YFl(j3 / 1000.0f, z2);
            } catch (Throwable unused) {
            }
        }
    }

    @UiThread
    public void YFl(final int i3) {
        if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            m59039Sg(i3);
        } else {
            m59048wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.vc.3
                @Override // java.lang.Runnable
                public void run() {
                    C6661vc.this.m59039Sg(i3);
                }
            });
        }
    }

    @UiThread
    public void YFl(final long j3, final boolean z2) {
        if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            m59050Sg(j3, z2);
        } else {
            m59048wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.vc.10
                @Override // java.lang.Runnable
                public void run() {
                    C6661vc.this.m59050Sg(j3, z2);
                }
            });
        }
    }

    @UiThread
    public void YFl(@Nullable final View view, @Nullable final FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            m59040Sg(view, friendlyObstructionPurpose);
        } else {
            m59048wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.vc.9
                @Override // java.lang.Runnable
                public void run() {
                    C6661vc.this.m59040Sg(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    public void YFl(final View view, final Set<C6654nc> set) {
        if (this.f66412Sg != null || view == null || set == null) {
            return;
        }
        if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            m59041Sg(view, set);
        } else {
            m59048wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.vc.4
                @Override // java.lang.Runnable
                public void run() {
                    C6661vc.this.m59041Sg(view, (Set<C6654nc>) set);
                }
            });
        }
    }

    @UiThread
    public void YFl(final WebView webView) {
        if (webView == null || this.f66412Sg != null) {
            return;
        }
        if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            m59042Sg(webView);
        } else {
            m59048wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.vc.1
                @Override // java.lang.Runnable
                public void run() {
                    C6661vc.this.m59042Sg(webView);
                }
            });
        }
    }

    @UiThread
    public void YFl(final boolean z2) {
        if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            m59044Sg(z2);
        } else {
            m59048wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.vc.2
                @Override // java.lang.Runnable
                public void run() {
                    C6661vc.this.m59044Sg(z2);
                }
            });
        }
    }

    @UiThread
    public void YFl(final boolean z2, final float f3) {
        if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            m59045Sg(z2, f3);
        } else {
            m59048wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.vc.6
                @Override // java.lang.Runnable
                public void run() {
                    C6661vc.this.m59045Sg(z2, f3);
                }
            });
        }
    }

    @UiThread
    /* JADX INFO: renamed from: tN */
    public void m59051tN() {
        if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            DSW();
        } else {
            m59048wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.vc.7
                @Override // java.lang.Runnable
                public void run() {
                    C6661vc.this.DSW();
                }
            });
        }
    }
}
