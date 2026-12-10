package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.tokens.PrimaryNavigationTabTokens;
import androidx.compose.material3.tokens.SecondaryNavigationTabTokens;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJD\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J0\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\fJ\u0019\u0010\u0015\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001a\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001f\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010!\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0017\u0010#\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\"\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&²\u0006\f\u0010$\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010%\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/material3/TabRowDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/Dp;", "height", "Landroidx/compose/ui/graphics/Color;", "color", "", "a", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V", "width", "Landroidx/compose/ui/graphics/Shape;", "shape", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;FFJLandroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;II)V", "c", "Landroidx/compose/material3/TabPosition;", "currentTabPosition", "i", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TabPosition;)Landroidx/compose/ui/Modifier;", "F", "f", "()F", "ScrollableTabRowEdgeStartPadding", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;I)J", "primaryContainerColor", "g", "secondaryContainerColor", "e", "primaryContentColor", "h", "secondaryContentColor", "currentTabWidth", "indicatorOffset", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TabRowDefaults {

    /* JADX INFO: renamed from: a */
    public static final TabRowDefaults f20897a = new TabRowDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float ScrollableTabRowEdgeStartPadding = C1840Dp.m23553h(52);

    private TabRowDefaults() {
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d A[PHI: r2 r3 r4
      0x008d: PHI (r2v5 androidx.compose.ui.Modifier) = (r2v2 androidx.compose.ui.Modifier), (r2v7 androidx.compose.ui.Modifier) binds: [B:58:0x00a2, B:49:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r3v9 float) = (r3v5 float), (r3v10 float) binds: [B:58:0x00a2, B:49:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r4v13 int) = (r4v9 int), (r4v15 int) binds: [B:58:0x00a2, B:49:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m13032a(Modifier modifier, float f3, long j3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        float f4;
        long j4;
        final Modifier modifier3;
        final float fM14548b;
        int i6;
        final long jM11249e;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1454716052);
        int i7 = i4 & 1;
        if (i7 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        int i8 = i4 & 2;
        if (i8 == 0) {
            if ((i3 & 48) == 0) {
                f4 = f3;
                i5 |= composerMo14944y.mo14939t(f4) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    j4 = j3;
                    int i9 = composerMo14944y.mo14941v(j4) ? 256 : 128;
                    i5 |= i9;
                } else {
                    j4 = j3;
                }
                i5 |= i9;
            } else {
                j4 = j3;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    } else {
                        fM14548b = f4;
                    }
                    if ((i4 & 4) != 0) {
                        i6 = i5 & (-897);
                        jM11249e = ColorSchemeKt.m11249e(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), PrimaryNavigationTabTokens.f23982a.m14547a());
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1454716052, i6, -1, "androidx.compose.material3.TabRowDefaults.Indicator (TabRow.kt:1203)");
                    }
                    BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), fM14548b), jM11249e, null, 2, null), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    modifier3 = modifier2;
                    fM14548b = f4;
                }
                i6 = i5;
                jM11249e = j4;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1454716052, i6, -1, "androidx.compose.material3.TabRowDefaults.Indicator (TabRow.kt:1203)");
                }
                BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), fM14548b), jM11249e, null, 2, null), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                fM14548b = f4;
                jM11249e = j4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$Indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13041b(Composer composer2, int i10) {
                        this.f20899g.m13032a(modifier3, fM14548b, jM11249e, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13041b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        f4 = f3;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                j4 = j3;
                if (composerMo14944y.mo14941v(j4)) {
                }
                i5 |= i9;
            } else {
                j4 = j3;
            }
            i5 |= i9;
        } else {
            j4 = j3;
        }
        if ((i5 & 147) == 146) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                } else {
                    fM14548b = f4;
                }
                if ((i4 & 4) != 0) {
                    i6 = i5 & (-897);
                    jM11249e = ColorSchemeKt.m11249e(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), PrimaryNavigationTabTokens.f23982a.m14547a());
                } else {
                    i6 = i5;
                    jM11249e = j4;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                } else {
                    fM14548b = f4;
                }
                if ((i4 & 4) != 0) {
                    i6 = i5 & (-897);
                    jM11249e = ColorSchemeKt.m11249e(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), PrimaryNavigationTabTokens.f23982a.m14547a());
                } else {
                    i6 = i5;
                    jM11249e = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1454716052, i6, -1, "androidx.compose.material3.TabRowDefaults.Indicator (TabRow.kt:1203)");
            }
            BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), fM14548b), jM11249e, null, 2, null), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                } else {
                    fM14548b = f4;
                }
                if ((i4 & 4) != 0) {
                    i6 = i5 & (-897);
                    jM11249e = ColorSchemeKt.m11249e(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), PrimaryNavigationTabTokens.f23982a.m14547a());
                } else {
                    i6 = i5;
                    jM11249e = j4;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                } else {
                    fM14548b = f4;
                }
                if ((i4 & 4) != 0) {
                    i6 = i5 & (-897);
                    jM11249e = ColorSchemeKt.m11249e(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), PrimaryNavigationTabTokens.f23982a.m14547a());
                } else {
                    i6 = i5;
                    jM11249e = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1454716052, i6, -1, "androidx.compose.material3.TabRowDefaults.Indicator (TabRow.kt:1203)");
            }
            BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), fM14548b), jM11249e, null, 2, null), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$Indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13041b(Composer composer2, int i10) {
                    this.f20899g.m13032a(modifier3, fM14548b, jM11249e, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13041b((Composer) obj, ((Number) obj2).intValue());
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
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x0101  */
    /* JADX WARN: Code duplicated, block: B:90:0x011d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0127  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m13033b(Modifier modifier, float f3, float f4, long j3, Shape shape, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        float fM23553h;
        int i6;
        float fM14548b;
        int i7;
        long jM11251g;
        int i8;
        Shape shapeM14549c;
        int i9;
        final Modifier modifier3;
        final float f5;
        final float f6;
        final long j4;
        final Shape shape2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1895596205);
        int i10 = i4 & 1;
        if (i10 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        int i11 = i4 & 2;
        if (i11 == 0) {
            if ((i3 & 48) == 0) {
                fM23553h = f3;
                i5 |= composerMo14944y.mo14939t(fM23553h) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    fM14548b = f4;
                    if (composerMo14944y.mo14939t(fM14548b)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        jM11251g = j3;
                        int i12 = composerMo14944y.mo14941v(jM11251g) ? C13781a.f101803n : 1024;
                        i5 |= i12;
                    } else {
                        jM11251g = j3;
                    }
                    i5 |= i12;
                } else {
                    jM11251g = j3;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        shapeM14549c = shape;
                        if (composerMo14944y.mo14935p(shapeM14549c)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i10 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i11 != 0) {
                                fM23553h = C1840Dp.m23553h(24);
                            }
                            if (i6 != 0) {
                                fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                            }
                            if ((i4 & 8) != 0) {
                                jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                                i5 &= -7169;
                            }
                            if (i8 != 0) {
                                shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                            }
                            modifier3 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                        }
                        SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier2;
                    }
                    f5 = fM23553h;
                    f6 = fM14548b;
                    j4 = jM11251g;
                    shape2 = shapeM14549c;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13042b(Composer composer2, int i13) {
                                this.f20905g.m13033b(modifier3, f5, f6, j4, shape2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13042b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                shapeM14549c = shape;
                if ((i5 & 9363) == 9362) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    } else {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    } else {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                f5 = fM23553h;
                f6 = fM14548b;
                j4 = jM11251g;
                shape2 = shapeM14549c;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13042b(Composer composer2, int i13) {
                            this.f20905g.m13033b(modifier3, f5, f6, j4, shape2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13042b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            fM14548b = f4;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    jM11251g = j3;
                    if (composerMo14944y.mo14941v(jM11251g)) {
                    }
                    i5 |= i12;
                } else {
                    jM11251g = j3;
                }
                i5 |= i12;
            } else {
                jM11251g = j3;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    shapeM14549c = shape;
                    if (composerMo14944y.mo14935p(shapeM14549c)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((i5 & 9363) == 9362) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    } else {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    } else {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                f5 = fM23553h;
                f6 = fM14548b;
                j4 = jM11251g;
                shape2 = shapeM14549c;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13042b(Composer composer2, int i13) {
                            this.f20905g.m13033b(modifier3, f5, f6, j4, shape2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13042b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            shapeM14549c = shape;
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            f5 = fM23553h;
            f6 = fM14548b;
            j4 = jM11251g;
            shape2 = shapeM14549c;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13042b(Composer composer2, int i13) {
                        this.f20905g.m13033b(modifier3, f5, f6, j4, shape2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13042b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        fM23553h = f3;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                fM14548b = f4;
                if (composerMo14944y.mo14939t(fM14548b)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    jM11251g = j3;
                    if (composerMo14944y.mo14941v(jM11251g)) {
                    }
                    i5 |= i12;
                } else {
                    jM11251g = j3;
                }
                i5 |= i12;
            } else {
                jM11251g = j3;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    shapeM14549c = shape;
                    if (composerMo14944y.mo14935p(shapeM14549c)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((i5 & 9363) == 9362) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    } else {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    } else {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h = C1840Dp.m23553h(24);
                        }
                        if (i6 != 0) {
                            fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                        }
                        if ((i4 & 8) != 0) {
                            jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                            i5 &= -7169;
                        }
                        if (i8 != 0) {
                            shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                    }
                    SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                f5 = fM23553h;
                f6 = fM14548b;
                j4 = jM11251g;
                shape2 = shapeM14549c;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13042b(Composer composer2, int i13) {
                            this.f20905g.m13033b(modifier3, f5, f6, j4, shape2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13042b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            shapeM14549c = shape;
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            f5 = fM23553h;
            f6 = fM14548b;
            j4 = jM11251g;
            shape2 = shapeM14549c;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13042b(Composer composer2, int i13) {
                        this.f20905g.m13033b(modifier3, f5, f6, j4, shape2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13042b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        fM14548b = f4;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                jM11251g = j3;
                if (composerMo14944y.mo14941v(jM11251g)) {
                }
                i5 |= i12;
            } else {
                jM11251g = j3;
            }
            i5 |= i12;
        } else {
            jM11251g = j3;
        }
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                shapeM14549c = shape;
                if (composerMo14944y.mo14935p(shapeM14549c)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h = C1840Dp.m23553h(24);
                    }
                    if (i6 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    }
                    if ((i4 & 8) != 0) {
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                        i5 &= -7169;
                    }
                    if (i8 != 0) {
                        shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
                }
                SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            f5 = fM23553h;
            f6 = fM14548b;
            j4 = jM11251g;
            shape2 = shapeM14549c;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13042b(Composer composer2, int i13) {
                        this.f20905g.m13033b(modifier3, f5, f6, j4, shape2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13042b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        shapeM14549c = shape;
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    fM23553h = C1840Dp.m23553h(24);
                }
                if (i6 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                }
                if ((i4 & 8) != 0) {
                    jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                    i5 &= -7169;
                }
                if (i8 != 0) {
                    shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    fM23553h = C1840Dp.m23553h(24);
                }
                if (i6 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                }
                if ((i4 & 8) != 0) {
                    jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                    i5 &= -7169;
                }
                if (i8 != 0) {
                    shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
            }
            SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    fM23553h = C1840Dp.m23553h(24);
                }
                if (i6 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                }
                if ((i4 & 8) != 0) {
                    jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                    i5 &= -7169;
                }
                if (i8 != 0) {
                    shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    fM23553h = C1840Dp.m23553h(24);
                }
                if (i6 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                }
                if ((i4 & 8) != 0) {
                    jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                    i5 &= -7169;
                }
                if (i8 != 0) {
                    shapeM14549c = PrimaryNavigationTabTokens.f23982a.m14549c();
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1895596205, i5, -1, "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)");
            }
            SpacerKt.m5502a(BackgroundKt.m3851a(SizeKt.m5473s(SizeKt.m5466l(modifier3, fM14548b), fM23553h), jM11251g, shapeM14549c), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        f5 = fM23553h;
        f6 = fM14548b;
        j4 = jM11251g;
        shape2 = shapeM14549c;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13042b(Composer composer2, int i13) {
                    this.f20905g.m13033b(modifier3, f5, f6, j4, shape2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13042b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d A[PHI: r2 r3 r4
      0x008d: PHI (r2v5 androidx.compose.ui.Modifier) = (r2v2 androidx.compose.ui.Modifier), (r2v7 androidx.compose.ui.Modifier) binds: [B:58:0x00a2, B:49:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r3v9 float) = (r3v5 float), (r3v10 float) binds: [B:58:0x00a2, B:49:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r4v13 int) = (r4v9 int), (r4v15 int) binds: [B:58:0x00a2, B:49:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final void m13034c(Modifier modifier, float f3, long j3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        float f4;
        long j4;
        final Modifier modifier3;
        final float fM14548b;
        int i6;
        final long jM11251g;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1498258020);
        int i7 = i4 & 1;
        if (i7 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        int i8 = i4 & 2;
        if (i8 == 0) {
            if ((i3 & 48) == 0) {
                f4 = f3;
                i5 |= composerMo14944y.mo14939t(f4) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    j4 = j3;
                    int i9 = composerMo14944y.mo14941v(j4) ? 256 : 128;
                    i5 |= i9;
                } else {
                    j4 = j3;
                }
                i5 |= i9;
            } else {
                j4 = j3;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                    } else {
                        fM14548b = f4;
                    }
                    if ((i4 & 4) != 0) {
                        i6 = i5 & (-897);
                        jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1498258020, i6, -1, "androidx.compose.material3.TabRowDefaults.SecondaryIndicator (TabRow.kt:1246)");
                    }
                    BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), fM14548b), jM11251g, null, 2, null), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    modifier3 = modifier2;
                    fM14548b = f4;
                }
                i6 = i5;
                jM11251g = j4;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1498258020, i6, -1, "androidx.compose.material3.TabRowDefaults.SecondaryIndicator (TabRow.kt:1246)");
                }
                BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), fM14548b), jM11251g, null, 2, null), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                fM14548b = f4;
                jM11251g = j4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$SecondaryIndicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13043b(Composer composer2, int i10) {
                        this.f20913g.m13034c(modifier3, fM14548b, jM11251g, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13043b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        f4 = f3;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                j4 = j3;
                if (composerMo14944y.mo14941v(j4)) {
                }
                i5 |= i9;
            } else {
                j4 = j3;
            }
            i5 |= i9;
        } else {
            j4 = j3;
        }
        if ((i5 & 147) == 146) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                } else {
                    fM14548b = f4;
                }
                if ((i4 & 4) != 0) {
                    i6 = i5 & (-897);
                    jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                } else {
                    i6 = i5;
                    jM11251g = j4;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                } else {
                    fM14548b = f4;
                }
                if ((i4 & 4) != 0) {
                    i6 = i5 & (-897);
                    jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                } else {
                    i6 = i5;
                    jM11251g = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1498258020, i6, -1, "androidx.compose.material3.TabRowDefaults.SecondaryIndicator (TabRow.kt:1246)");
            }
            BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), fM14548b), jM11251g, null, 2, null), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                } else {
                    fM14548b = f4;
                }
                if ((i4 & 4) != 0) {
                    i6 = i5 & (-897);
                    jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                } else {
                    i6 = i5;
                    jM11251g = j4;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    fM14548b = PrimaryNavigationTabTokens.f23982a.m14548b();
                } else {
                    fM14548b = f4;
                }
                if ((i4 & 4) != 0) {
                    i6 = i5 & (-897);
                    jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14547a(), composerMo14944y, 6);
                } else {
                    i6 = i5;
                    jM11251g = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1498258020, i6, -1, "androidx.compose.material3.TabRowDefaults.SecondaryIndicator (TabRow.kt:1246)");
            }
            BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3, 0.0f, 1, null), fM14548b), jM11251g, null, 2, null), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$SecondaryIndicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13043b(Composer composer2, int i10) {
                    this.f20913g.m13034c(modifier3, fM14548b, jM11251g, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13043b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m13035d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-2069154037, i3, -1, "androidx.compose.material3.TabRowDefaults.<get-primaryContainerColor> (TabRow.kt:1163)");
        }
        long jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14551e(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: e */
    public final long m13036e(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1410362619, i3, -1, "androidx.compose.material3.TabRowDefaults.<get-primaryContentColor> (TabRow.kt:1179)");
        }
        long jM11251g = ColorSchemeKt.m11251g(PrimaryNavigationTabTokens.f23982a.m14550d(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: f */
    public final float m13037f() {
        return ScrollableTabRowEdgeStartPadding;
    }

    /* JADX INFO: renamed from: g */
    public final long m13038g(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1938007129, i3, -1, "androidx.compose.material3.TabRowDefaults.<get-secondaryContainerColor> (TabRow.kt:1167)");
        }
        long jM11251g = ColorSchemeKt.m11251g(SecondaryNavigationTabTokens.f24078a.m14587b(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: h */
    public final long m13039h(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1166419479, i3, -1, "androidx.compose.material3.TabRowDefaults.<get-secondaryContentColor> (TabRow.kt:1183)");
        }
        long jM11251g = ColorSchemeKt.m11251g(SecondaryNavigationTabTokens.f24078a.m14586a(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: i */
    public final Modifier m13040i(Modifier modifier, final TabPosition tabPosition) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$tabIndicatorOffset$$inlined$debugInspectorInfo$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13044b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("tabIndicatorOffset");
                inspectorInfo.m21306c(tabPosition);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13044b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new TabRowDefaults$tabIndicatorOffset$2(tabPosition));
    }
}
