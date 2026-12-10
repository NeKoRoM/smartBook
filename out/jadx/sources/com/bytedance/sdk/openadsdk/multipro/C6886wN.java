package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.p132Sg.C6150Sg;
import com.bytedance.sdk.openadsdk.AlY.YFl.C6241wN;
import com.bytedance.sdk.openadsdk.multipro.AlY.C6862tN;
import com.bytedance.sdk.openadsdk.multipro.YFl.C6864Sg;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.wN */
/* JADX INFO: loaded from: classes3.dex */
public class C6886wN implements YFl {

    /* JADX INFO: renamed from: Sg */
    private static WeakReference<Context> f67202Sg;
    private static volatile C6886wN YFl;

    /* JADX INFO: renamed from: tN */
    private static final List<YFl> f67203tN;

    static {
        List<YFl> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        f67203tN = listSynchronizedList;
        listSynchronizedList.add(new C6862tN());
        listSynchronizedList.add(new C6864Sg());
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.p181tN.YFl());
        listSynchronizedList.add(new C6241wN(new C6150Sg()));
        Iterator<YFl> it = listSynchronizedList.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private C6886wN() {
    }

    /* JADX INFO: renamed from: Sg */
    private YFl m59833Sg(Uri uri) {
        if (uri == null || !m59834tN(uri)) {
            return null;
        }
        String[] strArrSplit = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (YFl yFl : f67203tN) {
            if (str.equals(yFl.YFl())) {
                return yFl;
            }
        }
        return null;
    }

    public static C6886wN YFl(Context context) {
        if (context != null) {
            f67202Sg = new WeakReference<>(context.getApplicationContext());
        }
        if (YFl == null) {
            synchronized (C6886wN.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6886wN();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: renamed from: tN */
    private boolean m59834tN(Uri uri) {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public int YFl(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        try {
            YFl yFlM59833Sg = m59833Sg(uri);
            if (yFlM59833Sg != null) {
                return yFlM59833Sg.YFl(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public int YFl(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        try {
            YFl yFlM59833Sg = m59833Sg(uri);
            if (yFlM59833Sg != null) {
                return yFlM59833Sg.YFl(uri, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public Cursor YFl(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        try {
            YFl yFlM59833Sg = m59833Sg(uri);
            if (yFlM59833Sg != null) {
                return yFlM59833Sg.YFl(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public Uri YFl(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        try {
            YFl yFlM59833Sg = m59833Sg(uri);
            if (yFlM59833Sg != null) {
                return yFlM59833Sg.YFl(uri, contentValues);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    @NonNull
    public String YFl() {
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public String YFl(@NonNull Uri uri) {
        try {
            YFl yFlM59833Sg = m59833Sg(uri);
            if (yFlM59833Sg != null) {
                return yFlM59833Sg.YFl(uri);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
