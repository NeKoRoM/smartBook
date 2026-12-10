package androidx.compose.material3;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material3.tokens.RadioButtonTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.Fill;
import androidx.compose.p005ui.graphics.drawscope.Stroke;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aQ\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, m150671d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Landroidx/compose/material3/RadioButtonColors;", "colors", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "a", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/RadioButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "F", "RadioButtonPadding", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "RadioButtonDotSize", "c", "RadioStrokeWidth", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RadioButtonKt {

    /* JADX INFO: renamed from: a */
    private static final float f19658a;

    /* JADX INFO: renamed from: b */
    private static final float f19659b = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: c */
    private static final float f19660c;

    static {
        float f3 = 2;
        f19658a = C1840Dp.m23553h(f3);
        f19660c = C1840Dp.m23553h(f3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:103:0x0156  */
    /* JADX WARN: Code duplicated, block: B:104:0x0197  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:120:0x020d  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x009c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x0101  */
    /* JADX WARN: Code duplicated, block: B:96:0x010e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0117  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX INFO: renamed from: a */
    public static final void m12469a(final boolean z2, final Function0 function0, Modifier modifier, boolean z3, RadioButtonColors radioButtonColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i3, final int i4) {
        int i5;
        final Modifier modifier2;
        int i6;
        boolean z4;
        int i7;
        RadioButtonColors radioButtonColorsM12467a;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        int i9;
        Modifier modifier3;
        Modifier modifier4;
        boolean z5;
        RadioButtonColors radioButtonColors2;
        float fM23553h;
        final State stateM3211c;
        final State stateM12466a;
        int i10;
        ?? r12;
        boolean z6;
        Modifier modifierM6835a;
        Modifier modifierM11928b;
        boolean zMo14935p;
        Object objMo14909L;
        final RadioButtonColors radioButtonColors3;
        final boolean z7;
        final MutableInteractionSource mutableInteractionSource3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        Composer composerMo14944y = composer.mo14944y(408580840);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        int i12 = i4 & 4;
        if (i12 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        radioButtonColorsM12467a = radioButtonColors;
                        if (composerMo14944y.mo14935p(radioButtonColorsM12467a)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i11;
                    } else {
                        radioButtonColorsM12467a = radioButtonColors;
                    }
                    i11 = Segment.SIZE;
                    i5 |= i11;
                } else {
                    radioButtonColorsM12467a = radioButtonColors;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                            }
                            if (i8 != 0) {
                                modifier4 = modifier3;
                                z5 = z4;
                                radioButtonColors2 = radioButtonColorsM12467a;
                                mutableInteractionSource = null;
                            } else {
                                modifier4 = modifier3;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                            }
                            if (z2) {
                                fM23553h = C1840Dp.m23553h(f19659b / 2);
                            } else {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                            stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            composerMo14944y.mo14936q(1327106656);
                            if (function0 != null) {
                                r12 = 0;
                                z6 = z5;
                                i10 = 2;
                                modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                            } else {
                                i10 = 2;
                                r12 = 0;
                                z6 = z5;
                                modifierM6835a = Modifier.INSTANCE;
                            }
                            composerMo14944y.mo14933n();
                            if (function0 != null) {
                                modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                            } else {
                                modifierM11928b = Modifier.INSTANCE;
                            }
                            Modifier modifierM5469o = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                            zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12471b(DrawScope drawScope) {
                                        float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                        float f3 = 2;
                                        float f4 = fMo4383D1 / f3;
                                        DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                        if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12471b((DrawScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            CanvasKt.m3938b(modifierM5469o, (Function1) objMo14909L, composerMo14944y, r12);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier2 = modifier4;
                            radioButtonColors3 = radioButtonColors2;
                            z7 = z6;
                            mutableInteractionSource3 = mutableInteractionSource;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                            modifier4 = modifier2;
                        }
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                        }
                        if (z2) {
                            fM23553h = C1840Dp.m23553h(f19659b / 2);
                        } else {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                        stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        composerMo14944y.mo14936q(1327106656);
                        if (function0 != null) {
                            r12 = 0;
                            z6 = z5;
                            i10 = 2;
                            modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                        } else {
                            i10 = 2;
                            r12 = 0;
                            z6 = z5;
                            modifierM6835a = Modifier.INSTANCE;
                        }
                        composerMo14944y.mo14933n();
                        if (function0 != null) {
                            modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                        } else {
                            modifierM11928b = Modifier.INSTANCE;
                        }
                        Modifier modifierM5469o2 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                        zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12471b(DrawScope drawScope) {
                                    float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                    float f3 = 2;
                                    float f4 = fMo4383D1 / f3;
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                    if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                        DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12471b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12471b(DrawScope drawScope) {
                                    float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                    float f3 = 2;
                                    float f4 = fMo4383D1 / f3;
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                    if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                        DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12471b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        CanvasKt.m3938b(modifierM5469o2, (Function1) objMo14909L, composerMo14944y, r12);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier4;
                        radioButtonColors3 = radioButtonColors2;
                        z7 = z6;
                        mutableInteractionSource3 = mutableInteractionSource;
                    } else {
                        composerMo14944y.mo14930k();
                        z7 = z4;
                        radioButtonColors3 = radioButtonColorsM12467a;
                        composerMo14944y = composerMo14944y;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12472b(Composer composer2, int i13) {
                                RadioButtonKt.m12469a(z2, function0, modifier2, z7, radioButtonColors3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12472b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f19659b / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    composerMo14944y.mo14936q(1327106656);
                    if (function0 != null) {
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    } else {
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o3 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                    zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o3, (Function1) objMo14909L, composerMo14944y, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColors2;
                    z7 = z6;
                    mutableInteractionSource3 = mutableInteractionSource;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f19659b / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    composerMo14944y.mo14936q(1327106656);
                    if (function0 != null) {
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    } else {
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o4 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                    zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o4, (Function1) objMo14909L, composerMo14944y, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColors2;
                    z7 = z6;
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12472b(Composer composer2, int i13) {
                            RadioButtonKt.m12469a(z2, function0, modifier2, z7, radioButtonColors3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12472b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z4 = z3;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    radioButtonColorsM12467a = radioButtonColors;
                    if (composerMo14944y.mo14935p(radioButtonColorsM12467a)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    radioButtonColorsM12467a = radioButtonColors;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                radioButtonColorsM12467a = radioButtonColors;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f19659b / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    composerMo14944y.mo14936q(1327106656);
                    if (function0 != null) {
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    } else {
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o5 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                    zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o5, (Function1) objMo14909L, composerMo14944y, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColors2;
                    z7 = z6;
                    mutableInteractionSource3 = mutableInteractionSource;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f19659b / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    composerMo14944y.mo14936q(1327106656);
                    if (function0 != null) {
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    } else {
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o6 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                    zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o6, (Function1) objMo14909L, composerMo14944y, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColors2;
                    z7 = z6;
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12472b(Composer composer2, int i13) {
                            RadioButtonKt.m12469a(z2, function0, modifier2, z7, radioButtonColors3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12472b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f19659b / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                composerMo14944y.mo14936q(1327106656);
                if (function0 != null) {
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                } else {
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    modifierM6835a = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                Modifier modifierM5469o7 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o7, (Function1) objMo14909L, composerMo14944y, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColors2;
                z7 = z6;
                mutableInteractionSource3 = mutableInteractionSource;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f19659b / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                composerMo14944y.mo14936q(1327106656);
                if (function0 != null) {
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                } else {
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    modifierM6835a = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                Modifier modifierM5469o8 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o8, (Function1) objMo14909L, composerMo14944y, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColors2;
                z7 = z6;
                mutableInteractionSource3 = mutableInteractionSource;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12472b(Composer composer2, int i13) {
                        RadioButtonKt.m12469a(z2, function0, modifier2, z7, radioButtonColors3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12472b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z4 = z3;
                if (composerMo14944y.mo14938s(z4)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    radioButtonColorsM12467a = radioButtonColors;
                    if (composerMo14944y.mo14935p(radioButtonColorsM12467a)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    radioButtonColorsM12467a = radioButtonColors;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                radioButtonColorsM12467a = radioButtonColors;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f19659b / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    composerMo14944y.mo14936q(1327106656);
                    if (function0 != null) {
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    } else {
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o9 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                    zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o9, (Function1) objMo14909L, composerMo14944y, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColors2;
                    z7 = z6;
                    mutableInteractionSource3 = mutableInteractionSource;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                            mutableInteractionSource = null;
                        } else {
                            modifier4 = modifier3;
                            z5 = z4;
                            radioButtonColors2 = radioButtonColorsM12467a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f19659b / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    composerMo14944y.mo14936q(1327106656);
                    if (function0 != null) {
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    } else {
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o10 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                    zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12471b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                                float f3 = 2;
                                float f4 = fMo4383D1 / f3;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12471b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o10, (Function1) objMo14909L, composerMo14944y, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColors2;
                    z7 = z6;
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12472b(Composer composer2, int i13) {
                            RadioButtonKt.m12469a(z2, function0, modifier2, z7, radioButtonColors3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12472b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f19659b / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                composerMo14944y.mo14936q(1327106656);
                if (function0 != null) {
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                } else {
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    modifierM6835a = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                Modifier modifierM5469o11 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o11, (Function1) objMo14909L, composerMo14944y, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColors2;
                z7 = z6;
                mutableInteractionSource3 = mutableInteractionSource;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f19659b / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                composerMo14944y.mo14936q(1327106656);
                if (function0 != null) {
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                } else {
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    modifierM6835a = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                Modifier modifierM5469o12 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o12, (Function1) objMo14909L, composerMo14944y, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColors2;
                z7 = z6;
                mutableInteractionSource3 = mutableInteractionSource;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12472b(Composer composer2, int i13) {
                        RadioButtonKt.m12469a(z2, function0, modifier2, z7, radioButtonColors3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12472b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z4 = z3;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                radioButtonColorsM12467a = radioButtonColors;
                if (composerMo14944y.mo14935p(radioButtonColorsM12467a)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i11;
            } else {
                radioButtonColorsM12467a = radioButtonColors;
            }
            i11 = Segment.SIZE;
            i5 |= i11;
        } else {
            radioButtonColorsM12467a = radioButtonColors;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f19659b / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                composerMo14944y.mo14936q(1327106656);
                if (function0 != null) {
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                } else {
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    modifierM6835a = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                Modifier modifierM5469o13 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o13, (Function1) objMo14909L, composerMo14944y, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColors2;
                z7 = z6;
                mutableInteractionSource3 = mutableInteractionSource;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                        mutableInteractionSource = null;
                    } else {
                        modifier4 = modifier3;
                        z5 = z4;
                        radioButtonColors2 = radioButtonColorsM12467a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f19659b / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                composerMo14944y.mo14936q(1327106656);
                if (function0 != null) {
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                } else {
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    modifierM6835a = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                Modifier modifierM5469o14 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
                zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12471b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                            float f3 = 2;
                            float f4 = fMo4383D1 / f3;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12471b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o14, (Function1) objMo14909L, composerMo14944y, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColors2;
                z7 = z6;
                mutableInteractionSource3 = mutableInteractionSource;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12472b(Composer composer2, int i13) {
                        RadioButtonKt.m12469a(z2, function0, modifier2, z7, radioButtonColors3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12472b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    modifier4 = modifier3;
                    z5 = z4;
                    radioButtonColors2 = radioButtonColorsM12467a;
                    mutableInteractionSource = null;
                } else {
                    modifier4 = modifier3;
                    z5 = z4;
                    radioButtonColors2 = radioButtonColorsM12467a;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    modifier4 = modifier3;
                    z5 = z4;
                    radioButtonColors2 = radioButtonColorsM12467a;
                    mutableInteractionSource = null;
                } else {
                    modifier4 = modifier3;
                    z5 = z4;
                    radioButtonColors2 = radioButtonColorsM12467a;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
            }
            if (z2) {
                fM23553h = C1840Dp.m23553h(f19659b / 2);
            } else {
                fM23553h = C1840Dp.m23553h(0);
            }
            stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
            stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            composerMo14944y.mo14936q(1327106656);
            if (function0 != null) {
                r12 = 0;
                z6 = z5;
                i10 = 2;
                modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
            } else {
                i10 = 2;
                r12 = 0;
                z6 = z5;
                modifierM6835a = Modifier.INSTANCE;
            }
            composerMo14944y.mo14933n();
            if (function0 != null) {
                modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
            } else {
                modifierM11928b = Modifier.INSTANCE;
            }
            Modifier modifierM5469o15 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
            zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12471b(DrawScope drawScope) {
                        float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                        float f3 = 2;
                        float f4 = fMo4383D1 / f3;
                        DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                        if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12471b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12471b(DrawScope drawScope) {
                        float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                        float f3 = 2;
                        float f4 = fMo4383D1 / f3;
                        DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                        if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12471b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5469o15, (Function1) objMo14909L, composerMo14944y, r12);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            radioButtonColors3 = radioButtonColors2;
            z7 = z6;
            mutableInteractionSource3 = mutableInteractionSource;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    modifier4 = modifier3;
                    z5 = z4;
                    radioButtonColors2 = radioButtonColorsM12467a;
                    mutableInteractionSource = null;
                } else {
                    modifier4 = modifier3;
                    z5 = z4;
                    radioButtonColors2 = radioButtonColorsM12467a;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    radioButtonColorsM12467a = RadioButtonDefaults.f19657a.m12467a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    modifier4 = modifier3;
                    z5 = z4;
                    radioButtonColors2 = radioButtonColorsM12467a;
                    mutableInteractionSource = null;
                } else {
                    modifier4 = modifier3;
                    z5 = z4;
                    radioButtonColors2 = radioButtonColorsM12467a;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(408580840, i5, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:82)");
            }
            if (z2) {
                fM23553h = C1840Dp.m23553h(f19659b / 2);
            } else {
                fM23553h = C1840Dp.m23553h(0);
            }
            stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
            stateM12466a = radioButtonColors2.m12466a(z5, z2, composerMo14944y, ((i5 >> 6) & 896) | ((i5 >> 9) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            composerMo14944y.mo14936q(1327106656);
            if (function0 != null) {
                r12 = 0;
                z6 = z5;
                i10 = 2;
                modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource, RippleKt.m12530d(false, C1840Dp.m23553h(RadioButtonTokens.f24020a.m14564e() / 2), 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
            } else {
                i10 = 2;
                r12 = 0;
                z6 = z5;
                modifierM6835a = Modifier.INSTANCE;
            }
            composerMo14944y.mo14933n();
            if (function0 != null) {
                modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
            } else {
                modifierM11928b = Modifier.INSTANCE;
            }
            Modifier modifierM5469o16 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM11928b).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f19658a), RadioButtonTokens.f24020a.m14562c());
            zMo14935p = composerMo14944y.mo14935p(stateM12466a) | composerMo14944y.mo14935p(stateM3211c);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12471b(DrawScope drawScope) {
                        float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                        float f3 = 2;
                        float f4 = fMo4383D1 / f3;
                        DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                        if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12471b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12471b(DrawScope drawScope) {
                        float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f19660c);
                        float f3 = 2;
                        float f4 = fMo4383D1 / f3;
                        DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(C1840Dp.m23553h(RadioButtonTokens.f24020a.m14562c() / f3)) - f4, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                        if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                            DrawScope.CC.m18464f(drawScope, ((Color) stateM12466a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f4, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12471b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5469o16, (Function1) objMo14909L, composerMo14944y, r12);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            radioButtonColors3 = radioButtonColors2;
            z7 = z6;
            mutableInteractionSource3 = mutableInteractionSource;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12472b(Composer composer2, int i13) {
                    RadioButtonKt.m12469a(z2, function0, modifier2, z7, radioButtonColors3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12472b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
