package com.mbridge.msdk.newreward.function.p306h;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p259f.C16416a;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.h.a */
/* JADX INFO: loaded from: classes10.dex */
public final class C16785a {

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.h.a$a */
    /* JADX INFO: loaded from: classes8.dex */
    public interface a {
        void blurFailCallBack();

        void blurSuccessCallBack(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: a */
    public static void m114211a(final Bitmap bitmap, final a aVar) {
        try {
            C16416a.m112555d().execute(new Runnable() { // from class: com.mbridge.msdk.newreward.function.h.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (aVar == null) {
                        return;
                    }
                    try {
                        Bitmap bitmapM114212b = C16785a.m114212b(bitmap);
                        if (bitmapM114212b == null || bitmapM114212b.isRecycled()) {
                            aVar.blurFailCallBack();
                        } else {
                            aVar.blurSuccessCallBack(bitmapM114212b);
                        }
                    } catch (Exception unused) {
                        aVar.blurFailCallBack();
                    }
                }
            });
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(17)
    /* JADX INFO: renamed from: b */
    public static Bitmap m114212b(Bitmap bitmap) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_4444);
            RenderScript renderScriptCreate = RenderScript.create(C16315c.m112030m().m111984c());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(25.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            renderScriptCreate.destroy();
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }
}
