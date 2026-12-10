package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6k */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC74836k {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 31);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{2, 6, 10, Ascii.f52482FF, Ascii.f52490SO};
    }

    public static int A00(BitmapFactory.Options options, int halfWidth, int i3) {
        int width = options.outHeight;
        int height = options.outWidth;
        int halfHeight = 1;
        if (width > i3 || height > halfWidth) {
            int inSampleSize = width / 2;
            int width2 = height / 2;
            while (inSampleSize / halfHeight >= i3 && width2 / halfHeight >= halfWidth) {
                halfHeight *= 2;
            }
        }
        return halfHeight;
    }

    public static Bitmap A01(InputStream inputStream, int i3, int i4) throws IOException {
        if (Build.VERSION.SDK_INT < 19) {
            return BitmapFactory.decodeStream(inputStream);
        }
        C70930N c70930n = new C70930N(inputStream);
        c70930n.mark(Segment.SIZE);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(c70930n, null, options);
        c70930n.reset();
        if (!c70930n.A00()) {
            options.inSampleSize = A00(options, i4, i3);
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeStream(c70930n, null, options);
        }
        return BitmapFactory.decodeStream(c70930n);
    }

    public static Bitmap A02(String str, int i3, int i4, C75317j c75317j) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            options.inSampleSize = A00(options, i4, i3);
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeFile(str, options);
        } catch (Throwable t2) {
            c75317j.A07().AA0(A03(0, 5, 116), AbstractC75628E.A1h, new C75638F(t2));
            return null;
        }
    }
}
