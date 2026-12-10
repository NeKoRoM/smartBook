package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xk */
/* JADX INFO: loaded from: classes.dex */
public final class C22765xk implements hf0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160974a;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C22765xk(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, applicationContext);
    }

    public C22765xk(@NotNull Context context, @NotNull Context appContext) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(appContext, "appContext");
        this.f160974a = appContext;
    }

    @Override // com.yandex.mobile.ads.impl.hf0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Bitmap mo136987a(@NotNull mf0 imageValue) {
        Intrinsics.m151744j(imageValue, "imageValue");
        f12 f12VarM139375c = o71.f156193c.m139376a(this.f160974a).m139375c();
        String strM138870e = imageValue.m138870e();
        if (strM138870e == null) {
            return null;
        }
        Bitmap bitmapM136069a = f12VarM139375c.m136069a(strM138870e);
        if (bitmapM136069a == null || bitmapM136069a.getWidth() != 1 || bitmapM136069a.getHeight() != 1) {
            return bitmapM136069a;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapM136069a, imageValue.m138871f(), imageValue.m138866a(), false);
        Intrinsics.m151743i(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        f12VarM139375c.mo136070a(strM138870e, bitmapCreateScaledBitmap);
        return bitmapCreateScaledBitmap;
    }

    @Override // com.yandex.mobile.ads.impl.hf0
    /* JADX INFO: renamed from: a */
    public final void mo136988a(@NotNull Map<String, Bitmap> images) {
        Intrinsics.m151744j(images, "images");
    }
}
