package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001c\u001a\u00020\r8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001e\u001a\u00020\r8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\n8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u001fR\u0017\u0010 \u001a\u00020\n8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m150671d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "state", "", "isRefreshing", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "containerColor", "color", "Landroidx/compose/ui/unit/Dp;", "threshold", "", "a", "(Landroidx/compose/material3/pulltorefresh/PullToRefreshState;ZLandroidx/compose/ui/Modifier;JJFLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/Shape;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/Shape;", "f", "()Landroidx/compose/ui/graphics/Shape;", "shape", "c", "F", "e", "()F", "PositionalThreshold", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Elevation", "(Landroidx/compose/runtime/Composer;I)J", "indicatorColor", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PullToRefreshDefaults {

    /* JADX INFO: renamed from: a */
    public static final PullToRefreshDefaults f22570a = new PullToRefreshDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Shape shape = RoundedCornerShapeKt.m6881f();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float PositionalThreshold = C1840Dp.m23553h(80);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float Elevation = ElevationTokens.f23024a.m14166c();

    private PullToRefreshDefaults() {
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0121  */
    /* JADX WARN: Code duplicated, block: B:101:0x0124  */
    /* JADX WARN: Code duplicated, block: B:104:0x0129  */
    /* JADX WARN: Code duplicated, block: B:105:0x0133  */
    /* JADX WARN: Code duplicated, block: B:108:0x0138  */
    /* JADX WARN: Code duplicated, block: B:111:0x0148  */
    /* JADX WARN: Code duplicated, block: B:112:0x014f  */
    /* JADX WARN: Code duplicated, block: B:115:0x015a  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:130:0x0234  */
    /* JADX WARN: Code duplicated, block: B:134:0x0243  */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:99:0x011f A[DONT_INVERT] */
    /* JADX INFO: renamed from: a */
    public final void m13949a(final PullToRefreshState pullToRefreshState, final boolean z2, Modifier modifier, long j3, long j4, float f3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        long jM13950b;
        long jM13952d;
        float f4;
        int i6;
        Modifier modifier3;
        int i7;
        Modifier modifier4;
        float f5;
        int i8;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        Composer composer2;
        final long j5;
        final Modifier modifier5;
        final long j6;
        final float f6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i9;
        int i10;
        Composer composerMo14944y = composer.mo14944y(-1076870256);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(pullToRefreshState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        int i11 = i4 & 4;
        if (i11 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    jM13950b = j3;
                    int i12 = composerMo14944y.mo14941v(jM13950b) ? C13781a.f101803n : 1024;
                    i5 |= i12;
                } else {
                    jM13950b = j3;
                }
                i5 |= i12;
            } else {
                jM13950b = j3;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    jM13952d = j4;
                    if (composerMo14944y.mo14941v(jM13952d)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i10;
                } else {
                    jM13952d = j4;
                }
                i10 = Segment.SIZE;
                i5 |= i10;
            } else {
                jM13952d = j4;
            }
            if ((i3 & 196608) == 0) {
                f4 = f3;
                if ((i4 & 32) == 0 || !composerMo14944y.mo14939t(f4)) {
                    i9 = 65536;
                } else {
                    i9 = 131072;
                }
                i5 |= i9;
            } else {
                f4 = f3;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i6 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i6 = 524288;
                }
                i5 |= i6;
            }
            if ((i5 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i7 = 6;
                        jM13950b = f22570a.m13950b(composerMo14944y, 6);
                        i5 &= -7169;
                    } else {
                        i7 = 6;
                    }
                    if ((i4 & 16) != 0) {
                        jM13952d = f22570a.m13952d(composerMo14944y, i7);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        modifier4 = modifier3;
                        f5 = PositionalThreshold;
                    } else {
                        modifier4 = modifier3;
                    }
                    long j7 = jM13950b;
                    i8 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1076870256, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator (PullToRefresh.kt:440)");
                    }
                    final long j8 = jM13952d;
                    Modifier modifierM13975p = PullToRefreshKt.m13975p(modifier4, pullToRefreshState, z2, (40 & 4) != 0 ? f22570a.m13953e() : f5, (40 & 8) != 0 ? f22570a.m13954f() : null, (40 & 16) != 0 ? Color.INSTANCE.m17842f() : j7, (40 & 32) != 0 ? f22570a.m13951c() : 0.0f);
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM13975p);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    function0M19969a = companion.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    composer2 = composerMo14944y;
                    CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(167807595, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13955b(boolean z3, Composer composer3, int i13) {
                            if ((i13 & 6) == 0) {
                                i13 |= composer3.mo14938s(z3) ? 4 : 2;
                            }
                            if ((i13 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(167807595, i13, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous>.<anonymous> (PullToRefresh.kt:455)");
                            }
                            if (z3) {
                                composer3.mo14936q(576835739);
                                ProgressIndicatorKt.m12410d(SizeKt.m5474t(Modifier.INSTANCE, PullToRefreshKt.m13972m()), j8, PullToRefreshKt.f22591a, 0L, 0, composer3, 390, 24);
                                composer3.mo14933n();
                            } else {
                                composer3.mo14936q(577079337);
                                boolean zMo14935p = composer3.mo14935p(pullToRefreshState);
                                final PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                                Object objMo14909L = composer3.mo14909L();
                                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Float invoke() {
                                            return Float.valueOf(pullToRefreshState2.mo14012a());
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L);
                                }
                                PullToRefreshKt.m13961b((Function0) objMo14909L, j8, composer3, 0);
                                composer3.mo14933n();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m13955b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i8 >> 3) & 14) | 24960, 10);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j5 = j8;
                    modifier5 = modifier4;
                    j6 = j7;
                    f6 = f5;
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
                    modifier4 = modifier2;
                }
                f5 = f4;
                long j9 = jM13950b;
                i8 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1076870256, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator (PullToRefresh.kt:440)");
                }
                final long j10 = jM13952d;
                Modifier modifierM13975p2 = PullToRefreshKt.m13975p(modifier4, pullToRefreshState, z2, (40 & 4) != 0 ? f22570a.m13953e() : f5, (40 & 8) != 0 ? f22570a.m13954f() : null, (40 & 16) != 0 ? Color.INSTANCE.m17842f() : j9, (40 & 32) != 0 ? f22570a.m13951c() : 0.0f);
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13975p2);
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                function0M19969a = companion2.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion2.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
                function2M19970b = companion2.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                composer2 = composerMo14944y;
                CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(167807595, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13955b(boolean z3, Composer composer3, int i13) {
                        if ((i13 & 6) == 0) {
                            i13 |= composer3.mo14938s(z3) ? 4 : 2;
                        }
                        if ((i13 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(167807595, i13, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous>.<anonymous> (PullToRefresh.kt:455)");
                        }
                        if (z3) {
                            composer3.mo14936q(576835739);
                            ProgressIndicatorKt.m12410d(SizeKt.m5474t(Modifier.INSTANCE, PullToRefreshKt.m13972m()), j10, PullToRefreshKt.f22591a, 0L, 0, composer3, 390, 24);
                            composer3.mo14933n();
                        } else {
                            composer3.mo14936q(577079337);
                            boolean zMo14935p = composer3.mo14935p(pullToRefreshState);
                            final PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                            Object objMo14909L = composer3.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(pullToRefreshState2.mo14012a());
                                    }
                                };
                                composer3.mo14902E(objMo14909L);
                            }
                            PullToRefreshKt.m13961b((Function0) objMo14909L, j10, composer3, 0);
                            composer3.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m13955b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i8 >> 3) & 14) | 24960, 10);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j5 = j10;
                modifier5 = modifier4;
                j6 = j9;
                f6 = f5;
            } else {
                composerMo14944y.mo14930k();
                j6 = jM13950b;
                j5 = jM13952d;
                composer2 = composerMo14944y;
                f6 = f4;
                modifier5 = modifier2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13957b(Composer composer3, int i13) {
                        this.f22577g.m13949a(pullToRefreshState, z2, modifier5, j6, j5, f6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13957b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                jM13950b = j3;
                if (composerMo14944y.mo14941v(jM13950b)) {
                }
                i5 |= i12;
            } else {
                jM13950b = j3;
            }
            i5 |= i12;
        } else {
            jM13950b = j3;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                jM13952d = j4;
                if (composerMo14944y.mo14941v(jM13952d)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i10;
            } else {
                jM13952d = j4;
            }
            i10 = Segment.SIZE;
            i5 |= i10;
        } else {
            jM13952d = j4;
        }
        if ((i3 & 196608) == 0) {
            f4 = f3;
            if ((i4 & 32) == 0) {
                i9 = 65536;
            } else {
                i9 = 65536;
            }
            i5 |= i9;
        } else {
            f4 = f3;
        }
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i6 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i6 = 524288;
            }
            i5 |= i6;
        }
        if ((i5 & 599187) == 599186) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i7 = 6;
                    jM13950b = f22570a.m13950b(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    i7 = 6;
                }
                if ((i4 & 16) != 0) {
                    jM13952d = f22570a.m13952d(composerMo14944y, i7);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    modifier4 = modifier3;
                    f5 = PositionalThreshold;
                } else {
                    modifier4 = modifier3;
                    f5 = f4;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i7 = 6;
                    jM13950b = f22570a.m13950b(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    i7 = 6;
                }
                if ((i4 & 16) != 0) {
                    jM13952d = f22570a.m13952d(composerMo14944y, i7);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    modifier4 = modifier3;
                    f5 = PositionalThreshold;
                } else {
                    modifier4 = modifier3;
                    f5 = f4;
                }
            }
            long j11 = jM13950b;
            i8 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1076870256, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator (PullToRefresh.kt:440)");
            }
            final long j12 = jM13952d;
            Modifier modifierM13975p3 = PullToRefreshKt.m13975p(modifier4, pullToRefreshState, z2, (40 & 4) != 0 ? f22570a.m13953e() : f5, (40 & 8) != 0 ? f22570a.m13954f() : null, (40 & 16) != 0 ? Color.INSTANCE.m17842f() : j11, (40 & 32) != 0 ? f22570a.m13951c() : 0.0f);
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13975p3);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            function0M19969a = companion3.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
            function2M19970b = companion3.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            composer2 = composerMo14944y;
            CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(167807595, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m13955b(boolean z3, Composer composer3, int i13) {
                    if ((i13 & 6) == 0) {
                        i13 |= composer3.mo14938s(z3) ? 4 : 2;
                    }
                    if ((i13 & 19) == 18 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(167807595, i13, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous>.<anonymous> (PullToRefresh.kt:455)");
                    }
                    if (z3) {
                        composer3.mo14936q(576835739);
                        ProgressIndicatorKt.m12410d(SizeKt.m5474t(Modifier.INSTANCE, PullToRefreshKt.m13972m()), j12, PullToRefreshKt.f22591a, 0L, 0, composer3, 390, 24);
                        composer3.mo14933n();
                    } else {
                        composer3.mo14936q(577079337);
                        boolean zMo14935p = composer3.mo14935p(pullToRefreshState);
                        final PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                        Object objMo14909L = composer3.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(pullToRefreshState2.mo14012a());
                                }
                            };
                            composer3.mo14902E(objMo14909L);
                        }
                        PullToRefreshKt.m13961b((Function0) objMo14909L, j12, composer3, 0);
                        composer3.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m13955b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, ((i8 >> 3) & 14) | 24960, 10);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j5 = j12;
            modifier5 = modifier4;
            j6 = j11;
            f6 = f5;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i7 = 6;
                    jM13950b = f22570a.m13950b(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    i7 = 6;
                }
                if ((i4 & 16) != 0) {
                    jM13952d = f22570a.m13952d(composerMo14944y, i7);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    modifier4 = modifier3;
                    f5 = PositionalThreshold;
                } else {
                    modifier4 = modifier3;
                    f5 = f4;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i7 = 6;
                    jM13950b = f22570a.m13950b(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    i7 = 6;
                }
                if ((i4 & 16) != 0) {
                    jM13952d = f22570a.m13952d(composerMo14944y, i7);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    modifier4 = modifier3;
                    f5 = PositionalThreshold;
                } else {
                    modifier4 = modifier3;
                    f5 = f4;
                }
            }
            long j13 = jM13950b;
            i8 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1076870256, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator (PullToRefresh.kt:440)");
            }
            final long j14 = jM13952d;
            Modifier modifierM13975p4 = PullToRefreshKt.m13975p(modifier4, pullToRefreshState, z2, (40 & 4) != 0 ? f22570a.m13953e() : f5, (40 & 8) != 0 ? f22570a.m13954f() : null, (40 & 16) != 0 ? Color.INSTANCE.m17842f() : j13, (40 & 32) != 0 ? f22570a.m13951c() : 0.0f);
            MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13975p4);
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            function0M19969a = companion4.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h4, companion4.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
            function2M19970b = companion4.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
            composer2 = composerMo14944y;
            CrossfadeKt.m2824b(Boolean.valueOf(z2), null, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, ComposableLambdaKt.m16516e(167807595, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m13955b(boolean z3, Composer composer3, int i13) {
                    if ((i13 & 6) == 0) {
                        i13 |= composer3.mo14938s(z3) ? 4 : 2;
                    }
                    if ((i13 & 19) == 18 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(167807595, i13, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous>.<anonymous> (PullToRefresh.kt:455)");
                    }
                    if (z3) {
                        composer3.mo14936q(576835739);
                        ProgressIndicatorKt.m12410d(SizeKt.m5474t(Modifier.INSTANCE, PullToRefreshKt.m13972m()), j14, PullToRefreshKt.f22591a, 0L, 0, composer3, 390, 24);
                        composer3.mo14933n();
                    } else {
                        composer3.mo14936q(577079337);
                        boolean zMo14935p = composer3.mo14935p(pullToRefreshState);
                        final PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                        Object objMo14909L = composer3.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(pullToRefreshState2.mo14012a());
                                }
                            };
                            composer3.mo14902E(objMo14909L);
                        }
                        PullToRefreshKt.m13961b((Function0) objMo14909L, j14, composer3, 0);
                        composer3.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m13955b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, ((i8 >> 3) & 14) | 24960, 10);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j5 = j14;
            modifier5 = modifier4;
            j6 = j13;
            f6 = f5;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13957b(Composer composer3, int i13) {
                    this.f22577g.m13949a(pullToRefreshState, z2, modifier5, j6, j5, f6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13957b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m13950b(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1066257972, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-containerColor> (PullToRefresh.kt:419)");
        }
        long surfaceContainerHigh = MaterialTheme.f18408a.m12007a(composer, 6).getSurfaceContainerHigh();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return surfaceContainerHigh;
    }

    /* JADX INFO: renamed from: c */
    public final float m13951c() {
        return Elevation;
    }

    /* JADX INFO: renamed from: d */
    public final long m13952d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1441334156, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-indicatorColor> (PullToRefresh.kt:423)");
        }
        long onSurfaceVariant = MaterialTheme.f18408a.m12007a(composer, 6).getOnSurfaceVariant();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return onSurfaceVariant;
    }

    /* JADX INFO: renamed from: e */
    public final float m13953e() {
        return PositionalThreshold;
    }

    /* JADX INFO: renamed from: f */
    public final Shape m13954f() {
        return shape;
    }
}
