package com.bytedance.sdk.component.p138wN.p140tN.p143tN;

import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes12.dex */
public class YFl {
    /* JADX INFO: renamed from: Sg */
    public static boolean m57793Sg(byte[] bArr) {
        return bArr != null && bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }

    public static boolean YFl(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        return options.outWidth > 0;
    }
}
