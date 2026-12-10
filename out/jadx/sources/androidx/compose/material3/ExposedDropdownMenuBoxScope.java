package androidx.compose.material3;

import android.view.View;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.TransformOrigin;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.p005ui.window.AndroidPopup_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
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
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0098\u0001\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001b¢\u0006\u0002\b\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ¢\u0001\u0010!\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001b¢\u0006\u0002\b\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"JW\u0010#\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001b¢\u0006\u0002\b\u001cH\u0007¢\u0006\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020%8 X \u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b&\u0010'\u0082\u0001\u0001)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, m150671d2 = {"Landroidx/compose/material3/ExposedDropdownMenuBoxScope;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "", "matchTextFieldWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", MRAIDCommunicatorUtil.STATES_EXPANDED, "Lkotlin/Function0;", "", "onDismissRequest", "modifier", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "containerColor", "Landroidx/compose/ui/unit/Dp;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/BorderStroke;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "c", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "focusable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZZLandroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "a", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/material3/MenuAnchorType;", "e", "()Ljava/lang/String;", "anchorType", "Landroidx/compose/material3/ExposedDropdownMenuBoxScopeImpl;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class ExposedDropdownMenuBoxScope {
    private ExposedDropdownMenuBoxScope() {
    }

    public /* synthetic */ ExposedDropdownMenuBoxScope(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df A[PHI: r3 r5
      0x00df: PHI (r3v18 int) = (r3v15 int), (r3v19 int) binds: [B:86:0x00e9, B:80:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x00df: PHI (r5v9 androidx.compose.ui.Modifier) = (r5v6 androidx.compose.ui.Modifier), (r5v11 androidx.compose.ui.Modifier) binds: [B:86:0x00e9, B:80:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0143  */
    /* JADX WARN: Code duplicated, block: B:97:0x014d  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m11691a(final boolean z2, final Function0 function0, Modifier modifier, ScrollState scrollState, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        ScrollState scrollState2;
        int i8;
        int i9;
        Modifier modifier3;
        ScrollState scrollStateM4209c;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1729549851);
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
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        scrollState2 = scrollState;
                        int i10 = composerMo14944y.mo14935p(scrollState2) ? C13781a.f101803n : 1024;
                        i5 |= i10;
                    } else {
                        scrollState2 = scrollState;
                    }
                    i5 |= i10;
                } else {
                    scrollState2 = scrollState;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i5 &= -7169;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1729549851, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:452)");
                        }
                        MenuDefaults menuDefaults = MenuDefaults.f18435a;
                        m11693c(z2, function0, modifier3, scrollStateM4209c, true, menuDefaults.m12034e(composerMo14944y, 6), menuDefaults.m12030a(composerMo14944y, 6), menuDefaults.m12035f(), menuDefaults.m12033d(), null, function3, composerMo14944y, (i5 & 14) | 918577152 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), (i5 >> 12) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        scrollState2 = scrollStateM4209c;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                        modifier3 = modifier2;
                    }
                    scrollStateM4209c = scrollState2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1729549851, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:452)");
                    }
                    MenuDefaults menuDefaults2 = MenuDefaults.f18435a;
                    m11693c(z2, function0, modifier3, scrollStateM4209c, true, menuDefaults2.m12034e(composerMo14944y, 6), menuDefaults2.m12030a(composerMo14944y, 6), menuDefaults2.m12035f(), menuDefaults2.m12033d(), null, function3, composerMo14944y, (i5 & 14) | 918577152 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), (i5 >> 12) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scrollState2 = scrollStateM4209c;
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier3;
                    final ScrollState scrollState3 = scrollState2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11699b(Composer composer2, int i11) {
                            this.f17897g.m11691a(z2, function0, modifier4, scrollState3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11699b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            modifier2 = modifier;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    scrollState2 = scrollState;
                    if (composerMo14944y.mo14935p(scrollState2)) {
                    }
                    i5 |= i10;
                } else {
                    scrollState2 = scrollState;
                }
                i5 |= i10;
            } else {
                scrollState2 = scrollState;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i5 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i5 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1729549851, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:452)");
                }
                MenuDefaults menuDefaults3 = MenuDefaults.f18435a;
                m11693c(z2, function0, modifier3, scrollStateM4209c, true, menuDefaults3.m12034e(composerMo14944y, 6), menuDefaults3.m12030a(composerMo14944y, 6), menuDefaults3.m12035f(), menuDefaults3.m12033d(), null, function3, composerMo14944y, (i5 & 14) | 918577152 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), (i5 >> 12) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scrollState2 = scrollStateM4209c;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i5 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i5 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1729549851, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:452)");
                }
                MenuDefaults menuDefaults4 = MenuDefaults.f18435a;
                m11693c(z2, function0, modifier3, scrollStateM4209c, true, menuDefaults4.m12034e(composerMo14944y, 6), menuDefaults4.m12030a(composerMo14944y, 6), menuDefaults4.m12035f(), menuDefaults4.m12033d(), null, function3, composerMo14944y, (i5 & 14) | 918577152 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), (i5 >> 12) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scrollState2 = scrollStateM4209c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                final ScrollState scrollState4 = scrollState2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11699b(Composer composer2, int i11) {
                        this.f17897g.m11691a(z2, function0, modifier5, scrollState4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11699b((Composer) obj, ((Number) obj2).intValue());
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
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    scrollState2 = scrollState;
                    if (composerMo14944y.mo14935p(scrollState2)) {
                    }
                    i5 |= i10;
                } else {
                    scrollState2 = scrollState;
                }
                i5 |= i10;
            } else {
                scrollState2 = scrollState;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i5 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i5 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1729549851, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:452)");
                }
                MenuDefaults menuDefaults5 = MenuDefaults.f18435a;
                m11693c(z2, function0, modifier3, scrollStateM4209c, true, menuDefaults5.m12034e(composerMo14944y, 6), menuDefaults5.m12030a(composerMo14944y, 6), menuDefaults5.m12035f(), menuDefaults5.m12033d(), null, function3, composerMo14944y, (i5 & 14) | 918577152 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), (i5 >> 12) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scrollState2 = scrollStateM4209c;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i5 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i5 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1729549851, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:452)");
                }
                MenuDefaults menuDefaults6 = MenuDefaults.f18435a;
                m11693c(z2, function0, modifier3, scrollStateM4209c, true, menuDefaults6.m12034e(composerMo14944y, 6), menuDefaults6.m12030a(composerMo14944y, 6), menuDefaults6.m12035f(), menuDefaults6.m12033d(), null, function3, composerMo14944y, (i5 & 14) | 918577152 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), (i5 >> 12) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scrollState2 = scrollStateM4209c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier3;
                final ScrollState scrollState5 = scrollState2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11699b(Composer composer2, int i11) {
                        this.f17897g.m11691a(z2, function0, modifier6, scrollState5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11699b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                scrollState2 = scrollState;
                if (composerMo14944y.mo14935p(scrollState2)) {
                }
                i5 |= i10;
            } else {
                scrollState2 = scrollState;
            }
            i5 |= i10;
        } else {
            scrollState2 = scrollState;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i8 = Segment.SIZE;
            }
            i5 |= i8;
        }
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i5 |= i9;
        }
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i5 &= -7169;
                } else {
                    scrollStateM4209c = scrollState2;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i5 &= -7169;
                } else {
                    scrollStateM4209c = scrollState2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1729549851, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:452)");
            }
            MenuDefaults menuDefaults7 = MenuDefaults.f18435a;
            m11693c(z2, function0, modifier3, scrollStateM4209c, true, menuDefaults7.m12034e(composerMo14944y, 6), menuDefaults7.m12030a(composerMo14944y, 6), menuDefaults7.m12035f(), menuDefaults7.m12033d(), null, function3, composerMo14944y, (i5 & 14) | 918577152 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), (i5 >> 12) & WebSocketProtocol.PAYLOAD_SHORT, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            scrollState2 = scrollStateM4209c;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i5 &= -7169;
                } else {
                    scrollStateM4209c = scrollState2;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i5 &= -7169;
                } else {
                    scrollStateM4209c = scrollState2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1729549851, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:452)");
            }
            MenuDefaults menuDefaults8 = MenuDefaults.f18435a;
            m11693c(z2, function0, modifier3, scrollStateM4209c, true, menuDefaults8.m12034e(composerMo14944y, 6), menuDefaults8.m12030a(composerMo14944y, 6), menuDefaults8.m12035f(), menuDefaults8.m12033d(), null, function3, composerMo14944y, (i5 & 14) | 918577152 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), (i5 >> 12) & WebSocketProtocol.PAYLOAD_SHORT, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            scrollState2 = scrollStateM4209c;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier3;
            final ScrollState scrollState6 = scrollState2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11699b(Composer composer2, int i11) {
                    this.f17897g.m11691a(z2, function0, modifier7, scrollState6, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11699b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0121  */
    /* JADX WARN: Code duplicated, block: B:103:0x0127  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:106:0x012f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0135  */
    /* JADX WARN: Code duplicated, block: B:111:0x013a  */
    /* JADX WARN: Code duplicated, block: B:113:0x013e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0146  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x014e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0155  */
    /* JADX WARN: Code duplicated, block: B:123:0x015a  */
    /* JADX WARN: Code duplicated, block: B:125:0x015e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0166  */
    /* JADX WARN: Code duplicated, block: B:128:0x0169  */
    /* JADX WARN: Code duplicated, block: B:132:0x0177  */
    /* JADX WARN: Code duplicated, block: B:138:0x0198  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:159:0x01db  */
    /* JADX WARN: Code duplicated, block: B:160:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:163:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:167:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:170:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:173:0x0204  */
    /* JADX WARN: Code duplicated, block: B:175:0x0211  */
    /* JADX WARN: Code duplicated, block: B:176:0x0218  */
    /* JADX WARN: Code duplicated, block: B:178:0x021c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0223  */
    /* JADX WARN: Code duplicated, block: B:181:0x0227  */
    /* JADX WARN: Code duplicated, block: B:182:0x022e  */
    /* JADX WARN: Code duplicated, block: B:185:0x023e  */
    /* JADX WARN: Code duplicated, block: B:188:0x028f  */
    /* JADX WARN: Code duplicated, block: B:192:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:91:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x010e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0116  */
    /* JADX WARN: Code duplicated, block: B:99:0x011b  */
    /* JADX INFO: renamed from: b */
    public final void m11692b(final boolean z2, final Function0 function0, Modifier modifier, ScrollState scrollState, boolean z3, boolean z4, Shape shape, long j3, float f3, float f4, BorderStroke borderStroke, final Function3 function3, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        int i9;
        int i10;
        Shape shapeM12034e;
        long jM12030a;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        final Modifier modifier3;
        ScrollState scrollStateM4209c;
        boolean z5;
        boolean z6;
        float fM12035f;
        float fM12033d;
        float f5;
        int i21;
        boolean z7;
        BorderStroke borderStroke2;
        final BorderStroke borderStroke3;
        final Shape shape2;
        final ScrollState scrollState2;
        final long j4;
        final boolean z8;
        final float f6;
        final float f7;
        final boolean z9;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i22;
        int i23;
        Composer composerMo14944y = composer.mo14944y(366140493);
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
                if ((i3 & 3072) != 0) {
                    i6 |= ((i5 & 8) == 0 || !composerMo14944y.mo14935p(scrollState)) ? 1024 : C13781a.f101803n;
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i6 |= i10;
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
                if ((i3 & 12582912) == 0) {
                    jM12030a = j3;
                    if ((i5 & 128) == 0 || !composerMo14944y.mo14941v(jM12030a)) {
                        i22 = 4194304;
                    } else {
                        i22 = 8388608;
                    }
                    i6 |= i22;
                } else {
                    jM12030a = j3;
                }
                i11 = i5 & 256;
                if (i11 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 512;
                if (i13 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 1024;
                if (i15 != 0) {
                    i16 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke)) {
                        i17 = 4;
                    } else {
                        i17 = 2;
                    }
                    i16 = i4 | i17;
                } else {
                    i16 = i4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i16 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i16 |= i18;
                }
                i19 = i16;
                if ((i5 & 4096) != 0) {
                    if ((i4 & 384) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i20 = 256;
                        } else {
                            i20 = 128;
                        }
                        i19 |= i20;
                    }
                    if ((i6 & 306775187) != 306775186 && (i19 & 147) == 146 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        scrollState2 = scrollState;
                        z9 = z3;
                        borderStroke3 = borderStroke;
                        shape2 = shapeM12034e;
                        j4 = jM12030a;
                        modifier3 = modifier2;
                        z8 = z4;
                        f7 = f3;
                        f6 = f4;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i7 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if ((i5 & 8) != 0) {
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                                i6 &= -7169;
                            } else {
                                scrollStateM4209c = scrollState;
                            }
                            if ((i5 & 16) != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                            z6 = i9 == 0 ? z4 : true;
                            if ((i5 & 64) != 0) {
                                shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                                i6 &= -3670017;
                            }
                            if ((i5 & 128) != 0) {
                                jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                                i6 &= -29360129;
                            }
                            if (i11 != 0) {
                                fM12035f = MenuDefaults.f18435a.m12035f();
                            } else {
                                fM12035f = f3;
                            }
                            if (i13 != 0) {
                                fM12033d = MenuDefaults.f18435a.m12033d();
                            } else {
                                fM12033d = f4;
                            }
                            if (i15 != 0) {
                                i21 = i6;
                                borderStroke2 = null;
                                f5 = fM12033d;
                                z7 = z5;
                            } else {
                                f5 = fM12033d;
                                i21 = i6;
                                z7 = z5;
                            }
                            composerMo14944y.mo14903F();
                            boolean z10 = z7;
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                            }
                            int i24 = i21 & 8190;
                            int i25 = i21 >> 3;
                            m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i24 | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (29360128 & i25) | (i25 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            borderStroke3 = borderStroke2;
                            shape2 = shapeM12034e;
                            scrollState2 = scrollStateM4209c;
                            j4 = jM12030a;
                            z8 = z6;
                            f6 = f5;
                            f7 = fM12035f;
                            z9 = z10;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & 8) != 0) {
                                i6 &= -7169;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                            }
                            if ((i5 & 128) != 0) {
                                i6 &= -29360129;
                            }
                            scrollStateM4209c = scrollState;
                            z7 = z3;
                            fM12035f = f3;
                            f5 = f4;
                            i21 = i6;
                            modifier3 = modifier2;
                            z6 = z4;
                        }
                        borderStroke2 = borderStroke;
                        composerMo14944y.mo14903F();
                        boolean z11 = z7;
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                        }
                        int i26 = i21 & 8190;
                        int i27 = i21 >> 3;
                        m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i26 | (57344 & i27) | (458752 & i27) | (3670016 & i27) | (29360128 & i27) | (i27 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        borderStroke3 = borderStroke2;
                        shape2 = shapeM12034e;
                        scrollState2 = scrollStateM4209c;
                        j4 = jM12030a;
                        z8 = z6;
                        f6 = f5;
                        f7 = fM12035f;
                        z9 = z11;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11698b(Composer composer2, int i28) {
                                this.f17881g.m11692b(z2, function0, modifier3, scrollState2, z9, z8, shape2, j4, f7, f6, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11698b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i19 |= 384;
                if ((i6 & 306775187) != 306775186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    }
                    composerMo14944y.mo14903F();
                    boolean z12 = z7;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                    }
                    int i28 = i21 & 8190;
                    int i29 = i21 >> 3;
                    m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i28 | (57344 & i29) | (458752 & i29) | (3670016 & i29) | (29360128 & i29) | (i29 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke3 = borderStroke2;
                    shape2 = shapeM12034e;
                    scrollState2 = scrollStateM4209c;
                    j4 = jM12030a;
                    z8 = z6;
                    f6 = f5;
                    f7 = fM12035f;
                    z9 = z12;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    }
                    composerMo14944y.mo14903F();
                    boolean z13 = z7;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                    }
                    int i210 = i21 & 8190;
                    int i211 = i21 >> 3;
                    m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i210 | (57344 & i211) | (458752 & i211) | (3670016 & i211) | (29360128 & i211) | (i211 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke3 = borderStroke2;
                    shape2 = shapeM12034e;
                    scrollState2 = scrollStateM4209c;
                    j4 = jM12030a;
                    z8 = z6;
                    f6 = f5;
                    f7 = fM12035f;
                    z9 = z13;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11698b(Composer composer2, int i212) {
                            this.f17881g.m11692b(z2, function0, modifier3, scrollState2, z9, z8, shape2, j4, f7, f6, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11698b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 384;
            modifier2 = modifier;
            if ((i3 & 3072) != 0) {
                i6 |= ((i5 & 8) == 0 || !composerMo14944y.mo14935p(scrollState)) ? 1024 : C13781a.f101803n;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i6 |= i10;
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
            if ((i3 & 12582912) == 0) {
                jM12030a = j3;
                if ((i5 & 128) == 0) {
                    i22 = 4194304;
                } else {
                    i22 = 4194304;
                }
                i6 |= i22;
            } else {
                jM12030a = j3;
            }
            i11 = i5 & 256;
            if (i11 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i6 |= i12;
            }
            i13 = i5 & 512;
            if (i13 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i14;
            }
            i15 = i5 & 1024;
            if (i15 != 0) {
                i16 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14935p(borderStroke)) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i4 | i17;
            } else {
                i16 = i4;
            }
            if ((i5 & C13781a.f101803n) != 0) {
                i16 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i16 |= i18;
            }
            i19 = i16;
            if ((i5 & 4096) != 0) {
                if ((i4 & 384) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i20 = 256;
                    } else {
                        i20 = 128;
                    }
                    i19 |= i20;
                }
                if ((i6 & 306775187) != 306775186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    }
                    composerMo14944y.mo14903F();
                    boolean z14 = z7;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                    }
                    int i212 = i21 & 8190;
                    int i213 = i21 >> 3;
                    m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i212 | (57344 & i213) | (458752 & i213) | (3670016 & i213) | (29360128 & i213) | (i213 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke3 = borderStroke2;
                    shape2 = shapeM12034e;
                    scrollState2 = scrollStateM4209c;
                    j4 = jM12030a;
                    z8 = z6;
                    f6 = f5;
                    f7 = fM12035f;
                    z9 = z14;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    }
                    composerMo14944y.mo14903F();
                    boolean z15 = z7;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                    }
                    int i214 = i21 & 8190;
                    int i215 = i21 >> 3;
                    m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i214 | (57344 & i215) | (458752 & i215) | (3670016 & i215) | (29360128 & i215) | (i215 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke3 = borderStroke2;
                    shape2 = shapeM12034e;
                    scrollState2 = scrollStateM4209c;
                    j4 = jM12030a;
                    z8 = z6;
                    f6 = f5;
                    f7 = fM12035f;
                    z9 = z15;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11698b(Composer composer2, int i216) {
                            this.f17881g.m11692b(z2, function0, modifier3, scrollState2, z9, z8, shape2, j4, f7, f6, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11698b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i19 |= 384;
            if ((i6 & 306775187) != 306775186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                }
                composerMo14944y.mo14903F();
                boolean z16 = z7;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                }
                int i216 = i21 & 8190;
                int i217 = i21 >> 3;
                m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i216 | (57344 & i217) | (458752 & i217) | (3670016 & i217) | (29360128 & i217) | (i217 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke3 = borderStroke2;
                shape2 = shapeM12034e;
                scrollState2 = scrollStateM4209c;
                j4 = jM12030a;
                z8 = z6;
                f6 = f5;
                f7 = fM12035f;
                z9 = z16;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                }
                composerMo14944y.mo14903F();
                boolean z17 = z7;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                }
                int i218 = i21 & 8190;
                int i219 = i21 >> 3;
                m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i218 | (57344 & i219) | (458752 & i219) | (3670016 & i219) | (29360128 & i219) | (i219 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke3 = borderStroke2;
                shape2 = shapeM12034e;
                scrollState2 = scrollStateM4209c;
                j4 = jM12030a;
                z8 = z6;
                f6 = f5;
                f7 = fM12035f;
                z9 = z17;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11698b(Composer composer2, int i2110) {
                        this.f17881g.m11692b(z2, function0, modifier3, scrollState2, z9, z8, shape2, j4, f7, f6, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11698b((Composer) obj, ((Number) obj2).intValue());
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
            if ((i3 & 3072) != 0) {
                i6 |= ((i5 & 8) == 0 || !composerMo14944y.mo14935p(scrollState)) ? 1024 : C13781a.f101803n;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i6 |= i10;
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
            if ((i3 & 12582912) == 0) {
                jM12030a = j3;
                if ((i5 & 128) == 0) {
                    i22 = 4194304;
                } else {
                    i22 = 4194304;
                }
                i6 |= i22;
            } else {
                jM12030a = j3;
            }
            i11 = i5 & 256;
            if (i11 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i6 |= i12;
            }
            i13 = i5 & 512;
            if (i13 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i14;
            }
            i15 = i5 & 1024;
            if (i15 != 0) {
                i16 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14935p(borderStroke)) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i4 | i17;
            } else {
                i16 = i4;
            }
            if ((i5 & C13781a.f101803n) != 0) {
                i16 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i16 |= i18;
            }
            i19 = i16;
            if ((i5 & 4096) != 0) {
                if ((i4 & 384) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i20 = 256;
                    } else {
                        i20 = 128;
                    }
                    i19 |= i20;
                }
                if ((i6 & 306775187) != 306775186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    }
                    composerMo14944y.mo14903F();
                    boolean z18 = z7;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                    }
                    int i2110 = i21 & 8190;
                    int i2111 = i21 >> 3;
                    m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i2110 | (57344 & i2111) | (458752 & i2111) | (3670016 & i2111) | (29360128 & i2111) | (i2111 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke3 = borderStroke2;
                    shape2 = shapeM12034e;
                    scrollState2 = scrollStateM4209c;
                    j4 = jM12030a;
                    z8 = z6;
                    f6 = f5;
                    f7 = fM12035f;
                    z9 = z18;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState;
                        }
                        if ((i5 & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i9 == 0) {
                        }
                        if ((i5 & 64) != 0) {
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -3670017;
                        }
                        if ((i5 & 128) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                            i6 &= -29360129;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i21 = i6;
                            borderStroke2 = null;
                            f5 = fM12033d;
                            z7 = z5;
                        } else {
                            f5 = fM12033d;
                            i21 = i6;
                            z7 = z5;
                            borderStroke2 = borderStroke;
                        }
                    }
                    composerMo14944y.mo14903F();
                    boolean z19 = z7;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                    }
                    int i2112 = i21 & 8190;
                    int i2113 = i21 >> 3;
                    m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i2112 | (57344 & i2113) | (458752 & i2113) | (3670016 & i2113) | (29360128 & i2113) | (i2113 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke3 = borderStroke2;
                    shape2 = shapeM12034e;
                    scrollState2 = scrollStateM4209c;
                    j4 = jM12030a;
                    z8 = z6;
                    f6 = f5;
                    f7 = fM12035f;
                    z9 = z19;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11698b(Composer composer2, int i2114) {
                            this.f17881g.m11692b(z2, function0, modifier3, scrollState2, z9, z8, shape2, j4, f7, f6, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11698b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i19 |= 384;
            if ((i6 & 306775187) != 306775186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                }
                composerMo14944y.mo14903F();
                boolean z110 = z7;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                }
                int i2114 = i21 & 8190;
                int i2115 = i21 >> 3;
                m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i2114 | (57344 & i2115) | (458752 & i2115) | (3670016 & i2115) | (29360128 & i2115) | (i2115 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke3 = borderStroke2;
                shape2 = shapeM12034e;
                scrollState2 = scrollStateM4209c;
                j4 = jM12030a;
                z8 = z6;
                f6 = f5;
                f7 = fM12035f;
                z9 = z110;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                }
                composerMo14944y.mo14903F();
                boolean z111 = z7;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                }
                int i2116 = i21 & 8190;
                int i2117 = i21 >> 3;
                m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i2116 | (57344 & i2117) | (458752 & i2117) | (3670016 & i2117) | (29360128 & i2117) | (i2117 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke3 = borderStroke2;
                shape2 = shapeM12034e;
                scrollState2 = scrollStateM4209c;
                j4 = jM12030a;
                z8 = z6;
                f6 = f5;
                f7 = fM12035f;
                z9 = z111;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11698b(Composer composer2, int i2118) {
                        this.f17881g.m11692b(z2, function0, modifier3, scrollState2, z9, z8, shape2, j4, f7, f6, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11698b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        modifier2 = modifier;
        if ((i3 & 3072) != 0) {
            i6 |= ((i5 & 8) == 0 || !composerMo14944y.mo14935p(scrollState)) ? 1024 : C13781a.f101803n;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            i6 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14938s(z4)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i6 |= i10;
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
        if ((i3 & 12582912) == 0) {
            jM12030a = j3;
            if ((i5 & 128) == 0) {
                i22 = 4194304;
            } else {
                i22 = 4194304;
            }
            i6 |= i22;
        } else {
            jM12030a = j3;
        }
        i11 = i5 & 256;
        if (i11 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i6 |= i12;
        }
        i13 = i5 & 512;
        if (i13 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14939t(f4)) {
                i14 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i14 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i14;
        }
        i15 = i5 & 1024;
        if (i15 != 0) {
            i16 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14935p(borderStroke)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i16 = i4 | i17;
        } else {
            i16 = i4;
        }
        if ((i5 & C13781a.f101803n) != 0) {
            i16 |= 48;
        } else if ((i4 & 48) != 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i16 |= i18;
        }
        i19 = i16;
        if ((i5 & 4096) != 0) {
            if ((i4 & 384) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i20 = 256;
                } else {
                    i20 = 128;
                }
                i19 |= i20;
            }
            if ((i6 & 306775187) != 306775186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                }
                composerMo14944y.mo14903F();
                boolean z112 = z7;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                }
                int i2118 = i21 & 8190;
                int i2119 = i21 >> 3;
                m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i2118 | (57344 & i2119) | (458752 & i2119) | (3670016 & i2119) | (29360128 & i2119) | (i2119 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke3 = borderStroke2;
                shape2 = shapeM12034e;
                scrollState2 = scrollStateM4209c;
                j4 = jM12030a;
                z8 = z6;
                f6 = f5;
                f7 = fM12035f;
                z9 = z112;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState;
                    }
                    if ((i5 & 16) != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i9 == 0) {
                    }
                    if ((i5 & 64) != 0) {
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -3670017;
                    }
                    if ((i5 & 128) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                        i6 &= -29360129;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i21 = i6;
                        borderStroke2 = null;
                        f5 = fM12033d;
                        z7 = z5;
                    } else {
                        f5 = fM12033d;
                        i21 = i6;
                        z7 = z5;
                        borderStroke2 = borderStroke;
                    }
                }
                composerMo14944y.mo14903F();
                boolean z113 = z7;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
                }
                int i21110 = i21 & 8190;
                int i21111 = i21 >> 3;
                m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i21110 | (57344 & i21111) | (458752 & i21111) | (3670016 & i21111) | (29360128 & i21111) | (i21111 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke3 = borderStroke2;
                shape2 = shapeM12034e;
                scrollState2 = scrollStateM4209c;
                j4 = jM12030a;
                z8 = z6;
                f6 = f5;
                f7 = fM12035f;
                z9 = z113;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11698b(Composer composer2, int i21112) {
                        this.f17881g.m11692b(z2, function0, modifier3, scrollState2, z9, z8, shape2, j4, f7, f6, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11698b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i19 |= 384;
        if ((i6 & 306775187) != 306775186) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -7169;
                } else {
                    scrollStateM4209c = scrollState;
                }
                if ((i5 & 16) != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i9 == 0) {
                }
                if ((i5 & 64) != 0) {
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -3670017;
                }
                if ((i5 & 128) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                    i6 &= -29360129;
                }
                if (i11 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i13 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i15 != 0) {
                    i21 = i6;
                    borderStroke2 = null;
                    f5 = fM12033d;
                    z7 = z5;
                } else {
                    f5 = fM12033d;
                    i21 = i6;
                    z7 = z5;
                    borderStroke2 = borderStroke;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -7169;
                } else {
                    scrollStateM4209c = scrollState;
                }
                if ((i5 & 16) != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i9 == 0) {
                }
                if ((i5 & 64) != 0) {
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -3670017;
                }
                if ((i5 & 128) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                    i6 &= -29360129;
                }
                if (i11 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i13 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i15 != 0) {
                    i21 = i6;
                    borderStroke2 = null;
                    f5 = fM12033d;
                    z7 = z5;
                } else {
                    f5 = fM12033d;
                    i21 = i6;
                    z7 = z5;
                    borderStroke2 = borderStroke;
                }
            }
            composerMo14944y.mo14903F();
            boolean z114 = z7;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
            }
            int i21112 = i21 & 8190;
            int i21113 = i21 >> 3;
            m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i21112 | (57344 & i21113) | (458752 & i21113) | (3670016 & i21113) | (29360128 & i21113) | (i21113 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            borderStroke3 = borderStroke2;
            shape2 = shapeM12034e;
            scrollState2 = scrollStateM4209c;
            j4 = jM12030a;
            z8 = z6;
            f6 = f5;
            f7 = fM12035f;
            z9 = z114;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -7169;
                } else {
                    scrollStateM4209c = scrollState;
                }
                if ((i5 & 16) != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i9 == 0) {
                }
                if ((i5 & 64) != 0) {
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -3670017;
                }
                if ((i5 & 128) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                    i6 &= -29360129;
                }
                if (i11 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i13 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i15 != 0) {
                    i21 = i6;
                    borderStroke2 = null;
                    f5 = fM12033d;
                    z7 = z5;
                } else {
                    f5 = fM12033d;
                    i21 = i6;
                    z7 = z5;
                    borderStroke2 = borderStroke;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -7169;
                } else {
                    scrollStateM4209c = scrollState;
                }
                if ((i5 & 16) != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i9 == 0) {
                }
                if ((i5 & 64) != 0) {
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -3670017;
                }
                if ((i5 & 128) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, 6);
                    i6 &= -29360129;
                }
                if (i11 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i13 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i15 != 0) {
                    i21 = i6;
                    borderStroke2 = null;
                    f5 = fM12033d;
                    z7 = z5;
                } else {
                    f5 = fM12033d;
                    i21 = i6;
                    z7 = z5;
                    borderStroke2 = borderStroke;
                }
            }
            composerMo14944y.mo14903F();
            boolean z115 = z7;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(366140493, i21, i19, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:424)");
            }
            int i21114 = i21 & 8190;
            int i21115 = i21 >> 3;
            m11693c(z2, function0, modifier3, scrollStateM4209c, z6, shapeM12034e, jM12030a, fM12035f, f5, borderStroke2, function3, composerMo14944y, i21114 | (57344 & i21115) | (458752 & i21115) | (3670016 & i21115) | (29360128 & i21115) | (i21115 & 234881024) | ((i19 << 27) & 1879048192), (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            borderStroke3 = borderStroke2;
            shape2 = shapeM12034e;
            scrollState2 = scrollStateM4209c;
            j4 = jM12030a;
            z8 = z6;
            f6 = f5;
            f7 = fM12035f;
            z9 = z115;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11698b(Composer composer2, int i21116) {
                    this.f17881g.m11692b(z2, function0, modifier3, scrollState2, z9, z8, shape2, j4, f7, f6, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11698b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0112  */
    /* JADX WARN: Code duplicated, block: B:102:0x0118  */
    /* JADX WARN: Code duplicated, block: B:104:0x011e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0121  */
    /* JADX WARN: Code duplicated, block: B:109:0x0129  */
    /* JADX WARN: Code duplicated, block: B:110:0x0130  */
    /* JADX WARN: Code duplicated, block: B:112:0x0134  */
    /* JADX WARN: Code duplicated, block: B:114:0x013c  */
    /* JADX WARN: Code duplicated, block: B:115:0x013f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0144  */
    /* JADX WARN: Code duplicated, block: B:120:0x014c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0151  */
    /* JADX WARN: Code duplicated, block: B:124:0x0155  */
    /* JADX WARN: Code duplicated, block: B:126:0x015d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0160  */
    /* JADX WARN: Code duplicated, block: B:129:0x0165  */
    /* JADX WARN: Code duplicated, block: B:132:0x0172  */
    /* JADX WARN: Code duplicated, block: B:138:0x0191  */
    /* JADX WARN: Code duplicated, block: B:140:0x0199  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:155:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:158:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:159:0x01db  */
    /* JADX WARN: Code duplicated, block: B:161:0x01de  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:165:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:169:0x0201  */
    /* JADX WARN: Code duplicated, block: B:171:0x0205  */
    /* JADX WARN: Code duplicated, block: B:172:0x020c  */
    /* JADX WARN: Code duplicated, block: B:174:0x0210  */
    /* JADX WARN: Code duplicated, block: B:175:0x0217  */
    /* JADX WARN: Code duplicated, block: B:177:0x021b  */
    /* JADX WARN: Code duplicated, block: B:178:0x0220  */
    /* JADX WARN: Code duplicated, block: B:181:0x022e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0242  */
    /* JADX WARN: Code duplicated, block: B:187:0x027c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0286  */
    /* JADX WARN: Code duplicated, block: B:193:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:196:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:202:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:203:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:206:0x0306  */
    /* JADX WARN: Code duplicated, block: B:208:0x030c  */
    /* JADX WARN: Code duplicated, block: B:212:0x0383  */
    /* JADX WARN: Code duplicated, block: B:216:0x0399  */
    /* JADX WARN: Code duplicated, block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:94:0x0100  */
    /* JADX WARN: Code duplicated, block: B:95:0x0103  */
    /* JADX WARN: Code duplicated, block: B:99:0x010d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public final void m11693c(final boolean z2, final Function0 function0, Modifier modifier, ScrollState scrollState, boolean z3, Shape shape, long j3, float f3, float f4, BorderStroke borderStroke, final Function3 function3, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        ScrollState scrollState2;
        int i9;
        boolean z4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Modifier modifier3;
        ScrollState scrollStateM4209c;
        int i21;
        Shape shapeM12034e;
        long jM12030a;
        float fM12035f;
        float fM12033d;
        BorderStroke borderStroke2;
        int i22;
        long j4;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableState mutableState;
        View view;
        Density density;
        int i23;
        final BorderStroke borderStroke3;
        int iMo4979a;
        Object objMo14909L2;
        final MutableTransitionState mutableTransitionState;
        Object objMo14909L3;
        final MutableState mutableState2;
        boolean zMo14935p;
        Object objMo14909L4;
        final BorderStroke borderStroke4;
        final float f5;
        final boolean z5;
        final float f6;
        final ScrollState scrollState3;
        final long j5;
        final Modifier modifier4;
        final Shape shape2;
        Object objMo14909L5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i24;
        int i25;
        Composer composerMo14944y = composer.mo14944y(720925481);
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
                if ((i3 & 3072) == 0) {
                    if ((i5 & 8) == 0) {
                        scrollState2 = scrollState;
                        int i26 = composerMo14944y.mo14935p(scrollState2) ? C13781a.f101803n : 1024;
                        i6 |= i26;
                    } else {
                        scrollState2 = scrollState;
                    }
                    i6 |= i26;
                } else {
                    scrollState2 = scrollState;
                }
                i9 = i5 & 16;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        z4 = z3;
                        if (composerMo14944y.mo14938s(z4)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i6 |= i10;
                    }
                    if ((i3 & 196608) != 0) {
                        if ((i5 & 32) == 0 || !composerMo14944y.mo14935p(shape)) {
                            i25 = 65536;
                        } else {
                            i25 = 131072;
                        }
                        i6 |= i25;
                    }
                    if ((i3 & 1572864) != 0) {
                        if ((i5 & 64) == 0 || !composerMo14944y.mo14941v(j3)) {
                            i24 = 524288;
                        } else {
                            i24 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        }
                        i6 |= i24;
                    }
                    i11 = i5 & 128;
                    if (i11 != 0) {
                        i6 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 256;
                    if (i13 != 0) {
                        i6 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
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
                        if (composerMo14944y.mo14935p(borderStroke)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i16;
                    }
                    if ((i5 & 1024) != 0) {
                        i17 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i18 = 4;
                        } else {
                            i18 = 2;
                        }
                        i17 = i4 | i18;
                    } else {
                        i17 = i4;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i17 |= 48;
                    } else if ((i4 & 48) != 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i19 = 32;
                        } else {
                            i19 = 16;
                        }
                        i17 |= i19;
                    }
                    i20 = i17;
                    if ((i6 & 306783379) != 306783378 && (i20 & 19) == 18 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        shape2 = shape;
                        j5 = j3;
                        borderStroke4 = borderStroke;
                        modifier4 = modifier2;
                        scrollState3 = scrollState2;
                        z5 = z4;
                        f6 = f3;
                        f5 = f4;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i7 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if ((i5 & 8) != 0) {
                                scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                                i6 &= -7169;
                            } else {
                                scrollStateM4209c = scrollState2;
                            }
                            if (i9 != 0) {
                                z4 = true;
                            }
                            if ((i5 & 32) != 0) {
                                i21 = 6;
                                shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                                i6 &= -458753;
                            } else {
                                i21 = 6;
                                shapeM12034e = shape;
                            }
                            if ((i5 & 64) != 0) {
                                jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                                i6 &= -3670017;
                            } else {
                                jM12030a = j3;
                            }
                            if (i11 != 0) {
                                fM12035f = MenuDefaults.f18435a.m12035f();
                            } else {
                                fM12035f = f3;
                            }
                            if (i13 != 0) {
                                fM12033d = MenuDefaults.f18435a.m12033d();
                            } else {
                                fM12033d = f4;
                            }
                            if (i15 != 0) {
                                i22 = i6;
                                j4 = jM12030a;
                                borderStroke2 = null;
                            } else {
                                borderStroke2 = borderStroke;
                                i22 = i6;
                                j4 = jM12030a;
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & 8) != 0) {
                                i6 &= -7169;
                            }
                            if ((i5 & 32) != 0) {
                                i6 &= -458753;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                            }
                            fM12035f = f3;
                            fM12033d = f4;
                            i22 = i6;
                            modifier3 = modifier2;
                            scrollStateM4209c = scrollState2;
                            shapeM12034e = shape;
                            j4 = j3;
                            borderStroke2 = borderStroke;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        i23 = i22;
                        borderStroke3 = borderStroke2;
                        iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                        composerMo14944y.mo14936q(321499814);
                        if (z2) {
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168207invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168207invoke() {
                                        mutableState.setValue(Unit.f175455a);
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                        }
                        composerMo14944y.mo14933n();
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableTransitionState = (MutableTransitionState) objMo14909L2;
                        mutableTransitionState.m3432h(Boolean.valueOf(z2));
                        if (!((Boolean) mutableTransitionState.mo3427a()).booleanValue() || ((Boolean) mutableTransitionState.mo3428b()).booleanValue()) {
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            mutableState2 = (MutableState) objMo14909L3;
                            zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (zMo14935p || objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11700b(IntRect intRect, IntRect intRect2) {
                                        mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11700b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                }, 8, null);
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            final Modifier modifier5 = modifier3;
                            final boolean z6 = z4;
                            final ScrollState scrollState4 = scrollStateM4209c;
                            final Shape shape3 = shapeM12034e;
                            final long j6 = j4;
                            final float f7 = fM12035f;
                            final float f8 = fM12033d;
                            AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11696b(Composer composer2, int i27) {
                                    if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                    }
                                    MenuKt.m12042a(this.f17854g.mo11694d(modifier5, z6), mutableTransitionState, mutableState2, scrollState4, shape3, j6, f7, f8, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11696b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                        } else {
                            fM12033d = fM12033d;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        borderStroke4 = borderStroke3;
                        f5 = fM12033d;
                        z5 = z4;
                        Shape shape4 = shapeM12034e;
                        f6 = fM12035f;
                        scrollState3 = scrollStateM4209c;
                        j5 = j4;
                        modifier4 = modifier3;
                        shape2 = shape4;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11697b(Composer composer2, int i27) {
                                this.f17866g.m11693c(z2, function0, modifier4, scrollState3, z5, shape2, j5, f6, f5, borderStroke4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11697b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                z4 = z3;
                if ((i3 & 196608) != 0) {
                    if ((i5 & 32) == 0) {
                        i25 = 65536;
                    } else {
                        i25 = 65536;
                    }
                    i6 |= i25;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i24 = 524288;
                    } else {
                        i24 = 524288;
                    }
                    i6 |= i24;
                }
                i11 = i5 & 128;
                if (i11 != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 256;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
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
                    if (composerMo14944y.mo14935p(borderStroke)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                if ((i5 & 1024) != 0) {
                    i17 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i4 | i18;
                } else {
                    i17 = i4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i17 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i19 = 32;
                    } else {
                        i19 = 16;
                    }
                    i17 |= i19;
                }
                i20 = i17;
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    i23 = i22;
                    borderStroke3 = borderStroke2;
                    iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                    composerMo14944y.mo14936q(321499814);
                    if (z2) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168207invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168207invoke() {
                                    mutableState.setValue(Unit.f175455a);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L2;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier6 = modifier3;
                        final boolean z7 = z4;
                        final ScrollState scrollState5 = scrollStateM4209c;
                        final Shape shape5 = shapeM12034e;
                        final long j7 = j4;
                        final float f9 = fM12035f;
                        final float f10 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier6, z7), mutableTransitionState, mutableState2, scrollState5, shape5, j7, f9, f10, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    } else {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier7 = modifier3;
                        final boolean z8 = z4;
                        final ScrollState scrollState6 = scrollStateM4209c;
                        final Shape shape6 = shapeM12034e;
                        final long j8 = j4;
                        final float f11 = fM12035f;
                        final float f12 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier7, z8), mutableTransitionState, mutableState2, scrollState6, shape6, j8, f11, f12, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke4 = borderStroke3;
                    f5 = fM12033d;
                    z5 = z4;
                    Shape shape7 = shapeM12034e;
                    f6 = fM12035f;
                    scrollState3 = scrollStateM4209c;
                    j5 = j4;
                    modifier4 = modifier3;
                    shape2 = shape7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    i23 = i22;
                    borderStroke3 = borderStroke2;
                    iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                    composerMo14944y.mo14936q(321499814);
                    if (z2) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168207invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168207invoke() {
                                    mutableState.setValue(Unit.f175455a);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L2;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier8 = modifier3;
                        final boolean z9 = z4;
                        final ScrollState scrollState7 = scrollStateM4209c;
                        final Shape shape8 = shapeM12034e;
                        final long j9 = j4;
                        final float f13 = fM12035f;
                        final float f14 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier8, z9), mutableTransitionState, mutableState2, scrollState7, shape8, j9, f13, f14, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    } else {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier9 = modifier3;
                        final boolean z10 = z4;
                        final ScrollState scrollState8 = scrollStateM4209c;
                        final Shape shape9 = shapeM12034e;
                        final long j10 = j4;
                        final float f15 = fM12035f;
                        final float f16 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier9, z10), mutableTransitionState, mutableState2, scrollState8, shape9, j10, f15, f16, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke4 = borderStroke3;
                    f5 = fM12033d;
                    z5 = z4;
                    Shape shape10 = shapeM12034e;
                    f6 = fM12035f;
                    scrollState3 = scrollStateM4209c;
                    j5 = j4;
                    modifier4 = modifier3;
                    shape2 = shape10;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11697b(Composer composer2, int i27) {
                            this.f17866g.m11693c(z2, function0, modifier4, scrollState3, z5, shape2, j5, f6, f5, borderStroke4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11697b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 384;
            modifier2 = modifier;
            if ((i3 & 3072) == 0) {
                if ((i5 & 8) == 0) {
                    scrollState2 = scrollState;
                    if (composerMo14944y.mo14935p(scrollState2)) {
                    }
                    i6 |= i26;
                } else {
                    scrollState2 = scrollState;
                }
                i6 |= i26;
            } else {
                scrollState2 = scrollState;
            }
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i6 |= i10;
                }
                if ((i3 & 196608) != 0) {
                    if ((i5 & 32) == 0) {
                        i25 = 65536;
                    } else {
                        i25 = 65536;
                    }
                    i6 |= i25;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i24 = 524288;
                    } else {
                        i24 = 524288;
                    }
                    i6 |= i24;
                }
                i11 = i5 & 128;
                if (i11 != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 256;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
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
                    if (composerMo14944y.mo14935p(borderStroke)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                if ((i5 & 1024) != 0) {
                    i17 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i4 | i18;
                } else {
                    i17 = i4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i17 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i19 = 32;
                    } else {
                        i19 = 16;
                    }
                    i17 |= i19;
                }
                i20 = i17;
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    i23 = i22;
                    borderStroke3 = borderStroke2;
                    iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                    composerMo14944y.mo14936q(321499814);
                    if (z2) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168207invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168207invoke() {
                                    mutableState.setValue(Unit.f175455a);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L2;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier10 = modifier3;
                        final boolean z11 = z4;
                        final ScrollState scrollState9 = scrollStateM4209c;
                        final Shape shape11 = shapeM12034e;
                        final long j11 = j4;
                        final float f17 = fM12035f;
                        final float f18 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier10, z11), mutableTransitionState, mutableState2, scrollState9, shape11, j11, f17, f18, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    } else {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier11 = modifier3;
                        final boolean z12 = z4;
                        final ScrollState scrollState10 = scrollStateM4209c;
                        final Shape shape12 = shapeM12034e;
                        final long j12 = j4;
                        final float f19 = fM12035f;
                        final float f110 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier11, z12), mutableTransitionState, mutableState2, scrollState10, shape12, j12, f19, f110, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke4 = borderStroke3;
                    f5 = fM12033d;
                    z5 = z4;
                    Shape shape13 = shapeM12034e;
                    f6 = fM12035f;
                    scrollState3 = scrollStateM4209c;
                    j5 = j4;
                    modifier4 = modifier3;
                    shape2 = shape13;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    i23 = i22;
                    borderStroke3 = borderStroke2;
                    iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                    composerMo14944y.mo14936q(321499814);
                    if (z2) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168207invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168207invoke() {
                                    mutableState.setValue(Unit.f175455a);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L2;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier12 = modifier3;
                        final boolean z13 = z4;
                        final ScrollState scrollState11 = scrollStateM4209c;
                        final Shape shape14 = shapeM12034e;
                        final long j13 = j4;
                        final float f111 = fM12035f;
                        final float f112 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier12, z13), mutableTransitionState, mutableState2, scrollState11, shape14, j13, f111, f112, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    } else {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier13 = modifier3;
                        final boolean z14 = z4;
                        final ScrollState scrollState12 = scrollStateM4209c;
                        final Shape shape15 = shapeM12034e;
                        final long j14 = j4;
                        final float f113 = fM12035f;
                        final float f114 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier13, z14), mutableTransitionState, mutableState2, scrollState12, shape15, j14, f113, f114, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke4 = borderStroke3;
                    f5 = fM12033d;
                    z5 = z4;
                    Shape shape16 = shapeM12034e;
                    f6 = fM12035f;
                    scrollState3 = scrollStateM4209c;
                    j5 = j4;
                    modifier4 = modifier3;
                    shape2 = shape16;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11697b(Composer composer2, int i27) {
                            this.f17866g.m11693c(z2, function0, modifier4, scrollState3, z5, shape2, j5, f6, f5, borderStroke4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11697b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            z4 = z3;
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i25 = 65536;
                } else {
                    i25 = 65536;
                }
                i6 |= i25;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i24 = 524288;
                } else {
                    i24 = 524288;
                }
                i6 |= i24;
            }
            i11 = i5 & 128;
            if (i11 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i6 |= i12;
            }
            i13 = i5 & 256;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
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
                if (composerMo14944y.mo14935p(borderStroke)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((i5 & 1024) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i5 & C13781a.f101803n) != 0) {
                i17 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i19 = 32;
                } else {
                    i19 = 16;
                }
                i17 |= i19;
            }
            i20 = i17;
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                i23 = i22;
                borderStroke3 = borderStroke2;
                iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                composerMo14944y.mo14936q(321499814);
                if (z2) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168207invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168207invoke() {
                                mutableState.setValue(Unit.f175455a);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                }
                composerMo14944y.mo14933n();
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L2;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier14 = modifier3;
                    final boolean z15 = z4;
                    final ScrollState scrollState13 = scrollStateM4209c;
                    final Shape shape17 = shapeM12034e;
                    final long j15 = j4;
                    final float f115 = fM12035f;
                    final float f116 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier14, z15), mutableTransitionState, mutableState2, scrollState13, shape17, j15, f115, f116, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                } else {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier15 = modifier3;
                    final boolean z16 = z4;
                    final ScrollState scrollState14 = scrollStateM4209c;
                    final Shape shape18 = shapeM12034e;
                    final long j16 = j4;
                    final float f117 = fM12035f;
                    final float f118 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier15, z16), mutableTransitionState, mutableState2, scrollState14, shape18, j16, f117, f118, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke4 = borderStroke3;
                f5 = fM12033d;
                z5 = z4;
                Shape shape19 = shapeM12034e;
                f6 = fM12035f;
                scrollState3 = scrollStateM4209c;
                j5 = j4;
                modifier4 = modifier3;
                shape2 = shape19;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                i23 = i22;
                borderStroke3 = borderStroke2;
                iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                composerMo14944y.mo14936q(321499814);
                if (z2) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168207invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168207invoke() {
                                mutableState.setValue(Unit.f175455a);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                }
                composerMo14944y.mo14933n();
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L2;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier16 = modifier3;
                    final boolean z17 = z4;
                    final ScrollState scrollState15 = scrollStateM4209c;
                    final Shape shape110 = shapeM12034e;
                    final long j17 = j4;
                    final float f119 = fM12035f;
                    final float f1110 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier16, z17), mutableTransitionState, mutableState2, scrollState15, shape110, j17, f119, f1110, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                } else {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier17 = modifier3;
                    final boolean z18 = z4;
                    final ScrollState scrollState16 = scrollStateM4209c;
                    final Shape shape111 = shapeM12034e;
                    final long j18 = j4;
                    final float f1111 = fM12035f;
                    final float f1112 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier17, z18), mutableTransitionState, mutableState2, scrollState16, shape111, j18, f1111, f1112, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke4 = borderStroke3;
                f5 = fM12033d;
                z5 = z4;
                Shape shape112 = shapeM12034e;
                f6 = fM12035f;
                scrollState3 = scrollStateM4209c;
                j5 = j4;
                modifier4 = modifier3;
                shape2 = shape112;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11697b(Composer composer2, int i27) {
                        this.f17866g.m11693c(z2, function0, modifier4, scrollState3, z5, shape2, j5, f6, f5, borderStroke4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11697b((Composer) obj, ((Number) obj2).intValue());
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
            if ((i3 & 3072) == 0) {
                if ((i5 & 8) == 0) {
                    scrollState2 = scrollState;
                    if (composerMo14944y.mo14935p(scrollState2)) {
                    }
                    i6 |= i26;
                } else {
                    scrollState2 = scrollState;
                }
                i6 |= i26;
            } else {
                scrollState2 = scrollState;
            }
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i6 |= i10;
                }
                if ((i3 & 196608) != 0) {
                    if ((i5 & 32) == 0) {
                        i25 = 65536;
                    } else {
                        i25 = 65536;
                    }
                    i6 |= i25;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i24 = 524288;
                    } else {
                        i24 = 524288;
                    }
                    i6 |= i24;
                }
                i11 = i5 & 128;
                if (i11 != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 256;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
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
                    if (composerMo14944y.mo14935p(borderStroke)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                if ((i5 & 1024) != 0) {
                    i17 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i4 | i18;
                } else {
                    i17 = i4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i17 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i19 = 32;
                    } else {
                        i19 = 16;
                    }
                    i17 |= i19;
                }
                i20 = i17;
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    i23 = i22;
                    borderStroke3 = borderStroke2;
                    iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                    composerMo14944y.mo14936q(321499814);
                    if (z2) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168207invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168207invoke() {
                                    mutableState.setValue(Unit.f175455a);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L2;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier18 = modifier3;
                        final boolean z19 = z4;
                        final ScrollState scrollState17 = scrollStateM4209c;
                        final Shape shape113 = shapeM12034e;
                        final long j19 = j4;
                        final float f1113 = fM12035f;
                        final float f1114 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier18, z19), mutableTransitionState, mutableState2, scrollState17, shape113, j19, f1113, f1114, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    } else {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier19 = modifier3;
                        final boolean z110 = z4;
                        final ScrollState scrollState18 = scrollStateM4209c;
                        final Shape shape114 = shapeM12034e;
                        final long j110 = j4;
                        final float f1115 = fM12035f;
                        final float f1116 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier19, z110), mutableTransitionState, mutableState2, scrollState18, shape114, j110, f1115, f1116, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke4 = borderStroke3;
                    f5 = fM12033d;
                    z5 = z4;
                    Shape shape115 = shapeM12034e;
                    f6 = fM12035f;
                    scrollState3 = scrollStateM4209c;
                    j5 = j4;
                    modifier4 = modifier3;
                    shape2 = shape115;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 8) != 0) {
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                            i6 &= -7169;
                        } else {
                            scrollStateM4209c = scrollState2;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            i21 = 6;
                            shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                            i6 &= -458753;
                        } else {
                            i21 = 6;
                            shapeM12034e = shape;
                        }
                        if ((i5 & 64) != 0) {
                            jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                            i6 &= -3670017;
                        } else {
                            jM12030a = j3;
                        }
                        if (i11 != 0) {
                            fM12035f = MenuDefaults.f18435a.m12035f();
                        } else {
                            fM12035f = f3;
                        }
                        if (i13 != 0) {
                            fM12033d = MenuDefaults.f18435a.m12033d();
                        } else {
                            fM12033d = f4;
                        }
                        if (i15 != 0) {
                            i22 = i6;
                            j4 = jM12030a;
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                            i22 = i6;
                            j4 = jM12030a;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    i23 = i22;
                    borderStroke3 = borderStroke2;
                    iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                    composerMo14944y.mo14936q(321499814);
                    if (z2) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168207invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168207invoke() {
                                    mutableState.setValue(Unit.f175455a);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L2;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier110 = modifier3;
                        final boolean z111 = z4;
                        final ScrollState scrollState19 = scrollStateM4209c;
                        final Shape shape116 = shapeM12034e;
                        final long j111 = j4;
                        final float f1117 = fM12035f;
                        final float f1118 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier110, z111), mutableTransitionState, mutableState2, scrollState19, shape116, j111, f1117, f1118, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    } else {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableState2 = (MutableState) objMo14909L3;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11700b(IntRect intRect, IntRect intRect2) {
                                    mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11700b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            }, 8, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        final Modifier modifier111 = modifier3;
                        final boolean z112 = z4;
                        final ScrollState scrollState110 = scrollStateM4209c;
                        final Shape shape117 = shapeM12034e;
                        final long j112 = j4;
                        final float f1119 = fM12035f;
                        final float f11110 = fM12033d;
                        AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11696b(Composer composer2, int i27) {
                                if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                                }
                                MenuKt.m12042a(this.f17854g.mo11694d(modifier111, z112), mutableTransitionState, mutableState2, scrollState110, shape117, j112, f1119, f11110, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11696b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    borderStroke4 = borderStroke3;
                    f5 = fM12033d;
                    z5 = z4;
                    Shape shape118 = shapeM12034e;
                    f6 = fM12035f;
                    scrollState3 = scrollStateM4209c;
                    j5 = j4;
                    modifier4 = modifier3;
                    shape2 = shape118;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11697b(Composer composer2, int i27) {
                            this.f17866g.m11693c(z2, function0, modifier4, scrollState3, z5, shape2, j5, f6, f5, borderStroke4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11697b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            z4 = z3;
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i25 = 65536;
                } else {
                    i25 = 65536;
                }
                i6 |= i25;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i24 = 524288;
                } else {
                    i24 = 524288;
                }
                i6 |= i24;
            }
            i11 = i5 & 128;
            if (i11 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i6 |= i12;
            }
            i13 = i5 & 256;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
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
                if (composerMo14944y.mo14935p(borderStroke)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((i5 & 1024) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i5 & C13781a.f101803n) != 0) {
                i17 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i19 = 32;
                } else {
                    i19 = 16;
                }
                i17 |= i19;
            }
            i20 = i17;
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                i23 = i22;
                borderStroke3 = borderStroke2;
                iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                composerMo14944y.mo14936q(321499814);
                if (z2) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168207invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168207invoke() {
                                mutableState.setValue(Unit.f175455a);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                }
                composerMo14944y.mo14933n();
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L2;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier112 = modifier3;
                    final boolean z113 = z4;
                    final ScrollState scrollState111 = scrollStateM4209c;
                    final Shape shape119 = shapeM12034e;
                    final long j113 = j4;
                    final float f11111 = fM12035f;
                    final float f11112 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier112, z113), mutableTransitionState, mutableState2, scrollState111, shape119, j113, f11111, f11112, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                } else {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier113 = modifier3;
                    final boolean z114 = z4;
                    final ScrollState scrollState112 = scrollStateM4209c;
                    final Shape shape1110 = shapeM12034e;
                    final long j114 = j4;
                    final float f11113 = fM12035f;
                    final float f11114 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier113, z114), mutableTransitionState, mutableState2, scrollState112, shape1110, j114, f11113, f11114, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke4 = borderStroke3;
                f5 = fM12033d;
                z5 = z4;
                Shape shape1111 = shapeM12034e;
                f6 = fM12035f;
                scrollState3 = scrollStateM4209c;
                j5 = j4;
                modifier4 = modifier3;
                shape2 = shape1111;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                i23 = i22;
                borderStroke3 = borderStroke2;
                iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                composerMo14944y.mo14936q(321499814);
                if (z2) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168207invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168207invoke() {
                                mutableState.setValue(Unit.f175455a);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                }
                composerMo14944y.mo14933n();
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L2;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier114 = modifier3;
                    final boolean z115 = z4;
                    final ScrollState scrollState113 = scrollStateM4209c;
                    final Shape shape1112 = shapeM12034e;
                    final long j115 = j4;
                    final float f11115 = fM12035f;
                    final float f11116 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier114, z115), mutableTransitionState, mutableState2, scrollState113, shape1112, j115, f11115, f11116, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                } else {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier115 = modifier3;
                    final boolean z116 = z4;
                    final ScrollState scrollState114 = scrollStateM4209c;
                    final Shape shape1113 = shapeM12034e;
                    final long j116 = j4;
                    final float f11117 = fM12035f;
                    final float f11118 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier115, z116), mutableTransitionState, mutableState2, scrollState114, shape1113, j116, f11117, f11118, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke4 = borderStroke3;
                f5 = fM12033d;
                z5 = z4;
                Shape shape1114 = shapeM12034e;
                f6 = fM12035f;
                scrollState3 = scrollStateM4209c;
                j5 = j4;
                modifier4 = modifier3;
                shape2 = shape1114;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11697b(Composer composer2, int i27) {
                        this.f17866g.m11693c(z2, function0, modifier4, scrollState3, z5, shape2, j5, f6, f5, borderStroke4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11697b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        modifier2 = modifier;
        if ((i3 & 3072) == 0) {
            if ((i5 & 8) == 0) {
                scrollState2 = scrollState;
                if (composerMo14944y.mo14935p(scrollState2)) {
                }
                i6 |= i26;
            } else {
                scrollState2 = scrollState;
            }
            i6 |= i26;
        } else {
            scrollState2 = scrollState;
        }
        i9 = i5 & 16;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                z4 = z3;
                if (composerMo14944y.mo14938s(z4)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i6 |= i10;
            }
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i25 = 65536;
                } else {
                    i25 = 65536;
                }
                i6 |= i25;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i24 = 524288;
                } else {
                    i24 = 524288;
                }
                i6 |= i24;
            }
            i11 = i5 & 128;
            if (i11 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i6 |= i12;
            }
            i13 = i5 & 256;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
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
                if (composerMo14944y.mo14935p(borderStroke)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((i5 & 1024) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i5 & C13781a.f101803n) != 0) {
                i17 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i19 = 32;
                } else {
                    i19 = 16;
                }
                i17 |= i19;
            }
            i20 = i17;
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                i23 = i22;
                borderStroke3 = borderStroke2;
                iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                composerMo14944y.mo14936q(321499814);
                if (z2) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168207invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168207invoke() {
                                mutableState.setValue(Unit.f175455a);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                }
                composerMo14944y.mo14933n();
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L2;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier116 = modifier3;
                    final boolean z117 = z4;
                    final ScrollState scrollState115 = scrollStateM4209c;
                    final Shape shape1115 = shapeM12034e;
                    final long j117 = j4;
                    final float f11119 = fM12035f;
                    final float f111110 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier116, z117), mutableTransitionState, mutableState2, scrollState115, shape1115, j117, f11119, f111110, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                } else {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier117 = modifier3;
                    final boolean z118 = z4;
                    final ScrollState scrollState116 = scrollStateM4209c;
                    final Shape shape1116 = shapeM12034e;
                    final long j118 = j4;
                    final float f111111 = fM12035f;
                    final float f111112 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier117, z118), mutableTransitionState, mutableState2, scrollState116, shape1116, j118, f111111, f111112, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke4 = borderStroke3;
                f5 = fM12033d;
                z5 = z4;
                Shape shape1117 = shapeM12034e;
                f6 = fM12035f;
                scrollState3 = scrollStateM4209c;
                j5 = j4;
                modifier4 = modifier3;
                shape2 = shape1117;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 8) != 0) {
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        i6 &= -7169;
                    } else {
                        scrollStateM4209c = scrollState2;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        i21 = 6;
                        shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                        i6 &= -458753;
                    } else {
                        i21 = 6;
                        shapeM12034e = shape;
                    }
                    if ((i5 & 64) != 0) {
                        jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                        i6 &= -3670017;
                    } else {
                        jM12030a = j3;
                    }
                    if (i11 != 0) {
                        fM12035f = MenuDefaults.f18435a.m12035f();
                    } else {
                        fM12035f = f3;
                    }
                    if (i13 != 0) {
                        fM12033d = MenuDefaults.f18435a.m12033d();
                    } else {
                        fM12033d = f4;
                    }
                    if (i15 != 0) {
                        i22 = i6;
                        j4 = jM12030a;
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                        i22 = i6;
                        j4 = jM12030a;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                i23 = i22;
                borderStroke3 = borderStroke2;
                iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
                composerMo14944y.mo14936q(321499814);
                if (z2) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168207invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168207invoke() {
                                mutableState.setValue(Unit.f175455a);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
                }
                composerMo14944y.mo14933n();
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L2;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier118 = modifier3;
                    final boolean z119 = z4;
                    final ScrollState scrollState117 = scrollStateM4209c;
                    final Shape shape1118 = shapeM12034e;
                    final long j119 = j4;
                    final float f111113 = fM12035f;
                    final float f111114 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier118, z119), mutableTransitionState, mutableState2, scrollState117, shape1118, j119, f111113, f111114, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                } else {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableState2 = (MutableState) objMo14909L3;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11700b(IntRect intRect, IntRect intRect2) {
                                mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11700b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        }, 8, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    final Modifier modifier119 = modifier3;
                    final boolean z1110 = z4;
                    final ScrollState scrollState118 = scrollStateM4209c;
                    final Shape shape1119 = shapeM12034e;
                    final long j1110 = j4;
                    final float f111115 = fM12035f;
                    final float f111116 = fM12033d;
                    AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11696b(Composer composer2, int i27) {
                            if ((i27 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                            }
                            MenuKt.m12042a(this.f17854g.mo11694d(modifier119, z1110), mutableTransitionState, mutableState2, scrollState118, shape1119, j1110, f111115, f111116, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11696b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                borderStroke4 = borderStroke3;
                f5 = fM12033d;
                z5 = z4;
                Shape shape11110 = shapeM12034e;
                f6 = fM12035f;
                scrollState3 = scrollStateM4209c;
                j5 = j4;
                modifier4 = modifier3;
                shape2 = shape11110;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11697b(Composer composer2, int i27) {
                        this.f17866g.m11693c(z2, function0, modifier4, scrollState3, z5, shape2, j5, f6, f5, borderStroke4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11697b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        z4 = z3;
        if ((i3 & 196608) != 0) {
            if ((i5 & 32) == 0) {
                i25 = 65536;
            } else {
                i25 = 65536;
            }
            i6 |= i25;
        }
        if ((i3 & 1572864) != 0) {
            if ((i5 & 64) == 0) {
                i24 = 524288;
            } else {
                i24 = 524288;
            }
            i6 |= i24;
        }
        i11 = i5 & 128;
        if (i11 != 0) {
            i6 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i6 |= i12;
        }
        i13 = i5 & 256;
        if (i13 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14939t(f4)) {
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
            if (composerMo14944y.mo14935p(borderStroke)) {
                i16 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i16 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i16;
        }
        if ((i5 & 1024) != 0) {
            i17 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i4 | i18;
        } else {
            i17 = i4;
        }
        if ((i5 & C13781a.f101803n) != 0) {
            i17 |= 48;
        } else if ((i4 & 48) != 0) {
            if (composerMo14944y.mo14935p(this)) {
                i19 = 32;
            } else {
                i19 = 16;
            }
            i17 |= i19;
        }
        i20 = i17;
        if ((i6 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -7169;
                } else {
                    scrollStateM4209c = scrollState2;
                }
                if (i9 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    i21 = 6;
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -458753;
                } else {
                    i21 = 6;
                    shapeM12034e = shape;
                }
                if ((i5 & 64) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                    i6 &= -3670017;
                } else {
                    jM12030a = j3;
                }
                if (i11 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i13 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i15 != 0) {
                    i22 = i6;
                    j4 = jM12030a;
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                    i22 = i6;
                    j4 = jM12030a;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -7169;
                } else {
                    scrollStateM4209c = scrollState2;
                }
                if (i9 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    i21 = 6;
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -458753;
                } else {
                    i21 = 6;
                    shapeM12034e = shape;
                }
                if ((i5 & 64) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                    i6 &= -3670017;
                } else {
                    jM12030a = j3;
                }
                if (i11 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i13 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i15 != 0) {
                    i22 = i6;
                    j4 = jM12030a;
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                    i22 = i6;
                    j4 = jM12030a;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            i23 = i22;
            borderStroke3 = borderStroke2;
            iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
            composerMo14944y.mo14936q(321499814);
            if (z2) {
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168207invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168207invoke() {
                            mutableState.setValue(Unit.f175455a);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
            }
            composerMo14944y.mo14933n();
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableTransitionState = (MutableTransitionState) objMo14909L2;
            mutableTransitionState.m3432h(Boolean.valueOf(z2));
            if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableState2 = (MutableState) objMo14909L3;
                zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11700b(IntRect intRect, IntRect intRect2) {
                            mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11700b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 8, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11700b(IntRect intRect, IntRect intRect2) {
                            mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11700b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 8, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                final Modifier modifier1110 = modifier3;
                final boolean z1111 = z4;
                final ScrollState scrollState119 = scrollStateM4209c;
                final Shape shape11111 = shapeM12034e;
                final long j1111 = j4;
                final float f111117 = fM12035f;
                final float f111118 = fM12033d;
                AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11696b(Composer composer2, int i27) {
                        if ((i27 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                        }
                        MenuKt.m12042a(this.f17854g.mo11694d(modifier1110, z1111), mutableTransitionState, mutableState2, scrollState119, shape11111, j1111, f111117, f111118, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11696b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
            } else {
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableState2 = (MutableState) objMo14909L3;
                zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11700b(IntRect intRect, IntRect intRect2) {
                            mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11700b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 8, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11700b(IntRect intRect, IntRect intRect2) {
                            mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11700b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 8, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                final Modifier modifier1111 = modifier3;
                final boolean z1112 = z4;
                final ScrollState scrollState1110 = scrollStateM4209c;
                final Shape shape11112 = shapeM12034e;
                final long j1112 = j4;
                final float f111119 = fM12035f;
                final float f1111110 = fM12033d;
                AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11696b(Composer composer2, int i27) {
                        if ((i27 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                        }
                        MenuKt.m12042a(this.f17854g.mo11694d(modifier1111, z1112), mutableTransitionState, mutableState2, scrollState1110, shape11112, j1112, f111119, f1111110, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11696b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            borderStroke4 = borderStroke3;
            f5 = fM12033d;
            z5 = z4;
            Shape shape11113 = shapeM12034e;
            f6 = fM12035f;
            scrollState3 = scrollStateM4209c;
            j5 = j4;
            modifier4 = modifier3;
            shape2 = shape11113;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -7169;
                } else {
                    scrollStateM4209c = scrollState2;
                }
                if (i9 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    i21 = 6;
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -458753;
                } else {
                    i21 = 6;
                    shapeM12034e = shape;
                }
                if ((i5 & 64) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                    i6 &= -3670017;
                } else {
                    jM12030a = j3;
                }
                if (i11 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i13 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i15 != 0) {
                    i22 = i6;
                    j4 = jM12030a;
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                    i22 = i6;
                    j4 = jM12030a;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 8) != 0) {
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    i6 &= -7169;
                } else {
                    scrollStateM4209c = scrollState2;
                }
                if (i9 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    i21 = 6;
                    shapeM12034e = MenuDefaults.f18435a.m12034e(composerMo14944y, 6);
                    i6 &= -458753;
                } else {
                    i21 = 6;
                    shapeM12034e = shape;
                }
                if ((i5 & 64) != 0) {
                    jM12030a = MenuDefaults.f18435a.m12030a(composerMo14944y, i21);
                    i6 &= -3670017;
                } else {
                    jM12030a = j3;
                }
                if (i11 != 0) {
                    fM12035f = MenuDefaults.f18435a.m12035f();
                } else {
                    fM12035f = f3;
                }
                if (i13 != 0) {
                    fM12033d = MenuDefaults.f18435a.m12033d();
                } else {
                    fM12033d = f4;
                }
                if (i15 != 0) {
                    i22 = i6;
                    j4 = jM12030a;
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                    i22 = i6;
                    j4 = jM12030a;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(720925481, i22, i20, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:344)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            i23 = i22;
            borderStroke3 = borderStroke2;
            iMo4979a = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composerMo14944y, 6).mo4979a(density);
            composerMo14944y.mo14936q(321499814);
            if (z2) {
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168207invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168207invoke() {
                            mutableState.setValue(Unit.f175455a);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                ExposedDropdownMenu_androidKt.m11715h(view, density, (Function0) objMo14909L5, composerMo14944y, 384);
            }
            composerMo14944y.mo14933n();
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new MutableTransitionState(Boolean.FALSE);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableTransitionState = (MutableTransitionState) objMo14909L2;
            mutableTransitionState.m3432h(Boolean.valueOf(z2));
            if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableState2 = (MutableState) objMo14909L3;
                zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11700b(IntRect intRect, IntRect intRect2) {
                            mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11700b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 8, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11700b(IntRect intRect, IntRect intRect2) {
                            mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11700b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 8, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                final Modifier modifier1112 = modifier3;
                final boolean z1113 = z4;
                final ScrollState scrollState1111 = scrollStateM4209c;
                final Shape shape11114 = shapeM12034e;
                final long j1113 = j4;
                final float f1111111 = fM12035f;
                final float f1111112 = fM12033d;
                AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11696b(Composer composer2, int i27) {
                        if ((i27 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                        }
                        MenuKt.m12042a(this.f17854g.mo11694d(modifier1112, z1113), mutableTransitionState, mutableState2, scrollState1111, shape11114, j1113, f1111111, f1111112, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11696b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
            } else {
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableState2 = (MutableState) objMo14909L3;
                zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iMo4979a);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11700b(IntRect intRect, IntRect intRect2) {
                            mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11700b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 8, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new ExposedDropdownMenuPositionProvider(density, iMo4979a, mutableState, 0, new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11700b(IntRect intRect, IntRect intRect2) {
                            mutableState2.setValue(TransformOrigin.m18209b(MenuKt.m12049h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11700b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    }, 8, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                final Modifier modifier1113 = modifier3;
                final boolean z1114 = z4;
                final ScrollState scrollState1112 = scrollStateM4209c;
                final Shape shape11115 = shapeM12034e;
                final long j1114 = j4;
                final float f1111113 = fM12035f;
                final float f1111114 = fM12033d;
                AndroidPopup_androidKt.m23823a((ExposedDropdownMenuPositionProvider) objMo14909L4, function0, ExposedDropdownMenuDefaults.f17906a.m11704c(mo11695e(), composerMo14944y, 48), ComposableLambdaKt.m16516e(-1082380263, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11696b(Composer composer2, int i27) {
                        if ((i27 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1082380263, i27, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:379)");
                        }
                        MenuKt.m12042a(this.f17854g.mo11694d(modifier1113, z1114), mutableTransitionState, mutableState2, scrollState1112, shape11115, j1114, f1111113, f1111114, borderStroke3, function3, composer2, (MutableTransitionState.f5030d << 3) | 384);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11696b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i23 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            borderStroke4 = borderStroke3;
            f5 = fM12033d;
            z5 = z4;
            Shape shape11116 = shapeM12034e;
            f6 = fM12035f;
            scrollState3 = scrollStateM4209c;
            j5 = j4;
            modifier4 = modifier3;
            shape2 = shape11116;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11697b(Composer composer2, int i27) {
                    this.f17866g.m11693c(z2, function0, modifier4, scrollState3, z5, shape2, j5, f6, f5, borderStroke4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11697b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract Modifier mo11694d(Modifier modifier, boolean z2);

    /* JADX INFO: renamed from: e */
    public abstract String mo11695e();
}
