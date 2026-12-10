package com.bytedance.sdk.openadsdk.core.qsH.YFl;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes10.dex */
public class YFl {
    /* JADX INFO: renamed from: Sg */
    public static float m59565Sg(Context context) {
        return C6957GS.AlY(context, C6957GS.m60088nc(context));
    }

    public static float YFl(Context context) {
        return C6957GS.AlY(context, C6957GS.NjR(context));
    }

    @NonNull
    public static Pair<Float, Float> YFl(Window window, int i3) {
        View decorView = window.getDecorView();
        float[] fArrYFl = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArrYFl[0] = C6957GS.AlY(window.getContext(), fArrYFl[0]);
        float fAlY = C6957GS.AlY(window.getContext(), fArrYFl[1]);
        fArrYFl[1] = fAlY;
        if (fArrYFl[0] < 10.0f || fAlY < 10.0f) {
            fArrYFl = YFl(window.getContext(), C6957GS.AlY(window.getContext(), C6957GS.YFl()), i3);
        }
        float fMax = Math.max(fArrYFl[0], fArrYFl[1]);
        float fMin = Math.min(fArrYFl[0], fArrYFl[1]);
        if (i3 == 1) {
            fArrYFl[0] = fMin;
            fArrYFl[1] = fMax;
        } else {
            fArrYFl[0] = fMax;
            fArrYFl[1] = fMin;
        }
        return new Pair<>(Float.valueOf(fArrYFl[0]), Float.valueOf(fArrYFl[1]));
    }

    private static float[] YFl(Context context, int i3, int i4) {
        float fYFl = YFl(context);
        float fM59565Sg = m59565Sg(context);
        if ((i4 == 1) != (fYFl > fM59565Sg)) {
            float f3 = fYFl + fM59565Sg;
            fM59565Sg = f3 - fM59565Sg;
            fYFl = f3 - fM59565Sg;
        }
        if (i4 == 1) {
            fYFl -= i3;
        } else {
            fM59565Sg -= i3;
        }
        return new float[]{fM59565Sg, fYFl};
    }
}
