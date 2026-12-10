package com.yandex.div.core.view2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.drawable.shapes.RoundRectShape;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0012\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0015\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\n*\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\n0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%¨\u0006("}, m150671d2 = {"Lcom/yandex/div/core/view2/ShadowCache;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "radii", "", "blur", "Landroid/graphics/NinePatch;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;[FF)Landroid/graphics/NinePatch;", "Landroid/graphics/Bitmap;", "rectWidth", "rectHeight", "scale", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Bitmap;FF[FFF)V", "out", "a", "(Landroid/graphics/Bitmap;Landroid/content/Context;Landroid/graphics/Bitmap;F)V", "f", "(Landroid/graphics/Bitmap;)Landroid/graphics/NinePatch;", "", "width", "height", "", "c", "(II)[B", "e", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "", "Lcom/yandex/div/core/view2/ShadowCache$ShadowCacheKey;", "Ljava/util/Map;", "shadowMap", "ShadowCacheKey", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ShadowCache {

    /* JADX INFO: renamed from: a */
    public static final ShadowCache f132700a = new ShadowCache();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Paint paint = new Paint();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Map shadowMap = new LinkedHashMap();

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/core/view2/ShadowCache$ShadowCacheKey;", "", "", "radii", "", "blur", "<init>", "([FF)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "[F", "getRadii", "()[F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "getBlur", "()F", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class ShadowCacheKey {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final float[] radii;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final float blur;

        public ShadowCacheKey(float[] radii, float f3) {
            Intrinsics.m151744j(radii, "radii");
            this.radii = radii;
            this.blur = f3;
        }

        public boolean equals(Object other) {
            if (!(other instanceof ShadowCacheKey)) {
                return false;
            }
            ShadowCacheKey shadowCacheKey = (ShadowCacheKey) other;
            return this.blur == shadowCacheKey.blur && Arrays.equals(this.radii, shadowCacheKey.radii);
        }

        public int hashCode() {
            return (Arrays.hashCode(this.radii) * 31) + Float.floatToIntBits(this.blur);
        }
    }

    private ShadowCache() {
    }

    /* JADX INFO: renamed from: a */
    private final void m121190a(Bitmap bitmap, Context context, Bitmap bitmap2, float f3) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.A_8(renderScriptCreate));
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmap2);
        scriptIntrinsicBlurCreate.setRadius(f3);
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
        allocationCreateFromBitmap2.copyTo(bitmap2);
        allocationCreateFromBitmap2.destroy();
        allocationCreateFromBitmap.destroy();
    }

    /* JADX INFO: renamed from: b */
    private final NinePatch m121191b(Context context, float[] radii, float blur) {
        float fMax = blur + Math.max(radii[1] + radii[2], radii[5] + radii[6]);
        float fMax2 = blur + Math.max(radii[0] + radii[7], radii[3] + radii[4]);
        float fL = RangesKt.m151911l(blur, 1.0f, 25.0f);
        float f3 = blur <= 25.0f ? 1.0f : 25.0f / blur;
        float f4 = blur * 2;
        int i3 = (int) ((fMax + f4) * f3);
        int i4 = (int) ((f4 + fMax2) * f3);
        Bitmap.Config config = Bitmap.Config.ALPHA_8;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, config);
        Intrinsics.m151743i(bitmapCreateBitmap, "createBitmap(\n          ….Config.ALPHA_8\n        )");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i3, i4, config);
        Intrinsics.m151743i(bitmapCreateBitmap2, "createBitmap(\n          ….Config.ALPHA_8\n        )");
        m121193d(bitmapCreateBitmap, fMax, fMax2, radii, fL, f3);
        m121190a(bitmapCreateBitmap, context, bitmapCreateBitmap2, fL);
        bitmapCreateBitmap.recycle();
        if (f3 < 1.0f) {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap2, (int) (bitmapCreateBitmap2.getWidth() / f3), (int) (bitmapCreateBitmap2.getHeight() / f3), true);
            Intrinsics.m151743i(bitmapCreateScaledBitmap, "createScaledBitmap(this, width, height, filter)");
            bitmapCreateBitmap2.recycle();
            bitmapCreateBitmap2 = bitmapCreateScaledBitmap;
        }
        return m121194f(bitmapCreateBitmap2);
    }

    /* JADX INFO: renamed from: c */
    private final byte[] m121192c(int width, int height) {
        int i3 = height / 2;
        int i4 = width / 2;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(84).order(ByteOrder.nativeOrder());
        byteBufferOrder.put((byte) 1);
        byteBufferOrder.put((byte) 2);
        byteBufferOrder.put((byte) 2);
        byteBufferOrder.put((byte) 9);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(i4 - 1);
        byteBufferOrder.putInt(i4 + 1);
        byteBufferOrder.putInt(i3 - 1);
        byteBufferOrder.putInt(i3 + 1);
        for (int i5 = 0; i5 < 9; i5++) {
            byteBufferOrder.putInt(1);
        }
        byte[] bArrArray = byteBufferOrder.array();
        Intrinsics.m151743i(bArrArray, "buffer.array()");
        return bArrArray;
    }

    /* JADX INFO: renamed from: d */
    private final void m121193d(Bitmap bitmap, float f3, float f4, float[] fArr, float f5, float f6) {
        RoundRectShape roundRectShape = new RoundRectShape(fArr, null, null);
        roundRectShape.resize(f3, f4);
        Canvas canvas = new Canvas();
        canvas.setBitmap(bitmap);
        int iSave = canvas.save();
        canvas.translate(f5, f5);
        try {
            iSave = canvas.save();
            canvas.scale(f6, f6, 0.0f, 0.0f);
            try {
                roundRectShape.draw(canvas, paint);
                canvas.restoreToCount(iSave);
            } finally {
                canvas.restoreToCount(iSave);
            }
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    private final NinePatch m121194f(Bitmap bitmap) {
        return new NinePatch(bitmap, m121192c(bitmap.getWidth(), bitmap.getHeight()));
    }

    /* JADX INFO: renamed from: e */
    public final NinePatch m121195e(Context context, float[] radii, float blur) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(radii, "radii");
        Map map = shadowMap;
        ShadowCacheKey shadowCacheKey = new ShadowCacheKey(radii, blur);
        Object objM121191b = map.get(shadowCacheKey);
        if (objM121191b == null) {
            objM121191b = f132700a.m121191b(context, radii, blur);
            map.put(shadowCacheKey, objM121191b);
        }
        return (NinePatch) objM121191b;
    }
}
