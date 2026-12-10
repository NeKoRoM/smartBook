package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0083\u0001\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0083\u0001\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010!\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "columns", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "", "reverseLayout", "Landroidx/compose/ui/unit/Dp;", "verticalItemSpacing", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingBehavior", "userScrollEnabled", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;", "", "Lkotlin/ExtensionFunctionType;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/PaddingValues;ZFLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "c", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "rows", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "horizontalItemSpacing", "a", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyStaggeredGridDslKt {
    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0112  */
    /* JADX WARN: Code duplicated, block: B:105:0x0116  */
    /* JADX WARN: Code duplicated, block: B:107:0x011e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0121  */
    /* JADX WARN: Code duplicated, block: B:112:0x012f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0148  */
    /* JADX WARN: Code duplicated, block: B:118:0x0152  */
    /* JADX WARN: Code duplicated, block: B:128:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0176  */
    /* JADX WARN: Code duplicated, block: B:130:0x0179  */
    /* JADX WARN: Code duplicated, block: B:133:0x0180  */
    /* JADX WARN: Code duplicated, block: B:134:0x0188  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0196  */
    /* JADX WARN: Code duplicated, block: B:139:0x0199  */
    /* JADX WARN: Code duplicated, block: B:141:0x019c  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:158:0x023c  */
    /* JADX WARN: Code duplicated, block: B:162:0x024b  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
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
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x0100  */
    /* JADX WARN: Code duplicated, block: B:97:0x0103  */
    /* JADX INFO: renamed from: a */
    public static final void m6406a(final StaggeredGridCells staggeredGridCells, Modifier modifier, LazyStaggeredGridState lazyStaggeredGridState, PaddingValues paddingValues, boolean z2, Arrangement.Vertical vertical, float f3, FlingBehavior flingBehavior, boolean z3, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        PaddingValues paddingValues2;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        Arrangement.Vertical vertical2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Modifier modifier2;
        LazyStaggeredGridState lazyStaggeredGridStateM6608a;
        PaddingValues paddingValuesM5383a;
        Arrangement.Vertical verticalM5034o;
        float fM23553h;
        FlingBehavior flingBehaviorM4722a;
        boolean z5;
        final LazyStaggeredGridState lazyStaggeredGridState2;
        float f4;
        final boolean z6;
        final Arrangement.Vertical vertical3;
        boolean z7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-8666074);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(staggeredGridCells) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i17 = i4 & 2;
        if (i17 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) != 0) {
                i5 |= ((i4 & 4) == 0 || !composerMo14944y.mo14911N(lazyStaggeredGridState)) ? 128 : 256;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        z4 = z2;
                        if (composerMo14944y.mo14938s(z4)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 32;
                    if (i10 != 0) {
                        if ((196608 & i3) == 0) {
                            vertical2 = vertical;
                            if (composerMo14944y.mo14935p(vertical2)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                        i12 = i4 & 64;
                        if (i12 != 0) {
                            i5 |= 1572864;
                        } else if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14939t(f3)) {
                                i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i13 = 524288;
                            }
                            i5 |= i13;
                        }
                        if ((i3 & 12582912) != 0) {
                            i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                        }
                        i14 = i4 & 256;
                        if (i14 != 0) {
                            i5 |= 100663296;
                        } else if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14938s(z3)) {
                                i15 = 67108864;
                            } else {
                                i15 = 33554432;
                            }
                            i5 |= i15;
                        }
                        if ((i4 & 512) != 0) {
                            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                                if (composerMo14944y.mo14911N(function1)) {
                                    i16 = DriveFile.MODE_WRITE_ONLY;
                                } else {
                                    i16 = DriveFile.MODE_READ_ONLY;
                                }
                                i5 |= i16;
                            }
                            if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                                composerMo14944y.mo14912O();
                                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                    if (i17 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    } else {
                                        modifier2 = modifier;
                                    }
                                    if ((i4 & 4) != 0) {
                                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                        i5 &= -897;
                                    } else {
                                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                    }
                                    if (i6 != 0) {
                                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                    } else {
                                        paddingValuesM5383a = paddingValues2;
                                    }
                                    if (i8 != 0) {
                                        z4 = false;
                                    }
                                    if (i10 != 0) {
                                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                    } else {
                                        verticalM5034o = vertical2;
                                    }
                                    if (i12 != 0) {
                                        fM23553h = C1840Dp.m23553h(0);
                                    } else {
                                        fM23553h = f3;
                                    }
                                    if ((i4 & 128) != 0) {
                                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                        i5 &= -29360129;
                                    } else {
                                        flingBehaviorM4722a = flingBehavior;
                                    }
                                    if (i14 != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = z3;
                                    }
                                } else {
                                    composerMo14944y.mo14930k();
                                    if ((i4 & 4) != 0) {
                                        i5 &= -897;
                                    }
                                    if ((i4 & 128) != 0) {
                                        i5 &= -29360129;
                                    }
                                    modifier2 = modifier;
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                    fM23553h = f3;
                                    flingBehaviorM4722a = flingBehavior;
                                    z5 = z3;
                                    paddingValuesM5383a = paddingValues2;
                                    verticalM5034o = vertical2;
                                }
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                                }
                                int i18 = i5 >> 3;
                                int i19 = i5 << 6;
                                Arrangement.Vertical vertical4 = verticalM5034o;
                                int i20 = i5 << 3;
                                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i18 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i19 & 7168) | ((i5 >> 6) & 14) | 48 | (i20 & 57344) | (i20 & 458752) | (3670016 & i18) | (29360128 & i18) | (i19 & 234881024), (i5 >> 27) & 14, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                                f4 = fM23553h;
                                z6 = z4;
                                vertical3 = vertical4;
                                z7 = z5;
                            } else {
                                composerMo14944y.mo14930k();
                                modifier2 = modifier;
                                lazyStaggeredGridState2 = lazyStaggeredGridState;
                                flingBehaviorM4722a = flingBehavior;
                                paddingValuesM5383a = paddingValues2;
                                z6 = z4;
                                vertical3 = vertical2;
                                f4 = f3;
                                z7 = z3;
                            }
                            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                            if (scopeUpdateScopeMo14898A != null) {
                                final Modifier modifier3 = modifier2;
                                final PaddingValues paddingValues3 = paddingValuesM5383a;
                                final float f5 = f4;
                                final FlingBehavior flingBehavior2 = flingBehaviorM4722a;
                                final boolean z8 = z7;
                                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m6410b(Composer composer2, int i21) {
                                        LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier3, lazyStaggeredGridState2, paddingValues3, z6, vertical3, f5, flingBehavior2, z8, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m6410b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        }
                        i5 |= DriveFile.MODE_READ_WRITE;
                        if ((i5 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i110 = i5 >> 3;
                            int i111 = i5 << 6;
                            Arrangement.Vertical vertical5 = verticalM5034o;
                            int i21 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111 & 7168) | ((i5 >> 6) & 14) | 48 | (i21 & 57344) | (i21 & 458752) | (3670016 & i110) | (29360128 & i110) | (i111 & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            f4 = fM23553h;
                            z6 = z4;
                            vertical3 = vertical5;
                            z7 = z5;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i112 = i5 >> 3;
                            int i113 = i5 << 6;
                            Arrangement.Vertical vertical6 = verticalM5034o;
                            int i22 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i113 & 7168) | ((i5 >> 6) & 14) | 48 | (i22 & 57344) | (i22 & 458752) | (3670016 & i112) | (29360128 & i112) | (i113 & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            f4 = fM23553h;
                            z6 = z4;
                            vertical3 = vertical6;
                            z7 = z5;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier2;
                            final PaddingValues paddingValues4 = paddingValuesM5383a;
                            final float f6 = f4;
                            final FlingBehavior flingBehavior3 = flingBehaviorM4722a;
                            final boolean z9 = z7;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6410b(Composer composer2, int i23) {
                                    LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier4, lazyStaggeredGridState2, paddingValues4, z6, vertical3, f6, flingBehavior3, z9, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6410b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    vertical2 = vertical;
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i14 = i4 & 256;
                    if (i14 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i16 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i16 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i16;
                        }
                        if ((i5 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i114 = i5 >> 3;
                            int i115 = i5 << 6;
                            Arrangement.Vertical vertical7 = verticalM5034o;
                            int i23 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i115 & 7168) | ((i5 >> 6) & 14) | 48 | (i23 & 57344) | (i23 & 458752) | (3670016 & i114) | (29360128 & i114) | (i115 & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            f4 = fM23553h;
                            z6 = z4;
                            vertical3 = vertical7;
                            z7 = z5;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i116 = i5 >> 3;
                            int i117 = i5 << 6;
                            Arrangement.Vertical vertical8 = verticalM5034o;
                            int i24 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i117 & 7168) | ((i5 >> 6) & 14) | 48 | (i24 & 57344) | (i24 & 458752) | (3670016 & i116) | (29360128 & i116) | (i117 & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            f4 = fM23553h;
                            z6 = z4;
                            vertical3 = vertical8;
                            z7 = z5;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier5 = modifier2;
                            final PaddingValues paddingValues5 = paddingValuesM5383a;
                            final float f7 = f4;
                            final FlingBehavior flingBehavior4 = flingBehaviorM4722a;
                            final boolean z10 = z7;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6410b(Composer composer2, int i25) {
                                    LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier5, lazyStaggeredGridState2, paddingValues5, z6, vertical3, f7, flingBehavior4, z10, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6410b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i118 = i5 >> 3;
                        int i119 = i5 << 6;
                        Arrangement.Vertical vertical9 = verticalM5034o;
                        int i25 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i119 & 7168) | ((i5 >> 6) & 14) | 48 | (i25 & 57344) | (i25 & 458752) | (3670016 & i118) | (29360128 & i118) | (i119 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical9;
                        z7 = z5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1110 = i5 >> 3;
                        int i1111 = i5 << 6;
                        Arrangement.Vertical vertical10 = verticalM5034o;
                        int i26 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111 & 7168) | ((i5 >> 6) & 14) | 48 | (i26 & 57344) | (i26 & 458752) | (3670016 & i1110) | (29360128 & i1110) | (i1111 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical10;
                        z7 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier2;
                        final PaddingValues paddingValues6 = paddingValuesM5383a;
                        final float f8 = f4;
                        final FlingBehavior flingBehavior5 = flingBehaviorM4722a;
                        final boolean z11 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6410b(Composer composer2, int i27) {
                                LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier6, lazyStaggeredGridState2, paddingValues6, z6, vertical3, f8, flingBehavior5, z11, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                z4 = z2;
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        vertical2 = vertical;
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i14 = i4 & 256;
                    if (i14 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i16 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i16 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i16;
                        }
                        if ((i5 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i1112 = i5 >> 3;
                            int i1113 = i5 << 6;
                            Arrangement.Vertical vertical11 = verticalM5034o;
                            int i27 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1113 & 7168) | ((i5 >> 6) & 14) | 48 | (i27 & 57344) | (i27 & 458752) | (3670016 & i1112) | (29360128 & i1112) | (i1113 & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            f4 = fM23553h;
                            z6 = z4;
                            vertical3 = vertical11;
                            z7 = z5;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i1114 = i5 >> 3;
                            int i1115 = i5 << 6;
                            Arrangement.Vertical vertical12 = verticalM5034o;
                            int i28 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1115 & 7168) | ((i5 >> 6) & 14) | 48 | (i28 & 57344) | (i28 & 458752) | (3670016 & i1114) | (29360128 & i1114) | (i1115 & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            f4 = fM23553h;
                            z6 = z4;
                            vertical3 = vertical12;
                            z7 = z5;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier7 = modifier2;
                            final PaddingValues paddingValues7 = paddingValuesM5383a;
                            final float f9 = f4;
                            final FlingBehavior flingBehavior6 = flingBehaviorM4722a;
                            final boolean z12 = z7;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6410b(Composer composer2, int i29) {
                                    LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier7, lazyStaggeredGridState2, paddingValues7, z6, vertical3, f9, flingBehavior6, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6410b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1116 = i5 >> 3;
                        int i1117 = i5 << 6;
                        Arrangement.Vertical vertical13 = verticalM5034o;
                        int i29 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1117 & 7168) | ((i5 >> 6) & 14) | 48 | (i29 & 57344) | (i29 & 458752) | (3670016 & i1116) | (29360128 & i1116) | (i1117 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical13;
                        z7 = z5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1118 = i5 >> 3;
                        int i1119 = i5 << 6;
                        Arrangement.Vertical vertical14 = verticalM5034o;
                        int i210 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1119 & 7168) | ((i5 >> 6) & 14) | 48 | (i210 & 57344) | (i210 & 458752) | (3670016 & i1118) | (29360128 & i1118) | (i1119 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical14;
                        z7 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier2;
                        final PaddingValues paddingValues8 = paddingValuesM5383a;
                        final float f10 = f4;
                        final FlingBehavior flingBehavior7 = flingBehaviorM4722a;
                        final boolean z13 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6410b(Composer composer2, int i211) {
                                LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier8, lazyStaggeredGridState2, paddingValues8, z6, vertical3, f10, flingBehavior7, z13, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                vertical2 = vertical;
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i11110 = i5 >> 3;
                        int i11111 = i5 << 6;
                        Arrangement.Vertical vertical15 = verticalM5034o;
                        int i211 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111 & 7168) | ((i5 >> 6) & 14) | 48 | (i211 & 57344) | (i211 & 458752) | (3670016 & i11110) | (29360128 & i11110) | (i11111 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical15;
                        z7 = z5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i11112 = i5 >> 3;
                        int i11113 = i5 << 6;
                        Arrangement.Vertical vertical16 = verticalM5034o;
                        int i212 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11113 & 7168) | ((i5 >> 6) & 14) | 48 | (i212 & 57344) | (i212 & 458752) | (3670016 & i11112) | (29360128 & i11112) | (i11113 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical16;
                        z7 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier9 = modifier2;
                        final PaddingValues paddingValues9 = paddingValuesM5383a;
                        final float f11 = f4;
                        final FlingBehavior flingBehavior8 = flingBehaviorM4722a;
                        final boolean z14 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6410b(Composer composer2, int i213) {
                                LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier9, lazyStaggeredGridState2, paddingValues9, z6, vertical3, f11, flingBehavior8, z14, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11114 = i5 >> 3;
                    int i11115 = i5 << 6;
                    Arrangement.Vertical vertical17 = verticalM5034o;
                    int i213 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11115 & 7168) | ((i5 >> 6) & 14) | 48 | (i213 & 57344) | (i213 & 458752) | (3670016 & i11114) | (29360128 & i11114) | (i11115 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical17;
                    z7 = z5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11116 = i5 >> 3;
                    int i11117 = i5 << 6;
                    Arrangement.Vertical vertical18 = verticalM5034o;
                    int i214 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11117 & 7168) | ((i5 >> 6) & 14) | 48 | (i214 & 57344) | (i214 & 458752) | (3670016 & i11116) | (29360128 & i11116) | (i11117 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical18;
                    z7 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier2;
                    final PaddingValues paddingValues10 = paddingValuesM5383a;
                    final float f12 = f4;
                    final FlingBehavior flingBehavior9 = flingBehaviorM4722a;
                    final boolean z15 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6410b(Composer composer2, int i215) {
                            LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier10, lazyStaggeredGridState2, paddingValues10, z6, vertical3, f12, flingBehavior9, z15, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            paddingValues2 = paddingValues;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z4 = z2;
                    if (composerMo14944y.mo14938s(z4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        vertical2 = vertical;
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i14 = i4 & 256;
                    if (i14 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i16 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i16 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i16;
                        }
                        if ((i5 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i11118 = i5 >> 3;
                            int i11119 = i5 << 6;
                            Arrangement.Vertical vertical19 = verticalM5034o;
                            int i215 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11119 & 7168) | ((i5 >> 6) & 14) | 48 | (i215 & 57344) | (i215 & 458752) | (3670016 & i11118) | (29360128 & i11118) | (i11119 & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            f4 = fM23553h;
                            z6 = z4;
                            vertical3 = vertical19;
                            z7 = z5;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i111110 = i5 >> 3;
                            int i111111 = i5 << 6;
                            Arrangement.Vertical vertical110 = verticalM5034o;
                            int i216 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111 & 7168) | ((i5 >> 6) & 14) | 48 | (i216 & 57344) | (i216 & 458752) | (3670016 & i111110) | (29360128 & i111110) | (i111111 & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            f4 = fM23553h;
                            z6 = z4;
                            vertical3 = vertical110;
                            z7 = z5;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier11 = modifier2;
                            final PaddingValues paddingValues11 = paddingValuesM5383a;
                            final float f13 = f4;
                            final FlingBehavior flingBehavior10 = flingBehaviorM4722a;
                            final boolean z16 = z7;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6410b(Composer composer2, int i217) {
                                    LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier11, lazyStaggeredGridState2, paddingValues11, z6, vertical3, f13, flingBehavior10, z16, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6410b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111112 = i5 >> 3;
                        int i111113 = i5 << 6;
                        Arrangement.Vertical vertical111 = verticalM5034o;
                        int i217 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111113 & 7168) | ((i5 >> 6) & 14) | 48 | (i217 & 57344) | (i217 & 458752) | (3670016 & i111112) | (29360128 & i111112) | (i111113 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical111;
                        z7 = z5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111114 = i5 >> 3;
                        int i111115 = i5 << 6;
                        Arrangement.Vertical vertical112 = verticalM5034o;
                        int i218 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111115 & 7168) | ((i5 >> 6) & 14) | 48 | (i218 & 57344) | (i218 & 458752) | (3670016 & i111114) | (29360128 & i111114) | (i111115 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical112;
                        z7 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier2;
                        final PaddingValues paddingValues12 = paddingValuesM5383a;
                        final float f14 = f4;
                        final FlingBehavior flingBehavior11 = flingBehaviorM4722a;
                        final boolean z17 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6410b(Composer composer2, int i219) {
                                LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier12, lazyStaggeredGridState2, paddingValues12, z6, vertical3, f14, flingBehavior11, z17, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                vertical2 = vertical;
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111116 = i5 >> 3;
                        int i111117 = i5 << 6;
                        Arrangement.Vertical vertical113 = verticalM5034o;
                        int i219 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111117 & 7168) | ((i5 >> 6) & 14) | 48 | (i219 & 57344) | (i219 & 458752) | (3670016 & i111116) | (29360128 & i111116) | (i111117 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical113;
                        z7 = z5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111118 = i5 >> 3;
                        int i111119 = i5 << 6;
                        Arrangement.Vertical vertical114 = verticalM5034o;
                        int i2110 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111119 & 7168) | ((i5 >> 6) & 14) | 48 | (i2110 & 57344) | (i2110 & 458752) | (3670016 & i111118) | (29360128 & i111118) | (i111119 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical114;
                        z7 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier13 = modifier2;
                        final PaddingValues paddingValues13 = paddingValuesM5383a;
                        final float f15 = f4;
                        final FlingBehavior flingBehavior12 = flingBehaviorM4722a;
                        final boolean z18 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6410b(Composer composer2, int i2111) {
                                LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier13, lazyStaggeredGridState2, paddingValues13, z6, vertical3, f15, flingBehavior12, z18, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111110 = i5 >> 3;
                    int i1111111 = i5 << 6;
                    Arrangement.Vertical vertical115 = verticalM5034o;
                    int i2111 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111 & 57344) | (i2111 & 458752) | (3670016 & i1111110) | (29360128 & i1111110) | (i1111111 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical115;
                    z7 = z5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111112 = i5 >> 3;
                    int i1111113 = i5 << 6;
                    Arrangement.Vertical vertical116 = verticalM5034o;
                    int i2112 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111113 & 7168) | ((i5 >> 6) & 14) | 48 | (i2112 & 57344) | (i2112 & 458752) | (3670016 & i1111112) | (29360128 & i1111112) | (i1111113 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical116;
                    z7 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier2;
                    final PaddingValues paddingValues14 = paddingValuesM5383a;
                    final float f16 = f4;
                    final FlingBehavior flingBehavior13 = flingBehaviorM4722a;
                    final boolean z19 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6410b(Composer composer2, int i2113) {
                            LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier14, lazyStaggeredGridState2, paddingValues14, z6, vertical3, f16, flingBehavior13, z19, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z2;
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1111114 = i5 >> 3;
                        int i1111115 = i5 << 6;
                        Arrangement.Vertical vertical117 = verticalM5034o;
                        int i2113 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111115 & 7168) | ((i5 >> 6) & 14) | 48 | (i2113 & 57344) | (i2113 & 458752) | (3670016 & i1111114) | (29360128 & i1111114) | (i1111115 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical117;
                        z7 = z5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1111116 = i5 >> 3;
                        int i1111117 = i5 << 6;
                        Arrangement.Vertical vertical118 = verticalM5034o;
                        int i2114 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111117 & 7168) | ((i5 >> 6) & 14) | 48 | (i2114 & 57344) | (i2114 & 458752) | (3670016 & i1111116) | (29360128 & i1111116) | (i1111117 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical118;
                        z7 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier15 = modifier2;
                        final PaddingValues paddingValues15 = paddingValuesM5383a;
                        final float f17 = f4;
                        final FlingBehavior flingBehavior14 = flingBehaviorM4722a;
                        final boolean z110 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6410b(Composer composer2, int i2115) {
                                LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier15, lazyStaggeredGridState2, paddingValues15, z6, vertical3, f17, flingBehavior14, z110, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111118 = i5 >> 3;
                    int i1111119 = i5 << 6;
                    Arrangement.Vertical vertical119 = verticalM5034o;
                    int i2115 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111119 & 7168) | ((i5 >> 6) & 14) | 48 | (i2115 & 57344) | (i2115 & 458752) | (3670016 & i1111118) | (29360128 & i1111118) | (i1111119 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical119;
                    z7 = z5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111110 = i5 >> 3;
                    int i11111111 = i5 << 6;
                    Arrangement.Vertical vertical1110 = verticalM5034o;
                    int i2116 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111 & 7168) | ((i5 >> 6) & 14) | 48 | (i2116 & 57344) | (i2116 & 458752) | (3670016 & i11111110) | (29360128 & i11111110) | (i11111111 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical1110;
                    z7 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier2;
                    final PaddingValues paddingValues16 = paddingValuesM5383a;
                    final float f18 = f4;
                    final FlingBehavior flingBehavior15 = flingBehaviorM4722a;
                    final boolean z111 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6410b(Composer composer2, int i2117) {
                            LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier16, lazyStaggeredGridState2, paddingValues16, z6, vertical3, f18, flingBehavior15, z111, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            vertical2 = vertical;
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i14 = i4 & 256;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111112 = i5 >> 3;
                    int i11111113 = i5 << 6;
                    Arrangement.Vertical vertical1111 = verticalM5034o;
                    int i2117 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111113 & 7168) | ((i5 >> 6) & 14) | 48 | (i2117 & 57344) | (i2117 & 458752) | (3670016 & i11111112) | (29360128 & i11111112) | (i11111113 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical1111;
                    z7 = z5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111114 = i5 >> 3;
                    int i11111115 = i5 << 6;
                    Arrangement.Vertical vertical1112 = verticalM5034o;
                    int i2118 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111115 & 7168) | ((i5 >> 6) & 14) | 48 | (i2118 & 57344) | (i2118 & 458752) | (3670016 & i11111114) | (29360128 & i11111114) | (i11111115 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical1112;
                    z7 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier17 = modifier2;
                    final PaddingValues paddingValues17 = paddingValuesM5383a;
                    final float f19 = f4;
                    final FlingBehavior flingBehavior16 = flingBehaviorM4722a;
                    final boolean z112 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6410b(Composer composer2, int i2119) {
                            LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier17, lazyStaggeredGridState2, paddingValues17, z6, vertical3, f19, flingBehavior16, z112, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111116 = i5 >> 3;
                int i11111117 = i5 << 6;
                Arrangement.Vertical vertical1113 = verticalM5034o;
                int i2119 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111117 & 7168) | ((i5 >> 6) & 14) | 48 | (i2119 & 57344) | (i2119 & 458752) | (3670016 & i11111116) | (29360128 & i11111116) | (i11111117 & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                f4 = fM23553h;
                z6 = z4;
                vertical3 = vertical1113;
                z7 = z5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111118 = i5 >> 3;
                int i11111119 = i5 << 6;
                Arrangement.Vertical vertical1114 = verticalM5034o;
                int i21110 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111119 & 7168) | ((i5 >> 6) & 14) | 48 | (i21110 & 57344) | (i21110 & 458752) | (3670016 & i11111118) | (29360128 & i11111118) | (i11111119 & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                f4 = fM23553h;
                z6 = z4;
                vertical3 = vertical1114;
                z7 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier2;
                final PaddingValues paddingValues18 = paddingValuesM5383a;
                final float f110 = f4;
                final FlingBehavior flingBehavior17 = flingBehaviorM4722a;
                final boolean z113 = z7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6410b(Composer composer2, int i21111) {
                        LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier18, lazyStaggeredGridState2, paddingValues18, z6, vertical3, f110, flingBehavior17, z113, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6410b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) != 0) {
            i5 |= ((i4 & 4) == 0 || !composerMo14944y.mo14911N(lazyStaggeredGridState)) ? 128 : 256;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                paddingValues2 = paddingValues;
                if (composerMo14944y.mo14935p(paddingValues2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z4 = z2;
                    if (composerMo14944y.mo14938s(z4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        vertical2 = vertical;
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i14 = i4 & 256;
                    if (i14 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i16 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i16 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i16;
                        }
                        if ((i5 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i111111110 = i5 >> 3;
                            int i111111111 = i5 << 6;
                            Arrangement.Vertical vertical1115 = verticalM5034o;
                            int i21111 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111111 & 7168) | ((i5 >> 6) & 14) | 48 | (i21111 & 57344) | (i21111 & 458752) | (3670016 & i111111110) | (29360128 & i111111110) | (i111111111 & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            f4 = fM23553h;
                            z6 = z4;
                            vertical3 = vertical1115;
                            z7 = z5;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    verticalM5034o = vertical2;
                                }
                                if (i12 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f3;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i111111112 = i5 >> 3;
                            int i111111113 = i5 << 6;
                            Arrangement.Vertical vertical1116 = verticalM5034o;
                            int i21112 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111113 & 7168) | ((i5 >> 6) & 14) | 48 | (i21112 & 57344) | (i21112 & 458752) | (3670016 & i111111112) | (29360128 & i111111112) | (i111111113 & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            f4 = fM23553h;
                            z6 = z4;
                            vertical3 = vertical1116;
                            z7 = z5;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier19 = modifier2;
                            final PaddingValues paddingValues19 = paddingValuesM5383a;
                            final float f111 = f4;
                            final FlingBehavior flingBehavior18 = flingBehaviorM4722a;
                            final boolean z114 = z7;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6410b(Composer composer2, int i21113) {
                                    LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier19, lazyStaggeredGridState2, paddingValues19, z6, vertical3, f111, flingBehavior18, z114, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6410b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111111114 = i5 >> 3;
                        int i111111115 = i5 << 6;
                        Arrangement.Vertical vertical1117 = verticalM5034o;
                        int i21113 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111115 & 7168) | ((i5 >> 6) & 14) | 48 | (i21113 & 57344) | (i21113 & 458752) | (3670016 & i111111114) | (29360128 & i111111114) | (i111111115 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical1117;
                        z7 = z5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111111116 = i5 >> 3;
                        int i111111117 = i5 << 6;
                        Arrangement.Vertical vertical1118 = verticalM5034o;
                        int i21114 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111117 & 7168) | ((i5 >> 6) & 14) | 48 | (i21114 & 57344) | (i21114 & 458752) | (3670016 & i111111116) | (29360128 & i111111116) | (i111111117 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical1118;
                        z7 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier110 = modifier2;
                        final PaddingValues paddingValues110 = paddingValuesM5383a;
                        final float f112 = f4;
                        final FlingBehavior flingBehavior19 = flingBehaviorM4722a;
                        final boolean z115 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6410b(Composer composer2, int i21115) {
                                LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier110, lazyStaggeredGridState2, paddingValues110, z6, vertical3, f112, flingBehavior19, z115, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                vertical2 = vertical;
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111111118 = i5 >> 3;
                        int i111111119 = i5 << 6;
                        Arrangement.Vertical vertical1119 = verticalM5034o;
                        int i21115 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111119 & 7168) | ((i5 >> 6) & 14) | 48 | (i21115 & 57344) | (i21115 & 458752) | (3670016 & i111111118) | (29360128 & i111111118) | (i111111119 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical1119;
                        z7 = z5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1111111110 = i5 >> 3;
                        int i1111111111 = i5 << 6;
                        Arrangement.Vertical vertical11110 = verticalM5034o;
                        int i21116 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111111 & 7168) | ((i5 >> 6) & 14) | 48 | (i21116 & 57344) | (i21116 & 458752) | (3670016 & i1111111110) | (29360128 & i1111111110) | (i1111111111 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical11110;
                        z7 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier111 = modifier2;
                        final PaddingValues paddingValues111 = paddingValuesM5383a;
                        final float f113 = f4;
                        final FlingBehavior flingBehavior110 = flingBehaviorM4722a;
                        final boolean z116 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6410b(Composer composer2, int i21117) {
                                LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier111, lazyStaggeredGridState2, paddingValues111, z6, vertical3, f113, flingBehavior110, z116, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111112 = i5 >> 3;
                    int i1111111113 = i5 << 6;
                    Arrangement.Vertical vertical11111 = verticalM5034o;
                    int i21117 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111113 & 7168) | ((i5 >> 6) & 14) | 48 | (i21117 & 57344) | (i21117 & 458752) | (3670016 & i1111111112) | (29360128 & i1111111112) | (i1111111113 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical11111;
                    z7 = z5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111114 = i5 >> 3;
                    int i1111111115 = i5 << 6;
                    Arrangement.Vertical vertical11112 = verticalM5034o;
                    int i21118 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111115 & 7168) | ((i5 >> 6) & 14) | 48 | (i21118 & 57344) | (i21118 & 458752) | (3670016 & i1111111114) | (29360128 & i1111111114) | (i1111111115 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical11112;
                    z7 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier112 = modifier2;
                    final PaddingValues paddingValues112 = paddingValuesM5383a;
                    final float f114 = f4;
                    final FlingBehavior flingBehavior111 = flingBehaviorM4722a;
                    final boolean z117 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6410b(Composer composer2, int i21119) {
                            LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier112, lazyStaggeredGridState2, paddingValues112, z6, vertical3, f114, flingBehavior111, z117, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z2;
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1111111116 = i5 >> 3;
                        int i1111111117 = i5 << 6;
                        Arrangement.Vertical vertical11113 = verticalM5034o;
                        int i21119 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111117 & 7168) | ((i5 >> 6) & 14) | 48 | (i21119 & 57344) | (i21119 & 458752) | (3670016 & i1111111116) | (29360128 & i1111111116) | (i1111111117 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical11113;
                        z7 = z5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1111111118 = i5 >> 3;
                        int i1111111119 = i5 << 6;
                        Arrangement.Vertical vertical11114 = verticalM5034o;
                        int i211110 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111119 & 7168) | ((i5 >> 6) & 14) | 48 | (i211110 & 57344) | (i211110 & 458752) | (3670016 & i1111111118) | (29360128 & i1111111118) | (i1111111119 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical11114;
                        z7 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier113 = modifier2;
                        final PaddingValues paddingValues113 = paddingValuesM5383a;
                        final float f115 = f4;
                        final FlingBehavior flingBehavior112 = flingBehaviorM4722a;
                        final boolean z118 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6410b(Composer composer2, int i211111) {
                                LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier113, lazyStaggeredGridState2, paddingValues113, z6, vertical3, f115, flingBehavior112, z118, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111111110 = i5 >> 3;
                    int i11111111111 = i5 << 6;
                    Arrangement.Vertical vertical11115 = verticalM5034o;
                    int i211111 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111111 & 7168) | ((i5 >> 6) & 14) | 48 | (i211111 & 57344) | (i211111 & 458752) | (3670016 & i11111111110) | (29360128 & i11111111110) | (i11111111111 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical11115;
                    z7 = z5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111111112 = i5 >> 3;
                    int i11111111113 = i5 << 6;
                    Arrangement.Vertical vertical11116 = verticalM5034o;
                    int i211112 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111113 & 7168) | ((i5 >> 6) & 14) | 48 | (i211112 & 57344) | (i211112 & 458752) | (3670016 & i11111111112) | (29360128 & i11111111112) | (i11111111113 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical11116;
                    z7 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier114 = modifier2;
                    final PaddingValues paddingValues114 = paddingValuesM5383a;
                    final float f116 = f4;
                    final FlingBehavior flingBehavior113 = flingBehaviorM4722a;
                    final boolean z119 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6410b(Composer composer2, int i211113) {
                            LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier114, lazyStaggeredGridState2, paddingValues114, z6, vertical3, f116, flingBehavior113, z119, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            vertical2 = vertical;
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i14 = i4 & 256;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111111114 = i5 >> 3;
                    int i11111111115 = i5 << 6;
                    Arrangement.Vertical vertical11117 = verticalM5034o;
                    int i211113 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111115 & 7168) | ((i5 >> 6) & 14) | 48 | (i211113 & 57344) | (i211113 & 458752) | (3670016 & i11111111114) | (29360128 & i11111111114) | (i11111111115 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical11117;
                    z7 = z5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111111116 = i5 >> 3;
                    int i11111111117 = i5 << 6;
                    Arrangement.Vertical vertical11118 = verticalM5034o;
                    int i211114 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111117 & 7168) | ((i5 >> 6) & 14) | 48 | (i211114 & 57344) | (i211114 & 458752) | (3670016 & i11111111116) | (29360128 & i11111111116) | (i11111111117 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical11118;
                    z7 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier115 = modifier2;
                    final PaddingValues paddingValues115 = paddingValuesM5383a;
                    final float f117 = f4;
                    final FlingBehavior flingBehavior114 = flingBehaviorM4722a;
                    final boolean z1110 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6410b(Composer composer2, int i211115) {
                            LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier115, lazyStaggeredGridState2, paddingValues115, z6, vertical3, f117, flingBehavior114, z1110, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111111118 = i5 >> 3;
                int i11111111119 = i5 << 6;
                Arrangement.Vertical vertical11119 = verticalM5034o;
                int i211115 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111119 & 7168) | ((i5 >> 6) & 14) | 48 | (i211115 & 57344) | (i211115 & 458752) | (3670016 & i11111111118) | (29360128 & i11111111118) | (i11111111119 & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                f4 = fM23553h;
                z6 = z4;
                vertical3 = vertical11119;
                z7 = z5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i111111111110 = i5 >> 3;
                int i111111111111 = i5 << 6;
                Arrangement.Vertical vertical111110 = verticalM5034o;
                int i211116 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111111111 & 7168) | ((i5 >> 6) & 14) | 48 | (i211116 & 57344) | (i211116 & 458752) | (3670016 & i111111111110) | (29360128 & i111111111110) | (i111111111111 & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                f4 = fM23553h;
                z6 = z4;
                vertical3 = vertical111110;
                z7 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier116 = modifier2;
                final PaddingValues paddingValues116 = paddingValuesM5383a;
                final float f118 = f4;
                final FlingBehavior flingBehavior115 = flingBehaviorM4722a;
                final boolean z1111 = z7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6410b(Composer composer2, int i211117) {
                        LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier116, lazyStaggeredGridState2, paddingValues116, z6, vertical3, f118, flingBehavior115, z1111, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6410b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        paddingValues2 = paddingValues;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                z4 = z2;
                if (composerMo14944y.mo14938s(z4)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111111111112 = i5 >> 3;
                        int i111111111113 = i5 << 6;
                        Arrangement.Vertical vertical111111 = verticalM5034o;
                        int i211117 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111111113 & 7168) | ((i5 >> 6) & 14) | 48 | (i211117 & 57344) | (i211117 & 458752) | (3670016 & i111111111112) | (29360128 & i111111111112) | (i111111111113 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical111111;
                        z7 = z5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                verticalM5034o = vertical2;
                            }
                            if (i12 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111111111114 = i5 >> 3;
                        int i111111111115 = i5 << 6;
                        Arrangement.Vertical vertical111112 = verticalM5034o;
                        int i211118 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111111115 & 7168) | ((i5 >> 6) & 14) | 48 | (i211118 & 57344) | (i211118 & 458752) | (3670016 & i111111111114) | (29360128 & i111111111114) | (i111111111115 & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        f4 = fM23553h;
                        z6 = z4;
                        vertical3 = vertical111112;
                        z7 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier117 = modifier2;
                        final PaddingValues paddingValues117 = paddingValuesM5383a;
                        final float f119 = f4;
                        final FlingBehavior flingBehavior116 = flingBehaviorM4722a;
                        final boolean z1112 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6410b(Composer composer2, int i211119) {
                                LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier117, lazyStaggeredGridState2, paddingValues117, z6, vertical3, f119, flingBehavior116, z1112, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111111111116 = i5 >> 3;
                    int i111111111117 = i5 << 6;
                    Arrangement.Vertical vertical111113 = verticalM5034o;
                    int i211119 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111111117 & 7168) | ((i5 >> 6) & 14) | 48 | (i211119 & 57344) | (i211119 & 458752) | (3670016 & i111111111116) | (29360128 & i111111111116) | (i111111111117 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical111113;
                    z7 = z5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111111111118 = i5 >> 3;
                    int i111111111119 = i5 << 6;
                    Arrangement.Vertical vertical111114 = verticalM5034o;
                    int i2111110 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111111119 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111110 & 57344) | (i2111110 & 458752) | (3670016 & i111111111118) | (29360128 & i111111111118) | (i111111111119 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical111114;
                    z7 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier118 = modifier2;
                    final PaddingValues paddingValues118 = paddingValuesM5383a;
                    final float f1110 = f4;
                    final FlingBehavior flingBehavior117 = flingBehaviorM4722a;
                    final boolean z1113 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6410b(Composer composer2, int i2111111) {
                            LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier118, lazyStaggeredGridState2, paddingValues118, z6, vertical3, f1110, flingBehavior117, z1113, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            vertical2 = vertical;
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i14 = i4 & 256;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111111110 = i5 >> 3;
                    int i1111111111111 = i5 << 6;
                    Arrangement.Vertical vertical111115 = verticalM5034o;
                    int i2111111 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111111110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111111111 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111111 & 57344) | (i2111111 & 458752) | (3670016 & i1111111111110) | (29360128 & i1111111111110) | (i1111111111111 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical111115;
                    z7 = z5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111111112 = i5 >> 3;
                    int i1111111111113 = i5 << 6;
                    Arrangement.Vertical vertical111116 = verticalM5034o;
                    int i2111112 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111111112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111111113 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111112 & 57344) | (i2111112 & 458752) | (3670016 & i1111111111112) | (29360128 & i1111111111112) | (i1111111111113 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical111116;
                    z7 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier119 = modifier2;
                    final PaddingValues paddingValues119 = paddingValuesM5383a;
                    final float f1111 = f4;
                    final FlingBehavior flingBehavior118 = flingBehaviorM4722a;
                    final boolean z1114 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6410b(Composer composer2, int i2111113) {
                            LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier119, lazyStaggeredGridState2, paddingValues119, z6, vertical3, f1111, flingBehavior118, z1114, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i1111111111114 = i5 >> 3;
                int i1111111111115 = i5 << 6;
                Arrangement.Vertical vertical111117 = verticalM5034o;
                int i2111113 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111111114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111111115 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111113 & 57344) | (i2111113 & 458752) | (3670016 & i1111111111114) | (29360128 & i1111111111114) | (i1111111111115 & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                f4 = fM23553h;
                z6 = z4;
                vertical3 = vertical111117;
                z7 = z5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i1111111111116 = i5 >> 3;
                int i1111111111117 = i5 << 6;
                Arrangement.Vertical vertical111118 = verticalM5034o;
                int i2111114 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111111116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111111117 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111114 & 57344) | (i2111114 & 458752) | (3670016 & i1111111111116) | (29360128 & i1111111111116) | (i1111111111117 & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                f4 = fM23553h;
                z6 = z4;
                vertical3 = vertical111118;
                z7 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1110 = modifier2;
                final PaddingValues paddingValues1110 = paddingValuesM5383a;
                final float f1112 = f4;
                final FlingBehavior flingBehavior119 = flingBehaviorM4722a;
                final boolean z1115 = z7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6410b(Composer composer2, int i2111115) {
                        LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier1110, lazyStaggeredGridState2, paddingValues1110, z6, vertical3, f1112, flingBehavior119, z1115, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6410b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        z4 = z2;
        i10 = i4 & 32;
        if (i10 != 0) {
            if ((196608 & i3) == 0) {
                vertical2 = vertical;
                if (composerMo14944y.mo14935p(vertical2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i14 = i4 & 256;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111111118 = i5 >> 3;
                    int i1111111111119 = i5 << 6;
                    Arrangement.Vertical vertical111119 = verticalM5034o;
                    int i2111115 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111111118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i1111111111119 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111115 & 57344) | (i2111115 & 458752) | (3670016 & i1111111111118) | (29360128 & i1111111111118) | (i1111111111119 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical111119;
                    z7 = z5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            verticalM5034o = vertical2;
                        }
                        if (i12 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111111111110 = i5 >> 3;
                    int i11111111111111 = i5 << 6;
                    Arrangement.Vertical vertical1111110 = verticalM5034o;
                    int i2111116 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111111110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111111111 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111116 & 57344) | (i2111116 & 458752) | (3670016 & i11111111111110) | (29360128 & i11111111111110) | (i11111111111111 & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    f4 = fM23553h;
                    z6 = z4;
                    vertical3 = vertical1111110;
                    z7 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier1111 = modifier2;
                    final PaddingValues paddingValues1111 = paddingValuesM5383a;
                    final float f1113 = f4;
                    final FlingBehavior flingBehavior1110 = flingBehaviorM4722a;
                    final boolean z1116 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6410b(Composer composer2, int i2111117) {
                            LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier1111, lazyStaggeredGridState2, paddingValues1111, z6, vertical3, f1113, flingBehavior1110, z1116, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111111111112 = i5 >> 3;
                int i11111111111113 = i5 << 6;
                Arrangement.Vertical vertical1111111 = verticalM5034o;
                int i2111117 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111111112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111111113 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111117 & 57344) | (i2111117 & 458752) | (3670016 & i11111111111112) | (29360128 & i11111111111112) | (i11111111111113 & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                f4 = fM23553h;
                z6 = z4;
                vertical3 = vertical1111111;
                z7 = z5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111111111114 = i5 >> 3;
                int i11111111111115 = i5 << 6;
                Arrangement.Vertical vertical1111112 = verticalM5034o;
                int i2111118 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111111114 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111111115 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111118 & 57344) | (i2111118 & 458752) | (3670016 & i11111111111114) | (29360128 & i11111111111114) | (i11111111111115 & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                f4 = fM23553h;
                z6 = z4;
                vertical3 = vertical1111112;
                z7 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1112 = modifier2;
                final PaddingValues paddingValues1112 = paddingValuesM5383a;
                final float f1114 = f4;
                final FlingBehavior flingBehavior1111 = flingBehaviorM4722a;
                final boolean z1117 = z7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6410b(Composer composer2, int i2111119) {
                        LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier1112, lazyStaggeredGridState2, paddingValues1112, z6, vertical3, f1114, flingBehavior1111, z1117, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6410b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        vertical2 = vertical;
        i12 = i4 & 64;
        if (i12 != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i13 = 524288;
            }
            i5 |= i13;
        }
        if ((i3 & 12582912) != 0) {
            i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
        }
        i14 = i4 & 256;
        if (i14 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14938s(z3)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i5 |= i15;
        }
        if ((i4 & 512) != 0) {
            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i16;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111111111116 = i5 >> 3;
                int i11111111111117 = i5 << 6;
                Arrangement.Vertical vertical1111113 = verticalM5034o;
                int i2111119 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111111116 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111111117 & 7168) | ((i5 >> 6) & 14) | 48 | (i2111119 & 57344) | (i2111119 & 458752) | (3670016 & i11111111111116) | (29360128 & i11111111111116) | (i11111111111117 & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                f4 = fM23553h;
                z6 = z4;
                vertical3 = vertical1111113;
                z7 = z5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        verticalM5034o = vertical2;
                    }
                    if (i12 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111111111118 = i5 >> 3;
                int i11111111111119 = i5 << 6;
                Arrangement.Vertical vertical1111114 = verticalM5034o;
                int i21111110 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111111118 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i11111111111119 & 7168) | ((i5 >> 6) & 14) | 48 | (i21111110 & 57344) | (i21111110 & 458752) | (3670016 & i11111111111118) | (29360128 & i11111111111118) | (i11111111111119 & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                f4 = fM23553h;
                z6 = z4;
                vertical3 = vertical1111114;
                z7 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1113 = modifier2;
                final PaddingValues paddingValues1113 = paddingValuesM5383a;
                final float f1115 = f4;
                final FlingBehavior flingBehavior1112 = flingBehaviorM4722a;
                final boolean z1118 = z7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6410b(Composer composer2, int i21111111) {
                        LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier1113, lazyStaggeredGridState2, paddingValues1113, z6, vertical3, f1115, flingBehavior1112, z1118, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6410b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= DriveFile.MODE_READ_WRITE;
        if ((i5 & 306783379) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 != 0) {
                    z4 = false;
                }
                if (i10 != 0) {
                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                } else {
                    verticalM5034o = vertical2;
                }
                if (i12 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 != 0) {
                    z4 = false;
                }
                if (i10 != 0) {
                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                } else {
                    verticalM5034o = vertical2;
                }
                if (i12 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
            }
            int i111111111111110 = i5 >> 3;
            int i111111111111111 = i5 << 6;
            Arrangement.Vertical vertical1111115 = verticalM5034o;
            int i21111111 = i5 << 3;
            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111111110 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111111111111 & 7168) | ((i5 >> 6) & 14) | 48 | (i21111111 & 57344) | (i21111111 & 458752) | (3670016 & i111111111111110) | (29360128 & i111111111111110) | (i111111111111111 & 234881024), (i5 >> 27) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
            f4 = fM23553h;
            z6 = z4;
            vertical3 = vertical1111115;
            z7 = z5;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 != 0) {
                    z4 = false;
                }
                if (i10 != 0) {
                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                } else {
                    verticalM5034o = vertical2;
                }
                if (i12 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 != 0) {
                    z4 = false;
                }
                if (i10 != 0) {
                    verticalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                } else {
                    verticalM5034o = vertical2;
                }
                if (i12 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-8666074, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
            }
            int i111111111111112 = i5 >> 3;
            int i111111111111113 = i5 << 6;
            Arrangement.Vertical vertical1111116 = verticalM5034o;
            int i21111112 = i5 << 3;
            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Horizontal, m6409d(staggeredGridCells, verticalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111111112 & 896) | (i5 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, verticalM5034o.getSpacing(), function1, composerMo14944y, (i111111111111113 & 7168) | ((i5 >> 6) & 14) | 48 | (i21111112 & 57344) | (i21111112 & 458752) | (3670016 & i111111111111112) | (29360128 & i111111111111112) | (i111111111111113 & 234881024), (i5 >> 27) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
            f4 = fM23553h;
            z6 = z4;
            vertical3 = vertical1111116;
            z7 = z5;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier1114 = modifier2;
            final PaddingValues paddingValues1114 = paddingValuesM5383a;
            final float f1116 = f4;
            final FlingBehavior flingBehavior1113 = flingBehaviorM4722a;
            final boolean z1119 = z7;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6410b(Composer composer2, int i21111113) {
                    LazyStaggeredGridDslKt.m6406a(staggeredGridCells, modifier1114, lazyStaggeredGridState2, paddingValues1114, z6, vertical3, f1116, flingBehavior1113, z1119, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m6410b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0112  */
    /* JADX WARN: Code duplicated, block: B:105:0x0116  */
    /* JADX WARN: Code duplicated, block: B:107:0x011e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0121  */
    /* JADX WARN: Code duplicated, block: B:112:0x012f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0148  */
    /* JADX WARN: Code duplicated, block: B:118:0x0152  */
    /* JADX WARN: Code duplicated, block: B:128:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0176  */
    /* JADX WARN: Code duplicated, block: B:130:0x0179  */
    /* JADX WARN: Code duplicated, block: B:133:0x0180  */
    /* JADX WARN: Code duplicated, block: B:134:0x0188  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0196  */
    /* JADX WARN: Code duplicated, block: B:139:0x0199  */
    /* JADX WARN: Code duplicated, block: B:141:0x019c  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:158:0x023c  */
    /* JADX WARN: Code duplicated, block: B:162:0x024d  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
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
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x0100  */
    /* JADX WARN: Code duplicated, block: B:97:0x0103  */
    /* JADX INFO: renamed from: b */
    public static final void m6407b(final StaggeredGridCells staggeredGridCells, Modifier modifier, LazyStaggeredGridState lazyStaggeredGridState, PaddingValues paddingValues, boolean z2, float f3, Arrangement.Horizontal horizontal, FlingBehavior flingBehavior, boolean z3, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        PaddingValues paddingValues2;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        float f4;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Modifier modifier2;
        LazyStaggeredGridState lazyStaggeredGridStateM6608a;
        PaddingValues paddingValuesM5383a;
        float fM23553h;
        Arrangement.Horizontal horizontalM5034o;
        FlingBehavior flingBehaviorM4722a;
        boolean z5;
        final LazyStaggeredGridState lazyStaggeredGridState2;
        final boolean z6;
        boolean z7;
        Arrangement.Horizontal horizontal2;
        final float f5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1695323794);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(staggeredGridCells) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i17 = i4 & 2;
        if (i17 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) != 0) {
                i5 |= ((i4 & 4) == 0 || !composerMo14944y.mo14911N(lazyStaggeredGridState)) ? 128 : 256;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        z4 = z2;
                        if (composerMo14944y.mo14938s(z4)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 32;
                    if (i10 != 0) {
                        if ((196608 & i3) == 0) {
                            f4 = f3;
                            if (composerMo14944y.mo14939t(f4)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                        i12 = i4 & 64;
                        if (i12 != 0) {
                            i5 |= 1572864;
                        } else if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14935p(horizontal)) {
                                i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i13 = 524288;
                            }
                            i5 |= i13;
                        }
                        if ((i3 & 12582912) != 0) {
                            i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                        }
                        i14 = i4 & 256;
                        if (i14 != 0) {
                            i5 |= 100663296;
                        } else if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14938s(z3)) {
                                i15 = 67108864;
                            } else {
                                i15 = 33554432;
                            }
                            i5 |= i15;
                        }
                        if ((i4 & 512) != 0) {
                            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                                if (composerMo14944y.mo14911N(function1)) {
                                    i16 = DriveFile.MODE_WRITE_ONLY;
                                } else {
                                    i16 = DriveFile.MODE_READ_ONLY;
                                }
                                i5 |= i16;
                            }
                            if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                                composerMo14944y.mo14912O();
                                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                    if (i17 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    } else {
                                        modifier2 = modifier;
                                    }
                                    if ((i4 & 4) != 0) {
                                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                        i5 &= -897;
                                    } else {
                                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                    }
                                    if (i6 != 0) {
                                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                    } else {
                                        paddingValuesM5383a = paddingValues2;
                                    }
                                    if (i8 != 0) {
                                        z4 = false;
                                    }
                                    if (i10 != 0) {
                                        fM23553h = C1840Dp.m23553h(0);
                                    } else {
                                        fM23553h = f4;
                                    }
                                    if (i12 != 0) {
                                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                    } else {
                                        horizontalM5034o = horizontal;
                                    }
                                    if ((i4 & 128) != 0) {
                                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                        i5 &= -29360129;
                                    } else {
                                        flingBehaviorM4722a = flingBehavior;
                                    }
                                    if (i14 != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = z3;
                                    }
                                } else {
                                    composerMo14944y.mo14930k();
                                    if ((i4 & 4) != 0) {
                                        i5 &= -897;
                                    }
                                    if ((i4 & 128) != 0) {
                                        i5 &= -29360129;
                                    }
                                    modifier2 = modifier;
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                    horizontalM5034o = horizontal;
                                    flingBehaviorM4722a = flingBehavior;
                                    z5 = z3;
                                    paddingValuesM5383a = paddingValues2;
                                    fM23553h = f4;
                                }
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                                }
                                int i18 = i5 >> 3;
                                int i19 = i5 << 3;
                                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i18 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i19 & 57344) | (i19 & 458752) | (3670016 & i18) | (29360128 & i18) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                                z6 = z4;
                                z7 = z5;
                                float f6 = fM23553h;
                                horizontal2 = horizontalM5034o;
                                f5 = f6;
                            } else {
                                composerMo14944y.mo14930k();
                                modifier2 = modifier;
                                lazyStaggeredGridState2 = lazyStaggeredGridState;
                                flingBehaviorM4722a = flingBehavior;
                                paddingValuesM5383a = paddingValues2;
                                z6 = z4;
                                f5 = f4;
                                horizontal2 = horizontal;
                                z7 = z3;
                            }
                            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                            if (scopeUpdateScopeMo14898A != null) {
                                final Modifier modifier3 = modifier2;
                                final PaddingValues paddingValues3 = paddingValuesM5383a;
                                final Arrangement.Horizontal horizontal3 = horizontal2;
                                final FlingBehavior flingBehavior2 = flingBehaviorM4722a;
                                final boolean z8 = z7;
                                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m6411b(Composer composer2, int i20) {
                                        LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier3, lazyStaggeredGridState2, paddingValues3, z6, f5, horizontal3, flingBehavior2, z8, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m6411b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        }
                        i5 |= DriveFile.MODE_READ_WRITE;
                        if ((i5 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i110 = i5 >> 3;
                            int i111 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111 & 57344) | (i111 & 458752) | (3670016 & i110) | (29360128 & i110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            z6 = z4;
                            z7 = z5;
                            float f7 = fM23553h;
                            horizontal2 = horizontalM5034o;
                            f5 = f7;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i112 = i5 >> 3;
                            int i113 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i113 & 57344) | (i113 & 458752) | (3670016 & i112) | (29360128 & i112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            z6 = z4;
                            z7 = z5;
                            float f8 = fM23553h;
                            horizontal2 = horizontalM5034o;
                            f5 = f8;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier2;
                            final PaddingValues paddingValues4 = paddingValuesM5383a;
                            final Arrangement.Horizontal horizontal4 = horizontal2;
                            final FlingBehavior flingBehavior3 = flingBehaviorM4722a;
                            final boolean z9 = z7;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6411b(Composer composer2, int i20) {
                                    LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier4, lazyStaggeredGridState2, paddingValues4, z6, f5, horizontal4, flingBehavior3, z9, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6411b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    f4 = f3;
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i14 = i4 & 256;
                    if (i14 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i16 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i16 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i16;
                        }
                        if ((i5 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i114 = i5 >> 3;
                            int i115 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i115 & 57344) | (i115 & 458752) | (3670016 & i114) | (29360128 & i114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            z6 = z4;
                            z7 = z5;
                            float f9 = fM23553h;
                            horizontal2 = horizontalM5034o;
                            f5 = f9;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i116 = i5 >> 3;
                            int i117 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i117 & 57344) | (i117 & 458752) | (3670016 & i116) | (29360128 & i116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            z6 = z4;
                            z7 = z5;
                            float f10 = fM23553h;
                            horizontal2 = horizontalM5034o;
                            f5 = f10;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier5 = modifier2;
                            final PaddingValues paddingValues5 = paddingValuesM5383a;
                            final Arrangement.Horizontal horizontal5 = horizontal2;
                            final FlingBehavior flingBehavior4 = flingBehaviorM4722a;
                            final boolean z10 = z7;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6411b(Composer composer2, int i20) {
                                    LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier5, lazyStaggeredGridState2, paddingValues5, z6, f5, horizontal5, flingBehavior4, z10, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6411b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i118 = i5 >> 3;
                        int i119 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i119 & 57344) | (i119 & 458752) | (3670016 & i118) | (29360128 & i118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f11 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f11;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1110 = i5 >> 3;
                        int i1111 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111 & 57344) | (i1111 & 458752) | (3670016 & i1110) | (29360128 & i1110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f12 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f12;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier2;
                        final PaddingValues paddingValues6 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal6 = horizontal2;
                        final FlingBehavior flingBehavior5 = flingBehaviorM4722a;
                        final boolean z11 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6411b(Composer composer2, int i20) {
                                LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier6, lazyStaggeredGridState2, paddingValues6, z6, f5, horizontal6, flingBehavior5, z11, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6411b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                z4 = z2;
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        f4 = f3;
                        if (composerMo14944y.mo14939t(f4)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i14 = i4 & 256;
                    if (i14 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i16 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i16 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i16;
                        }
                        if ((i5 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i1112 = i5 >> 3;
                            int i1113 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1113 & 57344) | (i1113 & 458752) | (3670016 & i1112) | (29360128 & i1112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            z6 = z4;
                            z7 = z5;
                            float f13 = fM23553h;
                            horizontal2 = horizontalM5034o;
                            f5 = f13;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i1114 = i5 >> 3;
                            int i1115 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1115 & 57344) | (i1115 & 458752) | (3670016 & i1114) | (29360128 & i1114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            z6 = z4;
                            z7 = z5;
                            float f14 = fM23553h;
                            horizontal2 = horizontalM5034o;
                            f5 = f14;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier7 = modifier2;
                            final PaddingValues paddingValues7 = paddingValuesM5383a;
                            final Arrangement.Horizontal horizontal7 = horizontal2;
                            final FlingBehavior flingBehavior6 = flingBehaviorM4722a;
                            final boolean z12 = z7;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6411b(Composer composer2, int i20) {
                                    LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier7, lazyStaggeredGridState2, paddingValues7, z6, f5, horizontal7, flingBehavior6, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6411b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1116 = i5 >> 3;
                        int i1117 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1117 & 57344) | (i1117 & 458752) | (3670016 & i1116) | (29360128 & i1116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f15 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f15;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1118 = i5 >> 3;
                        int i1119 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1119 & 57344) | (i1119 & 458752) | (3670016 & i1118) | (29360128 & i1118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f16 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f16;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier2;
                        final PaddingValues paddingValues8 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal8 = horizontal2;
                        final FlingBehavior flingBehavior7 = flingBehaviorM4722a;
                        final boolean z13 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6411b(Composer composer2, int i20) {
                                LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier8, lazyStaggeredGridState2, paddingValues8, z6, f5, horizontal8, flingBehavior7, z13, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6411b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                f4 = f3;
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i11110 = i5 >> 3;
                        int i11111 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111 & 57344) | (i11111 & 458752) | (3670016 & i11110) | (29360128 & i11110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f17 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f17;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i11112 = i5 >> 3;
                        int i11113 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11113 & 57344) | (i11113 & 458752) | (3670016 & i11112) | (29360128 & i11112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f18 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f18;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier9 = modifier2;
                        final PaddingValues paddingValues9 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal9 = horizontal2;
                        final FlingBehavior flingBehavior8 = flingBehaviorM4722a;
                        final boolean z14 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6411b(Composer composer2, int i20) {
                                LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier9, lazyStaggeredGridState2, paddingValues9, z6, f5, horizontal9, flingBehavior8, z14, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6411b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11114 = i5 >> 3;
                    int i11115 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11115 & 57344) | (i11115 & 458752) | (3670016 & i11114) | (29360128 & i11114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f19 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f19;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11116 = i5 >> 3;
                    int i11117 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11117 & 57344) | (i11117 & 458752) | (3670016 & i11116) | (29360128 & i11116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f110 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f110;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier2;
                    final PaddingValues paddingValues10 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal10 = horizontal2;
                    final FlingBehavior flingBehavior9 = flingBehaviorM4722a;
                    final boolean z15 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6411b(Composer composer2, int i20) {
                            LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier10, lazyStaggeredGridState2, paddingValues10, z6, f5, horizontal10, flingBehavior9, z15, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6411b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            paddingValues2 = paddingValues;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z4 = z2;
                    if (composerMo14944y.mo14938s(z4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        f4 = f3;
                        if (composerMo14944y.mo14939t(f4)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i14 = i4 & 256;
                    if (i14 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i16 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i16 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i16;
                        }
                        if ((i5 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i11118 = i5 >> 3;
                            int i11119 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11119 & 57344) | (i11119 & 458752) | (3670016 & i11118) | (29360128 & i11118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            z6 = z4;
                            z7 = z5;
                            float f111 = fM23553h;
                            horizontal2 = horizontalM5034o;
                            f5 = f111;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i111110 = i5 >> 3;
                            int i111111 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111 & 57344) | (i111111 & 458752) | (3670016 & i111110) | (29360128 & i111110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            z6 = z4;
                            z7 = z5;
                            float f112 = fM23553h;
                            horizontal2 = horizontalM5034o;
                            f5 = f112;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier11 = modifier2;
                            final PaddingValues paddingValues11 = paddingValuesM5383a;
                            final Arrangement.Horizontal horizontal11 = horizontal2;
                            final FlingBehavior flingBehavior10 = flingBehaviorM4722a;
                            final boolean z16 = z7;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6411b(Composer composer2, int i20) {
                                    LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier11, lazyStaggeredGridState2, paddingValues11, z6, f5, horizontal11, flingBehavior10, z16, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6411b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111112 = i5 >> 3;
                        int i111113 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111113 & 57344) | (i111113 & 458752) | (3670016 & i111112) | (29360128 & i111112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f113 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f113;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111114 = i5 >> 3;
                        int i111115 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111115 & 57344) | (i111115 & 458752) | (3670016 & i111114) | (29360128 & i111114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f114 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f114;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier2;
                        final PaddingValues paddingValues12 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal12 = horizontal2;
                        final FlingBehavior flingBehavior11 = flingBehaviorM4722a;
                        final boolean z17 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6411b(Composer composer2, int i20) {
                                LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier12, lazyStaggeredGridState2, paddingValues12, z6, f5, horizontal12, flingBehavior11, z17, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6411b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                f4 = f3;
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111116 = i5 >> 3;
                        int i111117 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111117 & 57344) | (i111117 & 458752) | (3670016 & i111116) | (29360128 & i111116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f115 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f115;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111118 = i5 >> 3;
                        int i111119 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111119 & 57344) | (i111119 & 458752) | (3670016 & i111118) | (29360128 & i111118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f116 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f116;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier13 = modifier2;
                        final PaddingValues paddingValues13 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal13 = horizontal2;
                        final FlingBehavior flingBehavior12 = flingBehaviorM4722a;
                        final boolean z18 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6411b(Composer composer2, int i20) {
                                LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier13, lazyStaggeredGridState2, paddingValues13, z6, f5, horizontal13, flingBehavior12, z18, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6411b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111110 = i5 >> 3;
                    int i1111111 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111 & 57344) | (i1111111 & 458752) | (3670016 & i1111110) | (29360128 & i1111110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f117 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f117;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111112 = i5 >> 3;
                    int i1111113 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111113 & 57344) | (i1111113 & 458752) | (3670016 & i1111112) | (29360128 & i1111112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f118 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f118;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier2;
                    final PaddingValues paddingValues14 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal14 = horizontal2;
                    final FlingBehavior flingBehavior13 = flingBehaviorM4722a;
                    final boolean z19 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6411b(Composer composer2, int i20) {
                            LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier14, lazyStaggeredGridState2, paddingValues14, z6, f5, horizontal14, flingBehavior13, z19, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6411b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z2;
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14939t(f4)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1111114 = i5 >> 3;
                        int i1111115 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111115 & 57344) | (i1111115 & 458752) | (3670016 & i1111114) | (29360128 & i1111114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f119 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f119;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1111116 = i5 >> 3;
                        int i1111117 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111117 & 57344) | (i1111117 & 458752) | (3670016 & i1111116) | (29360128 & i1111116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f1110 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f1110;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier15 = modifier2;
                        final PaddingValues paddingValues15 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal15 = horizontal2;
                        final FlingBehavior flingBehavior14 = flingBehaviorM4722a;
                        final boolean z110 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6411b(Composer composer2, int i20) {
                                LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier15, lazyStaggeredGridState2, paddingValues15, z6, f5, horizontal15, flingBehavior14, z110, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6411b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111118 = i5 >> 3;
                    int i1111119 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111119 & 57344) | (i1111119 & 458752) | (3670016 & i1111118) | (29360128 & i1111118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f1111 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f1111;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111110 = i5 >> 3;
                    int i11111111 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111 & 57344) | (i11111111 & 458752) | (3670016 & i11111110) | (29360128 & i11111110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f1112 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f1112;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier2;
                    final PaddingValues paddingValues16 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal16 = horizontal2;
                    final FlingBehavior flingBehavior15 = flingBehaviorM4722a;
                    final boolean z111 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6411b(Composer composer2, int i20) {
                            LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier16, lazyStaggeredGridState2, paddingValues16, z6, f5, horizontal16, flingBehavior15, z111, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6411b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            f4 = f3;
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(horizontal)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i14 = i4 & 256;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111112 = i5 >> 3;
                    int i11111113 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111113 & 57344) | (i11111113 & 458752) | (3670016 & i11111112) | (29360128 & i11111112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f1113 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f1113;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111114 = i5 >> 3;
                    int i11111115 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111115 & 57344) | (i11111115 & 458752) | (3670016 & i11111114) | (29360128 & i11111114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f1114 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f1114;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier17 = modifier2;
                    final PaddingValues paddingValues17 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal17 = horizontal2;
                    final FlingBehavior flingBehavior16 = flingBehaviorM4722a;
                    final boolean z112 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6411b(Composer composer2, int i20) {
                            LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier17, lazyStaggeredGridState2, paddingValues17, z6, f5, horizontal17, flingBehavior16, z112, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6411b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111116 = i5 >> 3;
                int i11111117 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111117 & 57344) | (i11111117 & 458752) | (3670016 & i11111116) | (29360128 & i11111116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                z6 = z4;
                z7 = z5;
                float f1115 = fM23553h;
                horizontal2 = horizontalM5034o;
                f5 = f1115;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111118 = i5 >> 3;
                int i11111119 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111119 & 57344) | (i11111119 & 458752) | (3670016 & i11111118) | (29360128 & i11111118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                z6 = z4;
                z7 = z5;
                float f1116 = fM23553h;
                horizontal2 = horizontalM5034o;
                f5 = f1116;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier2;
                final PaddingValues paddingValues18 = paddingValuesM5383a;
                final Arrangement.Horizontal horizontal18 = horizontal2;
                final FlingBehavior flingBehavior17 = flingBehaviorM4722a;
                final boolean z113 = z7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6411b(Composer composer2, int i20) {
                        LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier18, lazyStaggeredGridState2, paddingValues18, z6, f5, horizontal18, flingBehavior17, z113, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6411b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) != 0) {
            i5 |= ((i4 & 4) == 0 || !composerMo14944y.mo14911N(lazyStaggeredGridState)) ? 128 : 256;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                paddingValues2 = paddingValues;
                if (composerMo14944y.mo14935p(paddingValues2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z4 = z2;
                    if (composerMo14944y.mo14938s(z4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        f4 = f3;
                        if (composerMo14944y.mo14939t(f4)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i14 = i4 & 256;
                    if (i14 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i16 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i16 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i16;
                        }
                        if ((i5 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i111111110 = i5 >> 3;
                            int i111111111 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111111 & 57344) | (i111111111 & 458752) | (3670016 & i111111110) | (29360128 & i111111110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            z6 = z4;
                            z7 = z5;
                            float f1117 = fM23553h;
                            horizontal2 = horizontalM5034o;
                            f5 = f1117;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i8 != 0) {
                                    z4 = false;
                                }
                                if (i10 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f4;
                                }
                                if (i12 != 0) {
                                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                                } else {
                                    horizontalM5034o = horizontal;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i14 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z3;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i111111112 = i5 >> 3;
                            int i111111113 = i5 << 3;
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111113 & 57344) | (i111111113 & 458752) | (3670016 & i111111112) | (29360128 & i111111112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                            z6 = z4;
                            z7 = z5;
                            float f1118 = fM23553h;
                            horizontal2 = horizontalM5034o;
                            f5 = f1118;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier19 = modifier2;
                            final PaddingValues paddingValues19 = paddingValuesM5383a;
                            final Arrangement.Horizontal horizontal19 = horizontal2;
                            final FlingBehavior flingBehavior18 = flingBehaviorM4722a;
                            final boolean z114 = z7;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m6411b(Composer composer2, int i20) {
                                    LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier19, lazyStaggeredGridState2, paddingValues19, z6, f5, horizontal19, flingBehavior18, z114, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m6411b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111114 = i5 >> 3;
                        int i111111115 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111115 & 57344) | (i111111115 & 458752) | (3670016 & i111111114) | (29360128 & i111111114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f1119 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f1119;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111116 = i5 >> 3;
                        int i111111117 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111117 & 57344) | (i111111117 & 458752) | (3670016 & i111111116) | (29360128 & i111111116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f11110 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f11110;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier110 = modifier2;
                        final PaddingValues paddingValues110 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal110 = horizontal2;
                        final FlingBehavior flingBehavior19 = flingBehaviorM4722a;
                        final boolean z115 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6411b(Composer composer2, int i20) {
                                LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier110, lazyStaggeredGridState2, paddingValues110, z6, f5, horizontal110, flingBehavior19, z115, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6411b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                f4 = f3;
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111118 = i5 >> 3;
                        int i111111119 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111119 & 57344) | (i111111119 & 458752) | (3670016 & i111111118) | (29360128 & i111111118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f11111 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f11111;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1111111110 = i5 >> 3;
                        int i1111111111 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111111 & 57344) | (i1111111111 & 458752) | (3670016 & i1111111110) | (29360128 & i1111111110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f11112 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f11112;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier111 = modifier2;
                        final PaddingValues paddingValues111 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal111 = horizontal2;
                        final FlingBehavior flingBehavior110 = flingBehaviorM4722a;
                        final boolean z116 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6411b(Composer composer2, int i20) {
                                LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier111, lazyStaggeredGridState2, paddingValues111, z6, f5, horizontal111, flingBehavior110, z116, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6411b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111112 = i5 >> 3;
                    int i1111111113 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111113 & 57344) | (i1111111113 & 458752) | (3670016 & i1111111112) | (29360128 & i1111111112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f11113 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f11113;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111114 = i5 >> 3;
                    int i1111111115 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111115 & 57344) | (i1111111115 & 458752) | (3670016 & i1111111114) | (29360128 & i1111111114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f11114 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f11114;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier112 = modifier2;
                    final PaddingValues paddingValues112 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal112 = horizontal2;
                    final FlingBehavior flingBehavior111 = flingBehaviorM4722a;
                    final boolean z117 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6411b(Composer composer2, int i20) {
                            LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier112, lazyStaggeredGridState2, paddingValues112, z6, f5, horizontal112, flingBehavior111, z117, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6411b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z2;
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14939t(f4)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1111111116 = i5 >> 3;
                        int i1111111117 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111117 & 57344) | (i1111111117 & 458752) | (3670016 & i1111111116) | (29360128 & i1111111116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f11115 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f11115;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1111111118 = i5 >> 3;
                        int i1111111119 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111119 & 57344) | (i1111111119 & 458752) | (3670016 & i1111111118) | (29360128 & i1111111118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f11116 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f11116;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier113 = modifier2;
                        final PaddingValues paddingValues113 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal113 = horizontal2;
                        final FlingBehavior flingBehavior112 = flingBehaviorM4722a;
                        final boolean z118 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6411b(Composer composer2, int i20) {
                                LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier113, lazyStaggeredGridState2, paddingValues113, z6, f5, horizontal113, flingBehavior112, z118, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6411b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111111110 = i5 >> 3;
                    int i11111111111 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111111 & 57344) | (i11111111111 & 458752) | (3670016 & i11111111110) | (29360128 & i11111111110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f11117 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f11117;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111111112 = i5 >> 3;
                    int i11111111113 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111113 & 57344) | (i11111111113 & 458752) | (3670016 & i11111111112) | (29360128 & i11111111112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f11118 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f11118;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier114 = modifier2;
                    final PaddingValues paddingValues114 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal114 = horizontal2;
                    final FlingBehavior flingBehavior113 = flingBehaviorM4722a;
                    final boolean z119 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6411b(Composer composer2, int i20) {
                            LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier114, lazyStaggeredGridState2, paddingValues114, z6, f5, horizontal114, flingBehavior113, z119, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6411b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            f4 = f3;
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(horizontal)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i14 = i4 & 256;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111111114 = i5 >> 3;
                    int i11111111115 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111115 & 57344) | (i11111111115 & 458752) | (3670016 & i11111111114) | (29360128 & i11111111114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f11119 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f11119;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111111116 = i5 >> 3;
                    int i11111111117 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111117 & 57344) | (i11111111117 & 458752) | (3670016 & i11111111116) | (29360128 & i11111111116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f111110 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f111110;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier115 = modifier2;
                    final PaddingValues paddingValues115 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal115 = horizontal2;
                    final FlingBehavior flingBehavior114 = flingBehaviorM4722a;
                    final boolean z1110 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6411b(Composer composer2, int i20) {
                            LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier115, lazyStaggeredGridState2, paddingValues115, z6, f5, horizontal115, flingBehavior114, z1110, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6411b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111118 = i5 >> 3;
                int i11111111119 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111119 & 57344) | (i11111111119 & 458752) | (3670016 & i11111111118) | (29360128 & i11111111118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                z6 = z4;
                z7 = z5;
                float f111111 = fM23553h;
                horizontal2 = horizontalM5034o;
                f5 = f111111;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i111111111110 = i5 >> 3;
                int i111111111111 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111111111 & 57344) | (i111111111111 & 458752) | (3670016 & i111111111110) | (29360128 & i111111111110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                z6 = z4;
                z7 = z5;
                float f111112 = fM23553h;
                horizontal2 = horizontalM5034o;
                f5 = f111112;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier116 = modifier2;
                final PaddingValues paddingValues116 = paddingValuesM5383a;
                final Arrangement.Horizontal horizontal116 = horizontal2;
                final FlingBehavior flingBehavior115 = flingBehaviorM4722a;
                final boolean z1111 = z7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6411b(Composer composer2, int i20) {
                        LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier116, lazyStaggeredGridState2, paddingValues116, z6, f5, horizontal116, flingBehavior115, z1111, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6411b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        paddingValues2 = paddingValues;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                z4 = z2;
                if (composerMo14944y.mo14938s(z4)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14939t(f4)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i14 = i4 & 256;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111111112 = i5 >> 3;
                        int i111111111113 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111111113 & 57344) | (i111111111113 & 458752) | (3670016 & i111111111112) | (29360128 & i111111111112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f111113 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f111113;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 != 0) {
                                z4 = false;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                            } else {
                                horizontalM5034o = horizontal;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i14 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111111114 = i5 >> 3;
                        int i111111111115 = i5 << 3;
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111111115 & 57344) | (i111111111115 & 458752) | (3670016 & i111111111114) | (29360128 & i111111111114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                        z6 = z4;
                        z7 = z5;
                        float f111114 = fM23553h;
                        horizontal2 = horizontalM5034o;
                        f5 = f111114;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier117 = modifier2;
                        final PaddingValues paddingValues117 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal117 = horizontal2;
                        final FlingBehavior flingBehavior116 = flingBehaviorM4722a;
                        final boolean z1112 = z7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6411b(Composer composer2, int i20) {
                                LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier117, lazyStaggeredGridState2, paddingValues117, z6, f5, horizontal117, flingBehavior116, z1112, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m6411b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i111111111116 = i5 >> 3;
                    int i111111111117 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111111117 & 57344) | (i111111111117 & 458752) | (3670016 & i111111111116) | (29360128 & i111111111116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f111115 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f111115;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i111111111118 = i5 >> 3;
                    int i111111111119 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111111119 & 57344) | (i111111111119 & 458752) | (3670016 & i111111111118) | (29360128 & i111111111118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f111116 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f111116;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier118 = modifier2;
                    final PaddingValues paddingValues118 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal118 = horizontal2;
                    final FlingBehavior flingBehavior117 = flingBehaviorM4722a;
                    final boolean z1113 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6411b(Composer composer2, int i20) {
                            LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier118, lazyStaggeredGridState2, paddingValues118, z6, f5, horizontal118, flingBehavior117, z1113, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6411b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            f4 = f3;
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(horizontal)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i14 = i4 & 256;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111111110 = i5 >> 3;
                    int i1111111111111 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111111110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111111111 & 57344) | (i1111111111111 & 458752) | (3670016 & i1111111111110) | (29360128 & i1111111111110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f111117 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f111117;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111111112 = i5 >> 3;
                    int i1111111111113 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111111112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111111113 & 57344) | (i1111111111113 & 458752) | (3670016 & i1111111111112) | (29360128 & i1111111111112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f111118 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f111118;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier119 = modifier2;
                    final PaddingValues paddingValues119 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal119 = horizontal2;
                    final FlingBehavior flingBehavior118 = flingBehaviorM4722a;
                    final boolean z1114 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6411b(Composer composer2, int i20) {
                            LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier119, lazyStaggeredGridState2, paddingValues119, z6, f5, horizontal119, flingBehavior118, z1114, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6411b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i1111111111114 = i5 >> 3;
                int i1111111111115 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111111114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111111115 & 57344) | (i1111111111115 & 458752) | (3670016 & i1111111111114) | (29360128 & i1111111111114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                z6 = z4;
                z7 = z5;
                float f111119 = fM23553h;
                horizontal2 = horizontalM5034o;
                f5 = f111119;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i1111111111116 = i5 >> 3;
                int i1111111111117 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111111116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111111117 & 57344) | (i1111111111117 & 458752) | (3670016 & i1111111111116) | (29360128 & i1111111111116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                z6 = z4;
                z7 = z5;
                float f1111110 = fM23553h;
                horizontal2 = horizontalM5034o;
                f5 = f1111110;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1110 = modifier2;
                final PaddingValues paddingValues1110 = paddingValuesM5383a;
                final Arrangement.Horizontal horizontal1110 = horizontal2;
                final FlingBehavior flingBehavior119 = flingBehaviorM4722a;
                final boolean z1115 = z7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6411b(Composer composer2, int i20) {
                        LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier1110, lazyStaggeredGridState2, paddingValues1110, z6, f5, horizontal1110, flingBehavior119, z1115, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6411b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        z4 = z2;
        i10 = i4 & 32;
        if (i10 != 0) {
            if ((196608 & i3) == 0) {
                f4 = f3;
                if (composerMo14944y.mo14939t(f4)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(horizontal)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i14 = i4 & 256;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111111118 = i5 >> 3;
                    int i1111111111119 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i1111111111118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i1111111111119 & 57344) | (i1111111111119 & 458752) | (3670016 & i1111111111118) | (29360128 & i1111111111118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f1111111 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f1111111;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                        } else {
                            horizontalM5034o = horizontal;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i14 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111111111110 = i5 >> 3;
                    int i11111111111111 = i5 << 3;
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111111110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111111111 & 57344) | (i11111111111111 & 458752) | (3670016 & i11111111111110) | (29360128 & i11111111111110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                    z6 = z4;
                    z7 = z5;
                    float f1111112 = fM23553h;
                    horizontal2 = horizontalM5034o;
                    f5 = f1111112;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier1111 = modifier2;
                    final PaddingValues paddingValues1111 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal1111 = horizontal2;
                    final FlingBehavior flingBehavior1110 = flingBehaviorM4722a;
                    final boolean z1116 = z7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6411b(Composer composer2, int i20) {
                            LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier1111, lazyStaggeredGridState2, paddingValues1111, z6, f5, horizontal1111, flingBehavior1110, z1116, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6411b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111111112 = i5 >> 3;
                int i11111111111113 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111111112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111111113 & 57344) | (i11111111111113 & 458752) | (3670016 & i11111111111112) | (29360128 & i11111111111112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                z6 = z4;
                z7 = z5;
                float f1111113 = fM23553h;
                horizontal2 = horizontalM5034o;
                f5 = f1111113;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111111114 = i5 >> 3;
                int i11111111111115 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111111114 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111111115 & 57344) | (i11111111111115 & 458752) | (3670016 & i11111111111114) | (29360128 & i11111111111114) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                z6 = z4;
                z7 = z5;
                float f1111114 = fM23553h;
                horizontal2 = horizontalM5034o;
                f5 = f1111114;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1112 = modifier2;
                final PaddingValues paddingValues1112 = paddingValuesM5383a;
                final Arrangement.Horizontal horizontal1112 = horizontal2;
                final FlingBehavior flingBehavior1111 = flingBehaviorM4722a;
                final boolean z1117 = z7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6411b(Composer composer2, int i20) {
                        LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier1112, lazyStaggeredGridState2, paddingValues1112, z6, f5, horizontal1112, flingBehavior1111, z1117, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6411b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        f4 = f3;
        i12 = i4 & 64;
        if (i12 != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14935p(horizontal)) {
                i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i13 = 524288;
            }
            i5 |= i13;
        }
        if ((i3 & 12582912) != 0) {
            i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
        }
        i14 = i4 & 256;
        if (i14 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14938s(z3)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i5 |= i15;
        }
        if ((i4 & 512) != 0) {
            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i16;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111111116 = i5 >> 3;
                int i11111111111117 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111111116 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111111117 & 57344) | (i11111111111117 & 458752) | (3670016 & i11111111111116) | (29360128 & i11111111111116) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                z6 = z4;
                z7 = z5;
                float f1111115 = fM23553h;
                horizontal2 = horizontalM5034o;
                f5 = f1111115;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                    } else {
                        horizontalM5034o = horizontal;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i14 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111111118 = i5 >> 3;
                int i11111111111119 = i5 << 3;
                LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i11111111111118 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i11111111111119 & 57344) | (i11111111111119 & 458752) | (3670016 & i11111111111118) | (29360128 & i11111111111118) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
                z6 = z4;
                z7 = z5;
                float f1111116 = fM23553h;
                horizontal2 = horizontalM5034o;
                f5 = f1111116;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1113 = modifier2;
                final PaddingValues paddingValues1113 = paddingValuesM5383a;
                final Arrangement.Horizontal horizontal1113 = horizontal2;
                final FlingBehavior flingBehavior1112 = flingBehaviorM4722a;
                final boolean z1118 = z7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6411b(Composer composer2, int i20) {
                        LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier1113, lazyStaggeredGridState2, paddingValues1113, z6, f5, horizontal1113, flingBehavior1112, z1118, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6411b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= DriveFile.MODE_READ_WRITE;
        if ((i5 & 306783379) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 != 0) {
                    z4 = false;
                }
                if (i10 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if (i12 != 0) {
                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                } else {
                    horizontalM5034o = horizontal;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 != 0) {
                    z4 = false;
                }
                if (i10 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if (i12 != 0) {
                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                } else {
                    horizontalM5034o = horizontal;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
            }
            int i111111111111110 = i5 >> 3;
            int i111111111111111 = i5 << 3;
            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111111110 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111111111111 & 57344) | (i111111111111111 & 458752) | (3670016 & i111111111111110) | (29360128 & i111111111111110) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
            z6 = z4;
            z7 = z5;
            float f1111117 = fM23553h;
            horizontal2 = horizontalM5034o;
            f5 = f1111117;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 != 0) {
                    z4 = false;
                }
                if (i10 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if (i12 != 0) {
                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                } else {
                    horizontalM5034o = horizontal;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyStaggeredGridStateM6608a = LazyStaggeredGridStateKt.m6608a(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyStaggeredGridStateM6608a = lazyStaggeredGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 != 0) {
                    z4 = false;
                }
                if (i10 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if (i12 != 0) {
                    horizontalM5034o = Arrangement.f7231a.m5034o(C1840Dp.m23553h(0));
                } else {
                    horizontalM5034o = horizontal;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1695323794, i5, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
            }
            int i111111111111112 = i5 >> 3;
            int i111111111111113 = i5 << 3;
            LazyStaggeredGridKt.m6452a(lazyStaggeredGridStateM6608a, Orientation.Vertical, m6408c(staggeredGridCells, horizontalM5034o, paddingValuesM5383a, composerMo14944y, (i111111111111112 & 896) | (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), modifier2, paddingValuesM5383a, z4, flingBehaviorM4722a, z5, fM23553h, horizontalM5034o.getSpacing(), function1, composerMo14944y, ((i5 << 6) & 7168) | ((i5 >> 6) & 14) | 48 | (i111111111111113 & 57344) | (i111111111111113 & 458752) | (3670016 & i111111111111112) | (29360128 & i111111111111112) | ((i5 << 9) & 234881024), (i5 >> 27) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            lazyStaggeredGridState2 = lazyStaggeredGridStateM6608a;
            z6 = z4;
            z7 = z5;
            float f1111118 = fM23553h;
            horizontal2 = horizontalM5034o;
            f5 = f1111118;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier1114 = modifier2;
            final PaddingValues paddingValues1114 = paddingValuesM5383a;
            final Arrangement.Horizontal horizontal1114 = horizontal2;
            final FlingBehavior flingBehavior1113 = flingBehaviorM4722a;
            final boolean z1119 = z7;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6411b(Composer composer2, int i20) {
                    LazyStaggeredGridDslKt.m6407b(staggeredGridCells, modifier1114, lazyStaggeredGridState2, paddingValues1114, z6, f5, horizontal1114, flingBehavior1113, z1119, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m6411b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private static final LazyGridStaggeredGridSlotsProvider m6408c(final StaggeredGridCells staggeredGridCells, final Arrangement.Horizontal horizontal, final PaddingValues paddingValues, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1267076841, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberColumnSlots (LazyStaggeredGridDsl.kt:94)");
        }
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(staggeredGridCells)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(horizontal)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(paddingValues)) || (i3 & 384) == 256);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new LazyStaggeredGridSlotCache(new Function2<Density, Constraints, LazyStaggeredGridSlots>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final LazyStaggeredGridSlots m6432b(Density density, long j3) {
                    if (Constraints.m23518l(j3) == Integer.MAX_VALUE) {
                        throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                    }
                    PaddingValues paddingValues2 = paddingValues;
                    LayoutDirection layoutDirection = LayoutDirection.Ltr;
                    int iM23518l = Constraints.m23518l(j3) - density.mo4391b1(C1840Dp.m23553h(PaddingKt.m5389g(paddingValues2, layoutDirection) + PaddingKt.m5388f(paddingValues, layoutDirection)));
                    StaggeredGridCells staggeredGridCells2 = staggeredGridCells;
                    Arrangement.Horizontal horizontal2 = horizontal;
                    int[] iArrMo6616a = staggeredGridCells2.mo6616a(density, iM23518l, density.mo4391b1(horizontal2.getSpacing()));
                    int[] iArr = new int[iArrMo6616a.length];
                    horizontal2.mo5040b(density, iM23518l, iArrMo6616a, layoutDirection, iArr);
                    return new LazyStaggeredGridSlots(iArr, iArrMo6616a);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m6432b((Density) obj, ((Constraints) obj2).getValue());
                }
            });
            composer.mo14902E(objMo14909L);
        }
        LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider = (LazyGridStaggeredGridSlotsProvider) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return lazyGridStaggeredGridSlotsProvider;
    }

    /* JADX INFO: renamed from: d */
    private static final LazyGridStaggeredGridSlotsProvider m6409d(final StaggeredGridCells staggeredGridCells, final Arrangement.Vertical vertical, final PaddingValues paddingValues, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1532383053, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberRowSlots (LazyStaggeredGridDsl.kt:184)");
        }
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(staggeredGridCells)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(vertical)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(paddingValues)) || (i3 & 384) == 256);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new LazyStaggeredGridSlotCache(new Function2<Density, Constraints, LazyStaggeredGridSlots>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberRowSlots$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final LazyStaggeredGridSlots m6433b(Density density, long j3) {
                    if (Constraints.m23517k(j3) == Integer.MAX_VALUE) {
                        throw new IllegalArgumentException("LazyHorizontalStaggeredGrid's height should be bound by parent.");
                    }
                    int iM23517k = Constraints.m23517k(j3) - density.mo4391b1(C1840Dp.m23553h(paddingValues.getTop() + paddingValues.getBottom()));
                    StaggeredGridCells staggeredGridCells2 = staggeredGridCells;
                    Arrangement.Vertical vertical2 = vertical;
                    int[] iArrMo6616a = staggeredGridCells2.mo6616a(density, iM23517k, density.mo4391b1(vertical2.getSpacing()));
                    int[] iArr = new int[iArrMo6616a.length];
                    vertical2.mo5044c(density, iM23517k, iArrMo6616a, iArr);
                    return new LazyStaggeredGridSlots(iArr, iArrMo6616a);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m6433b((Density) obj, ((Constraints) obj2).getValue());
                }
            });
            composer.mo14902E(objMo14909L);
        }
        LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider = (LazyGridStaggeredGridSlotsProvider) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return lazyGridStaggeredGridSlotsProvider;
    }
}
