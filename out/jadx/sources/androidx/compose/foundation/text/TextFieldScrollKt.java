package androidx.compose.foundation.text;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.input.TextFieldValue;
import androidx.compose.p005ui.text.input.TransformedText;
import androidx.compose.p005ui.text.input.VisualTransformation;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u001c\u001a\u00020\u001b*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "scrollerPosition", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "", "enabled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/TextFieldScrollerPosition;Landroidx/compose/foundation/interaction/MutableInteractionSource;Z)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/text/input/TextFieldValue;", "textFieldValue", "Landroidx/compose/ui/text/input/VisualTransformation;", "visualTransformation", "Lkotlin/Function0;", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "textLayoutResultProvider", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/TextFieldScrollerPosition;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Density;", "", "cursorOffset", "Landroidx/compose/ui/text/input/TransformedText;", "transformedText", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "rtl", "textFieldWidth", "Landroidx/compose/ui/geometry/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/unit/Density;ILandroidx/compose/ui/text/input/TransformedText;Landroidx/compose/ui/text/TextLayoutResult;ZI)Landroidx/compose/ui/geometry/Rect;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldScrollKt {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10439a;

        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                iArr[Orientation.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Orientation.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10439a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Rect m7313b(Density density, int i3, TransformedText transformedText, TextLayoutResult textLayoutResult, boolean z2, int i4) {
        Rect rectM17508a;
        if (textLayoutResult == null || (rectM17508a = textLayoutResult.m22352e(transformedText.getOffsetMapping().mo7407b(i3))) == null) {
            rectM17508a = Rect.INSTANCE.m17508a();
        }
        Rect rect = rectM17508a;
        int iMo4391b1 = density.mo4391b1(TextFieldCursorKt.m7253b());
        return Rect.m17481h(rect, z2 ? (i4 - rect.m17496o()) - iMo4391b1 : rect.m17496o(), 0.0f, z2 ? i4 - rect.m17496o() : rect.m17496o() + iMo4391b1, 0.0f, 10, null);
    }

    /* JADX INFO: renamed from: c */
    public static final Modifier m7314c(Modifier modifier, TextFieldScrollerPosition textFieldScrollerPosition, TextFieldValue textFieldValue, VisualTransformation visualTransformation, Function0 function0) {
        Modifier verticalScrollLayoutModifier;
        Orientation orientationM7325f = textFieldScrollerPosition.m7325f();
        int iM7324e = textFieldScrollerPosition.m7324e(textFieldValue.getSelection());
        textFieldScrollerPosition.m7327i(textFieldValue.getSelection());
        TransformedText transformedTextM7410c = ValidatingOffsetMappingKt.m7410c(visualTransformation, textFieldValue.getText());
        int i3 = WhenMappings.f10439a[orientationM7325f.ordinal()];
        if (i3 == 1) {
            verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition, iM7324e, transformedTextM7410c, function0);
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition, iM7324e, transformedTextM7410c, function0);
        }
        return ClipKt.m17132b(modifier).mo2732j0(verticalScrollLayoutModifier);
    }

    /* JADX INFO: renamed from: d */
    public static final Modifier m7315d(Modifier modifier, final TextFieldScrollerPosition textFieldScrollerPosition, final MutableInteractionSource mutableInteractionSource, final boolean z2) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m7316b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("textFieldScrollable");
                inspectorInfo.getProperties().m21411c("scrollerPosition", textFieldScrollerPosition);
                inspectorInfo.getProperties().m21411c("interactionSource", mutableInteractionSource);
                inspectorInfo.getProperties().m21411c("enabled", Boolean.valueOf(z2));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m7316b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m7317b(Modifier modifier2, Composer composer, int i3) {
                composer.mo14936q(805428266);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(805428266, i3, -1, "androidx.compose.foundation.text.textFieldScrollable.<anonymous> (TextFieldScroll.kt:68)");
                }
                boolean z3 = textFieldScrollerPosition.m7325f() == Orientation.Vertical || !(composer.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl);
                boolean zMo14935p = composer.mo14935p(textFieldScrollerPosition);
                final TextFieldScrollerPosition textFieldScrollerPosition2 = textFieldScrollerPosition;
                Object objMo14909L = composer.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function1<Float, Float>() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$scrollableState$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Float m7318b(float f3) {
                            float fM7323d = textFieldScrollerPosition2.m7323d() + f3;
                            if (fM7323d > textFieldScrollerPosition2.m7322c()) {
                                f3 = textFieldScrollerPosition2.m7322c() - textFieldScrollerPosition2.m7323d();
                            } else if (fM7323d < 0.0f) {
                                f3 = -textFieldScrollerPosition2.m7323d();
                            }
                            TextFieldScrollerPosition textFieldScrollerPosition3 = textFieldScrollerPosition2;
                            textFieldScrollerPosition3.m7326h(textFieldScrollerPosition3.m7323d() + f3);
                            return Float.valueOf(f3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m7318b(((Number) obj).floatValue());
                        }
                    };
                    composer.mo14902E(objMo14909L);
                }
                final ScrollableState scrollableStateM4761b = ScrollableStateKt.m4761b((Function1) objMo14909L, composer, 0);
                boolean zMo14935p2 = composer.mo14935p(scrollableStateM4761b) | composer.mo14935p(textFieldScrollerPosition);
                final TextFieldScrollerPosition textFieldScrollerPosition3 = textFieldScrollerPosition;
                Object objMo14909L2 = composer.mo14909L();
                if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new ScrollableState(textFieldScrollerPosition3) { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1

                        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                        private final State canScrollForward;

                        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                        private final State canScrollBackward;

                        {
                            this.canScrollForward = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.valueOf(textFieldScrollerPosition3.m7323d() < textFieldScrollerPosition3.m7322c());
                                }
                            });
                            this.canScrollBackward = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollBackward$2
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    return Boolean.valueOf(textFieldScrollerPosition3.m7323d() > 0.0f);
                                }
                            });
                        }

                        @Override // androidx.compose.foundation.gestures.ScrollableState
                        /* JADX INFO: renamed from: a */
                        public float mo4231a(float delta) {
                            return this.f10447a.mo4231a(delta);
                        }

                        @Override // androidx.compose.foundation.gestures.ScrollableState
                        /* JADX INFO: renamed from: b */
                        public boolean mo4232b() {
                            return this.f10447a.mo4232b();
                        }

                        @Override // androidx.compose.foundation.gestures.ScrollableState
                        /* JADX INFO: renamed from: c */
                        public boolean mo4233c() {
                            return ((Boolean) this.canScrollForward.getValue()).booleanValue();
                        }

                        @Override // androidx.compose.foundation.gestures.ScrollableState
                        /* JADX INFO: renamed from: d */
                        public boolean mo4234d() {
                            return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
                        }

                        @Override // androidx.compose.foundation.gestures.ScrollableState
                        /* JADX INFO: renamed from: e */
                        public Object mo4235e(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
                            return this.f10447a.mo4235e(mutatePriority, function2, continuation);
                        }
                    };
                    composer.mo14902E(objMo14909L2);
                }
                Modifier modifierM4733g = ScrollableKt.m4733g(Modifier.INSTANCE, (C0835x4ee6fee2) objMo14909L2, textFieldScrollerPosition.m7325f(), (16 & 4) != 0 ? true : z2 && textFieldScrollerPosition.m7322c() != 0.0f, (16 & 8) != 0 ? false : z3, (16 & 16) != 0 ? null : null, (16 & 32) != 0 ? null : mutableInteractionSource);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierM4733g;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m7317b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        });
    }
}
