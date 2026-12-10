package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.FlingBehavior;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0080\u0001\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0080\u0001\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010%\u001a\b\u0012\u0004\u0012\u00020 0$2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/GridCells;", "columns", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingBehavior", "userScrollEnabled", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "", "Lkotlin/ExtensionFunctionType;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "rows", "a", "(Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "e", "(Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "f", "(Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "", "gridSize", "slotCount", "spacing", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(III)Ljava/util/List;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridDslKt {
    /* JADX WARN: Code duplicated, block: B:101:0x010f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0114  */
    /* JADX WARN: Code duplicated, block: B:105:0x0118  */
    /* JADX WARN: Code duplicated, block: B:107:0x0120  */
    /* JADX WARN: Code duplicated, block: B:108:0x0123  */
    /* JADX WARN: Code duplicated, block: B:112:0x0131  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x0156  */
    /* JADX WARN: Code duplicated, block: B:131:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x0181  */
    /* JADX WARN: Code duplicated, block: B:133:0x0184  */
    /* JADX WARN: Code duplicated, block: B:136:0x018b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0193  */
    /* JADX WARN: Code duplicated, block: B:139:0x0197  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:153:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:157:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:158:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:161:0x01db  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:167:0x0249  */
    /* JADX WARN: Code duplicated, block: B:171:0x0257  */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0102  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105  */
    /* JADX INFO: renamed from: a */
    public static final void m5922a(final GridCells gridCells, Modifier modifier, LazyGridState lazyGridState, PaddingValues paddingValues, boolean z2, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, FlingBehavior flingBehavior, boolean z3, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        PaddingValues paddingValues2;
        int i7;
        int i8;
        boolean z4;
        int i9;
        Arrangement.Horizontal horizontal2;
        int i10;
        Arrangement.Vertical vertical2;
        int i11;
        int i12;
        int i13;
        int i14;
        Modifier modifier2;
        LazyGridState lazyGridStateM6100b;
        PaddingValues paddingValuesM5383a;
        boolean z5;
        Arrangement.Horizontal horizontalM5022c;
        Arrangement.Vertical verticalM5027h;
        FlingBehavior flingBehaviorM4722a;
        boolean z6;
        Arrangement arrangement;
        final LazyGridState lazyGridState2;
        final boolean z7;
        final Arrangement.Horizontal horizontal3;
        final FlingBehavior flingBehavior2;
        boolean z8;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(2123608858);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(gridCells) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i15 = i4 & 2;
        if (i15 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) != 0) {
                i5 |= ((i4 & 4) == 0 || !composerMo14944y.mo14935p(lazyGridState)) ? 128 : 256;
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
                    if ((i3 & 196608) == 0) {
                        if ((i4 & 32) == 0) {
                            horizontal2 = horizontal;
                            int i16 = composerMo14944y.mo14935p(horizontal2) ? 131072 : 65536;
                            i5 |= i16;
                        } else {
                            horizontal2 = horizontal;
                        }
                        i5 |= i16;
                    } else {
                        horizontal2 = horizontal;
                    }
                    i10 = i4 & 64;
                    if (i10 != 0) {
                        i5 |= 1572864;
                        vertical2 = vertical;
                    } else {
                        vertical2 = vertical;
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14935p(vertical2)) {
                                i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i11 = 524288;
                            }
                            i5 |= i11;
                        }
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i12 = i4 & 256;
                    if (i12 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i14 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i14 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i14;
                        }
                        if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i15 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyGridStateM6100b = lazyGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                z5 = i8 == 0 ? z4 : false;
                                if ((i4 & 32) != 0) {
                                    arrangement = Arrangement.f7231a;
                                    if (z5) {
                                        horizontalM5022c = arrangement.m5022c();
                                    } else {
                                        horizontalM5022c = arrangement.m5026g();
                                    }
                                    i5 &= -458753;
                                } else {
                                    horizontalM5022c = horizontal2;
                                }
                                if (i10 != 0) {
                                    verticalM5027h = Arrangement.f7231a.m5027h();
                                } else {
                                    verticalM5027h = vertical2;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i12 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z3;
                                }
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 4) != 0) {
                                    i5 &= -897;
                                }
                                if ((i4 & 32) != 0) {
                                    i5 &= -458753;
                                }
                                if ((i4 & 128) != 0) {
                                    i5 &= -29360129;
                                }
                                modifier2 = modifier;
                                lazyGridStateM6100b = lazyGridState;
                                z6 = z3;
                                paddingValuesM5383a = paddingValues2;
                                z5 = z4;
                                verticalM5027h = vertical2;
                                horizontalM5022c = horizontal2;
                                flingBehaviorM4722a = flingBehavior;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                            }
                            int i17 = i5 >> 3;
                            LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i17 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i17 & 14) | 196608 | (i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i17) | (29360128 & i17) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyGridState2 = lazyGridStateM6100b;
                            z7 = z5;
                            horizontal3 = horizontalM5022c;
                            flingBehavior2 = flingBehaviorM4722a;
                            z8 = z6;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier2 = modifier;
                            lazyGridState2 = lazyGridState;
                            paddingValuesM5383a = paddingValues2;
                            z7 = z4;
                            verticalM5027h = vertical2;
                            horizontal3 = horizontal2;
                            flingBehavior2 = flingBehavior;
                            z8 = z3;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier3 = modifier2;
                            final PaddingValues paddingValues3 = paddingValuesM5383a;
                            final Arrangement.Vertical vertical3 = verticalM5027h;
                            final boolean z9 = z8;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5928b(Composer composer2, int i18) {
                                    LazyGridDslKt.m5922a(gridCells, modifier3, lazyGridState2, paddingValues3, z7, horizontal3, vertical3, flingBehavior2, z9, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5928b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i18 = i5 >> 3;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i18 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i18 & 14) | 196608 | (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i18) | (29360128 & i18) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i19 = i5 >> 3;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i19 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i19 & 14) | 196608 | (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i19) | (29360128 & i19) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier2;
                        final PaddingValues paddingValues4 = paddingValuesM5383a;
                        final Arrangement.Vertical vertical4 = verticalM5027h;
                        final boolean z10 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5928b(Composer composer2, int i110) {
                                LazyGridDslKt.m5922a(gridCells, modifier4, lazyGridState2, paddingValues4, z7, horizontal3, vertical4, flingBehavior2, z10, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5928b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                z4 = z2;
                if ((i3 & 196608) == 0) {
                    if ((i4 & 32) == 0) {
                        horizontal2 = horizontal;
                        if (composerMo14944y.mo14935p(horizontal2)) {
                        }
                        i5 |= i16;
                    } else {
                        horizontal2 = horizontal;
                    }
                    i5 |= i16;
                } else {
                    horizontal2 = horizontal;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                    vertical2 = vertical;
                } else {
                    vertical2 = vertical;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i14 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i110 = i5 >> 3;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i110 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i110 & 14) | 196608 | (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i110) | (29360128 & i110) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i111 = i5 >> 3;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i111 & 14) | 196608 | (i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i111) | (29360128 & i111) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier2;
                        final PaddingValues paddingValues5 = paddingValuesM5383a;
                        final Arrangement.Vertical vertical5 = verticalM5027h;
                        final boolean z11 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5928b(Composer composer2, int i112) {
                                LazyGridDslKt.m5922a(gridCells, modifier5, lazyGridState2, paddingValues5, z7, horizontal3, vertical5, flingBehavior2, z11, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5928b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i112 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i112 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i112 & 14) | 196608 | (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i112) | (29360128 & i112) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i113 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i113 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i113 & 14) | 196608 | (i113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i113) | (29360128 & i113) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier2;
                    final PaddingValues paddingValues6 = paddingValuesM5383a;
                    final Arrangement.Vertical vertical6 = verticalM5027h;
                    final boolean z12 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5928b(Composer composer2, int i114) {
                            LazyGridDslKt.m5922a(gridCells, modifier6, lazyGridState2, paddingValues6, z7, horizontal3, vertical6, flingBehavior2, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5928b((Composer) obj, ((Number) obj2).intValue());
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
                if ((i3 & 196608) == 0) {
                    if ((i4 & 32) == 0) {
                        horizontal2 = horizontal;
                        if (composerMo14944y.mo14935p(horizontal2)) {
                        }
                        i5 |= i16;
                    } else {
                        horizontal2 = horizontal;
                    }
                    i5 |= i16;
                } else {
                    horizontal2 = horizontal;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                    vertical2 = vertical;
                } else {
                    vertical2 = vertical;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i14 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i114 = i5 >> 3;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i114 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i114 & 14) | 196608 | (i114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i114) | (29360128 & i114) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i115 = i5 >> 3;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i115 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i115 & 14) | 196608 | (i115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i115) | (29360128 & i115) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier7 = modifier2;
                        final PaddingValues paddingValues7 = paddingValuesM5383a;
                        final Arrangement.Vertical vertical7 = verticalM5027h;
                        final boolean z13 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5928b(Composer composer2, int i116) {
                                LazyGridDslKt.m5922a(gridCells, modifier7, lazyGridState2, paddingValues7, z7, horizontal3, vertical7, flingBehavior2, z13, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5928b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i116 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i116 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i116 & 14) | 196608 | (i116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i116) | (29360128 & i116) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i117 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i117 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i117 & 14) | 196608 | (i117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i117) | (29360128 & i117) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier2;
                    final PaddingValues paddingValues8 = paddingValuesM5383a;
                    final Arrangement.Vertical vertical8 = verticalM5027h;
                    final boolean z14 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5928b(Composer composer2, int i118) {
                            LazyGridDslKt.m5922a(gridCells, modifier8, lazyGridState2, paddingValues8, z7, horizontal3, vertical8, flingBehavior2, z14, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5928b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z2;
            if ((i3 & 196608) == 0) {
                if ((i4 & 32) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                    }
                    i5 |= i16;
                } else {
                    horizontal2 = horizontal;
                }
                i5 |= i16;
            } else {
                horizontal2 = horizontal;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
                vertical2 = vertical;
            } else {
                vertical2 = vertical;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i118 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i118 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i118 & 14) | 196608 | (i118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i118) | (29360128 & i118) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i119 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i119 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i119 & 14) | 196608 | (i119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i119) | (29360128 & i119) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier2;
                    final PaddingValues paddingValues9 = paddingValuesM5383a;
                    final Arrangement.Vertical vertical9 = verticalM5027h;
                    final boolean z15 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5928b(Composer composer2, int i1110) {
                            LazyGridDslKt.m5922a(gridCells, modifier9, lazyGridState2, paddingValues9, z7, horizontal3, vertical9, flingBehavior2, z15, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5928b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i1110 = i5 >> 3;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1110 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i1110 & 14) | 196608 | (i1110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1110) | (29360128 & i1110) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i1111 = i5 >> 3;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i1111 & 14) | 196608 | (i1111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1111) | (29360128 & i1111) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier2;
                final PaddingValues paddingValues10 = paddingValuesM5383a;
                final Arrangement.Vertical vertical10 = verticalM5027h;
                final boolean z16 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5928b(Composer composer2, int i1112) {
                        LazyGridDslKt.m5922a(gridCells, modifier10, lazyGridState2, paddingValues10, z7, horizontal3, vertical10, flingBehavior2, z16, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5928b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) != 0) {
            i5 |= ((i4 & 4) == 0 || !composerMo14944y.mo14935p(lazyGridState)) ? 128 : 256;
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
                if ((i3 & 196608) == 0) {
                    if ((i4 & 32) == 0) {
                        horizontal2 = horizontal;
                        if (composerMo14944y.mo14935p(horizontal2)) {
                        }
                        i5 |= i16;
                    } else {
                        horizontal2 = horizontal;
                    }
                    i5 |= i16;
                } else {
                    horizontal2 = horizontal;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                    vertical2 = vertical;
                } else {
                    vertical2 = vertical;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i14 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i1112 = i5 >> 3;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1112 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i1112 & 14) | 196608 | (i1112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1112) | (29360128 & i1112) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    horizontalM5022c = arrangement.m5026g();
                                } else {
                                    horizontalM5022c = arrangement.m5022c();
                                }
                                i5 &= -458753;
                            } else {
                                horizontalM5022c = horizontal2;
                            }
                            if (i10 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i1113 = i5 >> 3;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1113 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i1113 & 14) | 196608 | (i1113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1113) | (29360128 & i1113) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        horizontal3 = horizontalM5022c;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier11 = modifier2;
                        final PaddingValues paddingValues11 = paddingValuesM5383a;
                        final Arrangement.Vertical vertical11 = verticalM5027h;
                        final boolean z17 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5928b(Composer composer2, int i1114) {
                                LazyGridDslKt.m5922a(gridCells, modifier11, lazyGridState2, paddingValues11, z7, horizontal3, vertical11, flingBehavior2, z17, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5928b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i1114 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1114 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i1114 & 14) | 196608 | (i1114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1114) | (29360128 & i1114) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i1115 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1115 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i1115 & 14) | 196608 | (i1115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1115) | (29360128 & i1115) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier12 = modifier2;
                    final PaddingValues paddingValues12 = paddingValuesM5383a;
                    final Arrangement.Vertical vertical12 = verticalM5027h;
                    final boolean z18 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5928b(Composer composer2, int i1116) {
                            LazyGridDslKt.m5922a(gridCells, modifier12, lazyGridState2, paddingValues12, z7, horizontal3, vertical12, flingBehavior2, z18, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5928b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z2;
            if ((i3 & 196608) == 0) {
                if ((i4 & 32) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                    }
                    i5 |= i16;
                } else {
                    horizontal2 = horizontal;
                }
                i5 |= i16;
            } else {
                horizontal2 = horizontal;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
                vertical2 = vertical;
            } else {
                vertical2 = vertical;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i1116 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1116 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i1116 & 14) | 196608 | (i1116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1116) | (29360128 & i1116) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i1117 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1117 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i1117 & 14) | 196608 | (i1117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1117) | (29360128 & i1117) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier2;
                    final PaddingValues paddingValues13 = paddingValuesM5383a;
                    final Arrangement.Vertical vertical13 = verticalM5027h;
                    final boolean z19 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5928b(Composer composer2, int i1118) {
                            LazyGridDslKt.m5922a(gridCells, modifier13, lazyGridState2, paddingValues13, z7, horizontal3, vertical13, flingBehavior2, z19, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5928b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i1118 = i5 >> 3;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1118 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i1118 & 14) | 196608 | (i1118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1118) | (29360128 & i1118) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i1119 = i5 >> 3;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1119 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i1119 & 14) | 196608 | (i1119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1119) | (29360128 & i1119) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier14 = modifier2;
                final PaddingValues paddingValues14 = paddingValuesM5383a;
                final Arrangement.Vertical vertical14 = verticalM5027h;
                final boolean z110 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5928b(Composer composer2, int i11110) {
                        LazyGridDslKt.m5922a(gridCells, modifier14, lazyGridState2, paddingValues14, z7, horizontal3, vertical14, flingBehavior2, z110, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5928b((Composer) obj, ((Number) obj2).intValue());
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
            if ((i3 & 196608) == 0) {
                if ((i4 & 32) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                    }
                    i5 |= i16;
                } else {
                    horizontal2 = horizontal;
                }
                i5 |= i16;
            } else {
                horizontal2 = horizontal;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
                vertical2 = vertical;
            } else {
                vertical2 = vertical;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i11110 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11110 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i11110 & 14) | 196608 | (i11110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11110) | (29360128 & i11110) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                horizontalM5022c = arrangement.m5026g();
                            } else {
                                horizontalM5022c = arrangement.m5022c();
                            }
                            i5 &= -458753;
                        } else {
                            horizontalM5022c = horizontal2;
                        }
                        if (i10 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i11111 = i5 >> 3;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i11111 & 14) | 196608 | (i11111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11111) | (29360128 & i11111) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    horizontal3 = horizontalM5022c;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier15 = modifier2;
                    final PaddingValues paddingValues15 = paddingValuesM5383a;
                    final Arrangement.Vertical vertical15 = verticalM5027h;
                    final boolean z111 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5928b(Composer composer2, int i11112) {
                            LazyGridDslKt.m5922a(gridCells, modifier15, lazyGridState2, paddingValues15, z7, horizontal3, vertical15, flingBehavior2, z111, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5928b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i11112 = i5 >> 3;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11112 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i11112 & 14) | 196608 | (i11112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11112) | (29360128 & i11112) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i11113 = i5 >> 3;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11113 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i11113 & 14) | 196608 | (i11113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11113) | (29360128 & i11113) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier16 = modifier2;
                final PaddingValues paddingValues16 = paddingValuesM5383a;
                final Arrangement.Vertical vertical16 = verticalM5027h;
                final boolean z112 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5928b(Composer composer2, int i11114) {
                        LazyGridDslKt.m5922a(gridCells, modifier16, lazyGridState2, paddingValues16, z7, horizontal3, vertical16, flingBehavior2, z112, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5928b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        z4 = z2;
        if ((i3 & 196608) == 0) {
            if ((i4 & 32) == 0) {
                horizontal2 = horizontal;
                if (composerMo14944y.mo14935p(horizontal2)) {
                }
                i5 |= i16;
            } else {
                horizontal2 = horizontal;
            }
            i5 |= i16;
        } else {
            horizontal2 = horizontal;
        }
        i10 = i4 & 64;
        if (i10 != 0) {
            i5 |= 1572864;
            vertical2 = vertical;
        } else {
            vertical2 = vertical;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(vertical2)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
        }
        if ((i3 & 12582912) != 0) {
            i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
        }
        i12 = i4 & 256;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14938s(z3)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i5 |= i13;
        }
        if ((i4 & 512) != 0) {
            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i14;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i11114 = i5 >> 3;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11114 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i11114 & 14) | 196608 | (i11114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11114) | (29360128 & i11114) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            horizontalM5022c = arrangement.m5026g();
                        } else {
                            horizontalM5022c = arrangement.m5022c();
                        }
                        i5 &= -458753;
                    } else {
                        horizontalM5022c = horizontal2;
                    }
                    if (i10 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i11115 = i5 >> 3;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11115 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i11115 & 14) | 196608 | (i11115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11115) | (29360128 & i11115) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                horizontal3 = horizontalM5022c;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier2;
                final PaddingValues paddingValues17 = paddingValuesM5383a;
                final Arrangement.Vertical vertical17 = verticalM5027h;
                final boolean z113 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5928b(Composer composer2, int i11116) {
                        LazyGridDslKt.m5922a(gridCells, modifier17, lazyGridState2, paddingValues17, z7, horizontal3, vertical17, flingBehavior2, z113, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5928b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= DriveFile.MODE_READ_WRITE;
        if ((i5 & 306783379) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyGridStateM6100b = lazyGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 32) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    i5 &= -458753;
                } else {
                    horizontalM5022c = horizontal2;
                }
                if (i10 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i12 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyGridStateM6100b = lazyGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 32) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    i5 &= -458753;
                } else {
                    horizontalM5022c = horizontal2;
                }
                if (i10 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i12 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
            }
            int i11116 = i5 >> 3;
            LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11116 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i11116 & 14) | 196608 | (i11116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11116) | (29360128 & i11116) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            lazyGridState2 = lazyGridStateM6100b;
            z7 = z5;
            horizontal3 = horizontalM5022c;
            flingBehavior2 = flingBehaviorM4722a;
            z8 = z6;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyGridStateM6100b = lazyGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 32) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    i5 &= -458753;
                } else {
                    horizontalM5022c = horizontal2;
                }
                if (i10 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i12 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyGridStateM6100b = lazyGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 32) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        horizontalM5022c = arrangement.m5026g();
                    } else {
                        horizontalM5022c = arrangement.m5022c();
                    }
                    i5 &= -458753;
                } else {
                    horizontalM5022c = horizontal2;
                }
                if (i10 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i12 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2123608858, i5, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
            }
            int i11117 = i5 >> 3;
            LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5927f(gridCells, verticalM5027h, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11117 & 896)), paddingValuesM5383a, z5, false, flingBehaviorM4722a, z6, verticalM5027h, horizontalM5022c, function1, composerMo14944y, (i5 & 7168) | (i11117 & 14) | 196608 | (i11117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11117) | (29360128 & i11117) | ((i5 << 6) & 234881024) | ((i5 << 12) & 1879048192), (i5 >> 27) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            lazyGridState2 = lazyGridStateM6100b;
            z7 = z5;
            horizontal3 = horizontalM5022c;
            flingBehavior2 = flingBehaviorM4722a;
            z8 = z6;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier18 = modifier2;
            final PaddingValues paddingValues18 = paddingValuesM5383a;
            final Arrangement.Vertical vertical18 = verticalM5027h;
            final boolean z114 = z8;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5928b(Composer composer2, int i11118) {
                    LazyGridDslKt.m5922a(gridCells, modifier18, lazyGridState2, paddingValues18, z7, horizontal3, vertical18, flingBehavior2, z114, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m5928b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0114  */
    /* JADX WARN: Code duplicated, block: B:105:0x0118  */
    /* JADX WARN: Code duplicated, block: B:107:0x0120  */
    /* JADX WARN: Code duplicated, block: B:108:0x0123  */
    /* JADX WARN: Code duplicated, block: B:112:0x0131  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x0156  */
    /* JADX WARN: Code duplicated, block: B:131:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x0181  */
    /* JADX WARN: Code duplicated, block: B:133:0x0184  */
    /* JADX WARN: Code duplicated, block: B:136:0x018b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0193  */
    /* JADX WARN: Code duplicated, block: B:139:0x0197  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:153:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:157:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:158:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:161:0x01db  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:167:0x0247  */
    /* JADX WARN: Code duplicated, block: B:171:0x0255  */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0102  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105  */
    /* JADX INFO: renamed from: b */
    public static final void m5923b(final GridCells gridCells, Modifier modifier, LazyGridState lazyGridState, PaddingValues paddingValues, boolean z2, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, FlingBehavior flingBehavior, boolean z3, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        PaddingValues paddingValues2;
        int i7;
        int i8;
        boolean z4;
        int i9;
        Arrangement.Vertical vertical2;
        int i10;
        Arrangement.Horizontal horizontal2;
        int i11;
        int i12;
        int i13;
        int i14;
        Modifier modifier2;
        LazyGridState lazyGridStateM6100b;
        PaddingValues paddingValuesM5383a;
        boolean z5;
        Arrangement.Vertical verticalM5020a;
        Arrangement.Horizontal horizontalM5026g;
        FlingBehavior flingBehaviorM4722a;
        boolean z6;
        Arrangement arrangement;
        final LazyGridState lazyGridState2;
        final boolean z7;
        final Arrangement.Vertical vertical3;
        final FlingBehavior flingBehavior2;
        boolean z8;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1485410512);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(gridCells) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i15 = i4 & 2;
        if (i15 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) != 0) {
                i5 |= ((i4 & 4) == 0 || !composerMo14944y.mo14935p(lazyGridState)) ? 128 : 256;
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
                    if ((i3 & 196608) == 0) {
                        if ((i4 & 32) == 0) {
                            vertical2 = vertical;
                            int i16 = composerMo14944y.mo14935p(vertical2) ? 131072 : 65536;
                            i5 |= i16;
                        } else {
                            vertical2 = vertical;
                        }
                        i5 |= i16;
                    } else {
                        vertical2 = vertical;
                    }
                    i10 = i4 & 64;
                    if (i10 != 0) {
                        i5 |= 1572864;
                        horizontal2 = horizontal;
                    } else {
                        horizontal2 = horizontal;
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14935p(horizontal2)) {
                                i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i11 = 524288;
                            }
                            i5 |= i11;
                        }
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i12 = i4 & 256;
                    if (i12 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i14 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i14 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i14;
                        }
                        if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i15 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i4 & 4) != 0) {
                                    lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                    i5 &= -897;
                                } else {
                                    lazyGridStateM6100b = lazyGridState;
                                }
                                if (i6 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                z5 = i8 == 0 ? z4 : false;
                                if ((i4 & 32) != 0) {
                                    arrangement = Arrangement.f7231a;
                                    if (z5) {
                                        verticalM5020a = arrangement.m5020a();
                                    } else {
                                        verticalM5020a = arrangement.m5027h();
                                    }
                                    i5 &= -458753;
                                } else {
                                    verticalM5020a = vertical2;
                                }
                                if (i10 != 0) {
                                    horizontalM5026g = Arrangement.f7231a.m5026g();
                                } else {
                                    horizontalM5026g = horizontal2;
                                }
                                if ((i4 & 128) != 0) {
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                if (i12 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z3;
                                }
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 4) != 0) {
                                    i5 &= -897;
                                }
                                if ((i4 & 32) != 0) {
                                    i5 &= -458753;
                                }
                                if ((i4 & 128) != 0) {
                                    i5 &= -29360129;
                                }
                                modifier2 = modifier;
                                lazyGridStateM6100b = lazyGridState;
                                z6 = z3;
                                paddingValuesM5383a = paddingValues2;
                                z5 = z4;
                                horizontalM5026g = horizontal2;
                                verticalM5020a = vertical2;
                                flingBehaviorM4722a = flingBehavior;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                            }
                            int i17 = i5 >> 3;
                            int i18 = i5 << 9;
                            LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i17 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i17 & 14) | 196608 | (i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i17) | (29360128 & i17) | (234881024 & i18) | (i18 & 1879048192), (i5 >> 27) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            lazyGridState2 = lazyGridStateM6100b;
                            z7 = z5;
                            vertical3 = verticalM5020a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z8 = z6;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier2 = modifier;
                            lazyGridState2 = lazyGridState;
                            paddingValuesM5383a = paddingValues2;
                            z7 = z4;
                            horizontalM5026g = horizontal2;
                            vertical3 = vertical2;
                            flingBehavior2 = flingBehavior;
                            z8 = z3;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier3 = modifier2;
                            final PaddingValues paddingValues3 = paddingValuesM5383a;
                            final Arrangement.Horizontal horizontal3 = horizontalM5026g;
                            final boolean z9 = z8;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5929b(Composer composer2, int i19) {
                                    LazyGridDslKt.m5923b(gridCells, modifier3, lazyGridState2, paddingValues3, z7, vertical3, horizontal3, flingBehavior2, z9, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5929b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i19 = i5 >> 3;
                        int i110 = i5 << 9;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i19 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i19 & 14) | 196608 | (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i19) | (29360128 & i19) | (234881024 & i110) | (i110 & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i111 = i5 >> 3;
                        int i112 = i5 << 9;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i111 & 14) | 196608 | (i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i111) | (29360128 & i111) | (234881024 & i112) | (i112 & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier2;
                        final PaddingValues paddingValues4 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal4 = horizontalM5026g;
                        final boolean z10 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5929b(Composer composer2, int i113) {
                                LazyGridDslKt.m5923b(gridCells, modifier4, lazyGridState2, paddingValues4, z7, vertical3, horizontal4, flingBehavior2, z10, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5929b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                z4 = z2;
                if ((i3 & 196608) == 0) {
                    if ((i4 & 32) == 0) {
                        vertical2 = vertical;
                        if (composerMo14944y.mo14935p(vertical2)) {
                        }
                        i5 |= i16;
                    } else {
                        vertical2 = vertical;
                    }
                    i5 |= i16;
                } else {
                    vertical2 = vertical;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                    horizontal2 = horizontal;
                } else {
                    horizontal2 = horizontal;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(horizontal2)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i14 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i113 = i5 >> 3;
                        int i114 = i5 << 9;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i113 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i113 & 14) | 196608 | (i113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i113) | (29360128 & i113) | (234881024 & i114) | (i114 & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i115 = i5 >> 3;
                        int i116 = i5 << 9;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i115 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i115 & 14) | 196608 | (i115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i115) | (29360128 & i115) | (234881024 & i116) | (i116 & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier2;
                        final PaddingValues paddingValues5 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal5 = horizontalM5026g;
                        final boolean z11 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5929b(Composer composer2, int i117) {
                                LazyGridDslKt.m5923b(gridCells, modifier5, lazyGridState2, paddingValues5, z7, vertical3, horizontal5, flingBehavior2, z11, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5929b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i117 = i5 >> 3;
                    int i118 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i117 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i117 & 14) | 196608 | (i117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i117) | (29360128 & i117) | (234881024 & i118) | (i118 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i119 = i5 >> 3;
                    int i1110 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i119 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i119 & 14) | 196608 | (i119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i119) | (29360128 & i119) | (234881024 & i1110) | (i1110 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier2;
                    final PaddingValues paddingValues6 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal6 = horizontalM5026g;
                    final boolean z12 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5929b(Composer composer2, int i1111) {
                            LazyGridDslKt.m5923b(gridCells, modifier6, lazyGridState2, paddingValues6, z7, vertical3, horizontal6, flingBehavior2, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5929b((Composer) obj, ((Number) obj2).intValue());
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
                if ((i3 & 196608) == 0) {
                    if ((i4 & 32) == 0) {
                        vertical2 = vertical;
                        if (composerMo14944y.mo14935p(vertical2)) {
                        }
                        i5 |= i16;
                    } else {
                        vertical2 = vertical;
                    }
                    i5 |= i16;
                } else {
                    vertical2 = vertical;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                    horizontal2 = horizontal;
                } else {
                    horizontal2 = horizontal;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(horizontal2)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i14 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i1111 = i5 >> 3;
                        int i1112 = i5 << 9;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i1111 & 14) | 196608 | (i1111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1111) | (29360128 & i1111) | (234881024 & i1112) | (i1112 & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i1113 = i5 >> 3;
                        int i1114 = i5 << 9;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1113 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i1113 & 14) | 196608 | (i1113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1113) | (29360128 & i1113) | (234881024 & i1114) | (i1114 & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier7 = modifier2;
                        final PaddingValues paddingValues7 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal7 = horizontalM5026g;
                        final boolean z13 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5929b(Composer composer2, int i1115) {
                                LazyGridDslKt.m5923b(gridCells, modifier7, lazyGridState2, paddingValues7, z7, vertical3, horizontal7, flingBehavior2, z13, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5929b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i1115 = i5 >> 3;
                    int i1116 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1115 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i1115 & 14) | 196608 | (i1115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1115) | (29360128 & i1115) | (234881024 & i1116) | (i1116 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i1117 = i5 >> 3;
                    int i1118 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1117 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i1117 & 14) | 196608 | (i1117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1117) | (29360128 & i1117) | (234881024 & i1118) | (i1118 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier2;
                    final PaddingValues paddingValues8 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal8 = horizontalM5026g;
                    final boolean z14 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5929b(Composer composer2, int i1119) {
                            LazyGridDslKt.m5923b(gridCells, modifier8, lazyGridState2, paddingValues8, z7, vertical3, horizontal8, flingBehavior2, z14, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5929b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z2;
            if ((i3 & 196608) == 0) {
                if ((i4 & 32) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                    }
                    i5 |= i16;
                } else {
                    vertical2 = vertical;
                }
                i5 |= i16;
            } else {
                vertical2 = vertical;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
                horizontal2 = horizontal;
            } else {
                horizontal2 = horizontal;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i1119 = i5 >> 3;
                    int i11110 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1119 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i1119 & 14) | 196608 | (i1119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1119) | (29360128 & i1119) | (234881024 & i11110) | (i11110 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i11111 = i5 >> 3;
                    int i11112 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i11111 & 14) | 196608 | (i11111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11111) | (29360128 & i11111) | (234881024 & i11112) | (i11112 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier2;
                    final PaddingValues paddingValues9 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal9 = horizontalM5026g;
                    final boolean z15 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5929b(Composer composer2, int i11113) {
                            LazyGridDslKt.m5923b(gridCells, modifier9, lazyGridState2, paddingValues9, z7, vertical3, horizontal9, flingBehavior2, z15, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5929b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i11113 = i5 >> 3;
                int i11114 = i5 << 9;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11113 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i11113 & 14) | 196608 | (i11113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11113) | (29360128 & i11113) | (234881024 & i11114) | (i11114 & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i11115 = i5 >> 3;
                int i11116 = i5 << 9;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11115 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i11115 & 14) | 196608 | (i11115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11115) | (29360128 & i11115) | (234881024 & i11116) | (i11116 & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier2;
                final PaddingValues paddingValues10 = paddingValuesM5383a;
                final Arrangement.Horizontal horizontal10 = horizontalM5026g;
                final boolean z16 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5929b(Composer composer2, int i11117) {
                        LazyGridDslKt.m5923b(gridCells, modifier10, lazyGridState2, paddingValues10, z7, vertical3, horizontal10, flingBehavior2, z16, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5929b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) != 0) {
            i5 |= ((i4 & 4) == 0 || !composerMo14944y.mo14935p(lazyGridState)) ? 128 : 256;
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
                if ((i3 & 196608) == 0) {
                    if ((i4 & 32) == 0) {
                        vertical2 = vertical;
                        if (composerMo14944y.mo14935p(vertical2)) {
                        }
                        i5 |= i16;
                    } else {
                        vertical2 = vertical;
                    }
                    i5 |= i16;
                } else {
                    vertical2 = vertical;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                    horizontal2 = horizontal;
                } else {
                    horizontal2 = horizontal;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(horizontal2)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i14 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i11117 = i5 >> 3;
                        int i11118 = i5 << 9;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11117 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i11117 & 14) | 196608 | (i11117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11117) | (29360128 & i11117) | (234881024 & i11118) | (i11118 & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                                i5 &= -897;
                            } else {
                                lazyGridStateM6100b = lazyGridState;
                            }
                            if (i6 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i8 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                arrangement = Arrangement.f7231a;
                                if (z5) {
                                    verticalM5020a = arrangement.m5027h();
                                } else {
                                    verticalM5020a = arrangement.m5020a();
                                }
                                i5 &= -458753;
                            } else {
                                verticalM5020a = vertical2;
                            }
                            if (i10 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if ((i4 & 128) != 0) {
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i11119 = i5 >> 3;
                        int i111110 = i5 << 9;
                        LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11119 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i11119 & 14) | 196608 | (i11119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11119) | (29360128 & i11119) | (234881024 & i111110) | (i111110 & 1879048192), (i5 >> 27) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        lazyGridState2 = lazyGridStateM6100b;
                        z7 = z5;
                        vertical3 = verticalM5020a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z8 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier11 = modifier2;
                        final PaddingValues paddingValues11 = paddingValuesM5383a;
                        final Arrangement.Horizontal horizontal11 = horizontalM5026g;
                        final boolean z17 = z8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5929b(Composer composer2, int i111111) {
                                LazyGridDslKt.m5923b(gridCells, modifier11, lazyGridState2, paddingValues11, z7, vertical3, horizontal11, flingBehavior2, z17, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5929b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i111111 = i5 >> 3;
                    int i111112 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111111 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i111111 & 14) | 196608 | (i111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i111111) | (29360128 & i111111) | (234881024 & i111112) | (i111112 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i111113 = i5 >> 3;
                    int i111114 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111113 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i111113 & 14) | 196608 | (i111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i111113) | (29360128 & i111113) | (234881024 & i111114) | (i111114 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier12 = modifier2;
                    final PaddingValues paddingValues12 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal12 = horizontalM5026g;
                    final boolean z18 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5929b(Composer composer2, int i111115) {
                            LazyGridDslKt.m5923b(gridCells, modifier12, lazyGridState2, paddingValues12, z7, vertical3, horizontal12, flingBehavior2, z18, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5929b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z2;
            if ((i3 & 196608) == 0) {
                if ((i4 & 32) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                    }
                    i5 |= i16;
                } else {
                    vertical2 = vertical;
                }
                i5 |= i16;
            } else {
                vertical2 = vertical;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
                horizontal2 = horizontal;
            } else {
                horizontal2 = horizontal;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i111115 = i5 >> 3;
                    int i111116 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111115 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i111115 & 14) | 196608 | (i111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i111115) | (29360128 & i111115) | (234881024 & i111116) | (i111116 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i111117 = i5 >> 3;
                    int i111118 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111117 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i111117 & 14) | 196608 | (i111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i111117) | (29360128 & i111117) | (234881024 & i111118) | (i111118 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier2;
                    final PaddingValues paddingValues13 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal13 = horizontalM5026g;
                    final boolean z19 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5929b(Composer composer2, int i111119) {
                            LazyGridDslKt.m5923b(gridCells, modifier13, lazyGridState2, paddingValues13, z7, vertical3, horizontal13, flingBehavior2, z19, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5929b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i111119 = i5 >> 3;
                int i1111110 = i5 << 9;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111119 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i111119 & 14) | 196608 | (i111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i111119) | (29360128 & i111119) | (234881024 & i1111110) | (i1111110 & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i1111111 = i5 >> 3;
                int i1111112 = i5 << 9;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111111 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i1111111 & 14) | 196608 | (i1111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1111111) | (29360128 & i1111111) | (234881024 & i1111112) | (i1111112 & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier14 = modifier2;
                final PaddingValues paddingValues14 = paddingValuesM5383a;
                final Arrangement.Horizontal horizontal14 = horizontalM5026g;
                final boolean z110 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5929b(Composer composer2, int i1111113) {
                        LazyGridDslKt.m5923b(gridCells, modifier14, lazyGridState2, paddingValues14, z7, vertical3, horizontal14, flingBehavior2, z110, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5929b((Composer) obj, ((Number) obj2).intValue());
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
            if ((i3 & 196608) == 0) {
                if ((i4 & 32) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                    }
                    i5 |= i16;
                } else {
                    vertical2 = vertical;
                }
                i5 |= i16;
            } else {
                vertical2 = vertical;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
                horizontal2 = horizontal;
            } else {
                horizontal2 = horizontal;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i1111113 = i5 >> 3;
                    int i1111114 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111113 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i1111113 & 14) | 196608 | (i1111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1111113) | (29360128 & i1111113) | (234881024 & i1111114) | (i1111114 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                            i5 &= -897;
                        } else {
                            lazyGridStateM6100b = lazyGridState;
                        }
                        if (i6 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            arrangement = Arrangement.f7231a;
                            if (z5) {
                                verticalM5020a = arrangement.m5027h();
                            } else {
                                verticalM5020a = arrangement.m5020a();
                            }
                            i5 &= -458753;
                        } else {
                            verticalM5020a = vertical2;
                        }
                        if (i10 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if ((i4 & 128) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i1111115 = i5 >> 3;
                    int i1111116 = i5 << 9;
                    LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111115 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i1111115 & 14) | 196608 | (i1111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1111115) | (29360128 & i1111115) | (234881024 & i1111116) | (i1111116 & 1879048192), (i5 >> 27) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    lazyGridState2 = lazyGridStateM6100b;
                    z7 = z5;
                    vertical3 = verticalM5020a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z8 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier15 = modifier2;
                    final PaddingValues paddingValues15 = paddingValuesM5383a;
                    final Arrangement.Horizontal horizontal15 = horizontalM5026g;
                    final boolean z111 = z8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5929b(Composer composer2, int i1111117) {
                            LazyGridDslKt.m5923b(gridCells, modifier15, lazyGridState2, paddingValues15, z7, vertical3, horizontal15, flingBehavior2, z111, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5929b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i1111117 = i5 >> 3;
                int i1111118 = i5 << 9;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111117 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i1111117 & 14) | 196608 | (i1111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1111117) | (29360128 & i1111117) | (234881024 & i1111118) | (i1111118 & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i1111119 = i5 >> 3;
                int i11111110 = i5 << 9;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111119 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i1111119 & 14) | 196608 | (i1111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i1111119) | (29360128 & i1111119) | (234881024 & i11111110) | (i11111110 & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier16 = modifier2;
                final PaddingValues paddingValues16 = paddingValuesM5383a;
                final Arrangement.Horizontal horizontal16 = horizontalM5026g;
                final boolean z112 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5929b(Composer composer2, int i11111111) {
                        LazyGridDslKt.m5923b(gridCells, modifier16, lazyGridState2, paddingValues16, z7, vertical3, horizontal16, flingBehavior2, z112, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5929b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        z4 = z2;
        if ((i3 & 196608) == 0) {
            if ((i4 & 32) == 0) {
                vertical2 = vertical;
                if (composerMo14944y.mo14935p(vertical2)) {
                }
                i5 |= i16;
            } else {
                vertical2 = vertical;
            }
            i5 |= i16;
        } else {
            vertical2 = vertical;
        }
        i10 = i4 & 64;
        if (i10 != 0) {
            i5 |= 1572864;
            horizontal2 = horizontal;
        } else {
            horizontal2 = horizontal;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(horizontal2)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
        }
        if ((i3 & 12582912) != 0) {
            i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(flingBehavior)) ? 4194304 : 8388608;
        }
        i12 = i4 & 256;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14938s(z3)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i5 |= i13;
        }
        if ((i4 & 512) != 0) {
            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i14;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i11111111 = i5 >> 3;
                int i11111112 = i5 << 9;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111111 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i11111111 & 14) | 196608 | (i11111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11111111) | (29360128 & i11111111) | (234881024 & i11111112) | (i11111112 & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                        i5 &= -897;
                    } else {
                        lazyGridStateM6100b = lazyGridState;
                    }
                    if (i6 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        arrangement = Arrangement.f7231a;
                        if (z5) {
                            verticalM5020a = arrangement.m5027h();
                        } else {
                            verticalM5020a = arrangement.m5020a();
                        }
                        i5 &= -458753;
                    } else {
                        verticalM5020a = vertical2;
                    }
                    if (i10 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if ((i4 & 128) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i11111113 = i5 >> 3;
                int i11111114 = i5 << 9;
                LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111113 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i11111113 & 14) | 196608 | (i11111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11111113) | (29360128 & i11111113) | (234881024 & i11111114) | (i11111114 & 1879048192), (i5 >> 27) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                lazyGridState2 = lazyGridStateM6100b;
                z7 = z5;
                vertical3 = verticalM5020a;
                flingBehavior2 = flingBehaviorM4722a;
                z8 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier2;
                final PaddingValues paddingValues17 = paddingValuesM5383a;
                final Arrangement.Horizontal horizontal17 = horizontalM5026g;
                final boolean z113 = z8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5929b(Composer composer2, int i11111115) {
                        LazyGridDslKt.m5923b(gridCells, modifier17, lazyGridState2, paddingValues17, z7, vertical3, horizontal17, flingBehavior2, z113, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5929b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= DriveFile.MODE_READ_WRITE;
        if ((i5 & 306783379) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyGridStateM6100b = lazyGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 32) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    i5 &= -458753;
                } else {
                    verticalM5020a = vertical2;
                }
                if (i10 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i12 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyGridStateM6100b = lazyGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 32) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    i5 &= -458753;
                } else {
                    verticalM5020a = vertical2;
                }
                if (i10 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i12 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
            }
            int i11111115 = i5 >> 3;
            int i11111116 = i5 << 9;
            LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111115 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i11111115 & 14) | 196608 | (i11111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11111115) | (29360128 & i11111115) | (234881024 & i11111116) | (i11111116 & 1879048192), (i5 >> 27) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            lazyGridState2 = lazyGridStateM6100b;
            z7 = z5;
            vertical3 = verticalM5020a;
            flingBehavior2 = flingBehaviorM4722a;
            z8 = z6;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyGridStateM6100b = lazyGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 32) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    i5 &= -458753;
                } else {
                    verticalM5020a = vertical2;
                }
                if (i10 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i12 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    lazyGridStateM6100b = LazyGridStateKt.m6100b(0, 0, composerMo14944y, 0, 3);
                    i5 &= -897;
                } else {
                    lazyGridStateM6100b = lazyGridState;
                }
                if (i6 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 32) != 0) {
                    arrangement = Arrangement.f7231a;
                    if (z5) {
                        verticalM5020a = arrangement.m5027h();
                    } else {
                        verticalM5020a = arrangement.m5020a();
                    }
                    i5 &= -458753;
                } else {
                    verticalM5020a = vertical2;
                }
                if (i10 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if ((i4 & 128) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i12 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1485410512, i5, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
            }
            int i11111117 = i5 >> 3;
            int i11111118 = i5 << 9;
            LazyGridKt.m5975a(modifier2, lazyGridStateM6100b, m5926e(gridCells, horizontalM5026g, paddingValuesM5383a, composerMo14944y, (i5 & 14) | ((i5 >> 15) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111117 & 896)), paddingValuesM5383a, z5, true, flingBehaviorM4722a, z6, verticalM5020a, horizontalM5026g, function1, composerMo14944y, (i5 & 7168) | (i11111117 & 14) | 196608 | (i11111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i5) | (3670016 & i11111117) | (29360128 & i11111117) | (234881024 & i11111118) | (i11111118 & 1879048192), (i5 >> 27) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            lazyGridState2 = lazyGridStateM6100b;
            z7 = z5;
            vertical3 = verticalM5020a;
            flingBehavior2 = flingBehaviorM4722a;
            z8 = z6;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier18 = modifier2;
            final PaddingValues paddingValues18 = paddingValuesM5383a;
            final Arrangement.Horizontal horizontal18 = horizontalM5026g;
            final boolean z114 = z8;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5929b(Composer composer2, int i11111119) {
                    LazyGridDslKt.m5923b(gridCells, modifier18, lazyGridState2, paddingValues18, z7, vertical3, horizontal18, flingBehavior2, z114, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m5929b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final List m5925d(int i3, int i4, int i5) {
        int i6 = i3 - (i5 * (i4 - 1));
        int i7 = i6 / i4;
        int i8 = i6 % i4;
        ArrayList arrayList = new ArrayList(i4);
        int i9 = 0;
        while (i9 < i4) {
            arrayList.add(Integer.valueOf((i9 < i8 ? 1 : 0) + i7));
            i9++;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private static final LazyGridSlotsProvider m5926e(final GridCells gridCells, final Arrangement.Horizontal horizontal, final PaddingValues paddingValues, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1632454918, i3, -1, "androidx.compose.foundation.lazy.grid.rememberColumnWidthSums (LazyGridDsl.kt:148)");
        }
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(gridCells)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(horizontal)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(paddingValues)) || (i3 & 384) == 256);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new GridSlotCache(new Function2<Density, Constraints, LazyGridSlots>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberColumnWidthSums$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final LazyGridSlots m5950b(Density density, long j3) {
                    if (Constraints.m23518l(j3) == Integer.MAX_VALUE) {
                        throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.");
                    }
                    PaddingValues paddingValues2 = paddingValues;
                    LayoutDirection layoutDirection = LayoutDirection.Ltr;
                    int iM23518l = Constraints.m23518l(j3) - density.mo4391b1(C1840Dp.m23553h(PaddingKt.m5389g(paddingValues2, layoutDirection) + PaddingKt.m5388f(paddingValues, layoutDirection)));
                    GridCells gridCells2 = gridCells;
                    Arrangement.Horizontal horizontal2 = horizontal;
                    int[] iArrN1 = CollectionsKt.m151135n1(gridCells2.mo5910a(density, iM23518l, density.mo4391b1(horizontal2.getSpacing())));
                    int[] iArr = new int[iArrN1.length];
                    horizontal2.mo5040b(density, iM23518l, iArrN1, layoutDirection, iArr);
                    return new LazyGridSlots(iArrN1, iArr);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m5950b((Density) obj, ((Constraints) obj2).getValue());
                }
            });
            composer.mo14902E(objMo14909L);
        }
        LazyGridSlotsProvider lazyGridSlotsProvider = (LazyGridSlotsProvider) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return lazyGridSlotsProvider;
    }

    /* JADX INFO: renamed from: f */
    private static final LazyGridSlotsProvider m5927f(final GridCells gridCells, final Arrangement.Vertical vertical, final PaddingValues paddingValues, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-741512409, i3, -1, "androidx.compose.foundation.lazy.grid.rememberRowHeightSums (LazyGridDsl.kt:181)");
        }
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(gridCells)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(vertical)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(paddingValues)) || (i3 & 384) == 256);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new GridSlotCache(new Function2<Density, Constraints, LazyGridSlots>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final LazyGridSlots m5951b(Density density, long j3) {
                    if (Constraints.m23517k(j3) == Integer.MAX_VALUE) {
                        throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                    }
                    int iM23517k = Constraints.m23517k(j3) - density.mo4391b1(C1840Dp.m23553h(paddingValues.getTop() + paddingValues.getBottom()));
                    GridCells gridCells2 = gridCells;
                    Arrangement.Vertical vertical2 = vertical;
                    int[] iArrN1 = CollectionsKt.m151135n1(gridCells2.mo5910a(density, iM23517k, density.mo4391b1(vertical2.getSpacing())));
                    int[] iArr = new int[iArrN1.length];
                    vertical2.mo5044c(density, iM23517k, iArrN1, iArr);
                    return new LazyGridSlots(iArrN1, iArr);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m5951b((Density) obj, ((Constraints) obj2).getValue());
                }
            });
            composer.mo14902E(objMo14909L);
        }
        LazyGridSlotsProvider lazyGridSlotsProvider = (LazyGridSlotsProvider) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return lazyGridSlotsProvider;
    }
}
