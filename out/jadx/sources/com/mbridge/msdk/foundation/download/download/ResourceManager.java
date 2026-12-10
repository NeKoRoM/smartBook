package com.mbridge.msdk.foundation.download.download;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.C16410d;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a;
import com.mbridge.msdk.foundation.tools.C16486ac;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class ResourceManager {
    public static final int EXPIRE_TIME = 259200000;
    public static final String KEY_INDEX_HTML = "foldername";
    public static final String KEY_MD5CHECK = "nc";
    public static final String KEY_MD5FILENAME = "md5filename";
    private static String TAG = "ResourceManager";
    private String mFileSaveSDDir;

    /* JADX INFO: loaded from: classes7.dex */
    private static class ResourceManagerHolder {
        public static ResourceManager instance = new ResourceManager();

        private ResourceManagerHolder() {
        }
    }

    private ResourceManager() {
        init();
    }

    public static ResourceManager getinstance() {
        return ResourceManagerHolder.instance;
    }

    private String save(String str, String str2, File file) throws Throwable {
        String strM112952b = C16487ad.m112952b(str2, this.mFileSaveSDDir + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + SameMD5.getMD5(C16500aq.m113099b(str)));
        return TextUtils.isEmpty(strM112952b) ? C16487ad.m112944a(file) : strM112952b;
    }

    public void cleanZipRes() {
        try {
            if (TextUtils.isEmpty(this.mFileSaveSDDir)) {
                return;
            }
            DownloadTask.getInstance().runTask(new AbstractRunnableC16412a() { // from class: com.mbridge.msdk.foundation.download.download.ResourceManager.1
                @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
                public void cancelTask() {
                }

                @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
                public void pauseTask(boolean z2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
                public void runTask() {
                    C16487ad.m112948a(ResourceManager.this.mFileSaveSDDir);
                }
            });
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    public String getResDirFromCampaign(String str) {
        String strSubstring;
        String str2 = "";
        try {
            String str3 = this.mFileSaveSDDir + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + SameMD5.getMD5(C16500aq.m113099b(str));
            List<String> queryParameters = Uri.parse(str).getQueryParameters(KEY_INDEX_HTML);
            C16489af.m112964a(TAG, "check zip 下载情况：url:" + str);
            C16489af.m112964a(TAG, "check zip 下载情况：indexHtml:" + queryParameters);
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
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b != null && !TextUtils.isEmpty(c16180gM111490b.m111283W())) {
                C16410d.m112540a(str, new File(str5));
            }
            try {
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

    public void init() {
        this.mFileSaveSDDir = C16401e.m112503a(EnumC16399c.MBRIDGE_700_RES);
    }

    public synchronized String saveResFile(String str, byte[] bArr) {
        String message;
        String strSave = "unknow exception ";
        if (bArr != null) {
            try {
                try {
                    if (bArr.length > 0) {
                        String str2 = this.mFileSaveSDDir + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + SameMD5.getMD5(C16500aq.m113099b(str)) + ".zip";
                        File file = new File(str2);
                        if (C16487ad.m112950a(bArr, file)) {
                            Uri uri = Uri.parse(str);
                            List<String> queryParameters = uri.getQueryParameters(KEY_MD5CHECK);
                            if (queryParameters == null || queryParameters.size() == 0) {
                                List<String> queryParameters2 = uri.getQueryParameters(KEY_MD5FILENAME);
                                if (queryParameters2 != null && queryParameters2.size() > 0) {
                                    String str3 = queryParameters2.get(0);
                                    if (!TextUtils.isEmpty(str3) && str3.equals(C16486ac.m112942a(file))) {
                                        strSave = save(str, str2, file);
                                    }
                                }
                            } else {
                                strSave = save(str, str2, file);
                            }
                        }
                        if (!TextUtils.isEmpty(strSave)) {
                            C16487ad.m112944a(file);
                        }
                    }
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                    message = e3.getMessage();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        message = strSave;
        return message;
    }
}
