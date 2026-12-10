package androidx.compose.p005ui.unit;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", "density", "fontScale", "Landroidx/compose/ui/unit/Density;", "a", "(FF)Landroidx/compose/ui/unit/Density;", "ui-unit_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DensityKt {
    /* JADX INFO: renamed from: a */
    public static final Density m23546a(float f3, float f4) {
        return new DensityImpl(f3, f4);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Density m23547b(float f3, float f4, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f4 = 1.0f;
        }
        return m23546a(f3, f4);
    }
}
