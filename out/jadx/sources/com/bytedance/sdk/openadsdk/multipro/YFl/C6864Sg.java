package com.bytedance.sdk.openadsdk.multipro.YFl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6822wN;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.YFl.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C6864Sg implements com.bytedance.sdk.openadsdk.multipro.YFl {

    /* JADX INFO: renamed from: Sg */
    private static final Object f67180Sg = new Object();
    private Context YFl;

    /* JADX INFO: renamed from: Sg */
    private Context m59817Sg() {
        Context context = this.YFl;
        return context == null ? C6707lG.YFl() : context;
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m59818Sg(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public int YFl(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        synchronized (f67180Sg) {
            try {
                if (m59818Sg(uri)) {
                    return 0;
                }
                String[] strArrSplit = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str2 = strArrSplit[2];
                    String str3 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str2)) {
                        return 0;
                    }
                    return C6822wN.YFl(m59817Sg()).YFl().YFl(str3, contentValues, str, strArr);
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public int YFl(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        synchronized (f67180Sg) {
            try {
                if (m59818Sg(uri)) {
                    return 0;
                }
                String[] strArrSplit = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str2 = strArrSplit[2];
                    String str3 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str2)) {
                        return 0;
                    }
                    return C6822wN.YFl(m59817Sg()).YFl().YFl(str3, str, strArr);
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public Cursor YFl(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        synchronized (f67180Sg) {
            try {
                if (m59818Sg(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str3 = strArrSplit[2];
                    String str4 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str3)) {
                        return null;
                    }
                    return C6822wN.YFl(m59817Sg()).YFl().YFl(str4, strArr, str, strArr2, null, null, str2);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public Uri YFl(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        synchronized (f67180Sg) {
            try {
                if (m59818Sg(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str = strArrSplit[2];
                    String str2 = strArrSplit[3];
                    if ("ttopensdk.db".equals(str)) {
                        C6822wN.YFl(m59817Sg()).YFl().YFl(str2, (String) null, contentValues);
                    }
                    return null;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    @NonNull
    public String YFl() {
        return "t_db";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public String YFl(@NonNull Uri uri) {
        synchronized (f67180Sg) {
            try {
                if (m59818Sg(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                if (strArrSplit != null && strArrSplit.length >= 5) {
                    String str = strArrSplit[2];
                    String str2 = strArrSplit[4];
                    if ("ttopensdk.db".equals(str)) {
                        if ("execSQL".equals(str2)) {
                            String queryParameter = uri.getQueryParameter("sql");
                            if (!TextUtils.isEmpty(queryParameter)) {
                                C6822wN.YFl(m59817Sg()).YFl().YFl(Uri.decode(queryParameter));
                            }
                        } else if ("transactionBegin".equals(str2)) {
                            C6822wN.YFl(m59817Sg()).YFl().m59743Sg();
                        } else if ("transactionSetSuccess".equals(str2)) {
                            C6822wN.YFl(m59817Sg()).YFl().m59744tN();
                        } else if ("transactionEnd".equals(str2)) {
                            C6822wN.YFl(m59817Sg()).YFl().AlY();
                        }
                    }
                    return null;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
