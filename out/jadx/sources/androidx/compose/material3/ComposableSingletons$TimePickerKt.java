package androidx.compose.material3;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComposableSingletons$TimePickerKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$TimePickerKt f17092a = new ComposableSingletons$TimePickerKt();

    /* JADX INFO: renamed from: b */
    public static Function3 f17093b = ComposableLambdaKt.m16514c(1425358052, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TimePickerKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m11358b(RowScope rowScope, Composer composer, int i3) {
            if ((i3 & 17) == 16 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1425358052, i3, -1, "androidx.compose.material3.ComposableSingletons$TimePickerKt.lambda-1.<anonymous> (TimePicker.kt:1277)");
            }
            Strings.Companion companion = Strings.INSTANCE;
            TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19614R), composer, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 131070);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m11358b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: c */
    public static Function3 f17094c = ComposableLambdaKt.m16514c(-1179219109, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TimePickerKt$lambda-2$1
        /* JADX INFO: renamed from: b */
        public final void m11359b(RowScope rowScope, Composer composer, int i3) {
            if ((i3 & 17) == 16 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1179219109, i3, -1, "androidx.compose.material3.ComposableSingletons$TimePickerKt.lambda-2.<anonymous> (TimePicker.kt:1291)");
            }
            Strings.Companion companion = Strings.INSTANCE;
            TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19628c0), composer, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 131070);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m11359b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function3 m11356a() {
        return f17093b;
    }

    /* JADX INFO: renamed from: b */
    public final Function3 m11357b() {
        return f17094c;
    }
}
