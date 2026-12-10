package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class AnimationUtilsCompat {
    /* JADX INFO: renamed from: a */
    public static Interpolator m41147a(Context context, int i3) {
        return AnimationUtils.loadInterpolator(context, i3);
    }
}
