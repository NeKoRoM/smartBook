package androidx.compose.material;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u001aq\u0010\u0010\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0088\u0001\u0010\u0014\u001a\u00020\u00012\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u000e2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017\"\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017\"\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m150671d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "Landroidx/compose/material/FloatingActionButtonElevation;", "elevation", "Landroidx/compose/runtime/Composable;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material/FloatingActionButtonElevation;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "text", "icon", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material/FloatingActionButtonElevation;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "F", "FabSize", "ExtendedFabSize", "c", "ExtendedFabIconPadding", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ExtendedFabTextPadding", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FloatingActionButtonKt {

    /* JADX INFO: renamed from: a */
    private static final float f13268a = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: b */
    private static final float f13269b = C1840Dp.m23553h(48);

    /* JADX INFO: renamed from: c */
    private static final float f13270c = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: d */
    private static final float f13271d = C1840Dp.m23553h(20);

    /* JADX WARN: Code duplicated, block: B:102:0x010d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0123  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:125:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0165  */
    /* JADX WARN: Code duplicated, block: B:129:0x016b  */
    /* JADX WARN: Code duplicated, block: B:132:0x016f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0175  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0192  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:148:0x01db  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:154:0x024f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0260  */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:93:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:96:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x0101  */
    /* JADX INFO: renamed from: a */
    public static final void m9703a(final Function2 function2, final Function0 function0, Modifier modifier, Function2 function3, MutableInteractionSource mutableInteractionSource, Shape shape, long j3, long j4, FloatingActionButtonElevation floatingActionButtonElevation, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        final Function2 function4;
        int i9;
        int i10;
        int i11;
        long jM9418l;
        long j5;
        MutableInteractionSource mutableInteractionSource2;
        Shape shapeM6865b;
        long jM9434b;
        FloatingActionButtonElevation floatingActionButtonElevationM9696a;
        long j6;
        final Modifier modifier3;
        final FloatingActionButtonElevation floatingActionButtonElevation2;
        final Function2 function5;
        final long j7;
        final long j8;
        final Shape shape2;
        final MutableInteractionSource mutableInteractionSource3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        Composer composerMo14944y = composer.mo14944y(-1555720195);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        function4 = function3;
                        if (composerMo14944y.mo14911N(function4)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        if ((196608 & i3) != 0) {
                            i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                        }
                        if ((1572864 & i3) == 0) {
                            if ((i4 & 64) == 0) {
                                jM9418l = j3;
                                int i13 = composerMo14944y.mo14941v(jM9418l) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                                i5 |= i13;
                            } else {
                                jM9418l = j3;
                            }
                            i5 |= i13;
                        } else {
                            jM9418l = j3;
                        }
                        if ((i3 & 12582912) == 0) {
                            j5 = j4;
                            if ((i4 & 128) == 0 || !composerMo14944y.mo14941v(j5)) {
                                i12 = 4194304;
                            } else {
                                i12 = 8388608;
                            }
                            i5 |= i12;
                        } else {
                            j5 = j4;
                        }
                        if ((100663296 & i3) != 0) {
                            i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                        }
                        if ((i5 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i8 != 0) {
                                    function4 = null;
                                }
                                mutableInteractionSource2 = i10 == 0 ? mutableInteractionSource : null;
                                if ((i4 & 32) != 0) {
                                    shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                    i5 &= -458753;
                                } else {
                                    shapeM6865b = shape;
                                }
                                if ((i4 & 64) != 0) {
                                    jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                    i5 &= -3670017;
                                }
                                if ((i4 & 128) != 0) {
                                    jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                    i5 &= -29360129;
                                } else {
                                    jM9434b = j5;
                                }
                                if ((i4 & 256) != 0) {
                                    floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                    i5 &= -234881025;
                                } else {
                                    floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                                }
                                j6 = jM9434b;
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 32) != 0) {
                                    i5 &= -458753;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                                if ((i4 & 128) != 0) {
                                    i5 &= -29360129;
                                }
                                if ((i4 & 256) != 0) {
                                    i5 &= -234881025;
                                }
                                mutableInteractionSource2 = mutableInteractionSource;
                                shapeM6865b = shape;
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                                j6 = j5;
                            }
                            long j9 = jM9418l;
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                            }
                            float f3 = f13269b;
                            int i14 = ((i5 >> 3) & 14) | 12582912;
                            int i15 = i5 >> 6;
                            m9704b(function0, SizeKt.m5478x(modifier2, f3, f3, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j9, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9708b(Composer composer2, int i16) {
                                    if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1418981691, i16, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                    }
                                    float f4 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    Modifier modifierM5395m = PaddingKt.m5395m(companion, f4, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                                    Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                    Function2 function6 = function4;
                                    Function2 function7 = function2;
                                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion2.m19969a();
                                    if (!(composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer2.mo14928i();
                                    if (composer2.getInserting()) {
                                        composer2.mo14915R(function0M19969a);
                                    } else {
                                        composer2.mo14924e();
                                    }
                                    Composer composerM15873a = Updater.m15873a(composer2);
                                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                    Function2 function2M19970b = companion2.m19970b();
                                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                    if (function6 != null) {
                                        composer2.mo14936q(-565171246);
                                        function6.invoke(composer2, 0);
                                        SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                        composer2.mo14933n();
                                    } else {
                                        composer2.mo14936q(-565074185);
                                        composer2.mo14933n();
                                    }
                                    function7.invoke(composer2, 0);
                                    composer2.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9708b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, i14 | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (i15 & 3670016), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                            function5 = function4;
                            j7 = j9;
                            j8 = j6;
                            shape2 = shapeM6865b;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        } else {
                            composerMo14944y.mo14930k();
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = modifier2;
                            function5 = function4;
                            j8 = j5;
                            j7 = jM9418l;
                            shape2 = shape;
                            floatingActionButtonElevation2 = floatingActionButtonElevation;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9709b(Composer composer2, int i16) {
                                    FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9709b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    if ((196608 & i3) != 0) {
                        i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            jM9418l = j3;
                            if (composerMo14944y.mo14941v(jM9418l)) {
                            }
                            i5 |= i13;
                        } else {
                            jM9418l = j3;
                        }
                        i5 |= i13;
                    } else {
                        jM9418l = j3;
                    }
                    if ((i3 & 12582912) == 0) {
                        j5 = j4;
                        if ((i4 & 128) == 0) {
                            i12 = 4194304;
                        } else {
                            i12 = 4194304;
                        }
                        i5 |= i12;
                    } else {
                        j5 = j4;
                    }
                    if ((100663296 & i3) != 0) {
                        i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        }
                        long j10 = jM9418l;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                        }
                        float f4 = f13269b;
                        int i16 = ((i5 >> 3) & 14) | 12582912;
                        int i17 = i5 >> 6;
                        m9704b(function0, SizeKt.m5478x(modifier2, f4, f4, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j10, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9708b(Composer composer2, int i18) {
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1418981691, i18, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f5 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5395m = PaddingKt.m5395m(companion, f5, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Function2 function6 = function4;
                                Function2 function7 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                if (function6 != null) {
                                    composer2.mo14936q(-565171246);
                                    function6.invoke(composer2, 0);
                                    SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                    composer2.mo14933n();
                                } else {
                                    composer2.mo14936q(-565074185);
                                    composer2.mo14933n();
                                }
                                function7.invoke(composer2, 0);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i16 | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (458752 & i17) | (i17 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                        function5 = function4;
                        j7 = j10;
                        j8 = j6;
                        shape2 = shapeM6865b;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        }
                        long j11 = jM9418l;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                        }
                        float f5 = f13269b;
                        int i18 = ((i5 >> 3) & 14) | 12582912;
                        int i19 = i5 >> 6;
                        m9704b(function0, SizeKt.m5478x(modifier2, f5, f5, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j11, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9708b(Composer composer2, int i110) {
                                if ((i110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1418981691, i110, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f6 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5395m = PaddingKt.m5395m(companion, f6, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Function2 function6 = function4;
                                Function2 function7 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                if (function6 != null) {
                                    composer2.mo14936q(-565171246);
                                    function6.invoke(composer2, 0);
                                    SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                    composer2.mo14933n();
                                } else {
                                    composer2.mo14936q(-565074185);
                                    composer2.mo14933n();
                                }
                                function7.invoke(composer2, 0);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i18 | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (i19 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                        function5 = function4;
                        j7 = j11;
                        j8 = j6;
                        shape2 = shapeM6865b;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9709b(Composer composer2, int i110) {
                                FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9709b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                function4 = function3;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((196608 & i3) != 0) {
                        i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            jM9418l = j3;
                            if (composerMo14944y.mo14941v(jM9418l)) {
                            }
                            i5 |= i13;
                        } else {
                            jM9418l = j3;
                        }
                        i5 |= i13;
                    } else {
                        jM9418l = j3;
                    }
                    if ((i3 & 12582912) == 0) {
                        j5 = j4;
                        if ((i4 & 128) == 0) {
                            i12 = 4194304;
                        } else {
                            i12 = 4194304;
                        }
                        i5 |= i12;
                    } else {
                        j5 = j4;
                    }
                    if ((100663296 & i3) != 0) {
                        i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        }
                        long j12 = jM9418l;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                        }
                        float f6 = f13269b;
                        int i110 = ((i5 >> 3) & 14) | 12582912;
                        int i111 = i5 >> 6;
                        m9704b(function0, SizeKt.m5478x(modifier2, f6, f6, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j12, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9708b(Composer composer2, int i112) {
                                if ((i112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1418981691, i112, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f7 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5395m = PaddingKt.m5395m(companion, f7, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Function2 function6 = function4;
                                Function2 function7 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                if (function6 != null) {
                                    composer2.mo14936q(-565171246);
                                    function6.invoke(composer2, 0);
                                    SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                    composer2.mo14933n();
                                } else {
                                    composer2.mo14936q(-565074185);
                                    composer2.mo14933n();
                                }
                                function7.invoke(composer2, 0);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i110 | (i111 & 896) | (i111 & 7168) | (57344 & i111) | (458752 & i111) | (i111 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                        function5 = function4;
                        j7 = j12;
                        j8 = j6;
                        shape2 = shapeM6865b;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        }
                        long j13 = jM9418l;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                        }
                        float f7 = f13269b;
                        int i112 = ((i5 >> 3) & 14) | 12582912;
                        int i113 = i5 >> 6;
                        m9704b(function0, SizeKt.m5478x(modifier2, f7, f7, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j13, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9708b(Composer composer2, int i114) {
                                if ((i114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1418981691, i114, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f8 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5395m = PaddingKt.m5395m(companion, f8, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Function2 function6 = function4;
                                Function2 function7 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                if (function6 != null) {
                                    composer2.mo14936q(-565171246);
                                    function6.invoke(composer2, 0);
                                    SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                    composer2.mo14933n();
                                } else {
                                    composer2.mo14936q(-565074185);
                                    composer2.mo14933n();
                                }
                                function7.invoke(composer2, 0);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i112 | (i113 & 896) | (i113 & 7168) | (57344 & i113) | (458752 & i113) | (i113 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                        function5 = function4;
                        j7 = j13;
                        j8 = j6;
                        shape2 = shapeM6865b;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9709b(Composer composer2, int i114) {
                                FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9709b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9418l = j3;
                        if (composerMo14944y.mo14941v(jM9418l)) {
                        }
                        i5 |= i13;
                    } else {
                        jM9418l = j3;
                    }
                    i5 |= i13;
                } else {
                    jM9418l = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                } else {
                    j5 = j4;
                }
                if ((100663296 & i3) != 0) {
                    i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j14 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f8 = f13269b;
                    int i114 = ((i5 >> 3) & 14) | 12582912;
                    int i115 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f8, f8, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j14, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i116) {
                            if ((i116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i116, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f9 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f9, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i114 | (i115 & 896) | (i115 & 7168) | (57344 & i115) | (458752 & i115) | (i115 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j14;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j15 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f9 = f13269b;
                    int i116 = ((i5 >> 3) & 14) | 12582912;
                    int i117 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f9, f9, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j15, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i118) {
                            if ((i118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i118, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f10 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f10, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i116 | (i117 & 896) | (i117 & 7168) | (57344 & i117) | (458752 & i117) | (i117 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j15;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9709b(Composer composer2, int i118) {
                            FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9709b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            modifier2 = modifier;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function4 = function3;
                    if (composerMo14944y.mo14911N(function4)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((196608 & i3) != 0) {
                        i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            jM9418l = j3;
                            if (composerMo14944y.mo14941v(jM9418l)) {
                            }
                            i5 |= i13;
                        } else {
                            jM9418l = j3;
                        }
                        i5 |= i13;
                    } else {
                        jM9418l = j3;
                    }
                    if ((i3 & 12582912) == 0) {
                        j5 = j4;
                        if ((i4 & 128) == 0) {
                            i12 = 4194304;
                        } else {
                            i12 = 4194304;
                        }
                        i5 |= i12;
                    } else {
                        j5 = j4;
                    }
                    if ((100663296 & i3) != 0) {
                        i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        }
                        long j16 = jM9418l;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                        }
                        float f10 = f13269b;
                        int i118 = ((i5 >> 3) & 14) | 12582912;
                        int i119 = i5 >> 6;
                        m9704b(function0, SizeKt.m5478x(modifier2, f10, f10, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j16, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9708b(Composer composer2, int i1110) {
                                if ((i1110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1418981691, i1110, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f11 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5395m = PaddingKt.m5395m(companion, f11, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Function2 function6 = function4;
                                Function2 function7 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                if (function6 != null) {
                                    composer2.mo14936q(-565171246);
                                    function6.invoke(composer2, 0);
                                    SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                    composer2.mo14933n();
                                } else {
                                    composer2.mo14936q(-565074185);
                                    composer2.mo14933n();
                                }
                                function7.invoke(composer2, 0);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i118 | (i119 & 896) | (i119 & 7168) | (57344 & i119) | (458752 & i119) | (i119 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                        function5 = function4;
                        j7 = j16;
                        j8 = j6;
                        shape2 = shapeM6865b;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        }
                        long j17 = jM9418l;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                        }
                        float f11 = f13269b;
                        int i1110 = ((i5 >> 3) & 14) | 12582912;
                        int i1111 = i5 >> 6;
                        m9704b(function0, SizeKt.m5478x(modifier2, f11, f11, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j17, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9708b(Composer composer2, int i1112) {
                                if ((i1112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1418981691, i1112, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f12 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5395m = PaddingKt.m5395m(companion, f12, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Function2 function6 = function4;
                                Function2 function7 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                if (function6 != null) {
                                    composer2.mo14936q(-565171246);
                                    function6.invoke(composer2, 0);
                                    SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                    composer2.mo14933n();
                                } else {
                                    composer2.mo14936q(-565074185);
                                    composer2.mo14933n();
                                }
                                function7.invoke(composer2, 0);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i1110 | (i1111 & 896) | (i1111 & 7168) | (57344 & i1111) | (458752 & i1111) | (i1111 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                        function5 = function4;
                        j7 = j17;
                        j8 = j6;
                        shape2 = shapeM6865b;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9709b(Composer composer2, int i1112) {
                                FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9709b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9418l = j3;
                        if (composerMo14944y.mo14941v(jM9418l)) {
                        }
                        i5 |= i13;
                    } else {
                        jM9418l = j3;
                    }
                    i5 |= i13;
                } else {
                    jM9418l = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                } else {
                    j5 = j4;
                }
                if ((100663296 & i3) != 0) {
                    i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j18 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f12 = f13269b;
                    int i1112 = ((i5 >> 3) & 14) | 12582912;
                    int i1113 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f12, f12, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j18, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i1114) {
                            if ((i1114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i1114, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f13 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f13, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1112 | (i1113 & 896) | (i1113 & 7168) | (57344 & i1113) | (458752 & i1113) | (i1113 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j18;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j19 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f13 = f13269b;
                    int i1114 = ((i5 >> 3) & 14) | 12582912;
                    int i1115 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f13, f13, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j19, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i1116) {
                            if ((i1116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i1116, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f14 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f14, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1114 | (i1115 & 896) | (i1115 & 7168) | (57344 & i1115) | (458752 & i1115) | (i1115 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j19;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9709b(Composer composer2, int i1116) {
                            FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9709b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function4 = function3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9418l = j3;
                        if (composerMo14944y.mo14941v(jM9418l)) {
                        }
                        i5 |= i13;
                    } else {
                        jM9418l = j3;
                    }
                    i5 |= i13;
                } else {
                    jM9418l = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                } else {
                    j5 = j4;
                }
                if ((100663296 & i3) != 0) {
                    i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j110 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f14 = f13269b;
                    int i1116 = ((i5 >> 3) & 14) | 12582912;
                    int i1117 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f14, f14, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j110, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i1118) {
                            if ((i1118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i1118, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f15 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f15, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1116 | (i1117 & 896) | (i1117 & 7168) | (57344 & i1117) | (458752 & i1117) | (i1117 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j110;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j111 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f15 = f13269b;
                    int i1118 = ((i5 >> 3) & 14) | 12582912;
                    int i1119 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f15, f15, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j111, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i11110) {
                            if ((i11110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i11110, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f16 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f16, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1118 | (i1119 & 896) | (i1119 & 7168) | (57344 & i1119) | (458752 & i1119) | (i1119 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j111;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9709b(Composer composer2, int i11110) {
                            FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9709b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            if ((196608 & i3) != 0) {
                i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    jM9418l = j3;
                    if (composerMo14944y.mo14941v(jM9418l)) {
                    }
                    i5 |= i13;
                } else {
                    jM9418l = j3;
                }
                i5 |= i13;
            } else {
                jM9418l = j3;
            }
            if ((i3 & 12582912) == 0) {
                j5 = j4;
                if ((i4 & 128) == 0) {
                    i12 = 4194304;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            } else {
                j5 = j4;
            }
            if ((100663296 & i3) != 0) {
                i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                }
                long j112 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                }
                float f16 = f13269b;
                int i11110 = ((i5 >> 3) & 14) | 12582912;
                int i11111 = i5 >> 6;
                m9704b(function0, SizeKt.m5478x(modifier2, f16, f16, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j112, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9708b(Composer composer2, int i11112) {
                        if ((i11112 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1418981691, i11112, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                        }
                        float f17 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5395m = PaddingKt.m5395m(companion, f17, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Function2 function6 = function4;
                        Function2 function7 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        if (function6 != null) {
                            composer2.mo14936q(-565171246);
                            function6.invoke(composer2, 0);
                            SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-565074185);
                            composer2.mo14933n();
                        }
                        function7.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i11110 | (i11111 & 896) | (i11111 & 7168) | (57344 & i11111) | (458752 & i11111) | (i11111 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                function5 = function4;
                j7 = j112;
                j8 = j6;
                shape2 = shapeM6865b;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                }
                long j113 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                }
                float f17 = f13269b;
                int i11112 = ((i5 >> 3) & 14) | 12582912;
                int i11113 = i5 >> 6;
                m9704b(function0, SizeKt.m5478x(modifier2, f17, f17, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j113, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9708b(Composer composer2, int i11114) {
                        if ((i11114 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1418981691, i11114, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                        }
                        float f18 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5395m = PaddingKt.m5395m(companion, f18, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Function2 function6 = function4;
                        Function2 function7 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        if (function6 != null) {
                            composer2.mo14936q(-565171246);
                            function6.invoke(composer2, 0);
                            SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-565074185);
                            composer2.mo14933n();
                        }
                        function7.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i11112 | (i11113 & 896) | (i11113 & 7168) | (57344 & i11113) | (458752 & i11113) | (i11113 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                function5 = function4;
                j7 = j113;
                j8 = j6;
                shape2 = shapeM6865b;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9709b(Composer composer2, int i11114) {
                        FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9709b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                if (composerMo14944y.mo14935p(modifier2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function4 = function3;
                    if (composerMo14944y.mo14911N(function4)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((196608 & i3) != 0) {
                        i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            jM9418l = j3;
                            if (composerMo14944y.mo14941v(jM9418l)) {
                            }
                            i5 |= i13;
                        } else {
                            jM9418l = j3;
                        }
                        i5 |= i13;
                    } else {
                        jM9418l = j3;
                    }
                    if ((i3 & 12582912) == 0) {
                        j5 = j4;
                        if ((i4 & 128) == 0) {
                            i12 = 4194304;
                        } else {
                            i12 = 4194304;
                        }
                        i5 |= i12;
                    } else {
                        j5 = j4;
                    }
                    if ((100663296 & i3) != 0) {
                        i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        }
                        long j114 = jM9418l;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                        }
                        float f18 = f13269b;
                        int i11114 = ((i5 >> 3) & 14) | 12582912;
                        int i11115 = i5 >> 6;
                        m9704b(function0, SizeKt.m5478x(modifier2, f18, f18, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j114, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9708b(Composer composer2, int i11116) {
                                if ((i11116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1418981691, i11116, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f19 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5395m = PaddingKt.m5395m(companion, f19, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Function2 function6 = function4;
                                Function2 function7 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                if (function6 != null) {
                                    composer2.mo14936q(-565171246);
                                    function6.invoke(composer2, 0);
                                    SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                    composer2.mo14933n();
                                } else {
                                    composer2.mo14936q(-565074185);
                                    composer2.mo14933n();
                                }
                                function7.invoke(composer2, 0);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i11114 | (i11115 & 896) | (i11115 & 7168) | (57344 & i11115) | (458752 & i11115) | (i11115 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                        function5 = function4;
                        j7 = j114;
                        j8 = j6;
                        shape2 = shapeM6865b;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                                i5 &= -458753;
                            } else {
                                shapeM6865b = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                            }
                            j6 = jM9434b;
                        }
                        long j115 = jM9418l;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                        }
                        float f19 = f13269b;
                        int i11116 = ((i5 >> 3) & 14) | 12582912;
                        int i11117 = i5 >> 6;
                        m9704b(function0, SizeKt.m5478x(modifier2, f19, f19, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j115, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9708b(Composer composer2, int i11118) {
                                if ((i11118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1418981691, i11118, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f110 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5395m = PaddingKt.m5395m(companion, f110, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Function2 function6 = function4;
                                Function2 function7 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                if (function6 != null) {
                                    composer2.mo14936q(-565171246);
                                    function6.invoke(composer2, 0);
                                    SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                    composer2.mo14933n();
                                } else {
                                    composer2.mo14936q(-565074185);
                                    composer2.mo14933n();
                                }
                                function7.invoke(composer2, 0);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i11116 | (i11117 & 896) | (i11117 & 7168) | (57344 & i11117) | (458752 & i11117) | (i11117 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                        function5 = function4;
                        j7 = j115;
                        j8 = j6;
                        shape2 = shapeM6865b;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9709b(Composer composer2, int i11118) {
                                FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9709b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9418l = j3;
                        if (composerMo14944y.mo14941v(jM9418l)) {
                        }
                        i5 |= i13;
                    } else {
                        jM9418l = j3;
                    }
                    i5 |= i13;
                } else {
                    jM9418l = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                } else {
                    j5 = j4;
                }
                if ((100663296 & i3) != 0) {
                    i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j116 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f110 = f13269b;
                    int i11118 = ((i5 >> 3) & 14) | 12582912;
                    int i11119 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f110, f110, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j116, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i111110) {
                            if ((i111110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i111110, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f111 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f111, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i11118 | (i11119 & 896) | (i11119 & 7168) | (57344 & i11119) | (458752 & i11119) | (i11119 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j116;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j117 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f111 = f13269b;
                    int i111110 = ((i5 >> 3) & 14) | 12582912;
                    int i111111 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f111, f111, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j117, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i111112) {
                            if ((i111112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i111112, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f112 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f112, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i111110 | (i111111 & 896) | (i111111 & 7168) | (57344 & i111111) | (458752 & i111111) | (i111111 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j117;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9709b(Composer composer2, int i111112) {
                            FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9709b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function4 = function3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9418l = j3;
                        if (composerMo14944y.mo14941v(jM9418l)) {
                        }
                        i5 |= i13;
                    } else {
                        jM9418l = j3;
                    }
                    i5 |= i13;
                } else {
                    jM9418l = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                } else {
                    j5 = j4;
                }
                if ((100663296 & i3) != 0) {
                    i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j118 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f112 = f13269b;
                    int i111112 = ((i5 >> 3) & 14) | 12582912;
                    int i111113 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f112, f112, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j118, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i111114) {
                            if ((i111114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i111114, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f113 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f113, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i111112 | (i111113 & 896) | (i111113 & 7168) | (57344 & i111113) | (458752 & i111113) | (i111113 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j118;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j119 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f113 = f13269b;
                    int i111114 = ((i5 >> 3) & 14) | 12582912;
                    int i111115 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f113, f113, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j119, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i111116) {
                            if ((i111116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i111116, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f114 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f114, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i111114 | (i111115 & 896) | (i111115 & 7168) | (57344 & i111115) | (458752 & i111115) | (i111115 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j119;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9709b(Composer composer2, int i111116) {
                            FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9709b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            if ((196608 & i3) != 0) {
                i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    jM9418l = j3;
                    if (composerMo14944y.mo14941v(jM9418l)) {
                    }
                    i5 |= i13;
                } else {
                    jM9418l = j3;
                }
                i5 |= i13;
            } else {
                jM9418l = j3;
            }
            if ((i3 & 12582912) == 0) {
                j5 = j4;
                if ((i4 & 128) == 0) {
                    i12 = 4194304;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            } else {
                j5 = j4;
            }
            if ((100663296 & i3) != 0) {
                i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                }
                long j1110 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                }
                float f114 = f13269b;
                int i111116 = ((i5 >> 3) & 14) | 12582912;
                int i111117 = i5 >> 6;
                m9704b(function0, SizeKt.m5478x(modifier2, f114, f114, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j1110, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9708b(Composer composer2, int i111118) {
                        if ((i111118 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1418981691, i111118, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                        }
                        float f115 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5395m = PaddingKt.m5395m(companion, f115, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Function2 function6 = function4;
                        Function2 function7 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        if (function6 != null) {
                            composer2.mo14936q(-565171246);
                            function6.invoke(composer2, 0);
                            SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-565074185);
                            composer2.mo14933n();
                        }
                        function7.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i111116 | (i111117 & 896) | (i111117 & 7168) | (57344 & i111117) | (458752 & i111117) | (i111117 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                function5 = function4;
                j7 = j1110;
                j8 = j6;
                shape2 = shapeM6865b;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                }
                long j1111 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                }
                float f115 = f13269b;
                int i111118 = ((i5 >> 3) & 14) | 12582912;
                int i111119 = i5 >> 6;
                m9704b(function0, SizeKt.m5478x(modifier2, f115, f115, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j1111, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9708b(Composer composer2, int i1111110) {
                        if ((i1111110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1418981691, i1111110, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                        }
                        float f116 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5395m = PaddingKt.m5395m(companion, f116, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Function2 function6 = function4;
                        Function2 function7 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        if (function6 != null) {
                            composer2.mo14936q(-565171246);
                            function6.invoke(composer2, 0);
                            SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-565074185);
                            composer2.mo14933n();
                        }
                        function7.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i111118 | (i111119 & 896) | (i111119 & 7168) | (57344 & i111119) | (458752 & i111119) | (i111119 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                function5 = function4;
                j7 = j1111;
                j8 = j6;
                shape2 = shapeM6865b;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9709b(Composer composer2, int i1111110) {
                        FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9709b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                function4 = function3;
                if (composerMo14944y.mo14911N(function4)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9418l = j3;
                        if (composerMo14944y.mo14941v(jM9418l)) {
                        }
                        i5 |= i13;
                    } else {
                        jM9418l = j3;
                    }
                    i5 |= i13;
                } else {
                    jM9418l = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                } else {
                    j5 = j4;
                }
                if ((100663296 & i3) != 0) {
                    i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j1112 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f116 = f13269b;
                    int i1111110 = ((i5 >> 3) & 14) | 12582912;
                    int i1111111 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f116, f116, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j1112, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i1111112) {
                            if ((i1111112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i1111112, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f117 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f117, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1111110 | (i1111111 & 896) | (i1111111 & 7168) | (57344 & i1111111) | (458752 & i1111111) | (i1111111 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j1112;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -458753;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                        }
                        j6 = jM9434b;
                    }
                    long j1113 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                    }
                    float f117 = f13269b;
                    int i1111112 = ((i5 >> 3) & 14) | 12582912;
                    int i1111113 = i5 >> 6;
                    m9704b(function0, SizeKt.m5478x(modifier2, f117, f117, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j1113, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9708b(Composer composer2, int i1111114) {
                            if ((i1111114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1418981691, i1111114, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f118 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5395m = PaddingKt.m5395m(companion, f118, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function2 function6 = function4;
                            Function2 function7 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            if (function6 != null) {
                                composer2.mo14936q(-565171246);
                                function6.invoke(composer2, 0);
                                SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-565074185);
                                composer2.mo14933n();
                            }
                            function7.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1111112 | (i1111113 & 896) | (i1111113 & 7168) | (57344 & i1111113) | (458752 & i1111113) | (i1111113 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                    function5 = function4;
                    j7 = j1113;
                    j8 = j6;
                    shape2 = shapeM6865b;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9709b(Composer composer2, int i1111114) {
                            FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9709b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            if ((196608 & i3) != 0) {
                i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    jM9418l = j3;
                    if (composerMo14944y.mo14941v(jM9418l)) {
                    }
                    i5 |= i13;
                } else {
                    jM9418l = j3;
                }
                i5 |= i13;
            } else {
                jM9418l = j3;
            }
            if ((i3 & 12582912) == 0) {
                j5 = j4;
                if ((i4 & 128) == 0) {
                    i12 = 4194304;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            } else {
                j5 = j4;
            }
            if ((100663296 & i3) != 0) {
                i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                }
                long j1114 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                }
                float f118 = f13269b;
                int i1111114 = ((i5 >> 3) & 14) | 12582912;
                int i1111115 = i5 >> 6;
                m9704b(function0, SizeKt.m5478x(modifier2, f118, f118, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j1114, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9708b(Composer composer2, int i1111116) {
                        if ((i1111116 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1418981691, i1111116, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                        }
                        float f119 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5395m = PaddingKt.m5395m(companion, f119, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Function2 function6 = function4;
                        Function2 function7 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        if (function6 != null) {
                            composer2.mo14936q(-565171246);
                            function6.invoke(composer2, 0);
                            SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-565074185);
                            composer2.mo14933n();
                        }
                        function7.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i1111114 | (i1111115 & 896) | (i1111115 & 7168) | (57344 & i1111115) | (458752 & i1111115) | (i1111115 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                function5 = function4;
                j7 = j1114;
                j8 = j6;
                shape2 = shapeM6865b;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                }
                long j1115 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                }
                float f119 = f13269b;
                int i1111116 = ((i5 >> 3) & 14) | 12582912;
                int i1111117 = i5 >> 6;
                m9704b(function0, SizeKt.m5478x(modifier2, f119, f119, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j1115, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9708b(Composer composer2, int i1111118) {
                        if ((i1111118 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1418981691, i1111118, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                        }
                        float f1110 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5395m = PaddingKt.m5395m(companion, f1110, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Function2 function6 = function4;
                        Function2 function7 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        if (function6 != null) {
                            composer2.mo14936q(-565171246);
                            function6.invoke(composer2, 0);
                            SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-565074185);
                            composer2.mo14933n();
                        }
                        function7.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i1111116 | (i1111117 & 896) | (i1111117 & 7168) | (57344 & i1111117) | (458752 & i1111117) | (i1111117 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                function5 = function4;
                j7 = j1115;
                j8 = j6;
                shape2 = shapeM6865b;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9709b(Composer composer2, int i1111118) {
                        FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9709b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function4 = function3;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            if ((196608 & i3) != 0) {
                i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    jM9418l = j3;
                    if (composerMo14944y.mo14941v(jM9418l)) {
                    }
                    i5 |= i13;
                } else {
                    jM9418l = j3;
                }
                i5 |= i13;
            } else {
                jM9418l = j3;
            }
            if ((i3 & 12582912) == 0) {
                j5 = j4;
                if ((i4 & 128) == 0) {
                    i12 = 4194304;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            } else {
                j5 = j4;
            }
            if ((100663296 & i3) != 0) {
                i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                }
                long j1116 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                }
                float f1110 = f13269b;
                int i1111118 = ((i5 >> 3) & 14) | 12582912;
                int i1111119 = i5 >> 6;
                m9704b(function0, SizeKt.m5478x(modifier2, f1110, f1110, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j1116, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9708b(Composer composer2, int i11111110) {
                        if ((i11111110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1418981691, i11111110, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                        }
                        float f1111 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5395m = PaddingKt.m5395m(companion, f1111, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Function2 function6 = function4;
                        Function2 function7 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        if (function6 != null) {
                            composer2.mo14936q(-565171246);
                            function6.invoke(composer2, 0);
                            SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-565074185);
                            composer2.mo14933n();
                        }
                        function7.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i1111118 | (i1111119 & 896) | (i1111119 & 7168) | (57344 & i1111119) | (458752 & i1111119) | (i1111119 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                function5 = function4;
                j7 = j1116;
                j8 = j6;
                shape2 = shapeM6865b;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -458753;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                    }
                    j6 = jM9434b;
                }
                long j1117 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
                }
                float f1111 = f13269b;
                int i11111110 = ((i5 >> 3) & 14) | 12582912;
                int i11111111 = i5 >> 6;
                m9704b(function0, SizeKt.m5478x(modifier2, f1111, f1111, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j1117, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9708b(Composer composer2, int i11111112) {
                        if ((i11111112 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1418981691, i11111112, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                        }
                        float f1112 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5395m = PaddingKt.m5395m(companion, f1112, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Function2 function6 = function4;
                        Function2 function7 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        if (function6 != null) {
                            composer2.mo14936q(-565171246);
                            function6.invoke(composer2, 0);
                            SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-565074185);
                            composer2.mo14933n();
                        }
                        function7.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i11111110 | (i11111111 & 896) | (i11111111 & 7168) | (57344 & i11111111) | (458752 & i11111111) | (i11111111 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
                function5 = function4;
                j7 = j1117;
                j8 = j6;
                shape2 = shapeM6865b;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9709b(Composer composer2, int i11111112) {
                        FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9709b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        if ((196608 & i3) != 0) {
            i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
        }
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                jM9418l = j3;
                if (composerMo14944y.mo14941v(jM9418l)) {
                }
                i5 |= i13;
            } else {
                jM9418l = j3;
            }
            i5 |= i13;
        } else {
            jM9418l = j3;
        }
        if ((i3 & 12582912) == 0) {
            j5 = j4;
            if ((i4 & 128) == 0) {
                i12 = 4194304;
            } else {
                i12 = 4194304;
            }
            i5 |= i12;
        } else {
            j5 = j4;
        }
        if ((100663296 & i3) != 0) {
            i5 |= ((i4 & 256) == 0 || !composerMo14944y.mo14935p(floatingActionButtonElevation)) ? 33554432 : 67108864;
        }
        if ((i5 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    function4 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 32) != 0) {
                    shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                    i5 &= -458753;
                } else {
                    shapeM6865b = shape;
                }
                if ((i4 & 64) != 0) {
                    jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                    i5 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM9434b = j5;
                }
                if ((i4 & 256) != 0) {
                    floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i5 &= -234881025;
                } else {
                    floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                }
                j6 = jM9434b;
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    function4 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 32) != 0) {
                    shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                    i5 &= -458753;
                } else {
                    shapeM6865b = shape;
                }
                if ((i4 & 64) != 0) {
                    jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                    i5 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM9434b = j5;
                }
                if ((i4 & 256) != 0) {
                    floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i5 &= -234881025;
                } else {
                    floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                }
                j6 = jM9434b;
            }
            long j1118 = jM9418l;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
            }
            float f1112 = f13269b;
            int i11111112 = ((i5 >> 3) & 14) | 12582912;
            int i11111113 = i5 >> 6;
            m9704b(function0, SizeKt.m5478x(modifier2, f1112, f1112, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j1118, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9708b(Composer composer2, int i11111114) {
                    if ((i11111114 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1418981691, i11111114, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                    }
                    float f1113 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM5395m = PaddingKt.m5395m(companion, f1113, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                    Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                    Function2 function6 = function4;
                    Function2 function7 = function2;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion2.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                    if (function6 != null) {
                        composer2.mo14936q(-565171246);
                        function6.invoke(composer2, 0);
                        SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-565074185);
                        composer2.mo14933n();
                    }
                    function7.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9708b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i11111112 | (i11111113 & 896) | (i11111113 & 7168) | (57344 & i11111113) | (458752 & i11111113) | (i11111113 & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
            function5 = function4;
            j7 = j1118;
            j8 = j6;
            shape2 = shapeM6865b;
            mutableInteractionSource3 = mutableInteractionSource2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    function4 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 32) != 0) {
                    shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                    i5 &= -458753;
                } else {
                    shapeM6865b = shape;
                }
                if ((i4 & 64) != 0) {
                    jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                    i5 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM9434b = j5;
                }
                if ((i4 & 256) != 0) {
                    floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i5 &= -234881025;
                } else {
                    floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                }
                j6 = jM9434b;
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    function4 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 32) != 0) {
                    shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                    i5 &= -458753;
                } else {
                    shapeM6865b = shape;
                }
                if ((i4 & 64) != 0) {
                    jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                    i5 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM9434b = j5;
                }
                if ((i4 & 256) != 0) {
                    floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i5 &= -234881025;
                } else {
                    floatingActionButtonElevationM9696a = floatingActionButtonElevation;
                }
                j6 = jM9434b;
            }
            long j1119 = jM9418l;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1555720195, i5, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:156)");
            }
            float f1113 = f13269b;
            int i11111114 = ((i5 >> 3) & 14) | 12582912;
            int i11111115 = i5 >> 6;
            m9704b(function0, SizeKt.m5478x(modifier2, f1113, f1113, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shapeM6865b, j1119, j6, floatingActionButtonElevationM9696a, ComposableLambdaKt.m16516e(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9708b(Composer composer2, int i11111116) {
                    if ((i11111116 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1418981691, i11111116, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                    }
                    float f1114 = function4 == null ? FloatingActionButtonKt.f13271d : FloatingActionButtonKt.f13270c;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM5395m = PaddingKt.m5395m(companion, f1114, 0.0f, FloatingActionButtonKt.f13271d, 0.0f, 10, null);
                    Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                    Function2 function6 = function4;
                    Function2 function7 = function2;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer2, 48);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion2.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                    if (function6 != null) {
                        composer2.mo14936q(-565171246);
                        function6.invoke(composer2, 0);
                        SpacerKt.m5502a(SizeKt.m5479y(companion, FloatingActionButtonKt.f13270c), composer2, 6);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-565074185);
                        composer2.mo14933n();
                    }
                    function7.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9708b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i11111114 | (i11111115 & 896) | (i11111115 & 7168) | (57344 & i11111115) | (458752 & i11111115) | (i11111115 & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            floatingActionButtonElevation2 = floatingActionButtonElevationM9696a;
            function5 = function4;
            j7 = j1119;
            j8 = j6;
            shape2 = shapeM6865b;
            mutableInteractionSource3 = mutableInteractionSource2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9709b(Composer composer2, int i11111116) {
                    FloatingActionButtonKt.m9703a(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j7, j8, floatingActionButtonElevation2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9709b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0142  */
    /* JADX WARN: Code duplicated, block: B:115:0x0147  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x0150  */
    /* JADX WARN: Code duplicated, block: B:120:0x0167  */
    /* JADX WARN: Code duplicated, block: B:123:0x016d  */
    /* JADX WARN: Code duplicated, block: B:126:0x017d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0188  */
    /* JADX WARN: Code duplicated, block: B:130:0x018d  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:144:0x0252  */
    /* JADX WARN: Code duplicated, block: B:148:0x0262  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:93:0x0101  */
    /* JADX WARN: Code duplicated, block: B:95:0x0111  */
    /* JADX INFO: renamed from: b */
    public static final void m9704b(final Function0 function0, Modifier modifier, MutableInteractionSource mutableInteractionSource, Shape shape, long j3, long j4, FloatingActionButtonElevation floatingActionButtonElevation, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        int i7;
        long jM9418l;
        final long j5;
        final FloatingActionButtonElevation floatingActionButtonElevation2;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        final Shape shapeM6865b;
        long jM9434b;
        int i9;
        FloatingActionButtonElevation floatingActionButtonElevationM9696a;
        final long j6;
        MutableInteractionSource mutableInteractionSource3;
        final MutableInteractionSource mutableInteractionSource4;
        final Modifier modifier3;
        final long j7;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i10;
        int i11;
        Composer composerMo14944y = composer.mo14944y(1028985328);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) != 0) {
                    i5 |= ((i4 & 8) == 0 || !composerMo14944y.mo14935p(shape)) ? 1024 : C13781a.f101803n;
                }
                if ((i3 & 24576) == 0) {
                    jM9418l = j3;
                    if ((i4 & 16) == 0 || !composerMo14944y.mo14941v(jM9418l)) {
                        i11 = Segment.SIZE;
                    } else {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    jM9418l = j3;
                }
                if ((196608 & i3) == 0) {
                    j5 = j4;
                    if ((i4 & 32) == 0 || !composerMo14944y.mo14941v(j5)) {
                        i10 = 65536;
                    } else {
                        i10 = 131072;
                    }
                    i5 |= i10;
                } else {
                    j5 = j4;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                        int i13 = composerMo14944y.mo14935p(floatingActionButtonElevation2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                        i5 |= i13;
                    } else {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                    }
                    i5 |= i13;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                if ((i4 & 128) != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i5 |= i8;
                }
                if ((4793491 & i5) == 4793490 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i4 & 8) != 0) {
                            shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                            i5 &= -7169;
                        } else {
                            shapeM6865b = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                            i5 &= -57345;
                        }
                        if ((i4 & 32) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                            i5 &= -458753;
                        } else {
                            jM9434b = j5;
                        }
                        if ((i4 & 64) != 0) {
                            i9 = i5 & (-3670017);
                            floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        } else {
                            i9 = i5;
                            floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                        }
                        j6 = jM9434b;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                        }
                        mutableInteractionSource2 = mutableInteractionSource;
                        shapeM6865b = shape;
                        jM9418l = jM9418l;
                        i9 = i5;
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                        j6 = j5;
                    }
                    long j8 = jM9418l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1028985328, i9, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:88)");
                    }
                    if (mutableInteractionSource2 == null) {
                        composerMo14944y.mo14936q(-1991754265);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(628485872);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                    FloatingActionButtonElevation floatingActionButtonElevation3 = floatingActionButtonElevationM9696a;
                    SurfaceKt.m10178b(function0, SemanticsModifierKt.m21748d(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                        /* JADX INFO: renamed from: b */
                        public final void m9710b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9710b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    }, 1, null), false, shapeM6865b, j8, j6, null, ((C1840Dp) floatingActionButtonElevationM9696a.mo9494a(mutableInteractionSource3, composerMo14944y, (i9 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).getValue()).getValue(), mutableInteractionSource3, ComposableLambdaKt.m16516e(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9711b(Composer composer2, int i14) {
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1972871863, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:100)");
                            }
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j6)));
                            final Function2 function3 = function2;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9712b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1867794295, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:101)");
                                    }
                                    TextStyle button = MaterialTheme.f13391a.m9758c(composer3, 6).getButton();
                                    final Function2 function4 = function3;
                                    TextKt.m10465a(button, ComposableLambdaKt.m16516e(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9713b(Composer composer4, int i16) {
                                            if ((i16 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1567914264, i16, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:102)");
                                            }
                                            Modifier modifierM5455a = SizeKt.m5455a(Modifier.INSTANCE, FloatingActionButtonKt.f13268a, FloatingActionButtonKt.f13268a);
                                            Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                                            Function2 function5 = function4;
                                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                                            int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                            CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5455a);
                                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                            Function0 function0M19969a = companion.m19969a();
                                            if (!(composer4.getApplier() instanceof Applier)) {
                                                ComposablesKt.m14893c();
                                            }
                                            composer4.mo14928i();
                                            if (composer4.getInserting()) {
                                                composer4.mo14915R(function0M19969a);
                                            } else {
                                                composer4.mo14924e();
                                            }
                                            Composer composerM15873a = Updater.m15873a(composer4);
                                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                            Function2 function2M19970b = companion.m19970b();
                                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                            }
                                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                            function5.invoke(composer4, 0);
                                            composer4.mo14926g();
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9713b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9712b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9711b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i9 & 14) | DriveFile.MODE_READ_WRITE | (i9 & 7168) | (57344 & i9) | (458752 & i9), 68);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource5;
                    modifier3 = modifier2;
                    j7 = j8;
                    j5 = j6;
                    floatingActionButtonElevation2 = floatingActionButtonElevation3;
                } else {
                    composerMo14944y.mo14930k();
                    mutableInteractionSource4 = mutableInteractionSource;
                    shapeM6865b = shape;
                    modifier3 = modifier2;
                    j7 = jM9418l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9714b(Composer composer2, int i14) {
                            FloatingActionButtonKt.m9704b(function0, modifier3, mutableInteractionSource4, shapeM6865b, j7, j5, floatingActionButtonElevation2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9714b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            if ((i3 & 3072) != 0) {
                i5 |= ((i4 & 8) == 0 || !composerMo14944y.mo14935p(shape)) ? 1024 : C13781a.f101803n;
            }
            if ((i3 & 24576) == 0) {
                jM9418l = j3;
                if ((i4 & 16) == 0) {
                    i11 = Segment.SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            } else {
                jM9418l = j3;
            }
            if ((196608 & i3) == 0) {
                j5 = j4;
                if ((i4 & 32) == 0) {
                    i10 = 65536;
                } else {
                    i10 = 65536;
                }
                i5 |= i10;
            } else {
                j5 = j4;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                    if (composerMo14944y.mo14935p(floatingActionButtonElevation2)) {
                    }
                    i5 |= i13;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i5 |= i13;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i5 |= i8;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -7169;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -458753;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 64) != 0) {
                        i9 = i5 & (-3670017);
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    } else {
                        i9 = i5;
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                    }
                    j6 = jM9434b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -7169;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -458753;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 64) != 0) {
                        i9 = i5 & (-3670017);
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    } else {
                        i9 = i5;
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                    }
                    j6 = jM9434b;
                }
                long j9 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1028985328, i9, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:88)");
                }
                if (mutableInteractionSource2 == null) {
                    composerMo14944y.mo14936q(-1991754265);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(628485872);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                FloatingActionButtonElevation floatingActionButtonElevation4 = floatingActionButtonElevationM9696a;
                SurfaceKt.m10178b(function0, SemanticsModifierKt.m21748d(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m9710b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9710b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }, 1, null), false, shapeM6865b, j9, j6, null, ((C1840Dp) floatingActionButtonElevationM9696a.mo9494a(mutableInteractionSource3, composerMo14944y, (i9 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).getValue()).getValue(), mutableInteractionSource3, ComposableLambdaKt.m16516e(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9711b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1972871863, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:100)");
                        }
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j6)));
                        final Function2 function3 = function2;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9712b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1867794295, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:101)");
                                }
                                TextStyle button = MaterialTheme.f13391a.m9758c(composer3, 6).getButton();
                                final Function2 function4 = function3;
                                TextKt.m10465a(button, ComposableLambdaKt.m16516e(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9713b(Composer composer4, int i16) {
                                        if ((i16 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1567914264, i16, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:102)");
                                        }
                                        Modifier modifierM5455a = SizeKt.m5455a(Modifier.INSTANCE, FloatingActionButtonKt.f13268a, FloatingActionButtonKt.f13268a);
                                        Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                                        Function2 function5 = function4;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                                        int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5455a);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a = companion.m19969a();
                                        if (!(composer4.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer4.mo14928i();
                                        if (composer4.getInserting()) {
                                            composer4.mo14915R(function0M19969a);
                                        } else {
                                            composer4.mo14924e();
                                        }
                                        Composer composerM15873a = Updater.m15873a(composer4);
                                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                        Function2 function2M19970b = companion.m19970b();
                                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                        }
                                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function5.invoke(composer4, 0);
                                        composer4.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9713b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9712b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9711b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i9 & 14) | DriveFile.MODE_READ_WRITE | (i9 & 7168) | (57344 & i9) | (458752 & i9), 68);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource6;
                modifier3 = modifier2;
                j7 = j9;
                j5 = j6;
                floatingActionButtonElevation2 = floatingActionButtonElevation4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -7169;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -458753;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 64) != 0) {
                        i9 = i5 & (-3670017);
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    } else {
                        i9 = i5;
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                    }
                    j6 = jM9434b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -7169;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -458753;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 64) != 0) {
                        i9 = i5 & (-3670017);
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    } else {
                        i9 = i5;
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                    }
                    j6 = jM9434b;
                }
                long j10 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1028985328, i9, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:88)");
                }
                if (mutableInteractionSource2 == null) {
                    composerMo14944y.mo14936q(-1991754265);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(628485872);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                FloatingActionButtonElevation floatingActionButtonElevation5 = floatingActionButtonElevationM9696a;
                SurfaceKt.m10178b(function0, SemanticsModifierKt.m21748d(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m9710b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9710b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }, 1, null), false, shapeM6865b, j10, j6, null, ((C1840Dp) floatingActionButtonElevationM9696a.mo9494a(mutableInteractionSource3, composerMo14944y, (i9 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).getValue()).getValue(), mutableInteractionSource3, ComposableLambdaKt.m16516e(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9711b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1972871863, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:100)");
                        }
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j6)));
                        final Function2 function3 = function2;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9712b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1867794295, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:101)");
                                }
                                TextStyle button = MaterialTheme.f13391a.m9758c(composer3, 6).getButton();
                                final Function2 function4 = function3;
                                TextKt.m10465a(button, ComposableLambdaKt.m16516e(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9713b(Composer composer4, int i16) {
                                        if ((i16 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1567914264, i16, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:102)");
                                        }
                                        Modifier modifierM5455a = SizeKt.m5455a(Modifier.INSTANCE, FloatingActionButtonKt.f13268a, FloatingActionButtonKt.f13268a);
                                        Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                                        Function2 function5 = function4;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                                        int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5455a);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a = companion.m19969a();
                                        if (!(composer4.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer4.mo14928i();
                                        if (composer4.getInserting()) {
                                            composer4.mo14915R(function0M19969a);
                                        } else {
                                            composer4.mo14924e();
                                        }
                                        Composer composerM15873a = Updater.m15873a(composer4);
                                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                        Function2 function2M19970b = companion.m19970b();
                                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                        }
                                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function5.invoke(composer4, 0);
                                        composer4.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9713b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9712b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9711b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i9 & 14) | DriveFile.MODE_READ_WRITE | (i9 & 7168) | (57344 & i9) | (458752 & i9), 68);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource7;
                modifier3 = modifier2;
                j7 = j10;
                j5 = j6;
                floatingActionButtonElevation2 = floatingActionButtonElevation5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9714b(Composer composer2, int i14) {
                        FloatingActionButtonKt.m9704b(function0, modifier3, mutableInteractionSource4, shapeM6865b, j7, j5, floatingActionButtonElevation2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9714b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) != 0) {
                i5 |= ((i4 & 8) == 0 || !composerMo14944y.mo14935p(shape)) ? 1024 : C13781a.f101803n;
            }
            if ((i3 & 24576) == 0) {
                jM9418l = j3;
                if ((i4 & 16) == 0) {
                    i11 = Segment.SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            } else {
                jM9418l = j3;
            }
            if ((196608 & i3) == 0) {
                j5 = j4;
                if ((i4 & 32) == 0) {
                    i10 = 65536;
                } else {
                    i10 = 65536;
                }
                i5 |= i10;
            } else {
                j5 = j4;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                    if (composerMo14944y.mo14935p(floatingActionButtonElevation2)) {
                    }
                    i5 |= i13;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i5 |= i13;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i5 |= i8;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -7169;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -458753;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 64) != 0) {
                        i9 = i5 & (-3670017);
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    } else {
                        i9 = i5;
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                    }
                    j6 = jM9434b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -7169;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -458753;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 64) != 0) {
                        i9 = i5 & (-3670017);
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    } else {
                        i9 = i5;
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                    }
                    j6 = jM9434b;
                }
                long j11 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1028985328, i9, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:88)");
                }
                if (mutableInteractionSource2 == null) {
                    composerMo14944y.mo14936q(-1991754265);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(628485872);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                FloatingActionButtonElevation floatingActionButtonElevation6 = floatingActionButtonElevationM9696a;
                SurfaceKt.m10178b(function0, SemanticsModifierKt.m21748d(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m9710b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9710b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }, 1, null), false, shapeM6865b, j11, j6, null, ((C1840Dp) floatingActionButtonElevationM9696a.mo9494a(mutableInteractionSource3, composerMo14944y, (i9 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).getValue()).getValue(), mutableInteractionSource3, ComposableLambdaKt.m16516e(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9711b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1972871863, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:100)");
                        }
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j6)));
                        final Function2 function3 = function2;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9712b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1867794295, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:101)");
                                }
                                TextStyle button = MaterialTheme.f13391a.m9758c(composer3, 6).getButton();
                                final Function2 function4 = function3;
                                TextKt.m10465a(button, ComposableLambdaKt.m16516e(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9713b(Composer composer4, int i16) {
                                        if ((i16 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1567914264, i16, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:102)");
                                        }
                                        Modifier modifierM5455a = SizeKt.m5455a(Modifier.INSTANCE, FloatingActionButtonKt.f13268a, FloatingActionButtonKt.f13268a);
                                        Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                                        Function2 function5 = function4;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                                        int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5455a);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a = companion.m19969a();
                                        if (!(composer4.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer4.mo14928i();
                                        if (composer4.getInserting()) {
                                            composer4.mo14915R(function0M19969a);
                                        } else {
                                            composer4.mo14924e();
                                        }
                                        Composer composerM15873a = Updater.m15873a(composer4);
                                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                        Function2 function2M19970b = companion.m19970b();
                                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                        }
                                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function5.invoke(composer4, 0);
                                        composer4.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9713b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9712b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9711b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i9 & 14) | DriveFile.MODE_READ_WRITE | (i9 & 7168) | (57344 & i9) | (458752 & i9), 68);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource8;
                modifier3 = modifier2;
                j7 = j11;
                j5 = j6;
                floatingActionButtonElevation2 = floatingActionButtonElevation6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -7169;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -458753;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 64) != 0) {
                        i9 = i5 & (-3670017);
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    } else {
                        i9 = i5;
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                    }
                    j6 = jM9434b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                        i5 &= -7169;
                    } else {
                        shapeM6865b = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                        i5 &= -458753;
                    } else {
                        jM9434b = j5;
                    }
                    if ((i4 & 64) != 0) {
                        i9 = i5 & (-3670017);
                        floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    } else {
                        i9 = i5;
                        floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                    }
                    j6 = jM9434b;
                }
                long j12 = jM9418l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1028985328, i9, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:88)");
                }
                if (mutableInteractionSource2 == null) {
                    composerMo14944y.mo14936q(-1991754265);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(628485872);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                FloatingActionButtonElevation floatingActionButtonElevation7 = floatingActionButtonElevationM9696a;
                SurfaceKt.m10178b(function0, SemanticsModifierKt.m21748d(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m9710b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9710b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }, 1, null), false, shapeM6865b, j12, j6, null, ((C1840Dp) floatingActionButtonElevationM9696a.mo9494a(mutableInteractionSource3, composerMo14944y, (i9 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).getValue()).getValue(), mutableInteractionSource3, ComposableLambdaKt.m16516e(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9711b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1972871863, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:100)");
                        }
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j6)));
                        final Function2 function3 = function2;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9712b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1867794295, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:101)");
                                }
                                TextStyle button = MaterialTheme.f13391a.m9758c(composer3, 6).getButton();
                                final Function2 function4 = function3;
                                TextKt.m10465a(button, ComposableLambdaKt.m16516e(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9713b(Composer composer4, int i16) {
                                        if ((i16 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1567914264, i16, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:102)");
                                        }
                                        Modifier modifierM5455a = SizeKt.m5455a(Modifier.INSTANCE, FloatingActionButtonKt.f13268a, FloatingActionButtonKt.f13268a);
                                        Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                                        Function2 function5 = function4;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                                        int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5455a);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a = companion.m19969a();
                                        if (!(composer4.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer4.mo14928i();
                                        if (composer4.getInserting()) {
                                            composer4.mo14915R(function0M19969a);
                                        } else {
                                            composer4.mo14924e();
                                        }
                                        Composer composerM15873a = Updater.m15873a(composer4);
                                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                        Function2 function2M19970b = companion.m19970b();
                                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                        }
                                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function5.invoke(composer4, 0);
                                        composer4.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9713b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9712b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9711b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i9 & 14) | DriveFile.MODE_READ_WRITE | (i9 & 7168) | (57344 & i9) | (458752 & i9), 68);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource9;
                modifier3 = modifier2;
                j7 = j12;
                j5 = j6;
                floatingActionButtonElevation2 = floatingActionButtonElevation7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9714b(Composer composer2, int i14) {
                        FloatingActionButtonKt.m9704b(function0, modifier3, mutableInteractionSource4, shapeM6865b, j7, j5, floatingActionButtonElevation2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9714b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        if ((i3 & 3072) != 0) {
            i5 |= ((i4 & 8) == 0 || !composerMo14944y.mo14935p(shape)) ? 1024 : C13781a.f101803n;
        }
        if ((i3 & 24576) == 0) {
            jM9418l = j3;
            if ((i4 & 16) == 0) {
                i11 = Segment.SIZE;
            } else {
                i11 = Segment.SIZE;
            }
            i5 |= i11;
        } else {
            jM9418l = j3;
        }
        if ((196608 & i3) == 0) {
            j5 = j4;
            if ((i4 & 32) == 0) {
                i10 = 65536;
            } else {
                i10 = 65536;
            }
            i5 |= i10;
        } else {
            j5 = j4;
        }
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
                if (composerMo14944y.mo14935p(floatingActionButtonElevation2)) {
                }
                i5 |= i13;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            i5 |= i13;
        } else {
            floatingActionButtonElevation2 = floatingActionButtonElevation;
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i5 |= i8;
        }
        if ((4793491 & i5) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((i4 & 8) != 0) {
                    shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                    i5 &= -7169;
                } else {
                    shapeM6865b = shape;
                }
                if ((i4 & 16) != 0) {
                    jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -458753;
                } else {
                    jM9434b = j5;
                }
                if ((i4 & 64) != 0) {
                    i9 = i5 & (-3670017);
                    floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                } else {
                    i9 = i5;
                    floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                }
                j6 = jM9434b;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((i4 & 8) != 0) {
                    shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                    i5 &= -7169;
                } else {
                    shapeM6865b = shape;
                }
                if ((i4 & 16) != 0) {
                    jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -458753;
                } else {
                    jM9434b = j5;
                }
                if ((i4 & 64) != 0) {
                    i9 = i5 & (-3670017);
                    floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                } else {
                    i9 = i5;
                    floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                }
                j6 = jM9434b;
            }
            long j13 = jM9418l;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1028985328, i9, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:88)");
            }
            if (mutableInteractionSource2 == null) {
                composerMo14944y.mo14936q(-1991754265);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(628485872);
                composerMo14944y.mo14933n();
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
            FloatingActionButtonElevation floatingActionButtonElevation8 = floatingActionButtonElevationM9696a;
            SurfaceKt.m10178b(function0, SemanticsModifierKt.m21748d(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                /* JADX INFO: renamed from: b */
                public final void m9710b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9710b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }, 1, null), false, shapeM6865b, j13, j6, null, ((C1840Dp) floatingActionButtonElevationM9696a.mo9494a(mutableInteractionSource3, composerMo14944y, (i9 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).getValue()).getValue(), mutableInteractionSource3, ComposableLambdaKt.m16516e(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9711b(Composer composer2, int i14) {
                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1972871863, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:100)");
                    }
                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j6)));
                    final Function2 function3 = function2;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9712b(Composer composer3, int i15) {
                            if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1867794295, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:101)");
                            }
                            TextStyle button = MaterialTheme.f13391a.m9758c(composer3, 6).getButton();
                            final Function2 function4 = function3;
                            TextKt.m10465a(button, ComposableLambdaKt.m16516e(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9713b(Composer composer4, int i16) {
                                    if ((i16 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1567914264, i16, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:102)");
                                    }
                                    Modifier modifierM5455a = SizeKt.m5455a(Modifier.INSTANCE, FloatingActionButtonKt.f13268a, FloatingActionButtonKt.f13268a);
                                    Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                                    Function2 function5 = function4;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                                    int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5455a);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion.m19969a();
                                    if (!(composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer4.mo14928i();
                                    if (composer4.getInserting()) {
                                        composer4.mo14915R(function0M19969a);
                                    } else {
                                        composer4.mo14924e();
                                    }
                                    Composer composerM15873a = Updater.m15873a(composer4);
                                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                    Function2 function2M19970b = companion.m19970b();
                                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function5.invoke(composer4, 0);
                                    composer4.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9713b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54), composer3, 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9712b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9711b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i9 & 14) | DriveFile.MODE_READ_WRITE | (i9 & 7168) | (57344 & i9) | (458752 & i9), 68);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource4 = mutableInteractionSource10;
            modifier3 = modifier2;
            j7 = j13;
            j5 = j6;
            floatingActionButtonElevation2 = floatingActionButtonElevation8;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((i4 & 8) != 0) {
                    shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                    i5 &= -7169;
                } else {
                    shapeM6865b = shape;
                }
                if ((i4 & 16) != 0) {
                    jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -458753;
                } else {
                    jM9434b = j5;
                }
                if ((i4 & 64) != 0) {
                    i9 = i5 & (-3670017);
                    floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                } else {
                    i9 = i5;
                    floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                }
                j6 = jM9434b;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((i4 & 8) != 0) {
                    shapeM6865b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall().m6865b(CornerSizeKt.m6871a(50));
                    i5 &= -7169;
                } else {
                    shapeM6865b = shape;
                }
                if ((i4 & 16) != 0) {
                    jM9418l = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9418l();
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9418l, composerMo14944y, (i5 >> 12) & 14);
                    i5 &= -458753;
                } else {
                    jM9434b = j5;
                }
                if ((i4 & 64) != 0) {
                    i9 = i5 & (-3670017);
                    floatingActionButtonElevationM9696a = FloatingActionButtonDefaults.f13251a.m9696a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                } else {
                    i9 = i5;
                    floatingActionButtonElevationM9696a = floatingActionButtonElevation2;
                }
                j6 = jM9434b;
            }
            long j14 = jM9418l;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1028985328, i9, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:88)");
            }
            if (mutableInteractionSource2 == null) {
                composerMo14944y.mo14936q(-1991754265);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(628485872);
                composerMo14944y.mo14933n();
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource2;
            FloatingActionButtonElevation floatingActionButtonElevation9 = floatingActionButtonElevationM9696a;
            SurfaceKt.m10178b(function0, SemanticsModifierKt.m21748d(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                /* JADX INFO: renamed from: b */
                public final void m9710b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9710b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }, 1, null), false, shapeM6865b, j14, j6, null, ((C1840Dp) floatingActionButtonElevationM9696a.mo9494a(mutableInteractionSource3, composerMo14944y, (i9 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).getValue()).getValue(), mutableInteractionSource3, ComposableLambdaKt.m16516e(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9711b(Composer composer2, int i14) {
                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1972871863, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:100)");
                    }
                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j6)));
                    final Function2 function3 = function2;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9712b(Composer composer3, int i15) {
                            if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1867794295, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:101)");
                            }
                            TextStyle button = MaterialTheme.f13391a.m9758c(composer3, 6).getButton();
                            final Function2 function4 = function3;
                            TextKt.m10465a(button, ComposableLambdaKt.m16516e(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9713b(Composer composer4, int i16) {
                                    if ((i16 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1567914264, i16, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:102)");
                                    }
                                    Modifier modifierM5455a = SizeKt.m5455a(Modifier.INSTANCE, FloatingActionButtonKt.f13268a, FloatingActionButtonKt.f13268a);
                                    Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                                    Function2 function5 = function4;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                                    int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5455a);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion.m19969a();
                                    if (!(composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer4.mo14928i();
                                    if (composer4.getInserting()) {
                                        composer4.mo14915R(function0M19969a);
                                    } else {
                                        composer4.mo14924e();
                                    }
                                    Composer composerM15873a = Updater.m15873a(composer4);
                                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                    Function2 function2M19970b = companion.m19970b();
                                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function5.invoke(composer4, 0);
                                    composer4.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9713b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54), composer3, 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9712b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9711b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i9 & 14) | DriveFile.MODE_READ_WRITE | (i9 & 7168) | (57344 & i9) | (458752 & i9), 68);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource4 = mutableInteractionSource11;
            modifier3 = modifier2;
            j7 = j14;
            j5 = j6;
            floatingActionButtonElevation2 = floatingActionButtonElevation9;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9714b(Composer composer2, int i14) {
                    FloatingActionButtonKt.m9704b(function0, modifier3, mutableInteractionSource4, shapeM6865b, j7, j5, floatingActionButtonElevation2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9714b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
