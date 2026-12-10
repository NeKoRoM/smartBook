package androidx.compose.material;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.TransformOrigin;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DpKt;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.p005ui.window.AndroidPopup_androidKt;
import androidx.compose.p005ui.window.PopupProperties;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ad\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001an\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\n\u001a\u00020\t2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001ae\u0010\u001d\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m150671d2 = {"", MRAIDCommunicatorUtil.STATES_EXPANDED, "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/DpOffset;", "offset", "Landroidx/compose/ui/window/PopupProperties;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/ScrollState;", "scrollState", "a", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "onClick", "enabled", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/foundation/layout/RowScope;", "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidMenu_androidKt {
    /* JADX WARN: Code duplicated, block: B:100:0x010e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0120  */
    /* JADX WARN: Code duplicated, block: B:105:0x012b  */
    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
    /* JADX WARN: Code duplicated, block: B:111:0x015f  */
    /* JADX WARN: Code duplicated, block: B:114:0x017e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0196  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:127:0x0220  */
    /* JADX WARN: Code duplicated, block: B:131:0x022e  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x009f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x0100 A[PHI: r0 r1 r6 r12
      0x0100: PHI (r0v7 androidx.compose.ui.Modifier) = (r0v4 androidx.compose.ui.Modifier), (r0v10 androidx.compose.ui.Modifier) binds: [B:104:0x0129, B:92:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r1v29 int) = (r1v21 int), (r1v30 int) binds: [B:104:0x0129, B:92:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r6v16 long) = (r6v3 long), (r6v2 long) binds: [B:104:0x0129, B:92:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r12v11 androidx.compose.foundation.ScrollState) = (r12v7 androidx.compose.foundation.ScrollState), (r12v6 androidx.compose.foundation.ScrollState) binds: [B:104:0x0129, B:92:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0107  */
    /* JADX WARN: Code duplicated, block: B:97:0x010a  */
    /* JADX INFO: renamed from: a */
    public static final void m9114a(final boolean z2, final Function0 function0, Modifier modifier, long j3, ScrollState scrollState, PopupProperties popupProperties, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        long jM23563a;
        int i7;
        ScrollState scrollStateM4209c;
        int i8;
        PopupProperties popupProperties2;
        int i9;
        int i10;
        Modifier modifier3;
        PopupProperties popupProperties3;
        final ScrollState scrollState2;
        long j4;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableTransitionState mutableTransitionState;
        Object objMo14909L2;
        final MutableState mutableState;
        Object objMo14909L3;
        final Modifier modifier4;
        final long j5;
        final ScrollState scrollState3;
        final PopupProperties popupProperties4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        Composer composerMo14944y = composer.mo14944y(-2135362555);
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
                    jM23563a = j3;
                    if (composerMo14944y.mo14941v(jM23563a)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        scrollStateM4209c = scrollState;
                        if (composerMo14944y.mo14935p(scrollStateM4209c)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i11;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    i11 = Segment.SIZE;
                    i5 |= i11;
                } else {
                    scrollStateM4209c = scrollState;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        popupProperties2 = popupProperties;
                        if (composerMo14944y.mo14935p(popupProperties2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 64) != 0) {
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i10 = 524288;
                            }
                            i5 |= i10;
                        }
                        if ((i5 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i12 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i6 != 0) {
                                    float f3 = 0;
                                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f3), C1840Dp.m23553h(f3));
                                }
                                if ((i4 & 16) != 0) {
                                    i5 &= -57345;
                                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                                }
                                if (i8 != 0) {
                                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                                }
                                scrollState2 = scrollStateM4209c;
                                j4 = jM23563a;
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                                }
                                objMo14909L = composerMo14944y.mo14909L();
                                companion = Composer.INSTANCE;
                                if (objMo14909L == companion.m14946a()) {
                                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                mutableTransitionState = (MutableTransitionState) objMo14909L;
                                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                                if (!((Boolean) mutableTransitionState.mo3427a()).booleanValue() || ((Boolean) mutableTransitionState.mo3428b()).booleanValue()) {
                                    composerMo14944y.mo14936q(1380883942);
                                    objMo14909L2 = composerMo14944y.mo14909L();
                                    if (objMo14909L2 == companion.m14946a()) {
                                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                        composerMo14944y.mo14902E(objMo14909L2);
                                    }
                                    mutableState = (MutableState) objMo14909L2;
                                    Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                                    objMo14909L3 = composerMo14944y.mo14909L();
                                    if (objMo14909L3 == companion.m14946a()) {
                                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9120b((IntRect) obj, (IntRect) obj2);
                                                return Unit.f175455a;
                                            }
                                        };
                                        composerMo14944y.mo14902E(objMo14909L3);
                                    }
                                    DropdownMenuPositionProvider dropdownMenuPositionProvider = new DropdownMenuPositionProvider(j4, density, (Function2) objMo14909L3, null);
                                    final Modifier modifier5 = modifier3;
                                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9118b(Composer composer2, int i13) {
                                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                            }
                                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier5, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9118b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1381689260);
                                    composerMo14944y.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                modifier4 = modifier3;
                                j5 = j4;
                                scrollState3 = scrollState2;
                                popupProperties4 = popupProperties3;
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 16) != 0) {
                                    i5 &= -57345;
                                }
                                modifier3 = modifier2;
                            }
                            popupProperties3 = popupProperties2;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = new MutableTransitionState(Boolean.FALSE);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableTransitionState = (MutableTransitionState) objMo14909L;
                            mutableTransitionState.m3432h(Boolean.valueOf(z2));
                            if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                                composerMo14944y.mo14936q(1380883942);
                                objMo14909L2 = composerMo14944y.mo14909L();
                                if (objMo14909L2 == companion.m14946a()) {
                                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                    composerMo14944y.mo14902E(objMo14909L2);
                                }
                                mutableState = (MutableState) objMo14909L2;
                                Density density2 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                                objMo14909L3 = composerMo14944y.mo14909L();
                                if (objMo14909L3 == companion.m14946a()) {
                                    objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9120b(IntRect intRect, IntRect intRect2) {
                                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9120b((IntRect) obj, (IntRect) obj2);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L3);
                                }
                                DropdownMenuPositionProvider dropdownMenuPositionProvider2 = new DropdownMenuPositionProvider(j4, density2, (Function2) objMo14909L3, null);
                                final Modifier modifier6 = modifier3;
                                AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider2, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9118b(Composer composer2, int i13) {
                                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                        }
                                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier6, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9118b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1380883942);
                                objMo14909L2 = composerMo14944y.mo14909L();
                                if (objMo14909L2 == companion.m14946a()) {
                                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                    composerMo14944y.mo14902E(objMo14909L2);
                                }
                                mutableState = (MutableState) objMo14909L2;
                                Density density3 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                                objMo14909L3 = composerMo14944y.mo14909L();
                                if (objMo14909L3 == companion.m14946a()) {
                                    objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9120b(IntRect intRect, IntRect intRect2) {
                                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9120b((IntRect) obj, (IntRect) obj2);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L3);
                                }
                                DropdownMenuPositionProvider dropdownMenuPositionProvider3 = new DropdownMenuPositionProvider(j4, density3, (Function2) objMo14909L3, null);
                                final Modifier modifier7 = modifier3;
                                AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider3, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9118b(Composer composer2, int i13) {
                                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                        }
                                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier7, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9118b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                                composerMo14944y.mo14933n();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier3;
                            j5 = j4;
                            scrollState3 = scrollState2;
                            popupProperties4 = popupProperties3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier2;
                            j5 = jM23563a;
                            scrollState3 = scrollStateM4209c;
                            popupProperties4 = popupProperties2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9119b(Composer composer2, int i13) {
                                    AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9119b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 1572864;
                    if ((i5 & 599187) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f4 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f4), C1840Dp.m23553h(f4));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        } else {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f5 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f5), C1840Dp.m23553h(f5));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        }
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new MutableTransitionState(Boolean.FALSE);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableTransitionState = (MutableTransitionState) objMo14909L;
                        mutableTransitionState.m3432h(Boolean.valueOf(z2));
                        if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density4 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider4 = new DropdownMenuPositionProvider(j4, density4, (Function2) objMo14909L3, null);
                            final Modifier modifier8 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider4, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier8, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density5 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider5 = new DropdownMenuPositionProvider(j4, density5, (Function2) objMo14909L3, null);
                            final Modifier modifier9 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider5, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier9, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        j5 = j4;
                        scrollState3 = scrollState2;
                        popupProperties4 = popupProperties3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f6 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f6), C1840Dp.m23553h(f6));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        } else {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f7 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f7), C1840Dp.m23553h(f7));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        }
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new MutableTransitionState(Boolean.FALSE);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableTransitionState = (MutableTransitionState) objMo14909L;
                        mutableTransitionState.m3432h(Boolean.valueOf(z2));
                        if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density6 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider6 = new DropdownMenuPositionProvider(j4, density6, (Function2) objMo14909L3, null);
                            final Modifier modifier10 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider6, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier10, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density7 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider7 = new DropdownMenuPositionProvider(j4, density7, (Function2) objMo14909L3, null);
                            final Modifier modifier11 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider7, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        j5 = j4;
                        scrollState3 = scrollState2;
                        popupProperties4 = popupProperties3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9119b(Composer composer2, int i13) {
                                AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9119b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                popupProperties2 = popupProperties;
                if ((i4 & 64) != 0) {
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 599187) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f8 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f8), C1840Dp.m23553h(f8));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        } else {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f9 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f9), C1840Dp.m23553h(f9));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        }
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new MutableTransitionState(Boolean.FALSE);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableTransitionState = (MutableTransitionState) objMo14909L;
                        mutableTransitionState.m3432h(Boolean.valueOf(z2));
                        if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density8 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider8 = new DropdownMenuPositionProvider(j4, density8, (Function2) objMo14909L3, null);
                            final Modifier modifier12 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider8, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier12, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density9 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider9 = new DropdownMenuPositionProvider(j4, density9, (Function2) objMo14909L3, null);
                            final Modifier modifier13 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider9, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier13, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        j5 = j4;
                        scrollState3 = scrollState2;
                        popupProperties4 = popupProperties3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f10 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f10), C1840Dp.m23553h(f10));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        } else {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f11 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11), C1840Dp.m23553h(f11));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        }
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new MutableTransitionState(Boolean.FALSE);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableTransitionState = (MutableTransitionState) objMo14909L;
                        mutableTransitionState.m3432h(Boolean.valueOf(z2));
                        if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density10 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider10 = new DropdownMenuPositionProvider(j4, density10, (Function2) objMo14909L3, null);
                            final Modifier modifier14 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider10, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier14, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density11 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider11 = new DropdownMenuPositionProvider(j4, density11, (Function2) objMo14909L3, null);
                            final Modifier modifier15 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier15, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        j5 = j4;
                        scrollState3 = scrollState2;
                        popupProperties4 = popupProperties3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9119b(Composer composer2, int i13) {
                                AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9119b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 1572864;
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f12 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f12), C1840Dp.m23553h(f12));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f13 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f13), C1840Dp.m23553h(f13));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density12 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider12 = new DropdownMenuPositionProvider(j4, density12, (Function2) objMo14909L3, null);
                        final Modifier modifier16 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider12, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier16, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density13 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider13 = new DropdownMenuPositionProvider(j4, density13, (Function2) objMo14909L3, null);
                        final Modifier modifier17 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider13, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier17, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f14 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f14), C1840Dp.m23553h(f14));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f15 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f15), C1840Dp.m23553h(f15));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density14 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider14 = new DropdownMenuPositionProvider(j4, density14, (Function2) objMo14909L3, null);
                        final Modifier modifier18 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider14, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier18, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density15 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider15 = new DropdownMenuPositionProvider(j4, density15, (Function2) objMo14909L3, null);
                        final Modifier modifier19 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider15, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier19, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9119b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9119b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            jM23563a = j3;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    scrollStateM4209c = scrollState;
                    if (composerMo14944y.mo14935p(scrollStateM4209c)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    scrollStateM4209c = scrollState;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                scrollStateM4209c = scrollState;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 599187) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f16 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f16), C1840Dp.m23553h(f16));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        } else {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f17 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f17), C1840Dp.m23553h(f17));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        }
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new MutableTransitionState(Boolean.FALSE);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableTransitionState = (MutableTransitionState) objMo14909L;
                        mutableTransitionState.m3432h(Boolean.valueOf(z2));
                        if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density16 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider16 = new DropdownMenuPositionProvider(j4, density16, (Function2) objMo14909L3, null);
                            final Modifier modifier110 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider16, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier110, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density17 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider17 = new DropdownMenuPositionProvider(j4, density17, (Function2) objMo14909L3, null);
                            final Modifier modifier111 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider17, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        j5 = j4;
                        scrollState3 = scrollState2;
                        popupProperties4 = popupProperties3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f18 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f18), C1840Dp.m23553h(f18));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        } else {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f19 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f19), C1840Dp.m23553h(f19));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        }
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new MutableTransitionState(Boolean.FALSE);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableTransitionState = (MutableTransitionState) objMo14909L;
                        mutableTransitionState.m3432h(Boolean.valueOf(z2));
                        if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density18 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider18 = new DropdownMenuPositionProvider(j4, density18, (Function2) objMo14909L3, null);
                            final Modifier modifier112 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider18, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier112, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density19 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider19 = new DropdownMenuPositionProvider(j4, density19, (Function2) objMo14909L3, null);
                            final Modifier modifier113 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider19, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier113, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        j5 = j4;
                        scrollState3 = scrollState2;
                        popupProperties4 = popupProperties3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9119b(Composer composer2, int i13) {
                                AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9119b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 1572864;
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f110 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f110), C1840Dp.m23553h(f110));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f111 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111), C1840Dp.m23553h(f111));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density110 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider110 = new DropdownMenuPositionProvider(j4, density110, (Function2) objMo14909L3, null);
                        final Modifier modifier114 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider110, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier114, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density111 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider111 = new DropdownMenuPositionProvider(j4, density111, (Function2) objMo14909L3, null);
                        final Modifier modifier115 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier115, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f112 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f112), C1840Dp.m23553h(f112));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f113 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f113), C1840Dp.m23553h(f113));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density112 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider112 = new DropdownMenuPositionProvider(j4, density112, (Function2) objMo14909L3, null);
                        final Modifier modifier116 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider112, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier116, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density113 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider113 = new DropdownMenuPositionProvider(j4, density113, (Function2) objMo14909L3, null);
                        final Modifier modifier117 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider113, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier117, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9119b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9119b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            popupProperties2 = popupProperties;
            if ((i4 & 64) != 0) {
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f114 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f114), C1840Dp.m23553h(f114));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f115 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f115), C1840Dp.m23553h(f115));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density114 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider114 = new DropdownMenuPositionProvider(j4, density114, (Function2) objMo14909L3, null);
                        final Modifier modifier118 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider114, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier118, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density115 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider115 = new DropdownMenuPositionProvider(j4, density115, (Function2) objMo14909L3, null);
                        final Modifier modifier119 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider115, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier119, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f116 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f116), C1840Dp.m23553h(f116));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f117 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f117), C1840Dp.m23553h(f117));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density116 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider116 = new DropdownMenuPositionProvider(j4, density116, (Function2) objMo14909L3, null);
                        final Modifier modifier1110 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider116, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1110, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density117 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider117 = new DropdownMenuPositionProvider(j4, density117, (Function2) objMo14909L3, null);
                        final Modifier modifier1111 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider117, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1111, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9119b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9119b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f118 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f118), C1840Dp.m23553h(f118));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f119 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f119), C1840Dp.m23553h(f119));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                }
                scrollState2 = scrollStateM4209c;
                j4 = jM23563a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density118 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider118 = new DropdownMenuPositionProvider(j4, density118, (Function2) objMo14909L3, null);
                    final Modifier modifier1112 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider118, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1112, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density119 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider119 = new DropdownMenuPositionProvider(j4, density119, (Function2) objMo14909L3, null);
                    final Modifier modifier1113 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider119, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1113, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j5 = j4;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f1110 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1110), C1840Dp.m23553h(f1110));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f1111 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1111), C1840Dp.m23553h(f1111));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                }
                scrollState2 = scrollStateM4209c;
                j4 = jM23563a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density1110 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider1110 = new DropdownMenuPositionProvider(j4, density1110, (Function2) objMo14909L3, null);
                    final Modifier modifier1114 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1110, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1114, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density1111 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider1111 = new DropdownMenuPositionProvider(j4, density1111, (Function2) objMo14909L3, null);
                    final Modifier modifier1115 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1111, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1115, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j5 = j4;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9119b(Composer composer2, int i13) {
                        AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9119b((Composer) obj, ((Number) obj2).intValue());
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
                jM23563a = j3;
                if (composerMo14944y.mo14941v(jM23563a)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    scrollStateM4209c = scrollState;
                    if (composerMo14944y.mo14935p(scrollStateM4209c)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    scrollStateM4209c = scrollState;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                scrollStateM4209c = scrollState;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 599187) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f1112 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1112), C1840Dp.m23553h(f1112));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        } else {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f1113 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1113), C1840Dp.m23553h(f1113));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        }
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new MutableTransitionState(Boolean.FALSE);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableTransitionState = (MutableTransitionState) objMo14909L;
                        mutableTransitionState.m3432h(Boolean.valueOf(z2));
                        if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density1112 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider1112 = new DropdownMenuPositionProvider(j4, density1112, (Function2) objMo14909L3, null);
                            final Modifier modifier1116 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1112, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1116, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density1113 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider1113 = new DropdownMenuPositionProvider(j4, density1113, (Function2) objMo14909L3, null);
                            final Modifier modifier1117 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1113, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1117, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        j5 = j4;
                        scrollState3 = scrollState2;
                        popupProperties4 = popupProperties3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f1114 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1114), C1840Dp.m23553h(f1114));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        } else {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                float f1115 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1115), C1840Dp.m23553h(f1115));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                        }
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new MutableTransitionState(Boolean.FALSE);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableTransitionState = (MutableTransitionState) objMo14909L;
                        mutableTransitionState.m3432h(Boolean.valueOf(z2));
                        if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density1114 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider1114 = new DropdownMenuPositionProvider(j4, density1114, (Function2) objMo14909L3, null);
                            final Modifier modifier1118 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1114, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1118, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1380883942);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density1115 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9120b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9120b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            DropdownMenuPositionProvider dropdownMenuPositionProvider1115 = new DropdownMenuPositionProvider(j4, density1115, (Function2) objMo14909L3, null);
                            final Modifier modifier1119 = modifier3;
                            AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1115, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9118b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1119, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9118b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        j5 = j4;
                        scrollState3 = scrollState2;
                        popupProperties4 = popupProperties3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9119b(Composer composer2, int i13) {
                                AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9119b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 1572864;
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f1116 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1116), C1840Dp.m23553h(f1116));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f1117 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1117), C1840Dp.m23553h(f1117));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density1116 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider1116 = new DropdownMenuPositionProvider(j4, density1116, (Function2) objMo14909L3, null);
                        final Modifier modifier11110 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1116, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11110, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density1117 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider1117 = new DropdownMenuPositionProvider(j4, density1117, (Function2) objMo14909L3, null);
                        final Modifier modifier11111 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1117, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11111, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f1118 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1118), C1840Dp.m23553h(f1118));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f1119 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1119), C1840Dp.m23553h(f1119));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density1118 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider1118 = new DropdownMenuPositionProvider(j4, density1118, (Function2) objMo14909L3, null);
                        final Modifier modifier11112 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1118, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11112, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density1119 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider1119 = new DropdownMenuPositionProvider(j4, density1119, (Function2) objMo14909L3, null);
                        final Modifier modifier11113 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1119, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11113, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9119b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9119b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            popupProperties2 = popupProperties;
            if ((i4 & 64) != 0) {
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f11110 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11110), C1840Dp.m23553h(f11110));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f11111 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11111), C1840Dp.m23553h(f11111));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density11110 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider11110 = new DropdownMenuPositionProvider(j4, density11110, (Function2) objMo14909L3, null);
                        final Modifier modifier11114 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11110, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11114, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density11111 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider11111 = new DropdownMenuPositionProvider(j4, density11111, (Function2) objMo14909L3, null);
                        final Modifier modifier11115 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11111, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11115, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f11112 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11112), C1840Dp.m23553h(f11112));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f11113 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11113), C1840Dp.m23553h(f11113));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density11112 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider11112 = new DropdownMenuPositionProvider(j4, density11112, (Function2) objMo14909L3, null);
                        final Modifier modifier11116 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11112, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11116, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density11113 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider11113 = new DropdownMenuPositionProvider(j4, density11113, (Function2) objMo14909L3, null);
                        final Modifier modifier11117 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11113, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11117, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9119b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9119b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f11114 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11114), C1840Dp.m23553h(f11114));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f11115 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11115), C1840Dp.m23553h(f11115));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                }
                scrollState2 = scrollStateM4209c;
                j4 = jM23563a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density11114 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider11114 = new DropdownMenuPositionProvider(j4, density11114, (Function2) objMo14909L3, null);
                    final Modifier modifier11118 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11114, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11118, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density11115 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider11115 = new DropdownMenuPositionProvider(j4, density11115, (Function2) objMo14909L3, null);
                    final Modifier modifier11119 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11115, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier11119, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j5 = j4;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f11116 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11116), C1840Dp.m23553h(f11116));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f11117 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11117), C1840Dp.m23553h(f11117));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                }
                scrollState2 = scrollStateM4209c;
                j4 = jM23563a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density11116 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider11116 = new DropdownMenuPositionProvider(j4, density11116, (Function2) objMo14909L3, null);
                    final Modifier modifier111110 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11116, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111110, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density11117 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider11117 = new DropdownMenuPositionProvider(j4, density11117, (Function2) objMo14909L3, null);
                    final Modifier modifier111111 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11117, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111111, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j5 = j4;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9119b(Composer composer2, int i13) {
                        AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9119b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        jM23563a = j3;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                scrollStateM4209c = scrollState;
                if (composerMo14944y.mo14935p(scrollStateM4209c)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i11;
            } else {
                scrollStateM4209c = scrollState;
            }
            i11 = Segment.SIZE;
            i5 |= i11;
        } else {
            scrollStateM4209c = scrollState;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                popupProperties2 = popupProperties;
                if (composerMo14944y.mo14935p(popupProperties2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i4 & 64) != 0) {
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f11118 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11118), C1840Dp.m23553h(f11118));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f11119 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11119), C1840Dp.m23553h(f11119));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density11118 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider11118 = new DropdownMenuPositionProvider(j4, density11118, (Function2) objMo14909L3, null);
                        final Modifier modifier111112 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11118, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111112, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density11119 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider11119 = new DropdownMenuPositionProvider(j4, density11119, (Function2) objMo14909L3, null);
                        final Modifier modifier111113 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider11119, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111113, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f111110 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111110), C1840Dp.m23553h(f111110));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            float f111111 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111111), C1840Dp.m23553h(f111111));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                    }
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density111110 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider111110 = new DropdownMenuPositionProvider(j4, density111110, (Function2) objMo14909L3, null);
                        final Modifier modifier111114 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111110, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111114, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1380883942);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density111111 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9120b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9120b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider111111 = new DropdownMenuPositionProvider(j4, density111111, (Function2) objMo14909L3, null);
                        final Modifier modifier111115 = modifier3;
                        AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111111, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9118b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111115, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9118b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j5 = j4;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9119b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9119b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f111112 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111112), C1840Dp.m23553h(f111112));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f111113 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111113), C1840Dp.m23553h(f111113));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                }
                scrollState2 = scrollStateM4209c;
                j4 = jM23563a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density111112 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider111112 = new DropdownMenuPositionProvider(j4, density111112, (Function2) objMo14909L3, null);
                    final Modifier modifier111116 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111112, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111116, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density111113 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider111113 = new DropdownMenuPositionProvider(j4, density111113, (Function2) objMo14909L3, null);
                    final Modifier modifier111117 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111113, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111117, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j5 = j4;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f111114 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111114), C1840Dp.m23553h(f111114));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f111115 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111115), C1840Dp.m23553h(f111115));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                }
                scrollState2 = scrollStateM4209c;
                j4 = jM23563a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density111114 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider111114 = new DropdownMenuPositionProvider(j4, density111114, (Function2) objMo14909L3, null);
                    final Modifier modifier111118 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111114, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111118, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density111115 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider111115 = new DropdownMenuPositionProvider(j4, density111115, (Function2) objMo14909L3, null);
                    final Modifier modifier111119 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111115, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier111119, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j5 = j4;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9119b(Composer composer2, int i13) {
                        AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9119b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        popupProperties2 = popupProperties;
        if ((i4 & 64) != 0) {
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f111116 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111116), C1840Dp.m23553h(f111116));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f111117 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111117), C1840Dp.m23553h(f111117));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                }
                scrollState2 = scrollStateM4209c;
                j4 = jM23563a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density111116 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider111116 = new DropdownMenuPositionProvider(j4, density111116, (Function2) objMo14909L3, null);
                    final Modifier modifier1111110 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111116, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1111110, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density111117 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider111117 = new DropdownMenuPositionProvider(j4, density111117, (Function2) objMo14909L3, null);
                    final Modifier modifier1111111 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111117, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1111111, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j5 = j4;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f111118 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111118), C1840Dp.m23553h(f111118));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        float f111119 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111119), C1840Dp.m23553h(f111119));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                }
                scrollState2 = scrollStateM4209c;
                j4 = jM23563a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density111118 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider111118 = new DropdownMenuPositionProvider(j4, density111118, (Function2) objMo14909L3, null);
                    final Modifier modifier1111112 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111118, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1111112, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1380883942);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density111119 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9120b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9120b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    DropdownMenuPositionProvider dropdownMenuPositionProvider111119 = new DropdownMenuPositionProvider(j4, density111119, (Function2) objMo14909L3, null);
                    final Modifier modifier1111113 = modifier3;
                    AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider111119, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9118b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1111113, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9118b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j5 = j4;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9119b(Composer composer2, int i13) {
                        AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9119b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 1572864;
        if ((i5 & 599187) == 599186) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    float f1111110 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1111110), C1840Dp.m23553h(f1111110));
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    float f1111111 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1111111), C1840Dp.m23553h(f1111111));
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
            }
            scrollState2 = scrollStateM4209c;
            j4 = jM23563a;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new MutableTransitionState(Boolean.FALSE);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableTransitionState = (MutableTransitionState) objMo14909L;
            mutableTransitionState.m3432h(Boolean.valueOf(z2));
            if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                composerMo14944y.mo14936q(1380883942);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                Density density1111110 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9120b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9120b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                DropdownMenuPositionProvider dropdownMenuPositionProvider1111110 = new DropdownMenuPositionProvider(j4, density1111110, (Function2) objMo14909L3, null);
                final Modifier modifier1111114 = modifier3;
                AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1111110, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9118b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                        }
                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1111114, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9118b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1380883942);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                Density density1111111 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9120b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9120b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                DropdownMenuPositionProvider dropdownMenuPositionProvider1111111 = new DropdownMenuPositionProvider(j4, density1111111, (Function2) objMo14909L3, null);
                final Modifier modifier1111115 = modifier3;
                AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1111111, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9118b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                        }
                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1111115, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9118b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            j5 = j4;
            scrollState3 = scrollState2;
            popupProperties4 = popupProperties3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    float f1111112 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1111112), C1840Dp.m23553h(f1111112));
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    float f1111113 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1111113), C1840Dp.m23553h(f1111113));
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
            }
            scrollState2 = scrollStateM4209c;
            j4 = jM23563a;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2135362555, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:119)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new MutableTransitionState(Boolean.FALSE);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableTransitionState = (MutableTransitionState) objMo14909L;
            mutableTransitionState.m3432h(Boolean.valueOf(z2));
            if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                composerMo14944y.mo14936q(1380883942);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                Density density1111112 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9120b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9120b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                DropdownMenuPositionProvider dropdownMenuPositionProvider1111112 = new DropdownMenuPositionProvider(j4, density1111112, (Function2) objMo14909L3, null);
                final Modifier modifier1111116 = modifier3;
                AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1111112, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9118b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                        }
                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1111116, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9118b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1380883942);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                Density density1111113 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9120b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9120b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                DropdownMenuPositionProvider dropdownMenuPositionProvider1111113 = new DropdownMenuPositionProvider(j4, density1111113, (Function2) objMo14909L3, null);
                final Modifier modifier1111117 = modifier3;
                AndroidPopup_androidKt.m23823a(dropdownMenuPositionProvider1111113, function0, popupProperties3, ComposableLambdaKt.m16516e(-47803778, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9118b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-47803778, i13, -1, "androidx.compose.material.DropdownMenu.<anonymous> (AndroidMenu.android.kt:138)");
                        }
                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState2, modifier1111117, function3, composer2, MutableTransitionState.f5030d | 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9118b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i5 >> 9) & 896), 0);
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            j5 = j4;
            scrollState3 = scrollState2;
            popupProperties4 = popupProperties3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9119b(Composer composer2, int i13) {
                    AndroidMenu_androidKt.m9114a(z2, function0, modifier4, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9119b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x012b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0138  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m9115b(final boolean z2, final Function0 function0, Modifier modifier, long j3, PopupProperties popupProperties, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        long jM23563a;
        int i9;
        int i10;
        PopupProperties popupProperties2;
        int i11;
        int i12;
        PopupProperties popupProperties3;
        final Modifier modifier3;
        final PopupProperties popupProperties4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-840283139);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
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
                        jM23563a = j3;
                        if (composerMo14944y.mo14941v(jM23563a)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            popupProperties2 = popupProperties;
                            if (composerMo14944y.mo14935p(popupProperties2)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        if ((i4 & 32) != 0) {
                            i5 |= 196608;
                        } else if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i12 = 131072;
                            } else {
                                i12 = 65536;
                            }
                            i5 |= i12;
                        }
                        if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                float f3 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f3), C1840Dp.m23553h(f3));
                            }
                            long j4 = jM23563a;
                            if (i10 != 0) {
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                            }
                            int i13 = i5 & 8190;
                            int i14 = i5 << 3;
                            m9114a(z2, function0, modifier2, j4, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i13 | (458752 & i14) | (i14 & 3670016), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            popupProperties4 = popupProperties3;
                            jM23563a = j4;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier2;
                            popupProperties4 = popupProperties2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final long j5 = jM23563a;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9117b(Composer composer2, int i15) {
                                    AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j5, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9117b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    popupProperties2 = popupProperties;
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f4 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f4), C1840Dp.m23553h(f4));
                        }
                        long j6 = jM23563a;
                        if (i10 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        int i15 = i5 & 8190;
                        int i16 = i5 << 3;
                        m9114a(z2, function0, modifier2, j6, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i15 | (458752 & i16) | (i16 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM23563a = j6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f5 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f5), C1840Dp.m23553h(f5));
                        }
                        long j7 = jM23563a;
                        if (i10 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        int i17 = i5 & 8190;
                        int i18 = i5 << 3;
                        m9114a(z2, function0, modifier2, j7, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i17 | (458752 & i18) | (i18 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM23563a = j7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final long j8 = jM23563a;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9117b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j8, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9117b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                jM23563a = j3;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        popupProperties2 = popupProperties;
                        if (composerMo14944y.mo14935p(popupProperties2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f6 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f6), C1840Dp.m23553h(f6));
                        }
                        long j9 = jM23563a;
                        if (i10 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        int i19 = i5 & 8190;
                        int i110 = i5 << 3;
                        m9114a(z2, function0, modifier2, j9, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i19 | (458752 & i110) | (i110 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM23563a = j9;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f7 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f7), C1840Dp.m23553h(f7));
                        }
                        long j10 = jM23563a;
                        if (i10 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        int i111 = i5 & 8190;
                        int i112 = i5 << 3;
                        m9114a(z2, function0, modifier2, j10, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i111 | (458752 & i112) | (i112 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM23563a = j10;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final long j11 = jM23563a;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9117b(Composer composer2, int i113) {
                                AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j11, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9117b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                popupProperties2 = popupProperties;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f8 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f8), C1840Dp.m23553h(f8));
                    }
                    long j12 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i113 = i5 & 8190;
                    int i114 = i5 << 3;
                    m9114a(z2, function0, modifier2, j12, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i113 | (458752 & i114) | (i114 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j12;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f9 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f9), C1840Dp.m23553h(f9));
                    }
                    long j13 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i115 = i5 & 8190;
                    int i116 = i5 << 3;
                    m9114a(z2, function0, modifier2, j13, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i115 | (458752 & i116) | (i116 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j13;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j14 = jM23563a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9117b(Composer composer2, int i117) {
                            AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j14, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9117b((Composer) obj, ((Number) obj2).intValue());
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
                    jM23563a = j3;
                    if (composerMo14944y.mo14941v(jM23563a)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        popupProperties2 = popupProperties;
                        if (composerMo14944y.mo14935p(popupProperties2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f10 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f10), C1840Dp.m23553h(f10));
                        }
                        long j15 = jM23563a;
                        if (i10 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        int i117 = i5 & 8190;
                        int i118 = i5 << 3;
                        m9114a(z2, function0, modifier2, j15, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i117 | (458752 & i118) | (i118 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM23563a = j15;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f11 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11), C1840Dp.m23553h(f11));
                        }
                        long j16 = jM23563a;
                        if (i10 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        int i119 = i5 & 8190;
                        int i1110 = i5 << 3;
                        m9114a(z2, function0, modifier2, j16, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i119 | (458752 & i1110) | (i1110 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM23563a = j16;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final long j17 = jM23563a;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9117b(Composer composer2, int i1111) {
                                AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j17, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9117b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                popupProperties2 = popupProperties;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f12 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f12), C1840Dp.m23553h(f12));
                    }
                    long j18 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i1111 = i5 & 8190;
                    int i1112 = i5 << 3;
                    m9114a(z2, function0, modifier2, j18, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i1111 | (458752 & i1112) | (i1112 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j18;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f13 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f13), C1840Dp.m23553h(f13));
                    }
                    long j19 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i1113 = i5 & 8190;
                    int i1114 = i5 << 3;
                    m9114a(z2, function0, modifier2, j19, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i1113 | (458752 & i1114) | (i1114 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j19;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j110 = jM23563a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9117b(Composer composer2, int i1115) {
                            AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j110, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9117b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            jM23563a = j3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f14 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f14), C1840Dp.m23553h(f14));
                    }
                    long j111 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i1115 = i5 & 8190;
                    int i1116 = i5 << 3;
                    m9114a(z2, function0, modifier2, j111, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i1115 | (458752 & i1116) | (i1116 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j111;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f15 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f15), C1840Dp.m23553h(f15));
                    }
                    long j112 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i1117 = i5 & 8190;
                    int i1118 = i5 << 3;
                    m9114a(z2, function0, modifier2, j112, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i1117 | (458752 & i1118) | (i1118 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j112;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j113 = jM23563a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9117b(Composer composer2, int i1119) {
                            AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j113, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9117b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            popupProperties2 = popupProperties;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f16 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f16), C1840Dp.m23553h(f16));
                }
                long j114 = jM23563a;
                if (i10 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                int i1119 = i5 & 8190;
                int i11110 = i5 << 3;
                m9114a(z2, function0, modifier2, j114, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i1119 | (458752 & i11110) | (i11110 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM23563a = j114;
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f17 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f17), C1840Dp.m23553h(f17));
                }
                long j115 = jM23563a;
                if (i10 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                int i11111 = i5 & 8190;
                int i11112 = i5 << 3;
                m9114a(z2, function0, modifier2, j115, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i11111 | (458752 & i11112) | (i11112 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM23563a = j115;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j116 = jM23563a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9117b(Composer composer2, int i11113) {
                        AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j116, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9117b((Composer) obj, ((Number) obj2).intValue());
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
                    jM23563a = j3;
                    if (composerMo14944y.mo14941v(jM23563a)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        popupProperties2 = popupProperties;
                        if (composerMo14944y.mo14935p(popupProperties2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f18 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f18), C1840Dp.m23553h(f18));
                        }
                        long j117 = jM23563a;
                        if (i10 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        int i11113 = i5 & 8190;
                        int i11114 = i5 << 3;
                        m9114a(z2, function0, modifier2, j117, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i11113 | (458752 & i11114) | (i11114 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM23563a = j117;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f19 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f19), C1840Dp.m23553h(f19));
                        }
                        long j118 = jM23563a;
                        if (i10 != 0) {
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        int i11115 = i5 & 8190;
                        int i11116 = i5 << 3;
                        m9114a(z2, function0, modifier2, j118, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i11115 | (458752 & i11116) | (i11116 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM23563a = j118;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final long j119 = jM23563a;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9117b(Composer composer2, int i11117) {
                                AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j119, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9117b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                popupProperties2 = popupProperties;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f110 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f110), C1840Dp.m23553h(f110));
                    }
                    long j1110 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i11117 = i5 & 8190;
                    int i11118 = i5 << 3;
                    m9114a(z2, function0, modifier2, j1110, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i11117 | (458752 & i11118) | (i11118 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j1110;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f111 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111), C1840Dp.m23553h(f111));
                    }
                    long j1111 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i11119 = i5 & 8190;
                    int i111110 = i5 << 3;
                    m9114a(z2, function0, modifier2, j1111, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i11119 | (458752 & i111110) | (i111110 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j1111;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j1112 = jM23563a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9117b(Composer composer2, int i111111) {
                            AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j1112, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9117b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            jM23563a = j3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f112 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f112), C1840Dp.m23553h(f112));
                    }
                    long j1113 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i111111 = i5 & 8190;
                    int i111112 = i5 << 3;
                    m9114a(z2, function0, modifier2, j1113, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i111111 | (458752 & i111112) | (i111112 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j1113;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f113 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f113), C1840Dp.m23553h(f113));
                    }
                    long j1114 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i111113 = i5 & 8190;
                    int i111114 = i5 << 3;
                    m9114a(z2, function0, modifier2, j1114, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i111113 | (458752 & i111114) | (i111114 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j1114;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j1115 = jM23563a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9117b(Composer composer2, int i111115) {
                            AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j1115, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9117b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            popupProperties2 = popupProperties;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f114 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f114), C1840Dp.m23553h(f114));
                }
                long j1116 = jM23563a;
                if (i10 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                int i111115 = i5 & 8190;
                int i111116 = i5 << 3;
                m9114a(z2, function0, modifier2, j1116, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i111115 | (458752 & i111116) | (i111116 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM23563a = j1116;
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f115 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f115), C1840Dp.m23553h(f115));
                }
                long j1117 = jM23563a;
                if (i10 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                int i111117 = i5 & 8190;
                int i111118 = i5 << 3;
                m9114a(z2, function0, modifier2, j1117, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i111117 | (458752 & i111118) | (i111118 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM23563a = j1117;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j1118 = jM23563a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9117b(Composer composer2, int i111119) {
                        AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j1118, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9117b((Composer) obj, ((Number) obj2).intValue());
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
                jM23563a = j3;
                if (composerMo14944y.mo14941v(jM23563a)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f116 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f116), C1840Dp.m23553h(f116));
                    }
                    long j1119 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i111119 = i5 & 8190;
                    int i1111110 = i5 << 3;
                    m9114a(z2, function0, modifier2, j1119, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i111119 | (458752 & i1111110) | (i1111110 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j1119;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f117 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f117), C1840Dp.m23553h(f117));
                    }
                    long j11110 = jM23563a;
                    if (i10 != 0) {
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    int i1111111 = i5 & 8190;
                    int i1111112 = i5 << 3;
                    m9114a(z2, function0, modifier2, j11110, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i1111111 | (458752 & i1111112) | (i1111112 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM23563a = j11110;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j11111 = jM23563a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9117b(Composer composer2, int i1111113) {
                            AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j11111, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9117b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            popupProperties2 = popupProperties;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f118 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f118), C1840Dp.m23553h(f118));
                }
                long j11112 = jM23563a;
                if (i10 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                int i1111113 = i5 & 8190;
                int i1111114 = i5 << 3;
                m9114a(z2, function0, modifier2, j11112, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i1111113 | (458752 & i1111114) | (i1111114 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM23563a = j11112;
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f119 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f119), C1840Dp.m23553h(f119));
                }
                long j11113 = jM23563a;
                if (i10 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                int i1111115 = i5 & 8190;
                int i1111116 = i5 << 3;
                m9114a(z2, function0, modifier2, j11113, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i1111115 | (458752 & i1111116) | (i1111116 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM23563a = j11113;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j11114 = jM23563a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9117b(Composer composer2, int i1111117) {
                        AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j11114, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9117b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        jM23563a = j3;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                popupProperties2 = popupProperties;
                if (composerMo14944y.mo14935p(popupProperties2)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f1110 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1110), C1840Dp.m23553h(f1110));
                }
                long j11115 = jM23563a;
                if (i10 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                int i1111117 = i5 & 8190;
                int i1111118 = i5 << 3;
                m9114a(z2, function0, modifier2, j11115, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i1111117 | (458752 & i1111118) | (i1111118 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM23563a = j11115;
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f1111 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1111), C1840Dp.m23553h(f1111));
                }
                long j11116 = jM23563a;
                if (i10 != 0) {
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                int i1111119 = i5 & 8190;
                int i11111110 = i5 << 3;
                m9114a(z2, function0, modifier2, j11116, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i1111119 | (458752 & i11111110) | (i11111110 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM23563a = j11116;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j11117 = jM23563a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9117b(Composer composer2, int i11111111) {
                        AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j11117, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9117b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        popupProperties2 = popupProperties;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i5 |= i12;
        }
        if ((74899 & i5) == 74898) {
            if (i6 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i8 != 0) {
                float f1112 = 0;
                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1112), C1840Dp.m23553h(f1112));
            }
            long j11118 = jM23563a;
            if (i10 != 0) {
                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
            } else {
                popupProperties3 = popupProperties2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
            }
            int i11111111 = i5 & 8190;
            int i11111112 = i5 << 3;
            m9114a(z2, function0, modifier2, j11118, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i11111111 | (458752 & i11111112) | (i11111112 & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            popupProperties4 = popupProperties3;
            jM23563a = j11118;
        } else {
            if (i6 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i8 != 0) {
                float f1113 = 0;
                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1113), C1840Dp.m23553h(f1113));
            }
            long j11119 = jM23563a;
            if (i10 != 0) {
                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
            } else {
                popupProperties3 = popupProperties2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-840283139, i5, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:54)");
            }
            int i11111113 = i5 & 8190;
            int i11111114 = i5 << 3;
            m9114a(z2, function0, modifier2, j11119, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, function3, composerMo14944y, i11111113 | (458752 & i11111114) | (i11111114 & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            popupProperties4 = popupProperties3;
            jM23563a = j11119;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final long j111110 = jM23563a;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9117b(Composer composer2, int i11111115) {
                    AndroidMenu_androidKt.m9115b(z2, function0, modifier3, j111110, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9117b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00df  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m9116c(final Function0 function0, Modifier modifier, boolean z2, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        PaddingValues paddingValues2;
        int i9;
        int i10;
        MutableInteractionSource mutableInteractionSource2;
        int i11;
        int i12;
        Modifier modifier3;
        boolean z4;
        PaddingValues paddingValuesM9765a;
        MutableInteractionSource mutableInteractionSource3;
        final boolean z5;
        final MutableInteractionSource mutableInteractionSource4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1988562892);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i13 = i4 & 2;
        if (i13 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        paddingValues2 = paddingValues;
                        if (composerMo14944y.mo14935p(paddingValues2)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            mutableInteractionSource2 = mutableInteractionSource;
                            if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        if ((i4 & 32) != 0) {
                            i5 |= 196608;
                        } else if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i12 = 131072;
                            } else {
                                i12 = 65536;
                            }
                            i5 |= i12;
                        }
                        if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if (i8 != 0) {
                                paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                            } else {
                                paddingValuesM9765a = paddingValues2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                            }
                            MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z4;
                            paddingValues2 = paddingValuesM9765a;
                            mutableInteractionSource4 = mutableInteractionSource3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier2;
                            z5 = z3;
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier3;
                            final PaddingValues paddingValues3 = paddingValues2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9121b(Composer composer2, int i14) {
                                    AndroidMenu_androidKt.m9116c(function0, modifier4, z5, paddingValues3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9121b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    mutableInteractionSource2 = mutableInteractionSource;
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                        }
                        MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        paddingValues2 = paddingValuesM9765a;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                        }
                        MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        paddingValues2 = paddingValuesM9765a;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier3;
                        final PaddingValues paddingValues4 = paddingValues2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9121b(Composer composer2, int i14) {
                                AndroidMenu_androidKt.m9116c(function0, modifier5, z5, paddingValues4, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9121b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                paddingValues2 = paddingValues;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                        }
                        MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        paddingValues2 = paddingValuesM9765a;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                        }
                        MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        paddingValues2 = paddingValuesM9765a;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier3;
                        final PaddingValues paddingValues5 = paddingValues2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9121b(Composer composer2, int i14) {
                                AndroidMenu_androidKt.m9116c(function0, modifier6, z5, paddingValues5, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9121b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier3;
                    final PaddingValues paddingValues6 = paddingValues2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9121b(Composer composer2, int i14) {
                            AndroidMenu_androidKt.m9116c(function0, modifier7, z5, paddingValues6, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9121b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                        }
                        MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        paddingValues2 = paddingValuesM9765a;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                        }
                        MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        paddingValues2 = paddingValuesM9765a;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier3;
                        final PaddingValues paddingValues7 = paddingValues2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9121b(Composer composer2, int i14) {
                                AndroidMenu_androidKt.m9116c(function0, modifier8, z5, paddingValues7, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9121b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier3;
                    final PaddingValues paddingValues8 = paddingValues2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9121b(Composer composer2, int i14) {
                            AndroidMenu_androidKt.m9116c(function0, modifier9, z5, paddingValues8, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9121b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            paddingValues2 = paddingValues;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier3;
                    final PaddingValues paddingValues9 = paddingValues2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9121b(Composer composer2, int i14) {
                            AndroidMenu_androidKt.m9116c(function0, modifier10, z5, paddingValues9, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9121b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                }
                MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                paddingValues2 = paddingValuesM9765a;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                }
                MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                paddingValues2 = paddingValuesM9765a;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier11 = modifier3;
                final PaddingValues paddingValues10 = paddingValues2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9121b(Composer composer2, int i14) {
                        AndroidMenu_androidKt.m9116c(function0, modifier11, z5, paddingValues10, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9121b((Composer) obj, ((Number) obj2).intValue());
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
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                        }
                        MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        paddingValues2 = paddingValuesM9765a;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                        }
                        MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        paddingValues2 = paddingValuesM9765a;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier3;
                        final PaddingValues paddingValues11 = paddingValues2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9121b(Composer composer2, int i14) {
                                AndroidMenu_androidKt.m9116c(function0, modifier12, z5, paddingValues11, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9121b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier3;
                    final PaddingValues paddingValues12 = paddingValues2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9121b(Composer composer2, int i14) {
                            AndroidMenu_androidKt.m9116c(function0, modifier13, z5, paddingValues12, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9121b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            paddingValues2 = paddingValues;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier3;
                    final PaddingValues paddingValues13 = paddingValues2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9121b(Composer composer2, int i14) {
                            AndroidMenu_androidKt.m9116c(function0, modifier14, z5, paddingValues13, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9121b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                }
                MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                paddingValues2 = paddingValuesM9765a;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                }
                MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                paddingValues2 = paddingValuesM9765a;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier15 = modifier3;
                final PaddingValues paddingValues14 = paddingValues2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9121b(Composer composer2, int i14) {
                        AndroidMenu_androidKt.m9116c(function0, modifier15, z5, paddingValues14, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9121b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                paddingValues2 = paddingValues;
                if (composerMo14944y.mo14935p(paddingValues2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                    }
                    MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    paddingValues2 = paddingValuesM9765a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier3;
                    final PaddingValues paddingValues15 = paddingValues2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9121b(Composer composer2, int i14) {
                            AndroidMenu_androidKt.m9116c(function0, modifier16, z5, paddingValues15, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9121b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                }
                MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                paddingValues2 = paddingValuesM9765a;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                }
                MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                paddingValues2 = paddingValuesM9765a;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier3;
                final PaddingValues paddingValues16 = paddingValues2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9121b(Composer composer2, int i14) {
                        AndroidMenu_androidKt.m9116c(function0, modifier17, z5, paddingValues16, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9121b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        paddingValues2 = paddingValues;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                }
                MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                paddingValues2 = paddingValuesM9765a;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
                }
                MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                paddingValues2 = paddingValuesM9765a;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier3;
                final PaddingValues paddingValues17 = paddingValues2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9121b(Composer composer2, int i14) {
                        AndroidMenu_androidKt.m9116c(function0, modifier18, z5, paddingValues17, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9121b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i5 |= i12;
        }
        if ((74899 & i5) == 74898) {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i8 != 0) {
                paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
            } else {
                paddingValuesM9765a = paddingValues2;
            }
            if (i10 != 0) {
                mutableInteractionSource3 = null;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
            }
            MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z5 = z4;
            paddingValues2 = paddingValuesM9765a;
            mutableInteractionSource4 = mutableInteractionSource3;
        } else {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i8 != 0) {
                paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
            } else {
                paddingValuesM9765a = paddingValues2;
            }
            if (i10 != 0) {
                mutableInteractionSource3 = null;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1988562892, i5, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:174)");
            }
            MenuKt.m9769d(function0, modifier3, z4, paddingValuesM9765a, mutableInteractionSource3, function3, composerMo14944y, 524286 & i5, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z5 = z4;
            paddingValues2 = paddingValuesM9765a;
            mutableInteractionSource4 = mutableInteractionSource3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier19 = modifier3;
            final PaddingValues paddingValues18 = paddingValues2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9121b(Composer composer2, int i14) {
                    AndroidMenu_androidKt.m9116c(function0, modifier19, z5, paddingValues18, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9121b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
