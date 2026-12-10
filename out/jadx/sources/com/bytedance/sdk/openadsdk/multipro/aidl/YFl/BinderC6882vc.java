package com.bytedance.sdk.openadsdk.multipro.aidl.YFl;

import android.content.ContentValues;
import android.net.Uri;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.settings.YoT;
import com.bytedance.sdk.openadsdk.multipro.C6886wN;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.YFl.vc */
/* JADX INFO: loaded from: classes2.dex */
public class BinderC6882vc extends InterfaceC6173vc.YFl {
    private static volatile BinderC6882vc YFl;

    /* JADX INFO: renamed from: Sg */
    public static BinderC6882vc m59827Sg() {
        if (YFl == null) {
            synchronized (BinderC6882vc.class) {
                try {
                    if (YFl == null) {
                        YFl = new BinderC6882vc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc
    public int YFl(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (YoT.YFl()) {
            return C6886wN.YFl(C6707lG.YFl()).YFl(uri, contentValues, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc
    public int YFl(Uri uri, String str, String[] strArr) {
        if (YoT.YFl()) {
            return C6886wN.YFl(C6707lG.YFl()).YFl(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc
    public String YFl(Uri uri) {
        if (YoT.YFl()) {
            return C6886wN.YFl(C6707lG.YFl()).YFl(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc
    public String YFl(Uri uri, ContentValues contentValues) {
        Uri uriYFl;
        if (YoT.YFl() && (uriYFl = C6886wN.YFl(C6707lG.YFl()).YFl(uri, contentValues)) != null) {
            return uriYFl.toString();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc
    public Map YFl(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!YoT.YFl()) {
            return null;
        }
        try {
            return com.bytedance.sdk.openadsdk.multipro.YFl.YFl.YFl(C6886wN.YFl(C6707lG.YFl()).YFl(uri, strArr, str, strArr2, str2));
        } catch (Throwable unused) {
            return null;
        }
    }
}
