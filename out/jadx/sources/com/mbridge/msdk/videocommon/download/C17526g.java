package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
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
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C17526g {

    /* JADX INFO: renamed from: a */
    private static String f127210a = "ResourceManager";

    /* JADX INFO: renamed from: b */
    private String f127211b;

    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.g$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes10.dex */
    final class AnonymousClass1 extends AbstractRunnableC16412a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C17526g f127212a;

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void pauseTask(boolean z2) {
        }

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void runTask() {
            C16487ad.m112948a(this.f127212a.f127211b);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.g$a */
    private static class a {

        /* JADX INFO: renamed from: a */
        public static C17526g f127213a = new C17526g(null);
    }

    private C17526g() {
        this.f127211b = C16401e.m112503a(EnumC16399c.MBRIDGE_700_RES);
    }

    /* synthetic */ C17526g(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C17526g m115968a() {
        return a.f127213a;
    }

    /* JADX INFO: renamed from: a */
    public final String m115970a(String str) {
        String strSubstring;
        String str2 = "";
        try {
            String str3 = this.f127211b + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + SameMD5.getMD5(C16500aq.m113099b(str));
            List<String> queryParameters = Uri.parse(str).getQueryParameters(ResourceManager.KEY_INDEX_HTML);
            if (queryParameters == null || queryParameters.size() <= 0) {
                return null;
            }
            String str4 = queryParameters.get(0);
            if (TextUtils.isEmpty(str4)) {
                return null;
            }
            String str5 = str3 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str4 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str4 + ".html";
            if (!C16487ad.m112958d(str5)) {
                return null;
            }
            try {
                C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                if (c16180gM111490b != null && !TextUtils.isEmpty(c16180gM111490b.m111283W())) {
                    C16410d.m112540a(str, new File(str5));
                }
                strSubstring = str.substring(str.indexOf("?") + 1);
            } catch (Exception unused) {
                strSubstring = "";
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                str2 = "?" + strSubstring;
            }
            return "file://" + str5 + str2;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e3.printStackTrace();
            return null;
        }
    }
}
