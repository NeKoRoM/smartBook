package com.bytedance.sdk.openadsdk.multipro.AlY;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.unity3d.services.UnityAdsConstants;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.AlY.tN */
/* JADX INFO: loaded from: classes3.dex */
public class C6862tN implements com.bytedance.sdk.openadsdk.multipro.YFl {
    private Context YFl;

    /* JADX INFO: renamed from: Sg */
    private Context m59810Sg() {
        Context context = this.YFl;
        return context == null ? C6707lG.YFl() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public int YFl(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        YFl(uri, contentValues);
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public int YFl(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        String[] strArrSplit = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        if (strArrSplit[2].equals("clean")) {
            C6860Sg.m59801Sg(m59810Sg(), uri.getQueryParameter("sp_file_name"));
            return 0;
        }
        String str2 = strArrSplit[3];
        if (C6860Sg.YFl(m59810Sg(), uri.getQueryParameter("sp_file_name"), str2)) {
            C6860Sg.m59802Sg(m59810Sg(), uri.getQueryParameter("sp_file_name"), str2);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public Cursor YFl(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        Map<String, ?> mapM59804tN;
        if (!uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)[2].equals("get_all") || (mapM59804tN = C6860Sg.m59804tN(m59810Sg(), uri.getQueryParameter("sp_file_name"))) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
        for (String str3 : mapM59804tN.keySet()) {
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            Object obj = mapM59804tN.get(str3);
            objArr[2] = obj;
            if (obj instanceof Boolean) {
                objArr[1] = "boolean";
            } else if (obj instanceof String) {
                objArr[1] = "string";
            } else if (obj instanceof Integer) {
                objArr[1] = "int";
            } else if (obj instanceof Long) {
                objArr[1] = "long";
            } else if (obj instanceof Float) {
                objArr[1] = "float";
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public Uri YFl(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String str = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)[3];
        Object obj = contentValues.get("value");
        if (obj != null) {
            C6860Sg.YFl(m59810Sg(), uri.getQueryParameter("sp_file_name"), str, obj);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    @NonNull
    public String YFl() {
        return "t_sp";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public String YFl(@NonNull Uri uri) {
        String[] strArrSplit = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        String str = strArrSplit[2];
        String str2 = strArrSplit[3];
        return str.equals("contain") ? String.valueOf(C6860Sg.YFl(C6707lG.YFl(), uri.getQueryParameter("sp_file_name"), str2)) : C6860Sg.YFl(m59810Sg(), uri.getQueryParameter("sp_file_name"), str2, str);
    }
}
