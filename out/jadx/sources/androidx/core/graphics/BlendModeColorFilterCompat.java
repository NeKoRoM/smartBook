package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
public class BlendModeColorFilterCompat {

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static ColorFilter m27070a(int i3, Object obj) {
            return new BlendModeColorFilter(i3, (BlendMode) obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ColorFilter m27069a(int i3, BlendModeCompat blendModeCompat) {
        if (Build.VERSION.SDK_INT >= 29) {
            Object objM27073a = BlendModeUtils.Api29Impl.m27073a(blendModeCompat);
            if (objM27073a != null) {
                return Api29Impl.m27070a(i3, objM27073a);
            }
            return null;
        }
        PorterDuff.Mode modeM27072a = BlendModeUtils.m27072a(blendModeCompat);
        if (modeM27072a != null) {
            return new PorterDuffColorFilter(i3, modeM27072a);
        }
        return null;
    }
}
