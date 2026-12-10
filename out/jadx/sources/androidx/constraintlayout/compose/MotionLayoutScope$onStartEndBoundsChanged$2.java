package androidx.constraintlayout.compose;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.OnPlacedModifierKt;
import androidx.compose.p005ui.node.Ref;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.core.state.WidgetFrame;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class MotionLayoutScope$onStartEndBoundsChanged$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Object f31529g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ MotionLayoutScope f31530h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function2 f31531i;

    /* JADX INFO: renamed from: b */
    public final Modifier m24221b(Modifier modifier, Composer composer, int i3) {
        composer.mo14936q(-1096247907);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1096247907, i3, -1, "androidx.constraintlayout.compose.MotionLayoutScope.onStartEndBoundsChanged.<anonymous> (MotionLayout.kt:712)");
        }
        boolean zMo14935p = composer.mo14935p(this.f31529g);
        Object obj = this.f31529g;
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = obj.toString();
            composer.mo14902E(objMo14909L);
        }
        final String str = (String) objMo14909L;
        Object objMo14909L2 = composer.mo14909L();
        Object obj2 = objMo14909L2;
        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
            int[] iArr = new int[4];
            for (int i4 = 0; i4 < 4; i4++) {
                iArr[i4] = 0;
            }
            composer.mo14902E(iArr);
            obj2 = iArr;
        }
        final int[] iArr2 = (int[]) obj2;
        Object objMo14909L3 = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        Object obj3 = objMo14909L3;
        if (objMo14909L3 == companion.m14946a()) {
            Ref ref = new Ref();
            ref.m20724b(Rect.INSTANCE.m17508a());
            composer.mo14902E(ref);
            obj3 = ref;
        }
        final Ref ref2 = (Ref) obj3;
        Object objMo14909L4 = composer.mo14909L();
        Object obj4 = objMo14909L4;
        if (objMo14909L4 == companion.m14946a()) {
            int[] iArr3 = new int[4];
            for (int i5 = 0; i5 < 4; i5++) {
                iArr3[i5] = 0;
            }
            composer.mo14902E(iArr3);
            obj4 = iArr3;
        }
        final int[] iArr4 = (int[]) obj4;
        Object objMo14909L5 = composer.mo14909L();
        Composer.Companion companion2 = Composer.INSTANCE;
        Object obj5 = objMo14909L5;
        if (objMo14909L5 == companion2.m14946a()) {
            Ref ref3 = new Ref();
            ref3.m20724b(Rect.INSTANCE.m17508a());
            composer.mo14902E(ref3);
            obj5 = ref3;
        }
        final Ref ref4 = (Ref) obj5;
        boolean zMo14911N = composer.mo14911N(this.f31530h) | composer.mo14935p(str) | composer.mo14911N(iArr2) | composer.mo14911N(ref2) | composer.mo14911N(iArr4) | composer.mo14911N(ref4) | composer.mo14935p(this.f31531i);
        final MotionLayoutScope motionLayoutScope = this.f31530h;
        final Function2 function2 = this.f31531i;
        Object objMo14909L6 = composer.mo14909L();
        if (zMo14911N || objMo14909L6 == companion2.m14946a()) {
            objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutScope$onStartEndBoundsChanged$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m24222b(LayoutCoordinates layoutCoordinates) {
                    boolean z2;
                    WidgetFrame widgetFrameM24986B = motionLayoutScope.measurer.getTransition().m24986B(str);
                    int i6 = widgetFrameM24986B.f32855b;
                    int[] iArr5 = iArr2;
                    boolean z3 = true;
                    if (i6 == iArr5[0] && widgetFrameM24986B.f32856c == iArr5[1] && widgetFrameM24986B.f32857d == iArr5[2] && widgetFrameM24986B.f32858e == iArr5[3]) {
                        z2 = false;
                    } else {
                        iArr5[0] = i6;
                        iArr5[1] = widgetFrameM24986B.f32856c;
                        iArr5[2] = widgetFrameM24986B.f32857d;
                        iArr5[3] = widgetFrameM24986B.f32858e;
                        Ref ref5 = ref2;
                        int[] iArr6 = iArr2;
                        ref5.m20724b(new Rect(iArr6[0], iArr6[1], iArr6[2], iArr6[3]));
                        z2 = true;
                    }
                    WidgetFrame widgetFrameM25011s = motionLayoutScope.measurer.getTransition().m25011s(str);
                    int i7 = widgetFrameM25011s.f32855b;
                    int[] iArr7 = iArr4;
                    if (i7 == iArr7[0] && widgetFrameM25011s.f32856c == iArr7[1] && widgetFrameM25011s.f32857d == iArr7[2] && widgetFrameM25011s.f32858e == iArr7[3]) {
                        z3 = z2;
                    } else {
                        iArr7[0] = i7;
                        iArr7[1] = widgetFrameM25011s.f32856c;
                        iArr7[2] = widgetFrameM25011s.f32857d;
                        iArr7[3] = widgetFrameM25011s.f32858e;
                        Ref ref6 = ref4;
                        int[] iArr8 = iArr4;
                        ref6.m20724b(new Rect(iArr8[0], iArr8[1], iArr8[2], iArr8[3]));
                    }
                    if (z3) {
                        Function2 function3 = function2;
                        Rect rectM17508a = (Rect) ref2.getValue();
                        if (rectM17508a == null) {
                            rectM17508a = Rect.INSTANCE.m17508a();
                        }
                        Rect rectM17508a2 = (Rect) ref4.getValue();
                        if (rectM17508a2 == null) {
                            rectM17508a2 = Rect.INSTANCE.m17508a();
                        }
                        function3.invoke(rectM17508a, rectM17508a2);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj6) {
                    m24222b((LayoutCoordinates) obj6);
                    return Unit.f175455a;
                }
            };
            composer.mo14902E(objMo14909L6);
        }
        Modifier modifierM19770a = OnPlacedModifierKt.m19770a(modifier, (Function1) objMo14909L6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierM19770a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m24221b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
