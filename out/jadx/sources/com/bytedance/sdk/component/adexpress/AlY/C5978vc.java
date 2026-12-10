package com.bytedance.sdk.component.adexpress.AlY;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.AlY.vc */
/* JADX INFO: loaded from: classes6.dex */
public class C5978vc {
    private static final byte[] YFl = YFl("VP8X");

    private static void AlY(ImageView imageView, byte[] bArr, int i3, int i4) {
        Bitmap bitmapYFl = new com.bytedance.sdk.component.p138wN.p140tN.p141Sg.YFl(i3, i4, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i3, i4).YFl(bArr);
        if (bitmapYFl != null) {
            imageView.setImageBitmap(bitmapYFl);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m56898Sg(ImageView imageView, byte[] bArr, int i3, int i4) {
        if (TextUtils.equals("png", com.bytedance.sdk.component.utils.qsH.YFl(Arrays.copyOfRange(bArr, 0, com.bytedance.sdk.component.utils.qsH.YFl())))) {
            m56899tN(imageView, bArr, i3, i4);
        } else {
            YFl(imageView, bArr, i3, i4);
        }
    }

    public static void YFl(ImageView imageView, byte[] bArr, int i3, int i4) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT < 28) {
            AlY(imageView, bArr, i3, i4);
        } else {
            try {
                imageView.setImageDrawable(ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap)));
            } catch (IOException unused) {
            }
        }
    }

    public static boolean YFl(byte[] bArr, int i3) {
        try {
            boolean zYFl = YFl(bArr, i3 + 12, YFl);
            int i4 = i3 + 20;
            if (bArr.length <= i4) {
                return false;
            }
            boolean z2 = (bArr[i4] & 2) == 2;
            if (zYFl && z2) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean YFl(byte[] bArr, int i3, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i3 > bArr.length) {
            return false;
        }
        for (int i4 = 0; i4 < bArr2.length; i4++) {
            if (bArr[i4 + i3] != bArr2[i4]) {
                return false;
            }
        }
        return true;
    }

    private static byte[] YFl(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new byte[1];
        }
    }

    /* JADX INFO: renamed from: tN */
    private static void m56899tN(ImageView imageView, byte[] bArr, int i3, int i4) {
        AlY(imageView, bArr, i3, i4);
    }
}
