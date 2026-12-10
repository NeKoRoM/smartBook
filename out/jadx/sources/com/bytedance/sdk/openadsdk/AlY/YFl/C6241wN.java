package com.bytedance.sdk.openadsdk.AlY.YFl;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.p132Sg.C6150Sg;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.YFl.wN */
/* JADX INFO: loaded from: classes4.dex */
public class C6241wN implements com.bytedance.sdk.openadsdk.multipro.YFl {
    private final C6150Sg YFl;

    public C6241wN(C6150Sg c6150Sg) {
        this.YFl = c6150Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public int YFl(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        C6150Sg c6150Sg = this.YFl;
        if (c6150Sg != null) {
            return c6150Sg.YFl(uri, contentValues, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public int YFl(Uri uri, String str, String[] strArr) {
        C6150Sg c6150Sg = this.YFl;
        if (c6150Sg != null) {
            return c6150Sg.YFl(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public Cursor YFl(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C6150Sg c6150Sg = this.YFl;
        if (c6150Sg != null) {
            return c6150Sg.YFl(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public Uri YFl(Uri uri, ContentValues contentValues) {
        C6150Sg c6150Sg = this.YFl;
        if (c6150Sg != null) {
            return c6150Sg.YFl(uri, contentValues);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public String YFl() {
        C6150Sg c6150Sg = this.YFl;
        if (c6150Sg != null) {
            return c6150Sg.m57553tN();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public String YFl(Uri uri) {
        C6150Sg c6150Sg = this.YFl;
        if (c6150Sg != null) {
            return c6150Sg.YFl(uri);
        }
        return null;
    }
}
