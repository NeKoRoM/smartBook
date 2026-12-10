package androidx.compose.material;

import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.colorspace.ColorSpace;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J²\u0001\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\b\n2\u0006\u0010\r\u001a\u00020\f2e\u0010\u0017\u001aa\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u000e¢\u0006\u0002\b\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a²\u0006\f\u0010\u0012\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/material/TextFieldTransitionScope;", "", "<init>", "()V", "Landroidx/compose/material/InputPhase;", "inputState", "Landroidx/compose/ui/graphics/Color;", "focusedTextStyleColor", "unfocusedTextStyleColor", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "contentColor", "", "showLabel", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "labelProgress", "labelTextStyleColor", "labelContentColor", "placeholderOpacity", "", "content", "a", "(Landroidx/compose/material/InputPhase;JJLkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function6;Landroidx/compose/runtime/Composer;I)V", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class TextFieldTransitionScope {

    /* JADX INFO: renamed from: a */
    public static final TextFieldTransitionScope f15263a = new TextFieldTransitionScope();

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15276a;

        static {
            int[] iArr = new int[InputPhase.values().length];
            try {
                iArr[InputPhase.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputPhase.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InputPhase.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15276a = iArr;
        }
    }

    private TextFieldTransitionScope() {
    }

    /* JADX INFO: renamed from: b */
    private static final float m10454b(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: c */
    private static final float m10455c(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: d */
    private static final long m10456d(State state) {
        return ((Color) state.getValue()).getValue();
    }

    /* JADX INFO: renamed from: e */
    private static final long m10457e(State state) {
        return ((Color) state.getValue()).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0191  */
    /* JADX WARN: Code duplicated, block: B:104:0x0198  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:124:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:127:0x021d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0229  */
    /* JADX WARN: Code duplicated, block: B:131:0x022c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0234  */
    /* JADX WARN: Code duplicated, block: B:137:0x0248  */
    /* JADX WARN: Code duplicated, block: B:139:0x0250  */
    /* JADX WARN: Code duplicated, block: B:142:0x0270  */
    /* JADX WARN: Code duplicated, block: B:145:0x027d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0280  */
    /* JADX WARN: Code duplicated, block: B:149:0x0288  */
    /* JADX WARN: Code duplicated, block: B:152:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:162:0x0308  */
    /* JADX WARN: Code duplicated, block: B:164:0x0310  */
    /* JADX WARN: Code duplicated, block: B:167:0x0398  */
    /* JADX WARN: Code duplicated, block: B:87:0x0132  */
    /* JADX WARN: Code duplicated, block: B:90:0x0177  */
    /* JADX WARN: Code duplicated, block: B:93:0x0183  */
    /* JADX WARN: Code duplicated, block: B:95:0x0186  */
    /* JADX WARN: Code duplicated, block: B:98:0x018b  */
    /* JADX INFO: renamed from: a */
    public final void m10458a(final InputPhase inputPhase, final long j3, final long j4, final Function3 function3, final boolean z2, final Function6 function6, Composer composer, final int i3) {
        int i4;
        float f3;
        float f4;
        int i5;
        int i6;
        float f5;
        int i7;
        InputPhase inputPhase2;
        long j5;
        ColorSpace colorSpaceM17831q;
        boolean zMo14935p;
        Object objMo14909L;
        InputPhase inputPhase3;
        long j6;
        InputPhase inputPhase4;
        long j7;
        ColorSpace colorSpaceM17831q2;
        boolean zMo14935p2;
        Object objMo14909L2;
        Composer composerMo14944y = composer.mo14944y(1988729962);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(inputPhase) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14941v(j4) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(function6) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1988729962, i4, -1, "androidx.compose.material.TextFieldTransitionScope.Transition (TextFieldImpl.kt:272)");
            }
            Transition transitionM3665h = TransitionKt.m3665h(inputPhase, "TextFieldInputState", composerMo14944y, (i4 & 14) | 48, 0);
            TextFieldTransitionScope$Transition$labelProgress$2 textFieldTransitionScope$Transition$labelProgress$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelProgress$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m10461b(Transition.Segment segment, Composer composer2, int i8) {
                    composer2.mo14936q(-611722692);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-611722692, i8, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:280)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m10461b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f175956a;
            TwoWayConverter twoWayConverterM3696i = VectorConvertersKt.m3696i(floatCompanionObject);
            InputPhase inputPhase5 = (InputPhase) transitionM3665h.m3604i();
            composerMo14944y.mo14936q(-1158004136);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1158004136, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:282)");
            }
            int[] iArr = WhenMappings.f15276a;
            int i8 = iArr[inputPhase5.ordinal()];
            float f6 = 0.0f;
            if (i8 == 1) {
                f3 = 1.0f;
            } else if (i8 != 2) {
                if (i8 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf = Float.valueOf(f3);
            InputPhase inputPhase6 = (InputPhase) transitionM3665h.m3612q();
            composerMo14944y.mo14936q(-1158004136);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1158004136, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:282)");
            }
            int i9 = iArr[inputPhase6.ordinal()];
            if (i9 != 1) {
                if (i9 == 2) {
                    f4 = 0.0f;
                } else if (i9 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                State stateM3661d = TransitionKt.m3661d(transitionM3665h, fValueOf, Float.valueOf(f4), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelProgress$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i, "LabelProgress", composerMo14944y, 196608);
                TextFieldTransitionScope$Transition$placeholderOpacity$2 textFieldTransitionScope$Transition$placeholderOpacity$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$placeholderOpacity$2
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m10463b(Transition.Segment segment, Composer composer2, int i10) {
                        FiniteAnimationSpec finiteAnimationSpecM3257m;
                        composer2.mo14936q(-1079955085);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1079955085, i10, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:292)");
                        }
                        InputPhase inputPhase7 = InputPhase.Focused;
                        InputPhase inputPhase8 = InputPhase.UnfocusedEmpty;
                        if (segment.mo2716a(inputPhase7, inputPhase8)) {
                            finiteAnimationSpecM3257m = AnimationSpecKt.m3258n(67, 0, EasingKt.m3363e(), 2, null);
                        } else {
                            finiteAnimationSpecM3257m = (segment.mo2716a(inputPhase8, inputPhase7) || segment.mo2716a(InputPhase.UnfocusedNotEmpty, inputPhase8)) ? AnimationSpecKt.m3257m(83, 67, EasingKt.m3363e()) : AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return finiteAnimationSpecM3257m;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m10463b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                TwoWayConverter twoWayConverterM3696i2 = VectorConvertersKt.m3696i(floatCompanionObject);
                InputPhase inputPhase7 = (InputPhase) transitionM3665h.m3604i();
                composerMo14944y.mo14936q(-1376159017);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1376159017, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:310)");
                }
                i5 = iArr[inputPhase7.ordinal()];
                if (i5 != 1) {
                    if (i5 != 2) {
                        i6 = 3;
                        if (i5 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i6 = 3;
                        if (z2) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composerMo14944y.mo14933n();
                        Float fValueOf2 = Float.valueOf(f5);
                        InputPhase inputPhase8 = (InputPhase) transitionM3665h.m3612q();
                        composerMo14944y.mo14936q(-1376159017);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1376159017, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:310)");
                        }
                        i7 = iArr[inputPhase8.ordinal()];
                        if (i7 == 1) {
                            f6 = 1.0f;
                        } else if (i7 != 2) {
                            if (i7 != i6) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else if (!z2) {
                            f6 = 1.0f;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composerMo14944y.mo14933n();
                        State stateM3661d2 = TransitionKt.m3661d(transitionM3665h, fValueOf2, Float.valueOf(f6), (FiniteAnimationSpec) textFieldTransitionScope$Transition$placeholderOpacity$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i2, "PlaceholderOpacity", composerMo14944y, 196608);
                        TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                            /* JADX INFO: renamed from: b */
                            public final FiniteAnimationSpec m10462b(Transition.Segment segment, Composer composer2, int i10) {
                                composer2.mo14936q(-130058045);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-130058045, i10, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:318)");
                                }
                                TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                composer2.mo14933n();
                                return tweenSpecM3258n;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return m10462b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                            }
                        };
                        inputPhase2 = (InputPhase) transitionM3665h.m3612q();
                        composerMo14944y.mo14936q(-1490209928);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                        }
                        if (iArr[inputPhase2.ordinal()] == 1) {
                            j5 = j3;
                        } else {
                            j5 = j4;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composerMo14944y.mo14933n();
                        colorSpaceM17831q = Color.m17831q(j5);
                        zMo14935p = composerMo14944y.mo14935p(colorSpaceM17831q);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        TwoWayConverter twoWayConverter = (TwoWayConverter) objMo14909L;
                        inputPhase3 = (InputPhase) transitionM3665h.m3604i();
                        composerMo14944y.mo14936q(-1490209928);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                        }
                        if (iArr[inputPhase3.ordinal()] == 1) {
                            j6 = j3;
                        } else {
                            j6 = j4;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composerMo14944y.mo14933n();
                        Color colorM17822h = Color.m17822h(j6);
                        inputPhase4 = (InputPhase) transitionM3665h.m3612q();
                        composerMo14944y.mo14936q(-1490209928);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                        }
                        if (iArr[inputPhase4.ordinal()] == 1) {
                            j7 = j3;
                        } else {
                            j7 = j4;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composerMo14944y.mo14933n();
                        State stateM3661d3 = TransitionKt.m3661d(transitionM3665h, colorM17822h, Color.m17822h(j7), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelTextStyleColor$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverter, "LabelTextStyleColor", composerMo14944y, 196608);
                        TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                            /* JADX INFO: renamed from: b */
                            public final FiniteAnimationSpec m10460b(Transition.Segment segment, Composer composer2, int i10) {
                                composer2.mo14936q(-32667848);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-32667848, i10, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:328)");
                                }
                                TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                composer2.mo14933n();
                                return tweenSpecM3258n;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return m10460b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                            }
                        };
                        int i10 = (i4 & 7168) | 384;
                        colorSpaceM17831q2 = Color.m17831q(((Color) function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf((i10 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED))).getValue());
                        zMo14935p2 = composerMo14944y.mo14935p(colorSpaceM17831q2);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Object objM3604i = transitionM3665h.m3604i();
                        int i11 = ((((i10 << 3) & 57344) | 3072) >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        function6.invoke(Float.valueOf(m10454b(stateM3661d)), Color.m17822h(m10456d(stateM3661d3)), Color.m17822h(m10457e(TransitionKt.m3661d(transitionM3665h, function3.invoke(objM3604i, composerMo14944y, Integer.valueOf(i11)), function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf(i11)), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelContentColor$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), (TwoWayConverter) objMo14909L2, "LabelContentColor", composerMo14944y, 196608))), Float.valueOf(m10455c(stateM3661d2)), composerMo14944y, Integer.valueOf((i4 >> 3) & 57344));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }
                    f5 = 0.0f;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composerMo14944y.mo14933n();
                    Float fValueOf3 = Float.valueOf(f5);
                    InputPhase inputPhase9 = (InputPhase) transitionM3665h.m3612q();
                    composerMo14944y.mo14936q(-1376159017);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1376159017, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:310)");
                    }
                    i7 = iArr[inputPhase9.ordinal()];
                    if (i7 == 1) {
                        f6 = 1.0f;
                    } else if (i7 != 2) {
                        if (i7 != i6) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else if (!z2) {
                        f6 = 1.0f;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composerMo14944y.mo14933n();
                    State stateM3661d4 = TransitionKt.m3661d(transitionM3665h, fValueOf3, Float.valueOf(f6), (FiniteAnimationSpec) textFieldTransitionScope$Transition$placeholderOpacity$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i2, "PlaceholderOpacity", composerMo14944y, 196608);
                    TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$3 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                        /* JADX INFO: renamed from: b */
                        public final FiniteAnimationSpec m10462b(Transition.Segment segment, Composer composer2, int i12) {
                            composer2.mo14936q(-130058045);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-130058045, i12, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:318)");
                            }
                            TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer2.mo14933n();
                            return tweenSpecM3258n;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m10462b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                        }
                    };
                    inputPhase2 = (InputPhase) transitionM3665h.m3612q();
                    composerMo14944y.mo14936q(-1490209928);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                    }
                    if (iArr[inputPhase2.ordinal()] == 1) {
                        j5 = j3;
                    } else {
                        j5 = j4;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composerMo14944y.mo14933n();
                    colorSpaceM17831q = Color.m17831q(j5);
                    zMo14935p = composerMo14944y.mo14935p(colorSpaceM17831q);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    TwoWayConverter twoWayConverter2 = (TwoWayConverter) objMo14909L;
                    inputPhase3 = (InputPhase) transitionM3665h.m3604i();
                    composerMo14944y.mo14936q(-1490209928);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                    }
                    if (iArr[inputPhase3.ordinal()] == 1) {
                        j6 = j3;
                    } else {
                        j6 = j4;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composerMo14944y.mo14933n();
                    Color colorM17822h2 = Color.m17822h(j6);
                    inputPhase4 = (InputPhase) transitionM3665h.m3612q();
                    composerMo14944y.mo14936q(-1490209928);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                    }
                    if (iArr[inputPhase4.ordinal()] == 1) {
                        j7 = j3;
                    } else {
                        j7 = j4;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composerMo14944y.mo14933n();
                    State stateM3661d5 = TransitionKt.m3661d(transitionM3665h, colorM17822h2, Color.m17822h(j7), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelTextStyleColor$3.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverter2, "LabelTextStyleColor", composerMo14944y, 196608);
                    TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$3 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                        /* JADX INFO: renamed from: b */
                        public final FiniteAnimationSpec m10460b(Transition.Segment segment, Composer composer2, int i12) {
                            composer2.mo14936q(-32667848);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-32667848, i12, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:328)");
                            }
                            TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer2.mo14933n();
                            return tweenSpecM3258n;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m10460b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                        }
                    };
                    int i12 = (i4 & 7168) | 384;
                    colorSpaceM17831q2 = Color.m17831q(((Color) function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf((i12 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED))).getValue());
                    zMo14935p2 = composerMo14944y.mo14935p(colorSpaceM17831q2);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Object objM3604i2 = transitionM3665h.m3604i();
                    int i13 = ((((i12 << 3) & 57344) | 3072) >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    function6.invoke(Float.valueOf(m10454b(stateM3661d)), Color.m17822h(m10456d(stateM3661d5)), Color.m17822h(m10457e(TransitionKt.m3661d(transitionM3665h, function3.invoke(objM3604i2, composerMo14944y, Integer.valueOf(i13)), function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf(i13)), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelContentColor$3.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), (TwoWayConverter) objMo14909L2, "LabelContentColor", composerMo14944y, 196608))), Float.valueOf(m10455c(stateM3661d4)), composerMo14944y, Integer.valueOf((i4 >> 3) & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    i6 = 3;
                }
                f5 = 1.0f;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Float fValueOf4 = Float.valueOf(f5);
                InputPhase inputPhase10 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(-1376159017);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1376159017, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:310)");
                }
                i7 = iArr[inputPhase10.ordinal()];
                if (i7 == 1) {
                    f6 = 1.0f;
                } else if (i7 != 2) {
                    if (i7 != i6) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z2) {
                    f6 = 1.0f;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                State stateM3661d6 = TransitionKt.m3661d(transitionM3665h, fValueOf4, Float.valueOf(f6), (FiniteAnimationSpec) textFieldTransitionScope$Transition$placeholderOpacity$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i2, "PlaceholderOpacity", composerMo14944y, 196608);
                TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$4 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m10462b(Transition.Segment segment, Composer composer2, int i14) {
                        composer2.mo14936q(-130058045);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-130058045, i14, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:318)");
                        }
                        TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m10462b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                inputPhase2 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(-1490209928);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                }
                if (iArr[inputPhase2.ordinal()] == 1) {
                    j5 = j3;
                } else {
                    j5 = j4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                colorSpaceM17831q = Color.m17831q(j5);
                zMo14935p = composerMo14944y.mo14935p(colorSpaceM17831q);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                TwoWayConverter twoWayConverter3 = (TwoWayConverter) objMo14909L;
                inputPhase3 = (InputPhase) transitionM3665h.m3604i();
                composerMo14944y.mo14936q(-1490209928);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                }
                if (iArr[inputPhase3.ordinal()] == 1) {
                    j6 = j3;
                } else {
                    j6 = j4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Color colorM17822h3 = Color.m17822h(j6);
                inputPhase4 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(-1490209928);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                }
                if (iArr[inputPhase4.ordinal()] == 1) {
                    j7 = j3;
                } else {
                    j7 = j4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                State stateM3661d7 = TransitionKt.m3661d(transitionM3665h, colorM17822h3, Color.m17822h(j7), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelTextStyleColor$4.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverter3, "LabelTextStyleColor", composerMo14944y, 196608);
                TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$4 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m10460b(Transition.Segment segment, Composer composer2, int i14) {
                        composer2.mo14936q(-32667848);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-32667848, i14, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:328)");
                        }
                        TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m10460b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                int i14 = (i4 & 7168) | 384;
                colorSpaceM17831q2 = Color.m17831q(((Color) function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf((i14 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED))).getValue());
                zMo14935p2 = composerMo14944y.mo14935p(colorSpaceM17831q2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Object objM3604i3 = transitionM3665h.m3604i();
                int i15 = ((((i14 << 3) & 57344) | 3072) >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                function6.invoke(Float.valueOf(m10454b(stateM3661d)), Color.m17822h(m10456d(stateM3661d7)), Color.m17822h(m10457e(TransitionKt.m3661d(transitionM3665h, function3.invoke(objM3604i3, composerMo14944y, Integer.valueOf(i15)), function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf(i15)), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelContentColor$4.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), (TwoWayConverter) objMo14909L2, "LabelContentColor", composerMo14944y, 196608))), Float.valueOf(m10455c(stateM3661d6)), composerMo14944y, Integer.valueOf((i4 >> 3) & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            f4 = 1.0f;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            State stateM3661d8 = TransitionKt.m3661d(transitionM3665h, fValueOf, Float.valueOf(f4), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelProgress$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i, "LabelProgress", composerMo14944y, 196608);
            TextFieldTransitionScope$Transition$placeholderOpacity$2 textFieldTransitionScope$Transition$placeholderOpacity$3 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$placeholderOpacity$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m10463b(Transition.Segment segment, Composer composer2, int i16) {
                    FiniteAnimationSpec finiteAnimationSpecM3257m;
                    composer2.mo14936q(-1079955085);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1079955085, i16, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:292)");
                    }
                    InputPhase inputPhase11 = InputPhase.Focused;
                    InputPhase inputPhase12 = InputPhase.UnfocusedEmpty;
                    if (segment.mo2716a(inputPhase11, inputPhase12)) {
                        finiteAnimationSpecM3257m = AnimationSpecKt.m3258n(67, 0, EasingKt.m3363e(), 2, null);
                    } else {
                        finiteAnimationSpecM3257m = (segment.mo2716a(inputPhase12, inputPhase11) || segment.mo2716a(InputPhase.UnfocusedNotEmpty, inputPhase12)) ? AnimationSpecKt.m3257m(83, 67, EasingKt.m3363e()) : AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return finiteAnimationSpecM3257m;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m10463b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            TwoWayConverter twoWayConverterM3696i3 = VectorConvertersKt.m3696i(floatCompanionObject);
            InputPhase inputPhase11 = (InputPhase) transitionM3665h.m3604i();
            composerMo14944y.mo14936q(-1376159017);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1376159017, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:310)");
            }
            i5 = iArr[inputPhase11.ordinal()];
            if (i5 != 1) {
                if (i5 != 2) {
                    i6 = 3;
                    if (i5 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i6 = 3;
                    if (z2) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composerMo14944y.mo14933n();
                    Float fValueOf5 = Float.valueOf(f5);
                    InputPhase inputPhase12 = (InputPhase) transitionM3665h.m3612q();
                    composerMo14944y.mo14936q(-1376159017);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1376159017, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:310)");
                    }
                    i7 = iArr[inputPhase12.ordinal()];
                    if (i7 == 1) {
                        f6 = 1.0f;
                    } else if (i7 != 2) {
                        if (i7 != i6) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else if (!z2) {
                        f6 = 1.0f;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composerMo14944y.mo14933n();
                    State stateM3661d9 = TransitionKt.m3661d(transitionM3665h, fValueOf5, Float.valueOf(f6), (FiniteAnimationSpec) textFieldTransitionScope$Transition$placeholderOpacity$3.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i3, "PlaceholderOpacity", composerMo14944y, 196608);
                    TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$5 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                        /* JADX INFO: renamed from: b */
                        public final FiniteAnimationSpec m10462b(Transition.Segment segment, Composer composer2, int i16) {
                            composer2.mo14936q(-130058045);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-130058045, i16, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:318)");
                            }
                            TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer2.mo14933n();
                            return tweenSpecM3258n;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m10462b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                        }
                    };
                    inputPhase2 = (InputPhase) transitionM3665h.m3612q();
                    composerMo14944y.mo14936q(-1490209928);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                    }
                    if (iArr[inputPhase2.ordinal()] == 1) {
                        j5 = j3;
                    } else {
                        j5 = j4;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composerMo14944y.mo14933n();
                    colorSpaceM17831q = Color.m17831q(j5);
                    zMo14935p = composerMo14944y.mo14935p(colorSpaceM17831q);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    TwoWayConverter twoWayConverter4 = (TwoWayConverter) objMo14909L;
                    inputPhase3 = (InputPhase) transitionM3665h.m3604i();
                    composerMo14944y.mo14936q(-1490209928);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                    }
                    if (iArr[inputPhase3.ordinal()] == 1) {
                        j6 = j3;
                    } else {
                        j6 = j4;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composerMo14944y.mo14933n();
                    Color colorM17822h4 = Color.m17822h(j6);
                    inputPhase4 = (InputPhase) transitionM3665h.m3612q();
                    composerMo14944y.mo14936q(-1490209928);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                    }
                    if (iArr[inputPhase4.ordinal()] == 1) {
                        j7 = j3;
                    } else {
                        j7 = j4;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composerMo14944y.mo14933n();
                    State stateM3661d10 = TransitionKt.m3661d(transitionM3665h, colorM17822h4, Color.m17822h(j7), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelTextStyleColor$5.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverter4, "LabelTextStyleColor", composerMo14944y, 196608);
                    TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$5 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                        /* JADX INFO: renamed from: b */
                        public final FiniteAnimationSpec m10460b(Transition.Segment segment, Composer composer2, int i16) {
                            composer2.mo14936q(-32667848);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-32667848, i16, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:328)");
                            }
                            TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer2.mo14933n();
                            return tweenSpecM3258n;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m10460b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                        }
                    };
                    int i16 = (i4 & 7168) | 384;
                    colorSpaceM17831q2 = Color.m17831q(((Color) function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf((i16 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED))).getValue());
                    zMo14935p2 = composerMo14944y.mo14935p(colorSpaceM17831q2);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Object objM3604i4 = transitionM3665h.m3604i();
                    int i17 = ((((i16 << 3) & 57344) | 3072) >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    function6.invoke(Float.valueOf(m10454b(stateM3661d8)), Color.m17822h(m10456d(stateM3661d10)), Color.m17822h(m10457e(TransitionKt.m3661d(transitionM3665h, function3.invoke(objM3604i4, composerMo14944y, Integer.valueOf(i17)), function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf(i17)), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelContentColor$5.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), (TwoWayConverter) objMo14909L2, "LabelContentColor", composerMo14944y, 196608))), Float.valueOf(m10455c(stateM3661d9)), composerMo14944y, Integer.valueOf((i4 >> 3) & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                f5 = 0.0f;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Float fValueOf6 = Float.valueOf(f5);
                InputPhase inputPhase13 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(-1376159017);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1376159017, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:310)");
                }
                i7 = iArr[inputPhase13.ordinal()];
                if (i7 == 1) {
                    f6 = 1.0f;
                } else if (i7 != 2) {
                    if (i7 != i6) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z2) {
                    f6 = 1.0f;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                State stateM3661d11 = TransitionKt.m3661d(transitionM3665h, fValueOf6, Float.valueOf(f6), (FiniteAnimationSpec) textFieldTransitionScope$Transition$placeholderOpacity$3.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i3, "PlaceholderOpacity", composerMo14944y, 196608);
                TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$6 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m10462b(Transition.Segment segment, Composer composer2, int i18) {
                        composer2.mo14936q(-130058045);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-130058045, i18, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:318)");
                        }
                        TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m10462b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                inputPhase2 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(-1490209928);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                }
                if (iArr[inputPhase2.ordinal()] == 1) {
                    j5 = j3;
                } else {
                    j5 = j4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                colorSpaceM17831q = Color.m17831q(j5);
                zMo14935p = composerMo14944y.mo14935p(colorSpaceM17831q);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                TwoWayConverter twoWayConverter5 = (TwoWayConverter) objMo14909L;
                inputPhase3 = (InputPhase) transitionM3665h.m3604i();
                composerMo14944y.mo14936q(-1490209928);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                }
                if (iArr[inputPhase3.ordinal()] == 1) {
                    j6 = j3;
                } else {
                    j6 = j4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Color colorM17822h5 = Color.m17822h(j6);
                inputPhase4 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(-1490209928);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
                }
                if (iArr[inputPhase4.ordinal()] == 1) {
                    j7 = j3;
                } else {
                    j7 = j4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                State stateM3661d12 = TransitionKt.m3661d(transitionM3665h, colorM17822h5, Color.m17822h(j7), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelTextStyleColor$6.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverter5, "LabelTextStyleColor", composerMo14944y, 196608);
                TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$6 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m10460b(Transition.Segment segment, Composer composer2, int i18) {
                        composer2.mo14936q(-32667848);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-32667848, i18, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:328)");
                        }
                        TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m10460b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                int i18 = (i4 & 7168) | 384;
                colorSpaceM17831q2 = Color.m17831q(((Color) function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf((i18 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED))).getValue());
                zMo14935p2 = composerMo14944y.mo14935p(colorSpaceM17831q2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Object objM3604i5 = transitionM3665h.m3604i();
                int i19 = ((((i18 << 3) & 57344) | 3072) >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                function6.invoke(Float.valueOf(m10454b(stateM3661d8)), Color.m17822h(m10456d(stateM3661d12)), Color.m17822h(m10457e(TransitionKt.m3661d(transitionM3665h, function3.invoke(objM3604i5, composerMo14944y, Integer.valueOf(i19)), function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf(i19)), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelContentColor$6.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), (TwoWayConverter) objMo14909L2, "LabelContentColor", composerMo14944y, 196608))), Float.valueOf(m10455c(stateM3661d11)), composerMo14944y, Integer.valueOf((i4 >> 3) & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                i6 = 3;
            }
            f5 = 1.0f;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf7 = Float.valueOf(f5);
            InputPhase inputPhase14 = (InputPhase) transitionM3665h.m3612q();
            composerMo14944y.mo14936q(-1376159017);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1376159017, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:310)");
            }
            i7 = iArr[inputPhase14.ordinal()];
            if (i7 == 1) {
                f6 = 1.0f;
            } else if (i7 != 2) {
                if (i7 != i6) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (!z2) {
                f6 = 1.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            State stateM3661d13 = TransitionKt.m3661d(transitionM3665h, fValueOf7, Float.valueOf(f6), (FiniteAnimationSpec) textFieldTransitionScope$Transition$placeholderOpacity$3.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i3, "PlaceholderOpacity", composerMo14944y, 196608);
            TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$7 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m10462b(Transition.Segment segment, Composer composer2, int i110) {
                    composer2.mo14936q(-130058045);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-130058045, i110, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:318)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m10462b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            inputPhase2 = (InputPhase) transitionM3665h.m3612q();
            composerMo14944y.mo14936q(-1490209928);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
            }
            if (iArr[inputPhase2.ordinal()] == 1) {
                j5 = j3;
            } else {
                j5 = j4;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            colorSpaceM17831q = Color.m17831q(j5);
            zMo14935p = composerMo14944y.mo14935p(colorSpaceM17831q);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q);
                composerMo14944y.mo14902E(objMo14909L);
            }
            TwoWayConverter twoWayConverter6 = (TwoWayConverter) objMo14909L;
            inputPhase3 = (InputPhase) transitionM3665h.m3604i();
            composerMo14944y.mo14936q(-1490209928);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
            }
            if (iArr[inputPhase3.ordinal()] == 1) {
                j6 = j3;
            } else {
                j6 = j4;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Color colorM17822h6 = Color.m17822h(j6);
            inputPhase4 = (InputPhase) transitionM3665h.m3612q();
            composerMo14944y.mo14936q(-1490209928);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1490209928, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:321)");
            }
            if (iArr[inputPhase4.ordinal()] == 1) {
                j7 = j3;
            } else {
                j7 = j4;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            State stateM3661d14 = TransitionKt.m3661d(transitionM3665h, colorM17822h6, Color.m17822h(j7), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelTextStyleColor$7.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverter6, "LabelTextStyleColor", composerMo14944y, 196608);
            TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$7 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m10460b(Transition.Segment segment, Composer composer2, int i110) {
                    composer2.mo14936q(-32667848);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-32667848, i110, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:328)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m10460b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            int i110 = (i4 & 7168) | 384;
            colorSpaceM17831q2 = Color.m17831q(((Color) function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf((i110 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED))).getValue());
            zMo14935p2 = composerMo14944y.mo14935p(colorSpaceM17831q2);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(Color.INSTANCE).invoke(colorSpaceM17831q2);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Object objM3604i6 = transitionM3665h.m3604i();
            int i111 = ((((i110 << 3) & 57344) | 3072) >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            function6.invoke(Float.valueOf(m10454b(stateM3661d8)), Color.m17822h(m10456d(stateM3661d14)), Color.m17822h(m10457e(TransitionKt.m3661d(transitionM3665h, function3.invoke(objM3604i6, composerMo14944y, Integer.valueOf(i111)), function3.invoke(transitionM3665h.m3612q(), composerMo14944y, Integer.valueOf(i111)), (FiniteAnimationSpec) textFieldTransitionScope$Transition$labelContentColor$7.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), (TwoWayConverter) objMo14909L2, "LabelContentColor", composerMo14944y, 196608))), Float.valueOf(m10455c(stateM3661d13)), composerMo14944y, Integer.valueOf((i4 >> 3) & 57344));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10459b(Composer composer2, int i20) {
                    this.f15264g.m10458a(inputPhase, j3, j4, function3, z2, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10459b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
