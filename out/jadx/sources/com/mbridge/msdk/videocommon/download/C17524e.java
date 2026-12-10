package com.mbridge.msdk.videocommon.download;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.C16410d;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.e */
/* JADX INFO: loaded from: classes13.dex */
public final class C17524e {

    /* JADX INFO: renamed from: a */
    private String f127207a;

    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.e$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes10.dex */
    final class AnonymousClass1 extends AbstractRunnableC16412a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C17524e f127208a;

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void pauseTask(boolean z2) {
        }

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void runTask() {
            C16487ad.m112948a(this.f127208a.f127207a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.e$a */
    /* JADX INFO: loaded from: classes10.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        public static C17524e f127209a = new C17524e(null);
    }

    private C17524e() {
        this.f127207a = C16401e.m112503a(EnumC16399c.MBRIDGE_700_HTML);
    }

    /* synthetic */ C17524e(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C17524e m115962a() {
        return a.f127209a;
    }

    /* JADX INFO: renamed from: a */
    public final String m115964a(String str) {
        try {
            String str2 = this.f127207a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + SameMD5.getMD5(C16500aq.m113099b(str)) + ".html";
            File file = new File(str2);
            if (!file.exists()) {
                return null;
            }
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b != null && !TextUtils.isEmpty(c16180gM111490b.m111283W())) {
                C16410d.m112540a(str, file);
            }
            return "file:////" + str2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m115965b(String str) {
        try {
            File file = new File(this.f127207a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + SameMD5.getMD5(C16500aq.m113099b(str)) + ".html");
            if (file.exists()) {
                return C16487ad.m112951b(file);
            }
            return null;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}
