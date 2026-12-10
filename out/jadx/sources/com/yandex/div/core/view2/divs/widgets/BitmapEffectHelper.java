package com.yandex.div.core.view2.divs.widgets;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivScope;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/BitmapEffectHelper;", "", "Landroid/renderscript/RenderScript;", "renderScript", "<init>", "(Landroid/renderscript/RenderScript;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "radius", "a", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Landroid/renderscript/RenderScript;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
public final class BitmapEffectHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final RenderScript renderScript;

    public BitmapEffectHelper(RenderScript renderScript) {
        Intrinsics.m151744j(renderScript, "renderScript");
        this.renderScript = renderScript;
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m122250a(Bitmap bitmap, int radius) {
        float f3;
        Intrinsics.m151744j(bitmap, "bitmap");
        if (radius == 0) {
            return bitmap;
        }
        if (radius > 25) {
            f3 = (radius * 1.0f) / 25;
            radius = 25;
        } else {
            f3 = 1.0f;
        }
        Bitmap result = f3 == 1.0f ? bitmap.copy(bitmap.getConfig(), false) : Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() / f3), (int) (bitmap.getHeight() / f3), false);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.renderScript, result);
        Allocation allocationCreateTyped = Allocation.createTyped(this.renderScript, allocationCreateFromBitmap.getType());
        RenderScript renderScript = this.renderScript;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
        scriptIntrinsicBlurCreate.setRadius(radius);
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        allocationCreateTyped.copyTo(result);
        allocationCreateFromBitmap.destroy();
        allocationCreateTyped.destroy();
        Intrinsics.m151743i(result, "result");
        return result;
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m122251b(Bitmap bitmap) {
        Intrinsics.m151744j(bitmap, "bitmap");
        Matrix matrix = new Matrix();
        matrix.preScale(-1.0f, 1.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        Intrinsics.m151743i(bitmapCreateBitmap, "createBitmap(\n          …lter = */ false\n        )");
        bitmapCreateBitmap.setDensity(160);
        return bitmapCreateBitmap;
    }
}
