package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.TextStyleKt;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.font.FontStyle;
import androidx.compose.p005ui.text.font.FontSynthesis;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "", "minLines", "maxLines", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;II)Landroidx/compose/ui/Modifier;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)V", "", "typeface", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class HeightInLinesModifierKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m7075a(Modifier modifier, final TextStyle textStyle, final int i3, final int i4) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m7077b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("heightInLines");
                inspectorInfo.getProperties().m21411c("minLines", Integer.valueOf(i3));
                inspectorInfo.getProperties().m21411c("maxLines", Integer.valueOf(i4));
                inspectorInfo.getProperties().m21411c("textStyle", textStyle);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m7077b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: c */
            private static final Object m7078c(State state) {
                return state.getValue();
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m7079b(Modifier modifier2, Composer composer, int i5) {
                composer.mo14936q(408240218);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(408240218, i5, -1, "androidx.compose.foundation.text.heightInLines.<anonymous> (HeightInLinesModifier.kt:59)");
                }
                HeightInLinesModifierKt.m7076b(i3, i4);
                if (i3 == 1 && i4 == Integer.MAX_VALUE) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer.mo14933n();
                    return companion;
                }
                Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
                FontFamily.Resolver resolver = (FontFamily.Resolver) composer.mo14900C(CompositionLocalsKt.m21161g());
                LayoutDirection layoutDirection = (LayoutDirection) composer.mo14900C(CompositionLocalsKt.m21165k());
                boolean zMo14935p = composer.mo14935p(textStyle) | composer.mo14935p(layoutDirection);
                TextStyle textStyle2 = textStyle;
                Object objMo14909L = composer.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = TextStyleKt.m22450d(textStyle2, layoutDirection);
                    composer.mo14902E(objMo14909L);
                }
                TextStyle textStyle3 = (TextStyle) objMo14909L;
                boolean zMo14935p2 = composer.mo14935p(resolver) | composer.mo14935p(textStyle3);
                Object objMo14909L2 = composer.mo14909L();
                if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    FontFamily fontFamilyM22429j = textStyle3.m22429j();
                    FontWeight fontWeightM22434o = textStyle3.m22434o();
                    if (fontWeightM22434o == null) {
                        fontWeightM22434o = FontWeight.INSTANCE.m22885d();
                    }
                    FontStyle fontStyleM22432m = textStyle3.m22432m();
                    int value = fontStyleM22432m != null ? fontStyleM22432m.getValue() : FontStyle.INSTANCE.m22850b();
                    FontSynthesis fontSynthesisM22433n = textStyle3.m22433n();
                    objMo14909L2 = resolver.mo22797a(fontFamilyM22429j, fontWeightM22434o, value, fontSynthesisM22433n != null ? fontSynthesisM22433n.getValue() : FontSynthesis.INSTANCE.m22864a());
                    composer.mo14902E(objMo14909L2);
                }
                State state = (State) objMo14909L2;
                boolean zMo14935p3 = composer.mo14935p(m7078c(state)) | composer.mo14935p(density) | composer.mo14935p(resolver) | composer.mo14935p(textStyle) | composer.mo14935p(layoutDirection);
                Object objMo14909L3 = composer.mo14909L();
                if (zMo14935p3 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                    objMo14909L3 = Integer.valueOf(IntSize.m23636f(TextFieldDelegateKt.m7270a(textStyle3, density, resolver, TextFieldDelegateKt.m7272c(), 1)));
                    composer.mo14902E(objMo14909L3);
                }
                int iIntValue = ((Number) objMo14909L3).intValue();
                boolean zMo14935p4 = composer.mo14935p(layoutDirection) | composer.mo14935p(density) | composer.mo14935p(resolver) | composer.mo14935p(textStyle) | composer.mo14935p(m7078c(state));
                Object objMo14909L4 = composer.mo14909L();
                if (zMo14935p4 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                    objMo14909L4 = Integer.valueOf(IntSize.m23636f(TextFieldDelegateKt.m7270a(textStyle3, density, resolver, TextFieldDelegateKt.m7272c() + '\n' + TextFieldDelegateKt.m7272c(), 2)));
                    composer.mo14902E(objMo14909L4);
                }
                int iIntValue2 = ((Number) objMo14909L4).intValue() - iIntValue;
                int i6 = i3;
                Integer numValueOf = i6 == 1 ? null : Integer.valueOf(((i6 - 1) * iIntValue2) + iIntValue);
                int i7 = i4;
                Integer numValueOf2 = i7 != Integer.MAX_VALUE ? Integer.valueOf(iIntValue + (iIntValue2 * (i7 - 1))) : null;
                Modifier modifierM5464j = SizeKt.m5464j(Modifier.INSTANCE, numValueOf != null ? density.mo4394w(numValueOf.intValue()) : C1840Dp.INSTANCE.m23562c(), numValueOf2 != null ? density.mo4394w(numValueOf2.intValue()) : C1840Dp.INSTANCE.m23562c());
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierM5464j;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m7079b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static final void m7076b(int i3, int i4) {
        if (i3 <= 0 || i4 <= 0) {
            throw new IllegalArgumentException(("both minLines " + i3 + " and maxLines " + i4 + " must be greater than zero").toString());
        }
        if (i3 <= i4) {
            return;
        }
        throw new IllegalArgumentException(("minLines " + i3 + " must be less than or equal to maxLines " + i4).toString());
    }
}
