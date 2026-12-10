package androidx.compose.material3;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/graphics/Color;", "a", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalContentColor", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ContentColorKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f17097a = CompositionLocalKt.m15172e(null, new Function0<Color>() { // from class: androidx.compose.material3.ContentColorKt$LocalContentColor$1
        /* JADX INFO: renamed from: b */
        public final long m11361b() {
            return Color.INSTANCE.m17837a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.m17822h(m11361b());
        }
    }, 1, null);

    /* JADX INFO: renamed from: a */
    public static final ProvidableCompositionLocal m11360a() {
        return f17097a;
    }
}
