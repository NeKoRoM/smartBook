package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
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
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001aQ\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f\"\u0014\u0010\u0016\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f\"\u0014\u0010\u0018\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000f\"\u0014\u0010\u001a\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000f¨\u0006\u001b"}, m150671d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/material/RadioButtonColors;", "colors", "a", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/RadioButtonColors;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "F", "RadioButtonRippleRadius", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "RadioButtonPadding", "c", "RadioButtonSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "RadioRadius", "e", "RadioButtonDotSize", "f", "RadioStrokeWidth", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RadioButtonKt {

    /* JADX INFO: renamed from: a */
    private static final float f13885a = C1840Dp.m23553h(24);

    /* JADX INFO: renamed from: b */
    private static final float f13886b;

    /* JADX INFO: renamed from: c */
    private static final float f13887c;

    /* JADX INFO: renamed from: d */
    private static final float f13888d;

    /* JADX INFO: renamed from: e */
    private static final float f13889e;

    /* JADX INFO: renamed from: f */
    private static final float f13890f;

    static {
        float f3 = 2;
        f13886b = C1840Dp.m23553h(f3);
        float fM23553h = C1840Dp.m23553h(20);
        f13887c = fM23553h;
        f13888d = C1840Dp.m23553h(fM23553h / f3);
        f13889e = C1840Dp.m23553h(12);
        f13890f = C1840Dp.m23553h(f3);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0133  */
    /* JADX WARN: Code duplicated, block: B:105:0x0161  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01be  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:117:0x020b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0219  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0081  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0094  */
    /* JADX WARN: Code duplicated, block: B:60:0x0098  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:95:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x0121  */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX INFO: renamed from: a */
    public static final void m9969a(final boolean z2, final Function0 function0, Modifier modifier, boolean z3, MutableInteractionSource mutableInteractionSource, RadioButtonColors radioButtonColors, Composer composer, final int i3, final int i4) {
        int i5;
        final Modifier modifier2;
        int i6;
        boolean z4;
        int i7;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        int i9;
        RadioButtonColors radioButtonColors2;
        Modifier modifier3;
        boolean z5;
        MutableInteractionSource mutableInteractionSource3;
        MutableInteractionSource mutableInteractionSource4;
        Modifier modifier4;
        RadioButtonColors radioButtonColorsM9968a;
        float fM23553h;
        final State stateM3211c;
        final State stateMo9497a;
        Composer composer2;
        int i10;
        ?? r12;
        boolean z6;
        Modifier modifierM6835a;
        Modifier modifierM9728c;
        boolean zMo14935p;
        Object objMo14909L;
        final RadioButtonColors radioButtonColors3;
        final boolean z7;
        final MutableInteractionSource mutableInteractionSource5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1314435585);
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
        int i11 = i4 & 4;
        if (i11 == 0) {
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
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    if ((196608 & i3) == 0) {
                        if ((i4 & 32) == 0) {
                            radioButtonColors2 = radioButtonColors;
                            int i12 = composerMo14944y.mo14935p(radioButtonColors2) ? 131072 : 65536;
                            i5 |= i12;
                        } else {
                            radioButtonColors2 = radioButtonColors;
                        }
                        i5 |= i12;
                    } else {
                        radioButtonColors2 = radioButtonColors;
                    }
                    if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i11 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                mutableInteractionSource4 = mutableInteractionSource3;
                                modifier4 = modifier3;
                                radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource3;
                                modifier4 = modifier3;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                            }
                            if (z2) {
                                fM23553h = C1840Dp.m23553h(f13889e / 2);
                            } else {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                            int i13 = i5 >> 9;
                            stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 14) | (i13 & 896));
                            if (function0 != null) {
                                composerMo14944y.mo14936q(1892955885);
                                r12 = 0;
                                z6 = z5;
                                i10 = 2;
                                composer2 = composerMo14944y;
                                modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                                composer2.mo14933n();
                            } else {
                                composer2 = composerMo14944y;
                                i10 = 2;
                                r12 = 0;
                                z6 = z5;
                                composer2.mo14936q(1893376059);
                                composer2.mo14933n();
                                modifierM6835a = Modifier.INSTANCE;
                            }
                            if (function0 != null) {
                                modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                            } else {
                                modifierM9728c = Modifier.INSTANCE;
                            }
                            Modifier modifierM5469o = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                            zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                            objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9972b(DrawScope drawScope) {
                                        float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                        float f3 = fMo4383D1 / 2;
                                        DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                        if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9972b((DrawScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            CanvasKt.m3938b(modifierM5469o, (Function1) objMo14909L, composer2, r12);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier2 = modifier4;
                            radioButtonColors3 = radioButtonColorsM9968a;
                            z7 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                            }
                            modifier4 = modifier2;
                            z5 = z4;
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        radioButtonColorsM9968a = radioButtonColors2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                        }
                        if (z2) {
                            fM23553h = C1840Dp.m23553h(f13889e / 2);
                        } else {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                        int i14 = i5 >> 9;
                        stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i14 & 14) | (i14 & 896));
                        if (function0 != null) {
                            composerMo14944y.mo14936q(1892955885);
                            r12 = 0;
                            z6 = z5;
                            i10 = 2;
                            composer2 = composerMo14944y;
                            modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                            composer2.mo14933n();
                        } else {
                            composer2 = composerMo14944y;
                            i10 = 2;
                            r12 = 0;
                            z6 = z5;
                            composer2.mo14936q(1893376059);
                            composer2.mo14933n();
                            modifierM6835a = Modifier.INSTANCE;
                        }
                        if (function0 != null) {
                            modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                        } else {
                            modifierM9728c = Modifier.INSTANCE;
                        }
                        Modifier modifierM5469o2 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                        zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                        objMo14909L = composer2.mo14909L();
                        if (zMo14935p) {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9972b(DrawScope drawScope) {
                                    float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                    float f3 = fMo4383D1 / 2;
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                    if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                        DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9972b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9972b(DrawScope drawScope) {
                                    float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                    float f3 = fMo4383D1 / 2;
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                    if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                        DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9972b((DrawScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        CanvasKt.m3938b(modifierM5469o2, (Function1) objMo14909L, composer2, r12);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier4;
                        radioButtonColors3 = radioButtonColorsM9968a;
                        z7 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                    } else {
                        composerMo14944y.mo14930k();
                        composer2 = composerMo14944y;
                        z7 = z4;
                        mutableInteractionSource5 = mutableInteractionSource2;
                        radioButtonColors3 = radioButtonColors2;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9973b(Composer composer3, int i15) {
                                RadioButtonKt.m9969a(z2, function0, modifier2, z7, mutableInteractionSource5, radioButtonColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9973b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        radioButtonColors2 = radioButtonColors;
                        if (composerMo14944y.mo14935p(radioButtonColors2)) {
                        }
                        i5 |= i12;
                    } else {
                        radioButtonColors2 = radioButtonColors;
                    }
                    i5 |= i12;
                } else {
                    radioButtonColors2 = radioButtonColors;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f13889e / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    int i15 = i5 >> 9;
                    stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i15 & 14) | (i15 & 896));
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1892955885);
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        composer2 = composerMo14944y;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        composer2.mo14936q(1893376059);
                        composer2.mo14933n();
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o3 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                    zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                    objMo14909L = composer2.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o3, (Function1) objMo14909L, composer2, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColorsM9968a;
                    z7 = z6;
                    mutableInteractionSource5 = mutableInteractionSource4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f13889e / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    int i16 = i5 >> 9;
                    stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i16 & 14) | (i16 & 896));
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1892955885);
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        composer2 = composerMo14944y;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        composer2.mo14936q(1893376059);
                        composer2.mo14933n();
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o4 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                    zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                    objMo14909L = composer2.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o4, (Function1) objMo14909L, composer2, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColorsM9968a;
                    z7 = z6;
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9973b(Composer composer3, int i17) {
                            RadioButtonKt.m9969a(z2, function0, modifier2, z7, mutableInteractionSource5, radioButtonColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9973b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z4 = z3;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        radioButtonColors2 = radioButtonColors;
                        if (composerMo14944y.mo14935p(radioButtonColors2)) {
                        }
                        i5 |= i12;
                    } else {
                        radioButtonColors2 = radioButtonColors;
                    }
                    i5 |= i12;
                } else {
                    radioButtonColors2 = radioButtonColors;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f13889e / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    int i17 = i5 >> 9;
                    stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i17 & 14) | (i17 & 896));
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1892955885);
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        composer2 = composerMo14944y;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        composer2.mo14936q(1893376059);
                        composer2.mo14933n();
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o5 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                    zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                    objMo14909L = composer2.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o5, (Function1) objMo14909L, composer2, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColorsM9968a;
                    z7 = z6;
                    mutableInteractionSource5 = mutableInteractionSource4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f13889e / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    int i18 = i5 >> 9;
                    stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i18 & 14) | (i18 & 896));
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1892955885);
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        composer2 = composerMo14944y;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        composer2.mo14936q(1893376059);
                        composer2.mo14933n();
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o6 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                    zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                    objMo14909L = composer2.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o6, (Function1) objMo14909L, composer2, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColorsM9968a;
                    z7 = z6;
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9973b(Composer composer3, int i19) {
                            RadioButtonKt.m9969a(z2, function0, modifier2, z7, mutableInteractionSource5, radioButtonColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9973b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    radioButtonColors2 = radioButtonColors;
                    if (composerMo14944y.mo14935p(radioButtonColors2)) {
                    }
                    i5 |= i12;
                } else {
                    radioButtonColors2 = radioButtonColors;
                }
                i5 |= i12;
            } else {
                radioButtonColors2 = radioButtonColors;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f13889e / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                int i19 = i5 >> 9;
                stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i19 & 14) | (i19 & 896));
                if (function0 != null) {
                    composerMo14944y.mo14936q(1892955885);
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    composer2 = composerMo14944y;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    composer2.mo14936q(1893376059);
                    composer2.mo14933n();
                    modifierM6835a = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierM5469o7 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                objMo14909L = composer2.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o7, (Function1) objMo14909L, composer2, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColorsM9968a;
                z7 = z6;
                mutableInteractionSource5 = mutableInteractionSource4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f13889e / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                int i110 = i5 >> 9;
                stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i110 & 14) | (i110 & 896));
                if (function0 != null) {
                    composerMo14944y.mo14936q(1892955885);
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    composer2 = composerMo14944y;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    composer2.mo14936q(1893376059);
                    composer2.mo14933n();
                    modifierM6835a = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierM5469o8 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                objMo14909L = composer2.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o8, (Function1) objMo14909L, composer2, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColorsM9968a;
                z7 = z6;
                mutableInteractionSource5 = mutableInteractionSource4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9973b(Composer composer3, int i111) {
                        RadioButtonKt.m9969a(z2, function0, modifier2, z7, mutableInteractionSource5, radioButtonColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9973b((Composer) obj, ((Number) obj2).intValue());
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
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        radioButtonColors2 = radioButtonColors;
                        if (composerMo14944y.mo14935p(radioButtonColors2)) {
                        }
                        i5 |= i12;
                    } else {
                        radioButtonColors2 = radioButtonColors;
                    }
                    i5 |= i12;
                } else {
                    radioButtonColors2 = radioButtonColors;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f13889e / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    int i111 = i5 >> 9;
                    stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111 & 14) | (i111 & 896));
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1892955885);
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        composer2 = composerMo14944y;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        composer2.mo14936q(1893376059);
                        composer2.mo14933n();
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o9 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                    zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                    objMo14909L = composer2.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o9, (Function1) objMo14909L, composer2, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColorsM9968a;
                    z7 = z6;
                    mutableInteractionSource5 = mutableInteractionSource4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            modifier4 = modifier3;
                            radioButtonColorsM9968a = radioButtonColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                    }
                    if (z2) {
                        fM23553h = C1840Dp.m23553h(f13889e / 2);
                    } else {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                    int i112 = i5 >> 9;
                    stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i112 & 14) | (i112 & 896));
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1892955885);
                        r12 = 0;
                        z6 = z5;
                        i10 = 2;
                        composer2 = composerMo14944y;
                        modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        i10 = 2;
                        r12 = 0;
                        z6 = z5;
                        composer2.mo14936q(1893376059);
                        composer2.mo14933n();
                        modifierM6835a = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierM5469o10 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                    zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                    objMo14909L = composer2.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9972b(DrawScope drawScope) {
                                float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                                float f3 = fMo4383D1 / 2;
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                    DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9972b((DrawScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    }
                    CanvasKt.m3938b(modifierM5469o10, (Function1) objMo14909L, composer2, r12);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    radioButtonColors3 = radioButtonColorsM9968a;
                    z7 = z6;
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9973b(Composer composer3, int i113) {
                            RadioButtonKt.m9969a(z2, function0, modifier2, z7, mutableInteractionSource5, radioButtonColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9973b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    radioButtonColors2 = radioButtonColors;
                    if (composerMo14944y.mo14935p(radioButtonColors2)) {
                    }
                    i5 |= i12;
                } else {
                    radioButtonColors2 = radioButtonColors;
                }
                i5 |= i12;
            } else {
                radioButtonColors2 = radioButtonColors;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f13889e / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                int i113 = i5 >> 9;
                stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i113 & 14) | (i113 & 896));
                if (function0 != null) {
                    composerMo14944y.mo14936q(1892955885);
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    composer2 = composerMo14944y;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    composer2.mo14936q(1893376059);
                    composer2.mo14933n();
                    modifierM6835a = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierM5469o11 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                objMo14909L = composer2.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o11, (Function1) objMo14909L, composer2, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColorsM9968a;
                z7 = z6;
                mutableInteractionSource5 = mutableInteractionSource4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f13889e / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                int i114 = i5 >> 9;
                stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i114 & 14) | (i114 & 896));
                if (function0 != null) {
                    composerMo14944y.mo14936q(1892955885);
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    composer2 = composerMo14944y;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    composer2.mo14936q(1893376059);
                    composer2.mo14933n();
                    modifierM6835a = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierM5469o12 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                objMo14909L = composer2.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o12, (Function1) objMo14909L, composer2, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColorsM9968a;
                z7 = z6;
                mutableInteractionSource5 = mutableInteractionSource4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9973b(Composer composer3, int i115) {
                        RadioButtonKt.m9969a(z2, function0, modifier2, z7, mutableInteractionSource5, radioButtonColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9973b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z4 = z3;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    radioButtonColors2 = radioButtonColors;
                    if (composerMo14944y.mo14935p(radioButtonColors2)) {
                    }
                    i5 |= i12;
                } else {
                    radioButtonColors2 = radioButtonColors;
                }
                i5 |= i12;
            } else {
                radioButtonColors2 = radioButtonColors;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f13889e / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                int i115 = i5 >> 9;
                stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i115 & 14) | (i115 & 896));
                if (function0 != null) {
                    composerMo14944y.mo14936q(1892955885);
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    composer2 = composerMo14944y;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    composer2.mo14936q(1893376059);
                    composer2.mo14933n();
                    modifierM6835a = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierM5469o13 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                objMo14909L = composer2.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o13, (Function1) objMo14909L, composer2, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColorsM9968a;
                z7 = z6;
                mutableInteractionSource5 = mutableInteractionSource4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                        radioButtonColorsM9968a = radioButtonColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
                }
                if (z2) {
                    fM23553h = C1840Dp.m23553h(f13889e / 2);
                } else {
                    fM23553h = C1840Dp.m23553h(0);
                }
                stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
                int i116 = i5 >> 9;
                stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i116 & 14) | (i116 & 896));
                if (function0 != null) {
                    composerMo14944y.mo14936q(1892955885);
                    r12 = 0;
                    z6 = z5;
                    i10 = 2;
                    composer2 = composerMo14944y;
                    modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    i10 = 2;
                    r12 = 0;
                    z6 = z5;
                    composer2.mo14936q(1893376059);
                    composer2.mo14933n();
                    modifierM6835a = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierM5469o14 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
                zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
                objMo14909L = composer2.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9972b(DrawScope drawScope) {
                            float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                            float f3 = fMo4383D1 / 2;
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                            if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                                DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9972b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                }
                CanvasKt.m3938b(modifierM5469o14, (Function1) objMo14909L, composer2, r12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                radioButtonColors3 = radioButtonColorsM9968a;
                z7 = z6;
                mutableInteractionSource5 = mutableInteractionSource4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9973b(Composer composer3, int i117) {
                        RadioButtonKt.m9969a(z2, function0, modifier2, z7, mutableInteractionSource5, radioButtonColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9973b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                radioButtonColors2 = radioButtonColors;
                if (composerMo14944y.mo14935p(radioButtonColors2)) {
                }
                i5 |= i12;
            } else {
                radioButtonColors2 = radioButtonColors;
            }
            i5 |= i12;
        } else {
            radioButtonColors2 = radioButtonColors;
        }
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                    radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                    radioButtonColorsM9968a = radioButtonColors2;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                    radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                    radioButtonColorsM9968a = radioButtonColors2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
            }
            if (z2) {
                fM23553h = C1840Dp.m23553h(f13889e / 2);
            } else {
                fM23553h = C1840Dp.m23553h(0);
            }
            stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
            int i117 = i5 >> 9;
            stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i117 & 14) | (i117 & 896));
            if (function0 != null) {
                composerMo14944y.mo14936q(1892955885);
                r12 = 0;
                z6 = z5;
                i10 = 2;
                composer2 = composerMo14944y;
                modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                i10 = 2;
                r12 = 0;
                z6 = z5;
                composer2.mo14936q(1893376059);
                composer2.mo14933n();
                modifierM6835a = Modifier.INSTANCE;
            }
            if (function0 != null) {
                modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
            } else {
                modifierM9728c = Modifier.INSTANCE;
            }
            Modifier modifierM5469o15 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
            zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
            objMo14909L = composer2.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9972b(DrawScope drawScope) {
                        float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                        float f3 = fMo4383D1 / 2;
                        DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                        if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9972b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9972b(DrawScope drawScope) {
                        float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                        float f3 = fMo4383D1 / 2;
                        DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                        if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9972b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5469o15, (Function1) objMo14909L, composer2, r12);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            radioButtonColors3 = radioButtonColorsM9968a;
            z7 = z6;
            mutableInteractionSource5 = mutableInteractionSource4;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                    radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                    radioButtonColorsM9968a = radioButtonColors2;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                    radioButtonColorsM9968a = RadioButtonDefaults.f13884a.m9968a(0L, 0L, 0L, composerMo14944y, 3072, 7);
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                    radioButtonColorsM9968a = radioButtonColors2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1314435585, i5, -1, "androidx.compose.material.RadioButton (RadioButton.kt:79)");
            }
            if (z2) {
                fM23553h = C1840Dp.m23553h(f13889e / 2);
            } else {
                fM23553h = C1840Dp.m23553h(0);
            }
            stateM3211c = AnimateAsStateKt.m3211c(fM23553h, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composerMo14944y, 48, 12);
            int i118 = i5 >> 9;
            stateMo9497a = radioButtonColorsM9968a.mo9497a(z5, z2, composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i118 & 14) | (i118 & 896));
            if (function0 != null) {
                composerMo14944y.mo14936q(1892955885);
                r12 = 0;
                z6 = z5;
                i10 = 2;
                composer2 = composerMo14944y;
                modifierM6835a = SelectableKt.m6835a(Modifier.INSTANCE, z2, mutableInteractionSource4, RippleKt.m9987f(false, f13885a, 0L, composerMo14944y, 54, 4), z6, Role.m21687h(Role.INSTANCE.m21698e()), function0);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                i10 = 2;
                r12 = 0;
                z6 = z5;
                composer2.mo14936q(1893376059);
                composer2.mo14933n();
                modifierM6835a = Modifier.INSTANCE;
            }
            if (function0 != null) {
                modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
            } else {
                modifierM9728c = Modifier.INSTANCE;
            }
            Modifier modifierM5469o16 = SizeKt.m5469o(PaddingKt.m5391i(SizeKt.m5452E(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6835a), Alignment.INSTANCE.m16913e(), r12, i10, null), f13886b), f13887c);
            zMo14935p = composer2.mo14935p(stateMo9497a) | composer2.mo14935p(stateM3211c);
            objMo14909L = composer2.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9972b(DrawScope drawScope) {
                        float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                        float f3 = fMo4383D1 / 2;
                        DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                        if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9972b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9972b(DrawScope drawScope) {
                        float fMo4383D1 = drawScope.mo4383D1(RadioButtonKt.f13890f);
                        float f3 = fMo4383D1 / 2;
                        DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(RadioButtonKt.f13888d) - f3, 0L, 0.0f, new Stroke(fMo4383D1, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                        if (C1840Dp.m23552g(((C1840Dp) stateM3211c.getValue()).getValue(), C1840Dp.m23553h(0)) > 0) {
                            DrawScope.CC.m18464f(drawScope, ((Color) stateMo9497a.getValue()).getValue(), drawScope.mo4383D1(((C1840Dp) stateM3211c.getValue()).getValue()) - f3, 0L, 0.0f, Fill.f26874a, null, 0, 108, null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9972b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5469o16, (Function1) objMo14909L, composer2, r12);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            radioButtonColors3 = radioButtonColorsM9968a;
            z7 = z6;
            mutableInteractionSource5 = mutableInteractionSource4;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9973b(Composer composer3, int i119) {
                    RadioButtonKt.m9969a(z2, function0, modifier2, z7, mutableInteractionSource5, radioButtonColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9973b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
