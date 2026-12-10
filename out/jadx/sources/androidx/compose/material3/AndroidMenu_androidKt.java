package androidx.compose.material3;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.DropdownMenuPositionProvider;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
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
import com.google.android.gms.drive.DriveFile;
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
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a¢\u0001\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001an\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001ad\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0092\u0001\u0010,\u001a\u00020\u00032\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010#\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010$\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00182\b\b\u0002\u0010%\u001a\u00020\u00002\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*H\u0007¢\u0006\u0004\b,\u0010-\"\u001a\u00101\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010.\u001a\u0004\b/\u00100\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00062"}, m150671d2 = {"", MRAIDCommunicatorUtil.STATES_EXPANDED, "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/DpOffset;", "offset", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Landroidx/compose/ui/window/PopupProperties;", "properties", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "containerColor", "Landroidx/compose/ui/unit/Dp;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/BorderStroke;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "c", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "a", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "Landroidx/compose/material3/MenuItemColors;", "colors", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/window/PopupProperties;", "getDefaultMenuProperties", "()Landroidx/compose/ui/window/PopupProperties;", "DefaultMenuProperties", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidMenu_androidKt {

    /* JADX INFO: renamed from: a */
    private static final PopupProperties f15858a = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* JADX WARN: Code duplicated, block: B:101:0x0124  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144  */
    /* JADX WARN: Code duplicated, block: B:107:0x0198  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fd A[PHI: r3 r6 r8 r10
      0x00fd: PHI (r3v23 int) = (r3v18 int), (r3v17 int), (r3v25 int) binds: [B:100:0x0122, B:89:0x00fa, B:90:0x00fc] A[DONT_GENERATE, DONT_INLINE]
      0x00fd: PHI (r6v7 androidx.compose.ui.Modifier) = (r6v3 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier) binds: [B:100:0x0122, B:89:0x00fa, B:90:0x00fc] A[DONT_GENERATE, DONT_INLINE]
      0x00fd: PHI (r8v10 androidx.compose.foundation.ScrollState) = 
      (r8v8 androidx.compose.foundation.ScrollState)
      (r8v7 androidx.compose.foundation.ScrollState)
      (r8v7 androidx.compose.foundation.ScrollState)
     binds: [B:100:0x0122, B:89:0x00fa, B:90:0x00fc] A[DONT_GENERATE, DONT_INLINE]
      0x00fd: PHI (r10v14 long) = (r10v2 long), (r10v1 long), (r10v1 long) binds: [B:100:0x0122, B:89:0x00fa, B:90:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0104  */
    /* JADX WARN: Code duplicated, block: B:96:0x010a  */
    /* JADX WARN: Code duplicated, block: B:99:0x011b  */
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m10762a(final boolean z2, final Function0 function0, Modifier modifier, long j3, ScrollState scrollState, PopupProperties popupProperties, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        long jM23563a;
        int i9;
        ScrollState scrollStateM4209c;
        int i10;
        PopupProperties popupProperties2;
        int i11;
        int i12;
        int i13;
        PopupProperties popupProperties3;
        ScrollState scrollState2;
        long j4;
        final Modifier modifier3;
        final ScrollState scrollState3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i14;
        Composer composerMo14944y = composer.mo14944y(-1137929566);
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
                    i5 |= 3072;
                    jM23563a = j3;
                } else {
                    jM23563a = j3;
                    if ((i3 & 3072) == 0) {
                        if (composerMo14944y.mo14941v(jM23563a)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        scrollStateM4209c = scrollState;
                        if (composerMo14944y.mo14935p(scrollStateM4209c)) {
                            i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i14;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    i14 = Segment.SIZE;
                    i5 |= i14;
                } else {
                    scrollStateM4209c = scrollState;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        popupProperties2 = popupProperties;
                        if (composerMo14944y.mo14935p(popupProperties2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599187 & i5) == 599186 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                float f3 = 0;
                                jM23563a = DpKt.m23563a(C1840Dp.m23553h(f3), C1840Dp.m23553h(f3));
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            }
                            if (i10 != 0) {
                                i13 = i5;
                                popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                                scrollState2 = scrollStateM4209c;
                                j4 = jM23563a;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                            }
                            MenuDefaults menuDefaults = MenuDefaults.f18435a;
                            m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults.m12034e(composerMo14944y, 6), menuDefaults.m12030a(composerMo14944y, 6), menuDefaults.m12035f(), menuDefaults.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            popupProperties2 = popupProperties3;
                            modifier3 = modifier2;
                            scrollState3 = scrollState2;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                        }
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                        }
                        MenuDefaults menuDefaults2 = MenuDefaults.f18435a;
                        m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults2.m12034e(composerMo14944y, 6), menuDefaults2.m12030a(composerMo14944y, 6), menuDefaults2.m12035f(), menuDefaults2.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        popupProperties2 = popupProperties3;
                        modifier3 = modifier2;
                        scrollState3 = scrollState2;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier2;
                        scrollState3 = scrollStateM4209c;
                        j4 = jM23563a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final long j5 = j4;
                        final PopupProperties popupProperties4 = popupProperties2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10768b(Composer composer2, int i15) {
                                AndroidMenu_androidKt.m10762a(z2, function0, modifier3, j5, scrollState3, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10768b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                popupProperties2 = popupProperties;
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f4 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f4), C1840Dp.m23553h(f4));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f5 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f5), C1840Dp.m23553h(f5));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                    }
                    MenuDefaults menuDefaults3 = MenuDefaults.f18435a;
                    m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults3.m12034e(composerMo14944y, 6), menuDefaults3.m12030a(composerMo14944y, 6), menuDefaults3.m12035f(), menuDefaults3.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    popupProperties2 = popupProperties3;
                    modifier3 = modifier2;
                    scrollState3 = scrollState2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f6 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f6), C1840Dp.m23553h(f6));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f7 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f7), C1840Dp.m23553h(f7));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                    }
                    MenuDefaults menuDefaults4 = MenuDefaults.f18435a;
                    m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults4.m12034e(composerMo14944y, 6), menuDefaults4.m12030a(composerMo14944y, 6), menuDefaults4.m12035f(), menuDefaults4.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    popupProperties2 = popupProperties3;
                    modifier3 = modifier2;
                    scrollState3 = scrollState2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j6 = j4;
                    final PopupProperties popupProperties5 = popupProperties2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10768b(Composer composer2, int i15) {
                            AndroidMenu_androidKt.m10762a(z2, function0, modifier3, j6, scrollState3, popupProperties5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10768b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            modifier2 = modifier;
            i8 = i4 & 8;
            if (i8 != 0) {
                i5 |= 3072;
                jM23563a = j3;
            } else {
                jM23563a = j3;
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14941v(jM23563a)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    scrollStateM4209c = scrollState;
                    if (composerMo14944y.mo14935p(scrollStateM4209c)) {
                        i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i14;
                } else {
                    scrollStateM4209c = scrollState;
                }
                i14 = Segment.SIZE;
                i5 |= i14;
            } else {
                scrollStateM4209c = scrollState;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f8 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f8), C1840Dp.m23553h(f8));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f9 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f9), C1840Dp.m23553h(f9));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                    }
                    MenuDefaults menuDefaults5 = MenuDefaults.f18435a;
                    m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults5.m12034e(composerMo14944y, 6), menuDefaults5.m12030a(composerMo14944y, 6), menuDefaults5.m12035f(), menuDefaults5.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    popupProperties2 = popupProperties3;
                    modifier3 = modifier2;
                    scrollState3 = scrollState2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f10 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f10), C1840Dp.m23553h(f10));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f11 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11), C1840Dp.m23553h(f11));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                    }
                    MenuDefaults menuDefaults6 = MenuDefaults.f18435a;
                    m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults6.m12034e(composerMo14944y, 6), menuDefaults6.m12030a(composerMo14944y, 6), menuDefaults6.m12035f(), menuDefaults6.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    popupProperties2 = popupProperties3;
                    modifier3 = modifier2;
                    scrollState3 = scrollState2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j7 = j4;
                    final PopupProperties popupProperties6 = popupProperties2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10768b(Composer composer2, int i15) {
                            AndroidMenu_androidKt.m10762a(z2, function0, modifier3, j7, scrollState3, popupProperties6, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10768b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            popupProperties2 = popupProperties;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f12 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f12), C1840Dp.m23553h(f12));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f13 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f13), C1840Dp.m23553h(f13));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                }
                MenuDefaults menuDefaults7 = MenuDefaults.f18435a;
                m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults7.m12034e(composerMo14944y, 6), menuDefaults7.m12030a(composerMo14944y, 6), menuDefaults7.m12035f(), menuDefaults7.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                popupProperties2 = popupProperties3;
                modifier3 = modifier2;
                scrollState3 = scrollState2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f14 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f14), C1840Dp.m23553h(f14));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f15 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f15), C1840Dp.m23553h(f15));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                }
                MenuDefaults menuDefaults8 = MenuDefaults.f18435a;
                m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults8.m12034e(composerMo14944y, 6), menuDefaults8.m12030a(composerMo14944y, 6), menuDefaults8.m12035f(), menuDefaults8.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                popupProperties2 = popupProperties3;
                modifier3 = modifier2;
                scrollState3 = scrollState2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j8 = j4;
                final PopupProperties popupProperties7 = popupProperties2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10768b(Composer composer2, int i15) {
                        AndroidMenu_androidKt.m10762a(z2, function0, modifier3, j8, scrollState3, popupProperties7, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10768b((Composer) obj, ((Number) obj2).intValue());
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
                i5 |= 3072;
                jM23563a = j3;
            } else {
                jM23563a = j3;
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14941v(jM23563a)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    scrollStateM4209c = scrollState;
                    if (composerMo14944y.mo14935p(scrollStateM4209c)) {
                        i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i14;
                } else {
                    scrollStateM4209c = scrollState;
                }
                i14 = Segment.SIZE;
                i5 |= i14;
            } else {
                scrollStateM4209c = scrollState;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f16 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f16), C1840Dp.m23553h(f16));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f17 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f17), C1840Dp.m23553h(f17));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                    }
                    MenuDefaults menuDefaults9 = MenuDefaults.f18435a;
                    m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults9.m12034e(composerMo14944y, 6), menuDefaults9.m12030a(composerMo14944y, 6), menuDefaults9.m12035f(), menuDefaults9.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    popupProperties2 = popupProperties3;
                    modifier3 = modifier2;
                    scrollState3 = scrollState2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f18 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f18), C1840Dp.m23553h(f18));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i8 != 0) {
                            float f19 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f19), C1840Dp.m23553h(f19));
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        }
                        if (i10 != 0) {
                            i13 = i5;
                            popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                        } else {
                            i13 = i5;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM23563a;
                            popupProperties3 = popupProperties2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                    }
                    MenuDefaults menuDefaults10 = MenuDefaults.f18435a;
                    m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults10.m12034e(composerMo14944y, 6), menuDefaults10.m12030a(composerMo14944y, 6), menuDefaults10.m12035f(), menuDefaults10.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    popupProperties2 = popupProperties3;
                    modifier3 = modifier2;
                    scrollState3 = scrollState2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j9 = j4;
                    final PopupProperties popupProperties8 = popupProperties2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10768b(Composer composer2, int i15) {
                            AndroidMenu_androidKt.m10762a(z2, function0, modifier3, j9, scrollState3, popupProperties8, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10768b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            popupProperties2 = popupProperties;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f110 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f110), C1840Dp.m23553h(f110));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f111 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f111), C1840Dp.m23553h(f111));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                }
                MenuDefaults menuDefaults11 = MenuDefaults.f18435a;
                m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults11.m12034e(composerMo14944y, 6), menuDefaults11.m12030a(composerMo14944y, 6), menuDefaults11.m12035f(), menuDefaults11.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                popupProperties2 = popupProperties3;
                modifier3 = modifier2;
                scrollState3 = scrollState2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f112 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f112), C1840Dp.m23553h(f112));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f113 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f113), C1840Dp.m23553h(f113));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                }
                MenuDefaults menuDefaults12 = MenuDefaults.f18435a;
                m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults12.m12034e(composerMo14944y, 6), menuDefaults12.m12030a(composerMo14944y, 6), menuDefaults12.m12035f(), menuDefaults12.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                popupProperties2 = popupProperties3;
                modifier3 = modifier2;
                scrollState3 = scrollState2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j10 = j4;
                final PopupProperties popupProperties9 = popupProperties2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10768b(Composer composer2, int i15) {
                        AndroidMenu_androidKt.m10762a(z2, function0, modifier3, j10, scrollState3, popupProperties9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10768b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i8 = i4 & 8;
        if (i8 != 0) {
            i5 |= 3072;
            jM23563a = j3;
        } else {
            jM23563a = j3;
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14941v(jM23563a)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                scrollStateM4209c = scrollState;
                if (composerMo14944y.mo14935p(scrollStateM4209c)) {
                    i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i14;
            } else {
                scrollStateM4209c = scrollState;
            }
            i14 = Segment.SIZE;
            i5 |= i14;
        } else {
            scrollStateM4209c = scrollState;
        }
        i10 = i4 & 32;
        if (i10 != 0) {
            if ((196608 & i3) == 0) {
                popupProperties2 = popupProperties;
                if (composerMo14944y.mo14935p(popupProperties2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f114 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f114), C1840Dp.m23553h(f114));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f115 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f115), C1840Dp.m23553h(f115));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                }
                MenuDefaults menuDefaults13 = MenuDefaults.f18435a;
                m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults13.m12034e(composerMo14944y, 6), menuDefaults13.m12030a(composerMo14944y, 6), menuDefaults13.m12035f(), menuDefaults13.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                popupProperties2 = popupProperties3;
                modifier3 = modifier2;
                scrollState3 = scrollState2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f116 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f116), C1840Dp.m23553h(f116));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i8 != 0) {
                        float f117 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f117), C1840Dp.m23553h(f117));
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    }
                    if (i10 != 0) {
                        i13 = i5;
                        popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                    } else {
                        i13 = i5;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM23563a;
                        popupProperties3 = popupProperties2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                }
                MenuDefaults menuDefaults14 = MenuDefaults.f18435a;
                m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults14.m12034e(composerMo14944y, 6), menuDefaults14.m12030a(composerMo14944y, 6), menuDefaults14.m12035f(), menuDefaults14.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                popupProperties2 = popupProperties3;
                modifier3 = modifier2;
                scrollState3 = scrollState2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j11 = j4;
                final PopupProperties popupProperties10 = popupProperties2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10768b(Composer composer2, int i15) {
                        AndroidMenu_androidKt.m10762a(z2, function0, modifier3, j11, scrollState3, popupProperties10, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10768b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        popupProperties2 = popupProperties;
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i12 = 524288;
            }
            i5 |= i12;
        }
        if ((599187 & i5) == 599186) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f118 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f118), C1840Dp.m23553h(f118));
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                }
                if (i10 != 0) {
                    i13 = i5;
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                } else {
                    i13 = i5;
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    popupProperties3 = popupProperties2;
                }
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f119 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f119), C1840Dp.m23553h(f119));
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                }
                if (i10 != 0) {
                    i13 = i5;
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                } else {
                    i13 = i5;
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    popupProperties3 = popupProperties2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
            }
            MenuDefaults menuDefaults15 = MenuDefaults.f18435a;
            m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults15.m12034e(composerMo14944y, 6), menuDefaults15.m12030a(composerMo14944y, 6), menuDefaults15.m12035f(), menuDefaults15.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            popupProperties2 = popupProperties3;
            modifier3 = modifier2;
            scrollState3 = scrollState2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f1110 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1110), C1840Dp.m23553h(f1110));
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                }
                if (i10 != 0) {
                    i13 = i5;
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                } else {
                    i13 = i5;
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    popupProperties3 = popupProperties2;
                }
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i8 != 0) {
                    float f1111 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1111), C1840Dp.m23553h(f1111));
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                }
                if (i10 != 0) {
                    i13 = i5;
                    popupProperties3 = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                } else {
                    i13 = i5;
                    scrollState2 = scrollStateM4209c;
                    j4 = jM23563a;
                    popupProperties3 = popupProperties2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1137929566, i13, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
            }
            MenuDefaults menuDefaults16 = MenuDefaults.f18435a;
            m10764c(z2, function0, modifier2, j4, scrollState2, popupProperties3, menuDefaults16.m12034e(composerMo14944y, 6), menuDefaults16.m12030a(composerMo14944y, 6), menuDefaults16.m12035f(), menuDefaults16.m12033d(), null, function3, composerMo14944y, (i13 & 14) | 905969664 | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13), ((i13 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            popupProperties2 = popupProperties3;
            modifier3 = modifier2;
            scrollState3 = scrollState2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final long j12 = j4;
            final PopupProperties popupProperties11 = popupProperties2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10768b(Composer composer2, int i15) {
                    AndroidMenu_androidKt.m10762a(z2, function0, modifier3, j12, scrollState3, popupProperties11, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10768b((Composer) obj, ((Number) obj2).intValue());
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
    /* JADX WARN: Code duplicated, block: B:87:0x0135  */
    /* JADX WARN: Code duplicated, block: B:91:0x0142  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m10763b(final boolean z2, final Function0 function0, Modifier modifier, long j3, PopupProperties popupProperties, final Function3 function3, Composer composer, final int i3, final int i4) {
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
        Composer composerMo14944y = composer.mo14944y(354826666);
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
                                ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                            }
                            m10764c(z2, function0, modifier2, j4, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10769b(Composer composer2, int i13) {
                                    AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j5, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10769b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                        }
                        m10764c(z2, function0, modifier2, j6, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                            ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                        }
                        m10764c(z2, function0, modifier2, j7, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10769b(Composer composer2, int i13) {
                                AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j8, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10769b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                        }
                        m10764c(z2, function0, modifier2, j9, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                            ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                        }
                        m10764c(z2, function0, modifier2, j10, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10769b(Composer composer2, int i13) {
                                AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j11, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10769b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j12, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j13, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10769b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j14, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10769b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                        }
                        m10764c(z2, function0, modifier2, j15, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                            ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                        }
                        m10764c(z2, function0, modifier2, j16, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10769b(Composer composer2, int i13) {
                                AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j17, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10769b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j18, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j19, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10769b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j110, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10769b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j111, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j112, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10769b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j113, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10769b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                }
                m10764c(z2, function0, modifier2, j114, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                    ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                }
                m10764c(z2, function0, modifier2, j115, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10769b(Composer composer2, int i13) {
                        AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j116, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10769b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                        }
                        m10764c(z2, function0, modifier2, j117, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                            ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                        }
                        m10764c(z2, function0, modifier2, j118, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10769b(Composer composer2, int i13) {
                                AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j119, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10769b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j1110, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j1111, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10769b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j1112, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10769b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j1113, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j1114, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10769b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j1115, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10769b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                }
                m10764c(z2, function0, modifier2, j1116, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                    ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                }
                m10764c(z2, function0, modifier2, j1117, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10769b(Composer composer2, int i13) {
                        AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j1118, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10769b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j1119, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                        ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                    }
                    m10764c(z2, function0, modifier2, j11110, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10769b(Composer composer2, int i13) {
                            AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j11111, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10769b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                }
                m10764c(z2, function0, modifier2, j11112, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                    ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                }
                m10764c(z2, function0, modifier2, j11113, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10769b(Composer composer2, int i13) {
                        AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j11114, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10769b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                }
                m10764c(z2, function0, modifier2, j11115, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                    ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                }
                m10764c(z2, function0, modifier2, j11116, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10769b(Composer composer2, int i13) {
                        AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j11117, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10769b((Composer) obj, ((Number) obj2).intValue());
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
                ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
            }
            m10764c(z2, function0, modifier2, j11118, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
                ComposerKt.m15078S(354826666, i5, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
            }
            m10764c(z2, function0, modifier2, j11119, ScrollKt.m4209c(0, composerMo14944y, 0, 1), popupProperties3, null, 0L, 0.0f, 0.0f, null, function3, composerMo14944y, (i5 & 8190) | ((i5 << 3) & 458752), (i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 1984);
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
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10769b(Composer composer2, int i13) {
                    AndroidMenu_androidKt.m10763b(z2, function0, modifier3, j111110, popupProperties4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10769b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0123  */
    /* JADX WARN: Code duplicated, block: B:104:0x0126  */
    /* JADX WARN: Code duplicated, block: B:108:0x012d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0132  */
    /* JADX WARN: Code duplicated, block: B:111:0x0138  */
    /* JADX WARN: Code duplicated, block: B:113:0x013e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0141  */
    /* JADX WARN: Code duplicated, block: B:116:0x0146  */
    /* JADX WARN: Code duplicated, block: B:119:0x014c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0151  */
    /* JADX WARN: Code duplicated, block: B:123:0x0155  */
    /* JADX WARN: Code duplicated, block: B:125:0x015d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0160  */
    /* JADX WARN: Code duplicated, block: B:128:0x0165  */
    /* JADX WARN: Code duplicated, block: B:131:0x0172  */
    /* JADX WARN: Code duplicated, block: B:137:0x0193  */
    /* JADX WARN: Code duplicated, block: B:139:0x019e  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:161:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:164:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:168:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:171:0x020c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0217  */
    /* JADX WARN: Code duplicated, block: B:174:0x021b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0222  */
    /* JADX WARN: Code duplicated, block: B:177:0x0226  */
    /* JADX WARN: Code duplicated, block: B:178:0x022d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0231  */
    /* JADX WARN: Code duplicated, block: B:182:0x0238  */
    /* JADX WARN: Code duplicated, block: B:185:0x0245  */
    /* JADX WARN: Code duplicated, block: B:188:0x0259  */
    /* JADX WARN: Code duplicated, block: B:191:0x0278  */
    /* JADX WARN: Code duplicated, block: B:195:0x0289  */
    /* JADX WARN: Code duplicated, block: B:197:0x0293  */
    /* JADX WARN: Code duplicated, block: B:198:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:201:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:202:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:205:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:207:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:211:0x0340  */
    /* JADX WARN: Code duplicated, block: B:215:0x0357  */
    /* JADX WARN: Code duplicated, block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x0108  */
    /* JADX WARN: Code duplicated, block: B:98:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x0117  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public static final void m10764c(final boolean z2, final Function0 function0, Modifier modifier, long j3, ScrollState scrollState, PopupProperties popupProperties, Shape shape, long j4, float f3, float f4, BorderStroke borderStroke, final Function3 function3, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        int i9;
        int i10;
        int i11;
        PopupProperties popupProperties2;
        int i12;
        Shape shapeM12034e;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        Modifier modifier3;
        long jM23563a;
        ScrollState scrollStateM4209c;
        PopupProperties popupProperties3;
        long jM12030a;
        float fM12035f;
        float fM12033d;
        BorderStroke borderStroke2;
        float f5;
        float f6;
        long j5;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableTransitionState mutableTransitionState;
        Object objMo14909L2;
        final MutableState mutableState;
        Density density;
        boolean z3;
        boolean zMo14935p;
        Object objMo14909L3;
        final PopupProperties popupProperties4;
        final BorderStroke borderStroke3;
        final Shape shape2;
        final float f7;
        final float f8;
        final long j6;
        final Modifier modifier4;
        final long j7;
        final ScrollState scrollState2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i22;
        int i23;
        Composer composerMo14944y = composer.mo14944y(1431928300);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) == 0) {
            if ((i3 & 48) == 0) {
                i6 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i3 & 384) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 8;
                if (i9 != 0) {
                    i6 |= 3072;
                } else if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14941v(j3)) {
                        i10 = C13781a.f101803n;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                if ((i3 & 24576) != 0) {
                    i6 |= ((i5 & 16) == 0 || !composerMo14944y.mo14935p(scrollState)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i11 = i5 & 32;
                if (i11 != 0) {
                    i6 |= 196608;
                    popupProperties2 = popupProperties;
                } else {
                    popupProperties2 = popupProperties;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(popupProperties2)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i6 |= i12;
                    }
                }
                if ((i3 & 1572864) == 0) {
                    shapeM12034e = shape;
                    if ((i5 & 64) == 0 || !composerMo14944y.mo14935p(shapeM12034e)) {
                        i23 = 524288;
                    } else {
                        i23 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    i6 |= i23;
                } else {
                    shapeM12034e = shape;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i5 & 128) == 0 || !composerMo14944y.mo14941v(j4)) {
                        i22 = 4194304;
                    } else {
                        i22 = 8388608;
                    }
                    i6 |= i22;
                }
                i13 = i5 & 256;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 512;
                if (i15 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 1024;
                if (i17 != 0) {
                    i18 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i4 | i19;
                } else {
                    i18 = i4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i18 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                i21 = i18;
                if ((i6 & 306783379) != 306783378 && (i21 & 19) == 18 && composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14930k();
                    j7 = j3;
                    scrollState2 = scrollState;
                    f8 = f3;
                    modifier4 = modifier2;
                    shape2 = shapeM12034e;
                    popupProperties4 = popupProperties2;
                    j6 = j4;
                    f7 = f4;
                    borderStroke3 = borderStroke;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i9 != 0) {
                            float f9 = 0;
                            jM23563a = DpKt.m23563a(C1840Dp.m23553h(f9), C1840Dp.m23553h(f9));
                        } else {
                            jM23563a = j3;
                        }
                        if ((i5 & 16) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -57345;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if (i11 != 0) {
                            popupProperties3 = f15858a;
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        } else {
                            jM12030a = j4;
                        }
                        if (i13 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i15 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i17 != 0) {
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                        }
                        f5 = fM12033d;
                        f6 = fM12035f;
                        j5 = jM12030a;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 16) != 0) {
                            i6 &= -57345;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            i6 &= -29360129;
                        }
                        scrollStateM4209c = scrollState;
                        j5 = j4;
                        f6 = f3;
                        borderStroke2 = borderStroke;
                        modifier3 = modifier2;
                        popupProperties3 = popupProperties2;
                        jM23563a = j3;
                        i6 = i6;
                        f5 = f4;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1431928300, i6, i21, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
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
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        int i24 = i6;
                        if ((i6 & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zMo14935p = z3 | composerMo14944y.mo14935p(density);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p || objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10770b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10770b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        final Modifier modifier5 = modifier3;
                        final ScrollState scrollState3 = scrollStateM4209c;
                        final Shape shape3 = shapeM12034e;
                        final long j8 = j5;
                        final float f10 = f6;
                        final float f11 = f5;
                        final BorderStroke borderStroke4 = borderStroke2;
                        AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10766b(Composer composer2, int i25) {
                                if ((i25 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2126968933, i25, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                                }
                                MenuKt.m12042a(modifier5, mutableTransitionState, mutableState, scrollState3, shape3, j8, f10, f11, borderStroke4, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10766b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i24 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i24 >> 9) & 896), 0);
                    } else {
                        popupProperties3 = popupProperties3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    popupProperties4 = popupProperties3;
                    borderStroke3 = borderStroke2;
                    shape2 = shapeM12034e;
                    f7 = f5;
                    f8 = f6;
                    j6 = j5;
                    modifier4 = modifier3;
                    j7 = jM23563a;
                    scrollState2 = scrollStateM4209c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10767b(Composer composer2, int i25) {
                            AndroidMenu_androidKt.m10764c(z2, function0, modifier4, j7, scrollState2, popupProperties4, shape2, j6, f8, f7, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10767b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 384;
            modifier2 = modifier;
            i9 = i5 & 8;
            if (i9 != 0) {
                i6 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i10 = C13781a.f101803n;
                } else {
                    i10 = 1024;
                }
                i6 |= i10;
            }
            if ((i3 & 24576) != 0) {
                i6 |= ((i5 & 16) == 0 || !composerMo14944y.mo14935p(scrollState)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
            }
            i11 = i5 & 32;
            if (i11 != 0) {
                i6 |= 196608;
                popupProperties2 = popupProperties;
            } else {
                popupProperties2 = popupProperties;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
            }
            if ((i3 & 1572864) == 0) {
                shapeM12034e = shape;
                if ((i5 & 64) == 0) {
                    i23 = 524288;
                } else {
                    i23 = 524288;
                }
                i6 |= i23;
            } else {
                shapeM12034e = shape;
            }
            if ((i3 & 12582912) != 0) {
                if ((i5 & 128) == 0) {
                    i22 = 4194304;
                } else {
                    i22 = 4194304;
                }
                i6 |= i22;
            }
            i13 = i5 & 256;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            i15 = i5 & 512;
            if (i15 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            i17 = i5 & 1024;
            if (i17 != 0) {
                i18 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14935p(borderStroke)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i4 | i19;
            } else {
                i18 = i4;
            }
            if ((i5 & C13781a.f101803n) != 0) {
                i18 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i18 |= i20;
            }
            i21 = i18;
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        float f12 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f12), C1840Dp.m23553h(f12));
                    } else {
                        jM23563a = j3;
                    }
                    if ((i5 & 16) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -57345;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if (i11 != 0) {
                        popupProperties3 = f15858a;
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    } else {
                        jM12030a = j4;
                    }
                    if (i13 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i15 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i17 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    f5 = fM12033d;
                    f6 = fM12035f;
                    j5 = jM12030a;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        float f13 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f13), C1840Dp.m23553h(f13));
                    } else {
                        jM23563a = j3;
                    }
                    if ((i5 & 16) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -57345;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if (i11 != 0) {
                        popupProperties3 = f15858a;
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    } else {
                        jM12030a = j4;
                    }
                    if (i13 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i15 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i17 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    f5 = fM12033d;
                    f6 = fM12035f;
                    j5 = jM12030a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1431928300, i6, i21, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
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
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int i25 = i6;
                    if ((i6 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14935p = z3 | composerMo14944y.mo14935p(density);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final Modifier modifier6 = modifier3;
                    final ScrollState scrollState4 = scrollStateM4209c;
                    final Shape shape4 = shapeM12034e;
                    final long j9 = j5;
                    final float f14 = f6;
                    final float f15 = f5;
                    final BorderStroke borderStroke5 = borderStroke2;
                    AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10766b(Composer composer2, int i26) {
                            if ((i26 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2126968933, i26, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                            }
                            MenuKt.m12042a(modifier6, mutableTransitionState, mutableState, scrollState4, shape4, j9, f14, f15, borderStroke5, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10766b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i25 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i25 >> 9) & 896), 0);
                } else {
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int i26 = i6;
                    if ((i6 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14935p = z3 | composerMo14944y.mo14935p(density);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final Modifier modifier7 = modifier3;
                    final ScrollState scrollState5 = scrollStateM4209c;
                    final Shape shape5 = shapeM12034e;
                    final long j10 = j5;
                    final float f16 = f6;
                    final float f17 = f5;
                    final BorderStroke borderStroke6 = borderStroke2;
                    AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10766b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2126968933, i27, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                            }
                            MenuKt.m12042a(modifier7, mutableTransitionState, mutableState, scrollState5, shape5, j10, f16, f17, borderStroke6, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10766b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i26 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i26 >> 9) & 896), 0);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                popupProperties4 = popupProperties3;
                borderStroke3 = borderStroke2;
                shape2 = shapeM12034e;
                f7 = f5;
                f8 = f6;
                j6 = j5;
                modifier4 = modifier3;
                j7 = jM23563a;
                scrollState2 = scrollStateM4209c;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        float f18 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f18), C1840Dp.m23553h(f18));
                    } else {
                        jM23563a = j3;
                    }
                    if ((i5 & 16) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -57345;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if (i11 != 0) {
                        popupProperties3 = f15858a;
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    } else {
                        jM12030a = j4;
                    }
                    if (i13 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i15 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i17 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    f5 = fM12033d;
                    f6 = fM12035f;
                    j5 = jM12030a;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        float f19 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f19), C1840Dp.m23553h(f19));
                    } else {
                        jM23563a = j3;
                    }
                    if ((i5 & 16) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -57345;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if (i11 != 0) {
                        popupProperties3 = f15858a;
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    } else {
                        jM12030a = j4;
                    }
                    if (i13 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i15 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i17 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    f5 = fM12033d;
                    f6 = fM12035f;
                    j5 = jM12030a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1431928300, i6, i21, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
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
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int i27 = i6;
                    if ((i6 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14935p = z3 | composerMo14944y.mo14935p(density);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final Modifier modifier8 = modifier3;
                    final ScrollState scrollState6 = scrollStateM4209c;
                    final Shape shape6 = shapeM12034e;
                    final long j11 = j5;
                    final float f110 = f6;
                    final float f111 = f5;
                    final BorderStroke borderStroke7 = borderStroke2;
                    AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10766b(Composer composer2, int i28) {
                            if ((i28 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2126968933, i28, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                            }
                            MenuKt.m12042a(modifier8, mutableTransitionState, mutableState, scrollState6, shape6, j11, f110, f111, borderStroke7, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10766b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i27 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i27 >> 9) & 896), 0);
                } else {
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int i28 = i6;
                    if ((i6 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14935p = z3 | composerMo14944y.mo14935p(density);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final Modifier modifier9 = modifier3;
                    final ScrollState scrollState7 = scrollStateM4209c;
                    final Shape shape7 = shapeM12034e;
                    final long j12 = j5;
                    final float f112 = f6;
                    final float f113 = f5;
                    final BorderStroke borderStroke8 = borderStroke2;
                    AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10766b(Composer composer2, int i29) {
                            if ((i29 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2126968933, i29, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                            }
                            MenuKt.m12042a(modifier9, mutableTransitionState, mutableState, scrollState7, shape7, j12, f112, f113, borderStroke8, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10766b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i28 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i28 >> 9) & 896), 0);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                popupProperties4 = popupProperties3;
                borderStroke3 = borderStroke2;
                shape2 = shapeM12034e;
                f7 = f5;
                f8 = f6;
                j6 = j5;
                modifier4 = modifier3;
                j7 = jM23563a;
                scrollState2 = scrollStateM4209c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10767b(Composer composer2, int i29) {
                        AndroidMenu_androidKt.m10764c(z2, function0, modifier4, j7, scrollState2, popupProperties4, shape2, j6, f8, f7, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10767b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                if (composerMo14944y.mo14935p(modifier2)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            i9 = i5 & 8;
            if (i9 != 0) {
                i6 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i10 = C13781a.f101803n;
                } else {
                    i10 = 1024;
                }
                i6 |= i10;
            }
            if ((i3 & 24576) != 0) {
                i6 |= ((i5 & 16) == 0 || !composerMo14944y.mo14935p(scrollState)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
            }
            i11 = i5 & 32;
            if (i11 != 0) {
                i6 |= 196608;
                popupProperties2 = popupProperties;
            } else {
                popupProperties2 = popupProperties;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
            }
            if ((i3 & 1572864) == 0) {
                shapeM12034e = shape;
                if ((i5 & 64) == 0) {
                    i23 = 524288;
                } else {
                    i23 = 524288;
                }
                i6 |= i23;
            } else {
                shapeM12034e = shape;
            }
            if ((i3 & 12582912) != 0) {
                if ((i5 & 128) == 0) {
                    i22 = 4194304;
                } else {
                    i22 = 4194304;
                }
                i6 |= i22;
            }
            i13 = i5 & 256;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            i15 = i5 & 512;
            if (i15 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            i17 = i5 & 1024;
            if (i17 != 0) {
                i18 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14935p(borderStroke)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i4 | i19;
            } else {
                i18 = i4;
            }
            if ((i5 & C13781a.f101803n) != 0) {
                i18 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i18 |= i20;
            }
            i21 = i18;
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        float f114 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f114), C1840Dp.m23553h(f114));
                    } else {
                        jM23563a = j3;
                    }
                    if ((i5 & 16) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -57345;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if (i11 != 0) {
                        popupProperties3 = f15858a;
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    } else {
                        jM12030a = j4;
                    }
                    if (i13 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i15 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i17 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    f5 = fM12033d;
                    f6 = fM12035f;
                    j5 = jM12030a;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        float f115 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f115), C1840Dp.m23553h(f115));
                    } else {
                        jM23563a = j3;
                    }
                    if ((i5 & 16) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -57345;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if (i11 != 0) {
                        popupProperties3 = f15858a;
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    } else {
                        jM12030a = j4;
                    }
                    if (i13 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i15 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i17 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    f5 = fM12033d;
                    f6 = fM12035f;
                    j5 = jM12030a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1431928300, i6, i21, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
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
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int i29 = i6;
                    if ((i6 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14935p = z3 | composerMo14944y.mo14935p(density);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final Modifier modifier10 = modifier3;
                    final ScrollState scrollState8 = scrollStateM4209c;
                    final Shape shape8 = shapeM12034e;
                    final long j13 = j5;
                    final float f116 = f6;
                    final float f117 = f5;
                    final BorderStroke borderStroke9 = borderStroke2;
                    AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10766b(Composer composer2, int i210) {
                            if ((i210 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2126968933, i210, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                            }
                            MenuKt.m12042a(modifier10, mutableTransitionState, mutableState, scrollState8, shape8, j13, f116, f117, borderStroke9, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10766b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i29 >> 9) & 896), 0);
                } else {
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int i210 = i6;
                    if ((i6 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14935p = z3 | composerMo14944y.mo14935p(density);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final Modifier modifier11 = modifier3;
                    final ScrollState scrollState9 = scrollStateM4209c;
                    final Shape shape9 = shapeM12034e;
                    final long j14 = j5;
                    final float f118 = f6;
                    final float f119 = f5;
                    final BorderStroke borderStroke10 = borderStroke2;
                    AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10766b(Composer composer2, int i211) {
                            if ((i211 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2126968933, i211, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                            }
                            MenuKt.m12042a(modifier11, mutableTransitionState, mutableState, scrollState9, shape9, j14, f118, f119, borderStroke10, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10766b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i210 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i210 >> 9) & 896), 0);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                popupProperties4 = popupProperties3;
                borderStroke3 = borderStroke2;
                shape2 = shapeM12034e;
                f7 = f5;
                f8 = f6;
                j6 = j5;
                modifier4 = modifier3;
                j7 = jM23563a;
                scrollState2 = scrollStateM4209c;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        float f1110 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1110), C1840Dp.m23553h(f1110));
                    } else {
                        jM23563a = j3;
                    }
                    if ((i5 & 16) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -57345;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if (i11 != 0) {
                        popupProperties3 = f15858a;
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    } else {
                        jM12030a = j4;
                    }
                    if (i13 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i15 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i17 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    f5 = fM12033d;
                    f6 = fM12035f;
                    j5 = jM12030a;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        float f1111 = 0;
                        jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1111), C1840Dp.m23553h(f1111));
                    } else {
                        jM23563a = j3;
                    }
                    if ((i5 & 16) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -57345;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if (i11 != 0) {
                        popupProperties3 = f15858a;
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    } else {
                        jM12030a = j4;
                    }
                    if (i13 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i15 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i17 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    f5 = fM12033d;
                    f6 = fM12035f;
                    j5 = jM12030a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1431928300, i6, i21, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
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
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int i211 = i6;
                    if ((i6 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14935p = z3 | composerMo14944y.mo14935p(density);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final Modifier modifier12 = modifier3;
                    final ScrollState scrollState10 = scrollStateM4209c;
                    final Shape shape10 = shapeM12034e;
                    final long j15 = j5;
                    final float f1112 = f6;
                    final float f1113 = f5;
                    final BorderStroke borderStroke11 = borderStroke2;
                    AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10766b(Composer composer2, int i212) {
                            if ((i212 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2126968933, i212, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                            }
                            MenuKt.m12042a(modifier12, mutableTransitionState, mutableState, scrollState10, shape10, j15, f1112, f1113, borderStroke11, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10766b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211 >> 9) & 896), 0);
                } else {
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int i212 = i6;
                    if ((i6 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14935p = z3 | composerMo14944y.mo14935p(density);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10770b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10770b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final Modifier modifier13 = modifier3;
                    final ScrollState scrollState11 = scrollStateM4209c;
                    final Shape shape11 = shapeM12034e;
                    final long j16 = j5;
                    final float f1114 = f6;
                    final float f1115 = f5;
                    final BorderStroke borderStroke12 = borderStroke2;
                    AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10766b(Composer composer2, int i213) {
                            if ((i213 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2126968933, i213, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                            }
                            MenuKt.m12042a(modifier13, mutableTransitionState, mutableState, scrollState11, shape11, j16, f1114, f1115, borderStroke12, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10766b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i212 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i212 >> 9) & 896), 0);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                popupProperties4 = popupProperties3;
                borderStroke3 = borderStroke2;
                shape2 = shapeM12034e;
                f7 = f5;
                f8 = f6;
                j6 = j5;
                modifier4 = modifier3;
                j7 = jM23563a;
                scrollState2 = scrollStateM4209c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10767b(Composer composer2, int i213) {
                        AndroidMenu_androidKt.m10764c(z2, function0, modifier4, j7, scrollState2, popupProperties4, shape2, j6, f8, f7, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10767b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        modifier2 = modifier;
        i9 = i5 & 8;
        if (i9 != 0) {
            i6 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14941v(j3)) {
                i10 = C13781a.f101803n;
            } else {
                i10 = 1024;
            }
            i6 |= i10;
        }
        if ((i3 & 24576) != 0) {
            i6 |= ((i5 & 16) == 0 || !composerMo14944y.mo14935p(scrollState)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
        }
        i11 = i5 & 32;
        if (i11 != 0) {
            i6 |= 196608;
            popupProperties2 = popupProperties;
        } else {
            popupProperties2 = popupProperties;
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(popupProperties2)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
        }
        if ((i3 & 1572864) == 0) {
            shapeM12034e = shape;
            if ((i5 & 64) == 0) {
                i23 = 524288;
            } else {
                i23 = 524288;
            }
            i6 |= i23;
        } else {
            shapeM12034e = shape;
        }
        if ((i3 & 12582912) != 0) {
            if ((i5 & 128) == 0) {
                i22 = 4194304;
            } else {
                i22 = 4194304;
            }
            i6 |= i22;
        }
        i13 = i5 & 256;
        if (i13 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i6 |= i14;
        }
        i15 = i5 & 512;
        if (i15 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14939t(f4)) {
                i16 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i16 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i16;
        }
        i17 = i5 & 1024;
        if (i17 != 0) {
            i18 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14935p(borderStroke)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i18 = i4 | i19;
        } else {
            i18 = i4;
        }
        if ((i5 & C13781a.f101803n) != 0) {
            i18 |= 48;
        } else if ((i4 & 48) != 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i20 = 32;
            } else {
                i20 = 16;
            }
            i18 |= i20;
        }
        i21 = i18;
        if ((i6 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    float f1116 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1116), C1840Dp.m23553h(f1116));
                } else {
                    jM23563a = j3;
                }
                if ((i5 & 16) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -57345;
                } else {
                    scrollStateM4209c = scrollState;
                }
                if (i11 != 0) {
                    popupProperties3 = f15858a;
                } else {
                    popupProperties3 = popupProperties2;
                }
                if ((i5 & 64) != 0) {
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -3670017;
                }
                if ((i5 & 128) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                    i6 &= -29360129;
                } else {
                    jM12030a = j4;
                }
                if (i13 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i15 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i17 != 0) {
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                }
                f5 = fM12033d;
                f6 = fM12035f;
                j5 = jM12030a;
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    float f1117 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f1117), C1840Dp.m23553h(f1117));
                } else {
                    jM23563a = j3;
                }
                if ((i5 & 16) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -57345;
                } else {
                    scrollStateM4209c = scrollState;
                }
                if (i11 != 0) {
                    popupProperties3 = f15858a;
                } else {
                    popupProperties3 = popupProperties2;
                }
                if ((i5 & 64) != 0) {
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -3670017;
                }
                if ((i5 & 128) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                    i6 &= -29360129;
                } else {
                    jM12030a = j4;
                }
                if (i13 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i15 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i17 != 0) {
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                }
                f5 = fM12033d;
                f6 = fM12035f;
                j5 = jM12030a;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1431928300, i6, i21, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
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
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                int i213 = i6;
                if ((i6 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14935p = z3 | composerMo14944y.mo14935p(density);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10770b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10770b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10770b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10770b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final Modifier modifier14 = modifier3;
                final ScrollState scrollState12 = scrollStateM4209c;
                final Shape shape12 = shapeM12034e;
                final long j17 = j5;
                final float f1118 = f6;
                final float f1119 = f5;
                final BorderStroke borderStroke13 = borderStroke2;
                AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10766b(Composer composer2, int i214) {
                        if ((i214 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2126968933, i214, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                        }
                        MenuKt.m12042a(modifier14, mutableTransitionState, mutableState, scrollState12, shape12, j17, f1118, f1119, borderStroke13, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10766b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i213 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i213 >> 9) & 896), 0);
            } else {
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                int i214 = i6;
                if ((i6 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14935p = z3 | composerMo14944y.mo14935p(density);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10770b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10770b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10770b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10770b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final Modifier modifier15 = modifier3;
                final ScrollState scrollState13 = scrollStateM4209c;
                final Shape shape13 = shapeM12034e;
                final long j18 = j5;
                final float f11110 = f6;
                final float f11111 = f5;
                final BorderStroke borderStroke14 = borderStroke2;
                AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10766b(Composer composer2, int i215) {
                        if ((i215 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2126968933, i215, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                        }
                        MenuKt.m12042a(modifier15, mutableTransitionState, mutableState, scrollState13, shape13, j18, f11110, f11111, borderStroke14, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10766b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i214 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i214 >> 9) & 896), 0);
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            popupProperties4 = popupProperties3;
            borderStroke3 = borderStroke2;
            shape2 = shapeM12034e;
            f7 = f5;
            f8 = f6;
            j6 = j5;
            modifier4 = modifier3;
            j7 = jM23563a;
            scrollState2 = scrollStateM4209c;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    float f11112 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11112), C1840Dp.m23553h(f11112));
                } else {
                    jM23563a = j3;
                }
                if ((i5 & 16) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -57345;
                } else {
                    scrollStateM4209c = scrollState;
                }
                if (i11 != 0) {
                    popupProperties3 = f15858a;
                } else {
                    popupProperties3 = popupProperties2;
                }
                if ((i5 & 64) != 0) {
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -3670017;
                }
                if ((i5 & 128) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                    i6 &= -29360129;
                } else {
                    jM12030a = j4;
                }
                if (i13 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i15 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i17 != 0) {
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                }
                f5 = fM12033d;
                f6 = fM12035f;
                j5 = jM12030a;
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    float f11113 = 0;
                    jM23563a = DpKt.m23563a(C1840Dp.m23553h(f11113), C1840Dp.m23553h(f11113));
                } else {
                    jM23563a = j3;
                }
                if ((i5 & 16) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -57345;
                } else {
                    scrollStateM4209c = scrollState;
                }
                if (i11 != 0) {
                    popupProperties3 = f15858a;
                } else {
                    popupProperties3 = popupProperties2;
                }
                if ((i5 & 64) != 0) {
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -3670017;
                }
                if ((i5 & 128) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                    i6 &= -29360129;
                } else {
                    jM12030a = j4;
                }
                if (i13 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i15 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i17 != 0) {
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                }
                f5 = fM12033d;
                f6 = fM12035f;
                j5 = jM12030a;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1431928300, i6, i21, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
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
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                int i215 = i6;
                if ((i6 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14935p = z3 | composerMo14944y.mo14935p(density);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10770b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10770b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10770b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10770b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final Modifier modifier16 = modifier3;
                final ScrollState scrollState14 = scrollStateM4209c;
                final Shape shape14 = shapeM12034e;
                final long j19 = j5;
                final float f11114 = f6;
                final float f11115 = f5;
                final BorderStroke borderStroke15 = borderStroke2;
                AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10766b(Composer composer2, int i216) {
                        if ((i216 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2126968933, i216, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                        }
                        MenuKt.m12042a(modifier16, mutableTransitionState, mutableState, scrollState14, shape14, j19, f11114, f11115, borderStroke15, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10766b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i215 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i215 >> 9) & 896), 0);
            } else {
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                int i216 = i6;
                if ((i6 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14935p = z3 | composerMo14944y.mo14935p(density);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10770b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10770b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new DropdownMenuPositionProvider(jM23563a, density, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10770b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10770b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final Modifier modifier17 = modifier3;
                final ScrollState scrollState15 = scrollStateM4209c;
                final Shape shape15 = shapeM12034e;
                final long j110 = j5;
                final float f11116 = f6;
                final float f11117 = f5;
                final BorderStroke borderStroke16 = borderStroke2;
                AndroidPopup_androidKt.m23823a((DropdownMenuPositionProvider) objMo14909L3, function0, popupProperties3, ComposableLambdaKt.m16516e(2126968933, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10766b(Composer composer2, int i217) {
                        if ((i217 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2126968933, i217, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
                        }
                        MenuKt.m12042a(modifier17, mutableTransitionState, mutableState, scrollState15, shape15, j110, f11116, f11117, borderStroke16, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10766b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i216 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i216 >> 9) & 896), 0);
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            popupProperties4 = popupProperties3;
            borderStroke3 = borderStroke2;
            shape2 = shapeM12034e;
            f7 = f5;
            f8 = f6;
            j6 = j5;
            modifier4 = modifier3;
            j7 = jM23563a;
            scrollState2 = scrollStateM4209c;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10767b(Composer composer2, int i217) {
                    AndroidMenu_androidKt.m10764c(z2, function0, modifier4, j7, scrollState2, popupProperties4, shape2, j6, f8, f7, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10767b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0115  */
    /* JADX WARN: Code duplicated, block: B:105:0x012b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0135  */
    /* JADX WARN: Code duplicated, block: B:114:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0150  */
    /* JADX WARN: Code duplicated, block: B:116:0x0153  */
    /* JADX WARN: Code duplicated, block: B:119:0x0158  */
    /* JADX WARN: Code duplicated, block: B:121:0x015b  */
    /* JADX WARN: Code duplicated, block: B:123:0x015e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0160  */
    /* JADX WARN: Code duplicated, block: B:127:0x0165  */
    /* JADX WARN: Code duplicated, block: B:128:0x016e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0171  */
    /* JADX WARN: Code duplicated, block: B:131:0x0178  */
    /* JADX WARN: Code duplicated, block: B:134:0x017f  */
    /* JADX WARN: Code duplicated, block: B:137:0x018b  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:96:0x0104  */
    /* JADX WARN: Code duplicated, block: B:97:0x0107  */
    /* JADX INFO: renamed from: d */
    public static final void m10765d(final Function2 function2, final Function0 function0, Modifier modifier, Function2 function3, Function2 function4, boolean z2, MenuItemColors menuItemColors, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        Function2 function5;
        int i9;
        int i10;
        Function2 function6;
        int i11;
        int i12;
        boolean z3;
        int i13;
        MenuItemColors menuItemColors2;
        int i14;
        int i15;
        int i16;
        int i17;
        Modifier modifier2;
        boolean z4;
        MenuItemColors menuItemColorsM12036g;
        PaddingValues paddingValuesM12032c;
        MutableInteractionSource mutableInteractionSource2;
        PaddingValues paddingValues2;
        Function2 function7;
        final Modifier modifier3;
        final boolean z5;
        final Function2 function8;
        final MenuItemColors menuItemColors3;
        final PaddingValues paddingValues3;
        final MutableInteractionSource mutableInteractionSource3;
        final Function2 function9;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1826340448);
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
                    if (composerMo14944y.mo14935p(modifier)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        function5 = function3;
                        if (composerMo14944y.mo14911N(function5)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            function6 = function4;
                            if (composerMo14944y.mo14911N(function6)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        i12 = i4 & 32;
                        if (i12 != 0) {
                            if ((196608 & i3) == 0) {
                                z3 = z2;
                                if (composerMo14944y.mo14938s(z3)) {
                                    i13 = 131072;
                                } else {
                                    i13 = 65536;
                                }
                                i5 |= i13;
                            }
                            if ((1572864 & i3) == 0) {
                                if ((i4 & 64) == 0) {
                                    menuItemColors2 = menuItemColors;
                                    int i18 = composerMo14944y.mo14935p(menuItemColors2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                                    i5 |= i18;
                                } else {
                                    menuItemColors2 = menuItemColors;
                                }
                                i5 |= i18;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i14 = i4 & 128;
                            if (i14 != 0) {
                                i5 |= 12582912;
                            } else if ((i3 & 12582912) == 0) {
                                if (composerMo14944y.mo14935p(paddingValues)) {
                                    i15 = 8388608;
                                } else {
                                    i15 = 4194304;
                                }
                                i5 |= i15;
                            }
                            i16 = i4 & 256;
                            if (i16 != 0) {
                                i5 |= 100663296;
                            } else if ((i3 & 100663296) == 0) {
                                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                                    i17 = 67108864;
                                } else {
                                    i17 = 33554432;
                                }
                                i5 |= i17;
                            }
                            if ((i5 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                                composerMo14944y.mo14912O();
                                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                    if (i6 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    } else {
                                        modifier2 = modifier;
                                    }
                                    if (i8 != 0) {
                                        function5 = null;
                                    }
                                    if (i10 != 0) {
                                        function6 = null;
                                    }
                                    if (i12 != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = z3;
                                    }
                                    if ((i4 & 64) != 0) {
                                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                        i5 &= -3670017;
                                    } else {
                                        menuItemColorsM12036g = menuItemColors2;
                                    }
                                    if (i14 != 0) {
                                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                    } else {
                                        paddingValuesM12032c = paddingValues;
                                    }
                                    mutableInteractionSource2 = i16 == 0 ? mutableInteractionSource : null;
                                    paddingValues2 = paddingValuesM12032c;
                                    function7 = function6;
                                } else {
                                    composerMo14944y.mo14930k();
                                    if ((i4 & 64) != 0) {
                                        i5 &= -3670017;
                                    }
                                    modifier2 = modifier;
                                    paddingValues2 = paddingValues;
                                    mutableInteractionSource2 = mutableInteractionSource;
                                    function7 = function6;
                                    z4 = z3;
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                modifier3 = modifier2;
                                z5 = z4;
                                function8 = function5;
                                menuItemColors3 = menuItemColorsM12036g;
                                paddingValues3 = paddingValues2;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                function9 = function7;
                            } else {
                                composerMo14944y.mo14930k();
                                modifier3 = modifier;
                                mutableInteractionSource3 = mutableInteractionSource;
                                function8 = function5;
                                function9 = function6;
                                z5 = z3;
                                menuItemColors3 = menuItemColors2;
                                paddingValues3 = paddingValues;
                            }
                            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                            if (scopeUpdateScopeMo14898A != null) {
                                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10771b(Composer composer2, int i19) {
                                        AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10771b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        }
                        i5 |= 196608;
                        z3 = z2;
                        if ((1572864 & i3) == 0) {
                            if ((i4 & 64) == 0) {
                                menuItemColors2 = menuItemColors;
                                if (composerMo14944y.mo14935p(menuItemColors2)) {
                                }
                                i5 |= i18;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i14 = i4 & 128;
                        if (i14 != 0) {
                            i5 |= 12582912;
                        } else if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(paddingValues)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i5 |= i15;
                        }
                        i16 = i4 & 256;
                        if (i16 != 0) {
                            i5 |= 100663296;
                        } else if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i5 |= i17;
                        }
                        if ((i5 & 38347923) == 38347922) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            } else {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsM12036g;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            function9 = function7;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            } else {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsM12036g;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            function9 = function7;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10771b(Composer composer2, int i19) {
                                    AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10771b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    function6 = function4;
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        if ((196608 & i3) == 0) {
                            z3 = z2;
                            if (composerMo14944y.mo14938s(z3)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i5 |= i13;
                        }
                        if ((1572864 & i3) == 0) {
                            if ((i4 & 64) == 0) {
                                menuItemColors2 = menuItemColors;
                                if (composerMo14944y.mo14935p(menuItemColors2)) {
                                }
                                i5 |= i18;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i14 = i4 & 128;
                        if (i14 != 0) {
                            i5 |= 12582912;
                        } else if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(paddingValues)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i5 |= i15;
                        }
                        i16 = i4 & 256;
                        if (i16 != 0) {
                            i5 |= 100663296;
                        } else if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i5 |= i17;
                        }
                        if ((i5 & 38347923) == 38347922) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            } else {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsM12036g;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            function9 = function7;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            } else {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsM12036g;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            function9 = function7;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10771b(Composer composer2, int i19) {
                                    AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10771b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    z3 = z2;
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerMo14944y.mo14935p(menuItemColors2)) {
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i14 = i4 & 128;
                    if (i14 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10771b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                function5 = function3;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        function6 = function4;
                        if (composerMo14944y.mo14911N(function6)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        if ((196608 & i3) == 0) {
                            z3 = z2;
                            if (composerMo14944y.mo14938s(z3)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i5 |= i13;
                        }
                        if ((1572864 & i3) == 0) {
                            if ((i4 & 64) == 0) {
                                menuItemColors2 = menuItemColors;
                                if (composerMo14944y.mo14935p(menuItemColors2)) {
                                }
                                i5 |= i18;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i14 = i4 & 128;
                        if (i14 != 0) {
                            i5 |= 12582912;
                        } else if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(paddingValues)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i5 |= i15;
                        }
                        i16 = i4 & 256;
                        if (i16 != 0) {
                            i5 |= 100663296;
                        } else if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i5 |= i17;
                        }
                        if ((i5 & 38347923) == 38347922) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            } else {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsM12036g;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            function9 = function7;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            } else {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsM12036g;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            function9 = function7;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10771b(Composer composer2, int i19) {
                                    AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10771b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    z3 = z2;
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerMo14944y.mo14935p(menuItemColors2)) {
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i14 = i4 & 128;
                    if (i14 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10771b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function6 = function4;
                i12 = i4 & 32;
                if (i12 != 0) {
                    if ((196608 & i3) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerMo14944y.mo14935p(menuItemColors2)) {
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i14 = i4 & 128;
                    if (i14 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10771b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z3 = z2;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerMo14944y.mo14935p(menuItemColors2)) {
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10771b(Composer composer2, int i19) {
                            AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function5 = function3;
                    if (composerMo14944y.mo14911N(function5)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        function6 = function4;
                        if (composerMo14944y.mo14911N(function6)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        if ((196608 & i3) == 0) {
                            z3 = z2;
                            if (composerMo14944y.mo14938s(z3)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i5 |= i13;
                        }
                        if ((1572864 & i3) == 0) {
                            if ((i4 & 64) == 0) {
                                menuItemColors2 = menuItemColors;
                                if (composerMo14944y.mo14935p(menuItemColors2)) {
                                }
                                i5 |= i18;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i14 = i4 & 128;
                        if (i14 != 0) {
                            i5 |= 12582912;
                        } else if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(paddingValues)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i5 |= i15;
                        }
                        i16 = i4 & 256;
                        if (i16 != 0) {
                            i5 |= 100663296;
                        } else if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i5 |= i17;
                        }
                        if ((i5 & 38347923) == 38347922) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            } else {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsM12036g;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            function9 = function7;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            } else {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsM12036g;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            function9 = function7;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10771b(Composer composer2, int i19) {
                                    AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10771b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    z3 = z2;
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerMo14944y.mo14935p(menuItemColors2)) {
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i14 = i4 & 128;
                    if (i14 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10771b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function6 = function4;
                i12 = i4 & 32;
                if (i12 != 0) {
                    if ((196608 & i3) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerMo14944y.mo14935p(menuItemColors2)) {
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i14 = i4 & 128;
                    if (i14 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10771b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z3 = z2;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerMo14944y.mo14935p(menuItemColors2)) {
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10771b(Composer composer2, int i19) {
                            AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function5 = function3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    function6 = function4;
                    if (composerMo14944y.mo14911N(function6)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    if ((196608 & i3) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerMo14944y.mo14935p(menuItemColors2)) {
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i14 = i4 & 128;
                    if (i14 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10771b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z3 = z2;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerMo14944y.mo14935p(menuItemColors2)) {
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10771b(Composer composer2, int i19) {
                            AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function6 = function4;
            i12 = i4 & 32;
            if (i12 != 0) {
                if ((196608 & i3) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerMo14944y.mo14935p(menuItemColors2)) {
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10771b(Composer composer2, int i19) {
                            AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z3 = z2;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    menuItemColors2 = menuItemColors;
                    if (composerMo14944y.mo14935p(menuItemColors2)) {
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i5 |= i18;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i14 = i4 & 128;
            if (i14 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(paddingValues)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i5 |= i15;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i5 |= i17;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z4;
                function8 = function5;
                menuItemColors3 = menuItemColorsM12036g;
                paddingValues3 = paddingValues2;
                mutableInteractionSource3 = mutableInteractionSource2;
                function9 = function7;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z4;
                function8 = function5;
                menuItemColors3 = menuItemColorsM12036g;
                paddingValues3 = paddingValues2;
                mutableInteractionSource3 = mutableInteractionSource2;
                function9 = function7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10771b(Composer composer2, int i19) {
                        AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10771b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14935p(modifier)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function5 = function3;
                    if (composerMo14944y.mo14911N(function5)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        function6 = function4;
                        if (composerMo14944y.mo14911N(function6)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        if ((196608 & i3) == 0) {
                            z3 = z2;
                            if (composerMo14944y.mo14938s(z3)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i5 |= i13;
                        }
                        if ((1572864 & i3) == 0) {
                            if ((i4 & 64) == 0) {
                                menuItemColors2 = menuItemColors;
                                if (composerMo14944y.mo14935p(menuItemColors2)) {
                                }
                                i5 |= i18;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i14 = i4 & 128;
                        if (i14 != 0) {
                            i5 |= 12582912;
                        } else if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(paddingValues)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i5 |= i15;
                        }
                        i16 = i4 & 256;
                        if (i16 != 0) {
                            i5 |= 100663296;
                        } else if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i5 |= i17;
                        }
                        if ((i5 & 38347923) == 38347922) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            } else {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsM12036g;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            function9 = function7;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            } else {
                                if (i6 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                if (i10 != 0) {
                                    function6 = null;
                                }
                                if (i12 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z3;
                                }
                                if ((i4 & 64) != 0) {
                                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    menuItemColorsM12036g = menuItemColors2;
                                }
                                if (i14 != 0) {
                                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                                } else {
                                    paddingValuesM12032c = paddingValues;
                                }
                                if (i16 == 0) {
                                }
                                paddingValues2 = paddingValuesM12032c;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsM12036g;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            function9 = function7;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10771b(Composer composer2, int i19) {
                                    AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10771b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    z3 = z2;
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerMo14944y.mo14935p(menuItemColors2)) {
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i14 = i4 & 128;
                    if (i14 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10771b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function6 = function4;
                i12 = i4 & 32;
                if (i12 != 0) {
                    if ((196608 & i3) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerMo14944y.mo14935p(menuItemColors2)) {
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i14 = i4 & 128;
                    if (i14 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10771b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z3 = z2;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerMo14944y.mo14935p(menuItemColors2)) {
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10771b(Composer composer2, int i19) {
                            AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function5 = function3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    function6 = function4;
                    if (composerMo14944y.mo14911N(function6)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    if ((196608 & i3) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerMo14944y.mo14935p(menuItemColors2)) {
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i14 = i4 & 128;
                    if (i14 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10771b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z3 = z2;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerMo14944y.mo14935p(menuItemColors2)) {
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10771b(Composer composer2, int i19) {
                            AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function6 = function4;
            i12 = i4 & 32;
            if (i12 != 0) {
                if ((196608 & i3) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerMo14944y.mo14935p(menuItemColors2)) {
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10771b(Composer composer2, int i19) {
                            AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z3 = z2;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    menuItemColors2 = menuItemColors;
                    if (composerMo14944y.mo14935p(menuItemColors2)) {
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i5 |= i18;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i14 = i4 & 128;
            if (i14 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(paddingValues)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i5 |= i15;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i5 |= i17;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z4;
                function8 = function5;
                menuItemColors3 = menuItemColorsM12036g;
                paddingValues3 = paddingValues2;
                mutableInteractionSource3 = mutableInteractionSource2;
                function9 = function7;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z4;
                function8 = function5;
                menuItemColors3 = menuItemColorsM12036g;
                paddingValues3 = paddingValues2;
                mutableInteractionSource3 = mutableInteractionSource2;
                function9 = function7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10771b(Composer composer2, int i19) {
                        AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10771b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                function5 = function3;
                if (composerMo14944y.mo14911N(function5)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    function6 = function4;
                    if (composerMo14944y.mo14911N(function6)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    if ((196608 & i3) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerMo14944y.mo14935p(menuItemColors2)) {
                            }
                            i5 |= i18;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i14 = i4 & 128;
                    if (i14 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 != 0) {
                                function6 = null;
                            }
                            if (i12 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if ((i4 & 64) != 0) {
                                menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                menuItemColorsM12036g = menuItemColors2;
                            }
                            if (i14 != 0) {
                                paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                            } else {
                                paddingValuesM12032c = paddingValues;
                            }
                            if (i16 == 0) {
                            }
                            paddingValues2 = paddingValuesM12032c;
                            function7 = function6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z4;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsM12036g;
                        paddingValues3 = paddingValues2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        function9 = function7;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10771b(Composer composer2, int i19) {
                                AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z3 = z2;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerMo14944y.mo14935p(menuItemColors2)) {
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10771b(Composer composer2, int i19) {
                            AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function6 = function4;
            i12 = i4 & 32;
            if (i12 != 0) {
                if ((196608 & i3) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerMo14944y.mo14935p(menuItemColors2)) {
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10771b(Composer composer2, int i19) {
                            AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z3 = z2;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    menuItemColors2 = menuItemColors;
                    if (composerMo14944y.mo14935p(menuItemColors2)) {
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i5 |= i18;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i14 = i4 & 128;
            if (i14 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(paddingValues)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i5 |= i15;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i5 |= i17;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z4;
                function8 = function5;
                menuItemColors3 = menuItemColorsM12036g;
                paddingValues3 = paddingValues2;
                mutableInteractionSource3 = mutableInteractionSource2;
                function9 = function7;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z4;
                function8 = function5;
                menuItemColors3 = menuItemColorsM12036g;
                paddingValues3 = paddingValues2;
                mutableInteractionSource3 = mutableInteractionSource2;
                function9 = function7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10771b(Composer composer2, int i19) {
                        AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10771b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function5 = function3;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                function6 = function4;
                if (composerMo14944y.mo14911N(function6)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                if ((196608 & i3) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerMo14944y.mo14935p(menuItemColors2)) {
                        }
                        i5 |= i18;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    } else {
                        if (i6 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 != 0) {
                            function6 = null;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 64) != 0) {
                            menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            menuItemColorsM12036g = menuItemColors2;
                        }
                        if (i14 != 0) {
                            paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                        } else {
                            paddingValuesM12032c = paddingValues;
                        }
                        if (i16 == 0) {
                        }
                        paddingValues2 = paddingValuesM12032c;
                        function7 = function6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z4;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsM12036g;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    function9 = function7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10771b(Composer composer2, int i19) {
                            AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z3 = z2;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    menuItemColors2 = menuItemColors;
                    if (composerMo14944y.mo14935p(menuItemColors2)) {
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i5 |= i18;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i14 = i4 & 128;
            if (i14 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(paddingValues)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i5 |= i15;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i5 |= i17;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z4;
                function8 = function5;
                menuItemColors3 = menuItemColorsM12036g;
                paddingValues3 = paddingValues2;
                mutableInteractionSource3 = mutableInteractionSource2;
                function9 = function7;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z4;
                function8 = function5;
                menuItemColors3 = menuItemColorsM12036g;
                paddingValues3 = paddingValues2;
                mutableInteractionSource3 = mutableInteractionSource2;
                function9 = function7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10771b(Composer composer2, int i19) {
                        AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10771b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        function6 = function4;
        i12 = i4 & 32;
        if (i12 != 0) {
            if ((196608 & i3) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    menuItemColors2 = menuItemColors;
                    if (composerMo14944y.mo14935p(menuItemColors2)) {
                    }
                    i5 |= i18;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i5 |= i18;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i14 = i4 & 128;
            if (i14 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(paddingValues)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i5 |= i15;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i5 |= i17;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z4;
                function8 = function5;
                menuItemColors3 = menuItemColorsM12036g;
                paddingValues3 = paddingValues2;
                mutableInteractionSource3 = mutableInteractionSource2;
                function9 = function7;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 != 0) {
                        function6 = null;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 64) != 0) {
                        menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        menuItemColorsM12036g = menuItemColors2;
                    }
                    if (i14 != 0) {
                        paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                    } else {
                        paddingValuesM12032c = paddingValues;
                    }
                    if (i16 == 0) {
                    }
                    paddingValues2 = paddingValuesM12032c;
                    function7 = function6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z4;
                function8 = function5;
                menuItemColors3 = menuItemColorsM12036g;
                paddingValues3 = paddingValues2;
                mutableInteractionSource3 = mutableInteractionSource2;
                function9 = function7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10771b(Composer composer2, int i19) {
                        AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10771b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        z3 = z2;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                menuItemColors2 = menuItemColors;
                if (composerMo14944y.mo14935p(menuItemColors2)) {
                }
                i5 |= i18;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i5 |= i18;
        } else {
            menuItemColors2 = menuItemColors;
        }
        i14 = i4 & 128;
        if (i14 != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14935p(paddingValues)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i5 |= i15;
        }
        i16 = i4 & 256;
        if (i16 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i5 |= i17;
        }
        if ((i5 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if (i10 != 0) {
                    function6 = null;
                }
                if (i12 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if ((i4 & 64) != 0) {
                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    menuItemColorsM12036g = menuItemColors2;
                }
                if (i14 != 0) {
                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                } else {
                    paddingValuesM12032c = paddingValues;
                }
                if (i16 == 0) {
                }
                paddingValues2 = paddingValuesM12032c;
                function7 = function6;
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if (i10 != 0) {
                    function6 = null;
                }
                if (i12 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if ((i4 & 64) != 0) {
                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    menuItemColorsM12036g = menuItemColors2;
                }
                if (i14 != 0) {
                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                } else {
                    paddingValuesM12032c = paddingValues;
                }
                if (i16 == 0) {
                }
                paddingValues2 = paddingValuesM12032c;
                function7 = function6;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
            }
            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            z5 = z4;
            function8 = function5;
            menuItemColors3 = menuItemColorsM12036g;
            paddingValues3 = paddingValues2;
            mutableInteractionSource3 = mutableInteractionSource2;
            function9 = function7;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if (i10 != 0) {
                    function6 = null;
                }
                if (i12 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if ((i4 & 64) != 0) {
                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    menuItemColorsM12036g = menuItemColors2;
                }
                if (i14 != 0) {
                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                } else {
                    paddingValuesM12032c = paddingValues;
                }
                if (i16 == 0) {
                }
                paddingValues2 = paddingValuesM12032c;
                function7 = function6;
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if (i10 != 0) {
                    function6 = null;
                }
                if (i12 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if ((i4 & 64) != 0) {
                    menuItemColorsM12036g = MenuDefaults.f18435a.m12036g(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    menuItemColorsM12036g = menuItemColors2;
                }
                if (i14 != 0) {
                    paddingValuesM12032c = MenuDefaults.f18435a.m12032c();
                } else {
                    paddingValuesM12032c = paddingValues;
                }
                if (i16 == 0) {
                }
                paddingValues2 = paddingValuesM12032c;
                function7 = function6;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1826340448, i5, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
            }
            MenuKt.m12045d(function2, function0, modifier2, function5, function7, z4, menuItemColorsM12036g, paddingValues2, mutableInteractionSource2, composerMo14944y, i5 & 268435454);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            z5 = z4;
            function8 = function5;
            menuItemColors3 = menuItemColorsM12036g;
            paddingValues3 = paddingValues2;
            mutableInteractionSource3 = mutableInteractionSource2;
            function9 = function7;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10771b(Composer composer2, int i19) {
                    AndroidMenu_androidKt.m10765d(function2, function0, modifier3, function8, function9, z5, menuItemColors3, paddingValues3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10771b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
