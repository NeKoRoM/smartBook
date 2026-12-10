package com.mbridge.msdk.foundation.download.download;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.C16410d;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class HTMLResourceManager {
    public static final int EXPIRE_TIME = 259200000;
    private static final String TAG = "HTMLResourceManager";
    private String mFileSaveSDDir;

    /* JADX INFO: loaded from: classes7.dex */
    private static class ResourceManagerHolder {
        public static HTMLResourceManager instance = new HTMLResourceManager();

        private ResourceManagerHolder() {
        }
    }

    private HTMLResourceManager() {
        init();
    }

    public static HTMLResourceManager getInstance() {
        return ResourceManagerHolder.instance;
    }

    public void cleanHtmlRes() {
        try {
            if (TextUtils.isEmpty(this.mFileSaveSDDir)) {
                return;
            }
            DownloadTask.getInstance().runTask(new AbstractRunnableC16412a() { // from class: com.mbridge.msdk.foundation.download.download.HTMLResourceManager.1
                @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
                public void cancelTask() {
                }

                @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
                public void pauseTask(boolean z2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
                public void runTask() {
                    C16487ad.m112948a(HTMLResourceManager.this.mFileSaveSDDir);
                }
            });
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    public String getHtmlContentFromUrl(String str) {
        try {
            File file = new File(this.mFileSaveSDDir + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + SameMD5.getMD5(C16500aq.m113099b(str)) + ".html");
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

    public String getHtmlPathFromUrl(String str) {
        try {
            String str2 = this.mFileSaveSDDir + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + SameMD5.getMD5(C16500aq.m113099b(str)) + ".html";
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

    public void init() {
        this.mFileSaveSDDir = C16401e.m112503a(EnumC16399c.MBRIDGE_700_HTML);
    }

    public boolean saveResHtmlFile(String str, byte[] bArr) {
        try {
            C16489af.m112969c(TAG, "saveResHtmlFile url:" + str);
            if (bArr == null || bArr.length <= 0) {
                return false;
            }
            String str2 = this.mFileSaveSDDir + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + SameMD5.getMD5(C16500aq.m113099b(str)) + ".html";
            C16489af.m112969c(TAG, "saveResHtmlFile folderName:" + str2);
            return C16487ad.m112950a(bArr, new File(str2));
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            e3.printStackTrace();
            return false;
        }
    }
}
