package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.PlatformMagnifierFactory;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DpSize;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "f", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class TextFieldSelectionManager_androidKt$textFieldMagnifier$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ TextFieldSelectionManager f11894g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldSelectionManager_androidKt$textFieldMagnifier$1(TextFieldSelectionManager textFieldSelectionManager) {
        super(3);
        this.f11894g = textFieldSelectionManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final long m9011g(MutableState mutableState) {
        return ((IntSize) mutableState.getValue()).getPackedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m9012i(MutableState mutableState, long j3) {
        mutableState.setValue(IntSize.m23632b(j3));
    }

    /* JADX INFO: renamed from: f */
    public final Modifier m9013f(Modifier modifier, Composer composer, int i3) {
        composer.mo14936q(1980580247);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1980580247, i3, -1, "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:48)");
        }
        final Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(IntSize.m23632b(IntSize.INSTANCE.m23641a()), null, 2, null);
            composer.mo14902E(objMo14909L);
        }
        final MutableState mutableState = (MutableState) objMo14909L;
        boolean zMo14911N = composer.mo14911N(this.f11894g);
        final TextFieldSelectionManager textFieldSelectionManager = this.f11894g;
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14911N || objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new Function0<Offset>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: b */
                public final long m9014b() {
                    return TextFieldSelectionManagerKt.m9001b(textFieldSelectionManager, TextFieldSelectionManager_androidKt$textFieldMagnifier$1.m9011g(mutableState));
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    return Offset.m17453d(m9014b());
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        Function0 function0 = (Function0) objMo14909L2;
        boolean zMo14935p = composer.mo14935p(density);
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14935p || objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = new Function1<Function0<? extends Offset>, Modifier>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Modifier invoke(final Function0 function1) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Function1<Density, Offset> function2 = new Function1<Density, Offset>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1.1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final long m9016b(Density density2) {
                            return ((Offset) function1.invoke()).getPackedValue();
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return Offset.m17453d(m9016b((Density) obj));
                        }
                    };
                    final Density density2 = density;
                    final MutableState mutableState2 = mutableState;
                    return Magnifier_androidKt.m4125e(companion2, function2, (490 & 2) != 0 ? null : null, (490 & 4) != 0 ? null : new Function1<DpSize, Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9017b(long j3) {
                            MutableState mutableState3 = mutableState2;
                            Density density3 = density2;
                            TextFieldSelectionManager_androidKt$textFieldMagnifier$1.m9012i(mutableState3, IntSizeKt.m23642a(density3.mo4391b1(DpSize.m23586j(j3)), density3.mo4391b1(DpSize.m23585i(j3))));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9017b(((DpSize) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    }, (490 & 8) != 0 ? Float.NaN : 0.0f, (490 & 16) != 0 ? false : true, (490 & 32) != 0 ? DpSize.INSTANCE.m23590a() : 0L, (490 & 64) != 0 ? C1840Dp.INSTANCE.m23562c() : 0.0f, (490 & 128) != 0 ? C1840Dp.INSTANCE.m23562c() : 0.0f, (490 & 256) != 0, (490 & 512) == 0 ? PlatformMagnifierFactory.INSTANCE.m4191a() : null);
                }
            };
            composer.mo14902E(objMo14909L3);
        }
        Modifier modifierM8771d = SelectionMagnifierKt.m8771d(modifier, function0, (Function1) objMo14909L3);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierM8771d;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m9013f((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
