package androidx.compose.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u0000  2\u00020\u0001:\u0002!\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ \u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m150671d2 = {"Landroidx/compose/material/ripple/UnprojectedRipple;", "Landroid/graphics/drawable/RippleDrawable;", "", "bounded", "<init>", "(Z)V", "Landroidx/compose/ui/graphics/Color;", "color", "", "alpha", "a", "(JF)J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JF)V", "isProjected", "()Z", "Landroid/graphics/Rect;", "getDirtyBounds", "()Landroid/graphics/Rect;", "", "radius", "c", "(I)V", "Z", "Landroidx/compose/ui/graphics/Color;", "rippleColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Integer;", "rippleRadius", "f", "projected", "g", "Companion", "MRadiusHelper", "material-ripple_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class UnprojectedRipple extends RippleDrawable {

    /* JADX INFO: renamed from: h */
    private static Method f15721h;

    /* JADX INFO: renamed from: i */
    private static boolean f15722i;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Color rippleColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Integer rippleRadius;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean projected;

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/material/ripple/UnprojectedRipple$MRadiusHelper;", "", "<init>", "()V", "Landroid/graphics/drawable/RippleDrawable;", "ripple", "", "radius", "", "a", "(Landroid/graphics/drawable/RippleDrawable;I)V", "material-ripple_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class MRadiusHelper {

        /* JADX INFO: renamed from: a */
        public static final MRadiusHelper f15727a = new MRadiusHelper();

        private MRadiusHelper() {
        }

        @DoNotInline
        /* JADX INFO: renamed from: a */
        public final void m10690a(@NotNull RippleDrawable ripple, int radius) {
            ripple.setRadius(radius);
        }
    }

    public UnprojectedRipple(boolean z2) {
        super(ColorStateList.valueOf(-16777216), null, z2 ? new ColorDrawable(-1) : null);
        this.bounded = z2;
    }

    /* JADX INFO: renamed from: a */
    private final long m10687a(long color, float alpha) {
        if (Build.VERSION.SDK_INT < 28) {
            alpha *= 2;
        }
        return Color.m17826l(color, RangesKt.m151906g(alpha, 1.0f), 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m10688b(long color, float alpha) {
        long jM10687a = m10687a(color, alpha);
        Color color2 = this.rippleColor;
        if (color2 == null ? false : Color.m17828n(color2.getValue(), jM10687a)) {
            return;
        }
        this.rippleColor = Color.m17822h(jM10687a);
        setColor(ColorStateList.valueOf(ColorKt.m17856j(jM10687a)));
    }

    /* JADX INFO: renamed from: c */
    public final void m10689c(int radius) {
        Integer num = this.rippleRadius;
        if (num != null && num.intValue() == radius) {
            return;
        }
        this.rippleRadius = Integer.valueOf(radius);
        if (Build.VERSION.SDK_INT >= 23) {
            MRadiusHelper.f15727a.m10690a(this, radius);
            return;
        }
        try {
            if (!f15722i) {
                f15722i = true;
                f15721h = RippleDrawable.class.getDeclaredMethod("setMaxRadius", Integer.TYPE);
            }
            Method method = f15721h;
            if (method != null) {
                method.invoke(this, Integer.valueOf(radius));
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        if (!this.bounded) {
            this.projected = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.projected = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean isProjected() {
        return this.projected;
    }
}
