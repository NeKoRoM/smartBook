package com.bytedance.sdk.openadsdk.core.YoT.p167tN;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class YFl {
    public static final Set<String> YFl = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.YoT.tN.YFl.1
        {
            add("image/jpeg");
            add("image/png");
            add("image/bmp");
            add("image/gif");
            add("image/jpg");
        }
    };

    /* JADX INFO: renamed from: Sg */
    public static Set<String> f66406Sg = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.YoT.tN.YFl.2
        {
            add("application/x-javascript");
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.tN.YFl$Sg */
    /* JADX INFO: loaded from: classes3.dex */
    public enum EnumC6659Sg {
        HTML_RESOURCE,
        STATIC_RESOURCE,
        IFRAME_RESOURCE
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.tN.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    public enum EnumC28302YFl {
        NONE,
        IMAGE,
        JAVASCRIPT
    }

    @NonNull
    public static Point YFl(Context context, int i3, int i4, EnumC6659Sg enumC6659Sg) {
        if (context == null) {
            context = C6707lG.YFl();
        }
        Point point = new Point(i3, i4);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int iM60090tN = C6957GS.m60090tN(context, i3);
        int iM60090tN2 = C6957GS.m60090tN(context, i4);
        if (iM60090tN <= width && iM60090tN2 <= height) {
            return point;
        }
        Point point2 = new Point();
        if (EnumC6659Sg.HTML_RESOURCE == enumC6659Sg) {
            point2.x = Math.min(width, iM60090tN);
            point2.y = Math.min(height, iM60090tN2);
        } else {
            float f3 = iM60090tN;
            float f4 = f3 / width;
            float f5 = iM60090tN2;
            float f6 = f5 / height;
            if (f4 >= f6) {
                point2.x = width;
                point2.y = (int) (f5 / f4);
            } else {
                point2.x = (int) (f3 / f6);
                point2.y = height;
            }
        }
        int i5 = point2.x;
        if (i5 < 0 || point2.y < 0) {
            return point;
        }
        point2.x = C6957GS.AlY(context, i5);
        point2.y = C6957GS.AlY(context, point2.y);
        return point2;
    }
}
