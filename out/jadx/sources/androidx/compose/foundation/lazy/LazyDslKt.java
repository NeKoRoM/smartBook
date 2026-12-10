package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001ax\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001ax\u0010\u001a\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001an\u0010\u001c\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\r\u001a\u00020\f2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001an\u0010\u001e\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Landroidx/compose/ui/Alignment$Vertical;", "verticalAlignment", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingBehavior", "userScrollEnabled", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "", "Lkotlin/ExtensionFunctionType;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "Landroidx/compose/ui/Alignment$Horizontal;", "horizontalAlignment", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/FlingBehavior;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyDslKt {
    /* JADX WARN: Code duplicated, block: B:110:0x0133 A[PHI: r4 r5 r7 r11 r12 r14 r23
      0x0133: PHI (r4v26 int) = (r4v19 int), (r4v28 int), (r4v29 int) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r5v6 androidx.compose.foundation.lazy.LazyListState) = 
      (r5v3 androidx.compose.foundation.lazy.LazyListState)
      (r5v2 androidx.compose.foundation.lazy.LazyListState)
      (r5v2 androidx.compose.foundation.lazy.LazyListState)
     binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r7v7 androidx.compose.foundation.layout.PaddingValues) = 
      (r7v3 androidx.compose.foundation.layout.PaddingValues)
      (r7v2 androidx.compose.foundation.layout.PaddingValues)
      (r7v2 androidx.compose.foundation.layout.PaddingValues)
     binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r11v7 boolean) = (r11v3 boolean), (r11v2 boolean), (r11v2 boolean) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r12v22 androidx.compose.foundation.layout.Arrangement$Vertical) = 
      (r12v7 androidx.compose.foundation.layout.Arrangement$Vertical)
      (r12v6 androidx.compose.foundation.layout.Arrangement$Vertical)
      (r12v6 androidx.compose.foundation.layout.Arrangement$Vertical)
     binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r14v8 androidx.compose.ui.Alignment$Horizontal) = 
      (r14v4 androidx.compose.ui.Alignment$Horizontal)
      (r14v3 androidx.compose.ui.Alignment$Horizontal)
      (r14v3 androidx.compose.ui.Alignment$Horizontal)
     binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r23v2 androidx.compose.ui.Modifier) = (r23v1 androidx.compose.ui.Modifier), (r23v0 androidx.compose.ui.Modifier), (r23v0 androidx.compose.ui.Modifier) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x013d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0140  */
    /* JADX WARN: Code duplicated, block: B:117:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x0152  */
    /* JADX WARN: Code duplicated, block: B:121:0x015e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0163  */
    /* JADX WARN: Code duplicated, block: B:126:0x0167  */
    /* JADX WARN: Code duplicated, block: B:127:0x016c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0176  */
    /* JADX WARN: Code duplicated, block: B:133:0x0181  */
    /* JADX WARN: Code duplicated, block: B:136:0x0199  */
    /* JADX WARN: Code duplicated, block: B:139:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:143:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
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
    /* JADX WARN: Code duplicated, block: B:83:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117  */
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m5701a(Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, boolean z2, Arrangement.Vertical vertical, Alignment.Horizontal horizontal, FlingBehavior flingBehavior, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        LazyListState lazyListStateM5895c;
        PaddingValues paddingValuesM5383a;
        int i6;
        boolean z3;
        int i7;
        Arrangement.Vertical vertical2;
        int i8;
        Alignment.Horizontal horizontalM16919k;
        int i9;
        FlingBehavior flingBehavior2;
        int i10;
        Modifier modifier2;
        FlingBehavior flingBehaviorM4722a;
        boolean z4;
        final Alignment.Horizontal horizontal2;
        Modifier modifier3;
        Arrangement arrangement;
        Arrangement.Vertical verticalM5020a;
        int i11;
        final PaddingValues paddingValues2;
        final FlingBehavior flingBehavior3;
        final boolean z5;
        Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        Composer composerMo14944y = composer.mo14944y(-563353797);
        int i13 = i4 & 1;
        if (i13 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i4 & 2) == 0) {
                lazyListStateM5895c = lazyListState;
                int i14 = composerMo14944y.mo14935p(lazyListStateM5895c) ? 32 : 16;
                i5 |= i14;
            } else {
                lazyListStateM5895c = lazyListState;
            }
            i5 |= i14;
        } else {
            lazyListStateM5895c = lazyListState;
        }
        int i15 = i4 & 4;
        if (i15 == 0) {
            if ((i3 & 384) == 0) {
                paddingValuesM5383a = paddingValues;
                i5 |= composerMo14944y.mo14935p(paddingValuesM5383a) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        vertical2 = vertical;
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i12;
                    } else {
                        vertical2 = vertical;
                    }
                    i12 = Segment.SIZE;
                    i5 |= i12;
                } else {
                    vertical2 = vertical;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        horizontalM16919k = horizontal;
                        if (composerMo14944y.mo14935p(horizontalM16919k)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            flingBehavior2 = flingBehavior;
                            int i16 = composerMo14944y.mo14935p(flingBehavior2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                            i5 |= i16;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if ((i4 & 128) != 0) {
                        if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i10 = 8388608;
                            } else {
                                i10 = 4194304;
                            }
                            i5 |= i10;
                        }
                        if ((i5 & 4793491) == 4793490 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                modifier = modifier2;
                                if ((i4 & 2) != 0) {
                                    i5 &= -113;
                                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                }
                                if (i15 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                }
                                if (i6 != 0) {
                                    z3 = false;
                                }
                                if ((i4 & 16) != 0) {
                                    arrangement = Arrangement.f7231a;
                                    if (z3) {
                                        verticalM5020a = arrangement.m5020a();
                                    } else {
                                        verticalM5020a = arrangement.m5027h();
                                    }
                                    vertical2 = verticalM5020a;
                                    i5 &= -57345;
                                }
                                if (i8 != 0) {
                                    horizontalM16919k = Alignment.INSTANCE.m16919k();
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    z4 = z3;
                                    horizontal2 = horizontalM16919k;
                                    modifier3 = modifier;
                                }
                                i11 = i5;
                                Arrangement.Vertical vertical3 = vertical2;
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                                }
                                m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical3, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                vertical2 = vertical3;
                                paddingValues2 = paddingValuesM5383a;
                                flingBehavior3 = flingBehaviorM4722a;
                                z5 = z4;
                                modifier4 = modifier3;
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 2) != 0) {
                                    i5 &= -113;
                                }
                                if ((i4 & 16) != 0) {
                                    i5 &= -57345;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                            }
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                            i11 = i5;
                            Arrangement.Vertical vertical4 = vertical2;
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                            }
                            m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical4, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            vertical2 = vertical4;
                            paddingValues2 = paddingValuesM5383a;
                            flingBehavior3 = flingBehaviorM4722a;
                            z5 = z4;
                            modifier4 = modifier3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier;
                            paddingValues2 = paddingValuesM5383a;
                            z5 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehavior3 = flingBehavior2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier5 = modifier4;
                            final LazyListState lazyListState2 = lazyListStateM5895c;
                            final Arrangement.Vertical vertical5 = vertical2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5706b(Composer composer2, int i17) {
                                    LazyDslKt.m5701a(modifier5, lazyListState2, paddingValues2, z5, vertical5, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5706b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 12582912;
                    if ((i5 & 4793491) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Vertical vertical6 = vertical2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical6, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = vertical6;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Vertical vertical7 = vertical2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical7, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = vertical7;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier4;
                        final LazyListState lazyListState3 = lazyListStateM5895c;
                        final Arrangement.Vertical vertical8 = vertical2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5706b(Composer composer2, int i17) {
                                LazyDslKt.m5701a(modifier6, lazyListState3, paddingValues2, z5, vertical8, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5706b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                horizontalM16919k = horizontal;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if ((i4 & 128) != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 4793491) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Vertical vertical9 = vertical2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical9, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = vertical9;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Vertical vertical10 = vertical2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical10, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = vertical10;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier7 = modifier4;
                        final LazyListState lazyListState4 = lazyListStateM5895c;
                        final Arrangement.Vertical vertical11 = vertical2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5706b(Composer composer2, int i17) {
                                LazyDslKt.m5701a(modifier7, lazyListState4, paddingValues2, z5, vertical11, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5706b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 12582912;
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical12 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical12, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical12;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical13 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical13, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical13;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier4;
                    final LazyListState lazyListState5 = lazyListStateM5895c;
                    final Arrangement.Vertical vertical14 = vertical2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5706b(Composer composer2, int i17) {
                            LazyDslKt.m5701a(modifier8, lazyListState5, paddingValues2, z5, vertical14, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5706b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    vertical2 = vertical;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                vertical2 = vertical;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    horizontalM16919k = horizontal;
                    if (composerMo14944y.mo14935p(horizontalM16919k)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if ((i4 & 128) != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 4793491) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Vertical vertical15 = vertical2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical15, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = vertical15;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Vertical vertical16 = vertical2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical16, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = vertical16;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier9 = modifier4;
                        final LazyListState lazyListState6 = lazyListStateM5895c;
                        final Arrangement.Vertical vertical17 = vertical2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5706b(Composer composer2, int i17) {
                                LazyDslKt.m5701a(modifier9, lazyListState6, paddingValues2, z5, vertical17, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5706b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 12582912;
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical18 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical18, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical18;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical19 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical19, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical19;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier4;
                    final LazyListState lazyListState7 = lazyListStateM5895c;
                    final Arrangement.Vertical vertical110 = vertical2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5706b(Composer composer2, int i17) {
                            LazyDslKt.m5701a(modifier10, lazyListState7, paddingValues2, z5, vertical110, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5706b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            horizontalM16919k = horizontal;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            if ((i4 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i5 |= i10;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical111 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical111, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical111;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical112 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical112, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical112;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier11 = modifier4;
                    final LazyListState lazyListState8 = lazyListStateM5895c;
                    final Arrangement.Vertical vertical113 = vertical2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5706b(Composer composer2, int i17) {
                            LazyDslKt.m5701a(modifier11, lazyListState8, paddingValues2, z5, vertical113, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5706b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Vertical vertical114 = vertical2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical114, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = vertical114;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Vertical vertical115 = vertical2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical115, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = vertical115;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier12 = modifier4;
                final LazyListState lazyListState9 = lazyListStateM5895c;
                final Arrangement.Vertical vertical116 = vertical2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5706b(Composer composer2, int i17) {
                        LazyDslKt.m5701a(modifier12, lazyListState9, paddingValues2, z5, vertical116, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5706b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        paddingValuesM5383a = paddingValues;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    vertical2 = vertical;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                vertical2 = vertical;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    horizontalM16919k = horizontal;
                    if (composerMo14944y.mo14935p(horizontalM16919k)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if ((i4 & 128) != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 4793491) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Vertical vertical117 = vertical2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical117, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = vertical117;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                vertical2 = verticalM5020a;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                horizontal2 = horizontalM16919k;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Vertical vertical118 = vertical2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical118, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = vertical118;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier13 = modifier4;
                        final LazyListState lazyListState10 = lazyListStateM5895c;
                        final Arrangement.Vertical vertical119 = vertical2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5706b(Composer composer2, int i17) {
                                LazyDslKt.m5701a(modifier13, lazyListState10, paddingValues2, z5, vertical119, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5706b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 12582912;
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical1110 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical1110, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical1110;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical1111 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical1111, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical1111;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier4;
                    final LazyListState lazyListState11 = lazyListStateM5895c;
                    final Arrangement.Vertical vertical1112 = vertical2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5706b(Composer composer2, int i17) {
                            LazyDslKt.m5701a(modifier14, lazyListState11, paddingValues2, z5, vertical1112, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5706b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            horizontalM16919k = horizontal;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            if ((i4 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i5 |= i10;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical1113 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical1113, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical1113;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical1114 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical1114, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical1114;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier15 = modifier4;
                    final LazyListState lazyListState12 = lazyListStateM5895c;
                    final Arrangement.Vertical vertical1115 = vertical2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5706b(Composer composer2, int i17) {
                            LazyDslKt.m5701a(modifier15, lazyListState12, paddingValues2, z5, vertical1115, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5706b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Vertical vertical1116 = vertical2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical1116, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = vertical1116;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Vertical vertical1117 = vertical2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical1117, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = vertical1117;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier16 = modifier4;
                final LazyListState lazyListState13 = lazyListStateM5895c;
                final Arrangement.Vertical vertical1118 = vertical2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5706b(Composer composer2, int i17) {
                        LazyDslKt.m5701a(modifier16, lazyListState13, paddingValues2, z5, vertical1118, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5706b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                vertical2 = vertical;
                if (composerMo14944y.mo14935p(vertical2)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i12;
            } else {
                vertical2 = vertical;
            }
            i12 = Segment.SIZE;
            i5 |= i12;
        } else {
            vertical2 = vertical;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                horizontalM16919k = horizontal;
                if (composerMo14944y.mo14935p(horizontalM16919k)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            if ((i4 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i5 |= i10;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical1119 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical1119, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical1119;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            vertical2 = verticalM5020a;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            horizontal2 = horizontalM16919k;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Vertical vertical11110 = vertical2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical11110, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = vertical11110;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier17 = modifier4;
                    final LazyListState lazyListState14 = lazyListStateM5895c;
                    final Arrangement.Vertical vertical11111 = vertical2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5706b(Composer composer2, int i17) {
                            LazyDslKt.m5701a(modifier17, lazyListState14, paddingValues2, z5, vertical11111, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5706b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Vertical vertical11112 = vertical2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical11112, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = vertical11112;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Vertical vertical11113 = vertical2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical11113, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = vertical11113;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier4;
                final LazyListState lazyListState15 = lazyListStateM5895c;
                final Arrangement.Vertical vertical11114 = vertical2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5706b(Composer composer2, int i17) {
                        LazyDslKt.m5701a(modifier18, lazyListState15, paddingValues2, z5, vertical11114, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5706b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        horizontalM16919k = horizontal;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                flingBehavior2 = flingBehavior;
                if (composerMo14944y.mo14935p(flingBehavior2)) {
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            i5 |= i16;
        } else {
            flingBehavior2 = flingBehavior;
        }
        if ((i4 & 128) != 0) {
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i5 |= i10;
            }
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Vertical vertical11115 = vertical2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical11115, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = vertical11115;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        vertical2 = verticalM5020a;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        horizontal2 = horizontalM16919k;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Vertical vertical11116 = vertical2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical11116, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = vertical11116;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier19 = modifier4;
                final LazyListState lazyListState16 = lazyListStateM5895c;
                final Arrangement.Vertical vertical11117 = vertical2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5706b(Composer composer2, int i17) {
                        LazyDslKt.m5701a(modifier19, lazyListState16, paddingValues2, z5, vertical11117, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5706b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 12582912;
        if ((i5 & 4793491) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                modifier = modifier2;
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z3) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    vertical2 = verticalM5020a;
                    i5 &= -57345;
                }
                if (i8 != 0) {
                    horizontalM16919k = Alignment.INSTANCE.m16919k();
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    z4 = z3;
                    horizontal2 = horizontalM16919k;
                    modifier3 = modifier;
                } else {
                    modifier3 = modifier;
                    z4 = z3;
                    horizontal2 = horizontalM16919k;
                    flingBehaviorM4722a = flingBehavior2;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                modifier = modifier2;
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z3) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    vertical2 = verticalM5020a;
                    i5 &= -57345;
                }
                if (i8 != 0) {
                    horizontalM16919k = Alignment.INSTANCE.m16919k();
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    z4 = z3;
                    horizontal2 = horizontalM16919k;
                    modifier3 = modifier;
                } else {
                    modifier3 = modifier;
                    z4 = z3;
                    horizontal2 = horizontalM16919k;
                    flingBehaviorM4722a = flingBehavior2;
                }
            }
            i11 = i5;
            Arrangement.Vertical vertical11118 = vertical2;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
            }
            m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical11118, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            vertical2 = vertical11118;
            paddingValues2 = paddingValuesM5383a;
            flingBehavior3 = flingBehaviorM4722a;
            z5 = z4;
            modifier4 = modifier3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                modifier = modifier2;
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z3) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    vertical2 = verticalM5020a;
                    i5 &= -57345;
                }
                if (i8 != 0) {
                    horizontalM16919k = Alignment.INSTANCE.m16919k();
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    z4 = z3;
                    horizontal2 = horizontalM16919k;
                    modifier3 = modifier;
                } else {
                    modifier3 = modifier;
                    z4 = z3;
                    horizontal2 = horizontalM16919k;
                    flingBehaviorM4722a = flingBehavior2;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                modifier = modifier2;
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z3) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    vertical2 = verticalM5020a;
                    i5 &= -57345;
                }
                if (i8 != 0) {
                    horizontalM16919k = Alignment.INSTANCE.m16919k();
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    z4 = z3;
                    horizontal2 = horizontalM16919k;
                    modifier3 = modifier;
                } else {
                    modifier3 = modifier;
                    z4 = z3;
                    horizontal2 = horizontalM16919k;
                    flingBehaviorM4722a = flingBehavior2;
                }
            }
            i11 = i5;
            Arrangement.Vertical vertical11119 = vertical2;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-563353797, i11, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
            }
            m5702b(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, vertical11119, horizontal2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            vertical2 = vertical11119;
            paddingValues2 = paddingValuesM5383a;
            flingBehavior3 = flingBehaviorM4722a;
            z5 = z4;
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier110 = modifier4;
            final LazyListState lazyListState17 = lazyListStateM5895c;
            final Arrangement.Vertical vertical111110 = vertical2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5706b(Composer composer2, int i17) {
                    LazyDslKt.m5701a(modifier110, lazyListState17, paddingValues2, z5, vertical111110, horizontal2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m5706b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0115  */
    /* JADX WARN: Code duplicated, block: B:106:0x012c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0139  */
    /* JADX WARN: Code duplicated, block: B:121:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0163  */
    /* JADX WARN: Code duplicated, block: B:123:0x0166  */
    /* JADX WARN: Code duplicated, block: B:126:0x016d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0175  */
    /* JADX WARN: Code duplicated, block: B:129:0x0179  */
    /* JADX WARN: Code duplicated, block: B:130:0x0183  */
    /* JADX WARN: Code duplicated, block: B:133:0x0187  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0190  */
    /* JADX WARN: Code duplicated, block: B:139:0x0195  */
    /* JADX WARN: Code duplicated, block: B:141:0x019c  */
    /* JADX WARN: Code duplicated, block: B:143:0x019f  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:157:0x021d  */
    /* JADX WARN: Code duplicated, block: B:161:0x022a  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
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
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:97:0x0104  */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    /* JADX INFO: renamed from: b */
    public static final void m5702b(Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, boolean z2, Arrangement.Vertical vertical, Alignment.Horizontal horizontal, FlingBehavior flingBehavior, boolean z3, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        PaddingValues paddingValues2;
        int i6;
        boolean z4;
        int i7;
        Arrangement.Vertical vertical2;
        int i8;
        Alignment.Horizontal horizontal2;
        int i9;
        FlingBehavior flingBehavior2;
        int i10;
        int i11;
        int i12;
        Modifier modifier2;
        LazyListState lazyListStateM5895c;
        PaddingValues paddingValuesM5383a;
        boolean z5;
        Arrangement.Vertical verticalM5020a;
        Alignment.Horizontal horizontalM16919k;
        FlingBehavior flingBehaviorM4722a;
        boolean z6;
        Arrangement arrangement;
        final boolean z7;
        final Arrangement.Vertical vertical3;
        final FlingBehavior flingBehavior3;
        boolean z8;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i13;
        Composer composerMo14944y = composer.mo14944y(-740714857);
        int i14 = i4 & 1;
        if (i14 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ((i4 & 2) == 0 && composerMo14944y.mo14935p(lazyListState)) ? 32 : 16;
        }
        int i15 = i4 & 4;
        if (i15 == 0) {
            if ((i3 & 384) == 0) {
                paddingValues2 = paddingValues;
                i5 |= composerMo14944y.mo14935p(paddingValues2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z4 = z2;
                    if (composerMo14944y.mo14938s(z4)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        vertical2 = vertical;
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i13;
                    } else {
                        vertical2 = vertical;
                    }
                    i13 = Segment.SIZE;
                    i5 |= i13;
                } else {
                    vertical2 = vertical;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        horizontal2 = horizontal;
                        if (composerMo14944y.mo14935p(horizontal2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            flingBehavior2 = flingBehavior;
                            int i16 = composerMo14944y.mo14935p(flingBehavior2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                            i5 |= i16;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i10 = i4 & 128;
                    if (i10 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 256) != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i12 = 67108864;
                            } else {
                                i12 = 33554432;
                            }
                            i5 |= i12;
                        }
                        if ((i5 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i14 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 2) != 0) {
                                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -113;
                                } else {
                                    lazyListStateM5895c = lazyListState;
                                }
                                if (i15 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                z5 = i6 == 0 ? z4 : false;
                                if ((i4 & 16) != 0) {
                                    arrangement = Arrangement.f7231a;
                                    if (z5) {
                                        verticalM5020a = arrangement.m5020a();
                                    } else {
                                        verticalM5020a = arrangement.m5027h();
                                    }
                                    i5 &= -57345;
                                } else {
                                    verticalM5020a = vertical2;
                                }
                                if (i8 != 0) {
                                    horizontalM16919k = Alignment.INSTANCE.m16919k();
                                } else {
                                    horizontalM16919k = horizontal2;
                                }
                                if ((i4 & 64) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    flingBehaviorM4722a = flingBehavior2;
                                }
                                if (i10 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z3;
                                }
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 2) != 0) {
                                    i5 &= -113;
                                }
                                if ((i4 & 16) != 0) {
                                    i5 &= -57345;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                                modifier2 = modifier;
                                lazyListStateM5895c = lazyListState;
                                z6 = z3;
                                paddingValuesM5383a = paddingValues2;
                                z5 = z4;
                                verticalM5020a = vertical2;
                                horizontalM16919k = horizontal2;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                            }
                            int i17 = i5 >> 3;
                            LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i17) | (i17 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z7 = z5;
                            vertical3 = verticalM5020a;
                            flingBehavior3 = flingBehaviorM4722a;
                            z8 = z6;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier2 = modifier;
                            lazyListStateM5895c = lazyListState;
                            paddingValuesM5383a = paddingValues2;
                            z7 = z4;
                            vertical3 = vertical2;
                            horizontalM16919k = horizontal2;
                            flingBehavior3 = flingBehavior2;
                            z8 = z3;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier3 = modifier2;
                            final LazyListState lazyListState2 = lazyListStateM5895c;
                            final PaddingValues paddingValues3 = paddingValuesM5383a;
                            final Alignment.Horizontal horizontal3 = horizontalM16919k;
                            final boolean z9 = z8;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5705b(Composer composer2, int i18) {
                                    LazyDslKt.m5702b(modifier3, lazyListState2, paddingValues3, z7, vertical3, horizontal3, flingBehavior3, z9, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5705b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i18 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i18) | (i18 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i19 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i19) | (i19 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier2;
                        final LazyListState lazyListState3 = lazyListStateM5895c;
                        final PaddingValues paddingValues4 = paddingValuesM5383a;
                        final Alignment.Horizontal horizontal4 = horizontalM16919k;
                        final boolean z10 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5705b(Composer composer2, int i110) {
                                LazyDslKt.m5702b(modifier4, lazyListState3, paddingValues4, z7, vertical3, horizontal4, flingBehavior3, z10, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5705b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                horizontal2 = horizontal;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i5 |= i12;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i110 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i110) | (i110 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i111 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i111) | (i111 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier2;
                        final LazyListState lazyListState4 = lazyListStateM5895c;
                        final PaddingValues paddingValues5 = paddingValuesM5383a;
                        final Alignment.Horizontal horizontal5 = horizontalM16919k;
                        final boolean z11 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5705b(Composer composer2, int i112) {
                                LazyDslKt.m5702b(modifier5, lazyListState4, paddingValues5, z7, vertical3, horizontal5, flingBehavior3, z11, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5705b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i112 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i112) | (i112 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i113 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i113) | (i113 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier2;
                    final LazyListState lazyListState5 = lazyListStateM5895c;
                    final PaddingValues paddingValues6 = paddingValuesM5383a;
                    final Alignment.Horizontal horizontal6 = horizontalM16919k;
                    final boolean z12 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5705b(Composer composer2, int i114) {
                            LazyDslKt.m5702b(modifier6, lazyListState5, paddingValues6, z7, vertical3, horizontal6, flingBehavior3, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5705b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z4 = z2;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i13;
                } else {
                    vertical2 = vertical;
                }
                i13 = Segment.SIZE;
                i5 |= i13;
            } else {
                vertical2 = vertical;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i5 |= i12;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i114 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i114) | (i114 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i115 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i115) | (i115 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier7 = modifier2;
                        final LazyListState lazyListState6 = lazyListStateM5895c;
                        final PaddingValues paddingValues7 = paddingValuesM5383a;
                        final Alignment.Horizontal horizontal7 = horizontalM16919k;
                        final boolean z13 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5705b(Composer composer2, int i116) {
                                LazyDslKt.m5702b(modifier7, lazyListState6, paddingValues7, z7, vertical3, horizontal7, flingBehavior3, z13, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5705b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i116 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i116) | (i116 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i117 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i117) | (i117 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier2;
                    final LazyListState lazyListState7 = lazyListStateM5895c;
                    final PaddingValues paddingValues8 = paddingValuesM5383a;
                    final Alignment.Horizontal horizontal8 = horizontalM16919k;
                    final boolean z14 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5705b(Composer composer2, int i118) {
                            LazyDslKt.m5702b(modifier8, lazyListState7, paddingValues8, z7, vertical3, horizontal8, flingBehavior3, z14, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5705b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            horizontal2 = horizontal;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i5 |= i12;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i118 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i118) | (i118 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i119 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i119) | (i119 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier2;
                    final LazyListState lazyListState8 = lazyListStateM5895c;
                    final PaddingValues paddingValues9 = paddingValuesM5383a;
                    final Alignment.Horizontal horizontal9 = horizontalM16919k;
                    final boolean z15 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5705b(Composer composer2, int i1110) {
                            LazyDslKt.m5702b(modifier9, lazyListState8, paddingValues9, z7, vertical3, horizontal9, flingBehavior3, z15, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5705b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i1110 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1110) | (i1110 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i1111 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1111) | (i1111 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier2;
                final LazyListState lazyListState9 = lazyListStateM5895c;
                final PaddingValues paddingValues10 = paddingValuesM5383a;
                final Alignment.Horizontal horizontal10 = horizontalM16919k;
                final boolean z16 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5705b(Composer composer2, int i1112) {
                        LazyDslKt.m5702b(modifier10, lazyListState9, paddingValues10, z7, vertical3, horizontal10, flingBehavior3, z16, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5705b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        paddingValues2 = paddingValues;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z4 = z2;
                if (composerMo14944y.mo14938s(z4)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i13;
                } else {
                    vertical2 = vertical;
                }
                i13 = Segment.SIZE;
                i5 |= i13;
            } else {
                vertical2 = vertical;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i5 |= i12;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i1112 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1112) | (i1112 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -57345;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i8 != 0) {
                                horizontalM16919k = Alignment.INSTANCE.m16919k();
                            } else {
                                horizontalM16919k = horizontal2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i1113 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1113) | (i1113 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier11 = modifier2;
                        final LazyListState lazyListState10 = lazyListStateM5895c;
                        final PaddingValues paddingValues11 = paddingValuesM5383a;
                        final Alignment.Horizontal horizontal11 = horizontalM16919k;
                        final boolean z17 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5705b(Composer composer2, int i1114) {
                                LazyDslKt.m5702b(modifier11, lazyListState10, paddingValues11, z7, vertical3, horizontal11, flingBehavior3, z17, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5705b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i1114 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1114) | (i1114 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i1115 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1115) | (i1115 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier12 = modifier2;
                    final LazyListState lazyListState11 = lazyListStateM5895c;
                    final PaddingValues paddingValues12 = paddingValuesM5383a;
                    final Alignment.Horizontal horizontal12 = horizontalM16919k;
                    final boolean z18 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5705b(Composer composer2, int i1116) {
                            LazyDslKt.m5702b(modifier12, lazyListState11, paddingValues12, z7, vertical3, horizontal12, flingBehavior3, z18, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5705b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            horizontal2 = horizontal;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i5 |= i12;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i1116 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1116) | (i1116 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i1117 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1117) | (i1117 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier2;
                    final LazyListState lazyListState12 = lazyListStateM5895c;
                    final PaddingValues paddingValues13 = paddingValuesM5383a;
                    final Alignment.Horizontal horizontal13 = horizontalM16919k;
                    final boolean z19 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5705b(Composer composer2, int i1118) {
                            LazyDslKt.m5702b(modifier13, lazyListState12, paddingValues13, z7, vertical3, horizontal13, flingBehavior3, z19, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5705b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i1118 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1118) | (i1118 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i1119 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1119) | (i1119 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier14 = modifier2;
                final LazyListState lazyListState13 = lazyListStateM5895c;
                final PaddingValues paddingValues14 = paddingValuesM5383a;
                final Alignment.Horizontal horizontal14 = horizontalM16919k;
                final boolean z110 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5705b(Composer composer2, int i11110) {
                        LazyDslKt.m5702b(modifier14, lazyListState13, paddingValues14, z7, vertical3, horizontal14, flingBehavior3, z110, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5705b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z4 = z2;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                vertical2 = vertical;
                if (composerMo14944y.mo14935p(vertical2)) {
                    i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i13;
            } else {
                vertical2 = vertical;
            }
            i13 = Segment.SIZE;
            i5 |= i13;
        } else {
            vertical2 = vertical;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                horizontal2 = horizontal;
                if (composerMo14944y.mo14935p(horizontal2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i5 |= i12;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i11110 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11110) | (i11110 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -57345;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i8 != 0) {
                            horizontalM16919k = Alignment.INSTANCE.m16919k();
                        } else {
                            horizontalM16919k = horizontal2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i11111 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11111) | (i11111 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier15 = modifier2;
                    final LazyListState lazyListState14 = lazyListStateM5895c;
                    final PaddingValues paddingValues15 = paddingValuesM5383a;
                    final Alignment.Horizontal horizontal15 = horizontalM16919k;
                    final boolean z111 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5705b(Composer composer2, int i11112) {
                            LazyDslKt.m5702b(modifier15, lazyListState14, paddingValues15, z7, vertical3, horizontal15, flingBehavior3, z111, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5705b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i11112 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11112) | (i11112 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i11113 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11113) | (i11113 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier16 = modifier2;
                final LazyListState lazyListState15 = lazyListStateM5895c;
                final PaddingValues paddingValues16 = paddingValuesM5383a;
                final Alignment.Horizontal horizontal16 = horizontalM16919k;
                final boolean z112 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5705b(Composer composer2, int i11114) {
                        LazyDslKt.m5702b(modifier16, lazyListState15, paddingValues16, z7, vertical3, horizontal16, flingBehavior3, z112, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5705b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        horizontal2 = horizontal;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                flingBehavior2 = flingBehavior;
                if (composerMo14944y.mo14935p(flingBehavior2)) {
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            i5 |= i16;
        } else {
            flingBehavior2 = flingBehavior;
        }
        i10 = i4 & 128;
        if (i10 != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14938s(z3)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        }
        if ((i4 & 256) != 0) {
            if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i5 |= i12;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i11114 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11114) | (i11114 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -57345;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i8 != 0) {
                        horizontalM16919k = Alignment.INSTANCE.m16919k();
                    } else {
                        horizontalM16919k = horizontal2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i11115 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11115) | (i11115 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier2;
                final LazyListState lazyListState16 = lazyListStateM5895c;
                final PaddingValues paddingValues17 = paddingValuesM5383a;
                final Alignment.Horizontal horizontal17 = horizontalM16919k;
                final boolean z113 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5705b(Composer composer2, int i11116) {
                        LazyDslKt.m5702b(modifier17, lazyListState16, paddingValues17, z7, vertical3, horizontal17, flingBehavior3, z113, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5705b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 100663296;
        if ((i5 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    i5 &= -113;
                } else {
                    lazyListStateM5895c = lazyListState;
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i6 == 0) {
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    i5 &= -57345;
                } else {
                    verticalM5020a = vertical2;
                }
                if (i8 != 0) {
                    horizontalM16919k = Alignment.INSTANCE.m16919k();
                } else {
                    horizontalM16919k = horizontal2;
                }
                if ((i4 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior2;
                }
                if (i10 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    i5 &= -113;
                } else {
                    lazyListStateM5895c = lazyListState;
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i6 == 0) {
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    i5 &= -57345;
                } else {
                    verticalM5020a = vertical2;
                }
                if (i8 != 0) {
                    horizontalM16919k = Alignment.INSTANCE.m16919k();
                } else {
                    horizontalM16919k = horizontal2;
                }
                if ((i4 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior2;
                }
                if (i10 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
            }
            int i11116 = i5 >> 3;
            LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11116) | (i11116 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z7 = z5;
            vertical3 = verticalM5020a;
            flingBehavior3 = flingBehaviorM4722a;
            z8 = z6;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    i5 &= -113;
                } else {
                    lazyListStateM5895c = lazyListState;
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i6 == 0) {
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    i5 &= -57345;
                } else {
                    verticalM5020a = vertical2;
                }
                if (i8 != 0) {
                    horizontalM16919k = Alignment.INSTANCE.m16919k();
                } else {
                    horizontalM16919k = horizontal2;
                }
                if ((i4 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior2;
                }
                if (i10 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    i5 &= -113;
                } else {
                    lazyListStateM5895c = lazyListState;
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i6 == 0) {
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    i5 &= -57345;
                } else {
                    verticalM5020a = vertical2;
                }
                if (i8 != 0) {
                    horizontalM16919k = Alignment.INSTANCE.m16919k();
                } else {
                    horizontalM16919k = horizontal2;
                }
                if ((i4 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior2;
                }
                if (i10 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-740714857, i5, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
            }
            int i11117 = i5 >> 3;
            LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, 0, horizontalM16919k, verticalM5020a, null, null, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11117) | (i11117 & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, IronSourceConstants.BN_SKIP_RELOAD);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z7 = z5;
            vertical3 = verticalM5020a;
            flingBehavior3 = flingBehaviorM4722a;
            z8 = z6;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier18 = modifier2;
            final LazyListState lazyListState17 = lazyListStateM5895c;
            final PaddingValues paddingValues18 = paddingValuesM5383a;
            final Alignment.Horizontal horizontal18 = horizontalM16919k;
            final boolean z114 = z8;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5705b(Composer composer2, int i11118) {
                    LazyDslKt.m5702b(modifier18, lazyListState17, paddingValues18, z7, vertical3, horizontal18, flingBehavior3, z114, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m5705b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0133 A[PHI: r4 r5 r7 r11 r12 r14 r23
      0x0133: PHI (r4v26 int) = (r4v19 int), (r4v28 int), (r4v29 int) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r5v6 androidx.compose.foundation.lazy.LazyListState) = 
      (r5v3 androidx.compose.foundation.lazy.LazyListState)
      (r5v2 androidx.compose.foundation.lazy.LazyListState)
      (r5v2 androidx.compose.foundation.lazy.LazyListState)
     binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r7v7 androidx.compose.foundation.layout.PaddingValues) = 
      (r7v3 androidx.compose.foundation.layout.PaddingValues)
      (r7v2 androidx.compose.foundation.layout.PaddingValues)
      (r7v2 androidx.compose.foundation.layout.PaddingValues)
     binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r11v7 boolean) = (r11v3 boolean), (r11v2 boolean), (r11v2 boolean) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r12v22 androidx.compose.foundation.layout.Arrangement$Horizontal) = 
      (r12v7 androidx.compose.foundation.layout.Arrangement$Horizontal)
      (r12v6 androidx.compose.foundation.layout.Arrangement$Horizontal)
      (r12v6 androidx.compose.foundation.layout.Arrangement$Horizontal)
     binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r14v8 androidx.compose.ui.Alignment$Vertical) = 
      (r14v4 androidx.compose.ui.Alignment$Vertical)
      (r14v3 androidx.compose.ui.Alignment$Vertical)
      (r14v3 androidx.compose.ui.Alignment$Vertical)
     binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r23v2 androidx.compose.ui.Modifier) = (r23v1 androidx.compose.ui.Modifier), (r23v0 androidx.compose.ui.Modifier), (r23v0 androidx.compose.ui.Modifier) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x013d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0140  */
    /* JADX WARN: Code duplicated, block: B:117:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x0152  */
    /* JADX WARN: Code duplicated, block: B:121:0x015e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0163  */
    /* JADX WARN: Code duplicated, block: B:126:0x0167  */
    /* JADX WARN: Code duplicated, block: B:127:0x016c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0176  */
    /* JADX WARN: Code duplicated, block: B:133:0x0181  */
    /* JADX WARN: Code duplicated, block: B:136:0x0199  */
    /* JADX WARN: Code duplicated, block: B:139:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:143:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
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
    /* JADX WARN: Code duplicated, block: B:83:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117  */
    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m5703c(Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, boolean z2, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, FlingBehavior flingBehavior, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        LazyListState lazyListStateM5895c;
        PaddingValues paddingValuesM5383a;
        int i6;
        boolean z3;
        int i7;
        Arrangement.Horizontal horizontal2;
        int i8;
        Alignment.Vertical verticalM16920l;
        int i9;
        FlingBehavior flingBehavior2;
        int i10;
        Modifier modifier2;
        FlingBehavior flingBehaviorM4722a;
        boolean z4;
        final Alignment.Vertical vertical2;
        Modifier modifier3;
        Arrangement arrangement;
        Arrangement.Horizontal horizontalM5022c;
        int i11;
        final PaddingValues paddingValues2;
        final FlingBehavior flingBehavior3;
        final boolean z5;
        Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        Composer composerMo14944y = composer.mo14944y(407929823);
        int i13 = i4 & 1;
        if (i13 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i4 & 2) == 0) {
                lazyListStateM5895c = lazyListState;
                int i14 = composerMo14944y.mo14935p(lazyListStateM5895c) ? 32 : 16;
                i5 |= i14;
            } else {
                lazyListStateM5895c = lazyListState;
            }
            i5 |= i14;
        } else {
            lazyListStateM5895c = lazyListState;
        }
        int i15 = i4 & 4;
        if (i15 == 0) {
            if ((i3 & 384) == 0) {
                paddingValuesM5383a = paddingValues;
                i5 |= composerMo14944y.mo14935p(paddingValuesM5383a) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        horizontal2 = horizontal;
                        if (composerMo14944y.mo14935p(horizontal2)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i12;
                    } else {
                        horizontal2 = horizontal;
                    }
                    i12 = Segment.SIZE;
                    i5 |= i12;
                } else {
                    horizontal2 = horizontal;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        verticalM16920l = vertical;
                        if (composerMo14944y.mo14935p(verticalM16920l)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            flingBehavior2 = flingBehavior;
                            int i16 = composerMo14944y.mo14935p(flingBehavior2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                            i5 |= i16;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if ((i4 & 128) != 0) {
                        if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i10 = 8388608;
                            } else {
                                i10 = 4194304;
                            }
                            i5 |= i10;
                        }
                        if ((i5 & 4793491) == 4793490 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                modifier = modifier2;
                                if ((i4 & 2) != 0) {
                                    i5 &= -113;
                                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                }
                                if (i15 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                }
                                if (i6 != 0) {
                                    z3 = false;
                                }
                                if ((i4 & 16) != 0) {
                                    arrangement = Arrangement.f7231a;
                                    if (z3) {
                                        horizontalM5022c = arrangement.m5022c();
                                    } else {
                                        horizontalM5022c = arrangement.m5026g();
                                    }
                                    horizontal2 = horizontalM5022c;
                                    i5 &= -57345;
                                }
                                if (i8 != 0) {
                                    verticalM16920l = Alignment.INSTANCE.m16920l();
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    z4 = z3;
                                    vertical2 = verticalM16920l;
                                    modifier3 = modifier;
                                }
                                i11 = i5;
                                Arrangement.Horizontal horizontal3 = horizontal2;
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                                }
                                m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal3, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                horizontal2 = horizontal3;
                                paddingValues2 = paddingValuesM5383a;
                                flingBehavior3 = flingBehaviorM4722a;
                                z5 = z4;
                                modifier4 = modifier3;
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 2) != 0) {
                                    i5 &= -113;
                                }
                                if ((i4 & 16) != 0) {
                                    i5 &= -57345;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                            }
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                            i11 = i5;
                            Arrangement.Horizontal horizontal4 = horizontal2;
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                            }
                            m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal4, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            horizontal2 = horizontal4;
                            paddingValues2 = paddingValuesM5383a;
                            flingBehavior3 = flingBehaviorM4722a;
                            z5 = z4;
                            modifier4 = modifier3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier;
                            paddingValues2 = paddingValuesM5383a;
                            z5 = z3;
                            vertical2 = verticalM16920l;
                            flingBehavior3 = flingBehavior2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier5 = modifier4;
                            final LazyListState lazyListState2 = lazyListStateM5895c;
                            final Arrangement.Horizontal horizontal5 = horizontal2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5708b(Composer composer2, int i17) {
                                    LazyDslKt.m5703c(modifier5, lazyListState2, paddingValues2, z5, horizontal5, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5708b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 12582912;
                    if ((i5 & 4793491) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Horizontal horizontal6 = horizontal2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal6, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontal6;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Horizontal horizontal7 = horizontal2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal7, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontal7;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier4;
                        final LazyListState lazyListState3 = lazyListStateM5895c;
                        final Arrangement.Horizontal horizontal8 = horizontal2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5708b(Composer composer2, int i17) {
                                LazyDslKt.m5703c(modifier6, lazyListState3, paddingValues2, z5, horizontal8, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                verticalM16920l = vertical;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if ((i4 & 128) != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 4793491) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Horizontal horizontal9 = horizontal2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal9, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontal9;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Horizontal horizontal10 = horizontal2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal10, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontal10;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier7 = modifier4;
                        final LazyListState lazyListState4 = lazyListStateM5895c;
                        final Arrangement.Horizontal horizontal11 = horizontal2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5708b(Composer composer2, int i17) {
                                LazyDslKt.m5703c(modifier7, lazyListState4, paddingValues2, z5, horizontal11, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 12582912;
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal12 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal12, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal12;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal13 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal13, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal13;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier4;
                    final LazyListState lazyListState5 = lazyListStateM5895c;
                    final Arrangement.Horizontal horizontal14 = horizontal2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5708b(Composer composer2, int i17) {
                            LazyDslKt.m5703c(modifier8, lazyListState5, paddingValues2, z5, horizontal14, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    horizontal2 = horizontal;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                horizontal2 = horizontal;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    verticalM16920l = vertical;
                    if (composerMo14944y.mo14935p(verticalM16920l)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if ((i4 & 128) != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 4793491) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Horizontal horizontal15 = horizontal2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal15, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontal15;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Horizontal horizontal16 = horizontal2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal16, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontal16;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier9 = modifier4;
                        final LazyListState lazyListState6 = lazyListStateM5895c;
                        final Arrangement.Horizontal horizontal17 = horizontal2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5708b(Composer composer2, int i17) {
                                LazyDslKt.m5703c(modifier9, lazyListState6, paddingValues2, z5, horizontal17, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 12582912;
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal18 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal18, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal18;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal19 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal19, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal19;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier4;
                    final LazyListState lazyListState7 = lazyListStateM5895c;
                    final Arrangement.Horizontal horizontal110 = horizontal2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5708b(Composer composer2, int i17) {
                            LazyDslKt.m5703c(modifier10, lazyListState7, paddingValues2, z5, horizontal110, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            verticalM16920l = vertical;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            if ((i4 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i5 |= i10;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal111 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal111, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal111;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal112 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal112, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal112;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier11 = modifier4;
                    final LazyListState lazyListState8 = lazyListStateM5895c;
                    final Arrangement.Horizontal horizontal113 = horizontal2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5708b(Composer composer2, int i17) {
                            LazyDslKt.m5703c(modifier11, lazyListState8, paddingValues2, z5, horizontal113, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Horizontal horizontal114 = horizontal2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal114, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontal114;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Horizontal horizontal115 = horizontal2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal115, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontal115;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier12 = modifier4;
                final LazyListState lazyListState9 = lazyListStateM5895c;
                final Arrangement.Horizontal horizontal116 = horizontal2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5708b(Composer composer2, int i17) {
                        LazyDslKt.m5703c(modifier12, lazyListState9, paddingValues2, z5, horizontal116, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        paddingValuesM5383a = paddingValues;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    horizontal2 = horizontal;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                horizontal2 = horizontal;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    verticalM16920l = vertical;
                    if (composerMo14944y.mo14935p(verticalM16920l)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if ((i4 & 128) != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 4793491) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Horizontal horizontal117 = horizontal2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal117, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontal117;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            modifier = modifier2;
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            }
                            if (i6 != 0) {
                                z3 = false;
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z3) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                horizontal2 = horizontalM5022c;
                                i5 &= -57345;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                modifier3 = modifier;
                            } else {
                                modifier3 = modifier;
                                z4 = z3;
                                vertical2 = verticalM16920l;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                        }
                        i11 = i5;
                        Arrangement.Horizontal horizontal118 = horizontal2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal118, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontal118;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior3 = flingBehaviorM4722a;
                        z5 = z4;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier13 = modifier4;
                        final LazyListState lazyListState10 = lazyListStateM5895c;
                        final Arrangement.Horizontal horizontal119 = horizontal2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5708b(Composer composer2, int i17) {
                                LazyDslKt.m5703c(modifier13, lazyListState10, paddingValues2, z5, horizontal119, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5708b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 12582912;
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal1110 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal1110, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal1110;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal1111 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal1111, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal1111;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier4;
                    final LazyListState lazyListState11 = lazyListStateM5895c;
                    final Arrangement.Horizontal horizontal1112 = horizontal2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5708b(Composer composer2, int i17) {
                            LazyDslKt.m5703c(modifier14, lazyListState11, paddingValues2, z5, horizontal1112, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            verticalM16920l = vertical;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            if ((i4 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i5 |= i10;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal1113 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal1113, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal1113;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal1114 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal1114, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal1114;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier15 = modifier4;
                    final LazyListState lazyListState12 = lazyListStateM5895c;
                    final Arrangement.Horizontal horizontal1115 = horizontal2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5708b(Composer composer2, int i17) {
                            LazyDslKt.m5703c(modifier15, lazyListState12, paddingValues2, z5, horizontal1115, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Horizontal horizontal1116 = horizontal2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal1116, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontal1116;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Horizontal horizontal1117 = horizontal2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal1117, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontal1117;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier16 = modifier4;
                final LazyListState lazyListState13 = lazyListStateM5895c;
                final Arrangement.Horizontal horizontal1118 = horizontal2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5708b(Composer composer2, int i17) {
                        LazyDslKt.m5703c(modifier16, lazyListState13, paddingValues2, z5, horizontal1118, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                horizontal2 = horizontal;
                if (composerMo14944y.mo14935p(horizontal2)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i12;
            } else {
                horizontal2 = horizontal;
            }
            i12 = Segment.SIZE;
            i5 |= i12;
        } else {
            horizontal2 = horizontal;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                verticalM16920l = vertical;
                if (composerMo14944y.mo14935p(verticalM16920l)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            if ((i4 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i5 |= i10;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal1119 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal1119, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal1119;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        modifier = modifier2;
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z3) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            horizontal2 = horizontalM5022c;
                            i5 &= -57345;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            modifier3 = modifier;
                        } else {
                            modifier3 = modifier;
                            z4 = z3;
                            vertical2 = verticalM16920l;
                            flingBehaviorM4722a = flingBehavior2;
                        }
                    }
                    i11 = i5;
                    Arrangement.Horizontal horizontal11110 = horizontal2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal11110, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontal11110;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior3 = flingBehaviorM4722a;
                    z5 = z4;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier17 = modifier4;
                    final LazyListState lazyListState14 = lazyListStateM5895c;
                    final Arrangement.Horizontal horizontal11111 = horizontal2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5708b(Composer composer2, int i17) {
                            LazyDslKt.m5703c(modifier17, lazyListState14, paddingValues2, z5, horizontal11111, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5708b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Horizontal horizontal11112 = horizontal2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal11112, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontal11112;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Horizontal horizontal11113 = horizontal2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal11113, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontal11113;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier4;
                final LazyListState lazyListState15 = lazyListStateM5895c;
                final Arrangement.Horizontal horizontal11114 = horizontal2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5708b(Composer composer2, int i17) {
                        LazyDslKt.m5703c(modifier18, lazyListState15, paddingValues2, z5, horizontal11114, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        verticalM16920l = vertical;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                flingBehavior2 = flingBehavior;
                if (composerMo14944y.mo14935p(flingBehavior2)) {
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            i5 |= i16;
        } else {
            flingBehavior2 = flingBehavior;
        }
        if ((i4 & 128) != 0) {
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i5 |= i10;
            }
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Horizontal horizontal11115 = horizontal2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal11115, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontal11115;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    modifier = modifier2;
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z3) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        horizontal2 = horizontalM5022c;
                        i5 &= -57345;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        modifier3 = modifier;
                    } else {
                        modifier3 = modifier;
                        z4 = z3;
                        vertical2 = verticalM16920l;
                        flingBehaviorM4722a = flingBehavior2;
                    }
                }
                i11 = i5;
                Arrangement.Horizontal horizontal11116 = horizontal2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal11116, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontal11116;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior3 = flingBehaviorM4722a;
                z5 = z4;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier19 = modifier4;
                final LazyListState lazyListState16 = lazyListStateM5895c;
                final Arrangement.Horizontal horizontal11117 = horizontal2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5708b(Composer composer2, int i17) {
                        LazyDslKt.m5703c(modifier19, lazyListState16, paddingValues2, z5, horizontal11117, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5708b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 12582912;
        if ((i5 & 4793491) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                modifier = modifier2;
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z3) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    horizontal2 = horizontalM5022c;
                    i5 &= -57345;
                }
                if (i8 != 0) {
                    verticalM16920l = Alignment.INSTANCE.m16920l();
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    z4 = z3;
                    vertical2 = verticalM16920l;
                    modifier3 = modifier;
                } else {
                    modifier3 = modifier;
                    z4 = z3;
                    vertical2 = verticalM16920l;
                    flingBehaviorM4722a = flingBehavior2;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                modifier = modifier2;
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z3) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    horizontal2 = horizontalM5022c;
                    i5 &= -57345;
                }
                if (i8 != 0) {
                    verticalM16920l = Alignment.INSTANCE.m16920l();
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    z4 = z3;
                    vertical2 = verticalM16920l;
                    modifier3 = modifier;
                } else {
                    modifier3 = modifier;
                    z4 = z3;
                    vertical2 = verticalM16920l;
                    flingBehaviorM4722a = flingBehavior2;
                }
            }
            i11 = i5;
            Arrangement.Horizontal horizontal11118 = horizontal2;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
            }
            m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal11118, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            horizontal2 = horizontal11118;
            paddingValues2 = paddingValuesM5383a;
            flingBehavior3 = flingBehaviorM4722a;
            z5 = z4;
            modifier4 = modifier3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                modifier = modifier2;
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z3) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    horizontal2 = horizontalM5022c;
                    i5 &= -57345;
                }
                if (i8 != 0) {
                    verticalM16920l = Alignment.INSTANCE.m16920l();
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    z4 = z3;
                    vertical2 = verticalM16920l;
                    modifier3 = modifier;
                } else {
                    modifier3 = modifier;
                    z4 = z3;
                    vertical2 = verticalM16920l;
                    flingBehaviorM4722a = flingBehavior2;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                modifier = modifier2;
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z3) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    horizontal2 = horizontalM5022c;
                    i5 &= -57345;
                }
                if (i8 != 0) {
                    verticalM16920l = Alignment.INSTANCE.m16920l();
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    z4 = z3;
                    vertical2 = verticalM16920l;
                    modifier3 = modifier;
                } else {
                    modifier3 = modifier;
                    z4 = z3;
                    vertical2 = verticalM16920l;
                    flingBehaviorM4722a = flingBehavior2;
                }
            }
            i11 = i5;
            Arrangement.Horizontal horizontal11119 = horizontal2;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(407929823, i11, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
            }
            m5704d(modifier3, lazyListStateM5895c, paddingValuesM5383a, z4, horizontal11119, vertical2, flingBehaviorM4722a, true, function1, composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            horizontal2 = horizontal11119;
            paddingValues2 = paddingValuesM5383a;
            flingBehavior3 = flingBehaviorM4722a;
            z5 = z4;
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier110 = modifier4;
            final LazyListState lazyListState17 = lazyListStateM5895c;
            final Arrangement.Horizontal horizontal111110 = horizontal2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5708b(Composer composer2, int i17) {
                    LazyDslKt.m5703c(modifier110, lazyListState17, paddingValues2, z5, horizontal111110, vertical2, flingBehavior3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m5708b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0115  */
    /* JADX WARN: Code duplicated, block: B:106:0x012c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0139  */
    /* JADX WARN: Code duplicated, block: B:121:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0163  */
    /* JADX WARN: Code duplicated, block: B:123:0x0166  */
    /* JADX WARN: Code duplicated, block: B:126:0x016d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0175  */
    /* JADX WARN: Code duplicated, block: B:129:0x0179  */
    /* JADX WARN: Code duplicated, block: B:130:0x0183  */
    /* JADX WARN: Code duplicated, block: B:133:0x0187  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0190  */
    /* JADX WARN: Code duplicated, block: B:139:0x0195  */
    /* JADX WARN: Code duplicated, block: B:141:0x019c  */
    /* JADX WARN: Code duplicated, block: B:143:0x019f  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:157:0x021a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0227  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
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
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:97:0x0104  */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    /* JADX INFO: renamed from: d */
    public static final void m5704d(Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, boolean z2, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, FlingBehavior flingBehavior, boolean z3, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        PaddingValues paddingValues2;
        int i6;
        boolean z4;
        int i7;
        Arrangement.Horizontal horizontal2;
        int i8;
        Alignment.Vertical vertical2;
        int i9;
        FlingBehavior flingBehavior2;
        int i10;
        int i11;
        int i12;
        Modifier modifier2;
        LazyListState lazyListStateM5895c;
        PaddingValues paddingValuesM5383a;
        boolean z5;
        Arrangement.Horizontal horizontalM5022c;
        Alignment.Vertical verticalM16920l;
        FlingBehavior flingBehaviorM4722a;
        boolean z6;
        Arrangement arrangement;
        final boolean z7;
        final Arrangement.Horizontal horizontal3;
        final FlingBehavior flingBehavior3;
        boolean z8;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i13;
        Composer composerMo14944y = composer.mo14944y(-1724297413);
        int i14 = i4 & 1;
        if (i14 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ((i4 & 2) == 0 && composerMo14944y.mo14935p(lazyListState)) ? 32 : 16;
        }
        int i15 = i4 & 4;
        if (i15 == 0) {
            if ((i3 & 384) == 0) {
                paddingValues2 = paddingValues;
                i5 |= composerMo14944y.mo14935p(paddingValues2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z4 = z2;
                    if (composerMo14944y.mo14938s(z4)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        horizontal2 = horizontal;
                        if (composerMo14944y.mo14935p(horizontal2)) {
                            i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i13;
                    } else {
                        horizontal2 = horizontal;
                    }
                    i13 = Segment.SIZE;
                    i5 |= i13;
                } else {
                    horizontal2 = horizontal;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        vertical2 = vertical;
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            flingBehavior2 = flingBehavior;
                            int i16 = composerMo14944y.mo14935p(flingBehavior2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                            i5 |= i16;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i10 = i4 & 128;
                    if (i10 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 256) != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i12 = 67108864;
                            } else {
                                i12 = 33554432;
                            }
                            i5 |= i12;
                        }
                        if ((i5 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i14 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 2) != 0) {
                                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -113;
                                } else {
                                    lazyListStateM5895c = lazyListState;
                                }
                                if (i15 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                z5 = i6 == 0 ? z4 : false;
                                if ((i4 & 16) != 0) {
                                    arrangement = Arrangement.f7231a;
                                    if (z5) {
                                        horizontalM5022c = arrangement.m5022c();
                                    } else {
                                        horizontalM5022c = arrangement.m5026g();
                                    }
                                    i5 &= -57345;
                                } else {
                                    horizontalM5022c = horizontal2;
                                }
                                if (i8 != 0) {
                                    verticalM16920l = Alignment.INSTANCE.m16920l();
                                } else {
                                    verticalM16920l = vertical2;
                                }
                                if ((i4 & 64) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    flingBehaviorM4722a = flingBehavior2;
                                }
                                if (i10 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z3;
                                }
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 2) != 0) {
                                    i5 &= -113;
                                }
                                if ((i4 & 16) != 0) {
                                    i5 &= -57345;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                                modifier2 = modifier;
                                lazyListStateM5895c = lazyListState;
                                z6 = z3;
                                paddingValuesM5383a = paddingValues2;
                                z5 = z4;
                                horizontalM5022c = horizontal2;
                                verticalM16920l = vertical2;
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                            }
                            int i17 = i5 >> 3;
                            LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i17) | (i17 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z7 = z5;
                            horizontal3 = horizontalM5022c;
                            flingBehavior3 = flingBehaviorM4722a;
                            z8 = z6;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier2 = modifier;
                            lazyListStateM5895c = lazyListState;
                            paddingValuesM5383a = paddingValues2;
                            z7 = z4;
                            horizontal3 = horizontal2;
                            verticalM16920l = vertical2;
                            flingBehavior3 = flingBehavior2;
                            z8 = z3;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier3 = modifier2;
                            final LazyListState lazyListState2 = lazyListStateM5895c;
                            final PaddingValues paddingValues3 = paddingValuesM5383a;
                            final Alignment.Vertical vertical3 = verticalM16920l;
                            final boolean z9 = z8;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5707b(Composer composer2, int i18) {
                                    LazyDslKt.m5704d(modifier3, lazyListState2, paddingValues3, z7, horizontal3, vertical3, flingBehavior3, z9, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5707b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i18 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i18) | (i18 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i19 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i19) | (i19 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier2;
                        final LazyListState lazyListState3 = lazyListStateM5895c;
                        final PaddingValues paddingValues4 = paddingValuesM5383a;
                        final Alignment.Vertical vertical4 = verticalM16920l;
                        final boolean z10 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5707b(Composer composer2, int i110) {
                                LazyDslKt.m5704d(modifier4, lazyListState3, paddingValues4, z7, horizontal3, vertical4, flingBehavior3, z10, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5707b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                vertical2 = vertical;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i5 |= i12;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i110 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i110) | (i110 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i111 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i111) | (i111 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier2;
                        final LazyListState lazyListState4 = lazyListStateM5895c;
                        final PaddingValues paddingValues5 = paddingValuesM5383a;
                        final Alignment.Vertical vertical5 = verticalM16920l;
                        final boolean z11 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5707b(Composer composer2, int i112) {
                                LazyDslKt.m5704d(modifier5, lazyListState4, paddingValues5, z7, horizontal3, vertical5, flingBehavior3, z11, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5707b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i112 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i112) | (i112 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i113 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i113) | (i113 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier2;
                    final LazyListState lazyListState5 = lazyListStateM5895c;
                    final PaddingValues paddingValues6 = paddingValuesM5383a;
                    final Alignment.Vertical vertical6 = verticalM16920l;
                    final boolean z12 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5707b(Composer composer2, int i114) {
                            LazyDslKt.m5704d(modifier6, lazyListState5, paddingValues6, z7, horizontal3, vertical6, flingBehavior3, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5707b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z4 = z2;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i13;
                } else {
                    horizontal2 = horizontal;
                }
                i13 = Segment.SIZE;
                i5 |= i13;
            } else {
                horizontal2 = horizontal;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i5 |= i12;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i114 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i114) | (i114 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i115 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i115) | (i115 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier7 = modifier2;
                        final LazyListState lazyListState6 = lazyListStateM5895c;
                        final PaddingValues paddingValues7 = paddingValuesM5383a;
                        final Alignment.Vertical vertical7 = verticalM16920l;
                        final boolean z13 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5707b(Composer composer2, int i116) {
                                LazyDslKt.m5704d(modifier7, lazyListState6, paddingValues7, z7, horizontal3, vertical7, flingBehavior3, z13, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5707b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i116 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i116) | (i116 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i117 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i117) | (i117 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier2;
                    final LazyListState lazyListState7 = lazyListStateM5895c;
                    final PaddingValues paddingValues8 = paddingValuesM5383a;
                    final Alignment.Vertical vertical8 = verticalM16920l;
                    final boolean z14 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5707b(Composer composer2, int i118) {
                            LazyDslKt.m5704d(modifier8, lazyListState7, paddingValues8, z7, horizontal3, vertical8, flingBehavior3, z14, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5707b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            vertical2 = vertical;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i5 |= i12;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i118 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i118) | (i118 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i119 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i119) | (i119 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier2;
                    final LazyListState lazyListState8 = lazyListStateM5895c;
                    final PaddingValues paddingValues9 = paddingValuesM5383a;
                    final Alignment.Vertical vertical9 = verticalM16920l;
                    final boolean z15 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5707b(Composer composer2, int i1110) {
                            LazyDslKt.m5704d(modifier9, lazyListState8, paddingValues9, z7, horizontal3, vertical9, flingBehavior3, z15, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5707b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i1110 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1110) | (i1110 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i1111 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1111) | (i1111 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier2;
                final LazyListState lazyListState9 = lazyListStateM5895c;
                final PaddingValues paddingValues10 = paddingValuesM5383a;
                final Alignment.Vertical vertical10 = verticalM16920l;
                final boolean z16 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5707b(Composer composer2, int i1112) {
                        LazyDslKt.m5704d(modifier10, lazyListState9, paddingValues10, z7, horizontal3, vertical10, flingBehavior3, z16, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5707b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        paddingValues2 = paddingValues;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z4 = z2;
                if (composerMo14944y.mo14938s(z4)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i13;
                } else {
                    horizontal2 = horizontal;
                }
                i13 = Segment.SIZE;
                i5 |= i13;
            } else {
                horizontal2 = horizontal;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        flingBehavior2 = flingBehavior;
                        if (composerMo14944y.mo14935p(flingBehavior2)) {
                        }
                        i5 |= i16;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i5 |= i12;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i1112 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1112) | (i1112 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 2) != 0) {
                                lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                                i5 &= -113;
                            } else {
                                lazyListStateM5895c = lazyListState;
                            }
                            if (i15 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i6 == 0) {
                            }
                            if ((i4 & 16) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -57345;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i8 != 0) {
                                verticalM16920l = Alignment.INSTANCE.m16920l();
                            } else {
                                verticalM16920l = vertical2;
                            }
                            if ((i4 & 64) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                flingBehaviorM4722a = flingBehavior2;
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i1113 = i5 >> 3;
                        LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1113) | (i1113 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior3 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier11 = modifier2;
                        final LazyListState lazyListState10 = lazyListStateM5895c;
                        final PaddingValues paddingValues11 = paddingValuesM5383a;
                        final Alignment.Vertical vertical11 = verticalM16920l;
                        final boolean z17 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5707b(Composer composer2, int i1114) {
                                LazyDslKt.m5704d(modifier11, lazyListState10, paddingValues11, z7, horizontal3, vertical11, flingBehavior3, z17, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5707b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i1114 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1114) | (i1114 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i1115 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1115) | (i1115 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier12 = modifier2;
                    final LazyListState lazyListState11 = lazyListStateM5895c;
                    final PaddingValues paddingValues12 = paddingValuesM5383a;
                    final Alignment.Vertical vertical12 = verticalM16920l;
                    final boolean z18 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5707b(Composer composer2, int i1116) {
                            LazyDslKt.m5704d(modifier12, lazyListState11, paddingValues12, z7, horizontal3, vertical12, flingBehavior3, z18, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5707b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            vertical2 = vertical;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i5 |= i12;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i1116 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1116) | (i1116 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i1117 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1117) | (i1117 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier2;
                    final LazyListState lazyListState12 = lazyListStateM5895c;
                    final PaddingValues paddingValues13 = paddingValuesM5383a;
                    final Alignment.Vertical vertical13 = verticalM16920l;
                    final boolean z19 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5707b(Composer composer2, int i1118) {
                            LazyDslKt.m5704d(modifier13, lazyListState12, paddingValues13, z7, horizontal3, vertical13, flingBehavior3, z19, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5707b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i1118 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1118) | (i1118 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i1119 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i1119) | (i1119 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier14 = modifier2;
                final LazyListState lazyListState13 = lazyListStateM5895c;
                final PaddingValues paddingValues14 = paddingValuesM5383a;
                final Alignment.Vertical vertical14 = verticalM16920l;
                final boolean z110 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5707b(Composer composer2, int i11110) {
                        LazyDslKt.m5704d(modifier14, lazyListState13, paddingValues14, z7, horizontal3, vertical14, flingBehavior3, z110, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5707b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z4 = z2;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                horizontal2 = horizontal;
                if (composerMo14944y.mo14935p(horizontal2)) {
                    i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i13;
            } else {
                horizontal2 = horizontal;
            }
            i13 = Segment.SIZE;
            i5 |= i13;
        } else {
            horizontal2 = horizontal;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                vertical2 = vertical;
                if (composerMo14944y.mo14935p(vertical2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    flingBehavior2 = flingBehavior;
                    if (composerMo14944y.mo14935p(flingBehavior2)) {
                    }
                    i5 |= i16;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i5 |= i12;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i11110 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11110) | (i11110 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 2) != 0) {
                            lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                            i5 &= -113;
                        } else {
                            lazyListStateM5895c = lazyListState;
                        }
                        if (i15 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i6 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -57345;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i8 != 0) {
                            verticalM16920l = Alignment.INSTANCE.m16920l();
                        } else {
                            verticalM16920l = vertical2;
                        }
                        if ((i4 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior2;
                        }
                        if (i10 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i11111 = i5 >> 3;
                    LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11111) | (i11111 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior3 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier15 = modifier2;
                    final LazyListState lazyListState14 = lazyListStateM5895c;
                    final PaddingValues paddingValues15 = paddingValuesM5383a;
                    final Alignment.Vertical vertical15 = verticalM16920l;
                    final boolean z111 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5707b(Composer composer2, int i11112) {
                            LazyDslKt.m5704d(modifier15, lazyListState14, paddingValues15, z7, horizontal3, vertical15, flingBehavior3, z111, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5707b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i11112 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11112) | (i11112 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i11113 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11113) | (i11113 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier16 = modifier2;
                final LazyListState lazyListState15 = lazyListStateM5895c;
                final PaddingValues paddingValues16 = paddingValuesM5383a;
                final Alignment.Vertical vertical16 = verticalM16920l;
                final boolean z112 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5707b(Composer composer2, int i11114) {
                        LazyDslKt.m5704d(modifier16, lazyListState15, paddingValues16, z7, horizontal3, vertical16, flingBehavior3, z112, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5707b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        vertical2 = vertical;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                flingBehavior2 = flingBehavior;
                if (composerMo14944y.mo14935p(flingBehavior2)) {
                }
                i5 |= i16;
            } else {
                flingBehavior2 = flingBehavior;
            }
            i5 |= i16;
        } else {
            flingBehavior2 = flingBehavior;
        }
        i10 = i4 & 128;
        if (i10 != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14938s(z3)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        }
        if ((i4 & 256) != 0) {
            if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i5 |= i12;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i11114 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11114) | (i11114 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                        i5 &= -113;
                    } else {
                        lazyListStateM5895c = lazyListState;
                    }
                    if (i15 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i6 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -57345;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i8 != 0) {
                        verticalM16920l = Alignment.INSTANCE.m16920l();
                    } else {
                        verticalM16920l = vertical2;
                    }
                    if ((i4 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior2;
                    }
                    if (i10 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i11115 = i5 >> 3;
                LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11115) | (i11115 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior3 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier2;
                final LazyListState lazyListState16 = lazyListStateM5895c;
                final PaddingValues paddingValues17 = paddingValuesM5383a;
                final Alignment.Vertical vertical17 = verticalM16920l;
                final boolean z113 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5707b(Composer composer2, int i11116) {
                        LazyDslKt.m5704d(modifier17, lazyListState16, paddingValues17, z7, horizontal3, vertical17, flingBehavior3, z113, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5707b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 100663296;
        if ((i5 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    i5 &= -113;
                } else {
                    lazyListStateM5895c = lazyListState;
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i6 == 0) {
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    i5 &= -57345;
                } else {
                    horizontalM5022c = horizontal2;
                }
                if (i8 != 0) {
                    verticalM16920l = Alignment.INSTANCE.m16920l();
                } else {
                    verticalM16920l = vertical2;
                }
                if ((i4 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior2;
                }
                if (i10 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    i5 &= -113;
                } else {
                    lazyListStateM5895c = lazyListState;
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i6 == 0) {
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    i5 &= -57345;
                } else {
                    horizontalM5022c = horizontal2;
                }
                if (i8 != 0) {
                    verticalM16920l = Alignment.INSTANCE.m16920l();
                } else {
                    verticalM16920l = vertical2;
                }
                if ((i4 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior2;
                }
                if (i10 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
            }
            int i11116 = i5 >> 3;
            LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11116) | (i11116 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z7 = z5;
            horizontal3 = horizontalM5022c;
            flingBehavior3 = flingBehaviorM4722a;
            z8 = z6;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    i5 &= -113;
                } else {
                    lazyListStateM5895c = lazyListState;
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i6 == 0) {
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    i5 &= -57345;
                } else {
                    horizontalM5022c = horizontal2;
                }
                if (i8 != 0) {
                    verticalM16920l = Alignment.INSTANCE.m16920l();
                } else {
                    verticalM16920l = vertical2;
                }
                if ((i4 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior2;
                }
                if (i10 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    lazyListStateM5895c = LazyListStateKt.m5895c(0, 0, composerMo14944y, 0, 3);
                    i5 &= -113;
                } else {
                    lazyListStateM5895c = lazyListState;
                }
                if (i15 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i6 == 0) {
                }
                if ((i4 & 16) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    i5 &= -57345;
                } else {
                    horizontalM5022c = horizontal2;
                }
                if (i8 != 0) {
                    verticalM16920l = Alignment.INSTANCE.m16920l();
                } else {
                    verticalM16920l = vertical2;
                }
                if ((i4 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior2;
                }
                if (i10 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1724297413, i5, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
            }
            int i11117 = i5 >> 3;
            LazyListKt.m5770a(modifier2, lazyListStateM5895c, paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, 0, null, null, verticalM16920l, horizontalM5022c, function1, composerMo14944y, (i5 & 14) | 24576 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (458752 & i11117) | (i11117 & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 18) & 896), 896);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z7 = z5;
            horizontal3 = horizontalM5022c;
            flingBehavior3 = flingBehaviorM4722a;
            z8 = z6;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier18 = modifier2;
            final LazyListState lazyListState17 = lazyListStateM5895c;
            final PaddingValues paddingValues18 = paddingValuesM5383a;
            final Alignment.Vertical vertical18 = verticalM16920l;
            final boolean z114 = z8;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5707b(Composer composer2, int i11118) {
                    LazyDslKt.m5704d(modifier18, lazyListState17, paddingValues18, z7, horizontal3, vertical18, flingBehavior3, z114, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m5707b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
