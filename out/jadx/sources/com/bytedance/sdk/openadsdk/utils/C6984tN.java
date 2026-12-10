package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.tN */
/* JADX INFO: loaded from: classes3.dex */
public class C6984tN {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.tN$YFl */
    /* JADX INFO: loaded from: classes11.dex */
    private static class YFl implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: Sg */
        private int f67571Sg;
        private final Drawable YFl;

        /* JADX INFO: renamed from: tN */
        private int f67572tN;

        public YFl(Drawable drawable) {
            this.YFl = drawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            int i11 = i5 - i3;
            int i12 = i6 - i4;
            if (i11 == this.f67571Sg && i12 == this.f67572tN) {
                return;
            }
            this.f67571Sg = i11;
            this.f67572tN = i12;
            this.YFl.setBounds(0, 0, i11, i12);
        }
    }

    @Nullable
    private static Drawable YFl(Resources resources, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        try {
            String strBwE = wwa.bwE();
            if (TextUtils.isEmpty(strBwE)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(strBwE, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void YFl(Activity activity, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (activity == null || wwa == null || TextUtils.isEmpty(wwa.bwE())) {
            return;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i3 = C6956GA.bwE;
            if (decorView.getTag(i3) != null) {
                return;
            }
            activity.getWindow().getDecorView().setTag(i3, Integer.valueOf(i3));
            Drawable drawableYFl = YFl(activity.getResources(), wwa);
            if (drawableYFl == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                activity.getWindow().getDecorView().setForeground(drawableYFl);
            } else {
                activity.getWindow().getDecorView().getOverlay().add(drawableYFl);
                activity.getWindow().getDecorView().addOnLayoutChangeListener(new YFl(drawableYFl));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("add overlay fail", th.getMessage());
        }
    }

    public static void YFl(ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (viewGroup == null || wwa == null || TextUtils.isEmpty(wwa.bwE())) {
            return;
        }
        try {
            int i3 = C6956GA.bwE;
            if (viewGroup.getTag(i3) != null) {
                return;
            }
            viewGroup.setTag(i3, Integer.valueOf(i3));
            Drawable drawableYFl = YFl(viewGroup.getResources(), wwa);
            if (drawableYFl == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                viewGroup.setForeground(drawableYFl);
            } else {
                viewGroup.getOverlay().add(drawableYFl);
                viewGroup.addOnLayoutChangeListener(new YFl(drawableYFl));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("add overlay fail", th.getMessage());
        }
    }
}
