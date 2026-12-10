package com.kursx.smartbook.p225ui.picker.language;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.graphics.vector.VectorPainter;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.MetadataChangeSet;
import com.kursx.smartbook.drawables.DrawableRes;
import com.kursx.smartbook.drawables.DrawableResKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ComposableSingletons$LanguagePickerContentKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$LanguagePickerContentKt f121519a = new ComposableSingletons$LanguagePickerContentKt();

    /* JADX INFO: renamed from: b */
    public static Function2 f121520b = ComposableLambdaKt.m16514c(709151763, false, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.ComposableSingletons$LanguagePickerContentKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m111153b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(709151763, i3, -1, "com.kursx.smartbook.ui.picker.language.ComposableSingletons$LanguagePickerContentKt.lambda-1.<anonymous> (LanguagePickerContent.kt:83)");
            }
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_search_field, composer, 6), composer, 0), null, null, null, null, 0.0f, null, composer, VectorPainter.f27333n | 48, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m111153b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: c */
    public static Function3 f121521c = ComposableLambdaKt.m16514c(1644772181, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.ComposableSingletons$LanguagePickerContentKt$lambda-2$1
        /* JADX INFO: renamed from: b */
        public final void m111154b(RowScope TextButton, Composer composer, int i3) {
            Intrinsics.m151744j(TextButton, "$this$TextButton");
            if ((i3 & 17) == 16 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1644772181, i3, -1, "com.kursx.smartbook.ui.picker.language.ComposableSingletons$LanguagePickerContentKt.lambda-2.<anonymous> (LanguagePickerContent.kt:75)");
            }
            TextKt.m13179c(StringResKt.m109986d(StringRes.cancel, new Object[0], composer, 6), null, 0L, TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 199680, 0, 131030);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m111154b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: d */
    public static Function3 f121522d = ComposableLambdaKt.m16514c(1531478248, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.ComposableSingletons$LanguagePickerContentKt$lambda-3$1
        /* JADX INFO: renamed from: b */
        public final void m111155b(LazyItemScope item, Composer composer, int i3) {
            Intrinsics.m151744j(item, "$this$item");
            if ((i3 & 17) == 16 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1531478248, i3, -1, "com.kursx.smartbook.ui.picker.language.ComposableSingletons$LanguagePickerContentKt.lambda-3.<anonymous> (LanguagePickerContent.kt:109)");
            }
            SpacersKt.m111133e(16, composer, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m111155b((LazyItemScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: e */
    public static Function3 f121523e = ComposableLambdaKt.m16514c(-462141555, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.ComposableSingletons$LanguagePickerContentKt$lambda-4$1
        /* JADX INFO: renamed from: b */
        public final void m111156b(LazyItemScope item, Composer composer, int i3) {
            Intrinsics.m151744j(item, "$this$item");
            if ((i3 & 17) == 16 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-462141555, i3, -1, "com.kursx.smartbook.ui.picker.language.ComposableSingletons$LanguagePickerContentKt.lambda-4.<anonymous> (LanguagePickerContent.kt:122)");
            }
            SpacersKt.m111133e(8, composer, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m111156b((LazyItemScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function2 m111149a() {
        return f121520b;
    }

    /* JADX INFO: renamed from: b */
    public final Function3 m111150b() {
        return f121521c;
    }

    /* JADX INFO: renamed from: c */
    public final Function3 m111151c() {
        return f121522d;
    }

    /* JADX INFO: renamed from: d */
    public final Function3 m111152d() {
        return f121523e;
    }
}
