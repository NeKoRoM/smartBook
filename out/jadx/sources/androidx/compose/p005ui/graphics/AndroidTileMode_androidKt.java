package androidx.compose.p005ui.graphics;

import android.graphics.Shader;
import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/graphics/TileMode;", "Landroid/graphics/Shader$TileMode;", "a", "(I)Landroid/graphics/Shader$TileMode;", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidTileMode_androidKt {

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26435a;

        static {
            int[] iArr = new int[Shader.TileMode.values().length];
            try {
                iArr[Shader.TileMode.CLAMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Shader.TileMode.MIRROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Shader.TileMode.REPEAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26435a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Shader.TileMode m17699a(int i3) {
        TileMode.Companion companion = TileMode.INSTANCE;
        if (TileMode.m18198g(i3, companion.m18202a())) {
            return Shader.TileMode.CLAMP;
        }
        if (TileMode.m18198g(i3, companion.m18205d())) {
            return Shader.TileMode.REPEAT;
        }
        if (TileMode.m18198g(i3, companion.m18204c())) {
            return Shader.TileMode.MIRROR;
        }
        if (TileMode.m18198g(i3, companion.m18203b()) && Build.VERSION.SDK_INT >= 31) {
            return TileModeVerificationHelper.f26735a.m18207b();
        }
        return Shader.TileMode.CLAMP;
    }
}
